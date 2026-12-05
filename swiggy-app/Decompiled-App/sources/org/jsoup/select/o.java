package org.jsoup.select;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f90376d = {",", ">", "+", "~", " "};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f90377e = {"=", "!=", "^=", "$=", "*=", "~="};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f90378f = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f90379g = Pattern.compile("([+-])?(\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.moengage.core.internal.ads.b f90380a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f90381c;

    public static m h(String str) {
        try {
            o oVar = new o();
            oVar.f90381c = new ArrayList();
            coil3.network.g.K(str);
            String strTrim = str.trim();
            oVar.b = strTrim;
            oVar.f90380a = new com.moengage.core.internal.ads.b(strTrim);
            return oVar.g();
        } catch (IllegalArgumentException e2) {
            throw new Selector$SelectorParseException(e2.getMessage(), new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:42:0x0101  */
    /* JADX WARN: Code duplicated, block: B:43:0x0110  */
    /* JADX WARN: Code duplicated, block: B:45:0x012b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0137  */
    /* JADX WARN: Code duplicated, block: B:49:0x013c  */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x013c, please report this as an issue */
    public final void a(char c2) {
        m aVar;
        Object obj;
        boolean z;
        c bVar;
        ArrayList arrayList = this.f90381c;
        com.moengage.core.internal.ads.b bVar2 = this.f90380a;
        bVar2.f();
        StringBuilder sbA = org.jsoup.internal.b.a();
        while (!bVar2.i()) {
            if (bVar2.k("(")) {
                sbA.append("(");
                sbA.append(bVar2.a('(', ')'));
                sbA.append(")");
            } else if (bVar2.k("[")) {
                sbA.append("[");
                sbA.append(bVar2.a('[', ']'));
                sbA.append("]");
            } else if (bVar2.l(f90376d)) {
                break;
            } else {
                sbA.append(bVar2.c());
            }
        }
        m mVarH = h(org.jsoup.internal.b.g(sbA));
        if (arrayList.size() == 1) {
            aVar = (m) arrayList.get(0);
            if ((aVar instanceof b) && c2 != ',') {
                b bVar3 = (b) aVar;
                int i2 = bVar3.b;
                m mVar = i2 > 0 ? (m) bVar3.f90366a.get(i2 - 1) : null;
                obj = aVar;
                aVar = mVar;
                z = true;
            }
            arrayList.clear();
            if (c2 == '>') {
                p pVar = new p(1);
                pVar.f90382a = aVar;
                bVar = new a(mVarH, pVar);
            } else if (c2 == ' ') {
                p pVar2 = new p(4);
                pVar2.f90382a = aVar;
                bVar = new a(mVarH, pVar2);
            } else if (c2 == '+') {
                p pVar3 = new p(2);
                pVar3.f90382a = aVar;
                bVar = new a(mVarH, pVar3);
            } else if (c2 == '~') {
                p pVar4 = new p(5);
                pVar4.f90382a = aVar;
                bVar = new a(mVarH, pVar4);
            } else {
                if (c2 == ',') {
                    throw new Selector$SelectorParseException("Unknown combinator: " + c2, new Object[0]);
                }
                if (aVar instanceof b) {
                    c cVar = (b) aVar;
                    ArrayList arrayList2 = cVar.f90366a;
                    arrayList2.add(mVarH);
                    cVar.b = arrayList2.size();
                    bVar = cVar;
                } else {
                    bVar = new b();
                    ArrayList arrayList3 = bVar.f90366a;
                    arrayList3.add(aVar);
                    bVar.b = arrayList3.size();
                    arrayList3.add(mVarH);
                    bVar.b = arrayList3.size();
                }
            }
            if (z) {
                b bVar4 = (b) obj;
                bVar4.f90366a.set(bVar4.b - 1, bVar);
            } else {
                obj = bVar;
            }
            arrayList.add(obj);
        }
        aVar = new a(arrayList);
        obj = aVar;
        z = false;
        arrayList.clear();
        if (c2 == '>') {
            p pVar5 = new p(1);
            pVar5.f90382a = aVar;
            bVar = new a(mVarH, pVar5);
        } else if (c2 == ' ') {
            p pVar6 = new p(4);
            pVar6.f90382a = aVar;
            bVar = new a(mVarH, pVar6);
        } else if (c2 == '+') {
            p pVar7 = new p(2);
            pVar7.f90382a = aVar;
            bVar = new a(mVarH, pVar7);
        } else if (c2 == '~') {
            p pVar8 = new p(5);
            pVar8.f90382a = aVar;
            bVar = new a(mVarH, pVar8);
        } else {
            if (c2 == ',') {
                throw new Selector$SelectorParseException("Unknown combinator: " + c2, new Object[0]);
            }
            if (aVar instanceof b) {
                c cVar2 = (b) aVar;
                ArrayList arrayList4 = cVar2.f90366a;
                arrayList4.add(mVarH);
                cVar2.b = arrayList4.size();
                bVar = cVar2;
            } else {
                bVar = new b();
                ArrayList arrayList5 = bVar.f90366a;
                arrayList5.add(aVar);
                bVar.b = arrayList5.size();
                arrayList5.add(mVarH);
                bVar.b = arrayList5.size();
            }
        }
        if (z) {
            b bVar5 = (b) obj;
            bVar5.f90366a.set(bVar5.b - 1, bVar);
        } else {
            obj = bVar;
        }
        arrayList.add(obj);
    }

    public final int b() {
        boolean z;
        String strTrim = this.f90380a.b().trim();
        String[] strArr = org.jsoup.internal.b.f90262a;
        if (strTrim != null && strTrim.length() != 0) {
            int length = strTrim.length();
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = true;
                    break;
                }
                if (!Character.isDigit(strTrim.codePointAt(i2))) {
                    z = false;
                    break;
                }
                i2++;
            }
        } else {
            z = false;
            break;
        }
        if (z) {
            return Integer.parseInt(strTrim);
        }
        com.google.gson.internal.c.t("Index must be numeric");
        return 0;
    }

    public final void c(boolean z) {
        com.moengage.core.internal.ads.b bVar = this.f90380a;
        bVar.d(z ? ":containsOwn" : ":contains");
        String strO = com.moengage.core.internal.ads.b.o(bVar.a('(', ')'));
        coil3.network.g.L(strO, ":contains(text) query must not be empty");
        ArrayList arrayList = this.f90381c;
        if (z) {
            e eVar = new e(4);
            eVar.b = org.jsoup.internal.a.a(strO);
            arrayList.add(eVar);
        } else {
            e eVar2 = new e(5);
            eVar2.b = org.jsoup.internal.a.a(strO);
            arrayList.add(eVar2);
        }
    }

    public final void d(boolean z, boolean z2) {
        int i2;
        int i3;
        ArrayList arrayList = this.f90381c;
        String strB = org.jsoup.internal.a.b(this.f90380a.b());
        Matcher matcher = f90378f.matcher(strB);
        Matcher matcher2 = f90379g.matcher(strB);
        if ("odd".equals(strB)) {
            i3 = 2;
            i2 = 1;
        } else {
            if ("even".equals(strB)) {
                i3 = 2;
            } else if (matcher.matches()) {
                i3 = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                if (matcher.group(4) != null) {
                    i2 = Integer.parseInt(matcher.group(4).replaceFirst("^\\+", ""));
                }
            } else {
                if (!matcher2.matches()) {
                    throw new Selector$SelectorParseException("Could not parse nth-index '%s': unexpected format", strB);
                }
                i2 = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                i3 = 0;
            }
            i2 = 0;
        }
        if (z2) {
            if (z) {
                arrayList.add(new k(i3, i2, 2));
                return;
            } else {
                arrayList.add(new k(i3, i2, 3));
                return;
            }
        }
        if (z) {
            arrayList.add(new k(i3, i2, 1));
        } else {
            arrayList.add(new k(i3, i2, 0));
        }
    }

    public final void e() {
        String str = this.b;
        ArrayList arrayList = this.f90381c;
        com.moengage.core.internal.ads.b bVar = this.f90380a;
        if (bVar.j(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX)) {
            String strE = bVar.e();
            coil3.network.g.K(strE);
            e eVar = new e(6);
            eVar.b = strE;
            arrayList.add(eVar);
            return;
        }
        if (bVar.j(CLConstants.DOT_SALT_DELIMETER)) {
            String strE2 = bVar.e();
            coil3.network.g.K(strE2);
            String strTrim = strE2.trim();
            e eVar2 = new e(2);
            eVar2.b = strTrim;
            arrayList.add(eVar2);
            return;
        }
        if (bVar.m() || bVar.k("*|")) {
            int i2 = bVar.b;
            while (!bVar.i() && (bVar.m() || bVar.l("*|", CLConstants.SALT_DELIMETER, "_", "-"))) {
                bVar.b++;
            }
            String strB = org.jsoup.internal.a.b(bVar.f23985c.substring(i2, bVar.b));
            coil3.network.g.K(strB);
            if (!strB.startsWith("*|")) {
                if (strB.contains(CLConstants.SALT_DELIMETER)) {
                    strB = strB.replace(CLConstants.SALT_DELIMETER, ":");
                }
                arrayList.add(new e(strB));
                return;
            }
            e eVar3 = new e(strB);
            String strReplace = strB.replace("*|", ":");
            e eVar4 = new e(8);
            eVar4.b = strReplace;
            List listAsList = Arrays.asList(eVar3, eVar4);
            b bVar2 = new b();
            int i3 = bVar2.b;
            ArrayList arrayList2 = bVar2.f90366a;
            if (i3 > 1) {
                arrayList2.add(new a(listAsList));
            } else {
                arrayList2.addAll(listAsList);
            }
            bVar2.b = arrayList2.size();
            arrayList.add(bVar2);
            return;
        }
        if (bVar.k("[")) {
            com.moengage.core.internal.ads.b bVar3 = new com.moengage.core.internal.ads.b(bVar.a('[', ']'));
            int i4 = bVar3.b;
            while (!bVar3.i() && !bVar3.l(f90377e)) {
                bVar3.b++;
            }
            String strSubstring = bVar3.f23985c.substring(i4, bVar3.b);
            coil3.network.g.K(strSubstring);
            bVar3.f();
            if (bVar3.i()) {
                if (!strSubstring.startsWith("^")) {
                    e eVar5 = new e(0);
                    eVar5.b = strSubstring;
                    arrayList.add(eVar5);
                    return;
                } else {
                    String strSubstring2 = strSubstring.substring(1);
                    e eVar6 = new e(1);
                    coil3.network.g.K(strSubstring2);
                    eVar6.b = org.jsoup.internal.a.a(strSubstring2);
                    arrayList.add(eVar6);
                    return;
                }
            }
            if (bVar3.j("=")) {
                arrayList.add(new f(0, strSubstring, bVar3.n(), true));
                return;
            }
            if (bVar3.j("!=")) {
                arrayList.add(new f(3, strSubstring, bVar3.n(), true));
                return;
            }
            if (bVar3.j("^=")) {
                arrayList.add(new f(4, strSubstring, bVar3.n(), false));
                return;
            }
            if (bVar3.j("$=")) {
                arrayList.add(new f(2, strSubstring, bVar3.n(), false));
                return;
            }
            if (bVar3.j("*=")) {
                arrayList.add(new f(1, strSubstring, bVar3.n(), true));
                return;
            }
            if (!bVar3.j("~=")) {
                throw new Selector$SelectorParseException("Could not parse attribute query '%s': unexpected token at '%s'", str, bVar3.n());
            }
            Pattern patternCompile = Pattern.compile(bVar3.n());
            g gVar = new g();
            gVar.f90371a = org.jsoup.internal.a.b(strSubstring);
            gVar.b = patternCompile;
            arrayList.add(gVar);
            return;
        }
        if (bVar.j(ComposeSessionReplayConstants.Masking.MASK_CHARACTER)) {
            arrayList.add(new d(0));
            return;
        }
        if (bVar.j(":lt(")) {
            arrayList.add(new h(b(), 2));
            return;
        }
        if (bVar.j(":gt(")) {
            arrayList.add(new h(b(), 1));
            return;
        }
        if (bVar.j(":eq(")) {
            arrayList.add(new h(b(), 0));
            return;
        }
        if (bVar.k(":has(")) {
            bVar.d(":has");
            String strA = bVar.a('(', ')');
            coil3.network.g.L(strA, ":has(el) subselect must not be empty");
            m mVarH = h(strA);
            p pVar = new p(0);
            pVar.f90382a = mVarH;
            arrayList.add(pVar);
            return;
        }
        if (bVar.k(":contains(")) {
            c(false);
            return;
        }
        if (bVar.k(":containsOwn(")) {
            c(true);
            return;
        }
        if (bVar.k(":containsData(")) {
            bVar.d(":containsData");
            String strO = com.moengage.core.internal.ads.b.o(bVar.a('(', ')'));
            coil3.network.g.L(strO, ":containsData(text) query must not be empty");
            e eVar7 = new e(3);
            eVar7.b = org.jsoup.internal.a.a(strO);
            arrayList.add(eVar7);
            return;
        }
        if (bVar.k(":matches(")) {
            f(false);
            return;
        }
        if (bVar.k(":matchesOwn(")) {
            f(true);
            return;
        }
        if (bVar.k(":not(")) {
            bVar.d(":not");
            String strA2 = bVar.a('(', ')');
            coil3.network.g.L(strA2, ":not(selector) subselect must not be empty");
            m mVarH2 = h(strA2);
            p pVar2 = new p(3);
            pVar2.f90382a = mVarH2;
            arrayList.add(pVar2);
            return;
        }
        if (bVar.j(":nth-child(")) {
            d(false, false);
            return;
        }
        if (bVar.j(":nth-last-child(")) {
            d(true, false);
            return;
        }
        if (bVar.j(":nth-of-type(")) {
            d(false, true);
            return;
        }
        if (bVar.j(":nth-last-of-type(")) {
            d(true, true);
            return;
        }
        if (bVar.j(":first-child")) {
            arrayList.add(new d(2));
            return;
        }
        if (bVar.j(":last-child")) {
            arrayList.add(new d(3));
            return;
        }
        if (bVar.j(":first-of-type")) {
            arrayList.add(new i(0, 1, 3));
            return;
        }
        if (bVar.j(":last-of-type")) {
            arrayList.add(new j(0, 1, 2));
            return;
        }
        if (bVar.j(":only-child")) {
            arrayList.add(new d(4));
            return;
        }
        if (bVar.j(":only-of-type")) {
            arrayList.add(new d(5));
            return;
        }
        if (bVar.j(":empty")) {
            arrayList.add(new d(1));
        } else if (bVar.j(":root")) {
            arrayList.add(new d(6));
        } else {
            if (!bVar.j(":matchText")) {
                throw new Selector$SelectorParseException("Could not parse query '%s': unexpected token at '%s'", str, bVar.n());
            }
            arrayList.add(new d(7));
        }
    }

    public final void f(boolean z) {
        com.moengage.core.internal.ads.b bVar = this.f90380a;
        bVar.d(z ? ":matchesOwn" : ":matches");
        String strA = bVar.a('(', ')');
        coil3.network.g.L(strA, ":matches(regex) query must not be empty");
        ArrayList arrayList = this.f90381c;
        if (z) {
            Pattern patternCompile = Pattern.compile(strA);
            l lVar = new l(1);
            lVar.b = patternCompile;
            arrayList.add(lVar);
            return;
        }
        Pattern patternCompile2 = Pattern.compile(strA);
        l lVar2 = new l(0);
        lVar2.b = patternCompile2;
        arrayList.add(lVar2);
    }

    public final m g() {
        ArrayList arrayList = this.f90381c;
        com.moengage.core.internal.ads.b bVar = this.f90380a;
        bVar.f();
        String[] strArr = f90376d;
        if (bVar.l(strArr)) {
            arrayList.add(new d(8));
            a(bVar.c());
        } else {
            e();
        }
        while (!bVar.i()) {
            boolean zF = bVar.f();
            if (bVar.l(strArr)) {
                a(bVar.c());
            } else if (zF) {
                a(SafeJsonPrimitive.NULL_CHAR);
            } else {
                e();
            }
        }
        return arrayList.size() == 1 ? (m) arrayList.get(0) : new a(arrayList);
    }
}
