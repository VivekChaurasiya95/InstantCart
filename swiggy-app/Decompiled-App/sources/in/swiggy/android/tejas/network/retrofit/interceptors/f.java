package in.swiggy.android.tejas.network.retrofit.interceptors;

import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.exceptions.HttpConnectionErrorException;
import in.swiggy.android.commons.exceptions.NetworkConnectionException;
import in.swiggy.android.commons.utils.w;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Interceptor {

    @NotNull
    public static final e Companion = new e(0);
    private static final int RETRY_COUNT = 2;

    @NotNull
    private final in.swiggy.android.tejas.network.utils.e networkConnectivityUtils;

    public f(in.swiggy.android.tejas.network.utils.f fVar) {
        this.networkConnectivityUtils = fVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        String name;
        chain.getClass();
        Request request = chain.request();
        if (!((in.swiggy.android.tejas.network.utils.f) this.networkConnectivityUtils).a()) {
            throw new NetworkConnectionException();
        }
        if (!Intrinsics.e(request.getMethod(), APIConstants.HTTP_REQUEST_TYPE_GET)) {
            return chain.proceed(request);
        }
        Response responseProceed = chain.proceed(request);
        int i2 = 1;
        while (!responseProceed.getIsSuccessful() && i2 < 2) {
            if (f.class.isAnonymousClass()) {
                name = f.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = f.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, "Request is not successful - " + i2);
            i2++;
            responseProceed.close();
            responseProceed = chain.proceed(request);
        }
        if (responseProceed.getIsSuccessful()) {
            return responseProceed;
        }
        throw new HttpConnectionErrorException(responseProceed.getCode());
    }
}
