-- Run once on an existing project database before starting the updated app.
-- Skip on a fresh database where Hibernate creates the status_history table.
BEGIN;

ALTER TABLE status_history
    ALTER COLUMN old_status DROP NOT NULL;

ALTER TABLE status_history
    ALTER COLUMN date_updated TYPE timestamp
    USING date_updated::timestamp;

ALTER TABLE status_history
    ALTER COLUMN date_updated SET NOT NULL;

ALTER TABLE status_history
    ADD COLUMN IF NOT EXISTS resolution varchar(255);

COMMIT;
