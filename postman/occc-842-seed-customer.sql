-- OCCC-842 preview test customer. Run against the civil-sdt-pr-971 preview Postgres
-- (database javadatabase, user javapostgres).
-- Routes SDT customer 12341531 to the CMC / civil-service path.
INSERT INTO bulk_customers (bulk_customer_id, sdt_customer_id, version_number, ready_for_alternate_service)
VALUES (1, 12341531, 0, true)
ON CONFLICT (bulk_customer_id) DO UPDATE SET ready_for_alternate_service = true;

INSERT INTO bulk_customer_applications
  (bulk_customer_applications_id, bulk_customer_id, target_application_id, customer_application_id, version_number)
VALUES (1, 1, 1, '12341531', 0)
ON CONFLICT (bulk_customer_applications_id) DO NOTHING;
