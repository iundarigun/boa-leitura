/**
  Sagues principals finalitzades
 */
select name from saga where
    total_main_titles = (select count(*) from book where saga_id = saga.id and saga_main_title is true);



/**
  Sagues principals + complementaries finalitzades
 */
select name from saga where
      total_complementary_titles > 0 and
    (total_main_titles + total_complementary_titles) = (select count(*) from book where saga_id = saga.id);


/**
  Sagues principals finalitzades però amb algun complementari no acabat
 */
select name from saga where
      total_main_titles = (select count(*) from book where saga_id = saga.id and saga_main_title is true)
      and (total_main_titles + total_complementary_titles) != (select count(*) from book where saga_id = saga.id);

/**
  Sagues principals no finalitzades
 */
SELECT s.name, ss.status FROM reading r
INNER JOIN book b ON
    r.book_id = b.id
INNER JOIN public.saga s on
    s.id = b.saga_id
LEFT JOIN saga_status ss on
    s.id = ss.saga_id AND ss.user_id = 1
WHERE
    b.saga_order = 1 AND
    r.user_id = 1 AND
    b.saga_main_title IS TRUE AND
    (ss.status is null or ss.status not in ('FINISHED', 'READ_AS_STANDALONE' , 'DNF'))
group by s.name, ss.status order by s.name;


/**
  Sagues llegides el 2026
 */
SELECT s.name, ss.status FROM reading r
INNER JOIN book b ON
    r.book_id = b.id
INNER JOIN public.saga s on
    s.id = b.saga_id
LEFT JOIN saga_status ss on
    s.id = ss.saga_id AND ss.user_id = 1
WHERE
--     saga_order = 1 AND
    r.user_id = 1 AND
    r.rereading is false and
    b.saga_main_title IS TRUE          AND
    date_part('year', r.date_read) = 2026 AND
    ss.status != 'READ_AS_STANDALONE'
group by s.name, ss.status;

/**
  Sagues iniciades el 2026
 */
SELECT s.name, ss.status FROM reading r
INNER JOIN book b ON
    r.book_id = b.id
INNER JOIN public.saga s on
    s.id = b.saga_id
LEFT JOIN saga_status ss on
    s.id = ss.saga_id AND ss.user_id = 1
WHERE
    b.saga_order = 1 AND
    b.saga_main_title IS TRUE  AND
    r.user_id = 1 AND
    r.rereading is false and
    date_part('year', r.date_read) = 2026 AND
    ss.status != 'READ_AS_STANDALONE' AND
    0 = (select count(*) from reading r1 WHERE r1.book_id = r.book_id AND date_part('year', r1.date_read) < 2026)

union

/**
  Sagues finalitzades el 2025
 */
SELECT s.name, ss.status FROM reading r
INNER JOIN book b ON
    r.book_id = b.id
INNER JOIN public.saga s on s.id = b.saga_id
LEFT JOIN saga_status ss on
    s.id = ss.saga_id AND ss.user_id = 1
WHERE
    r.user_id = 1                      AND
    b.saga_order = s.total_main_titles AND
    b.saga_main_title IS TRUE          AND
    r.rereading is false and
    date_part('year', r.date_read) = 2026;

/**
  Sagues principals iniciades finalitzades el 2026
 */
select * from saga
where 0 < (select count(1) from book
     inner join public.reading r on book.id = r.book_id
     where saga_main_title is true and
          saga_id = saga.id and
          saga_order = 1 and
          r.rereading is false and
        date_part('year', date_read) = 2026) and
    0 < (select count(1) from book
     inner join public.reading r on book.id = r.book_id
     where saga_main_title is true and
         saga_id = saga.id and
         r.rereading is false and
         cast(saga_order as integer) = saga.total_main_titles and
         date_part('year', date_read) = 2026);

