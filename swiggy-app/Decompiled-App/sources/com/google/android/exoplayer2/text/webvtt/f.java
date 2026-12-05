package com.google.android.exoplayer2.text.webvtt;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19216a;
    public final b b;

    public f(int i2, b bVar) {
        this.f19216a = i2;
        this.b = bVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f19216a, ((f) obj).f19216a);
    }
}
