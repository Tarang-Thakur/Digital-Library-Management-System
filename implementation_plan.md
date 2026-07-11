# Digital Library Management System - Enhancements Plan

Based on your requests, I will make the following updates to the system.

## Goal Description
1. Allow existing admins to create new admin users.
2. Fix the database date formatting issue where dates are stored as epoch milliseconds (e.g., `1784917800000`) so they appear as readable dates in SQLite.
3. Enable admins to respond to and resolve user queries.

## Proposed Changes

### 1. Admin Creation
*   **Backend:** Add a new endpoint `POST /admin/users/add-admin` in `AdminController`. I will also add a `registerAdmin(User user)` method in `UserService`.
*   **Frontend:** Add an "Add New Admin" button and form to the `admin/users.html` page.

### 2. SQLite Date Formatting Fix
SQLite doesn't have a native `DATE` type, and Hibernate stores `LocalDate` as numeric timestamps by default in SQLite. 
*   **Backend:** I will implement an `AttributeConverter<LocalDate, String>` (a JPA Converter) that automatically converts Java `LocalDate` objects to readable strings (like `YYYY-MM-DD`) when saving to the database, and back to `LocalDate` when reading.

### 3. Query Resolution
*   **Database (Entity):** Add a `response` (String) field to the `Query` entity.
*   **Backend:** Add an endpoint `/admin/queries/resolve/{id}` to allow admins to submit a response and mark the query as `RESOLVED`. Add a new endpoint `/user/my-queries` so users can see the admin's responses to their queries.
*   **Frontend:**
    *   Update `admin/queries.html` to include a "Respond" text area and a "Mark Resolved" button.
    *   Add a new view `user/my-queries.html` (and link it in the User Navigation bar) so users can check if their queries have been answered.

## User Review Required

> [!IMPORTANT]
> Because we are changing how Dates are stored (from numbers to Strings) and adding a new `response` column to `Query`, **the database schema needs to be updated.**
> 
> Since we are using an embedded SQLite database in development, I will delete the existing `library.db` file and let Hibernate recreate it with the correct schema and readable dates. **This means any existing data (books, users you manually created) will be cleared.** Is this acceptable? 

## Open Questions

> [!WARNING]
> 1. Are you okay with clearing the existing `library.db` database to cleanly apply the date formatting and new columns?
> 2. Should any admin be able to delete other admins, or is viewing and adding them sufficient for now?
