package com.google.android.exoplayer2.upstream;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public class HttpDataSource$HttpDataSourceException extends DataSourceException {
    /* JADX WARN: Illegal instructions before constructor call */
    public HttpDataSource$HttpDataSourceException(IOException iOException, int i2, int i3) {
        if (i2 == 2000 && i3 == 1) {
            i2 = 2001;
        }
        super(i2, iOException);
    }

    public static HttpDataSource$HttpDataSourceException a(IOException iOException, int i2) {
        int i3;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i3 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i3 = RibbonData.CONTENT_MODE_TEXT;
        } else {
            i3 = (message == null || !com.google.common.base.n.f(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i3 == 2007 ? new HttpDataSource$CleartextNotPermittedException("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", iOException, 2007) : new HttpDataSource$HttpDataSourceException(iOException, i3, i2);
    }
}
