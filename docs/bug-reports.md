# Bug Reports - PPPL Java Automation Suite

The following bug reports document the defects found during test automation development and execution.

---

### BUG-01: Duplicate Method Definitions in TestConfig.java

- **Bug ID**: BUG-01
- **Title**: Duplicate method definitions in `TestConfig.java` preventing compilation
- **Date**: 14 June 2026
- **Environment**: Local Staging (Java 17, Maven 3.x)
- **Severity**: High (Blocker - prevents compiler execution)
- **Priority**: High
- **Preconditions**: Run clean build on the test package
- **Steps to Reproduce**:
  1. Open terminal in `pppl-java-tests` folder.
  2. Run `mvn clean test-compile` or `mvn test`.
- **Expected Result**: Maven compiles all test classes successfully.
- **Actual Result**: Compilation fails with error:
  `method keepBrowserOpen() is already defined in class com.pad2lab.support.TestConfig`
  `method keepBrowserOpenSeconds() is already defined in class com.pad2lab.support.TestConfig`
- **Status**: Fixed (Removed duplicate method definitions at lines 37-43).

---

### BUG-02: Race Condition / Flaky Assertion in Navigation Redirect Step

- **Bug ID**: BUG-02
- **Title**: Flaky assertion on client-side JS redirect to `/signin`
- **Date**: 14 June 2026
- **Environment**: Local Staging (Chrome Browser)
- **Browser**: Google Chrome 149
- **Severity**: Medium (Affects test stability)
- **Priority**: Medium
- **Preconditions**: Chrome driver initialized, user is unauthenticated.
- **Steps to Reproduce**:
  1. Run `mvn test` targeting `authentication-access.feature`.
  2. Scenario navigates directly to `/dashboard`.
  3. Step definition immediately asserts that `driver.getCurrentUrl()` contains `/signin`.
- **Expected Result**: Page redirects to `/signin` and test passes.
- **Actual Result**: Test fails with `AssertionFailedError: expected: <true> but was: <false>`. This happens because Next.js client-side React code takes a brief moment to evaluate the unauthenticated state and execute `router.push("/signin")`. The selenium thread queried the URL immediately before the redirect completed.
- **Status**: Fixed (Implemented explicit `WebDriverWait` in `NavigationSteps.java` to wait for `/signin` URL before asserting).

---

### BUG-03: Missing Client-Side Session Redirect on Form Portals

- **Bug ID**: BUG-03
- **Title**: Unauthenticated users can load and fill forms on `/portal/penelitian` instead of redirecting
- **Date**: 18 June 2026
- **Environment**: Local Staging (Next.js Application running on Docker)
- **Browser**: Google Chrome
- **Severity**: Medium (Security / UX Flow issue)
- **Priority**: Medium
- **Preconditions**: User is logged out.
- **Steps to Reproduce**:
  1. Open Chrome and navigate directly to `http://localhost:3000/portal/penelitian` (or `/portal/identifikasi` / `/portal/kerja-lembur`).
  2. Notice that the page loads successfully (returns HTTP 200).
  3. Click "New Form".
  4. Fill out the student data and upload a PDF.
  5. Click "Submit".
- **Expected Result**: Unauthenticated users should be redirected immediately to `/signin` on page load (same behavior as `/dashboard`).
- **Actual Result**: The page fully loads and lets the user input data. The error is only encountered when clicking "Submit", which queries `/api/penelitian` and returns `401 Unauthorized`.
- **Evidence**: 
  - File: `app/portal/penelitian/page.tsx` is missing the `useEffect` session protection present in `app/dashboard/page.tsx`.
- **Status**: Open.
