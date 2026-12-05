package okhttp3.internal.idn;

import com.moengage.core.internal.repository.e;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.APIConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ranges.i;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.io.a;
import okio.ByteString;
import okio.f;
import org.apache.commons.io.FilenameUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.b;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ/\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ'\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010'\u001a\u00020\u0006*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lokhttp3/internal/idn/Punycode;", "", "<init>", "()V", "", "string", "", "pos", "limit", "Lokio/f;", APIConstants.PAYMENT_API_RESULT, "", "encodeLabel", "(Ljava/lang/String;IILokio/f;)Z", "decodeLabel", "delta", "numpoints", "first", "adapt", "(IIZ)I", "requiresEncode", "(Ljava/lang/String;II)Z", "", "codePoints", "(Ljava/lang/String;II)Ljava/util/List;", "encode", "(Ljava/lang/String;)Ljava/lang/String;", "decode", "PREFIX_STRING", "Ljava/lang/String;", "getPREFIX_STRING", "()Ljava/lang/String;", "Lokio/ByteString;", "PREFIX", "Lokio/ByteString;", "getPREFIX", "()Lokio/ByteString;", "getPunycodeDigit", "(I)I", "punycodeDigit", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Punycode {

    @NotNull
    private static final ByteString PREFIX;

    @NotNull
    public static final Punycode INSTANCE = new Punycode();

    @NotNull
    private static final String PREFIX_STRING = "xn--";

    static {
        ByteString byteString = ByteString.f88811d;
        PREFIX = e.d("xn--");
    }

    private Punycode() {
    }

    private final int adapt(int delta, int numpoints, boolean first) {
        int i2 = first ? delta / 700 : delta / 2;
        int i3 = (i2 / numpoints) + i2;
        int i4 = 0;
        while (i3 > 455) {
            i3 /= 35;
            i4 += 36;
        }
        return ((i3 * 36) / (i3 + 38)) + i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [char] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    private final List<Integer> codePoints(String str, int i2, int i3) {
        ArrayList arrayList = new ArrayList();
        while (i2 < i3) {
            int iCharAt = str.charAt(i2);
            if (55296 <= iCharAt && iCharAt < 57344) {
                int i4 = i2 + 1;
                char cCharAt = i4 < i3 ? str.charAt(i4) : (char) 0;
                if (Character.isLowSurrogate(iCharAt) || !Character.isLowSurrogate(cCharAt)) {
                    iCharAt = 63;
                } else {
                    iCharAt = Streams.DEFAULT_BUFFER_SIZE + (((iCharAt & 1023) << 10) | (cCharAt & 1023));
                    i2 = i4;
                }
            }
            arrayList.add(Integer.valueOf(iCharAt));
            i2++;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean decodeLabel(String string, int pos, int limit, f result) {
        int i2;
        int i3;
        int i4;
        int i5 = 1;
        if (!x.r(pos, 0, 4, string, PREFIX_STRING, true)) {
            result.k0(pos, limit, string);
            return true;
        }
        int i6 = pos + 4;
        ArrayList arrayList = new ArrayList();
        int iV = StringsKt.V(string, '-', limit, 4);
        char c2 = '0';
        char c3 = '[';
        char c4 = '{';
        if (iV >= i6) {
            while (i6 < iV) {
                int i7 = i6 + 1;
                char cCharAt = string.charAt(i6);
                if (('a' > cCharAt || cCharAt >= '{') && (('A' > cCharAt || cCharAt >= '[') && (('0' > cCharAt || cCharAt >= ':') && cCharAt != '-'))) {
                    return false;
                }
                arrayList.add(Integer.valueOf(cCharAt));
                i6 = i7;
            }
            i6++;
        }
        int i8 = 128;
        int iAdapt = 72;
        int i9 = 0;
        while (i6 < limit) {
            int i10 = i5;
            i iVarJ = r.j(36, r.k(36, Integer.MAX_VALUE));
            int i11 = iVarJ.f87487a;
            int i12 = iVarJ.b;
            int i13 = iVarJ.f87488c;
            if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                i2 = i9;
                int i14 = i10;
                while (i6 != limit) {
                    int i15 = i6 + 1;
                    char cCharAt2 = string.charAt(i6);
                    if ('a' <= cCharAt2 && cCharAt2 < c4) {
                        i3 = cCharAt2 - 'a';
                    } else if ('A' <= cCharAt2 && cCharAt2 < c3) {
                        i3 = cCharAt2 - 'A';
                    } else {
                        if (c2 > cCharAt2 || cCharAt2 >= ':') {
                            return false;
                        }
                        i3 = cCharAt2 - 22;
                    }
                    int i16 = i14;
                    int i17 = i3 * i16;
                    int i18 = i2;
                    if (i18 > Integer.MAX_VALUE - i17) {
                        return false;
                    }
                    i2 = i18 + i17;
                    if (i11 <= iAdapt) {
                        i4 = i10;
                    } else {
                        i4 = i11 >= iAdapt + 26 ? 26 : i11 - iAdapt;
                    }
                    if (i3 >= i4) {
                        int i19 = 36 - i4;
                        if (i16 > Integer.MAX_VALUE / i19) {
                            return false;
                        }
                        i14 = i16 * i19;
                        if (i11 != i12) {
                            i11 += i13;
                            i6 = i15;
                            c2 = '0';
                            c3 = '[';
                            c4 = '{';
                        }
                    }
                    i6 = i15;
                }
                return false;
            }
            i2 = i9;
            iAdapt = adapt(i2 - i9, arrayList.size() + 1, i9 == 0 ? i10 : false);
            int size = i2 / (arrayList.size() + 1);
            if (i8 > Integer.MAX_VALUE - size) {
                return false;
            }
            i8 += size;
            int size2 = i2 % (arrayList.size() + 1);
            if (i8 > 1114111) {
                return false;
            }
            arrayList.add(size2, Integer.valueOf(i8));
            i9 = size2 + 1;
            i5 = i10;
            c2 = '0';
            c3 = '[';
            c4 = '{';
        }
        boolean z = i5;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            result.o0(((Number) it.next()).intValue());
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean encodeLabel(String string, int pos, int limit, f result) {
        int i2;
        int i3;
        int i4;
        int i5 = 1;
        if (!requiresEncode(string, pos, limit)) {
            result.k0(pos, limit, string);
            return true;
        }
        result.U(PREFIX);
        List<Integer> listCodePoints = codePoints(string, pos, limit);
        Iterator<Integer> it = listCodePoints.iterator();
        int i6 = 0;
        while (true) {
            i2 = 128;
            if (!it.hasNext()) {
                break;
            }
            int iIntValue = it.next().intValue();
            if (iIntValue < 128) {
                result.V(iIntValue);
                i6++;
            }
        }
        if (i6 > 0) {
            result.V(45);
        }
        int iAdapt = 72;
        int i7 = 0;
        int i8 = i6;
        while (i8 < listCodePoints.size()) {
            Iterator<T> it2 = listCodePoints.iterator();
            if (!it2.hasNext()) {
                b.a();
                return false;
            }
            Object next = it2.next();
            if (it2.hasNext()) {
                int iIntValue2 = ((Number) next).intValue();
                if (iIntValue2 < i2) {
                    iIntValue2 = Integer.MAX_VALUE;
                }
                do {
                    Object next2 = it2.next();
                    int iIntValue3 = ((Number) next2).intValue();
                    if (iIntValue3 < i2) {
                        iIntValue3 = Integer.MAX_VALUE;
                    }
                    if (iIntValue2 > iIntValue3) {
                        next = next2;
                        iIntValue2 = iIntValue3;
                    }
                } while (it2.hasNext());
            }
            int iIntValue4 = ((Number) next).intValue();
            int i9 = (i8 + 1) * (iIntValue4 - i2);
            if (i7 <= Integer.MAX_VALUE - i9) {
                int i10 = i7 + i9;
                Iterator<Integer> it3 = listCodePoints.iterator();
                while (it3.hasNext()) {
                    int iIntValue5 = it3.next().intValue();
                    if (iIntValue5 < iIntValue4) {
                        if (i10 != Integer.MAX_VALUE) {
                            i10++;
                        }
                    } else if (iIntValue5 == iIntValue4) {
                        i iVarJ = r.j(36, r.k(36, Integer.MAX_VALUE));
                        int i11 = iVarJ.f87487a;
                        int i12 = iVarJ.b;
                        int i13 = iVarJ.f87488c;
                        if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                            i4 = i10;
                            while (true) {
                                if (i11 <= iAdapt) {
                                    i3 = i5;
                                } else {
                                    i3 = i5;
                                    i5 = i11 >= iAdapt + 26 ? 26 : i11 - iAdapt;
                                }
                                if (i4 < i5) {
                                    break;
                                }
                                int i14 = i4 - i5;
                                int i15 = 36 - i5;
                                result.V(getPunycodeDigit((i14 % i15) + i5));
                                i4 = i14 / i15;
                                if (i11 == i12) {
                                    break;
                                }
                                i11 += i13;
                                i5 = i3;
                            }
                        } else {
                            i3 = i5;
                            i4 = i10;
                        }
                        result.V(getPunycodeDigit(i4));
                        int i16 = i8 + 1;
                        iAdapt = adapt(i10, i16, i8 == i6 ? i3 : false);
                        i8 = i16;
                        i10 = 0;
                        i5 = i3;
                    }
                }
                i7 = i10 + 1;
                i2 = iIntValue4 + 1;
            }
            return false;
        }
        return i5;
    }

    private final int getPunycodeDigit(int i2) {
        if (i2 < 26) {
            return i2 + 97;
        }
        if (i2 < 36) {
            return i2 + 22;
        }
        a.p(i2, "unexpected digit: ");
        return 0;
    }

    private final boolean requiresEncode(String str, int i2, int i3) {
        while (i2 < i3) {
            if (str.charAt(i2) >= 128) {
                return true;
            }
            i2++;
        }
        return false;
    }

    public final String decode(@NotNull String string) {
        int iQ;
        string.getClass();
        int length = string.length();
        f fVar = new f();
        for (int i2 = 0; i2 < length; i2 = iQ + 1) {
            iQ = StringsKt.Q(string, FilenameUtils.EXTENSION_SEPARATOR, i2, 4);
            if (iQ == -1) {
                iQ = length;
            }
            if (!decodeLabel(string, i2, iQ, fVar)) {
                return null;
            }
            if (iQ >= length) {
                break;
            }
            fVar.V(46);
        }
        return fVar.I();
    }

    public final String encode(@NotNull String string) {
        int iQ;
        string.getClass();
        int length = string.length();
        f fVar = new f();
        for (int i2 = 0; i2 < length; i2 = iQ + 1) {
            iQ = StringsKt.Q(string, FilenameUtils.EXTENSION_SEPARATOR, i2, 4);
            if (iQ == -1) {
                iQ = length;
            }
            if (!encodeLabel(string, i2, iQ, fVar)) {
                return null;
            }
            if (iQ >= length) {
                break;
            }
            fVar.V(46);
        }
        return fVar.I();
    }
}
