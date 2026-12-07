package blanco.sample.batchprocess;

import java.io.IOException;
import java.math.BigDecimal;

import blanco.sample.batchprocess.valueobject.Sample2ProcessInput;

/**
 * Batch process class [Sample2BatchProcess].
 *
 * <P>Example of a batch processing call.</P>
 * <code>
 * java -classpath (classpath) blanco.sample.batchprocess.Sample2BatchProcess -help
 * </code>
 */
public class Sample2BatchProcess {
    /**
     * Normal end.
     */
    public static final int END_SUCCESS = 0;

    /**
     * Termination due to abnormal input. In the case that java.lang.IllegalArgumentException is raised internally.
     */
    public static final int END_ILLEGAL_ARGUMENT_EXCEPTION = 97;

    /**
     * Termination due to I/O exception. In the case that java.io.IOException is raised internally.
     */
    public static final int END_IO_EXCEPTION = 98;

    /**
     * Abnormal end. In the case that batch process fails to start or java.lang.Error or java.lang.RuntimeException is raised internally.
     */
    public static final int END_ERROR = 99;

    /**
     * The entry point when executed from the command line.
     *
     * @param args Agruments inherited from the console.
     */
    public static final void main(final String[] args) {
        final Sample2BatchProcess batchProcess = new Sample2BatchProcess();

        // Arguments for batch process.
        final Sample2ProcessInput input = new Sample2ProcessInput();

        boolean isNeedUsage = false;
        boolean isFieldRequireProcessed = false;
        boolean isFieldFieldIntReqProcessed = false;
        boolean isFieldFieldLongReqProcessed = false;
        boolean isFieldFieldDecimalReqProcessed = false;
        boolean isFieldFieldBooleanReqProcessed = false;

        // Parses command line arguments.
        for (int index = 0; index < args.length; index++) {
            String arg = args[index];
            if (arg.startsWith("-require=")) {
                input.setRequire(arg.substring(9));
                isFieldRequireProcessed = true;
            } else if (arg.startsWith("-dispstr=")) {
                input.setDispstr(arg.substring(9));
            } else if (arg.startsWith("-normalparam=")) {
                input.setNormalparam(arg.substring(13));
            } else if (arg.startsWith("-field_int_req=")) {
                try {
                    input.setFieldIntReq(Integer.parseInt(arg.substring(15)));
                } catch (NumberFormatException e) {
                    System.out.println("Sample2BatchProcess: Failed to start the process. Tried to parse the field [field_int_req] of the input parameter[input] as a number (int), but it failed.: " + e.toString());
                    System.exit(END_ILLEGAL_ARGUMENT_EXCEPTION);
                }
                isFieldFieldIntReqProcessed = true;
            } else if (arg.startsWith("-field_int=")) {
                try {
                    input.setFieldInt(Integer.parseInt(arg.substring(11)));
                } catch (NumberFormatException e) {
                    System.out.println("Sample2BatchProcess: Failed to start the process. Tried to parse the field [field_int] of the input parameter[input] as a number (int), but it failed.: " + e.toString());
                    System.exit(END_ILLEGAL_ARGUMENT_EXCEPTION);
                }
            } else if (arg.startsWith("-field_long_req=")) {
                try {
                    input.setFieldLongReq(Long.parseLong(arg.substring(16)));
                } catch (NumberFormatException e) {
                    System.out.println("Sample2BatchProcess: Failed to start the process. Tried to parse the field [field_long_req] of the input parameter[input] as a number (long), but it failed.: " + e.toString());
                    System.exit(END_ILLEGAL_ARGUMENT_EXCEPTION);
                }
                isFieldFieldLongReqProcessed = true;
            } else if (arg.startsWith("-field_long=")) {
                try {
                    input.setFieldLong(Long.parseLong(arg.substring(12)));
                } catch (NumberFormatException e) {
                    System.out.println("Sample2BatchProcess: Failed to start the process. Tried to parse the field [field_long] of the input parameter[input] as a number (long), but it failed.: " + e.toString());
                    System.exit(END_ILLEGAL_ARGUMENT_EXCEPTION);
                }
            } else if (arg.startsWith("-field_decimal_req=")) {
                try {
                    input.setFieldDecimalReq(new BigDecimal(arg.substring(19)));
                } catch (NumberFormatException e) {
                    System.out.println("Sample2BatchProcess: Failed to start the process. Tried to parse the field [field_decimal_req] of the input parameter[input] as a number (decimal), but it failed.: " + e.toString());
                    System.exit(END_ILLEGAL_ARGUMENT_EXCEPTION);
                }
                isFieldFieldDecimalReqProcessed = true;
            } else if (arg.startsWith("-field_decimal=")) {
                try {
                    input.setFieldDecimal(new BigDecimal(arg.substring(15)));
                } catch (NumberFormatException e) {
                    System.out.println("Sample2BatchProcess: Failed to start the process. Tried to parse the field [field_decimal] of the input parameter[input] as a number (decimal), but it failed.: " + e.toString());
                    System.exit(END_ILLEGAL_ARGUMENT_EXCEPTION);
                }
            } else if (arg.startsWith("-field_boolean_req=")) {
                input.setFieldBooleanReq(Boolean.valueOf(arg.substring(19)).booleanValue());
                isFieldFieldBooleanReqProcessed = true;
            } else if (arg.startsWith("-field_boolean=")) {
                input.setFieldBoolean(Boolean.valueOf(arg.substring(15)).booleanValue());
            } else if (arg.equals("-?") || arg.equals("-help")) {
                usage();
                System.exit(END_SUCCESS);
            } else {
                System.out.println("Sample2BatchProcess: The input parameter[" + arg + "] was ignored.");
                isNeedUsage = true;
            }
        }

        if (isNeedUsage) {
            usage();
        }

        if( isFieldRequireProcessed == false) {
            System.out.println("Sample2BatchProcess: Failed to start the process. The required field value[require] in the input parameter[input] is not set to a value.");
            System.exit(END_ILLEGAL_ARGUMENT_EXCEPTION);
        }
        if( isFieldFieldIntReqProcessed == false) {
            System.out.println("Sample2BatchProcess: Failed to start the process. The required field value[field_int_req] in the input parameter[input] is not set to a value.");
            System.exit(END_ILLEGAL_ARGUMENT_EXCEPTION);
        }
        if( isFieldFieldLongReqProcessed == false) {
            System.out.println("Sample2BatchProcess: Failed to start the process. The required field value[field_long_req] in the input parameter[input] is not set to a value.");
            System.exit(END_ILLEGAL_ARGUMENT_EXCEPTION);
        }
        if( isFieldFieldDecimalReqProcessed == false) {
            System.out.println("Sample2BatchProcess: Failed to start the process. The required field value[field_decimal_req] in the input parameter[input] is not set to a value.");
            System.exit(END_ILLEGAL_ARGUMENT_EXCEPTION);
        }
        if( isFieldFieldBooleanReqProcessed == false) {
            System.out.println("Sample2BatchProcess: Failed to start the process. The required field value[field_boolean_req] in the input parameter[input] is not set to a value.");
            System.exit(END_ILLEGAL_ARGUMENT_EXCEPTION);
        }

        int retCode = batchProcess.execute(input);

        // Returns the exit code.
        // Note: Please note that calling System.exit().
        System.exit(retCode);
    }

    /**
     * A method to describe the specific batch processing contents.
     *
     * This method is used to describe the actual process.
     *
     * @param input Input parameters for batch process.
     * @return The exit code for batch process. Returns one of the values END_SUCCESS, END_ILLEGAL_ARGUMENT_EXCEPTION, END_IO_EXCEPTION, END_ERROR正常終了の場合は0。
     * @throws IOException If an I/O exception occurs.
     * @throws IllegalArgumentException If an invalid input value is found.
     */
    public int process(final Sample2ProcessInput input) throws IOException, IllegalArgumentException {
        // Checks the input parameters.
        validateInput(input);

        // If you get a compile error at this point, You may be able to solve it by implementing a Sample2Process interface and creating an Sample2ProcessImpl class in package blanco.sample.batchprocess.
        final Sample2Process process = new Sample2ProcessImpl();

        // Executes the main body of the process.
        final int retCode = process.execute(input);

        return retCode;
    }

    /**
     * The entry point for instantiating a class and running a batch.
     *
     * This method provides the following specifications.
     * <ul>
     * <li>Checks the contents of the input parameters of the method.
     * <li>Catches exceptions such as IllegalArgumentException, RuntimeException, Error, etc. and converts them to return values.
     * </ul>
     *
     * @param input Input parameters for batch process.
     * @return The exit code for batch process. Returns one of the values END_SUCCESS, END_ILLEGAL_ARGUMENT_EXCEPTION, END_IO_EXCEPTION, END_ERROR正常終了の場合は0。
     * @throws IllegalArgumentException If an invalid input value is found.
     */
    public final int execute(final Sample2ProcessInput input) throws IllegalArgumentException {
        try {
            System.out.println("Sample2BatchProcess: begin");

            // Executes the main body of the batch process.
            int retCode = process(input);

            System.out.println("Sample2BatchProcess: end (" + retCode + ")");
            return retCode;
        } catch (IllegalArgumentException ex) {
            System.out.println("Sample2BatchProcess: An input exception has occurred. Abort the batch process.:" + ex.toString());
            // Termination due to abnormal input.
            return END_ILLEGAL_ARGUMENT_EXCEPTION;
        } catch (IOException ex) {
            System.out.println("Sample2BatchProcess: An I/O exception has occurred. Abort the batch process.:" + ex.toString());
            // Termination due to abnormal input.
            return END_IO_EXCEPTION;
        } catch (RuntimeException ex) {
            System.out.println("Sample2BatchProcess: A runtime exception has occurred. Abort the batch process.:" + ex.toString());
            ex.printStackTrace();
            // Abnormal end.
            return END_ERROR;
        } catch (Error er) {
            System.out.println("Sample2BatchProcess: A runtime exception has occurred. Abort the batch process.:" + er.toString());
            er.printStackTrace();
            // Abnormal end.
            return END_ERROR;
        }
    }

    /**
     * A method to show an explanation of how to use this batch processing class on the stdout.
     */
    public static final void usage() {
        System.out.println("Sample2BatchProcess: Usage:");
        System.out.println("  java blanco.sample.batchprocess.Sample2BatchProcess -require=value1 -dispstr=value2 -normalparam=value3 -field_int_req=value4 -field_int=value5 -field_long_req=value6 -field_long=value7 -field_decimal_req=value8 -field_decimal=value9 -field_boolean_req=value10 -field_boolean=value11");
        System.out.println("    -require");
        System.out.println("      explanation[必須引数のサンプル。]");
        System.out.println("      type[string]");
        System.out.println("      a required parameter");
        System.out.println("    -dispstr");
        System.out.println("      explanation[表示文字列のサンプル。]");
        System.out.println("      type[string]");
        System.out.println("      default value[特に指定が無い場合の文字列]");
        System.out.println("    -normalparam");
        System.out.println("      explanation[必須でもなく、またデフォルトも持たない引数の例。]");
        System.out.println("      type[string]");
        System.out.println("    -field_int_req");
        System.out.println("      type[number(int)]");
        System.out.println("      a required parameter");
        System.out.println("    -field_int");
        System.out.println("      type[number(int)]");
        System.out.println("    -field_long_req");
        System.out.println("      type[number(long)]");
        System.out.println("      a required parameter");
        System.out.println("    -field_long");
        System.out.println("      type[number(long)]");
        System.out.println("    -field_decimal_req");
        System.out.println("      type[number(decimal)]");
        System.out.println("      a required parameter");
        System.out.println("    -field_decimal");
        System.out.println("      type[number(decimal)]");
        System.out.println("    -field_boolean_req");
        System.out.println("      type[boolean]");
        System.out.println("      a required parameter");
        System.out.println("    -field_boolean");
        System.out.println("      type[boolean]");
        System.out.println("    -? , -help");
        System.out.println("      explanation[show the usage.]");
    }

    /**
     * A method to check the validity of input parameters for this batch processing class.
     *
     * @param input Input parameters for batch process.
     * @throws IllegalArgumentException If an invalid input value is found.
     */
    public void validateInput(final Sample2ProcessInput input) throws IllegalArgumentException {
        if (input == null) {
            throw new IllegalArgumentException("BlancoBatchProcessBatchProcess: Failed to start the process. The input parameter[input] was given as null.");
        }
        if (input.getRequire() == null) {
            throw new IllegalArgumentException("Sample2BatchProcess: Failed to start the process. The required field value[require] in the input parameter[input] is not set to a value.");
        }
        if (input.getFieldDecimalReq() == null) {
            throw new IllegalArgumentException("Sample2BatchProcess: Failed to start the process. The required field value[field_decimal_req] in the input parameter[input] is not set to a value.");
        }
    }
}
