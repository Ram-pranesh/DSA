# Write your MySQL query statement below
select round(100 * sum(MIN(order_date) = MIN(customer_pref_delivery_date)) over()/ count(*) over()  , 2)  immediate_percentage
from delivery
group by customer_id limit 1