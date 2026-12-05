# Write your MySQL query statement below
SELECT s.* FROM Stadium s
WHERE people >= 100
AND (
    EXISTS (
        SELECT 1 FROM Stadium a
        JOIN Stadium b ON b.id = a.id + 1
        WHERE a.id = s.id + 1
            AND b.id = s.id + 2
            AND a.people >= 100
            AND b.people >= 100
    )
    OR EXISTS (
        SELECT 1 FROM Stadium a
        JOIN Stadium b ON b.id = a.id + 2
        WHERE b.id = s.id + 1
            AND a.id = s.id - 1
            AND a.people >= 100
            AND b.people >= 100
    )
    OR EXISTS (
        SELECT 1 FROM Stadium a
        JOIN Stadium b ON b.id = a.id + 1
        WHERE b.id = s.id - 1
            AND a.id = s.id - 2
            AND a.people >= 100
            AND b.people >= 100
    )
)