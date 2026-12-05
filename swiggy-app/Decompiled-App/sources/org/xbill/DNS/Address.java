package org.xbill.DNS;

import com.google.gson.internal.c;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public abstract class Address {
    public static int addressLength(int i2) {
        if (i2 == 1) {
            return 4;
        }
        if (i2 == 2) {
            return 16;
        }
        c.t("unknown address family");
        return 0;
    }

    public static int familyOf(InetAddress inetAddress) {
        if (inetAddress instanceof Inet4Address) {
            return 1;
        }
        if (inetAddress instanceof Inet6Address) {
            return 2;
        }
        c.t("unknown address family");
        return 0;
    }

    private static byte[] parseV4(String str) {
        byte[] bArr = new byte[4];
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = str.charAt(i5);
            if (cCharAt < '0' || cCharAt > '9') {
                if (cCharAt != '.' || i2 == 3 || i3 == 0) {
                    return null;
                }
                bArr[i2] = (byte) i4;
                i4 = 0;
                i2++;
                i3 = 0;
            } else {
                if (i3 == 3) {
                    return null;
                }
                if (i3 > 0 && i4 == 0) {
                    return null;
                }
                i3++;
                int i6 = (cCharAt - '0') + (i4 * 10);
                if (i6 > 255) {
                    return null;
                }
                i4 = i6;
            }
        }
        if (i2 != 3 || i3 == 0) {
            return null;
        }
        bArr[i2] = (byte) i4;
        return bArr;
    }

    private static byte[] parseV6(String str) {
        int i2;
        byte[] byteArray;
        byte[] bArr = new byte[16];
        int i3 = -1;
        String[] strArrSplit = str.split(":", -1);
        int length = strArrSplit.length;
        int i4 = length - 1;
        if (strArrSplit[0].length() != 0) {
            i2 = 0;
        } else {
            if (i4 <= 0 || strArrSplit[1].length() != 0) {
                return null;
            }
            i2 = 1;
        }
        if (strArrSplit[i4].length() == 0) {
            if (i4 - i2 <= 0 || strArrSplit[length - 2].length() != 0) {
                return null;
            }
            i4 = length - 2;
        }
        if ((i4 - i2) + 1 > 8) {
            return null;
        }
        int i5 = 0;
        while (i2 <= i4) {
            if (strArrSplit[i2].length() != 0) {
                if (strArrSplit[i2].indexOf(46) >= 0) {
                    if (i2 < i4 || i2 > 6 || (byteArray = toByteArray(strArrSplit[i2], 1)) == null) {
                        return null;
                    }
                    int i6 = 0;
                    while (i6 < 4) {
                        bArr[i5] = byteArray[i6];
                        i6++;
                        i5++;
                    }
                    break;
                }
                for (int i7 = 0; i7 < strArrSplit[i2].length(); i7++) {
                    try {
                        if (Character.digit(strArrSplit[i2].charAt(i7), 16) < 0) {
                            return null;
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
                int i8 = Integer.parseInt(strArrSplit[i2], 16);
                if (i8 <= 65535 && i8 >= 0) {
                    int i9 = i5 + 1;
                    bArr[i5] = (byte) (i8 >>> 8);
                    i5 += 2;
                    bArr[i9] = (byte) (i8 & 255);
                }
                return null;
            }
            if (i3 >= 0) {
                return null;
            }
            i3 = i5;
            i2++;
        }
        if (i5 < 16 && i3 < 0) {
            return null;
        }
        if (i3 >= 0) {
            int i10 = (16 - i5) + i3;
            System.arraycopy(bArr, i3, bArr, i10, i5 - i3);
            while (i3 < i10) {
                bArr[i3] = 0;
                i3++;
            }
        }
        return bArr;
    }

    public static byte[] toByteArray(String str, int i2) {
        if (i2 == 1) {
            return parseV4(str);
        }
        if (i2 == 2) {
            return parseV6(str);
        }
        c.t("unknown address family");
        return null;
    }

    public static String toDottedQuad(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(bArr[0] & 255);
        stringBuffer.append(CLConstants.DOT_SALT_DELIMETER);
        stringBuffer.append(bArr[1] & 255);
        stringBuffer.append(CLConstants.DOT_SALT_DELIMETER);
        stringBuffer.append(bArr[2] & 255);
        stringBuffer.append(CLConstants.DOT_SALT_DELIMETER);
        stringBuffer.append(bArr[3] & 255);
        return stringBuffer.toString();
    }

    public static InetAddress truncate(InetAddress inetAddress, int i2) {
        int i3;
        int iAddressLength = addressLength(familyOf(inetAddress)) * 8;
        if (i2 < 0 || i2 > iAddressLength) {
            c.t("invalid mask length");
            return null;
        }
        if (i2 == iAddressLength) {
            return inetAddress;
        }
        byte[] address = inetAddress.getAddress();
        int i4 = i2 / 8;
        int i5 = i4 + 1;
        while (true) {
            if (i5 >= address.length) {
                break;
            }
            address[i5] = 0;
            i5++;
        }
        int i6 = 0;
        for (i3 = 0; i3 < i2 % 8; i3++) {
            i6 |= 1 << (7 - i3);
        }
        address[i4] = (byte) (address[i4] & i6);
        try {
            return InetAddress.getByAddress(address);
        } catch (UnknownHostException unused) {
            c.t("invalid address");
            return null;
        }
    }
}
