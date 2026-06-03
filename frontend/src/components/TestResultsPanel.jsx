import { useEffect, useState } from 'react';
import { getTestResults } from '../api/futmanagerApi.js';

export default function TestResultsPanel() {
  const [results, setResults] = useState(null);
  const [error, setError] = useState('');

  const loadResults = async () => {
    try {
      setError('');
      setResults(await getTestResults());
    } catch (exception) {
      setError(exception.message);
    }
  };

  useEffect(() => {
    loadResults();
  }, []);

  if (error) {
    return (
      <section className="content-area">
        <div className="alert error">{error}</div>
      </section>
    );
  }

  if (!results) {
    return (
      <section className="content-area">
        <div className="skeleton-line" />
      </section>
    );
  }

  return (
    <section className="content-area">
      <div className="section-heading">
        <h2>Panel JUnit</h2>
        <button type="button" onClick={loadResults}>Actualizar</button>
      </div>

      <div className="summary-grid">
        <div><strong>{results.totalTests}</strong><span>Total</span></div>
        <div><strong>{results.passed}</strong><span>Pasados</span></div>
        <div><strong>{results.failed}</strong><span>Fallidos</span></div>
        <div><strong>{results.skipped}</strong><span>Omitidos</span></div>
      </div>

      {results.message && <p className="muted">{results.message}</p>}

      <div className="table-list">
        {results.tests.map((test, index) => (
          <article className={`test-row ${test.status.toLowerCase()}`} key={`${test.className}-${test.testName}-${index}`}>
            <strong>{test.status}</strong>
            <span>{test.testName}</span>
            <small>{test.className}</small>
            {test.message && <p>{test.message}</p>}
          </article>
        ))}
      </div>
    </section>
  );
}
