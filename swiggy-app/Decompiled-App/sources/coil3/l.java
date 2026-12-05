package coil3;

import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okio.e0;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.core.view.accessibility.d f13677a = new androidx.core.view.accessibility.d(Boolean.TRUE);

    public static t a(String str) {
        String str2 = e0.b;
        StringBuilder sb = new StringBuilder();
        sb.append("file");
        sb.append(':');
        if (str != null) {
            sb.append(str);
        }
        return new t(sb.toString(), str2, "file", null, str);
    }

    public static final String b(t tVar) {
        List listC = c(tVar);
        String str = tVar.b;
        if (listC.isEmpty()) {
            return null;
        }
        String str2 = tVar.f13873e;
        str2.getClass();
        if (!x.x(str2, str, false)) {
            str = "";
        }
        return CollectionsKt.b0(listC, tVar.b, str, null, null, 60);
    }

    public static final List c(t tVar) {
        String str = tVar.f13873e;
        if (str == null) {
            return EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = -1;
        while (i2 < str.length()) {
            int i3 = i2 + 1;
            int iQ = StringsKt.Q(str, IOUtils.DIR_SEPARATOR_UNIX, i3, 4);
            if (iQ == -1) {
                iQ = str.length();
            }
            String strSubstring = str.substring(i3, iQ);
            if (strSubstring.length() > 0) {
                arrayList.add(strSubstring);
            }
            i2 = iQ;
        }
        return arrayList;
    }

    public static final String d(String str, byte[] bArr) {
        int length = str.length();
        int iMax = Math.max(0, length - 2);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= iMax) {
                if (i2 == i3) {
                    return str;
                }
                if (i2 >= length) {
                    return x.n(0, bArr, i3, 5);
                }
            } else if (str.charAt(i2) == '%') {
                int i4 = i2 + 3;
                try {
                    bArr[i3] = (byte) Integer.parseInt(str.substring(i2 + 1, i4), CharsKt.checkRadix(16));
                    i3++;
                    i2 = i4;
                } catch (NumberFormatException unused) {
                    bArr[i3] = (byte) str.charAt(i2);
                    i3++;
                    i2++;
                }
            }
            bArr[i3] = (byte) str.charAt(i2);
            i3++;
            i2++;
        }
    }

    public static t e(String str) {
        String strSubstring;
        String strSubstring2;
        String str2 = e0.b;
        String strT = !Intrinsics.e(str2, RemoteSettings.FORWARD_SLASH_STRING) ? x.t(str, str2, RemoteSettings.FORWARD_SLASH_STRING, false) : str;
        boolean z = true;
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        while (i2 < strT.length()) {
            char cCharAt = strT.charAt(i2);
            if (cCharAt != '#') {
                if (cCharAt != '/') {
                    if (cCharAt != ':') {
                        if (cCharAt == '?' && i5 == -1 && i3 == -1) {
                            i5 = i2 + 1;
                        }
                    } else if (z && i5 == -1 && i3 == -1) {
                        int i8 = i2 + 2;
                        if (i8 < str.length() && str.charAt(i2 + 1) == '/' && str.charAt(i8) == '/') {
                            i6 = i2 + 3;
                            z = false;
                            i7 = i2;
                            i2 = i8;
                        } else if (strT.equals(str)) {
                            i4 = i2 + 1;
                            i7 = i2;
                            i2 = i4;
                            i6 = i2;
                        }
                    }
                } else if (i4 == -1 && i5 == -1 && i3 == -1) {
                    i4 = i6 == -1 ? 0 : i2;
                    z = false;
                }
            } else if (i3 == -1) {
                i3 = i2 + 1;
            }
            i2++;
        }
        int iMin = Math.min(i3 == -1 ? Integer.MAX_VALUE : i3 - 1, strT.length());
        int iMin2 = Math.min(i5 == -1 ? Integer.MAX_VALUE : i5 - 1, iMin);
        if (i6 != -1) {
            strSubstring2 = strT.substring(0, i7);
            strSubstring = strT.substring(i6, Math.min(i4 != -1 ? i4 : Integer.MAX_VALUE, iMin2));
        } else {
            strSubstring = null;
            strSubstring2 = null;
        }
        String strSubstring3 = i4 != -1 ? strT.substring(i4, iMin2) : null;
        String strSubstring4 = i5 != -1 ? strT.substring(i5, iMin) : null;
        String strSubstring5 = i3 != -1 ? strT.substring(i3, strT.length()) : null;
        byte[] bArr = new byte[Math.max(0, Math.max(strSubstring2 != null ? strSubstring2.length() : 0, Math.max(strSubstring != null ? strSubstring.length() : 0, Math.max(strSubstring3 != null ? strSubstring3.length() : 0, Math.max(strSubstring4 != null ? strSubstring4.length() : 0, strSubstring5 != null ? strSubstring5.length() : 0)))) - 2)];
        String str3 = strSubstring4;
        String strD = strSubstring2 != null ? d(strSubstring2, bArr) : null;
        String strD2 = strSubstring != null ? d(strSubstring, bArr) : null;
        String strD3 = strSubstring3 != null ? d(strSubstring3, bArr) : null;
        if (str3 != null) {
            d(str3, bArr);
        }
        if (strSubstring5 != null) {
            d(strSubstring5, bArr);
        }
        return new t(strT, str2, strD, strD2, strD3);
    }
}
