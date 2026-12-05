package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.o0;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends m implements com.google.android.exoplayer2.source.dash.g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f18369h;

    public k(o0 o0Var, ImmutableList immutableList, n nVar, ArrayList arrayList, List list, List list2) {
        super(o0Var, immutableList, nVar, arrayList, list, list2);
        this.f18369h = nVar;
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public final long A() {
        return this.f18369h.f18378d;
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public final long B(long j2, long j3) {
        return this.f18369h.b(j2, j3);
    }

    @Override // com.google.android.exoplayer2.source.dash.manifest.m
    public final String a() {
        return null;
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public final long b(long j2) {
        return this.f18369h.g(j2);
    }

    @Override // com.google.android.exoplayer2.source.dash.manifest.m
    public final com.google.android.exoplayer2.source.dash.g c() {
        return this;
    }

    @Override // com.google.android.exoplayer2.source.dash.manifest.m
    public final j d() {
        return null;
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public final long e(long j2, long j3) {
        return this.f18369h.e(j2, j3);
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public final long f(long j2, long j3) {
        return this.f18369h.c(j2, j3);
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public final long g(long j2, long j3) {
        n nVar = this.f18369h;
        if (nVar.f18380f != null) {
            return -9223372036854775807L;
        }
        long jB = nVar.b(j2, j3) + nVar.c(j2, j3);
        return (nVar.e(jB, j2) + nVar.g(jB)) - nVar.f18383i;
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public final j h(long j2) {
        return this.f18369h.h(this, j2);
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public final long j(long j2, long j3) {
        return this.f18369h.f(j2, j3);
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public final long o(long j2) {
        return this.f18369h.d(j2);
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public final boolean z() {
        return this.f18369h.i();
    }
}
