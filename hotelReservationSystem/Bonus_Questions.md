
## Design Questions Answers 

### 1) Suppose we put all the functions inside the same service. Is this the recommended approach?

**Short answer:** No, it is not recommended.

**Explanation:**

Putting all functions (room management, user management, booking logic, reporting, validation) inside a single service class leads to a **God Object**. This violates several core design principles:

* **Single Responsibility Principle (SRP)**
  A class should have only one reason to change.
  If one service handles rooms, users, and bookings, changes in any domain affect the same class.

* **Maintainability Issues**
  The class becomes large, hard to read, and error-prone as the system grows.

* **Limited Testability**
  Unit testing becomes difficult because unrelated logic is tightly coupled.

* **Poor Scalability**
  Adding new features (e.g., discounts, cancellation, loyalty programs) increases complexity exponentially.

**Better approach:**

Split responsibilities into focused services:

* `RoomService` → room creation and updates
* `UserService` → user management and balance handling
* `BookingService` → booking rules and availability checks

**Conclusion:**
Using multiple domain-focused services improves readability, testability, and long-term scalability.

---

### 2) In this design, we chose to have a function `setRoom(..)` that should not impact previous bookings. What is another way? What is your recommendation?

**Alternative approach: Versioned or Immutable Domain Objects**

Instead of modifying an existing room using `setRoom(..)`, another approach is:

#### Option 1: Room Versioning

* Treat a room update as **creating a new version** of the room
* Each booking references the room version that was active at booking time
* Older bookings remain linked to the old version

**Pros:**

* Strong historical accuracy
* Full audit trail of changes

**Cons:**

* More complex data model
* Requires version management

---

#### Option 2: Snapshot-Based Booking (Current Design)

* When a booking is created:

  * Make a **deep copy** (snapshot) of the `Room` and `User`
* Store snapshots inside the `Booking`
* Future updates to room price/type do not affect existing bookings

**Pros:**

* Simple and effective
* Clear separation between historical data and current state
* No complex version tracking required

**Cons:**

* Some data duplication (acceptable in most systems)

---

### Recommendation

For a system of this scope, the **snapshot-based approach is the best choice**.

**Justification:**

* Keeps the design simple and easy to understand
* Ensures booking immutability
* Avoids over-engineering
* Matches real-world booking systems where historical accuracy is critical

If the system grows into an enterprise-level solution, **versioning or event sourcing** could be considered, but it is unnecessary at this stage.

---

### Final Thought

The current design balances **correctness, simplicity, and maintainability**, which is ideal for a backend service of this size.
