package org.bouncycastle.crypto.engines;

import org.bouncycastle.util.e;

/* JADX INFO: loaded from: classes8.dex */
public final class Zuc128Engine extends Zuc128CoreEngine {
    public Zuc128Engine() {
    }

    @Override // org.bouncycastle.crypto.engines.Zuc128CoreEngine, org.bouncycastle.util.e
    public e copy() {
        return new Zuc128Engine(this);
    }

    private Zuc128Engine(Zuc128Engine zuc128Engine) {
        super(zuc128Engine);
    }
}
