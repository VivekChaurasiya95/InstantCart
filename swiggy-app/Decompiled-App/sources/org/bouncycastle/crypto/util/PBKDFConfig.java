package org.bouncycastle.crypto.util;

import org.bouncycastle.asn1.k;

/* JADX INFO: loaded from: classes8.dex */
public abstract class PBKDFConfig {
    private final k algorithm;

    public PBKDFConfig(k kVar) {
        this.algorithm = kVar;
    }

    public k getAlgorithm() {
        return this.algorithm;
    }
}
