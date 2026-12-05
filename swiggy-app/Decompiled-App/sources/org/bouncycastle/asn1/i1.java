package org.bouncycastle.asn1;

import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i1 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f89316a;
    public final int b;

    public i1(InputStream inputStream, int i2) {
        this.f89316a = inputStream;
        this.b = i2;
    }

    public final void a() {
        InputStream inputStream = this.f89316a;
        if (inputStream instanceof f1) {
            f1 f1Var = (f1) inputStream;
            f1Var.f89302f = true;
            f1Var.d();
        }
    }
}
