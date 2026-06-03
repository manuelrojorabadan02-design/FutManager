-- Migracion manual para bases MySQL existentes de FutManager.
-- Ejecutar una sola vez si no se usa spring.jpa.hibernate.ddl-auto=update.
-- No borra datos existentes.

ALTER TABLE equipo ADD COLUMN imagen_url LONGTEXT;
ALTER TABLE equipo ADD COLUMN partidos_jugados INT;
ALTER TABLE equipo ADD COLUMN victorias INT;
ALTER TABLE equipo ADD COLUMN empates INT;
ALTER TABLE equipo ADD COLUMN derrotas INT;
ALTER TABLE equipo ADD COLUMN goles_favor INT;
ALTER TABLE equipo ADD COLUMN goles_contra INT;
ALTER TABLE equipo ADD COLUMN puntos INT;
ALTER TABLE equipo ADD COLUMN valoracion_media INT;
ALTER TABLE equipo ADD COLUMN formacion_recomendada VARCHAR(255);

ALTER TABLE jugador ADD COLUMN regate INT;
ALTER TABLE jugador ADD COLUMN edad INT;
ALTER TABLE jugador ADD COLUMN nacionalidad VARCHAR(255);
ALTER TABLE jugador ADD COLUMN foto_url LONGTEXT;
ALTER TABLE jugador ADD COLUMN pie_dominante VARCHAR(255);
ALTER TABLE jugador ADD COLUMN altura_cm INT;
ALTER TABLE jugador ADD COLUMN dorsal INT;

CREATE TABLE alineacion (
  id BIGINT NOT NULL AUTO_INCREMENT,
  equipo_id BIGINT NOT NULL,
  nombre VARCHAR(255) NOT NULL,
  formacion VARCHAR(255) NOT NULL,
  fecha_creacion DATETIME(6),
  fecha_actualizacion DATETIME(6),
  PRIMARY KEY (id),
  CONSTRAINT uk_alineacion_equipo UNIQUE (equipo_id),
  CONSTRAINT fk_alineacion_equipo FOREIGN KEY (equipo_id) REFERENCES equipo (id)
);

CREATE TABLE posicion_alineacion (
  id BIGINT NOT NULL AUTO_INCREMENT,
  alineacion_id BIGINT NOT NULL,
  jugador_id BIGINT NOT NULL,
  slot VARCHAR(255) NOT NULL,
  posicion VARCHAR(255) NOT NULL,
  x INT NOT NULL,
  y INT NOT NULL,
  titular BOOLEAN NOT NULL DEFAULT TRUE,
  PRIMARY KEY (id),
  CONSTRAINT fk_posicion_alineacion FOREIGN KEY (alineacion_id) REFERENCES alineacion (id),
  CONSTRAINT fk_posicion_jugador FOREIGN KEY (jugador_id) REFERENCES jugador (id)
);
