
# OOP Finals – University Management System

## Project Overview
This repository contains the final project for Object-Oriented Programming (OOP). It focuses on implementing and refactoring a University Management System using Java and Object-Oriented Programming principles.

---

## Task Checklist

### Implementation Status
- [x] `UniversityEntityOperations.java`
- [x] `RegularUndergrad.java`
- [x] `GraduateStudent.java`
- [x] `ExchangeStudent.java`
- [x] `TeachingAssistant.java`
- [x] `ExternalAuditor.java`
- [x] `UniversityLegacySystem.java`

**Progress:** 7 / 7 completed

---

## Development Progress

### December 4, 2026 – Project Initialization
**Created Files:**
- `Refactoring_v1.java`
- `univEntity`

**Updates:**
- [x] Created initial project progress folder.
- [x] Started the first refactoring attempt.
- [x] Removed duplicate variables.
- [ ] Review initial code structure.

**Contributor:** Angelo

---

### December 5, 2026 – Second Refactoring
**Created File:** `Refactoring_v2.java`

**Time:** 8:56 PM

**Updates:**
- [x] Added getter methods.
- [ ] Implement remaining missing getters.
- [x] Marked unfinished implementations with comments.

**Contributor:** Angelo

---

### December 6, 2026 – Student Classes Implementation

**Created Files:**
- `GraduateStudent.java`
- `ExchangeStudent.java`

**Time:** 6:37 PM

**Updates:**
- [x] Followed the general structure of `RegularUndergrad.java`.
- [x] Implemented class-specific differences.
- [x] Complete `updateSpecialAttribute()` in `GraduateStudent.java`.
- [x] Complete `updateSpecialAttribute()` in `ExchangeStudent.java`.
- [x] Remove obsolete `Refactoring_v1.java` and `Refactoring_v2.java`.

**Technical Notes:**
- [x] Review whether `private double discountRate` can be moved into `UniversityEntityOperations.java`.
- [ ] Check for duplicate attributes and unnecessary code repetition.

**Contributor:** Angelo

---

### December 6, 2026 – Teaching Assistant Implementation

**Created File:** `TeachingAssistant.java`

**Time:** 11:42 PM

**Pending Methods:**
- [ ] `applyScholarshipOrGrant()`
- [ ] `issueTranscriptOrRecord()`
- [ ] `approveClearance()`
- [ ] `getRecordSummary()`
- [ ] `SpecialUpdateMenu()`

**Contributor:** Angelo

---

### December 7, 2026 – External Auditor Implementation

**Created File:** `ExternalAuditor.java`

**Time:** 9:50 PM

**Updates:**
- [x] Followed the general structure of `RegularUndergrad.java`.
- [x] Added class-specific differences.
- [x] Complete remaining overridden methods.
- [ ] Review method implementations.
- [x] Ensure consistency with the parent class.

**Contributor:** Angelo

---

### December 8, 2026 – UniversityLegacySystem Implementation

**Created File:** `UniversityLegacySystem.java`

**Time:** 2:30 PM

- [x] Created mainMenu().
- [x] Removed the downcasting in option #1.
- [x] Created listRecords() as a replacement for option #1 downcasting.
- [x] Created registration() for option #2.
- [x] Created createEntity(type,id,name) which returns the specific type of entity.
- [x] Review id checking implementation.
- [x] Review createEntity implementation.
- [x] Option #4 - #7 pending

**Contributor:** Angelo


---

### December 13, 2026 – New Issue found & Revised interface

**Time:** 3:00 AM

- [x] External Auditor Enrollment
- [x] External Auditor Discount

**Contributor:** Angelo

**Time:** 5:00 AM 

**Created Folder:** `Progress - Interface Separated - Working`
- [x] Updated Java files.


---

### December 14, 2026 – Updates

**Time:** 5:00 AM

- [x] Created useGrant() on `GraduateStudent.java`
- [x] Created addTotalPayment() on `UniversityEntity.java`
- [x] Created getTotalPayment() on `UniversityEntity.java`

**Contributor:** Angelo

**Time:** 6:00 PM

- [x] Currently known bugs fixed `existing ID duplicate`
- [x] Created option 5: Drop course
- [x] Removed CourseEnrollment on `ExternalAuditor.java`.
- [x] Updated Special Administrative Update on `ExternalAuditor.java`.
- [x] Moved adding and dropping audited Courses to Special Administrative Update.
- [x] Removed discount on `ExternalAuditor.java`.
- [ ] Final Check.

---

## Overall Pending Tasks

### Class Implementation
- [x] Complete `GraduateStudent.java`.
- [x] Complete `ExchangeStudent.java`.
- [x] Complete `TeachingAssistant.java`.
- [x] Complete `ExternalAuditor.java`.
- [x] Complete `RegularUndergrad.java`.
- [x] Complete `UniversityEntity.java`.
- [x] Implement `UniversitySystemv2.java`.

### Code Refactoring
- [x] Remove obsolete refactoring files.
- [x] Review inheritance and polymorphism.
- [x] Check encapsulation and access modifiers.
- [x] Remove duplicate attributes and methods.
- [x] Complete all overridden methods.

### Testing and Finalization
- [x] Test individual class implementations.
- [x] Test method overriding and inheritance.
- [ ] Test system integration.
- [ ] Fix identified bugs.
- [ ] Perform final code review.

---

## Development Guidelines

- Follow Object-Oriented Programming principles.
- Maintain consistent naming conventions.
- Use appropriate access modifiers.
- Avoid unnecessary code duplication.
- Keep class implementations consistent.
- Document unfinished methods using `TODO` comments.
- Test every completed implementation.

---

## Progress Summary

| Category | Status |
|---|---|
| University Entity Operations | Completed |
| Regular Undergraduate | Completed |
| Graduate Student | Completed |
| Exchange Student | Completed |
| Teaching Assistant | Completed |
| External Auditor | Completed |
| University Legacy System | Completed |

---

**Last Updated:** December 13, 2026  
**Project:** OOP Finals – University Management System


