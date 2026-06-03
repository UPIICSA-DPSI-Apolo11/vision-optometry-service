-- Datos mínimos para pruebas LIMBO + Optometry + Sales + Workshop
-- Ejecutar en MySQL: USE SIGCAO; source seed-sigcao-pruebas-limbo.sql;

USE SIGCAO;

-- Catálogos mínimos (si no existen)
INSERT IGNORE INTO Cat_Estatus (ID_Estatus, Nombre, Modulo, Creado_Por)
VALUES (1, 'ACTIVO', 'Sujetos', 'seed');

INSERT IGNORE INTO Cat_Roles (ID_Rol, Nombre_Rol, Descripcion, Creado_Por)
VALUES
  (2, 'OPTOMETRISTA', 'Optometrista clínico', 'seed'),
  (3, 'ASESOR_VENTAS', 'Asesor de ventas', 'seed'),
  (4, 'TECNICO_TALLER', 'Técnico de taller', 'seed');

INSERT IGNORE INTO Cat_Sucursales (ID_Sucursal, Nombre_Sucursal, ID_Estatus, Creado_Por)
VALUES (1, 'Sucursal Central', 1, 'seed');

-- Paciente (ID 1)
INSERT INTO Sujeto (ID_Sujeto, Nombre, Apellido_Paterno, Apellido_Materno, CURP, Genero, ID_Estatus, Creado_Por)
VALUES (1, 'Juan', 'Pérez', 'García', 'PEGJ900101HDFRRN09', 'M', 1, 'seed')
ON DUPLICATE KEY UPDATE Nombre = VALUES(Nombre);

-- Optometrista (ID 2)
INSERT INTO Sujeto (ID_Sujeto, Nombre, Apellido_Paterno, Apellido_Materno, Creado_Por)
VALUES (2, 'Carmen', 'López', 'Martínez', 'seed')
ON DUPLICATE KEY UPDATE Nombre = VALUES(Nombre);

INSERT INTO Perfil_Laboral (ID_Sujeto, Matricula, ID_Rol, ID_Sucursal, Creado_Por)
VALUES (2, 'OPT-001', 2, 1, 'seed')
ON DUPLICATE KEY UPDATE ID_Rol = 2, ID_Sucursal = 1;

DELETE FROM Estado_Usuario WHERE ID_Sujeto = 2;
INSERT INTO Estado_Usuario (ID_Sujeto, Estado) VALUES (2, 'DISPONIBLE');

-- Asesor ventas (ID 3) — para Sales/LIMBO
INSERT INTO Sujeto (ID_Sujeto, Nombre, Apellido_Paterno, Creado_Por)
VALUES (3, 'Ana', 'Torres', 'seed')
ON DUPLICATE KEY UPDATE Nombre = VALUES(Nombre);

INSERT INTO Perfil_Laboral (ID_Sujeto, Matricula, ID_Rol, ID_Sucursal, Creado_Por)
VALUES (3, 'ASE-001', 3, 1, 'seed')
ON DUPLICATE KEY UPDATE ID_Rol = 3;

DELETE FROM Estado_Usuario WHERE ID_Sujeto = 3;
INSERT INTO Estado_Usuario (ID_Sujeto, Estado) VALUES (3, 'DISPONIBLE');

-- Técnico taller (ID 4) — para Workshop
INSERT INTO Sujeto (ID_Sujeto, Nombre, Apellido_Paterno, Creado_Por)
VALUES (4, 'Luis', 'Ramírez', 'seed')
ON DUPLICATE KEY UPDATE Nombre = VALUES(Nombre);

INSERT INTO Perfil_Laboral (ID_Sujeto, Matricula, ID_Rol, ID_Sucursal, Creado_Por)
VALUES (4, 'TEC-001', 4, 1, 'seed')
ON DUPLICATE KEY UPDATE ID_Rol = 4;

DELETE FROM Estado_Usuario WHERE ID_Sujeto = 4;
INSERT INTO Estado_Usuario (ID_Sujeto, Estado) VALUES (4, 'DISPONIBLE');

-- Examen de prueba (ID 1) con especificaciones para Sales/Workshop
INSERT INTO Examen (
  IDExamen, ID_Sujeto, ID_Usuario_Captura, ID_Sucursal,
  Tipo_Examen, Fecha, Resultados, Especificaciones_Lentes, Creado_Por
)
VALUES (
  1, 1, 2, 1,
  'COMPLETO', NOW(),
  JSON_OBJECT('agudeza_od', '20/20', 'agudeza_oi', '20/25'),
  JSON_OBJECT('material', 'Policarbonato', 'esfera_od', -2.5, 'esfera_oi', -2.0, 'cilindro_od', -0.5, 'eje_od', 90),
  'seed'
)
ON DUPLICATE KEY UPDATE
  Especificaciones_Lentes = VALUES(Especificaciones_Lentes),
  Resultados = VALUES(Resultados);

-- Verificación rápida
SELECT 'Sujetos' AS tabla, ID_Sujeto, Nombre, Apellido_Paterno FROM Sujeto WHERE ID_Sujeto IN (1,2,3,4);
SELECT 'Estados' AS tabla, ID_Sujeto, Estado FROM Estado_Usuario WHERE ID_Sujeto IN (2,3,4);
SELECT 'Examen' AS tabla, IDExamen, ID_Sujeto FROM Examen WHERE IDExamen = 1;
