# Write your MySQL query statement below
Select project_id, round(avg(e.experience_years),2) As average_years
From Project p
Join Employee e
On p.employee_id = e.employee_id
Group By p.project_id
