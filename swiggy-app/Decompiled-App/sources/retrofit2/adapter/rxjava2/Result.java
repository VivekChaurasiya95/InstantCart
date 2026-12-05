package retrofit2.adapter.rxjava2;

import com.google.gson.internal.c;
import retrofit2.Response;

/* JADX INFO: loaded from: classes8.dex */
public final class Result<T> {
    private final Throwable error;
    private final Response<T> response;

    private Result(Response<T> response, Throwable th) {
        this.response = response;
        this.error = th;
    }

    public static <T> Result<T> error(Throwable th) {
        if (th != null) {
            return new Result<>(null, th);
        }
        c.s("error == null");
        return null;
    }

    public static <T> Result<T> response(Response<T> response) {
        if (response != null) {
            return new Result<>(response, null);
        }
        c.s("response == null");
        return null;
    }
}
