package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements com.google.android.exoplayer2.util.i, com.google.android.exoplayer2.util.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f18974a;

    @Override // com.google.android.exoplayer2.util.i
    public void f(Object obj, com.google.android.exoplayer2.util.g gVar) {
        ((m1) obj).onEvents(this.f18974a.f17193f, new l1(gVar));
    }

    @Override // com.google.android.exoplayer2.util.h
    public void invoke(Object obj) {
        ((m1) obj).onAvailableCommandsChanged(this.f18974a.O);
    }
}
