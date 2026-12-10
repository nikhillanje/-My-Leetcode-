# Write your MySQL query statement below
Select c.customer_id
From Customer c
join Product p
on c.product_key = p.product_key
Group by c.customer_id
Having count(distinct c.product_key) = (Select count(*) 
                                        From Product);
