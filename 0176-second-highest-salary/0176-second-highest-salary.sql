# Write your MySQL query statement below
Select max(salary) as SecondHighestSalary
from employee
Where salary <(Select max(salary)from employee)