package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.o0;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f18370h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.airbnb.lottie.network.d f18371i;

    /* JADX WARN: Multi-variable type inference failed */
    public l(o0 o0Var, ImmutableList immutableList, r rVar, ArrayList arrayList, List list, List list2) {
        super(o0Var, immutableList, rVar, arrayList, list, list2);
        Uri.parse(((b) immutableList.get(0)).f18328a);
        long j2 = rVar.f18390e;
        j jVar = j2 <= 0 ? null : new j(null, rVar.f18389d, j2);
        this.f18370h = jVar;
        this.f18371i = jVar == null ? new com.airbnb.lottie.network.d(new j(null, 0L, -1L), 24) : null;
    }

    @Override // com.google.android.exoplayer2.source.dash.manifest.m
    public final String a() {
        return null;
    }

    @Override // com.google.android.exoplayer2.source.dash.manifest.m
    public final com.google.android.exoplayer2.source.dash.g c() {
        return this.f18371i;
    }

    @Override // com.google.android.exoplayer2.source.dash.manifest.m
    public final j d() {
        return this.f18370h;
    }
}
