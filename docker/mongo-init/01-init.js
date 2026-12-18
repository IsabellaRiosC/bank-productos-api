db = db.getSiblingDB('Tiendapedidos');
db.createCollection('Productos');
db.Productos.createIndex({ codigo: 1 }, { unique: true, name: 'ux_productos_codigo' });
