package in.swiggy.android.tejas;

import in.swiggy.android.dagger.j4;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    public static final String MESSAGE_HTTP_EXCEPTION = "exception-transformer-";

    @NotNull
    public static final String TAG = "NetworkExceptionTransformer";

    public static in.swiggy.android.tejas.commons.error.s a(Throwable th) {
        th.getClass();
        if (th instanceof HttpException) {
            HttpException httpException = (HttpException) th;
            if (httpException.code() == 503 || httpException.code() == 403) {
                return new in.swiggy.android.tejas.commons.error.g(7, null, null, null);
            }
            if (httpException.code() == 429) {
                return new in.swiggy.android.tejas.commons.error.o();
            }
        }
        if (th instanceof CancellationException) {
            String message = th.getMessage();
            if (message == null) {
                message = j4.l(MESSAGE_HTTP_EXCEPTION, th);
            }
            return new in.swiggy.android.tejas.commons.error.r(message, th);
        }
        String message2 = th.getMessage();
        if (message2 == null) {
            message2 = j4.l(MESSAGE_HTTP_EXCEPTION, th);
        }
        return new in.swiggy.android.tejas.commons.error.q(message2, null, null, null, th, 14);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((Throwable) obj);
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
