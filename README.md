
# OOP Finals – University Management System

## Project Overview
This repository contains the final project for Object-Oriented Programming (OOP). It focuses on implementing and refactoring a University Management System using Java and Object-Oriented Programming principles.

---

## Task Checklist

### Implementation Status
- [x] `UniversityEntityOperations.java`
- [x] `RegularUndergrad.java`
- [ ] `GraduateStudent.java`
- [ ] `ExchangeStudent.java`
- [ ] `TeachingAssistant.java`
- [ ] `ExternalAuditor.java`
- [ ] `UniversityLegacySystem.java`

**Progress:** 2 / 7 completed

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

- [ ] External Auditor Enrollment
- [ ] External Auditor Discount

**Contributor:** Angelo

**Time:** 5:00 AM 

**Created Folder:** `Progress - Interface Separated - Working`
- [x] Updated Java files.


---

### December 14, 2026 – Updates

**Time:** 5:00 AM

- [ ] Created useGrant() on `GraduateStudent.java`
- [ ] Created addTotalPayment() on `UniversityEntity.java`
- [ ] Created getTotalPayment() on `UniversityEntity.java`

**Contributor:** Angelo

**Time:** 5:00 AM 


---

## Overall Pending Tasks

### Class Implementation
- [ ] Complete `GraduateStudent.java`.
- [ ] Complete `ExchangeStudent.java`.
- [ ] Complete `TeachingAssistant.java`.
- [ ] Complete `ExternalAuditor.java`.
- [ ] Implement `UniversityLegacySystem.java`.

### Code Refactoring
- [ ] Remove obsolete refactoring files.
- [ ] Review inheritance and polymorphism.
- [ ] Check encapsulation and access modifiers.
- [ ] Remove duplicate attributes and methods.
- [ ] Complete all overridden methods.

### Testing and Finalization
- [ ] Test individual class implementations.
- [ ] Test method overriding and inheritance.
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
| Graduate Student | Pending |
| Exchange Student | Pending |
| Teaching Assistant | Pending |
| External Auditor | Pending |
| University Legacy System | Pending |

---

**Last Updated:** December 13, 2026  
**Project:** OOP Finals – University Management System


