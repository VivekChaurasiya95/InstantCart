package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface j extends g {
    void C(q qVar);

    void close();

    Uri getUri();

    default Map k() {
        return Collections.EMPTY_MAP;
    }

    long u(m mVar);
}
