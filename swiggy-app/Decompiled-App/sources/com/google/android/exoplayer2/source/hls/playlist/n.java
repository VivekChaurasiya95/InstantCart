package com.google.android.exoplayer2.source.hls.playlist;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n implements com.google.android.exoplayer2.offline.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18565a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18566c;

    public n(String str, List list, boolean z) {
        this.f18565a = str;
        this.b = Collections.unmodifiableList(list);
        this.f18566c = z;
    }
}
