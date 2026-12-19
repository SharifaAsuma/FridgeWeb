package def;

/** 画面に返すメッセージ文言の定数。 */
public final class Message {

    // ---- 404 Not Found 系 ----
    public static final String API_NOT_FOUND = "APIが見つかりません";
    public static final String ITEM_NOT_FOUND = "食材が見つかりません";
    public static final String UPDATE_TARGET_NOT_FOUND = "更新対象が見つかりませんでした";
    public static final String DELETE_TARGET_NOT_FOUND = "削除対象が見つかりませんでした";
    public static final String TARGET_NOT_FOUND = "対象が見つかりませんでした";

    // ---- 400 Bad Request 系(入力チェック) ----
    public static final String NAME_TOO_LONG = "食材名は" + InputLimit.MAX_NAME_LENGTH + "文字以内で入力してください。";
    public static final String STORE_TOO_LONG = "購入店舗は" + InputLimit.MAX_STORE_LENGTH + "文字以内で入力してください。";
    public static final String NOTE_TOO_LONG = "備考は" + InputLimit.MAX_NOTE_LENGTH + "文字以内で入力してください。";

    // ---- 500 Internal Server Error 系 ----
    public static final String DB_ERROR = "データベースでエラーが発生しました。時間をおいて再度お試しください。";
    public static final String UNEXPECTED_ERROR = "予期しないエラーが発生しました。";

    private Message() {
    }
}