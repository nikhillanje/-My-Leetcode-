# Write your MySQL query statement below
Select p.product_name , Sum(o.unit) As unit
From Products p
Left Join Orders o
On p.product_id = o.product_id
Where extract(year_month From o.order_date) = 202002
Group By o.product_id
Having Sum(o.unit) >= 100;