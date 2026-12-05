package io.ktor.http;

import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes8.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f86241a = kotlin.collections.z.c("");

    public static final int a(int i2, int i3, String str) {
        boolean z = false;
        while (i2 < i3) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != ':') {
                if (cCharAt == '[') {
                    z = true;
                } else if (cCharAt == ']') {
                    z = false;
                }
            } else if (!z) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static final y b(y yVar, String str) {
        yVar.getClass();
        str.getClass();
        if (StringsKt.T(str)) {
            return yVar;
        }
        try {
            c(yVar, str);
            return yVar;
        } catch (Throwable th) {
            throw new URLParserException("Fail to parse url: ".concat(str), th);
        }
    }

    public static final void c(y yVar, String str) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        io.ktor.util.h xVar;
        List listD0;
        int iIntValue;
        yVar.getClass();
        str.getClass();
        int length = str.length();
        int i10 = 0;
        while (true) {
            i2 = -1;
            if (i10 >= length) {
                i10 = -1;
                break;
            } else if (!CharsKt.c(str.charAt(i10))) {
                break;
            } else {
                i10++;
            }
        }
        int length2 = str.length() - 1;
        if (length2 < 0) {
            length2 = -1;
            break;
        }
        while (true) {
            int i11 = length2 - 1;
            if (!CharsKt.c(str.charAt(length2))) {
                break;
            }
            if (i11 < 0) {
                length2 = -1;
                break;
            }
            length2 = i11;
        }
        int i12 = length2 + 1;
        char cCharAt = str.charAt(i10);
        char c2 = 'A';
        if (('a' > cCharAt || cCharAt >= '{') && ('A' > cCharAt || cCharAt >= '[')) {
            i3 = i10;
            i4 = i3;
        } else {
            i3 = i10;
            i4 = -1;
        }
        while (true) {
            if (i3 < i12) {
                char cCharAt2 = str.charAt(i3);
                if (cCharAt2 == ':') {
                    if (i4 == -1) {
                        i5 = i3 - i10;
                        break;
                    } else {
                        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i4, "Illegal character in scheme at position "));
                        return;
                    }
                }
                if (cCharAt2 != '#' && cCharAt2 != '/' && cCharAt2 != '?') {
                    if (i4 == -1 && (('a' > cCharAt2 || cCharAt2 >= '{') && (('A' > cCharAt2 || cCharAt2 >= '[') && (('0' > cCharAt2 || cCharAt2 >= ':') && cCharAt2 != '.' && cCharAt2 != '+' && cCharAt2 != '-')))) {
                        i4 = i3;
                    }
                    i3++;
                }
            }
            i5 = -1;
            break;
        }
        int i13 = 1;
        if (i5 > 0) {
            String strSubstring = str.substring(i10, i10 + i5);
            URLProtocol uRLProtocol = URLProtocol.f86104c;
            int length3 = strSubstring.length();
            int i14 = 0;
            while (true) {
                if (i14 >= length3) {
                    i14 = -1;
                    break;
                }
                char cCharAt3 = strSubstring.charAt(i14);
                if ((('A' > cCharAt3 || cCharAt3 >= '[') ? (cCharAt3 < 0 || cCharAt3 >= 128) ? Character.toLowerCase(cCharAt3) : cCharAt3 : (char) (cCharAt3 + SafeJsonPrimitive.NULL_CHAR)) != cCharAt3) {
                    break;
                } else {
                    i14++;
                }
            }
            if (i14 != -1) {
                StringBuilder sb = new StringBuilder(strSubstring.length());
                sb.append((CharSequence) strSubstring, 0, i14);
                int length4 = strSubstring.length() - 1;
                if (i14 <= length4) {
                    while (true) {
                        char cCharAt4 = strSubstring.charAt(i14);
                        if (c2 <= cCharAt4 && cCharAt4 < '[') {
                            cCharAt4 = (char) (cCharAt4 + SafeJsonPrimitive.NULL_CHAR);
                        } else if (cCharAt4 < 0 || cCharAt4 >= 128) {
                            cCharAt4 = Character.toLowerCase(cCharAt4);
                        }
                        sb.append(cCharAt4);
                        if (i14 == length4) {
                            break;
                        }
                        i14++;
                        c2 = 'A';
                    }
                }
                strSubstring = sb.toString();
            }
            URLProtocol uRLProtocol2 = (URLProtocol) URLProtocol.f86105d.get(strSubstring);
            if (uRLProtocol2 == null) {
                uRLProtocol2 = new URLProtocol(strSubstring, 0);
            }
            yVar.f86234d = uRLProtocol2;
            i10 += i5 + 1;
        }
        if (yVar.d().f86106a.equals("data")) {
            yVar.f86232a = str.substring(i10, i12);
            return;
        }
        int i15 = 0;
        while (true) {
            i6 = i10 + i15;
            if (i6 >= i12 || str.charAt(i6) != '/') {
                break;
            } else {
                i15++;
            }
        }
        if (yVar.d().f86106a.equals("file")) {
            if (i15 == 1) {
                yVar.f86232a = "";
                in.swiggy.android.menupage.fragment.g.A(yVar, str.substring(i6, i12));
                return;
            }
            if (i15 != 2) {
                if (i15 != 3) {
                    com.google.gson.internal.c.t("Invalid file url: ".concat(str));
                    return;
                } else {
                    yVar.f86232a = "";
                    in.swiggy.android.menupage.fragment.g.A(yVar, RemoteSettings.FORWARD_SLASH_STRING.concat(str.substring(i6, i12)));
                    return;
                }
            }
            int iQ = StringsKt.Q(str, IOUtils.DIR_SEPARATOR_UNIX, i6, 4);
            if (iQ == -1 || iQ == i12) {
                yVar.f86232a = str.substring(i6, i12);
                return;
            } else {
                yVar.f86232a = str.substring(i6, iQ);
                in.swiggy.android.menupage.fragment.g.A(yVar, str.substring(iQ, i12));
                return;
            }
        }
        if (yVar.d().f86106a.equals("mailto")) {
            if (i15 != 0) {
                com.google.gson.internal.c.t("Failed requirement.");
                return;
            }
            int iR = StringsKt.R(str, "@", i6, false, 4);
            if (iR == -1) {
                com.google.gson.internal.c.t(defpackage.w.D("Invalid mailto url: ", str, ", it should contain '@'."));
                return;
            }
            String strC = a.c(str.substring(i6, iR));
            yVar.f86235e = strC != null ? a.e(strC, false) : null;
            yVar.f86232a = str.substring(iR + 1, i12);
            return;
        }
        if (yVar.d().f86106a.equals("about")) {
            if (i15 == 0) {
                yVar.f86232a = str.substring(i6, i12);
                return;
            } else {
                com.google.gson.internal.c.t("Failed requirement.");
                return;
            }
        }
        if (yVar.d().f86106a.equals("tel")) {
            if (i15 == 0) {
                yVar.f86232a = str.substring(i6, i12);
                return;
            } else {
                com.google.gson.internal.c.t("Failed requirement.");
                return;
            }
        }
        if (i15 >= 2) {
            while (true) {
                char[] cArr = new char[5];
                int i16 = 0;
                for (int i17 = 5; i16 < i17; i17 = 5) {
                    cArr[i16] = "@/\\?#".charAt(i16);
                    i16++;
                }
                int iZ = StringsKt__StringsKt.z(str, cArr, i6, false);
                Integer numValueOf = Integer.valueOf(iZ);
                if (iZ <= 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : i12;
                if (iIntValue >= i12 || str.charAt(iIntValue) != '@') {
                    break;
                }
                int iA = a(i6, iIntValue, str);
                if (iA != -1) {
                    yVar.f86235e = str.substring(i6, iA);
                    yVar.f86236f = str.substring(iA + 1, iIntValue);
                } else {
                    yVar.f86235e = str.substring(i6, iIntValue);
                }
                i6 = iIntValue + 1;
            }
            int iA2 = a(i6, iIntValue, str);
            Integer numValueOf2 = Integer.valueOf(iA2);
            if (iA2 <= 0) {
                numValueOf2 = null;
            }
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : iIntValue;
            yVar.f86232a = str.substring(i6, iIntValue2);
            int i18 = iIntValue2 + 1;
            yVar.e(i18 < iIntValue ? Integer.parseInt(str.substring(i18, iIntValue)) : 0);
            i6 = iIntValue;
        }
        List list = f86241a;
        if (i6 >= i12) {
            if (str.charAt(length2) != '/') {
                list = EmptyList.f87280a;
            }
            list.getClass();
            yVar.f86238h = list;
            return;
        }
        List listQ = i15 == 0 ? CollectionsKt.Q(yVar.f86238h) : EmptyList.f87280a;
        listQ.getClass();
        yVar.f86238h = listQ;
        char[] cArr2 = new char[2];
        for (int i19 = 0; i19 < 2; i19++) {
            cArr2[i19] = "?#".charAt(i19);
        }
        int iZ2 = StringsKt__StringsKt.z(str, cArr2, i6, false);
        Integer numValueOf3 = Integer.valueOf(iZ2);
        if (iZ2 <= 0) {
            numValueOf3 = null;
        }
        int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : i12;
        if (iIntValue3 > i6) {
            String strSubstring2 = str.substring(i6, iIntValue3);
            Collection collection = (yVar.f86238h.size() == 1 && ((CharSequence) CollectionsKt.U(yVar.f86238h)).length() == 0) ? EmptyList.f87280a : yVar.f86238h;
            if (strSubstring2.equals(RemoteSettings.FORWARD_SLASH_STRING)) {
                listD0 = list;
                i7 = 0;
            } else {
                i7 = 0;
                listD0 = StringsKt.d0(strSubstring2, new char[]{IOUtils.DIR_SEPARATOR_UNIX});
            }
            if (i15 != 1) {
                list = EmptyList.f87280a;
            }
            yVar.f86238h = CollectionsKt.j0(CollectionsKt.j0(listD0, list), collection);
            i6 = iIntValue3;
        } else {
            i7 = 0;
        }
        if (i6 < i12 && str.charAt(i6) == '?') {
            int i20 = i6 + 1;
            if (i20 == i12) {
                yVar.b = true;
                i6 = i12;
            } else {
                int iQ2 = StringsKt.Q(str, '#', i20, 4);
                Integer numValueOf4 = iQ2 > 0 ? Integer.valueOf(iQ2) : null;
                int iIntValue4 = numValueOf4 != null ? numValueOf4.intValue() : i12;
                String strSubstring3 = str.substring(i20, iIntValue4);
                if (strSubstring3.length() - 1 < 0) {
                    w.b.getClass();
                    xVar = v.b;
                } else {
                    v vVar = w.b;
                    n nVar = new n(i13);
                    int length5 = strSubstring3.length() - 1;
                    if (length5 >= 0) {
                        int i21 = -1;
                        i8 = i7;
                        int i22 = i8;
                        i9 = i22;
                        while (true) {
                            if (i8 != 1000) {
                                char cCharAt5 = strSubstring3.charAt(i22);
                                if (cCharAt5 == '&') {
                                    in.swiggy.android.instamart_widgets.di.a.d(nVar, strSubstring3, i9, i21, i22);
                                    i8++;
                                    i21 = -1;
                                    i9 = i22 + 1;
                                } else if (cCharAt5 == '=' && i21 == -1) {
                                    i21 = i22;
                                }
                                if (i22 != length5) {
                                    i22++;
                                } else {
                                    i2 = i21;
                                }
                            }
                            Map map = (Map) nVar.b;
                            map.getClass();
                            xVar = new x(map, true);
                        }
                    } else {
                        i8 = i7;
                        i9 = i8;
                    }
                    if (i8 != 1000) {
                        in.swiggy.android.instamart_widgets.di.a.d(nVar, strSubstring3, i9, i2, strSubstring3.length());
                    }
                    Map map2 = (Map) nVar.b;
                    map2.getClass();
                    xVar = new x(map2, true);
                }
                xVar.b(new io.ktor.client.engine.i(yVar, 2));
                i6 = iIntValue4;
            }
        }
        if (i6 >= i12 || str.charAt(i6) != '#') {
            return;
        }
        yVar.f86237g = str.substring(i6 + 1, i12);
    }
}
