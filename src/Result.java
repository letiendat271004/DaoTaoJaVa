import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Complete the 'gradingStudents' function below.
     *
     * The function is expected to return an INTEGER_ARRAY.
     * The function accepts INTEGER_ARRAY grades as parameter.
     */

    public static List<Integer> gradingStudents(List<Integer> grades) {

        for (int i = 0; i < grades.size(); i++) {

            int grade = grades.get(i);

            // Chỉ làm tròn nếu điểm >= 38
            if (grade >= 38) {

                // Tìm bội số tiếp theo của 5
                int nextMultiple = ((grade / 5) + 1) * 5;

                // Nếu chênh lệch < 3 thì làm tròn
                if (nextMultiple - grade < 3) {
                    grades.set(i, nextMultiple);
                }
            }
        }

        return grades;
    }

}

