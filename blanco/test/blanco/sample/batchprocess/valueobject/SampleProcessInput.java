package blanco.sample.batchprocess.valueobject;

/**
 * An input value object class for the processing class [SampleProcess].
 */
public class SampleProcessInput {
    /**
     * 必須引数のサンプル。
     *
     * フィールド: [require]。
     */
    private String fRequire;

    /**
     * 表示文字列のサンプル。
     *
     * フィールド: [dispstr]。
     * デフォルト: [特に指定が無い場合の文字列]。
     */
    private String fDispstr = "特に指定が無い場合の文字列";

    /**
     * 必須でもなく、またデフォルトも持たない引数の例。
     *
     * フィールド: [normalparam]。
     */
    private String fNormalparam;

    /**
     * フィールド [require] の値を設定します。
     *
     * フィールドの説明: [必須引数のサンプル。]。
     *
     * @param argRequire フィールド[require]に設定する値。
     */
    public void setRequire(final String argRequire) {
        fRequire = argRequire;
    }

    /**
     * フィールド [require] の値を取得します。
     *
     * フィールドの説明: [必須引数のサンプル。]。
     *
     * @return フィールド[require]から取得した値。
     */
    public String getRequire() {
        return fRequire;
    }

    /**
     * フィールド [dispstr] の値を設定します。
     *
     * フィールドの説明: [表示文字列のサンプル。]。
     *
     * @param argDispstr フィールド[dispstr]に設定する値。
     */
    public void setDispstr(final String argDispstr) {
        fDispstr = argDispstr;
    }

    /**
     * フィールド [dispstr] の値を取得します。
     *
     * フィールドの説明: [表示文字列のサンプル。]。
     * デフォルト: [特に指定が無い場合の文字列]。
     *
     * @return フィールド[dispstr]から取得した値。
     */
    public String getDispstr() {
        return fDispstr;
    }

    /**
     * フィールド [normalparam] の値を設定します。
     *
     * フィールドの説明: [必須でもなく、またデフォルトも持たない引数の例。]。
     *
     * @param argNormalparam フィールド[normalparam]に設定する値。
     */
    public void setNormalparam(final String argNormalparam) {
        fNormalparam = argNormalparam;
    }

    /**
     * フィールド [normalparam] の値を取得します。
     *
     * フィールドの説明: [必須でもなく、またデフォルトも持たない引数の例。]。
     *
     * @return フィールド[normalparam]から取得した値。
     */
    public String getNormalparam() {
        return fNormalparam;
    }

    /**
     * Gets the string representation of this value object.
     *
     * <P>Precautions for use</P>
     * <UL>
     * <LI>Only the shallow range of the object will be subject to the stringification process.
     * <LI>Do not use this method if the object has a circular reference.
     * </UL>
     *
     * @return String representation of a value object.
     */
    @Override
    public String toString() {
        final StringBuffer buf = new StringBuffer();
        buf.append("blanco.sample.batchprocess.valueobject.SampleProcessInput[");
        buf.append("require=" + fRequire);
        buf.append(",dispstr=" + fDispstr);
        buf.append(",normalparam=" + fNormalparam);
        buf.append("]");
        return buf.toString();
    }

    /**
     * Copies this value object to the specified target.
     *
     * <P>Cautions for use</P>
     * <UL>
     * <LI>Only the shallow range of the object will be subject to the copying process.
     * <LI>Do not use this method if the object has a circular reference.
     * </UL>
     *
     * @param target target value object.
     */
    public void copyTo(final SampleProcessInput target) {
        if (target == null) {
            throw new IllegalArgumentException("Bug: SampleProcessInput#copyTo(target): argument 'target' is null");
        }

        // No needs to copy parent class.

        // Name: fRequire
        // Type: java.lang.String
        target.fRequire = this.fRequire;
        // Name: fDispstr
        // Type: java.lang.String
        target.fDispstr = this.fDispstr;
        // Name: fNormalparam
        // Type: java.lang.String
        target.fNormalparam = this.fNormalparam;
    }
}
