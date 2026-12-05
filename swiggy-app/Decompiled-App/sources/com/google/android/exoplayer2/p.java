package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements com.google.common.base.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18100a;

    @Override // com.google.common.base.j, java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f18100a) {
            case 0:
                return new com.google.android.exoplayer2.analytics.v((com.google.android.exoplayer2.util.t) obj);
            case 1:
                return (com.google.android.exoplayer2.extractor.mp4.p) obj;
            default:
                return (com.google.android.exoplayer2.extractor.mp4.p) obj;
        }
    }

    public /* synthetic */ p(int i2) {
        this.f18100a = i2;
    }
}
