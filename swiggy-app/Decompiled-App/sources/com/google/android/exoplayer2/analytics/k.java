package com.google.android.exoplayer2.analytics;

import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.output.UnsynchronizedByteArrayOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements com.google.android.exoplayer2.util.h, IOSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16892a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16893c;

    public /* synthetic */ k(Object obj, int i2, int i3) {
        this.f16893c = obj;
        this.f16892a = i2;
        this.b = i3;
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public Object get() {
        return UnsynchronizedByteArrayOutputStream.lambda$toInputStream$0((byte[]) this.f16893c, this.f16892a, this.b);
    }

    @Override // com.google.android.exoplayer2.util.h
    public void invoke(Object obj) {
        ((c) obj).onSurfaceSizeChanged((a) this.f16893c, this.f16892a, this.b);
    }
}
