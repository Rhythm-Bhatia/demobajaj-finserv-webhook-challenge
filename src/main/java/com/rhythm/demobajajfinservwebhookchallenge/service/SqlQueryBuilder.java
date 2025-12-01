package com.rhythm.demobajajfinservwebhookchallenge.service;

import org.springframework.stereotype.Service;

@Service
public class SqlQueryBuilder {

    public String buildSqlQuery() {
        return """
                SELECT\s
                        d.DEPARTMENT_NAME,
                        ROUND(AVG(DATE_PART('year', AGE(CURRENT_DATE, e.DOB)) +\s
                                  DATE_PART('month', AGE(CURRENT_DATE, e.DOB))/12.0), 2) AS AVERAGE_AGE,
                        STRING_AGG(e.FIRST_NAME || ' ' || e.LAST_NAME, ', ') AS EMPLOYEE_LIST
                    FROM EMPLOYEE e
                    INNER JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID
                    WHERE e.EMP_ID IN (
                        SELECT DISTINCT p.EMP_ID
                        FROM PAYMENTS p
                        WHERE p.AMOUNT > 70000
                    )
                    GROUP BY d.DEPARTMENT_ID, d.DEPARTMENT_NAME
                    ORDER BY d.DEPARTMENT_ID DESC
                    LIMIT 10;
            """.trim();
    }
}
