package org.bouncycastle.crypto.modes.gcm;

import in.swiggy.android.widget.multisizemxn.item.n;
import java.util.Arrays;
import java.util.Vector;

/* JADX INFO: loaded from: classes8.dex */
public class Tables1kGCMExponentiator implements GCMExponentiator {
    private Vector lookupPowX2;

    private void ensureAvailable(int i2) {
        int size = this.lookupPowX2.size();
        if (size <= i2) {
            long[] jArrH = (long[]) this.lookupPowX2.elementAt(size - 1);
            do {
                jArrH = n.h(jArrH);
                GCMUtil.square(jArrH, jArrH);
                this.lookupPowX2.addElement(jArrH);
                size++;
            } while (size <= i2);
        }
    }

    @Override // org.bouncycastle.crypto.modes.gcm.GCMExponentiator
    public void exponentiateX(long j2, byte[] bArr) {
        long[] jArrOneAsLongs = GCMUtil.oneAsLongs();
        int i2 = 0;
        while (j2 > 0) {
            if ((1 & j2) != 0) {
                ensureAvailable(i2);
                GCMUtil.multiply(jArrOneAsLongs, (long[]) this.lookupPowX2.elementAt(i2));
            }
            i2++;
            j2 >>>= 1;
        }
        GCMUtil.asBytes(jArrOneAsLongs, bArr);
    }

    @Override // org.bouncycastle.crypto.modes.gcm.GCMExponentiator
    public void init(byte[] bArr) {
        long[] jArrAsLongs = GCMUtil.asLongs(bArr);
        Vector vector = this.lookupPowX2;
        if (vector == null || !Arrays.equals(jArrAsLongs, (long[]) vector.elementAt(0))) {
            Vector vector2 = new Vector(8);
            this.lookupPowX2 = vector2;
            vector2.addElement(jArrAsLongs);
        }
    }
}
