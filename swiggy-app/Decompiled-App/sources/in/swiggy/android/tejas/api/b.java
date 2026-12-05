package in.swiggy.android.tejas.api;

import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    private static final String KEY_EMPTY_RESPONSE_VALUE = "KEY_EMPTY_RESPONSE_VALUE";
    private static final String KEY_ERROR_RE_AUTH = "KEY_ERROR_RE_AUTH";
    private static final String KEY_NO_CONTENT = "KEY_NO_CONTENT";
    private static final androidx.core.util.b sNullPair = new androidx.core.util.b(null, null);

    public static androidx.core.util.b a(Response response) {
        if (response.code() == 204) {
            return new androidx.core.util.b(KEY_EMPTY_RESPONSE_VALUE, null);
        }
        return response.code() == 401 ? new androidx.core.util.b(KEY_ERROR_RE_AUTH, null) : sNullPair;
    }
}
