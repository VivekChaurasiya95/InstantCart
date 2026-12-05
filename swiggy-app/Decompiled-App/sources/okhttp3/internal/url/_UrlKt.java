package okhttp3.internal.url;

import java.io.EOFException;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.internal._UtilCommonKt;
import okio.f;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0019\n\u0002\b\u0005\u001a]\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001ac\u0010\u0011\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a3\u0010\u0014\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aW\u0010\u0016\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a1\u0010\u0018\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001a\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"\u001a\u0010\u001d\u001a\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lokio/f;", "", "input", "", "pos", "limit", "encodeSet", "", "alreadyEncoded", "strict", "plusIsSpace", "unicodeAllowed", "Ljava/nio/charset/Charset;", "charset", "", "writeCanonicalized", "(Lokio/f;Ljava/lang/String;IILjava/lang/String;ZZZZLjava/nio/charset/Charset;)V", "canonicalizeWithCharset", "(Ljava/lang/String;IILjava/lang/String;ZZZZLjava/nio/charset/Charset;)Ljava/lang/String;", "encoded", "writePercentDecoded", "(Lokio/f;Ljava/lang/String;IIZ)V", "canonicalize", "(Ljava/lang/String;IILjava/lang/String;ZZZZ)Ljava/lang/String;", "percentDecode", "(Ljava/lang/String;IIZ)Ljava/lang/String;", "isPercentEncoded", "(Ljava/lang/String;II)Z", "", "HEX_DIGITS", "[C", "getHEX_DIGITS", "()[C", "okhttp"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class _UrlKt {

    @NotNull
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    @NotNull
    public static final String canonicalize(@NotNull String str, int i2, int i3, @NotNull String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        str.getClass();
        str2.getClass();
        return canonicalizeWithCharset$default(str, i2, i3, str2, z, z2, z3, z4, null, 128, null);
    }

    public static /* synthetic */ String canonicalize$default(String str, int i2, int i3, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = str.length();
        }
        if ((i4 & 8) != 0) {
            z = false;
        }
        if ((i4 & 16) != 0) {
            z2 = false;
        }
        if ((i4 & 32) != 0) {
            z3 = false;
        }
        if ((i4 & 64) != 0) {
            z4 = false;
        }
        return canonicalize(str, i2, i3, str2, z, z2, z3, z4);
    }

    @NotNull
    public static final String canonicalizeWithCharset(@NotNull String str, int i2, int i3, @NotNull String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) throws EOFException {
        str.getClass();
        str2.getClass();
        int iCharCount = i2;
        while (iCharCount < i3) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || StringsKt.L(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z || (z2 && !isPercentEncoded(str, iCharCount, i3)))) || (iCodePointAt == 43 && z3)))) {
                f fVar = new f();
                fVar.k0(i2, iCharCount, str);
                writeCanonicalized(fVar, str, iCharCount, i3, str2, z, z2, z3, z4, charset);
                return fVar.I();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i2, i3);
    }

    public static /* synthetic */ String canonicalizeWithCharset$default(String str, int i2, int i3, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = str.length();
        }
        if ((i4 & 8) != 0) {
            z = false;
        }
        if ((i4 & 16) != 0) {
            z2 = false;
        }
        if ((i4 & 32) != 0) {
            z3 = false;
        }
        if ((i4 & 64) != 0) {
            z4 = false;
        }
        if ((i4 & 128) != 0) {
            charset = null;
        }
        return canonicalizeWithCharset(str, i2, i3, str2, z, z2, z3, z4, charset);
    }

    public static final boolean isPercentEncoded(@NotNull String str, int i2, int i3) {
        str.getClass();
        int i4 = i2 + 2;
        return i4 < i3 && str.charAt(i2) == '%' && _UtilCommonKt.parseHexDigit(str.charAt(i2 + 1)) != -1 && _UtilCommonKt.parseHexDigit(str.charAt(i4)) != -1;
    }

    @NotNull
    public static final String percentDecode(@NotNull String str, int i2, int i3, boolean z) {
        str.getClass();
        for (int i4 = i2; i4 < i3; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                f fVar = new f();
                fVar.k0(i2, i4, str);
                writePercentDecoded(fVar, str, i4, i3, z);
                return fVar.I();
            }
        }
        return str.substring(i2, i3);
    }

    public static /* synthetic */ String percentDecode$default(String str, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = str.length();
        }
        if ((i4 & 4) != 0) {
            z = false;
        }
        return percentDecode(str, i2, i3, z);
    }

    public static final void writeCanonicalized(@NotNull f fVar, @NotNull String str, int i2, int i3, @NotNull String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) throws EOFException {
        fVar.getClass();
        str.getClass();
        str2.getClass();
        f fVar2 = null;
        while (i2 < i3) {
            int iCodePointAt = str.codePointAt(i2);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 32 && str2 == " !\"#$&'()+,/:;<=>?@[\\]^`{|}~") {
                    fVar.l0("+");
                } else if (iCodePointAt == 43 && z3) {
                    fVar.l0(z ? "+" : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || StringsKt.L(str2, (char) iCodePointAt) || (iCodePointAt == 37 && (!z || (z2 && !isPercentEncoded(str, i2, i3)))))) {
                    if (fVar2 == null) {
                        fVar2 = new f();
                    }
                    if (charset == null || charset.equals(Charsets.UTF_8)) {
                        fVar2.o0(iCodePointAt);
                    } else {
                        fVar2.h0(str, i2, Character.charCount(iCodePointAt) + i2, charset);
                    }
                    while (!fVar2.g()) {
                        byte b = fVar2.readByte();
                        fVar.V(37);
                        char[] cArr = HEX_DIGITS;
                        fVar.V(cArr[((b & 255) >> 4) & 15]);
                        fVar.V(cArr[b & 15]);
                    }
                } else {
                    fVar.o0(iCodePointAt);
                }
            }
            i2 += Character.charCount(iCodePointAt);
        }
    }

    public static final void writePercentDecoded(@NotNull f fVar, @NotNull String str, int i2, int i3, boolean z) {
        int i4;
        fVar.getClass();
        str.getClass();
        while (i2 < i3) {
            int iCodePointAt = str.codePointAt(i2);
            if (iCodePointAt == 37 && (i4 = i2 + 2) < i3) {
                int hexDigit = _UtilCommonKt.parseHexDigit(str.charAt(i2 + 1));
                int hexDigit2 = _UtilCommonKt.parseHexDigit(str.charAt(i4));
                if (hexDigit == -1 || hexDigit2 == -1) {
                    fVar.o0(iCodePointAt);
                    i2 += Character.charCount(iCodePointAt);
                } else {
                    fVar.V((hexDigit << 4) + hexDigit2);
                    i2 = Character.charCount(iCodePointAt) + i4;
                }
            } else if (iCodePointAt == 43 && z) {
                fVar.V(32);
                i2++;
            } else {
                fVar.o0(iCodePointAt);
                i2 += Character.charCount(iCodePointAt);
            }
        }
    }
}
