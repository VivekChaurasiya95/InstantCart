package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements com.google.common.base.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17896a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m(Object obj, int i2) {
        this.f17896a = i2;
        this.b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i2 = this.f17896a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return (j) obj;
            case 1:
                return (com.google.android.exoplayer2.trackselection.n) obj;
            case 2:
                return (k) obj;
            case 3:
                return Boolean.valueOf(((l0) obj).y);
            case 4:
                try {
                    return (com.google.android.exoplayer2.source.g0) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e2) {
                    kotlinx.io.a.v(e2);
                    return null;
                }
            default:
                androidx.camera.core.imagecapture.k kVar = (androidx.camera.core.imagecapture.k) obj;
                return new com.google.android.exoplayer2.source.y0((com.google.android.exoplayer2.upstream.r) kVar.f1365c, (com.google.android.exoplayer2.extractor.h) kVar.f1366d);
        }
    }
}
