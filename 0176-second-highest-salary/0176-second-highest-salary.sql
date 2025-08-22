# Write your MySQL query statement below
Select(Select distinct salary 
from Employee
Where salary IS NOT NULL
order by salary desc
Limit 1 offset 1) as SecondHighestSalary ;