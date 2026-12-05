# Write your MySQL query statement below
WITH trips_data AS (
    SELECT
        t.id,
        t.request_at,
        CASE
            WHEN t.status = 'completed' THEN 0
            ELSE 1
        END AS cancelled
    FROM Trips t
    JOIN Users u1
        ON t.client_id = u1.users_id
    JOIN Users u2
        ON t.driver_id = u2.users_id
    WHERE
        u1.banned = 'No' AND
        u2.banned = 'No' AND
        t.request_at BETWEEN '2013-10-01' AND '2013-10-03'
),
daily_data AS (
    SELECT
        request_at,
        ROUND(
            SUM(cancelled) OVER(PARTITION BY request_at) * 1.0 /
            COUNT(*) OVER(PARTITION BY request_at),
            2
        ) AS cancellation_rate,
        ROW_NUMBER() OVER(PARTITION BY request_at ORDER BY id) AS rn
    FROM trips_data
)
SELECT
    request_at AS 'Day',
    cancellation_rate AS 'Cancellation Rate'
FROM daily_data
WHERE rn = 1;