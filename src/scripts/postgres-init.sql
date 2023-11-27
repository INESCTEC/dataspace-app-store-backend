DROP DATABASE IF EXISTS energyappbackend;
DROP USER IF EXISTS "energy-app-backend";
CREATE DATABASE IF NOT EXISTS energyappbackend;
CREATE USER IF NOT EXISTS "energy-app-backend"
WITH ENCRYPTED PASSWORD 'Energy_app_backend_db_2023';
GRANT ALL PRIVILEGES ON DATABASE energyappbackend TO "energy-app-backend";