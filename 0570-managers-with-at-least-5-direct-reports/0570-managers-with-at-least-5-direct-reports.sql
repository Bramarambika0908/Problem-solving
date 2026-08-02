# Write your MySQL query statement below
select e.name 
from Employee as e
join Employee as x
on e.id=x.managerId 
group by x.managerId
having count(x.managerId) >=5