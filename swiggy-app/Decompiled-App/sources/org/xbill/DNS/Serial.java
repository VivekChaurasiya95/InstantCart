package org.xbill.DNS;

import org.jose4j.jwe.h;

/* JADX INFO: loaded from: classes8.dex */
public abstract class Serial {
    public static int compare(long j2, long j3) {
        if (j2 < 0 || j2 > 4294967295L) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(j2);
            stringBuffer.append(" out of range");
            h.k(stringBuffer);
            return 0;
        }
        if (j3 < 0 || j3 > 4294967295L) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(j3);
            stringBuffer2.append(" out of range");
            h.k(stringBuffer2);
            return 0;
        }
        long j4 = j2 - j3;
        if (j4 >= 4294967295L) {
            j4 -= 4294967296L;
        } else if (j4 < -4294967295L) {
            j4 += 4294967296L;
        }
        return (int) j4;
    }
}
