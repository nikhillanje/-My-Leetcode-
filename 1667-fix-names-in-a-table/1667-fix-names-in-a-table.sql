# Write your MySQL query statement below
Select user_id,Concat(upper(left(name ,1)),lower(right(name,length(name)-1))) As name
From Users
Order by user_id