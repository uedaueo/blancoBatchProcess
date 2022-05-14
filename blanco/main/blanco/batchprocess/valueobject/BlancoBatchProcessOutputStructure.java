package blanco.batchprocess.valueobject;

/**
 * blancoBatchProcess が自動生成するバッチ処理クラスの出力をあらわします。
 */
public class BlancoBatchProcessOutputStructure {
    /**
     * 正常終了時の戻り値。
     *
     * フィールド: [END_SUCCESS]。
     * デフォルト: [&quot;0&quot;]。
     */
    private String fEndSuccess = "0";

    /**
     * バッチ処理例外終了時の戻り値。指定されている場合に BlancoBatchProcessException が生成されます。指定されない場合には BlancoBatchProcessException は生成されません。
     *
     * フィールド: [END_BATCH_PROCESS_EXCEPTION]。
     */
    private String fEndBatchProcessException;

    /**
     * 入力異常終了時の戻り値。
     *
     * フィールド: [END_ILLEGAL_ARGUMENT_EXCEPTION]。
     * デフォルト: [&quot;7&quot;]。
     */
    private String fEndIllegalArgumentException = "7";

    /**
     * 入出力例外終了の戻り値。
     *
     * フィールド: [END_IO_EXCEPTION]。
     * デフォルト: [&quot;8&quot;]。
     */
    private String fEndIoException = "8";

    /**
     * 異常終了時の戻り値。
     *
     * フィールド: [END_ERROR]。
     * デフォルト: [&quot;9&quot;]。
     */
    private String fEndError = "9";

    /**
     * 説明。
     *
     * フィールド: [DESCRIPTION]。
     */
    private String fDescription;

    /**
     * フィールド [END_SUCCESS] の値を設定します。
     *
     * フィールドの説明: [正常終了時の戻り値。]。
     *
     * @param argEndSuccess フィールド[END_SUCCESS]に設定する値。
     */
    public void setEndSuccess(final String argEndSuccess) {
        fEndSuccess = argEndSuccess;
    }

    /**
     * フィールド [END_SUCCESS] の値を取得します。
     *
     * フィールドの説明: [正常終了時の戻り値。]。
     * デフォルト: [&quot;0&quot;]。
     *
     * @return フィールド[END_SUCCESS]から取得した値。
     */
    public String getEndSuccess() {
        return fEndSuccess;
    }

    /**
     * フィールド [END_BATCH_PROCESS_EXCEPTION] の値を設定します。
     *
     * フィールドの説明: [バッチ処理例外終了時の戻り値。指定されている場合に BlancoBatchProcessException が生成されます。指定されない場合には BlancoBatchProcessException は生成されません。]。
     *
     * @param argEndBatchProcessException フィールド[END_BATCH_PROCESS_EXCEPTION]に設定する値。
     */
    public void setEndBatchProcessException(final String argEndBatchProcessException) {
        fEndBatchProcessException = argEndBatchProcessException;
    }

    /**
     * フィールド [END_BATCH_PROCESS_EXCEPTION] の値を取得します。
     *
     * フィールドの説明: [バッチ処理例外終了時の戻り値。指定されている場合に BlancoBatchProcessException が生成されます。指定されない場合には BlancoBatchProcessException は生成されません。]。
     *
     * @return フィールド[END_BATCH_PROCESS_EXCEPTION]から取得した値。
     */
    public String getEndBatchProcessException() {
        return fEndBatchProcessException;
    }

    /**
     * フィールド [END_ILLEGAL_ARGUMENT_EXCEPTION] の値を設定します。
     *
     * フィールドの説明: [入力異常終了時の戻り値。]。
     *
     * @param argEndIllegalArgumentException フィールド[END_ILLEGAL_ARGUMENT_EXCEPTION]に設定する値。
     */
    public void setEndIllegalArgumentException(final String argEndIllegalArgumentException) {
        fEndIllegalArgumentException = argEndIllegalArgumentException;
    }

    /**
     * フィールド [END_ILLEGAL_ARGUMENT_EXCEPTION] の値を取得します。
     *
     * フィールドの説明: [入力異常終了時の戻り値。]。
     * デフォルト: [&quot;7&quot;]。
     *
     * @return フィールド[END_ILLEGAL_ARGUMENT_EXCEPTION]から取得した値。
     */
    public String getEndIllegalArgumentException() {
        return fEndIllegalArgumentException;
    }

    /**
     * フィールド [END_IO_EXCEPTION] の値を設定します。
     *
     * フィールドの説明: [入出力例外終了の戻り値。]。
     *
     * @param argEndIoException フィールド[END_IO_EXCEPTION]に設定する値。
     */
    public void setEndIoException(final String argEndIoException) {
        fEndIoException = argEndIoException;
    }

    /**
     * フィールド [END_IO_EXCEPTION] の値を取得します。
     *
     * フィールドの説明: [入出力例外終了の戻り値。]。
     * デフォルト: [&quot;8&quot;]。
     *
     * @return フィールド[END_IO_EXCEPTION]から取得した値。
     */
    public String getEndIoException() {
        return fEndIoException;
    }

    /**
     * フィールド [END_ERROR] の値を設定します。
     *
     * フィールドの説明: [異常終了時の戻り値。]。
     *
     * @param argEndError フィールド[END_ERROR]に設定する値。
     */
    public void setEndError(final String argEndError) {
        fEndError = argEndError;
    }

    /**
     * フィールド [END_ERROR] の値を取得します。
     *
     * フィールドの説明: [異常終了時の戻り値。]。
     * デフォルト: [&quot;9&quot;]。
     *
     * @return フィールド[END_ERROR]から取得した値。
     */
    public String getEndError() {
        return fEndError;
    }

    /**
     * フィールド [DESCRIPTION] の値を設定します。
     *
     * フィールドの説明: [説明。]。
     *
     * @param argDescription フィールド[DESCRIPTION]に設定する値。
     */
    public void setDescription(final String argDescription) {
        fDescription = argDescription;
    }

    /**
     * フィールド [DESCRIPTION] の値を取得します。
     *
     * フィールドの説明: [説明。]。
     *
     * @return フィールド[DESCRIPTION]から取得した値。
     */
    public String getDescription() {
        return fDescription;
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
        buf.append("blanco.batchprocess.valueobject.BlancoBatchProcessOutputStructure[");
        buf.append("END_SUCCESS=" + fEndSuccess);
        buf.append(",END_BATCH_PROCESS_EXCEPTION=" + fEndBatchProcessException);
        buf.append(",END_ILLEGAL_ARGUMENT_EXCEPTION=" + fEndIllegalArgumentException);
        buf.append(",END_IO_EXCEPTION=" + fEndIoException);
        buf.append(",END_ERROR=" + fEndError);
        buf.append(",DESCRIPTION=" + fDescription);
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
    public void copyTo(final BlancoBatchProcessOutputStructure target) {
        if (target == null) {
            throw new IllegalArgumentException("Bug: BlancoBatchProcessOutputStructure#copyTo(target): argument 'target' is null");
        }

        // No needs to copy parent class.

        // Name: fEndSuccess
        // Type: java.lang.String
        target.fEndSuccess = this.fEndSuccess;
        // Name: fEndBatchProcessException
        // Type: java.lang.String
        target.fEndBatchProcessException = this.fEndBatchProcessException;
        // Name: fEndIllegalArgumentException
        // Type: java.lang.String
        target.fEndIllegalArgumentException = this.fEndIllegalArgumentException;
        // Name: fEndIoException
        // Type: java.lang.String
        target.fEndIoException = this.fEndIoException;
        // Name: fEndError
        // Type: java.lang.String
        target.fEndError = this.fEndError;
        // Name: fDescription
        // Type: java.lang.String
        target.fDescription = this.fDescription;
    }
}
