-- Requires superuser or appropriate privileges.
create extension if not exists unaccent;

-- Expression index for prefix search on lower(unaccent(name))
create index if not exists idx_manga_name_unaccent_lower
  on manga (lower(unaccent(name)));
