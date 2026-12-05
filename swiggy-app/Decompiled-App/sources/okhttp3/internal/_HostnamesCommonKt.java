package okhttp3.internal;

import defpackage.w;
import java.io.EOFException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.r;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.internal.idn.IdnaMappingTableInstanceKt;
import okhttp3.internal.idn.Punycode;
import okio.f;
import org.apache.commons.io.FilenameUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0004\u001a\f\u0010\u0005\u001a\u00020\u0003*\u00020\u0004H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0003*\u00020\u0004H\u0000\u001a\"\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0000\u001a0\u0010\r\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0000\u001a\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\bH\u0000\u001a\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0000\u001a\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\bH\u0002\u001a\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\bH\u0000\u001a\u000e\u0010\u0014\u001a\u0004\u0018\u00010\u0004*\u00020\u0004H\u0000\u001a\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"VERIFY_AS_IP_ADDRESS", "Lkotlin/text/Regex;", "canParseAsIpAddress", "", "", "containsInvalidLabelLengths", "containsInvalidHostnameAsciiCodes", "decodeIpv6", "", "input", "pos", "", "limit", "decodeIpv4Suffix", "address", "addressOffset", "inet6AddressToAscii", "canonicalizeInetAddress", "isMappedIpv4Address", "inet4AddressToAscii", "toCanonicalHost", "idnToAscii", "host", "okhttp"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class _HostnamesCommonKt {

    @NotNull
    private static final Regex VERIFY_AS_IP_ADDRESS = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    public static final boolean canParseAsIpAddress(@NotNull String str) {
        str.getClass();
        return VERIFY_AS_IP_ADDRESS.f(str);
    }

    @NotNull
    public static final byte[] canonicalizeInetAddress(@NotNull byte[] bArr) {
        bArr.getClass();
        if (!isMappedIpv4Address(bArr)) {
            return bArr;
        }
        IntRange intRangeK = r.k(12, 16);
        bArr.getClass();
        intRangeK.getClass();
        return intRangeK.isEmpty() ? new byte[0] : u.j(intRangeK.f87487a, bArr, intRangeK.b + 1);
    }

    public static final boolean containsInvalidHostnameAsciiCodes(@NotNull String str) {
        str.getClass();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (Intrinsics.f(cCharAt, 31) <= 0 || Intrinsics.f(cCharAt, 127) >= 0 || StringsKt.Q(" #%/:?@[\\]", cCharAt, 0, 6) != -1) {
                return true;
            }
        }
        return false;
    }

    public static final boolean containsInvalidLabelLengths(@NotNull String str) {
        str.getClass();
        int length = str.length();
        if (1 <= length && length < 254) {
            int i2 = 0;
            while (true) {
                int iQ = StringsKt.Q(str, FilenameUtils.EXTENSION_SEPARATOR, i2, 4);
                int length2 = iQ == -1 ? str.length() - i2 : iQ - i2;
                if (1 <= length2 && length2 < 64) {
                    if (iQ == -1 || iQ == str.length() - 1) {
                        break;
                    }
                    i2 = iQ + 1;
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean decodeIpv4Suffix(@NotNull String str, int i2, int i3, @NotNull byte[] bArr, int i4) {
        str.getClass();
        bArr.getClass();
        int i5 = i4;
        while (i2 < i3) {
            if (i5 == bArr.length) {
                return false;
            }
            if (i5 != i4) {
                if (str.charAt(i2) != '.') {
                    return false;
                }
                i2++;
            }
            int i6 = i2;
            int i7 = 0;
            while (i6 < i3) {
                char cCharAt = str.charAt(i6);
                if (Intrinsics.f(cCharAt, 48) < 0 || Intrinsics.f(cCharAt, 57) > 0) {
                    break;
                }
                if ((i7 == 0 && i2 != i6) || (i7 = ((i7 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i6++;
            }
            if (i6 - i2 == 0) {
                return false;
            }
            bArr[i5] = (byte) i7;
            i5++;
            i2 = i6;
        }
        return i5 == i4 + 4;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a A[LOOP:1: B:28:0x004e->B:31:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x0060 A[EDGE_INSN: B:52:0x0060->B:32:0x0060 BREAK  A[LOOP:1: B:28:0x004e->B:31:0x005a], SYNTHETIC] */
    public static final byte[] decodeIpv6(@NotNull String str, int i2, int i3) {
        int i4;
        int i5;
        int hexDigit;
        str.getClass();
        byte[] bArr = new byte[16];
        int i6 = 0;
        int i7 = -1;
        int i8 = -1;
        while (i2 < i3) {
            if (i6 == 16) {
                return null;
            }
            int i9 = i2 + 2;
            if (i9 <= i3 && x.w(i2, str, "::", false)) {
                if (i7 != -1) {
                    return null;
                }
                i6 += 2;
                i7 = i6;
                if (i9 == i3) {
                    break;
                }
                i8 = i9;
                i4 = 0;
                i2 = i8;
                while (i2 < i3) {
                    hexDigit = _UtilCommonKt.parseHexDigit(str.charAt(i2));
                    if (hexDigit != -1) {
                        break;
                        break;
                    }
                    i4 = (i4 << 4) + hexDigit;
                    i2++;
                }
                i5 = i2 - i8;
                return i5 == 0 ? null : null;
            }
            if (i6 != 0) {
                if (!x.w(i2, str, ":", false)) {
                    if (!x.w(i2, str, CLConstants.DOT_SALT_DELIMETER, false) || !decodeIpv4Suffix(str, i8, i3, bArr, i6 - 2)) {
                        return null;
                    }
                    i6 += 2;
                    break;
                }
                i2++;
            }
            i8 = i2;
            i4 = 0;
            i2 = i8;
            while (i2 < i3) {
                hexDigit = _UtilCommonKt.parseHexDigit(str.charAt(i2));
                if (hexDigit != -1) {
                    break;
                }
                i4 = (i4 << 4) + hexDigit;
                i2++;
            }
            i5 = i2 - i8;
            if (i5 == 0 && i5 <= 4) {
                int i10 = i6 + 1;
                bArr[i6] = (byte) ((i4 >>> 8) & 255);
                i6 += 2;
                bArr[i10] = (byte) (i4 & 255);
            }
        }
        if (i6 != 16) {
            if (i7 == -1) {
                return null;
            }
            u.f(bArr, 16 - (i6 - i7), i7, i6, bArr);
            Arrays.fill(bArr, i7, (16 - i6) + i7, (byte) 0);
        }
        return bArr;
    }

    public static final String idnToAscii(@NotNull String str) throws EOFException {
        str.getClass();
        f fVar = new f();
        fVar.l0(str);
        f fVar2 = new f();
        while (!fVar.g()) {
            if (!IdnaMappingTableInstanceKt.getIDNA_MAPPING_TABLE().map(fVar.M(), fVar2)) {
                return null;
            }
        }
        fVar.l0(_NormalizeJvmKt.normalizeNfc(fVar2.I()));
        Punycode punycode = Punycode.INSTANCE;
        String strDecode = punycode.decode(fVar.I());
        if (strDecode != null && strDecode.equals(_NormalizeJvmKt.normalizeNfc(strDecode))) {
            return punycode.encode(strDecode);
        }
        return null;
    }

    @NotNull
    public static final String inet4AddressToAscii(@NotNull byte[] bArr) {
        bArr.getClass();
        if (bArr.length != 4) {
            com.google.gson.internal.c.t("Failed requirement.");
            return null;
        }
        f fVar = new f();
        fVar.W(_UtilCommonKt.and(bArr[0], 255));
        fVar.V(46);
        fVar.W(_UtilCommonKt.and(bArr[1], 255));
        fVar.V(46);
        fVar.W(_UtilCommonKt.and(bArr[2], 255));
        fVar.V(46);
        fVar.W(_UtilCommonKt.and(bArr[3], 255));
        return fVar.I();
    }

    @NotNull
    public static final String inet6AddressToAscii(@NotNull byte[] bArr) {
        bArr.getClass();
        int i2 = -1;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < bArr.length) {
            int i6 = i4;
            while (i6 < 16 && bArr[i6] == 0 && bArr[i6 + 1] == 0) {
                i6 += 2;
            }
            int i7 = i6 - i4;
            if (i7 > i5 && i7 >= 4) {
                i2 = i4;
                i5 = i7;
            }
            i4 = i6 + 2;
        }
        f fVar = new f();
        while (i3 < bArr.length) {
            if (i3 == i2) {
                fVar.V(58);
                i3 += i5;
                if (i3 == 16) {
                    fVar.V(58);
                }
            } else {
                if (i3 > 0) {
                    fVar.V(58);
                }
                fVar.X((_UtilCommonKt.and(bArr[i3], 255) << 8) | _UtilCommonKt.and(bArr[i3 + 1], 255));
                i3 += 2;
            }
        }
        return fVar.I();
    }

    private static final boolean isMappedIpv4Address(byte[] bArr) {
        if (bArr.length != 16) {
            return false;
        }
        for (int i2 = 0; i2 < 10; i2++) {
            if (bArr[i2] != 0) {
                return false;
            }
        }
        return bArr[10] == -1 && bArr[11] == -1;
    }

    public static final String toCanonicalHost(@NotNull String str) {
        str.getClass();
        if (StringsKt.K(str, ":", false)) {
            byte[] bArrDecodeIpv6 = (x.x(str, "[", false) && x.p(str, "]", false)) ? decodeIpv6(str, 1, str.length() - 1) : decodeIpv6(str, 0, str.length());
            if (bArrDecodeIpv6 != null) {
                byte[] bArrCanonicalizeInetAddress = canonicalizeInetAddress(bArrDecodeIpv6);
                if (bArrCanonicalizeInetAddress.length == 16) {
                    return inet6AddressToAscii(bArrCanonicalizeInetAddress);
                }
                if (bArrCanonicalizeInetAddress.length == 4) {
                    return inet4AddressToAscii(bArrCanonicalizeInetAddress);
                }
                kotlinx.io.a.d(w.e('\'', "Invalid IPv6 address: '", str));
                return null;
            }
        } else {
            String strIdnToAscii = idnToAscii(str);
            if (strIdnToAscii != null && strIdnToAscii.length() != 0 && !containsInvalidHostnameAsciiCodes(strIdnToAscii) && !containsInvalidLabelLengths(strIdnToAscii)) {
                return strIdnToAscii;
            }
        }
        return null;
    }
}
