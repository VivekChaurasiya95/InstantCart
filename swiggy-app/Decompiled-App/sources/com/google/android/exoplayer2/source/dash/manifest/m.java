package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import com.google.common.collect.ImmutableList;
import com.newrelic.agent.android.util.Constants;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f18372a;
    public final ImmutableList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f18374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f18375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f18376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f18377g;

    public m(o0 o0Var, List list, s sVar, List list2, List list3, List list4) {
        com.google.android.exoplayer2.util.c.e(!list.isEmpty());
        this.f18372a = o0Var;
        this.b = ImmutableList.j(list);
        this.f18374d = list2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list2);
        this.f18375e = list3;
        this.f18376f = list4;
        this.f18377g = sVar.a(this);
        this.f18373c = x.J(sVar.f18392c, Constants.Network.MAX_PAYLOAD_SIZE, sVar.b);
    }

    public abstract String a();

    public abstract com.google.android.exoplayer2.source.dash.g c();

    public abstract j d();
}
