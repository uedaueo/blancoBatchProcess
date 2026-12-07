package blanco.sample.batchprocess;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Paths;

public class Sample2BatchProcessTest {

    @Test
    public void testCorrect() {
        String cmdClass = "blanco.sample.batchprocess.Sample2BatchProcess";
        // 1. 実行中のJavaコマンドのパスを取得
        String javaBin = Paths.get(System.getProperty("java.home"), "bin", "java").toString();

        // 2. 現在のクラスパスを取得（依存ライブラリやビルド出力先がすべて含まれる）
        String currentClasspath = System.getProperty("java.class.path");

        // 3. "-cp" オプションにクラスパスを渡して子プロセスを構築
        ProcessBuilder pb = new ProcessBuilder(
                javaBin,
                "-cp",
                currentClasspath,
                cmdClass,
                "-require=Required field",
                "-field_int_req=123",
                "-field_long_req=456",
                "-field_decimal_req=123.456",
                "-field_boolean_req=true"
        );

        pb.inheritIO();

        try {
            Process process = pb.start();
            int exitCode = process.waitFor();
            System.out.println("終了コード: " + exitCode);
            assertEquals(exitCode, Sample2BatchProcess.END_SUCCESS);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testLackOfRequiredArgumant() {
        String cmdClass = "blanco.sample.batchprocess.Sample2BatchProcess";
        // 1. 実行中のJavaコマンドのパスを取得
        String javaBin = Paths.get(System.getProperty("java.home"), "bin", "java").toString();

        // 2. 現在のクラスパスを取得（依存ライブラリやビルド出力先がすべて含まれる）
        String currentClasspath = System.getProperty("java.class.path");

        // 3. "-cp" オプションにクラスパスを渡して子プロセスを構築
        ProcessBuilder pb = new ProcessBuilder(
                javaBin,
                "-cp",
                currentClasspath,
                cmdClass,
                "-require=Required field",
                "-field_int_req=123",
                "-field_long_req=456",
                "-field_decimal_req=123.456"
        );

        pb.inheritIO();

        try {
            Process process = pb.start();
            int exitCode = process.waitFor();
            System.out.println("終了コード: " + exitCode);
            assertEquals(exitCode, Sample2BatchProcess.END_ILLEGAL_ARGUMENT_EXCEPTION);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testIllegalArgument() {
        String cmdClass = "blanco.sample.batchprocess.Sample2BatchProcess";
        // 1. 実行中のJavaコマンドのパスを取得
        String javaBin = Paths.get(System.getProperty("java.home"), "bin", "java").toString();

        // 2. 現在のクラスパスを取得（依存ライブラリやビルド出力先がすべて含まれる）
        String currentClasspath = System.getProperty("java.class.path");

        // 3. "-cp" オプションにクラスパスを渡して子プロセスを構築
        ProcessBuilder pb = new ProcessBuilder(
                javaBin,
                "-cp",
                currentClasspath,
                cmdClass,
                "-require=Required field",
                "-field_int_req=123",
                "-field_long_req=456",
                "-field_decimal_req=Unparsable",
                "-field_boolean_req=false"
        );

        pb.inheritIO();

        try {
            Process process = pb.start();
            int exitCode = process.waitFor();
            System.out.println("終了コード: " + exitCode);
            assertEquals(exitCode, Sample2BatchProcess.END_ILLEGAL_ARGUMENT_EXCEPTION);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
