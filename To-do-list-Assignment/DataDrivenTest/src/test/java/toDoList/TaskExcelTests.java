package toDoList;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class TaskExcelTests {

    static Stream<Object[]> loginDataProvider() throws Exception {
        List<Object[]> data = ExcelReader.readExcel("login_data.xlsx");
        return data.stream();
    }

    @ParameterizedTest
    @MethodSource("loginDataProvider")
    void testLoginExcelData(String username, String password, boolean expectedResult) {
        assertNotNull(username);
        assertNotNull(password);
        // Example check: replace with actual login validation if you have one
        boolean loginSuccess = !username.isEmpty() && !password.isEmpty();
        assertEquals(expectedResult, loginSuccess);
    }
}
