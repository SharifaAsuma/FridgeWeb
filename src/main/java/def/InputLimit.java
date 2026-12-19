package def;

/** 入力チェックの上限値。DBの列の長さに合わせる。 */
public final class InputLimit {

    public static final int MAX_NAME_LENGTH = 100;  // 食材名
    public static final int MAX_STORE_LENGTH = 40;  // 購入店舗
    public static final int MAX_NOTE_LENGTH = 500;  // 備考

    private InputLimit() {
    }
}