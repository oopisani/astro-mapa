ALTER TABLE pins
    ALTER COLUMN uap_sighting_datetime TYPE TIMESTAMPTZ USING uap_sighting_datetime AT TIME ZONE 'UTC',
    ALTER COLUMN created_at TYPE TIMESTAMPTZ USING created_at AT TIME ZONE 'UTC',
    ALTER COLUMN observed_at TYPE TIMESTAMPTZ USING observed_at AT TIME ZONE 'UTC';