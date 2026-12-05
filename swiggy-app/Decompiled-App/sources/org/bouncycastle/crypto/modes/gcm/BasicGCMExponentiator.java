package org.bouncycastle.crypto.modes.gcm;

import in.swiggy.android.widget.multisizemxn.item.n;

/* JADX INFO: loaded from: classes8.dex */
public class BasicGCMExponentiator implements GCMExponentiator {
    private long[] x;

    @Override // org.bouncycastle.crypto.modes.gcm.GCMExponentiator
    public void exponentiateX(long j2, byte[] bArr) {
        long[] jArrOneAsLongs = GCMUtil.oneAsLongs();
        if (j2 > 0) {
            long[] jArrH = n.h(this.x);
            do {
                if ((1 & j2) != 0) {
                    GCMUtil.multiply(jArrOneAsLongs, jArrH);
                }
                GCMUtil.square(jArrH, jArrH);
                j2 >>>= 1;
            } while (j2 > 0);
        }
        GCMUtil.asBytes(jArrOneAsLongs, bArr);
    }

    @Override // org.bouncycastle.crypto.modes.gcm.GCMExponentiator
    public void init(byte[] bArr) {
        this.x = GCMUtil.asLongs(bArr);
    }
}
