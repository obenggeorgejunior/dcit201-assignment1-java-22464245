# Question 2: Inheritance – Transport Fares

## 1. Introduction

This question demonstrates the use of inheritance in Java by creating different types of vehicles. The program calculates transport fares based on the type of vehicle and distance travelled.

## 2. Class Hierarchy

The class hierarchy is:

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

The `Vehicle` class is the parent class. Trotro, Taxi and IntercityBus inherit from it. VipBus inherits from IntercityBus.

## 3. Implementation

- **Vehicle:** Contains the common vehicle information and basic fare calculation.
- **Trotro:** Calculates fares using GHS 0.80 per kilometre.
- **Taxi:** Has a fixed capacity of 4 passengers. Air-conditioned taxis charge 20% more.
- **IntercityBus:** Stores the name of the transport company.
- **VipBus:** Charges 1.5 times the normal IntercityBus fare and indicates whether Wi-Fi is available.

The subclasses use `super()` to call parent constructors and `super` to reuse parent methods. The `@Override` annotation is used for overridden methods.

## 4. Testing and Output

The `VehicleTest.java` file creates an array of four different vehicle objects and calculates their fares for a distance of 20 kilometres.

| Vehicle | Fare |
|---|---:|
| Trotro | GHS 21.00 |
| Taxi | GHS 48.00 |
| IntercityBus | GHS 50.00 |
| VipBus | GHS 90.00 |

All four vehicles were successfully compiled and tested.

## 5. Final Method Experiment

I attempted to override `getRegistrationNumber()` in the `Taxi` class.

The compiler produced an error similar to:

```text
getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle
overridden method is final
```

This happens because the `getRegistrationNumber()` method in the Vehicle class was declared `final`.

A final method cannot be overridden by a subclass. This protects the original implementation and ensures that subclasses use the inherited method.

## 6. Conclusion

This assignment helped me understand inheritance, method overriding, the use of `super`, and polymorphism in Java. It also demonstrated how a parent class can provide common features to different subclasses.