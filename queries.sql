-- 1
select * from accounts 
where 
	status='active'
	and opened_at  > '2024-01-01'
order by opened_at;

--2
select c.full_name, a.account_type, a.currency, a.status from clients c 
left join accounts a on c.client_id =a.client_id;

--3
with av_accounts AS (
	select a.client_id as client_id, count(1) as count_acc from accounts a
	group by a.client_id
)
select c.full_name,
case 
	when av_accounts.count_acc is null then 0
	else av_accounts.count_acc
end
from clients c
left join av_accounts on av_accounts.client_id=c.client_id;

--4
with av_accounts AS (
	select a.client_id as client_id, count(1) as count_acc 
	from accounts a
	where a.status='active'
	group by a.client_id
)
select c.full_name,
av_accounts.count_acc as count_acc
from clients c
left join av_accounts on av_accounts.client_id=c.client_id
where count_acc > 2

--5
with bank as (
	select a.account_id, t.amount, t.txn_type from accounts a
	left join transactions t 
		on  t.account_id=a.account_id 
			and t.txn_type in ('deposit', 'transfer_in')
)
select * from (
	select bank.account_id, sum(bank.amount) as sum_amount 
	from bank 
	group by bank.account_id
)
where sum_amount > (select avg(bank.amount) from bank);

--6
with all_tr as (
	select a.client_id, 
	case 
		when t.txn_type='deposit' then sum(t.amount)
		when t.txn_type='withdrawal' then sum(-1 * t.amount)
		when t.txn_type='transfer_in' then sum(t.amount)
		when t.txn_type='transfer_out' then sum(-1 * t.amount)
	end as amount
	from accounts a
	inner join transactions t 
		on  t.account_id=a.account_id
			and t.txn_date between '2023-01-01' and '2025-12-31'
	group by a.client_id, t.txn_type 
),
data as (
	select at.client_id, sum(at.amount) as amount 
	from all_tr at 
	group by at.client_id
	order by amount desc 
	limit 5
)
select data.client_id, c.full_name, data.amount from data
left join clients c on data.client_id=c.client_id ;


--7
with data as (
	select c.client_id, c.full_name, count(1) as count_tr from accounts a 
	inner join transactions t 
		on  t.account_id=a.account_id
			and t.txn_date >= now() - interval '90 days'
	left join clients c on c.client_id=a.client_id 
	group by c.client_id, c.full_name
)
select 
	data.client_id, 
	data.full_name,
	case 
		when data.count_tr = 0 then 'inactive'
		when data.count_tr between 1 and 5 then 'low'
		when data.count_tr between 6 and 20 then 'medium'
		when data.count_tr > 20 then 'high'
	end as activity
from data

--8
SELECT 
    l.loan_id,
    l.client_id,
    l.principal,
    SUM(lp.amount) AS total_paid,
    ROUND(SUM(lp.amount) / l.principal * 100, 2) AS percentage
FROM loans l
LEFT JOIN loan_payments lp 
    ON lp.loan_id = l.loan_id 
    AND lp.status = 'success'
GROUP BY l.loan_id, l.client_id, l.principal
HAVING SUM(lp.amount) < l.principal * 0.5
ORDER BY l.loan_id;

--9
select c2.full_name, a.account_id, c.expires_at  from cards c 
left join accounts a on a.account_id=c.account_id 
left join clients c2 on c2.client_id=a.client_id 
where c.status='active';

--10
with data AS(
	select 
		a.account_id, 
		case 
			when t.txn_type='withdrawal' then t.amount
			when t.txn_type='transfer_out' then t.amount
			when t.txn_type='fee' then t.amount
			else 0
		end as withdrawal
	from accounts a 
	left join transactions t on t.account_id=a.account_id 
)
select data.account_id, count(1) as operations, sum(data.withdrawal) as withdrawals 
from data 
group by data.account_id;