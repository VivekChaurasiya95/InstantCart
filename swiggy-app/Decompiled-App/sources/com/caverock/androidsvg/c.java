package com.caverock.androidsvg;

import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.io.FilenameUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends h2 {
    public c(String str) {
        super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
    }

    public static int z(int i2) {
        if (i2 >= 48 && i2 <= 57) {
            return i2 - 48;
        }
        if (i2 >= 65 && i2 <= 70) {
            return i2 - 55;
        }
        if (i2 < 97 || i2 > 102) {
            return -1;
        }
        return i2 - 87;
    }

    public final String A() {
        int iZ;
        if (m()) {
            return null;
        }
        char cCharAt = ((String) this.f15774c).charAt(this.f15773a);
        if (cCharAt != '\'' && cCharAt != '\"') {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        this.f15773a++;
        int iIntValue = p().intValue();
        while (iIntValue != -1 && iIntValue != cCharAt) {
            if (iIntValue == 92) {
                iIntValue = p().intValue();
                if (iIntValue != -1) {
                    if (iIntValue == 10 || iIntValue == 13 || iIntValue == 12) {
                        iIntValue = p().intValue();
                    } else {
                        int iZ2 = z(iIntValue);
                        if (iZ2 != -1) {
                            for (int i2 = 1; i2 <= 5 && (iZ = z((iIntValue = p().intValue()))) != -1; i2++) {
                                iZ2 = (iZ2 * 16) + iZ;
                            }
                            sb.append((char) iZ2);
                        }
                    }
                }
            }
            sb.append((char) iIntValue);
            iIntValue = p().intValue();
        }
        return sb.toString();
    }

    public final String B() {
        int i2;
        String str = (String) this.f15774c;
        boolean zM = m();
        int i3 = this.f15773a;
        if (!zM) {
            int iCharAt = str.charAt(i3);
            if (iCharAt == 45) {
                iCharAt = g();
            }
            if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                i2 = i3;
            } else {
                int iG = g();
                while (true) {
                    if ((iG < 65 || iG > 90) && ((iG < 97 || iG > 122) && !((iG >= 48 && iG <= 57) || iG == 45 || iG == 95))) {
                        break;
                    }
                    iG = g();
                }
                i2 = this.f15773a;
            }
            this.f15773a = i3;
            i3 = i2;
        }
        int i4 = this.f15773a;
        if (i3 == i4) {
            return null;
        }
        String strSubstring = str.substring(i4, i3);
        this.f15773a = i3;
        return strSubstring;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:177:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:232:0x036e  */
    /* JADX WARN: Code duplicated, block: B:248:0x0435  */
    /* JADX WARN: Code duplicated, block: B:254:0x0453  */
    /* JADX WARN: Code duplicated, block: B:256:0x0457  */
    /* JADX WARN: Code duplicated, block: B:260:0x046d  */
    /* JADX WARN: Code duplicated, block: B:264:0x047c  */
    /* JADX WARN: Code duplicated, block: B:280:0x0476 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x0469 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v12, types: [com.caverock.androidsvg.CSSParser$AttribOp] */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r13v7, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r13v8, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.caverock.androidsvg.CSSParser$Combinator] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v10, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r8v13, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r8v14, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r8v15, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v9, types: [com.caverock.androidsvg.l] */
    public final ArrayList C() throws CSSParseException {
        ArrayList arrayList;
        ?? r6;
        ?? lVar;
        String str;
        boolean z;
        Object obj;
        String strS;
        char c2;
        ?? r13;
        String str2;
        boolean z2;
        Object obj2;
        Object obj3;
        ?? r14;
        ?? r15;
        Object obj4;
        int i2;
        n nVarB;
        ?? r16;
        androidx.compose.material.f1 f1Var;
        androidx.compose.material.f1 f1Var2;
        ?? r17;
        ?? r18;
        ?? r19;
        ArrayList arrayListC;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Object obj5;
        String str3 = null;
        if (m()) {
            return null;
        }
        ?? r3 = 1;
        ArrayList arrayList4 = new ArrayList(1);
        k kVar = new k();
        while (!m() && !m()) {
            int i3 = this.f15773a;
            ArrayList arrayList5 = kVar.f15789a;
            char c3 = '+';
            if (arrayList5 == null || arrayList5.isEmpty()) {
                r6 = str3;
            } else if (j('>')) {
                CSSParser$Combinator cSSParser$Combinator = CSSParser$Combinator.CHILD;
                y();
                r6 = cSSParser$Combinator;
            } else if (j('+')) {
                CSSParser$Combinator cSSParser$Combinator2 = CSSParser$Combinator.FOLLOWS;
                y();
                r6 = cSSParser$Combinator2;
            } else {
                r6 = str3;
            }
            if (j('*')) {
                lVar = new l(r6, str3);
            } else {
                String strB = B();
                if (strB != null) {
                    l lVar2 = new l(r6, strB);
                    kVar.b += r3;
                    lVar = lVar2;
                } else {
                    lVar = str3;
                }
            }
            while (!m()) {
                if (j(FilenameUtils.EXTENSION_SEPARATOR)) {
                    if (lVar == 0) {
                        lVar = new l(r6, str3);
                    }
                    String strB2 = B();
                    if (strB2 == null) {
                        throw new CSSParseException("Invalid \".class\" simpleSelectors");
                    }
                    lVar.a("class", CSSParser$AttribOp.EQUALS, strB2);
                    kVar.a();
                } else if (j('#')) {
                    if (lVar == 0) {
                        lVar = new l(r6, str3);
                    }
                    String strB3 = B();
                    if (strB3 == null) {
                        throw new CSSParseException("Invalid \"#id\" simpleSelectors");
                    }
                    lVar.a("id", CSSParser$AttribOp.EQUALS, strB3);
                    kVar.b += 1000000;
                } else if (j('[')) {
                    if (lVar == 0) {
                        lVar = new l(r6, str3);
                    }
                    y();
                    String strB4 = B();
                    if (strB4 == null) {
                        throw new CSSParseException("Invalid attribute simpleSelectors");
                    }
                    y();
                    if (j('=')) {
                        obj = CSSParser$AttribOp.EQUALS;
                    } else if (k("~=")) {
                        obj = CSSParser$AttribOp.INCLUDES;
                    } else {
                        obj = k("|=") ? CSSParser$AttribOp.DASHMATCH : str3;
                    }
                    if (obj != null) {
                        y();
                        if (m()) {
                            strS = str3;
                        } else {
                            strS = s();
                            if (strS == null) {
                                strS = B();
                            }
                        }
                        if (strS == null) {
                            throw new CSSParseException("Invalid attribute simpleSelectors");
                        }
                        y();
                    } else {
                        strS = str3;
                    }
                    ?? r11 = obj;
                    if (!j(']')) {
                        throw new CSSParseException("Invalid attribute simpleSelectors");
                    }
                    if (obj == null) {
                        r11 = CSSParser$AttribOp.EXISTS;
                    }
                    lVar.a(strB4, r11, strS);
                    kVar.a();
                } else {
                    ?? lVar3 = lVar;
                    if (j(':')) {
                        if (lVar == 0) {
                            lVar3 = new l(r6, str3);
                        }
                        String strB5 = B();
                        if (strB5 == null) {
                            throw new CSSParseException("Invalid pseudo class");
                        }
                        CSSParser$PseudoClassIdents cSSParser$PseudoClassIdentsFromString = CSSParser$PseudoClassIdents.fromString(strB5);
                        switch (a.b[cSSParser$PseudoClassIdentsFromString.ordinal()]) {
                            case 1:
                                c2 = c3;
                                r13 = lVar3;
                                str2 = null;
                                z2 = r3 == true ? 1 : 0;
                                e eVar = new e(null, 0, 1, true, false);
                                kVar.a();
                                obj2 = eVar;
                                if (r13.f15792d == null) {
                                    r13.f15792d = new ArrayList();
                                }
                                r13.f15792d.add(obj2);
                                r3 = z2;
                                lVar = r13;
                                c3 = c2;
                                str3 = str2;
                                break;
                            case 2:
                                c2 = c3;
                                r13 = lVar3;
                                str2 = null;
                                z2 = r3 == true ? 1 : 0;
                                e eVar2 = new e(null, 0, 1, false, false);
                                kVar.a();
                                obj2 = eVar2;
                                if (r13.f15792d == null) {
                                    r13.f15792d = new ArrayList();
                                }
                                r13.f15792d.add(obj2);
                                r3 = z2;
                                lVar = r13;
                                c3 = c2;
                                str3 = str2;
                                break;
                            case 3:
                                c2 = c3;
                                r13 = lVar3;
                                z2 = r3 == true ? 1 : 0;
                                str2 = null;
                                i iVar = new i(false, null);
                                kVar.a();
                                obj2 = iVar;
                                if (r13.f15792d == null) {
                                    r13.f15792d = new ArrayList();
                                }
                                r13.f15792d.add(obj2);
                                r3 = z2;
                                lVar = r13;
                                c3 = c2;
                                str3 = str2;
                                break;
                            case 4:
                                c2 = c3;
                                ?? r110 = lVar3;
                                z2 = r3 == true ? 1 : 0;
                                e eVar3 = new e(r110.b, 0, 1, true, true);
                                kVar.a();
                                obj3 = eVar3;
                                r14 = r110;
                                str2 = null;
                                obj2 = obj3;
                                r13 = r14;
                                if (r13.f15792d == null) {
                                    r13.f15792d = new ArrayList();
                                }
                                r13.f15792d.add(obj2);
                                r3 = z2;
                                lVar = r13;
                                c3 = c2;
                                str3 = str2;
                                break;
                            case 5:
                                c2 = c3;
                                ?? r111 = lVar3;
                                z2 = r3 == true ? 1 : 0;
                                e eVar4 = new e(r111.b, 0, 1, false, true);
                                kVar.a();
                                obj3 = eVar4;
                                r14 = r111;
                                str2 = null;
                                obj2 = obj3;
                                r13 = r14;
                                if (r13.f15792d == null) {
                                    r13.f15792d = new ArrayList();
                                }
                                r13.f15792d.add(obj2);
                                r3 = z2;
                                lVar = r13;
                                c3 = c2;
                                str3 = str2;
                                break;
                            case 6:
                                c2 = c3;
                                ?? r112 = lVar3;
                                z2 = r3 == true ? 1 : 0;
                                i iVar2 = new i(z2, r112.b);
                                kVar.a();
                                obj3 = iVar2;
                                r14 = r112;
                                str2 = null;
                                obj2 = obj3;
                                r13 = r14;
                                if (r13.f15792d == null) {
                                    r13.f15792d = new ArrayList();
                                }
                                r13.f15792d.add(obj2);
                                r3 = z2;
                                lVar = r13;
                                c3 = c2;
                                str3 = str2;
                                break;
                            case 7:
                                c2 = c3;
                                r14 = lVar3;
                                z2 = true;
                                f fVar = new f(1);
                                kVar.a();
                                obj3 = fVar;
                                str2 = null;
                                obj2 = obj3;
                                r13 = r14;
                                if (r13.f15792d == null) {
                                    r13.f15792d = new ArrayList();
                                }
                                r13.f15792d.add(obj2);
                                r3 = z2;
                                lVar = r13;
                                c3 = c2;
                                str3 = str2;
                                break;
                            case 8:
                                c2 = c3;
                                r15 = lVar3;
                                f fVar2 = new f(0);
                                kVar.a();
                                obj4 = fVar2;
                                z2 = true;
                                obj3 = obj4;
                                r14 = r15;
                                str2 = null;
                                obj2 = obj3;
                                r13 = r14;
                                if (r13.f15792d == null) {
                                    r13.f15792d = new ArrayList();
                                }
                                r13.f15792d.add(obj2);
                                r3 = z2;
                                lVar = r13;
                                c3 = c2;
                                str3 = str2;
                                break;
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                                boolean z3 = (cSSParser$PseudoClassIdentsFromString == CSSParser$PseudoClassIdents.nth_child || cSSParser$PseudoClassIdentsFromString == CSSParser$PseudoClassIdents.nth_of_type) ? r3 == true ? 1 : 0 : false;
                                boolean z4 = (cSSParser$PseudoClassIdentsFromString == CSSParser$PseudoClassIdents.nth_of_type || cSSParser$PseudoClassIdentsFromString == CSSParser$PseudoClassIdents.nth_last_of_type) ? r3 == true ? 1 : 0 : false;
                                int i4 = this.b;
                                String str4 = (String) this.f15774c;
                                if (m()) {
                                    c2 = c3;
                                    r19 = lVar3;
                                    f1Var = null;
                                    r18 = r19;
                                } else {
                                    int i5 = this.f15773a;
                                    if (j('(')) {
                                        y();
                                        if (k("odd")) {
                                            f1Var2 = new androidx.compose.material.f1(2, r3 == true ? 1 : 0, 3);
                                        } else if (k("even")) {
                                            f1Var2 = new androidx.compose.material.f1(2, 0, 3);
                                        } else {
                                            int i6 = (!j('+') && j('-')) ? -1 : r3 == true ? 1 : 0;
                                            n nVarB2 = n.b(this.f15773a, i4, str4);
                                            if (nVarB2 != null) {
                                                this.f15773a = nVarB2.f15795a;
                                            }
                                            if (j('n') || j('N')) {
                                                if (nVarB2 == null) {
                                                    nVarB2 = new n(1L, this.f15773a);
                                                }
                                                y();
                                                c2 = '+';
                                                boolean zJ = j('+');
                                                i2 = (zJ || !(zJ = j('-'))) ? 1 : -1;
                                                if (zJ) {
                                                    y();
                                                    nVarB = n.b(this.f15773a, i4, str4);
                                                    if (nVarB != null) {
                                                        this.f15773a = nVarB.f15795a;
                                                        r16 = lVar3;
                                                    } else {
                                                        this.f15773a = i5;
                                                        r19 = lVar3;
                                                    }
                                                } else {
                                                    nVarB = null;
                                                    r16 = lVar3;
                                                }
                                            } else {
                                                nVarB = nVarB2;
                                                r16 = lVar3;
                                                i2 = i6 == true ? 1 : 0;
                                                c2 = '+';
                                                nVarB2 = null;
                                                i6 = 1;
                                            }
                                            f1Var = new androidx.compose.material.f1(nVarB2 == null ? 0 : ((int) nVarB2.b) * i6, nVarB == null ? 0 : ((int) nVarB.b) * i2, 3);
                                            r17 = r16;
                                            y();
                                            r18 = r17;
                                            if (!j(')')) {
                                                this.f15773a = i5;
                                                r19 = r17;
                                            }
                                        }
                                        r17 = lVar3;
                                        f1Var = f1Var2;
                                        c2 = '+';
                                        y();
                                        r18 = r17;
                                        if (!j(')')) {
                                            this.f15773a = i5;
                                            r19 = r17;
                                        }
                                    } else {
                                        c2 = c3;
                                        r19 = lVar3;
                                    }
                                    f1Var = null;
                                    r18 = r19;
                                }
                                if (f1Var == null) {
                                    throw new CSSParseException("Invalid or missing parameter section for pseudo class: ".concat(strB5));
                                }
                                e eVar5 = new e(r18.b, f1Var.b, f1Var.f5574c, z3, z4);
                                kVar.a();
                                obj4 = eVar5;
                                r15 = r18;
                                z2 = true;
                                obj3 = obj4;
                                r14 = r15;
                                str2 = null;
                                obj2 = obj3;
                                r13 = r14;
                                if (r13.f15792d == null) {
                                    r13.f15792d = new ArrayList();
                                }
                                r13.f15792d.add(obj2);
                                r3 = z2;
                                lVar = r13;
                                c3 = c2;
                                str3 = str2;
                                break;
                                break;
                            case 13:
                                if (m()) {
                                    arrayListC = null;
                                } else {
                                    int i7 = this.f15773a;
                                    if (j('(')) {
                                        y();
                                        arrayListC = C();
                                        if (arrayListC != null && j(')')) {
                                            Iterator it = arrayListC.iterator();
                                            while (it.hasNext() && (arrayList2 = ((k) it.next()).f15789a) != null) {
                                                Iterator it2 = arrayList2.iterator();
                                                while (true) {
                                                    if (it2.hasNext() && (arrayList3 = ((l) it2.next()).f15792d) != null) {
                                                        Iterator it3 = arrayList3.iterator();
                                                        while (true) {
                                                            if (it3.hasNext()) {
                                                                if (((d) it3.next()) instanceof g) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            this.f15773a = i7;
                                        }
                                        arrayListC = null;
                                    } else {
                                        arrayListC = null;
                                    }
                                }
                                if (arrayListC == null) {
                                    throw new CSSParseException("Invalid or missing parameter section for pseudo class: ".concat(strB5));
                                }
                                g gVar = new g();
                                gVar.f15770a = arrayListC;
                                Iterator it4 = arrayListC.iterator();
                                int i8 = Integer.MIN_VALUE;
                                while (it4.hasNext()) {
                                    int i9 = ((k) it4.next()).b;
                                    if (i9 > i8) {
                                        i8 = i9;
                                    }
                                }
                                kVar.b = i8;
                                c2 = c3;
                                r14 = lVar3;
                                z2 = r3 == true ? 1 : 0;
                                obj3 = gVar;
                                str2 = null;
                                obj2 = obj3;
                                r13 = r14;
                                if (r13.f15792d == null) {
                                    r13.f15792d = new ArrayList();
                                }
                                r13.f15792d.add(obj2);
                                r3 = z2;
                                lVar = r13;
                                c3 = c2;
                                str3 = str2;
                                break;
                                break;
                            case 14:
                                f fVar3 = new f(2);
                                kVar.a();
                                obj5 = fVar3;
                                boolean z5 = r3 == true ? 1 : 0;
                                obj3 = obj5;
                                c2 = c3;
                                z2 = z5 ? 1 : 0;
                                r14 = lVar3;
                                str2 = null;
                                obj2 = obj3;
                                r13 = r14;
                                if (r13.f15792d == null) {
                                    r13.f15792d = new ArrayList();
                                }
                                r13.f15792d.add(obj2);
                                r3 = z2;
                                lVar = r13;
                                c3 = c2;
                                str3 = str2;
                                break;
                            case 15:
                                if (!m()) {
                                    int i10 = this.f15773a;
                                    if (j('(')) {
                                        y();
                                        ArrayList arrayList6 = null;
                                        while (true) {
                                            String strB6 = B();
                                            if (strB6 == null) {
                                                this.f15773a = i10;
                                            } else {
                                                if (arrayList6 == null) {
                                                    arrayList6 = new ArrayList();
                                                }
                                                arrayList6.add(strB6);
                                                y();
                                                if (!x()) {
                                                    if (!j(')')) {
                                                        this.f15773a = i10;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                h hVar = new h(strB5);
                                kVar.a();
                                obj5 = hVar;
                                boolean z6 = r3 == true ? 1 : 0;
                                obj3 = obj5;
                                c2 = c3;
                                z2 = z6 ? 1 : 0;
                                r14 = lVar3;
                                str2 = null;
                                obj2 = obj3;
                                r13 = r14;
                                if (r13.f15792d == null) {
                                    r13.f15792d = new ArrayList();
                                }
                                r13.f15792d.add(obj2);
                                r3 = z2;
                                lVar = r13;
                                c3 = c2;
                                str3 = str2;
                                break;
                            case 16:
                            case 17:
                            case 18:
                            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                                h hVar2 = new h(strB5);
                                kVar.a();
                                obj5 = hVar2;
                                boolean z7 = r3 == true ? 1 : 0;
                                obj3 = obj5;
                                c2 = c3;
                                z2 = z7 ? 1 : 0;
                                r14 = lVar3;
                                str2 = null;
                                obj2 = obj3;
                                r13 = r14;
                                if (r13.f15792d == null) {
                                    r13.f15792d = new ArrayList();
                                }
                                r13.f15792d.add(obj2);
                                r3 = z2;
                                lVar = r13;
                                c3 = c2;
                                str3 = str2;
                                break;
                            default:
                                throw new CSSParseException("Unsupported pseudo class: ".concat(strB5));
                        }
                    } else {
                        str = str3;
                        z = r3 == true ? 1 : 0;
                        if (lVar != 0) {
                            this.f15773a = i3;
                            arrayList = kVar.f15789a;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                arrayList4.add(kVar);
                            }
                            return arrayList4;
                        }
                        if (kVar.f15789a == null) {
                            kVar.f15789a = new ArrayList();
                        }
                        kVar.f15789a.add(lVar);
                        if (!x()) {
                            arrayList4.add(kVar);
                            kVar = new k();
                        }
                        r3 = z ? 1 : 0;
                        str3 = str;
                    }
                }
            }
            str = str3;
            z = r3 == true ? 1 : 0;
            if (lVar != 0) {
                this.f15773a = i3;
                arrayList = kVar.f15789a;
                if (arrayList != null) {
                    arrayList4.add(kVar);
                }
                return arrayList4;
            }
            if (kVar.f15789a == null) {
                kVar.f15789a = new ArrayList();
            }
            kVar.f15789a.add(lVar);
            if (!x()) {
                arrayList4.add(kVar);
                kVar = new k();
            }
            r3 = z ? 1 : 0;
            str3 = str;
        }
        arrayList = kVar.f15789a;
        if (arrayList != null) {
            arrayList4.add(kVar);
        }
        return arrayList4;
    }
}
