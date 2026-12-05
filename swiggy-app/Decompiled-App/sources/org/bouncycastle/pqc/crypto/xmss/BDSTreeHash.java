package org.bouncycastle.pqc.crypto.xmss;

import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
class BDSTreeHash implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public XMSSNode f89925a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f89926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f89927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f89928e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f89929f = false;

    public BDSTreeHash(int i2) {
        this.b = i2;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final BDSTreeHash clone() {
        BDSTreeHash bDSTreeHash = new BDSTreeHash(this.b);
        bDSTreeHash.f89925a = this.f89925a;
        bDSTreeHash.f89926c = this.f89926c;
        bDSTreeHash.f89927d = this.f89927d;
        bDSTreeHash.f89928e = this.f89928e;
        bDSTreeHash.f89929f = this.f89929f;
        return bDSTreeHash;
    }

    public final int b() {
        if (!this.f89928e || this.f89929f) {
            return Integer.MAX_VALUE;
        }
        return this.f89926c;
    }
}
