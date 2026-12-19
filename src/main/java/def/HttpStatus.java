package def;

/** HTTPステータスコードの定数。数字を直接書かず、意味のある名前で参照するために定義する。 */
public final class HttpStatus {

  /** 正常に処理できた */
  public static final int OK = 200;

  /** リクエストの内容(入力データなど)に問題がある */
  public static final int BAD_REQUEST = 400;

  /** 指定されたデータ・ページが存在しない */
  public static final int NOT_FOUND = 404;

  /** サーバー側の予期しない問題(DB障害など) */
  public static final int INTERNAL_SERVER_ERROR = 500;

  /** 定数を置くだけのクラスなので、インスタンス化させない */
  private HttpStatus() {}
}
