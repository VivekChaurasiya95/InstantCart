package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements com.google.common.base.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18078a;

    public /* synthetic */ o(int i2) {
        this.f18078a = i2;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18078a) {
            case 0:
                return new j(new com.google.android.exoplayer2.upstream.n(), 50000, 50000, 2500, 5000);
            default:
                throw new IllegalStateException();
        }
    }
}
