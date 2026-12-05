package in.swiggy.android.tejas.network.providers;

import com.bumptech.glide.f;
import in.swiggy.android.commons.exceptions.HttpConnectionErrorException;
import in.swiggy.android.commons.exceptions.NetworkConnectionException;
import in.swiggy.android.commons.exceptions.Swiggy429InternalErrorException;
import in.swiggy.android.commons.exceptions.SwiggyExpiredTokenException;
import in.swiggy.android.commons.exceptions.SwiggyInternalErrorException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.network.interceptors.v;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    @NotNull
    public static final a Companion = new a(0);
    private static final String TAG = d.class.getSimpleName();

    @NotNull
    private final in.swiggy.android.tejas.network.c networkExceptionHandler;

    public d(in.swiggy.android.payment.dagger.a aVar) {
        this.networkExceptionHandler = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004e A[Catch: Exception -> 0x000f, TryCatch #0 {Exception -> 0x000f, blocks: (B:3:0x0005, B:5:0x0009, B:11:0x001a, B:13:0x0025, B:14:0x0028, B:16:0x0034, B:23:0x0048, B:26:0x0055, B:24:0x004e, B:8:0x0011, B:10:0x0015), top: B:32:0x0005 }] */
    public static final void a(d dVar, Throwable th, io.reactivex.functions.b bVar) {
        Throwable swiggyInternalErrorException;
        dVar.getClass();
        try {
            if (th instanceof SwiggyExpiredTokenException) {
                dVar.networkExceptionHandler.A();
            } else if (th instanceof NetworkConnectionException) {
                dVar.networkExceptionHandler.S();
            }
            String str = TAG;
            w.i(str, "Request failed", th);
            if (!v.s(th)) {
                w.l(str, th);
            }
            Companion.getClass();
            th.getClass();
            if (th instanceof HttpConnectionErrorException) {
                int b = ((HttpConnectionErrorException) th).getB();
                if (b == 403) {
                    swiggyInternalErrorException = new SwiggyInternalErrorException();
                } else if (b == 429) {
                    swiggyInternalErrorException = new Swiggy429InternalErrorException();
                } else if (b != 503) {
                    swiggyInternalErrorException = th;
                } else {
                    swiggyInternalErrorException = new SwiggyInternalErrorException();
                }
            } else {
                swiggyInternalErrorException = th;
            }
            f.h(bVar, swiggyInternalErrorException);
        } catch (Exception e2) {
            String str2 = TAG;
            w.i(str2, "Request failed", e2);
            if (v.s(th)) {
                return;
            }
            w.l(str2, th);
        }
    }
}
