package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public abstract class TTL {
    public static void check(long j2) {
        if (j2 < 0 || j2 > 2147483647L) {
            throw new InvalidTTLException(j2);
        }
    }

    public static String format(long j2) {
        check(j2);
        StringBuffer stringBuffer = new StringBuffer();
        long j3 = j2 % 60;
        long j4 = j2 / 60;
        long j5 = j4 % 60;
        long j6 = j4 / 60;
        long j7 = j6 % 24;
        long j8 = j6 / 24;
        long j9 = j8 % 7;
        long j10 = j8 / 7;
        if (j10 > 0) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(j10);
            stringBuffer2.append("W");
            stringBuffer.append(stringBuffer2.toString());
        }
        if (j9 > 0) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(j9);
            stringBuffer3.append("D");
            stringBuffer.append(stringBuffer3.toString());
        }
        if (j7 > 0) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append(j7);
            stringBuffer4.append("H");
            stringBuffer.append(stringBuffer4.toString());
        }
        if (j5 > 0) {
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append(j5);
            stringBuffer5.append("M");
            stringBuffer.append(stringBuffer5.toString());
        }
        if (j3 > 0 || (j10 == 0 && j9 == 0 && j7 == 0 && j5 == 0)) {
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append(j3);
            stringBuffer6.append("S");
            stringBuffer.append(stringBuffer6.toString());
        }
        return stringBuffer.toString();
    }
}
