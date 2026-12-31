# Manual test checklist

Run the program with `run.bat` (Windows) or `./run.sh` (macOS/Linux).

Use fictional test information only.

1. **Register:** choose `1`; enter `Asha Demo`, `asha.demo@example.com`, `Human Resources`, and `35000`.
   - Expected: success message and an assigned ID.
2. **List:** choose `2`.
   - Expected: the new record appears in the table.
3. **Find:** choose `5`; enter the assigned ID.
   - Expected: the matching employee appears.
4. **Update:** choose `3`; enter the ID and new values.
   - Expected: updated details appear when listing.
5. **Duplicate email:** try registering another employee with the same email.
   - Expected: a validation message; no duplicate record is added.
6. **Invalid email:** try an email without a valid address format.
   - Expected: a validation message.
7. **Delete cancellation:** choose `4`; enter an ID; type `NO`.
   - Expected: deletion is cancelled and the record remains.
8. **Delete confirmation:** repeat and type `YES`.
   - Expected: the record is removed.
9. **Persistence:** register a record, exit, restart the app, and list employees.
   - Expected: the record remains available.
10. **Empty list:** delete all test records and list again.
    - Expected: a friendly empty-state message.

Record what you actually tested and note any issue you find. Do not claim a test passed unless you ran it.
