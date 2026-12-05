package com.google.android.exoplayer2.source.dash.manifest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18323a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f18324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f18325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f18326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f18327f;

    public a(int i2, int i3, ArrayList arrayList, List list, List list2, List list3) {
        this.f18323a = i2;
        this.b = i3;
        this.f18324c = Collections.unmodifiableList(arrayList);
        this.f18325d = Collections.unmodifiableList(list);
        this.f18326e = Collections.unmodifiableList(list2);
        this.f18327f = Collections.unmodifiableList(list3);
    }
}
