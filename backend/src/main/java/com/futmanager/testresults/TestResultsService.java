package com.futmanager.testresults;

import com.futmanager.dto.TestResultDTO;
import com.futmanager.dto.TestSummaryDTO;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class TestResultsService {

    public TestSummaryDTO leerResultados() {
        TestSummaryDTO summary = new TestSummaryDTO();
        Optional<Path> reportsDirectory = localizarDirectorioReportes();

        if (reportsDirectory.isEmpty()) {
            summary.setMessage("No hay reportes de tests. Ejecuta primero: cd backend && mvn test");
            return summary;
        }

        try (Stream<Path> paths = Files.list(reportsDirectory.get())) {
            paths.filter(path -> path.getFileName().toString().startsWith("TEST-"))
                    .filter(path -> path.getFileName().toString().endsWith(".xml"))
                    .sorted(Comparator.comparing(Path::toString))
                    .forEach(path -> procesarXml(path, summary));
        } catch (Exception exception) {
            summary.setMessage("No se pudieron leer los reportes Surefire: " + exception.getMessage());
        }

        recalcularResumen(summary);
        if (summary.getMessage() == null) {
            summary.setMessage("Resultados leidos desde " + reportsDirectory.get());
        }
        return summary;
    }

    private Optional<Path> localizarDirectorioReportes() {
        Path desdeBackend = Path.of("target", "surefire-reports");
        if (Files.isDirectory(desdeBackend)) {
            return Optional.of(desdeBackend);
        }

        Path desdeRaiz = Path.of("backend", "target", "surefire-reports");
        if (Files.isDirectory(desdeRaiz)) {
            return Optional.of(desdeRaiz);
        }

        return Optional.empty();
    }

    private void procesarXml(Path xml, TestSummaryDTO summary) {
        try {
            Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(xml.toFile());
            NodeList cases = document.getElementsByTagName("testcase");
            for (int index = 0; index < cases.getLength(); index++) {
                Element testCase = (Element) cases.item(index);
                String className = nombreCorto(testCase.getAttribute("classname"));
                String testName = testCase.getAttribute("name");
                String status = "PASSED";
                String message = "";

                if (testCase.getElementsByTagName("failure").getLength() > 0
                        || testCase.getElementsByTagName("error").getLength() > 0) {
                    Element failure = testCase.getElementsByTagName("failure").getLength() > 0
                            ? (Element) testCase.getElementsByTagName("failure").item(0)
                            : (Element) testCase.getElementsByTagName("error").item(0);
                    status = "FAILED";
                    message = failure.getAttribute("message");
                } else if (testCase.getElementsByTagName("skipped").getLength() > 0) {
                    status = "SKIPPED";
                }

                summary.getTests().add(new TestResultDTO(className, testName, status, message));
            }
        } catch (Exception exception) {
            summary.getTests().add(new TestResultDTO("Sistema", xml.getFileName().toString(), "FAILED",
                    exception.getMessage()));
        }
    }

    private void recalcularResumen(TestSummaryDTO summary) {
        summary.setTotalTests(summary.getTests().size());
        summary.setPassed((int) summary.getTests().stream().filter(test -> "PASSED".equals(test.getStatus())).count());
        summary.setFailed((int) summary.getTests().stream().filter(test -> "FAILED".equals(test.getStatus())).count());
        summary.setSkipped((int) summary.getTests().stream().filter(test -> "SKIPPED".equals(test.getStatus())).count());
    }

    private String nombreCorto(String className) {
        int lastDot = className.lastIndexOf('.');
        return lastDot >= 0 ? className.substring(lastDot + 1) : className;
    }
}
