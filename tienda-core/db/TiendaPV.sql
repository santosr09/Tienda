CREATE TABLE marca (
	id BIGINT PRIMARY KEY,
	descripcion   VARCHAR(100) NOT NULL,
	status  INTEGER
);

CREATE TABLE categoria (
	id BIGINT PRIMARY KEY,
	descripcion_larga  VARCHAR(100) NOT NULL,
	descripcion_corta  VARCHAR(20) NOT NULL,
	status  INTEGER
);

CREATE TABLE producto_presentacion (
	id BIGINT PRIMARY KEY,
	id_producto BIGINT NOT NULL REFERENCES producto(id),
	nombre VARCHAR(50) NOT NULL, -- pieza, caja, docena, exhibidor
	factor_conversion DECIMAL(3,2) NOT NULL, -- cuántas unidades base representa
	es_base BOOLEAN DEFAULT FALSE,
	status INTEGER
);

CREATE TABLE producto (
	id BIGINT PRIMARY KEY,
	clave   VARCHAR(50) NOT NULL,
	clave_alterna   VARCHAR(50),
	id_categoria BIGINT REFERENCES categoria(id),
	id_marca BIGINT REFERENCES marca(id),
	descripcion VARCHAR(100) NOT NULL,
	unidad_base VARCHAR(20) NOT NULL,
	status INTEGER
);

CREATE TABLE producto_almacen (
	id BIGINT PRIMARY KEY,
	id_producto BIGINT REFERENCES producto(id),
	procentaje_utilidad DECIMAL(5,2),
	existencia_maxima DECIMAL(10,2),
	existencia_minima DECIMAL(10,2),
	existencia_virtual DECIMAL(10,2),
	existencia DECIMAL(10,2),
	precio_ultimo_compra DECIMAL(10,2),
	precio_promedio_ponderado_compra DECIMAL(10,2),
	precio_promedio_simple_compra DECIMAL(10,2),
	precio_venta_minimo DECIMAL(10,2),
	precio_venta_calculado DECIMAL(10,2),
	precio_venta_sugerido DECIMAL(10,2),
	precio_venta DECIMAL(10,2)
);

CREATE TABLE nota_venta (
	id SERIAL PRIMARY KEY,
	fecha_hora VARCHAR(25) NOT NULL,
	cliente VARCHAR(25),
	vendedor VARCHAR(25),
	total_articulos DECIMAL(5,2),
	monto_total DECIMAL(5,2),
	iva DECIMAL(5,2)
);

CREATE TABLE proveedor (
	id BIGINT PRIMARY KEY,
	nombre   VARCHAR(50) NOT NULL,
	descripcion VARCHAR(100),
	direccion   VARCHAR(150),
	telefono1 VARCHAR(10),
	telefono2 VARCHAR(10),
	email VARCHAR(100),
	status INTEGER
);

CREATE TABLE nota_compra (
	id SERIAL PRIMARY KEY,
	id_proveedor BIGINT REFERENCES proveedor(id),
	fecha_hora VARCHAR(25) NOT NULL,
	total_articulos DECIMAL(5,2),
	monto_total DECIMAL(5,2),
	iva DECIMAL(5,2)
);

CREATE TABLE detalle_compra (
	id SERIAL PRIMARY KEY,
	id_nota_compra BIGINT REFERENCES nota_compra(id),
	id_producto BIGINT REFERENCES producto(id),
	id_presentacion BIGINT REFERENCES producto_presentacion(id),
	unidades DECIMAL(5,2),
	monto_total DECIMAL(5,2),
	iva DECIMAL(5,2)
);

CREATE TABLE detalle_venta (
	id SERIAL PRIMARY KEY,
	id_nota_venta BIGINT REFERENCES nota_venta(id),
	id_producto BIGINT REFERENCES producto(id),
	unidades DECIMAL(10,2),
	monto_total DECIMAL(10,2)
);

CREATE TABLE movimiento_inventario (
	id BIGINT PRIMARY KEY,
	id_producto BIGINT NOT NULL REFERENCES producto(id),
	tipo VARCHAR(10) NOT NULL, -- ENTRADA / SALIDA
	cantidad_base DECIMAL(10,2) NOT NULL,
	fecha TIMESTAMP NOT NULL,
	referencia VARCHAR(50), -- compra, venta, ajuste
	id_referencia BIGINT
);

