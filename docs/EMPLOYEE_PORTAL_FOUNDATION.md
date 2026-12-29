# Gokul Snacks Employee Portal — implementation boundary

## App-side work completed without company data
- Responsive employee dashboard UI for Salary Details, Monthly Payslip, PF Details, Attendance, Leave, and My Profile.
- All private modules remain visibly locked; no fabricated salary, PF, attendance, or profile records are shown.
- Existing employee form remains presentation-only and does not send or store the submitted information.

## Backend contract after provider setup
1. POST /v1/employee/otp/request — validate phone, rate-limit by IP and phone, create an expiring one-time challenge, and dispatch through an approved SMS provider. Employee ID alone is never authentication.
2. POST /v1/employee/otp/verify — verify challenge server-side, enforce expiry and attempt limits, then issue a short-lived session.
3. GET /v1/employee/me — resolve the authenticated employee from an approved roster.
4. GET /v1/employee/payroll?month=YYYY-MM — return only that employee's authorized payslip.
5. GET /v1/employee/pf and GET /v1/employee/attendance — enforce server-side employee-to-record authorization.

## Company/owner inputs still required
- Approved roster mapping Employee ID to verified registered mobile number.
- Payroll/payslip and PF source; attendance and leave source if those modules must show live records.
- Approved OTP/SMS provider and credentials. No paid service or billing is enabled without permission.
- Production hosting/Firebase configuration and owner approval for secret storage.

## Security requirements
- Never hard-code employee IDs, phone numbers, OTPs, salary, or PF data in public app assets.
- Never trust client-supplied name or Employee ID as proof of identity.
- Store OTP challenges server-side with expiry; rate-limit requests and verification attempts.
- Use HTTPS, short-lived sessions, server-side authorization on every private endpoint, and avoid logging OTPs or payroll payloads.
- Never expose private employee data in public/static website assets or client-side JavaScript.

## Current status
This is an app-side UI foundation and documented API contract, not a live OTP/backend integration. Real authentication and private records remain disabled until the required provider and company data are supplied.