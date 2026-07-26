-- instead of a native enum type
-- Drop the old enum-typed default and the constraint first
ALTER TABLE todo_task DROP CONSTRAINT chk_completion_consistency;
ALTER TABLE todo_task ALTER COLUMN status DROP DEFAULT;

-- Convert column type: enum -> varchar
ALTER TABLE todo_task ALTER COLUMN status TYPE VARCHAR(20) USING status::text;

-- Re-add default as plain varchar
ALTER TABLE todo_task ALTER COLUMN status SET DEFAULT 'ACTIVE';

-- Enforce NOT NULL
ALTER TABLE todo_task ALTER COLUMN status SET NOT NULL;

-- Add the check constraint
ALTER TABLE todo_task ADD CONSTRAINT status_check
  CHECK (status IN ('ACTIVE', 'COMPLETED', 'CANCELLED'));

-- Drop the now-orphaned enum type
DROP TYPE IF EXISTS task_status;