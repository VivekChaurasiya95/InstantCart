package com.google.android.exoplayer2.source.dash.manifest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18359a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f18360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f18361d;

    public h(String str, long j2, ArrayList arrayList, List list) {
        this.f18359a = str;
        this.b = j2;
        this.f18360c = Collections.unmodifiableList(arrayList);
        this.f18361d = Collections.unmodifiableList(list);
    }
}
