## Question
> *Why is multiple inheritance not supported with classes in Java? Explain.*

### Viewer's POV
When looking at this question from a viewer's perspective, the first thing to clarify is what **multiple inheritance** actually means—one child inheriting from multiple parents. Right away, a viewer might ask: *why does Java block that for classes when it sounds useful?* Thinking through constructor execution and how a child class initializes its parent makes the **ambiguity** easy to picture.

### Walking Through It
1. **Define multiple inheritance:** A single child class tries to inherit from more than one parent class at the same time.
2. **Trace the `super()` call:** In Java, a child class constructor invokes `super()` to initialize its parent. If two parent classes exist, it becomes ambiguous which parent's constructor or members `super()` refers to.
3. **Spot the diamond shape:** When a child inherits from two parents that share a common ancestor—or when two parents define overlapping members/behavior—the inheritance hierarchy forms a **diamond shape**, leading to the **diamond problem**.
4. **Compare with interfaces:** Java allows multiple inheritance with **interfaces** rather than classes, avoiding that class-level constructor/state ambiguity.

### Final Takeaway
* **What it is:** Multiple inheritance means one child has multiple parents.
* **Why classes don't support it in Java:** It creates an ambiguity problem during the `super()` call from the child class constructor.
* **Diamond problem:** Because this structure forms a diamond shape, the issue is also called the **diamond problem**.
* **How Java handles it:** Interfaces are used for multiple type inheritance instead of classes, avoiding the ambiguity that arises with class inheritance.