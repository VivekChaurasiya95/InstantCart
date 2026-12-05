package com.caverock.androidsvg;

import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CSSParser$MediaType f15793a;
    public final CSSParser$Source b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15794c = false;

    public m(CSSParser$MediaType cSSParser$MediaType, CSSParser$Source cSSParser$Source) {
        this.f15793a = cSSParser$MediaType;
        this.b = cSSParser$Source;
    }

    public static int a(ArrayList arrayList, int i2, x0 x0Var) {
        int i3 = 0;
        if (i2 < 0) {
            return 0;
        }
        Object obj = arrayList.get(i2);
        v0 v0Var = x0Var.b;
        if (obj != v0Var) {
            return -1;
        }
        Iterator it = v0Var.d().iterator();
        while (it.hasNext()) {
            if (((z0) it.next()) == x0Var) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    public static ArrayList c(c cVar) {
        ArrayList arrayList = new ArrayList();
        while (!cVar.m()) {
            String str = (String) cVar.f15774c;
            String strSubstring = null;
            if (!cVar.m()) {
                int i2 = cVar.f15773a;
                char cCharAt = str.charAt(i2);
                if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                    cVar.f15773a = i2;
                } else {
                    int iG = cVar.g();
                    while (true) {
                        if ((iG < 65 || iG > 90) && (iG < 97 || iG > 122)) {
                            break;
                        }
                        iG = cVar.g();
                    }
                    strSubstring = str.substring(i2, cVar.f15773a);
                }
            }
            if (strSubstring == null) {
                break;
            }
            try {
                arrayList.add(CSSParser$MediaType.valueOf(strSubstring));
            } catch (IllegalArgumentException unused) {
            }
            if (!cVar.x()) {
                break;
            }
        }
        return arrayList;
    }

    public static boolean f(k kVar, int i2, ArrayList arrayList, int i3, x0 x0Var) {
        l lVar = (l) kVar.f15789a.get(i2);
        if (!i(lVar, x0Var)) {
            return false;
        }
        CSSParser$Combinator cSSParser$Combinator = lVar.f15790a;
        if (cSSParser$Combinator == CSSParser$Combinator.DESCENDANT) {
            if (i2 != 0) {
                while (i3 >= 0) {
                    if (!h(kVar, i2 - 1, arrayList, i3)) {
                        i3--;
                    }
                }
                return false;
            }
            return true;
        }
        if (cSSParser$Combinator == CSSParser$Combinator.CHILD) {
            return h(kVar, i2 - 1, arrayList, i3);
        }
        int iA = a(arrayList, i3, x0Var);
        if (iA <= 0) {
            return false;
        }
        return f(kVar, i2 - 1, arrayList, i3, (x0) x0Var.b.d().get(iA - 1));
    }

    public static boolean g(k kVar, x0 x0Var) {
        ArrayList arrayList = new ArrayList();
        Object obj = x0Var.b;
        while (true) {
            if (obj == null) {
                break;
            }
            arrayList.add(0, obj);
            obj = ((z0) obj).b;
        }
        int size = arrayList.size() - 1;
        ArrayList arrayList2 = kVar.f15789a;
        int size2 = arrayList2 == null ? 0 : arrayList2.size();
        ArrayList arrayList3 = kVar.f15789a;
        if (size2 == 1) {
            return i((l) arrayList3.get(0), x0Var);
        }
        return f(kVar, (arrayList3 != null ? arrayList3.size() : 0) - 1, arrayList, size, x0Var);
    }

    public static boolean h(k kVar, int i2, ArrayList arrayList, int i3) {
        l lVar = (l) kVar.f15789a.get(i2);
        x0 x0Var = (x0) arrayList.get(i3);
        if (!i(lVar, x0Var)) {
            return false;
        }
        CSSParser$Combinator cSSParser$Combinator = lVar.f15790a;
        if (cSSParser$Combinator == CSSParser$Combinator.DESCENDANT) {
            if (i2 != 0) {
                while (i3 > 0) {
                    i3--;
                    if (h(kVar, i2 - 1, arrayList, i3)) {
                    }
                }
                return false;
            }
            return true;
        }
        if (cSSParser$Combinator == CSSParser$Combinator.CHILD) {
            return h(kVar, i2 - 1, arrayList, i3 - 1);
        }
        int iA = a(arrayList, i3, x0Var);
        if (iA <= 0) {
            return false;
        }
        return f(kVar, i2 - 1, arrayList, i3, (x0) x0Var.b.d().get(iA - 1));
    }

    public static boolean i(l lVar, x0 x0Var) {
        ArrayList arrayList;
        String str = lVar.b;
        if (str != null && !str.equals(x0Var.o().toLowerCase(Locale.US))) {
            return false;
        }
        ArrayList<b> arrayList2 = lVar.f15791c;
        if (arrayList2 != null) {
            for (b bVar : arrayList2) {
                String str2 = bVar.f15756a;
                String str3 = bVar.f15757c;
                if (str2.equals("id")) {
                    if (!str3.equals(x0Var.f15847c)) {
                        return false;
                    }
                } else if (!str2.equals("class") || (arrayList = x0Var.f15851g) == null || !arrayList.contains(str3)) {
                    return false;
                }
            }
        }
        ArrayList arrayList3 = lVar.f15792d;
        if (arrayList3 == null) {
            return true;
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            if (!((d) it.next()).a(x0Var)) {
                return false;
            }
        }
        return true;
    }

    public final void b(com.airbnb.lottie.animation.content.c cVar, c cVar2) throws CSSParseException {
        int iIntValue;
        char cCharAt;
        int iZ;
        String strB = cVar2.B();
        cVar2.y();
        if (strB == null) {
            throw new CSSParseException("Invalid '@' rule");
        }
        int i2 = 0;
        if (!this.f15794c && strB.equals("media")) {
            ArrayList arrayListC = c(cVar2);
            if (!cVar2.j('{')) {
                throw new CSSParseException("Invalid @media rule: missing rule set");
            }
            cVar2.y();
            Iterator it = arrayListC.iterator();
            while (true) {
                if (!it.hasNext()) {
                    e(cVar2);
                    break;
                }
                CSSParser$MediaType cSSParser$MediaType = (CSSParser$MediaType) it.next();
                if (cSSParser$MediaType == CSSParser$MediaType.all || cSSParser$MediaType == this.f15793a) {
                    this.f15794c = true;
                    cVar.c(e(cVar2));
                    this.f15794c = false;
                    break;
                }
            }
            if (!cVar2.m() && !cVar2.j('}')) {
                throw new CSSParseException("Invalid @media rule: expected '}' at end of rule set");
            }
        } else if (this.f15794c || !strB.equals("import")) {
            androidx.compose.ui.unit.a.v("Ignoring @", strB, " rule", "CSSParser");
            while (!cVar2.m() && ((iIntValue = cVar2.p().intValue()) != 59 || i2 != 0)) {
                if (iIntValue != 123) {
                    if (iIntValue == 125 && i2 > 0 && (i2 = i2 - 1) == 0) {
                        break;
                    }
                } else {
                    i2++;
                }
            }
        } else {
            String strA = null;
            if (!cVar2.m()) {
                int i3 = cVar2.f15773a;
                if (cVar2.k("url(")) {
                    cVar2.y();
                    String strA2 = cVar2.A();
                    if (strA2 == null) {
                        String str = (String) cVar2.f15774c;
                        StringBuilder sb = new StringBuilder();
                        while (!cVar2.m() && (cCharAt = str.charAt(cVar2.f15773a)) != '\'' && cCharAt != '\"' && cCharAt != '(' && cCharAt != ')' && !h2.o(cCharAt) && !Character.isISOControl((int) cCharAt)) {
                            cVar2.f15773a++;
                            if (cCharAt == '\\') {
                                if (!cVar2.m()) {
                                    int i4 = cVar2.f15773a;
                                    cVar2.f15773a = i4 + 1;
                                    cCharAt = str.charAt(i4);
                                    if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\f') {
                                        int iZ2 = c.z(cCharAt);
                                        if (iZ2 != -1) {
                                            for (int i5 = 1; i5 <= 5 && !cVar2.m() && (iZ = c.z(str.charAt(cVar2.f15773a))) != -1; i5++) {
                                                cVar2.f15773a++;
                                                iZ2 = (iZ2 * 16) + iZ;
                                            }
                                            sb.append((char) iZ2);
                                        }
                                    }
                                }
                            }
                            sb.append(cCharAt);
                        }
                        strA2 = sb.length() == 0 ? null : sb.toString();
                    }
                    if (strA2 == null) {
                        cVar2.f15773a = i3;
                    } else {
                        cVar2.y();
                        if (cVar2.m() || cVar2.k(")")) {
                            strA = strA2;
                        } else {
                            cVar2.f15773a = i3;
                        }
                    }
                }
            }
            if (strA == null) {
                strA = cVar2.A();
            }
            if (strA == null) {
                throw new CSSParseException("Invalid @import rule: expected string or url()");
            }
            cVar2.y();
            c(cVar2);
            if (!cVar2.m() && !cVar2.j(';')) {
                throw new CSSParseException("Invalid @media rule: expected '}' at end of rule set");
            }
        }
        cVar2.y();
    }

    public final boolean d(com.airbnb.lottie.animation.content.c cVar, c cVar2) throws CSSParseException {
        ArrayList<k> arrayListC = cVar2.C();
        if (arrayListC == null || arrayListC.isEmpty()) {
            return false;
        }
        if (!cVar2.j('{')) {
            throw new CSSParseException("Malformed rule block: expected '{'");
        }
        cVar2.y();
        r0 r0Var = new r0();
        do {
            String strB = cVar2.B();
            cVar2.y();
            if (!cVar2.j(':')) {
                throw new CSSParseException("Expected ':'");
            }
            cVar2.y();
            String str = (String) cVar2.f15774c;
            String strSubstring = null;
            if (!cVar2.m()) {
                int i2 = cVar2.f15773a;
                int iCharAt = str.charAt(i2);
                int i3 = i2;
                while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && iCharAt != 10 && iCharAt != 13) {
                    if (!h2.o(iCharAt)) {
                        i3 = cVar2.f15773a + 1;
                    }
                    iCharAt = cVar2.g();
                }
                if (cVar2.f15773a > i2) {
                    strSubstring = str.substring(i2, i3);
                } else {
                    cVar2.f15773a = i2;
                }
            }
            if (strSubstring == null) {
                throw new CSSParseException("Expected property value");
            }
            cVar2.y();
            if (cVar2.j('!')) {
                cVar2.y();
                if (!cVar2.k("important")) {
                    throw new CSSParseException("Malformed rule set: found unexpected '!'");
                }
                cVar2.y();
            }
            cVar2.j(';');
            j2.E(r0Var, strB, strSubstring);
            cVar2.y();
            if (cVar2.m()) {
                break;
            }
        } while (!cVar2.j('}'));
        cVar2.y();
        for (k kVar : arrayListC) {
            j jVar = new j();
            jVar.f15779a = kVar;
            jVar.b = r0Var;
            jVar.f15780c = this.b;
            cVar.a(jVar);
        }
        return true;
    }

    public final com.airbnb.lottie.animation.content.c e(c cVar) {
        com.airbnb.lottie.animation.content.c cVar2 = new com.airbnb.lottie.animation.content.c((byte) 0, 1);
        while (!cVar.m()) {
            try {
                if (!cVar.k("<!--") && !cVar.k("-->")) {
                    if (!cVar.j('@')) {
                        if (!d(cVar2, cVar)) {
                            break;
                        }
                    } else {
                        b(cVar2, cVar);
                    }
                }
            } catch (CSSParseException e2) {
                LogInstrumentation.e("CSSParser", "CSS parser terminated early due to error: " + e2.getMessage());
                return cVar2;
            }
        }
        return cVar2;
    }
}
