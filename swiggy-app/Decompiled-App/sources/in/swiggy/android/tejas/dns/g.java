package in.swiggy.android.tejas.dns;

import in.swiggy.android.commons.exceptions.SwiggyUnknownHostException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import org.xbill.DNS.AAAARecord;
import org.xbill.DNS.ARecord;
import org.xbill.DNS.Address;
import org.xbill.DNS.Lookup;
import org.xbill.DNS.Record;
import org.xbill.DNS.TextParseException;

/* JADX INFO: loaded from: classes7.dex */
public final class g {
    private static final int IPv4 = 1;
    private static final int IPv6 = 2;

    private g() {
    }

    public static InetAddress[] a(String str) throws UnknownHostException {
        try {
            return new InetAddress[]{b(str)};
        } catch (UnknownHostException unused) {
            Record[] recordArrD = d(str, true);
            InetAddress[] inetAddressArr = new InetAddress[recordArrD.length];
            for (int i2 = 0; i2 < recordArrD.length; i2++) {
                Record record = recordArrD[i2];
                inetAddressArr[i2] = InetAddress.getByAddress(str, (record instanceof ARecord ? ((ARecord) record).getAddress() : ((AAAARecord) record).getAddress()).getAddress());
            }
            return inetAddressArr;
        }
    }

    public static InetAddress b(String str) throws UnknownHostException {
        byte[] bArrE = e(str, 1);
        if (bArrE != null) {
            return InetAddress.getByAddress(str, bArrE);
        }
        byte[] bArrE2 = e(str, 2);
        if (bArrE2 != null) {
            return InetAddress.getByAddress(str, bArrE2);
        }
        throw new UnknownHostException("Invalid address: ".concat(str));
    }

    public static InetAddress c(String str) {
        try {
            return b(str);
        } catch (UnknownHostException unused) {
            Record record = d(str, false)[0];
            return InetAddress.getByAddress(str, (record instanceof ARecord ? ((ARecord) record).getAddress() : ((AAAARecord) record).getAddress()).getAddress());
        }
    }

    public static Record[] d(String str, boolean z) throws UnknownHostException {
        Record[] recordArrRun;
        Record[] recordArrRun2;
        try {
            Lookup lookup = new Lookup(str, 1);
            Record[] recordArrRun3 = lookup.run();
            if (recordArrRun3 == null) {
                if (lookup.getResult() != 4 || (recordArrRun2 = new Lookup(str, 28).run()) == null) {
                    throw new SwiggyUnknownHostException(lookup.getResult());
                }
                return recordArrRun2;
            }
            if (z && (recordArrRun = new Lookup(str, 28).run()) != null) {
                Record[] recordArr = new Record[recordArrRun3.length + recordArrRun.length];
                System.arraycopy(recordArrRun3, 0, recordArr, 0, recordArrRun3.length);
                System.arraycopy(recordArrRun, 0, recordArr, recordArrRun3.length, recordArrRun.length);
                return recordArr;
            }
            return recordArrRun3;
        } catch (TextParseException unused) {
            throw new UnknownHostException("invalid name");
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0096 A[PHI: r9
  0x0096: PHI (r9v1 int) = (r9v0 int), (r9v3 int) binds: [B:43:0x0087, B:47:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x009f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cb A[LOOP:3: B:69:0x00c9->B:70:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00de A[Catch: NumberFormatException -> 0x0111, TryCatch #0 {NumberFormatException -> 0x0111, blocks: (B:72:0x00d6, B:74:0x00de, B:77:0x00eb, B:78:0x00ee, B:82:0x00fc), top: B:95:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00eb A[Catch: NumberFormatException -> 0x0111, LOOP:2: B:95:0x00d6->B:77:0x00eb, LOOP_END, TryCatch #0 {NumberFormatException -> 0x0111, blocks: (B:72:0x00d6, B:74:0x00de, B:77:0x00eb, B:78:0x00ee, B:82:0x00fc), top: B:95:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0114  */
    /* JADX WARN: Code duplicated, block: B:90:0x011d A[LOOP:4: B:89:0x011b->B:90:0x011d, LOOP_END] */
    public static byte[] e(String str, int i2) {
        int i3;
        int i4;
        int i5;
        byte[] byteArray;
        int i6;
        int i7;
        int i8;
        if (i2 == 1) {
            byte[] bArr = new byte[4];
            int length = str.length();
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                char cCharAt = str.charAt(i12);
                if (cCharAt < '0' || cCharAt > '9') {
                    if (cCharAt == '.' && i9 != 3 && i10 != 0) {
                        bArr[i9] = (byte) i11;
                        i11 = 0;
                        i9++;
                        i10 = 0;
                    }
                } else if (i10 != 3 && (i10 <= 0 || i11 != 0)) {
                    i10++;
                    int i13 = (cCharAt - '0') + (i11 * 10);
                    if (i13 <= 255) {
                        i11 = i13;
                    }
                }
            }
            if (i9 == 3 && i10 != 0) {
                bArr[i9] = (byte) i11;
                return bArr;
            }
        } else {
            if (i2 != 2) {
                com.google.gson.internal.c.t("unknown address family");
                return null;
            }
            byte[] bArr2 = new byte[16];
            int i14 = -1;
            String[] strArrSplit = str.split(":", -1);
            int length2 = strArrSplit.length;
            int i15 = length2 - 1;
            if (strArrSplit[0].length() != 0) {
                i3 = 0;
            } else if (i15 > 0 && strArrSplit[1].length() == 0) {
                i3 = 1;
            }
            if (strArrSplit[i15].length() != 0) {
                if ((i15 - i3) + 1 <= 8) {
                    i4 = 0;
                    while (i3 <= i15) {
                        if (strArrSplit[i3].length() == 0) {
                            if (strArrSplit[i3].indexOf(46) >= 0) {
                                if (i3 >= i15 && i3 <= 6 && (byteArray = Address.toByteArray(strArrSplit[i3], 1)) != null) {
                                    i6 = 0;
                                    while (i6 < 4) {
                                        bArr2[i4] = byteArray[i6];
                                        i6++;
                                        i4++;
                                    }
                                    break;
                                }
                            } else {
                                for (i7 = 0; i7 < strArrSplit[i3].length(); i7++) {
                                    try {
                                        if (Character.digit(strArrSplit[i3].charAt(i7), 16) < 0) {
                                        }
                                    } catch (NumberFormatException unused) {
                                    }
                                }
                                i8 = Integer.parseInt(strArrSplit[i3], 16);
                                if (i8 <= 65535 && i8 >= 0) {
                                    int i16 = i4 + 1;
                                    bArr2[i4] = (byte) (i8 >>> 8);
                                    i4 += 2;
                                    bArr2[i16] = (byte) (i8 & 255);
                                    i3++;
                                }
                            }
                        } else if (i14 >= 0) {
                            i14 = i4;
                            i3++;
                        }
                    }
                    if (i4 < 16 || i14 >= 0) {
                        if (i14 >= 0) {
                            i5 = (16 - i4) + i14;
                            System.arraycopy(bArr2, i14, bArr2, i5, i4 - i14);
                            while (i14 < i5) {
                                bArr2[i14] = 0;
                                i14++;
                            }
                        }
                        return bArr2;
                    }
                }
            } else if (i15 - i3 > 0) {
                i15 = length2 - 2;
                if (strArrSplit[i15].length() == 0) {
                    if ((i15 - i3) + 1 <= 8) {
                        i4 = 0;
                        while (i3 <= i15) {
                            if (strArrSplit[i3].length() == 0) {
                                if (strArrSplit[i3].indexOf(46) >= 0) {
                                    if (i3 >= i15) {
                                        i6 = 0;
                                        while (i6 < 4) {
                                            bArr2[i4] = byteArray[i6];
                                            i6++;
                                            i4++;
                                        }
                                        break;
                                        break;
                                    }
                                } else {
                                    while (i7 < strArrSplit[i3].length()) {
                                        if (Character.digit(strArrSplit[i3].charAt(i7), 16) < 0) {
                                        }
                                    }
                                    i8 = Integer.parseInt(strArrSplit[i3], 16);
                                    if (i8 <= 65535) {
                                        int i17 = i4 + 1;
                                        bArr2[i4] = (byte) (i8 >>> 8);
                                        i4 += 2;
                                        bArr2[i17] = (byte) (i8 & 255);
                                        i3++;
                                    }
                                }
                            } else if (i14 >= 0) {
                                i14 = i4;
                                i3++;
                            }
                        }
                        if (i4 < 16) {
                        }
                        if (i14 >= 0) {
                            i5 = (16 - i4) + i14;
                            System.arraycopy(bArr2, i14, bArr2, i5, i4 - i14);
                            while (i14 < i5) {
                                bArr2[i14] = 0;
                                i14++;
                            }
                        }
                        return bArr2;
                    }
                }
            }
        }
        return null;
    }
}
