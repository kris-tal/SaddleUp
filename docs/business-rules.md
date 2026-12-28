## Business Rules

### Reservation Time Slots

Riding lessons are booked in fixed 60-minute time slots starting on the hour. A horse and a rider can each have only one active reservation per time slot.

---

### Stable Opening Hours

Stable owners define opening hours for each day of the week or mark a day as closed. Reservations must fall entirely within the stable's opening hours.

---

### Booking Time Limits

Reservations can be made at least one hour and no more than 30 days before the lesson starts.

---

### Reservation Cancellation

Riders can cancel their reservations up to one hour before the lesson starts. Cancelled reservations remain in the reservation history, and their time slots become available again.

---

### Horse Unavailability

Stable owners can mark horses as temporarily unavailable. Existing reservations that overlap with an unavailability period are automatically cancelled, and new reservations are blocked during that period. The cancellation time limit does not apply to automatic cancellations.

---

### Membership Removal

Removing a stable member automatically cancels all their upcoming reservations at that stable. Reservation history remains unaffected.

---

### Horse Assignment

New stable members cannot book any horses until the stable owner grants them permission. Members can only book horses assigned to them. Revoking permission automatically cancels the member's upcoming reservations for that horse.

---

### Horse Removal

Removed horses are marked as deleted rather than permanently removed from the database. Their upcoming reservations are automatically cancelled, while historical reservations are preserved. Removed horses are no longer available for booking.

---

### Account Blocking

Blocked accounts cannot log in, and all active sessions are invalidated. Blocking a rider cancels their upcoming reservations. Blocking a stable owner hides their stable from the directory, prevents new reservations, and cancels all upcoming reservations at that stable. Reservation history and memberships are preserved.

---

### Stable Discoverability

A stable is automatically created when a stable owner registers and is hidden from the directory by default. Its name, location, description, and contact information must be provided before it can be listed. Hiding a stable does not affect existing memberships or reservations.

---

### Membership Requests

Riders can have only one pending membership request per stable. Existing members cannot submit new requests. Riders can reapply after a request is rejected or their membership is removed.

---

### Opening Hours Changes

Changes to a stable's opening hours automatically cancel any upcoming reservations that fall outside the updated schedule. Historical reservations remain unchanged.

---

### Time Zone

All stables operate in the Europe/Warsaw time zone. Opening hours are defined in local time, while reservation timestamps are stored in UTC.

---

### User Accounts

Each account has a unique email address and exactly one role. Users log in using their email address and password. Each stable owner manages one stable, which is automatically created during registration. Administrator accounts cannot be created through public registration.

---

### User Profile

User profiles contain a first name, last name, email address, and an optional phone number. Users can update their name and phone number. Email addresses and account roles cannot be changed.

---

### Horse Profile

Horse profiles contain a name, sex, and optional information about breed, birth year, and description. Stable owners can update these details.
