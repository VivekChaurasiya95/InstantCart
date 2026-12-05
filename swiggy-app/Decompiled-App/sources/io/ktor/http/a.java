package io.ktor.http;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.z0;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f86120a;
    public static final Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f86121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f86122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ArrayList f86123e;

    static {
        Character chValueOf = Character.valueOf(FilenameUtils.EXTENSION_SEPARATOR);
        ArrayList arrayListJ0 = CollectionsKt.j0(new kotlin.ranges.e('0', '9'), CollectionsKt.l0(new kotlin.ranges.e('a', 'z'), new kotlin.ranges.e('A', 'Z')));
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(arrayListJ0, 10));
        Iterator it = arrayListJ0.iterator();
        while (it.hasNext()) {
            arrayList.add(Byte.valueOf((byte) ((Character) it.next()).charValue()));
        }
        f86120a = CollectionsKt.I0(arrayList);
        b = CollectionsKt.I0(CollectionsKt.j0(new kotlin.ranges.e('0', '9'), CollectionsKt.l0(new kotlin.ranges.e('a', 'z'), new kotlin.ranges.e('A', 'Z'))));
        CollectionsKt.I0(CollectionsKt.j0(new kotlin.ranges.e('0', '9'), CollectionsKt.l0(new kotlin.ranges.e('a', 'f'), new kotlin.ranges.e('A', 'F'))));
        Set setU = kotlin.collections.x.U(new Character[]{':', Character.valueOf(IOUtils.DIR_SEPARATOR_UNIX), '?', '#', '[', ']', '@', '!', '$', '&', '\'', '(', ')', '*', ',', ';', '=', '-', chValueOf, '_', '~', '+'});
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(setU, 10));
        Iterator it2 = setU.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Byte.valueOf((byte) ((Character) it2.next()).charValue()));
        }
        f86121c = arrayList2;
        f86122d = kotlin.collections.x.U(new Character[]{':', '@', '!', '$', '&', '\'', '(', ')', '*', '+', ',', ';', '=', '-', chValueOf, '_', '~'});
        z0.i(b, kotlin.collections.x.U(new Character[]{'!', '#', '$', '&', '+', '-', chValueOf, '^', '_', '`', '|', '~'}));
        List listJ = kotlin.collections.a0.j('-', chValueOf, '_', '~');
        ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(listJ, 10));
        Iterator it3 = listJ.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Byte.valueOf((byte) ((Character) it3.next()).charValue()));
        }
        f86123e = arrayList3;
    }

    public static final int a(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('A' <= c2 && c2 < 'G') {
            return c2 - '7';
        }
        if ('a' > c2 || c2 >= 'g') {
            return -1;
        }
        return c2 - 'W';
    }

    public static final String b(int i2, int i3, String str, boolean z) throws URLDecodeException {
        int i4 = i2;
        while (i4 < i3) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '%' || (z && cCharAt == '+')) {
                int i5 = i3 - i2;
                if (i5 > 255) {
                    i5 /= 3;
                }
                StringBuilder sb = new StringBuilder(i5);
                if (i4 > i2) {
                    sb.append((CharSequence) str, i2, i4);
                }
                byte[] bArr = null;
                while (i4 < i3) {
                    char cCharAt2 = str.charAt(i4);
                    if (z && cCharAt2 == '+') {
                        sb.append(SafeJsonPrimitive.NULL_CHAR);
                    } else if (cCharAt2 == '%') {
                        if (bArr == null) {
                            bArr = new byte[(i3 - i4) / 3];
                        }
                        int i6 = 0;
                        while (i4 < i3 && str.charAt(i4) == '%') {
                            int i7 = i4 + 2;
                            if (i7 >= i3) {
                                StringBuilder sb2 = new StringBuilder("Incomplete trailing HEX escape: ");
                                sb2.append(str.subSequence(i4, str.length()).toString());
                                sb2.append(", in ");
                                sb2.append((Object) str);
                                throw new URLDecodeException(androidx.camera.camera2.internal.l.u(sb2, " at ", i4));
                            }
                            int i8 = i4 + 1;
                            int iA = a(str.charAt(i8));
                            int iA2 = a(str.charAt(i7));
                            if (iA == -1 || iA2 == -1) {
                                throw new URLDecodeException("Wrong HEX escape: %" + str.charAt(i8) + str.charAt(i7) + ", in " + ((Object) str) + ", at " + i4);
                            }
                            bArr[i6] = (byte) ((iA * 16) + iA2);
                            i4 += 3;
                            i6++;
                        }
                        sb.append(kotlin.text.x.n(0, bArr, i6, 4));
                    } else {
                        sb.append(cCharAt2);
                    }
                    i4++;
                }
                return sb.toString();
            }
            i4++;
        }
        return (i2 == 0 && i3 == str.length()) ? str.toString() : str.substring(i2, i3);
    }

    public static String c(String str) {
        int length = str.length();
        Charset charset = Charsets.UTF_8;
        str.getClass();
        charset.getClass();
        return b(0, length, str, false);
    }

    public static String d(int i2, int i3, int i4, String str) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = str.length();
        }
        boolean z = (i4 & 4) == 0;
        Charset charset = Charsets.UTF_8;
        str.getClass();
        charset.getClass();
        return b(i2, i3, str, z);
    }

    public static final String e(String str, boolean z) {
        str.getClass();
        StringBuilder sb = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = Charsets.UTF_8.newEncoder();
        charsetEncoderNewEncoder.getClass();
        int length = str.length();
        kotlinx.io.b bVar = new kotlinx.io.b();
        if (length > 0) {
            int i2 = 0;
            do {
                byte[] bArrM = in.swiggy.android.widget.clustercard.di.a.m(charsetEncoderNewEncoder, str, i2, length);
                bVar.v(bArrM.length, bArrM);
                int length2 = bArrM.length;
                if (length2 < 0) {
                    defpackage.e.f("Check failed.");
                    return null;
                }
                i2 += length2;
            } while (i2 < length);
        }
        f(bVar, new androidx.activity.compose.h(sb, z, 9));
        return sb.toString();
    }

    public static final void f(kotlinx.io.b bVar, Function1 function1) {
        while (!bVar.g()) {
            while (!bVar.g()) {
                function1.invoke(Byte.valueOf(bVar.readByte()));
            }
        }
    }

    public static final String g(byte b2) {
        int i2 = (b2 & 255) >> 4;
        int i3 = b2 & 15;
        return new String(new char[]{'%', (char) ((i2 < 0 || i2 >= 10) ? ((char) (i2 + 65)) - '\n' : i2 + 48), (char) ((i3 < 0 || i3 >= 10) ? ((char) (i3 + 65)) - '\n' : i3 + 48)});
    }
}
