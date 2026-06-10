-- ========================================================
-- Ejercicio 5
-- ========================================================

CREATE TABLE PERSONAS (
    ID NUMBER PRIMARY KEY,
    NOMBRE VARCHAR2(50),
    TIPO_DOCUMENTO VARCHAR2(30),
    SALARIO NUMBER(10,2),
    ESTADO CHAR(1)
);

-- Datos de ejemplo
INSERT INTO PERSONAS VALUES (1, 'Ana',   'Cedula',   4500, 'Soltero');
INSERT INTO PERSONAS VALUES (2, 'Juan',  'NUIP',     3200, 'Casado');
INSERT INTO PERSONAS VALUES (3, 'Pedro', 'Cedula',   5100, 'Soltero');
INSERT INTO PERSONAS VALUES (4, 'Maria', 'Passport', 4700, 'Casado');
INSERT INTO PERSONAS VALUES (5, 'Luis',  'NUIP',     3500, 'Soltero');
COMMIT;


-- ========================================================
-- a) Personas activas con tipo de identificacion cedula,
--    ordenadas por salario descendente.
--    (ESTADO se usa aqui como estado civil; si en el examen
--     real ESTADO indica activo/inactivo, agregar
--     AND ESTADO = 'A')
-- ========================================================
SELECT *
FROM PERSONAS
WHERE TIPO_DOCUMENTO = 'Cedula'
ORDER BY SALARIO DESC;


-- ========================================================
-- b) Cantidad de personas por tipo de identificacion
-- ========================================================
SELECT TIPO_DOCUMENTO, COUNT(*) AS CANTIDAD
FROM PERSONAS
GROUP BY TIPO_DOCUMENTO;

-- Salario promedio por estado civil y por tipo de documento
SELECT ESTADO, TIPO_DOCUMENTO, AVG(SALARIO) AS SALARIO_PROMEDIO
FROM PERSONAS
GROUP BY ESTADO, TIPO_DOCUMENTO;


-- ========================================================
-- c) Aumentar el salario un 8% a todos los solteros con NUIP
-- ========================================================
UPDATE PERSONAS
SET SALARIO = SALARIO * 1.08
WHERE ESTADO = 'Soltero'
  AND TIPO_DOCUMENTO = 'NUIP';

COMMIT;


-- ========================================================
-- d) Diferencia entre DELETE, TRUNCATE y DROP
-- ========================================================
-- DELETE FROM PERSONAS WHERE <condicion>;
--   - DML, permite WHERE, es transaccional (admite ROLLBACK),
--     dispara triggers, no libera espacio inmediatamente,
--     mantiene la estructura de la tabla.
--
-- TRUNCATE TABLE PERSONAS;
--   - DDL, elimina TODAS las filas, no admite WHERE,
--     hace COMMIT implicito (no se puede revertir),
--     no dispara triggers, libera el espacio (resetea
--     el high water mark) y mantiene la estructura.
--
-- DROP TABLE PERSONAS;
--   - DDL, elimina la tabla completa: estructura, datos,
--     indices y permisos asociados. No admite WHERE y
--     no se puede recuperar sin un backup/flashback.
