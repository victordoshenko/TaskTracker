// Создание базы данных и пользователя для приложения
db = db.getSiblingDB('tasktracker');

// Создание пользователя для приложения
db.createUser({
  user: 'tasktracker',
  pwd: 'tasktracker123',
  roles: [
    {
      role: 'readWrite',
      db: 'tasktracker'
    }
  ]
});

// Создание коллекций
db.createCollection('users');
db.createCollection('tasks');

print('Database and user created successfully');
