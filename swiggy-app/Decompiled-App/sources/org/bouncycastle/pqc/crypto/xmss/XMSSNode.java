package org.bouncycastle.pqc.crypto.xmss;

import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public final class XMSSNode implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89930a;
    public final byte[] b;

    public XMSSNode(int i2, byte[] bArr) {
        this.f89930a = i2;
        this.b = bArr;
    }
}
