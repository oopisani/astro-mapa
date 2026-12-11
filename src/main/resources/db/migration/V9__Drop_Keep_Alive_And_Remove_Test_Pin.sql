-- Remove a tabela usada apenas para evitar hibernação no Render
DROP TABLE IF EXISTS keep_alive;

-- Remove o pin de teste inserido manualmente no início
DELETE FROM pins
WHERE name = 'Praia da Armação'
  AND latitude = -27.7436
  AND longitude = -48.5036;