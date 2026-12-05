package in.swiggy.android.commons.breadcrumb.network;

import in.swiggy.android.commons.breadcrumb.model.q;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.breadcrumb.a f31875a;

    public a(in.swiggy.android.commons.breadcrumb.a aVar) {
        aVar.getClass();
        this.f31875a = aVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws Exception {
        in.swiggy.android.commons.breadcrumb.a aVar = this.f31875a;
        chain.getClass();
        Request request = chain.request();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Response responseProceed = chain.proceed(request);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            String strEncodedPath = request.getUrl().encodedPath();
            int code = responseProceed.getCode();
            aVar.getClass();
            strEncodedPath.getClass();
            aVar.b(new q(strEncodedPath, code, jCurrentTimeMillis2));
            return responseProceed;
        } catch (Exception e2) {
            String strEncodedPath2 = request.getUrl().encodedPath();
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
            aVar.getClass();
            strEncodedPath2.getClass();
            aVar.b(new q(strEncodedPath2, -1, jCurrentTimeMillis3));
            throw e2;
        }
    }
}
