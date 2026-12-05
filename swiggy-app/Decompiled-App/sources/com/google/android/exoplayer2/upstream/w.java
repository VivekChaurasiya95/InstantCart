package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.ParserException;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements i, i0 {
    public static com.caverock.androidsvg.n b(c0 c0Var, androidx.compose.foundation.gestures.k0 k0Var) {
        IOException iOException = (IOException) k0Var.f3388c;
        if (!(iOException instanceof HttpDataSource$InvalidResponseCodeException)) {
            return null;
        }
        int i2 = ((HttpDataSource$InvalidResponseCodeException) iOException).b;
        if (i2 != 403 && i2 != 404 && i2 != 410 && i2 != 416 && i2 != 500 && i2 != 503) {
            return null;
        }
        if (c0Var.a(1)) {
            return new com.caverock.androidsvg.n(1, 300000L);
        }
        if (c0Var.a(2)) {
            return new com.caverock.androidsvg.n(2, 60000L);
        }
        return null;
    }

    public static long d(androidx.compose.foundation.gestures.k0 k0Var) {
        Throwable cause = (IOException) k0Var.f3388c;
        if ((cause instanceof ParserException) || (cause instanceof FileNotFoundException) || (cause instanceof HttpDataSource$CleartextNotPermittedException) || (cause instanceof Loader$UnexpectedLoaderException)) {
            return -9223372036854775807L;
        }
        while (cause != null) {
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).f19484a == 2008) {
                return -9223372036854775807L;
            }
            cause = cause.getCause();
        }
        return Math.min((k0Var.b - 1) * 1000, 5000);
    }

    public int c(int i2) {
        return i2 == 7 ? 6 : 3;
    }

    @Override // com.google.android.exoplayer2.upstream.i
    public j createDataSource() {
        return new z(false);
    }

    @Override // com.google.android.exoplayer2.upstream.i0
    public void a() {
    }
}
