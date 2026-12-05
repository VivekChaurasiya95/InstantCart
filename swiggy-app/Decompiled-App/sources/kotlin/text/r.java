package kotlin.text;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public class r extends q {
    public static String b(String str) {
        return kotlin.sequences.s.k(kotlin.sequences.s.l(new kotlin.io.o(str, 3), new l("    ", 1)), "\n");
    }

    public static String c(String str) {
        List listC;
        int length;
        k kVar = new k(str);
        if (kVar.hasNext()) {
            Object next = kVar.next();
            if (kVar.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (kVar.hasNext()) {
                    arrayList.add(kVar.next());
                }
                listC = arrayList;
            } else {
                listC = kotlin.collections.z.c(next);
            }
        } else {
            listC = EmptyList.f87280a;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listC) {
            if (!StringsKt.T((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!CharsKt.c(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList3.add(Integer.valueOf(length));
        }
        Integer num = (Integer) CollectionsKt.g0(arrayList3);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listC.size();
        int size = listC.size() - 1;
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = listC.iterator();
        while (true) {
            if (!it2.hasNext()) {
                StringBuilder sb = new StringBuilder(length3);
                CollectionsKt.Z(arrayList4, sb, "\n", null, 124);
                return sb.toString();
            }
            Object next2 = it2.next();
            int i2 = length + 1;
            if (length < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            String str3 = (String) next2;
            String strD = ((length == 0 || length == size) && StringsKt.T(str3)) ? null : b0.D(iIntValue, str3);
            if (strD != null) {
                arrayList4.add(strD);
            }
            length = i2;
        }
    }

    public static String d(String str) {
        List listC;
        if (StringsKt.T(CLConstants.SALT_DELIMETER)) {
            com.google.gson.internal.c.t("marginPrefix must be non-blank string.");
            return null;
        }
        k kVar = new k(str);
        if (kVar.hasNext()) {
            Object next = kVar.next();
            if (kVar.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (kVar.hasNext()) {
                    arrayList.add(kVar.next());
                }
                listC = arrayList;
            } else {
                listC = kotlin.collections.z.c(next);
            }
        } else {
            listC = EmptyList.f87280a;
        }
        int length = str.length();
        listC.size();
        int size = listC.size() - 1;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        for (Object obj : listC) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            String str2 = (String) obj;
            if ((i2 == 0 || i2 == size) && StringsKt.T(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        i4 = -1;
                        break;
                    }
                    if (!CharsKt.c(str2.charAt(i4))) {
                        break;
                    }
                    i4++;
                }
                String strSubstring = (i4 != -1 && x.w(i4, str2, CLConstants.SALT_DELIMETER, false)) ? str2.substring(CLConstants.SALT_DELIMETER.length() + i4) : null;
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList2.add(str2);
            }
            i2 = i3;
        }
        StringBuilder sb = new StringBuilder(length);
        CollectionsKt.Z(arrayList2, sb, "\n", null, 124);
        return sb.toString();
    }
}
