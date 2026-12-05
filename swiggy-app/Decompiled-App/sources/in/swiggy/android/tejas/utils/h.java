package in.swiggy.android.tejas.utils;

import java.util.HashMap;
import java.util.Set;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h {

    @NotNull
    public static final h INSTANCE = new h();

    private h() {
    }

    public static HashMap a(HttpUrl httpUrl) {
        Set<String> setQueryParameterNames;
        HashMap map = new HashMap();
        if (httpUrl != null && (setQueryParameterNames = httpUrl.queryParameterNames()) != null) {
            for (String str : setQueryParameterNames) {
                String strQueryParameter = httpUrl.queryParameter(str);
                if (strQueryParameter == null) {
                    strQueryParameter = "";
                }
                map.put(str, strQueryParameter);
            }
        }
        return map;
    }
}
