# test_class.py

class Person:
    def __init__(self, name, age):
        self.name = name
        self.age = age
    
    def greet(self):
        print("Hello, my name is", self.name)
        print("I am", self.age, "years old")

person = Person("Alice", 30)
person.greet()

class Student(Person):
    def __init__(self, name, age, grade):
        self.name = name
        self.age = age
        self.grade = grade
    
    def study(self):
        print(self.name, "is studying")
        print("Grade:", self.grade)

student = Student("Bob", 20, "A")
student.greet()
student.study()
