# Test Cases - PPPL Java Automation Suite

The following table lists all the test cases designed and implemented in this automation test suite.

## 1. Navigation and Content Tests (NAV)
Tested under: `src/test/resources/features/public-flow.feature`

| ID     | Feature / Page | Scenario | Steps | Expected Result |
| ------ | -------------- | -------- | ----- | --------------- |
| NAV-01 | Home | Halaman utama tampil | Open `/` | Hero, logo, and core links are visible. |
| NAV-02 | About | Buka halaman About | Click About link | Navigates to `/about` and shows institution info. |
| NAV-03 | People | Buka halaman Team | Click Team link | Navigates to `/people` and lists researchers/lecturers. |
| NAV-04 | Read and Watch | Buka halaman materi | Click Read and Watch | Navigates to `/read-watch` and shows course material. |
| NAV-05 | Sign In | Buka halaman sign in | Click Sign In link | Navigates to `/signin` and shows Google OAuth login button. |

## 2. Authentication & Access Tests (AUTH)
Tested under: `src/test/resources/features/authentication-access.feature`

| ID      | Page / Portal | Scenario | Steps | Expected Result |
| ------- | ------------- | -------- | ----- | --------------- |
| AUTH-01 | Dashboard | Akses dashboard tanpa login | Direct navigation to `/dashboard` | Client-side JS detects unauthenticated session and redirects to `/signin`. |
| AUTH-02 | Admin Approvals | Akses approval page tanpa login | Direct navigation to `/admin/approvals` | Client-side JS redirects unauthenticated session to `/signin`. |

## 3. Research Request Form Tests (FORM-RES)
Tested under: `src/test/resources/features/research-request.feature`

| ID          | Page / Portal | Scenario | Steps | Expected Result |
| ----------- | ------------- | -------- | ----- | --------------- |
| FORM-RES-01 | Research Portal | Buka form pengajuan | Open `/portal/penelitian` and click "New Form" | Form loads with input fields for student data. |
| FORM-RES-02 | Research Portal | Validasi file non-PDF | Fill valid data, upload `.txt` file, submit | Form rejects submission and shows validation error. |

## 4. Plant Identification Form Tests (FORM-IDN)
Tested under: `src/test/resources/features/plant-identification.feature`

| ID          | Page / Portal | Scenario | Steps | Expected Result |
| ----------- | ------------- | -------- | ----- | --------------- |
| FORM-IDN-01 | Identification | Buka form pengajuan | Open `/portal/identifikasi` and click "New Form" | Form loads with input fields (including sample code & plant family). |
| FORM-IDN-02 | Identification | Validasi file non-PDF | Fill valid data, upload `.txt` file, submit | Form rejects submission and shows validation error. |

## 5. Overtime Request Form Tests (FORM-OVT)
Tested under: `src/test/resources/features/overtime-request.feature`

| ID          | Page / Portal | Scenario | Steps | Expected Result |
| ----------- | ------------- | -------- | ----- | --------------- |
| FORM-OVT-01 | Overtime | Buka form pengajuan | Open `/portal/kerja-lembur` and click "New Form" | Form loads with fields for student and schedule data. |
| FORM-OVT-02 | Overtime | Validasi file non-PDF | Fill valid data, upload `.txt` file, submit | Form rejects submission and shows validation error. |
