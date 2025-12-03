INSERT INTO rol (nombre, descripcion) VALUES
('ADMIN', 'Administrador del sistema'),
('PROFESOR', 'Usuario con permisos de consulta'),
('ESTUDIANTE', 'Acceso limitado a información personal');

-- Contraseña encriptada para "12345"
INSERT INTO usuario (nombre, apellido, email, password, rol_id, activo, fecha_creacion) VALUES
('Carlos', 'Ramírez', 'c.ramirez@correo.com', '$2a$10$QjZfQk9Zp1Yz7Qk9Zp1Yz7OeV9Yz7Qk9Zp1Yz7Qk9Zp1Yz7Qk9Zp1Yz', 1, true, NOW()),
('Ana', 'Soto', 'ana.soto@correo.com', '$2a$10$QjZfQk9Zp1Yz7Qk9Zp1Yz7OeV9Yz7Qk9Zp1Yz7Qk9Zp1Yz7Qk9Zp1Yz', 3, true, NOW()),
('Luisa', 'Fernández', 'l.fernandez@correo.com', '$2a$10$QjZfQk9Zp1Yz7Qk9Zp1Yz7OeV9Yz7Qk9Zp1Yz7Qk9Zp1Yz7Qk9Zp1Yz', 2, true, NOW());
