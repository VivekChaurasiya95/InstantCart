package com.google.android.exoplayer2.upstream;

import androidx.appcompat.widget.a1;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class HttpDataSource$InvalidResponseCodeException extends HttpDataSource$HttpDataSourceException {
    public final int b;

    public HttpDataSource$InvalidResponseCodeException(int i2, DataSourceException dataSourceException, Map map) {
        super(a1.i(26, i2, "Response code: "), dataSourceException, 2004);
        this.b = i2;
    }
}
