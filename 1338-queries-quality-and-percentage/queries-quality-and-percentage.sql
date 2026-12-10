# Write your MySQL query statement below
select query_name,


round(sum(rating/position)/count(*),2) quality,
round( sum(rating<3)*100/count(*),2 ) poor_query_percentage 
from queries
group by query_name