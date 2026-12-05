package in.swiggy.android.tejas.network.utils;

import in.swiggy.android.commons.utils.w;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.u;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    @NotNull
    public static final m INSTANCE = new m();

    @NotNull
    public static final String TAG = "NetworkInterceptorsUtils";

    private m() {
    }

    public static void a(OkHttpClient.Builder builder) {
        builder.getClass();
        try {
            List<Interceptor> listInterceptors = builder.interceptors();
            listInterceptors.getClass();
            Iterator it = u.j(listInterceptors).iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    it.remove();
                }
            }
        } catch (Exception e2) {
            w.l(TAG, e2);
        }
    }
}
