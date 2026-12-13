-- Jalankan di SQL Editor kalau aplikasi dapat HTTP 401 / 42501 "permission denied".
-- Aman dijalankan berulang kali.
grant usage on schema mobile to anon, authenticated;
grant select, insert, update, delete on all tables in schema mobile to anon, authenticated;
grant usage, select on all sequences in schema mobile to anon, authenticated;
alter default privileges in schema mobile grant select, insert, update, delete on tables to anon, authenticated;
alter default privileges in schema mobile grant usage, select on sequences to anon, authenticated;

alter table mobile.konselor         disable row level security;
alter table mobile.jadwal_konseling disable row level security;

notify pgrst, 'reload schema';

-- Cek: dua baris ini harus true semua
select has_table_privilege('anon', 'mobile.konselor', 'SELECT')         as konselor_ok,
       has_table_privilege('anon', 'mobile.jadwal_konseling', 'SELECT') as jadwal_ok;
