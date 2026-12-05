package org.bouncycastle.crypto.engines;

import org.bouncycastle.util.e;

/* JADX INFO: loaded from: classes8.dex */
public final class Zuc256Engine extends Zuc256CoreEngine {
    public Zuc256Engine() {
    }

    @Override // org.bouncycastle.crypto.engines.Zuc256CoreEngine, org.bouncycastle.crypto.engines.Zuc128CoreEngine, org.bouncycastle.util.e
    public e copy() {
        return new Zuc256Engine(this);
    }

    public Zuc256Engine(int i2) {
        super(i2);
    }

    private Zuc256Engine(Zuc256Engine zuc256Engine) {
        super(zuc256Engine);
    }
}
