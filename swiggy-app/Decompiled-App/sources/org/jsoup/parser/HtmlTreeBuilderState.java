package org.jsoup.parser;

import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.Collections;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.jsoup.nodes.Document$QuirksMode;
import org.jsoup.select.NodeFilter$FilterResult;

/* JADX INFO: loaded from: classes8.dex */
enum HtmlTreeBuilderState {
    Initial { // from class: org.jsoup.parser.HtmlTreeBuilderState.1
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (HtmlTreeBuilderState.isWhitespace(pVar)) {
                return true;
            }
            if (pVar.a()) {
                bVar.u((j) pVar);
                return true;
            }
            if (!pVar.b()) {
                bVar.f90299k = HtmlTreeBuilderState.BeforeHtml;
                return bVar.b(pVar);
            }
            k kVar = (k) pVar;
            e eVar = bVar.f90363h;
            String strTrim = kVar.b.toString().trim();
            if (!eVar.f90317a) {
                strTrim = org.jsoup.internal.a.a(strTrim);
            }
            String string = kVar.f90333d.toString();
            String string2 = kVar.f90334e.toString();
            org.jsoup.nodes.h hVar = new org.jsoup.nodes.h();
            coil3.network.g.M(strTrim);
            hVar.d("name", strTrim);
            hVar.d("publicId", string);
            hVar.d("systemId", string2);
            if (hVar.A("publicId")) {
                hVar.d("pubSysKey", "PUBLIC");
            } else if (hVar.A("systemId")) {
                hVar.d("pubSysKey", "SYSTEM");
            }
            String str = kVar.f90332c;
            if (str != null) {
                hVar.d("pubSysKey", str);
            }
            bVar.f90359d.z(hVar);
            if (kVar.f90335f) {
                bVar.f90359d.f90278k = Document$QuirksMode.quirks;
            }
            bVar.f90299k = HtmlTreeBuilderState.BeforeHtml;
            return true;
        }
    },
    BeforeHtml { // from class: org.jsoup.parser.HtmlTreeBuilderState.2
        private boolean anythingElse(p pVar, b bVar) {
            bVar.getClass();
            org.jsoup.nodes.i iVar = new org.jsoup.nodes.i(g.valueOf("html", bVar.f90363h), null, null);
            bVar.y(iVar);
            bVar.f90360e.add(iVar);
            bVar.f90299k = HtmlTreeBuilderState.BeforeHead;
            return bVar.b(pVar);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (pVar.b()) {
                bVar.i(this);
                return false;
            }
            if (pVar.a()) {
                bVar.u((j) pVar);
                return true;
            }
            if (HtmlTreeBuilderState.isWhitespace(pVar)) {
                bVar.t((i) pVar);
                return true;
            }
            if (pVar.e()) {
                n nVar = (n) pVar;
                if (nVar.f90336c.equals("html")) {
                    bVar.s(nVar);
                    bVar.f90299k = HtmlTreeBuilderState.BeforeHead;
                    return true;
                }
            }
            if (pVar.d() && org.jsoup.internal.b.c(((m) pVar).f90336c, d.f90306e)) {
                return anythingElse(pVar, bVar);
            }
            if (!pVar.d()) {
                return anythingElse(pVar, bVar);
            }
            bVar.i(this);
            return false;
        }
    },
    BeforeHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.3
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (HtmlTreeBuilderState.isWhitespace(pVar)) {
                pVar.getClass();
                bVar.t((i) pVar);
                return true;
            }
            if (pVar.a()) {
                bVar.u((j) pVar);
                return true;
            }
            if (pVar.b()) {
                bVar.i(this);
                return false;
            }
            if (pVar.e() && ((n) pVar).f90336c.equals("html")) {
                return HtmlTreeBuilderState.InBody.process(pVar, bVar);
            }
            if (pVar.e()) {
                n nVar = (n) pVar;
                if (nVar.f90336c.equals("head")) {
                    bVar.n = bVar.s(nVar);
                    bVar.f90299k = HtmlTreeBuilderState.InHead;
                    return true;
                }
            }
            if (pVar.d() && org.jsoup.internal.b.c(((m) pVar).f90336c, d.f90306e)) {
                bVar.d("head");
                return bVar.b(pVar);
            }
            if (pVar.d()) {
                bVar.i(this);
                return false;
            }
            bVar.d("head");
            return bVar.b(pVar);
        }
    },
    InHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.4
        private boolean anythingElse(p pVar, r rVar) {
            rVar.c("head");
            return rVar.b(pVar);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (HtmlTreeBuilderState.isWhitespace(pVar)) {
                pVar.getClass();
                bVar.t((i) pVar);
                return true;
            }
            int i2 = c.f90302a[pVar.f90344a.ordinal()];
            if (i2 == 1) {
                bVar.u((j) pVar);
                return true;
            }
            if (i2 == 2) {
                bVar.i(this);
                return false;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    return anythingElse(pVar, bVar);
                }
                String str = ((m) pVar).f90336c;
                if (str.equals("head")) {
                    bVar.A();
                    bVar.f90299k = HtmlTreeBuilderState.AfterHead;
                    return true;
                }
                if (org.jsoup.internal.b.c(str, d.f90304c)) {
                    return anythingElse(pVar, bVar);
                }
                bVar.i(this);
                return false;
            }
            n nVar = (n) pVar;
            String str2 = nVar.f90336c;
            if (str2.equals("html")) {
                return HtmlTreeBuilderState.InBody.process(pVar, bVar);
            }
            if (org.jsoup.internal.b.c(str2, d.f90303a)) {
                org.jsoup.nodes.i iVarV = bVar.v(nVar);
                if (str2.equals("base") && iVarV.l("href") && !bVar.f90301m) {
                    String strA = iVarV.a("href");
                    if (strA.length() != 0) {
                        bVar.f90361f = strA;
                        bVar.f90301m = true;
                        org.jsoup.nodes.g gVar = bVar.f90359d;
                        gVar.getClass();
                        gVar.E(strA);
                    }
                }
                return true;
            }
            if (str2.equals("meta")) {
                bVar.v(nVar);
                return true;
            }
            if (str2.equals(EntityTileTextContainer.TITLE)) {
                HtmlTreeBuilderState.handleRcData(nVar, bVar);
                return true;
            }
            if (org.jsoup.internal.b.c(str2, d.b)) {
                HtmlTreeBuilderState.handleRawtext(nVar, bVar);
                return true;
            }
            if (str2.equals("noscript")) {
                bVar.s(nVar);
                bVar.f90299k = HtmlTreeBuilderState.InHeadNoscript;
                return true;
            }
            if (!str2.equals("script")) {
                if (!str2.equals("head")) {
                    return anythingElse(pVar, bVar);
                }
                bVar.i(this);
                return false;
            }
            bVar.f90358c.f90346c = TokeniserState.ScriptData;
            bVar.f90300l = bVar.f90299k;
            bVar.f90299k = HtmlTreeBuilderState.Text;
            bVar.s(nVar);
            return true;
        }
    },
    InHeadNoscript { // from class: org.jsoup.parser.HtmlTreeBuilderState.5
        private boolean anythingElse(p pVar, b bVar) {
            bVar.i(this);
            i iVar = new i();
            iVar.b = pVar.toString();
            bVar.t(iVar);
            return true;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (pVar.b()) {
                bVar.i(this);
                return true;
            }
            if (pVar.e() && ((n) pVar).f90336c.equals("html")) {
                HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
                bVar.f90362g = pVar;
                return htmlTreeBuilderState.process(pVar, bVar);
            }
            if (pVar.d() && ((m) pVar).f90336c.equals("noscript")) {
                bVar.A();
                bVar.f90299k = HtmlTreeBuilderState.InHead;
                return true;
            }
            if (HtmlTreeBuilderState.isWhitespace(pVar) || pVar.a() || (pVar.e() && org.jsoup.internal.b.c(((n) pVar).f90336c, d.f90307f))) {
                HtmlTreeBuilderState htmlTreeBuilderState2 = HtmlTreeBuilderState.InHead;
                bVar.f90362g = pVar;
                return htmlTreeBuilderState2.process(pVar, bVar);
            }
            if (pVar.d() && ((m) pVar).f90336c.equals("br")) {
                return anythingElse(pVar, bVar);
            }
            if ((!pVar.e() || !org.jsoup.internal.b.c(((n) pVar).f90336c, d.K)) && !pVar.d()) {
                return anythingElse(pVar, bVar);
            }
            bVar.i(this);
            return false;
        }
    },
    AfterHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.6
        private boolean anythingElse(p pVar, b bVar) {
            bVar.d(Constants.SessionReplay.OFFLINE_KEY_BODY);
            bVar.t = true;
            return bVar.b(pVar);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (HtmlTreeBuilderState.isWhitespace(pVar)) {
                pVar.getClass();
                bVar.t((i) pVar);
                return true;
            }
            if (pVar.a()) {
                bVar.u((j) pVar);
                return true;
            }
            if (pVar.b()) {
                bVar.i(this);
                return true;
            }
            if (!pVar.e()) {
                if (!pVar.d()) {
                    anythingElse(pVar, bVar);
                    return true;
                }
                if (org.jsoup.internal.b.c(((m) pVar).f90336c, d.f90305d)) {
                    anythingElse(pVar, bVar);
                    return true;
                }
                bVar.i(this);
                return false;
            }
            n nVar = (n) pVar;
            String str = nVar.f90336c;
            if (str.equals("html")) {
                HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
                bVar.f90362g = pVar;
                return htmlTreeBuilderState.process(pVar, bVar);
            }
            if (str.equals(Constants.SessionReplay.OFFLINE_KEY_BODY)) {
                bVar.s(nVar);
                bVar.t = false;
                bVar.f90299k = HtmlTreeBuilderState.InBody;
                return true;
            }
            if (str.equals("frameset")) {
                bVar.s(nVar);
                bVar.f90299k = HtmlTreeBuilderState.InFrameset;
                return true;
            }
            if (!org.jsoup.internal.b.c(str, d.f90308g)) {
                if (str.equals("head")) {
                    bVar.i(this);
                    return false;
                }
                anythingElse(pVar, bVar);
                return true;
            }
            bVar.i(this);
            org.jsoup.nodes.i iVar = bVar.n;
            bVar.f90360e.add(iVar);
            HtmlTreeBuilderState htmlTreeBuilderState2 = HtmlTreeBuilderState.InHead;
            bVar.f90362g = pVar;
            htmlTreeBuilderState2.process(pVar, bVar);
            bVar.F(iVar);
            return true;
        }
    },
    InBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.7
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        private boolean inBodyEndTag(p pVar, b bVar) {
            pVar.getClass();
            m mVar = (m) pVar;
            String str = mVar.f90336c;
            str.getClass();
            byte b = -1;
            switch (str.hashCode()) {
                case 112:
                    if (str.equals("p")) {
                        b = 0;
                    }
                    break;
                case 3152:
                    if (str.equals("br")) {
                        b = 1;
                    }
                    break;
                case 3200:
                    if (str.equals("dd")) {
                        b = 2;
                    }
                    break;
                case 3216:
                    if (str.equals("dt")) {
                        b = 3;
                    }
                    break;
                case 3273:
                    if (str.equals("h1")) {
                        b = 4;
                    }
                    break;
                case 3274:
                    if (str.equals("h2")) {
                        b = 5;
                    }
                    break;
                case 3275:
                    if (str.equals("h3")) {
                        b = 6;
                    }
                    break;
                case 3276:
                    if (str.equals("h4")) {
                        b = 7;
                    }
                    break;
                case 3277:
                    if (str.equals("h5")) {
                        b = 8;
                    }
                    break;
                case 3278:
                    if (str.equals("h6")) {
                        b = 9;
                    }
                    break;
                case 3453:
                    if (str.equals("li")) {
                        b = 10;
                    }
                    break;
                case 3029410:
                    if (str.equals(Constants.SessionReplay.OFFLINE_KEY_BODY)) {
                        b = 11;
                    }
                    break;
                case 3148996:
                    if (str.equals("form")) {
                        b = 12;
                    }
                    break;
                case 3213227:
                    if (str.equals("html")) {
                        b = 13;
                    }
                    break;
                case 3536714:
                    if (str.equals("span")) {
                        b = 14;
                    }
                    break;
                case 1869063452:
                    if (str.equals("sarcasm")) {
                        b = 15;
                    }
                    break;
            }
            String[] strArr = b.x;
            switch (b) {
                case 0:
                    if (!bVar.m(str)) {
                        bVar.i(this);
                        bVar.d(str);
                        return bVar.b(mVar);
                    }
                    bVar.j(str);
                    if (!bVar.a().f90281c.b.equals(str)) {
                        bVar.i(this);
                    }
                    bVar.B(str);
                    return true;
                case 1:
                    bVar.i(this);
                    bVar.d("br");
                    return false;
                case 2:
                case 3:
                    if (!bVar.n(str)) {
                        bVar.i(this);
                        return false;
                    }
                    bVar.j(str);
                    if (!bVar.a().f90281c.b.equals(str)) {
                        bVar.i(this);
                    }
                    bVar.B(str);
                    return true;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    String[] strArr2 = d.f90310i;
                    if (!bVar.p(strArr2, strArr, null)) {
                        bVar.i(this);
                        return false;
                    }
                    bVar.j(str);
                    if (!bVar.a().f90281c.b.equals(str)) {
                        bVar.i(this);
                    }
                    for (int size = bVar.f90360e.size() - 1; size >= 0; size--) {
                        org.jsoup.nodes.i iVar = (org.jsoup.nodes.i) bVar.f90360e.get(size);
                        bVar.f90360e.remove(size);
                        if (org.jsoup.internal.b.c(iVar.f90281c.b, strArr2)) {
                            return true;
                        }
                    }
                    return true;
                case 10:
                    String[] strArr3 = bVar.w;
                    strArr3[0] = str;
                    if (!bVar.p(strArr3, strArr, b.y)) {
                        bVar.i(this);
                        return false;
                    }
                    bVar.j(str);
                    if (!bVar.a().f90281c.b.equals(str)) {
                        bVar.i(this);
                    }
                    bVar.B(str);
                    return true;
                case 11:
                    if (bVar.n(Constants.SessionReplay.OFFLINE_KEY_BODY)) {
                        bVar.f90299k = HtmlTreeBuilderState.AfterBody;
                        return true;
                    }
                    bVar.i(this);
                    return false;
                case 12:
                    org.jsoup.nodes.i iVar2 = bVar.o;
                    bVar.o = null;
                    if (iVar2 == null || !bVar.n(str)) {
                        bVar.i(this);
                        return false;
                    }
                    if (!bVar.a().f90281c.b.equals(str)) {
                        bVar.i(this);
                    }
                    bVar.F(iVar2);
                    return true;
                case 13:
                    if (bVar.c(Constants.SessionReplay.OFFLINE_KEY_BODY)) {
                        return bVar.b(mVar);
                    }
                    return true;
                case 14:
                case 15:
                    return anyOtherEndTag(pVar, bVar);
                default:
                    if (org.jsoup.internal.b.c(str, d.s)) {
                        return inBodyEndTagAdoption(pVar, bVar);
                    }
                    if (org.jsoup.internal.b.c(str, d.r)) {
                        if (!bVar.n(str)) {
                            bVar.i(this);
                            return false;
                        }
                        if (!bVar.a().f90281c.b.equals(str)) {
                            bVar.i(this);
                        }
                        bVar.B(str);
                        return true;
                    }
                    if (!org.jsoup.internal.b.c(str, d.f90314m)) {
                        return anyOtherEndTag(pVar, bVar);
                    }
                    if (!bVar.n("name")) {
                        if (!bVar.n(str)) {
                            bVar.i(this);
                            return false;
                        }
                        if (!bVar.a().f90281c.b.equals(str)) {
                            bVar.i(this);
                        }
                        bVar.B(str);
                        bVar.g();
                        return true;
                    }
                    return true;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v1, types: [int] */
        /* JADX WARN: Type inference failed for: r11v8 */
        /* JADX WARN: Type inference failed for: r11v9 */
        /* JADX WARN: Type inference failed for: r20v0, types: [org.jsoup.parser.b, org.jsoup.parser.r] */
        /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r7v2 */
        /* JADX WARN: Type inference failed for: r7v22 */
        /* JADX WARN: Type inference failed for: r7v3, types: [int] */
        private boolean inBodyEndTagAdoption(p pVar, b bVar) {
            boolean z;
            org.jsoup.nodes.i iVar;
            pVar.getClass();
            String str = ((m) pVar).f90336c;
            ?? r3 = bVar.f90360e;
            boolean z2 = false;
            int i2 = 0;
            while (true) {
                boolean z3 = true;
                if (i2 >= 8) {
                    return true;
                }
                org.jsoup.nodes.i iVarK = bVar.k(str);
                if (iVarK == null) {
                    return anyOtherEndTag(pVar, bVar);
                }
                g gVar = iVarK.f90281c;
                if (!b.z(bVar.f90360e, iVarK)) {
                    bVar.i(this);
                    bVar.E(iVarK);
                    return true;
                }
                if (!bVar.n(gVar.b)) {
                    bVar.i(this);
                    return z2;
                }
                if (bVar.a() != iVarK) {
                    bVar.i(this);
                }
                int size = r3.size();
                org.jsoup.nodes.b bVar2 = null;
                boolean z4 = z2;
                boolean z5 = z4;
                org.jsoup.nodes.i iVar2 = null;
                ?? r11 = z4;
                while (true) {
                    if (r11 >= size || r11 >= 64) {
                        z = z3;
                        iVar = null;
                        break;
                    }
                    iVar = (org.jsoup.nodes.i) r3.get(r11);
                    if (iVar == iVarK) {
                        iVar2 = (org.jsoup.nodes.i) r3.get(r11 - 1);
                        z5 = z3;
                        z = z5 ? 1 : 0;
                    } else if (z5) {
                        z = z3;
                        if (org.jsoup.internal.b.c(iVar.f90281c.b, b.D)) {
                            break;
                        }
                    } else {
                        z = z3;
                    }
                    z3 = z;
                    r11++;
                    z5 = z5;
                }
                if (iVar == null) {
                    bVar.B(gVar.b);
                    bVar.E(iVarK);
                    return z;
                }
                org.jsoup.nodes.i iVarF = iVar;
                org.jsoup.nodes.i iVar3 = iVarF;
                for (?? r7 = z2; r7 < 3; r7++) {
                    if (b.z(bVar.f90360e, iVarF)) {
                        iVarF = bVar.f(iVarF);
                    }
                    if (!b.z(bVar.q, iVarF)) {
                        bVar.F(iVarF);
                    } else {
                        if (iVarF == iVarK) {
                            break;
                        }
                        org.jsoup.nodes.i iVar4 = new org.jsoup.nodes.i(g.valueOf(iVarF.p(), e.f90316d), bVar.f90361f, bVar2);
                        ArrayList arrayList = bVar.q;
                        int iLastIndexOf = arrayList.lastIndexOf(iVarF);
                        coil3.network.g.F(iLastIndexOf != -1 ? z : false);
                        arrayList.set(iLastIndexOf, iVar4);
                        ArrayList arrayList2 = bVar.f90360e;
                        int iLastIndexOf2 = arrayList2.lastIndexOf(iVarF);
                        coil3.network.g.F(iLastIndexOf2 != -1 ? z : false);
                        arrayList2.set(iLastIndexOf2, iVar4);
                        if (((org.jsoup.nodes.i) iVar3.f90290a) != null) {
                            iVar3.v();
                        }
                        iVar4.z(iVar3);
                        iVarF = iVar4;
                        iVar3 = iVarF;
                    }
                    bVar2 = null;
                }
                boolean zC = org.jsoup.internal.b.c(iVar2.f90281c.b, d.t);
                org.jsoup.nodes.n nVar = iVar3.f90290a;
                if (zC) {
                    if (((org.jsoup.nodes.i) nVar) != null) {
                        iVar3.v();
                    }
                    bVar.x(iVar3);
                } else {
                    if (((org.jsoup.nodes.i) nVar) != null) {
                        iVar3.v();
                    }
                    iVar2.z(iVar3);
                }
                org.jsoup.nodes.i iVar5 = new org.jsoup.nodes.i(gVar, bVar.f90361f, null);
                iVar5.e().b(iVarK.e());
                for (org.jsoup.nodes.n nVar2 : (org.jsoup.nodes.n[]) Collections.unmodifiableList(iVar.k()).toArray(new org.jsoup.nodes.n[0])) {
                    iVar5.z(nVar2);
                }
                iVar.z(iVar5);
                bVar.E(iVarK);
                bVar.F(iVarK);
                int iLastIndexOf3 = bVar.f90360e.lastIndexOf(iVar);
                coil3.network.g.F(iLastIndexOf3 != -1 ? z : false);
                bVar.f90360e.add(iLastIndexOf3 + 1, iVar5);
                i2++;
                z2 = false;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:339:0x05a4  */
        /* JADX WARN: Code duplicated, block: B:368:0x0623  */
        /* JADX WARN: Code duplicated, block: B:4:0x0030  */
        private boolean inBodyStartTag(p pVar, b bVar) {
            byte b;
            pVar.getClass();
            n nVar = (n) pVar;
            String str = nVar.f90336c;
            str.getClass();
            boolean z = true;
            switch (str) {
                case "frameset":
                    b = 0;
                    break;
                case "button":
                    b = 1;
                    break;
                case "iframe":
                    b = 2;
                    break;
                case "option":
                    b = 3;
                    break;
                case "textarea":
                    b = 4;
                    break;
                case "select":
                    b = 5;
                    break;
                case "optgroup":
                    b = 6;
                    break;
                case "a":
                    b = 7;
                    break;
                case "dd":
                    b = 8;
                    break;
                case "dt":
                    b = 9;
                    break;
                case "h1":
                    b = 10;
                    break;
                case "h2":
                    b = 11;
                    break;
                case "h3":
                    b = 12;
                    break;
                case "h4":
                    b = 13;
                    break;
                case "h5":
                    b = 14;
                    break;
                case "h6":
                    b = 15;
                    break;
                case "hr":
                    b = 16;
                    break;
                case "li":
                    b = 17;
                    break;
                case "rp":
                    b = 18;
                    break;
                case "rt":
                    b = 19;
                    break;
                case "pre":
                    b = 20;
                    break;
                case "svg":
                    b = 21;
                    break;
                case "xmp":
                    b = 22;
                    break;
                case "body":
                    b = 23;
                    break;
                case "form":
                    b = 24;
                    break;
                case "html":
                    b = 25;
                    break;
                case "math":
                    b = 26;
                    break;
                case "nobr":
                    b = 27;
                    break;
                case "span":
                    b = 28;
                    break;
                case "image":
                    b = 29;
                    break;
                case "input":
                    b = 30;
                    break;
                case "table":
                    b = 31;
                    break;
                case "listing":
                    b = 32;
                    break;
                case "plaintext":
                    b = 33;
                    break;
                case "isindex":
                    b = 34;
                    break;
                case "noembed":
                    b = 35;
                    break;
                default:
                    b = -1;
                    break;
            }
            byte b2 = b;
            String[] strArr = d.f90311j;
            String[] strArr2 = b.D;
            switch (b2) {
                case 0:
                    bVar.i(this);
                    ArrayList arrayList = bVar.f90360e;
                    if (arrayList.size() == 1) {
                        return false;
                    }
                    if ((arrayList.size() > 2 && !((org.jsoup.nodes.i) arrayList.get(1)).f90281c.b.equals(Constants.SessionReplay.OFFLINE_KEY_BODY)) || !bVar.t) {
                        return false;
                    }
                    org.jsoup.nodes.i iVar = (org.jsoup.nodes.i) arrayList.get(1);
                    if (((org.jsoup.nodes.i) iVar.f90290a) != null) {
                        iVar.v();
                    }
                    while (arrayList.size() > 1) {
                        arrayList.remove(arrayList.size() - 1);
                    }
                    bVar.s(nVar);
                    bVar.f90299k = HtmlTreeBuilderState.InFrameset;
                    return true;
                case 1:
                    if (bVar.m("button")) {
                        bVar.i(this);
                        bVar.c("button");
                        bVar.b(nVar);
                        return true;
                    }
                    bVar.D();
                    bVar.s(nVar);
                    bVar.t = false;
                    return true;
                case 2:
                    bVar.t = false;
                    HtmlTreeBuilderState.handleRawtext(nVar, bVar);
                    return true;
                case 3:
                case 6:
                    if (bVar.a().f90281c.b.equals("option")) {
                        bVar.c("option");
                    }
                    bVar.D();
                    bVar.s(nVar);
                    return true;
                case 4:
                    bVar.s(nVar);
                    if (!nVar.f90342i) {
                        bVar.f90358c.f90346c = TokeniserState.Rcdata;
                        bVar.f90300l = bVar.f90299k;
                        bVar.t = false;
                        bVar.f90299k = HtmlTreeBuilderState.Text;
                        return true;
                    }
                    return true;
                case 5:
                    bVar.D();
                    bVar.s(nVar);
                    bVar.t = false;
                    HtmlTreeBuilderState htmlTreeBuilderState = bVar.f90299k;
                    if (htmlTreeBuilderState.equals(HtmlTreeBuilderState.InTable) || htmlTreeBuilderState.equals(HtmlTreeBuilderState.InCaption) || htmlTreeBuilderState.equals(HtmlTreeBuilderState.InTableBody) || htmlTreeBuilderState.equals(HtmlTreeBuilderState.InRow) || htmlTreeBuilderState.equals(HtmlTreeBuilderState.InCell)) {
                        bVar.f90299k = HtmlTreeBuilderState.InSelectInTable;
                        return true;
                    }
                    bVar.f90299k = HtmlTreeBuilderState.InSelect;
                    return true;
                case 7:
                    if (bVar.k("a") != null) {
                        bVar.i(this);
                        bVar.c("a");
                        org.jsoup.nodes.i iVarL = bVar.l("a");
                        if (iVarL != null) {
                            bVar.E(iVarL);
                            bVar.F(iVarL);
                        }
                    }
                    bVar.D();
                    bVar.C(bVar.s(nVar));
                    return true;
                case 8:
                case 9:
                    bVar.t = false;
                    ArrayList arrayList2 = bVar.f90360e;
                    for (int size = arrayList2.size() - 1; size > 0; size--) {
                        g gVar = ((org.jsoup.nodes.i) arrayList2.get(size)).f90281c;
                        if (org.jsoup.internal.b.c(gVar.b, d.f90312k)) {
                            bVar.c(gVar.b);
                        } else if (!org.jsoup.internal.b.c(gVar.b, strArr2) || org.jsoup.internal.b.c(gVar.b, strArr)) {
                        }
                        if (bVar.m("p")) {
                            bVar.c("p");
                        }
                        bVar.s(nVar);
                        return true;
                    }
                    if (bVar.m("p")) {
                        bVar.c("p");
                    }
                    bVar.s(nVar);
                    return true;
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    if (bVar.m("p")) {
                        bVar.c("p");
                    }
                    if (org.jsoup.internal.b.c(bVar.a().f90281c.b, d.f90310i)) {
                        bVar.i(this);
                        bVar.A();
                    }
                    bVar.s(nVar);
                    return true;
                case 16:
                    if (bVar.m("p")) {
                        bVar.c("p");
                    }
                    bVar.v(nVar);
                    bVar.t = false;
                    return true;
                case 17:
                    bVar.t = false;
                    ArrayList arrayList3 = bVar.f90360e;
                    for (int size2 = arrayList3.size() - 1; size2 > 0; size2--) {
                        g gVar2 = ((org.jsoup.nodes.i) arrayList3.get(size2)).f90281c;
                        if (gVar2.b.equals("li")) {
                            bVar.c("li");
                        } else if (!org.jsoup.internal.b.c(gVar2.b, strArr2) || org.jsoup.internal.b.c(gVar2.b, strArr)) {
                        }
                        if (bVar.m("p")) {
                            bVar.c("p");
                        }
                        bVar.s(nVar);
                        return true;
                    }
                    if (bVar.m("p")) {
                        bVar.c("p");
                    }
                    bVar.s(nVar);
                    return true;
                case 18:
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    if (!bVar.n("ruby")) {
                        z = true;
                        return z;
                    }
                    if (!bVar.a().f90281c.b.equals("ruby")) {
                        bVar.i(this);
                        for (int size3 = bVar.f90360e.size() - 1; size3 >= 0 && !((org.jsoup.nodes.i) bVar.f90360e.get(size3)).f90281c.b.equals("ruby"); size3--) {
                            bVar.f90360e.remove(size3);
                        }
                    }
                    bVar.s(nVar);
                    return true;
                case 20:
                case 32:
                    if (bVar.m("p")) {
                        bVar.c("p");
                    }
                    bVar.s(nVar);
                    bVar.b.l("\n");
                    bVar.t = false;
                    return true;
                case 21:
                    bVar.D();
                    bVar.s(nVar);
                    return true;
                case 22:
                    if (bVar.m("p")) {
                        bVar.c("p");
                    }
                    bVar.D();
                    bVar.t = false;
                    HtmlTreeBuilderState.handleRawtext(nVar, bVar);
                    return true;
                case 23:
                    bVar.i(this);
                    ArrayList arrayList4 = bVar.f90360e;
                    if (arrayList4.size() == 1) {
                        return false;
                    }
                    if (arrayList4.size() > 2 && !((org.jsoup.nodes.i) arrayList4.get(1)).f90281c.b.equals(Constants.SessionReplay.OFFLINE_KEY_BODY)) {
                        return false;
                    }
                    bVar.t = false;
                    org.jsoup.nodes.i iVar2 = (org.jsoup.nodes.i) arrayList4.get(1);
                    if (nVar.f90343j == null) {
                        nVar.f90343j = new org.jsoup.nodes.b();
                    }
                    org.jsoup.nodes.b bVar2 = nVar.f90343j;
                    bVar2.getClass();
                    int i2 = 0;
                    while (true) {
                        int i3 = i2;
                        while (i3 < bVar2.f90268a && org.jsoup.nodes.b.j(bVar2.b[i3])) {
                            i3++;
                        }
                        if (i3 >= bVar2.f90268a) {
                            return true;
                        }
                        String str2 = bVar2.b[i3];
                        String str3 = bVar2.f90269c[i3];
                        coil3.network.g.M(str2);
                        String strTrim = str2.trim();
                        coil3.network.g.K(strTrim);
                        i2 = i3 + 1;
                        if (!iVar2.l(strTrim)) {
                            org.jsoup.nodes.b bVarE = iVar2.e();
                            bVarE.getClass();
                            if (str3 == null) {
                                str3 = "";
                            }
                            bVarE.k(strTrim, str3);
                        }
                    }
                    break;
                case 24:
                    if (bVar.o != null) {
                        bVar.i(this);
                        return false;
                    }
                    if (bVar.m("p")) {
                        bVar.c("p");
                    }
                    bVar.w(nVar, true);
                    return true;
                case 25:
                    bVar.i(this);
                    org.jsoup.nodes.i iVar3 = (org.jsoup.nodes.i) bVar.f90360e.get(0);
                    if (nVar.f90343j == null) {
                        nVar.f90343j = new org.jsoup.nodes.b();
                    }
                    org.jsoup.nodes.b bVar3 = nVar.f90343j;
                    bVar3.getClass();
                    int i4 = 0;
                    while (true) {
                        int i5 = i4;
                        while (i5 < bVar3.f90268a && org.jsoup.nodes.b.j(bVar3.b[i5])) {
                            i5++;
                        }
                        if (i5 >= bVar3.f90268a) {
                            return z;
                        }
                        String str4 = bVar3.b[i5];
                        String str5 = bVar3.f90269c[i5];
                        coil3.network.g.M(str4);
                        String strTrim2 = str4.trim();
                        coil3.network.g.K(strTrim2);
                        i4 = i5 + 1;
                        if (!iVar3.l(strTrim2)) {
                            org.jsoup.nodes.b bVarE2 = iVar3.e();
                            bVarE2.getClass();
                            if (str5 == null) {
                                str5 = "";
                            }
                            bVarE2.k(strTrim2, str5);
                        }
                    }
                    break;
                case 26:
                    bVar.D();
                    bVar.s(nVar);
                    return true;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    bVar.D();
                    if (bVar.n("nobr")) {
                        bVar.i(this);
                        bVar.c("nobr");
                        bVar.D();
                    }
                    bVar.C(bVar.s(nVar));
                    return true;
                case 28:
                    bVar.D();
                    bVar.s(nVar);
                    return true;
                case 29:
                    if (bVar.l("svg") == null) {
                        nVar.n("img");
                        return bVar.b(nVar);
                    }
                    bVar.s(nVar);
                    return true;
                case 30:
                    bVar.D();
                    if (!bVar.v(nVar).c("type").equalsIgnoreCase("hidden")) {
                        bVar.t = false;
                        return true;
                    }
                    return z;
                case 31:
                    if (bVar.f90359d.f90278k != Document$QuirksMode.quirks && bVar.m("p")) {
                        bVar.c("p");
                    }
                    bVar.s(nVar);
                    bVar.t = false;
                    bVar.f90299k = HtmlTreeBuilderState.InTable;
                    return true;
                case 33:
                    if (bVar.m("p")) {
                        bVar.c("p");
                    }
                    bVar.s(nVar);
                    bVar.f90358c.f90346c = TokeniserState.PLAINTEXT;
                    return true;
                case 34:
                    bVar.i(this);
                    if (bVar.o != null) {
                        return false;
                    }
                    bVar.d("form");
                    if (nVar.f90343j.h("action") != -1) {
                        bVar.o.d("action", nVar.f90343j.f("action"));
                    }
                    bVar.d("hr");
                    bVar.d(com.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL);
                    String strF = nVar.f90343j.h("prompt") != -1 ? nVar.f90343j.f("prompt") : "This is a searchable index. Enter search keywords: ";
                    i iVar4 = new i();
                    iVar4.b = strF;
                    bVar.b(iVar4);
                    org.jsoup.nodes.b bVar4 = new org.jsoup.nodes.b();
                    org.jsoup.nodes.b bVar5 = nVar.f90343j;
                    bVar5.getClass();
                    int i6 = 0;
                    while (true) {
                        int i7 = i6;
                        while (i7 < bVar5.f90268a && org.jsoup.nodes.b.j(bVar5.b[i7])) {
                            i7++;
                        }
                        if (i7 >= bVar5.f90268a) {
                            bVar4.k("name", "isindex");
                            n nVar2 = bVar.f90364i;
                            if (bVar.f90362g == nVar2) {
                                n nVar3 = new n();
                                nVar3.b = "input";
                                nVar3.f90343j = bVar4;
                                nVar3.f90336c = org.jsoup.internal.a.a("input");
                                bVar.b(nVar3);
                            } else {
                                nVar2.f();
                                nVar2.b = "input";
                                nVar2.f90343j = bVar4;
                                nVar2.f90336c = org.jsoup.internal.a.a("input");
                                bVar.b(nVar2);
                            }
                            bVar.c(com.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL);
                            bVar.d("hr");
                            bVar.c("form");
                            return true;
                        }
                        String str6 = bVar5.b[i7];
                        String str7 = bVar5.f90269c[i7];
                        coil3.network.g.M(str6);
                        String strTrim3 = str6.trim();
                        coil3.network.g.K(strTrim3);
                        i6 = i7 + 1;
                        if (!org.jsoup.internal.b.c(strTrim3, d.p)) {
                            if (str7 == null) {
                                str7 = "";
                            }
                            bVar4.k(strTrim3, str7);
                        }
                    }
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    HtmlTreeBuilderState.handleRawtext(nVar, bVar);
                    return true;
                default:
                    if (org.jsoup.internal.b.c(str, d.n)) {
                        bVar.D();
                        bVar.v(nVar);
                        bVar.t = false;
                        return true;
                    }
                    if (org.jsoup.internal.b.c(str, d.f90309h)) {
                        if (bVar.m("p")) {
                            bVar.c("p");
                        }
                        bVar.s(nVar);
                        return true;
                    }
                    if (org.jsoup.internal.b.c(str, d.f90308g)) {
                        HtmlTreeBuilderState htmlTreeBuilderState2 = HtmlTreeBuilderState.InHead;
                        bVar.f90362g = pVar;
                        return htmlTreeBuilderState2.process(pVar, bVar);
                    }
                    if (org.jsoup.internal.b.c(str, d.f90313l)) {
                        bVar.D();
                        bVar.C(bVar.s(nVar));
                        return true;
                    }
                    if (org.jsoup.internal.b.c(str, d.f90314m)) {
                        bVar.D();
                        bVar.s(nVar);
                        bVar.q.add(null);
                        bVar.t = false;
                        return true;
                    }
                    if (org.jsoup.internal.b.c(str, d.o)) {
                        bVar.v(nVar);
                        return true;
                    }
                    if (org.jsoup.internal.b.c(str, d.q)) {
                        bVar.i(this);
                        return false;
                    }
                    bVar.D();
                    bVar.s(nVar);
                    return true;
            }
        }

        public boolean anyOtherEndTag(p pVar, b bVar) {
            pVar.getClass();
            String str = ((m) pVar).f90336c;
            ArrayList arrayList = bVar.f90360e;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                org.jsoup.nodes.i iVar = (org.jsoup.nodes.i) arrayList.get(size);
                if (iVar.f90281c.b.equals(str)) {
                    bVar.j(str);
                    if (!str.equals(bVar.a().f90281c.b)) {
                        bVar.i(this);
                    }
                    bVar.B(str);
                    break;
                }
                if (org.jsoup.internal.b.c(iVar.f90281c.b, b.D)) {
                    bVar.i(this);
                    return false;
                }
            }
            return true;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            int i2 = c.f90302a[pVar.f90344a.ordinal()];
            if (i2 == 1) {
                bVar.u((j) pVar);
                return true;
            }
            if (i2 == 2) {
                bVar.i(this);
                return false;
            }
            if (i2 == 3) {
                return inBodyStartTag(pVar, bVar);
            }
            if (i2 == 4) {
                return inBodyEndTag(pVar, bVar);
            }
            if (i2 != 5) {
                return true;
            }
            i iVar = (i) pVar;
            if (iVar.b.equals(HtmlTreeBuilderState.nullString)) {
                bVar.i(this);
                return false;
            }
            if (bVar.t && HtmlTreeBuilderState.isWhitespace(iVar)) {
                bVar.D();
                bVar.t(iVar);
                return true;
            }
            bVar.D();
            bVar.t(iVar);
            bVar.t = false;
            return true;
        }
    },
    Text { // from class: org.jsoup.parser.HtmlTreeBuilderState.8
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (pVar.f90344a == Token$TokenType.Character) {
                bVar.t((i) pVar);
                return true;
            }
            if (pVar.c()) {
                bVar.i(this);
                bVar.A();
                bVar.f90299k = bVar.f90300l;
                return bVar.b(pVar);
            }
            if (!pVar.d()) {
                return true;
            }
            bVar.A();
            bVar.f90299k = bVar.f90300l;
            return true;
        }
    },
    InTable { // from class: org.jsoup.parser.HtmlTreeBuilderState.9
        public boolean anythingElse(p pVar, b bVar) {
            bVar.i(this);
            if (!org.jsoup.internal.b.c(bVar.a().f90281c.b, d.C)) {
                HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
                bVar.f90362g = pVar;
                return htmlTreeBuilderState.process(pVar, bVar);
            }
            bVar.u = true;
            HtmlTreeBuilderState htmlTreeBuilderState2 = HtmlTreeBuilderState.InBody;
            bVar.f90362g = pVar;
            boolean zProcess = htmlTreeBuilderState2.process(pVar, bVar);
            bVar.u = false;
            return zProcess;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (pVar.f90344a == Token$TokenType.Character) {
                bVar.getClass();
                bVar.r = new ArrayList();
                bVar.f90300l = bVar.f90299k;
                bVar.f90299k = HtmlTreeBuilderState.InTableText;
                return bVar.b(pVar);
            }
            if (pVar.a()) {
                bVar.u((j) pVar);
                return true;
            }
            if (pVar.b()) {
                bVar.i(this);
                return false;
            }
            if (pVar.e()) {
                n nVar = (n) pVar;
                String str = nVar.f90336c;
                if (str.equals("caption")) {
                    bVar.h("table");
                    bVar.q.add(null);
                    bVar.s(nVar);
                    bVar.f90299k = HtmlTreeBuilderState.InCaption;
                    return true;
                }
                if (str.equals("colgroup")) {
                    bVar.h("table");
                    bVar.s(nVar);
                    bVar.f90299k = HtmlTreeBuilderState.InColumnGroup;
                    return true;
                }
                if (str.equals("col")) {
                    bVar.d("colgroup");
                    return bVar.b(pVar);
                }
                if (org.jsoup.internal.b.c(str, d.u)) {
                    bVar.h("table");
                    bVar.s(nVar);
                    bVar.f90299k = HtmlTreeBuilderState.InTableBody;
                    return true;
                }
                if (org.jsoup.internal.b.c(str, d.v)) {
                    bVar.d("tbody");
                    return bVar.b(pVar);
                }
                if (!str.equals("table")) {
                    if (org.jsoup.internal.b.c(str, d.w)) {
                        HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InHead;
                        bVar.f90362g = pVar;
                        return htmlTreeBuilderState.process(pVar, bVar);
                    }
                    if (str.equals("input")) {
                        if (!nVar.f90343j.f("type").equalsIgnoreCase("hidden")) {
                            return anythingElse(pVar, bVar);
                        }
                        bVar.v(nVar);
                        return true;
                    }
                    if (!str.equals("form")) {
                        return anythingElse(pVar, bVar);
                    }
                    bVar.i(this);
                    if (bVar.o != null) {
                        return false;
                    }
                    bVar.w(nVar, false);
                    return true;
                }
                bVar.i(this);
                if (bVar.c("table")) {
                    return bVar.b(pVar);
                }
            } else {
                if (pVar.d()) {
                    String str2 = ((m) pVar).f90336c;
                    if (!str2.equals("table")) {
                        if (!org.jsoup.internal.b.c(str2, d.B)) {
                            return anythingElse(pVar, bVar);
                        }
                        bVar.i(this);
                        return false;
                    }
                    if (!bVar.q(str2)) {
                        bVar.i(this);
                        return false;
                    }
                    bVar.B("table");
                    bVar.G();
                    return true;
                }
                if (!pVar.c()) {
                    return anythingElse(pVar, bVar);
                }
                if (bVar.a().f90281c.b.equals("html")) {
                    bVar.i(this);
                }
            }
            return true;
        }
    },
    InTableText { // from class: org.jsoup.parser.HtmlTreeBuilderState.10
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (pVar.f90344a == Token$TokenType.Character) {
                i iVar = (i) pVar;
                if (iVar.b.equals(HtmlTreeBuilderState.nullString)) {
                    bVar.i(this);
                    return false;
                }
                bVar.r.add(iVar.b);
                return true;
            }
            if (bVar.r.size() > 0) {
                for (String str : bVar.r) {
                    if (HtmlTreeBuilderState.isWhitespace(str)) {
                        i iVar2 = new i();
                        iVar2.b = str;
                        bVar.t(iVar2);
                    } else {
                        bVar.i(this);
                        if (org.jsoup.internal.b.c(bVar.a().f90281c.b, d.C)) {
                            bVar.u = true;
                            i iVar3 = new i();
                            iVar3.b = str;
                            HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
                            bVar.f90362g = iVar3;
                            htmlTreeBuilderState.process(iVar3, bVar);
                            bVar.u = false;
                        } else {
                            i iVar4 = new i();
                            iVar4.b = str;
                            HtmlTreeBuilderState htmlTreeBuilderState2 = HtmlTreeBuilderState.InBody;
                            bVar.f90362g = iVar4;
                            htmlTreeBuilderState2.process(iVar4, bVar);
                        }
                    }
                }
                bVar.r = new ArrayList();
            }
            bVar.f90299k = bVar.f90300l;
            return bVar.b(pVar);
        }
    },
    InCaption { // from class: org.jsoup.parser.HtmlTreeBuilderState.11
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (pVar.d()) {
                m mVar = (m) pVar;
                if (mVar.f90336c.equals("caption")) {
                    if (!bVar.q(mVar.f90336c)) {
                        bVar.i(this);
                        return false;
                    }
                    if (!bVar.a().f90281c.b.equals("caption")) {
                        bVar.i(this);
                    }
                    bVar.B("caption");
                    bVar.g();
                    bVar.f90299k = HtmlTreeBuilderState.InTable;
                    return true;
                }
            }
            if ((pVar.e() && org.jsoup.internal.b.c(((n) pVar).f90336c, d.A)) || (pVar.d() && ((m) pVar).f90336c.equals("table"))) {
                bVar.i(this);
                if (bVar.c("caption")) {
                    return bVar.b(pVar);
                }
                return true;
            }
            if (pVar.d() && org.jsoup.internal.b.c(((m) pVar).f90336c, d.L)) {
                bVar.i(this);
                return false;
            }
            HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
            bVar.f90362g = pVar;
            return htmlTreeBuilderState.process(pVar, bVar);
        }
    },
    InColumnGroup { // from class: org.jsoup.parser.HtmlTreeBuilderState.12
        private boolean anythingElse(p pVar, r rVar) {
            if (rVar.c("colgroup")) {
                return rVar.b(pVar);
            }
            return true;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (HtmlTreeBuilderState.isWhitespace(pVar)) {
                pVar.getClass();
                bVar.t((i) pVar);
                return true;
            }
            int i2 = c.f90302a[pVar.f90344a.ordinal()];
            if (i2 == 1) {
                bVar.u((j) pVar);
                return true;
            }
            if (i2 == 2) {
                bVar.i(this);
                return true;
            }
            if (i2 == 3) {
                n nVar = (n) pVar;
                String str = nVar.f90336c;
                str.getClass();
                if (str.equals("col")) {
                    bVar.v(nVar);
                    return true;
                }
                if (!str.equals("html")) {
                    return anythingElse(pVar, bVar);
                }
                HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
                bVar.f90362g = pVar;
                return htmlTreeBuilderState.process(pVar, bVar);
            }
            if (i2 != 4) {
                if (i2 != 6) {
                    return anythingElse(pVar, bVar);
                }
                if (bVar.a().f90281c.b.equals("html")) {
                    return true;
                }
                return anythingElse(pVar, bVar);
            }
            if (!((m) pVar).f90336c.equals("colgroup")) {
                return anythingElse(pVar, bVar);
            }
            if (bVar.a().f90281c.b.equals("html")) {
                bVar.i(this);
                return false;
            }
            bVar.A();
            bVar.f90299k = HtmlTreeBuilderState.InTable;
            return true;
        }
    },
    InTableBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.13
        private boolean anythingElse(p pVar, b bVar) {
            HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InTable;
            bVar.f90362g = pVar;
            return htmlTreeBuilderState.process(pVar, bVar);
        }

        private boolean exitTableBody(p pVar, b bVar) {
            if (!bVar.q("tbody") && !bVar.q("thead") && !bVar.n("tfoot")) {
                bVar.i(this);
                return false;
            }
            bVar.h("tbody", "tfoot", "thead", "template");
            bVar.c(bVar.a().f90281c.b);
            return bVar.b(pVar);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            int i2 = c.f90302a[pVar.f90344a.ordinal()];
            if (i2 == 3) {
                n nVar = (n) pVar;
                String str = nVar.f90336c;
                if (str.equals("template")) {
                    bVar.s(nVar);
                    return true;
                }
                if (str.equals("tr")) {
                    bVar.h("tbody", "tfoot", "thead", "template");
                    bVar.s(nVar);
                    bVar.f90299k = HtmlTreeBuilderState.InRow;
                    return true;
                }
                if (!org.jsoup.internal.b.c(str, d.x)) {
                    return org.jsoup.internal.b.c(str, d.D) ? exitTableBody(pVar, bVar) : anythingElse(pVar, bVar);
                }
                bVar.i(this);
                bVar.d("tr");
                return bVar.b(nVar);
            }
            if (i2 != 4) {
                return anythingElse(pVar, bVar);
            }
            String str2 = ((m) pVar).f90336c;
            if (!org.jsoup.internal.b.c(str2, d.J)) {
                if (str2.equals("table")) {
                    return exitTableBody(pVar, bVar);
                }
                if (!org.jsoup.internal.b.c(str2, d.E)) {
                    return anythingElse(pVar, bVar);
                }
                bVar.i(this);
                return false;
            }
            if (!bVar.q(str2)) {
                bVar.i(this);
                return false;
            }
            bVar.h("tbody", "tfoot", "thead", "template");
            bVar.A();
            bVar.f90299k = HtmlTreeBuilderState.InTable;
            return true;
        }
    },
    InRow { // from class: org.jsoup.parser.HtmlTreeBuilderState.14
        private boolean anythingElse(p pVar, b bVar) {
            HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InTable;
            bVar.f90362g = pVar;
            return htmlTreeBuilderState.process(pVar, bVar);
        }

        private boolean handleMissingTr(p pVar, r rVar) {
            if (rVar.c("tr")) {
                return rVar.b(pVar);
            }
            return false;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (pVar.e()) {
                n nVar = (n) pVar;
                String str = nVar.f90336c;
                if (str.equals("template")) {
                    bVar.s(nVar);
                    return true;
                }
                if (!org.jsoup.internal.b.c(str, d.x)) {
                    return org.jsoup.internal.b.c(str, d.F) ? handleMissingTr(pVar, bVar) : anythingElse(pVar, bVar);
                }
                bVar.h("tr", "template");
                bVar.s(nVar);
                bVar.f90299k = HtmlTreeBuilderState.InCell;
                bVar.q.add(null);
                return true;
            }
            if (!pVar.d()) {
                return anythingElse(pVar, bVar);
            }
            String str2 = ((m) pVar).f90336c;
            if (str2.equals("tr")) {
                if (!bVar.q(str2)) {
                    bVar.i(this);
                    return false;
                }
                bVar.h("tr", "template");
                bVar.A();
                bVar.f90299k = HtmlTreeBuilderState.InTableBody;
                return true;
            }
            if (str2.equals("table")) {
                return handleMissingTr(pVar, bVar);
            }
            if (!org.jsoup.internal.b.c(str2, d.u)) {
                if (!org.jsoup.internal.b.c(str2, d.G)) {
                    return anythingElse(pVar, bVar);
                }
                bVar.i(this);
                return false;
            }
            if (bVar.q(str2)) {
                bVar.c("tr");
                return bVar.b(pVar);
            }
            bVar.i(this);
            return false;
        }
    },
    InCell { // from class: org.jsoup.parser.HtmlTreeBuilderState.15
        private boolean anythingElse(p pVar, b bVar) {
            HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
            bVar.f90362g = pVar;
            return htmlTreeBuilderState.process(pVar, bVar);
        }

        private void closeCell(b bVar) {
            if (bVar.q("td")) {
                bVar.c("td");
            } else {
                bVar.c("th");
            }
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (!pVar.d()) {
                if (!pVar.e() || !org.jsoup.internal.b.c(((n) pVar).f90336c, d.A)) {
                    return anythingElse(pVar, bVar);
                }
                if (bVar.q("td") || bVar.q("th")) {
                    closeCell(bVar);
                    return bVar.b(pVar);
                }
                bVar.i(this);
                return false;
            }
            String str = ((m) pVar).f90336c;
            if (org.jsoup.internal.b.c(str, d.x)) {
                if (!bVar.q(str)) {
                    bVar.i(this);
                    bVar.f90299k = HtmlTreeBuilderState.InRow;
                    return false;
                }
                if (!bVar.a().f90281c.b.equals(str)) {
                    bVar.i(this);
                }
                bVar.B(str);
                bVar.g();
                bVar.f90299k = HtmlTreeBuilderState.InRow;
                return true;
            }
            if (org.jsoup.internal.b.c(str, d.y)) {
                bVar.i(this);
                return false;
            }
            if (!org.jsoup.internal.b.c(str, d.z)) {
                return anythingElse(pVar, bVar);
            }
            if (bVar.q(str)) {
                closeCell(bVar);
                return bVar.b(pVar);
            }
            bVar.i(this);
            return false;
        }
    },
    InSelect { // from class: org.jsoup.parser.HtmlTreeBuilderState.16
        private boolean anythingElse(p pVar, b bVar) {
            bVar.i(this);
            return false;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            switch (c.f90302a[pVar.f90344a.ordinal()]) {
                case 1:
                    bVar.u((j) pVar);
                    return true;
                case 2:
                    bVar.i(this);
                    return false;
                case 3:
                    n nVar = (n) pVar;
                    String str = nVar.f90336c;
                    if (str.equals("html")) {
                        HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
                        bVar.f90362g = nVar;
                        return htmlTreeBuilderState.process(nVar, bVar);
                    }
                    if (str.equals("option")) {
                        if (bVar.a().f90281c.b.equals("option")) {
                            bVar.c("option");
                        }
                        bVar.s(nVar);
                    } else {
                        if (!str.equals("optgroup")) {
                            if (str.equals("select")) {
                                bVar.i(this);
                                return bVar.c("select");
                            }
                            if (org.jsoup.internal.b.c(str, d.H)) {
                                bVar.i(this);
                                if (!bVar.o("select")) {
                                    return false;
                                }
                                bVar.c("select");
                                return bVar.b(nVar);
                            }
                            if (!str.equals("script")) {
                                return anythingElse(pVar, bVar);
                            }
                            HtmlTreeBuilderState htmlTreeBuilderState2 = HtmlTreeBuilderState.InHead;
                            bVar.f90362g = pVar;
                            return htmlTreeBuilderState2.process(pVar, bVar);
                        }
                        if (bVar.a().f90281c.b.equals("option")) {
                            bVar.c("option");
                        }
                        if (bVar.a().f90281c.b.equals("optgroup")) {
                            bVar.c("optgroup");
                        }
                        bVar.s(nVar);
                    }
                    return true;
                case 4:
                    String str2 = ((m) pVar).f90336c;
                    str2.getClass();
                    switch (str2) {
                        case "option":
                            if (bVar.a().f90281c.b.equals("option")) {
                                bVar.A();
                            } else {
                                bVar.i(this);
                            }
                            return true;
                        case "select":
                            if (!bVar.o(str2)) {
                                bVar.i(this);
                                return false;
                            }
                            bVar.B(str2);
                            bVar.G();
                            return true;
                        case "optgroup":
                            if (bVar.a().f90281c.b.equals("option") && bVar.f(bVar.a()) != null && bVar.f(bVar.a()).f90281c.b.equals("optgroup")) {
                                bVar.c("option");
                            }
                            if (bVar.a().f90281c.b.equals("optgroup")) {
                                bVar.A();
                            } else {
                                bVar.i(this);
                            }
                            return true;
                        default:
                            return anythingElse(pVar, bVar);
                    }
                case 5:
                    i iVar = (i) pVar;
                    if (iVar.b.equals(HtmlTreeBuilderState.nullString)) {
                        bVar.i(this);
                        return false;
                    }
                    bVar.t(iVar);
                    return true;
                case 6:
                    if (!bVar.a().f90281c.b.equals("html")) {
                        bVar.i(this);
                    }
                    return true;
                default:
                    return anythingElse(pVar, bVar);
            }
        }
    },
    InSelectInTable { // from class: org.jsoup.parser.HtmlTreeBuilderState.17
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            boolean zE = pVar.e();
            String[] strArr = d.I;
            if (zE && org.jsoup.internal.b.c(((n) pVar).f90336c, strArr)) {
                bVar.i(this);
                bVar.c("select");
                return bVar.b(pVar);
            }
            if (pVar.d()) {
                m mVar = (m) pVar;
                if (org.jsoup.internal.b.c(mVar.f90336c, strArr)) {
                    bVar.i(this);
                    if (!bVar.q(mVar.f90336c)) {
                        return false;
                    }
                    bVar.c("select");
                    return bVar.b(pVar);
                }
            }
            HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InSelect;
            bVar.f90362g = pVar;
            return htmlTreeBuilderState.process(pVar, bVar);
        }
    },
    AfterBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.18
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (HtmlTreeBuilderState.isWhitespace(pVar)) {
                pVar.getClass();
                bVar.t((i) pVar);
                return true;
            }
            if (pVar.a()) {
                bVar.u((j) pVar);
                return true;
            }
            if (pVar.b()) {
                bVar.i(this);
                return false;
            }
            if (pVar.e() && ((n) pVar).f90336c.equals("html")) {
                HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
                bVar.f90362g = pVar;
                return htmlTreeBuilderState.process(pVar, bVar);
            }
            if (pVar.d() && ((m) pVar).f90336c.equals("html")) {
                if (bVar.v) {
                    bVar.i(this);
                    return false;
                }
                bVar.f90299k = HtmlTreeBuilderState.AfterAfterBody;
                return true;
            }
            if (pVar.c()) {
                return true;
            }
            bVar.i(this);
            bVar.f90299k = HtmlTreeBuilderState.InBody;
            return bVar.b(pVar);
        }
    },
    InFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.19
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (HtmlTreeBuilderState.isWhitespace(pVar)) {
                pVar.getClass();
                bVar.t((i) pVar);
                return true;
            }
            if (pVar.a()) {
                bVar.u((j) pVar);
                return true;
            }
            if (pVar.b()) {
                bVar.i(this);
                return false;
            }
            if (!pVar.e()) {
                if (pVar.d() && ((m) pVar).f90336c.equals("frameset")) {
                    if (bVar.a().f90281c.b.equals("html")) {
                        bVar.i(this);
                        return false;
                    }
                    bVar.A();
                    if (!bVar.v && !bVar.a().f90281c.b.equals("frameset")) {
                        bVar.f90299k = HtmlTreeBuilderState.AfterFrameset;
                        return true;
                    }
                } else {
                    if (!pVar.c()) {
                        bVar.i(this);
                        return false;
                    }
                    if (!bVar.a().f90281c.b.equals("html")) {
                        bVar.i(this);
                    }
                }
                return true;
            }
            n nVar = (n) pVar;
            String str = nVar.f90336c;
            str.getClass();
            switch (str) {
                case "frameset":
                    bVar.s(nVar);
                    return true;
                case "html":
                    HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
                    bVar.f90362g = nVar;
                    return htmlTreeBuilderState.process(nVar, bVar);
                case "frame":
                    bVar.v(nVar);
                    return true;
                case "noframes":
                    HtmlTreeBuilderState htmlTreeBuilderState2 = HtmlTreeBuilderState.InHead;
                    bVar.f90362g = nVar;
                    return htmlTreeBuilderState2.process(nVar, bVar);
                default:
                    bVar.i(this);
                    return false;
            }
        }
    },
    AfterFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.20
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (HtmlTreeBuilderState.isWhitespace(pVar)) {
                pVar.getClass();
                bVar.t((i) pVar);
                return true;
            }
            if (pVar.a()) {
                bVar.u((j) pVar);
                return true;
            }
            if (pVar.b()) {
                bVar.i(this);
                return false;
            }
            if (pVar.e() && ((n) pVar).f90336c.equals("html")) {
                HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
                bVar.f90362g = pVar;
                return htmlTreeBuilderState.process(pVar, bVar);
            }
            if (pVar.d() && ((m) pVar).f90336c.equals("html")) {
                bVar.f90299k = HtmlTreeBuilderState.AfterAfterFrameset;
                return true;
            }
            if (pVar.e() && ((n) pVar).f90336c.equals("noframes")) {
                HtmlTreeBuilderState htmlTreeBuilderState2 = HtmlTreeBuilderState.InHead;
                bVar.f90362g = pVar;
                return htmlTreeBuilderState2.process(pVar, bVar);
            }
            if (pVar.c()) {
                return true;
            }
            bVar.i(this);
            return false;
        }
    },
    AfterAfterBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.21
        /* JADX WARN: Code duplicated, block: B:22:0x0060  */
        /* JADX WARN: Code duplicated, block: B:56:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:58:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:77:0x00b7 A[SYNTHETIC] */
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            NodeFilter$FilterResult nodeFilter$FilterResult;
            if (pVar.a()) {
                bVar.u((j) pVar);
                return true;
            }
            if (pVar.b() || (pVar.e() && ((n) pVar).f90336c.equals("html"))) {
                HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
                bVar.f90362g = pVar;
                return htmlTreeBuilderState.process(pVar, bVar);
            }
            if (!HtmlTreeBuilderState.isWhitespace(pVar)) {
                if (pVar.c()) {
                    return true;
                }
                bVar.i(this);
                bVar.f90299k = HtmlTreeBuilderState.InBody;
                return bVar.b(pVar);
            }
            org.jsoup.nodes.i iVarB = bVar.B("html");
            bVar.t((i) pVar);
            bVar.f90360e.add(iVarB);
            ArrayList arrayList = bVar.f90360e;
            iVarB.getClass();
            coil3.network.g.K(Constants.SessionReplay.OFFLINE_KEY_BODY);
            org.jsoup.select.m mVarH = org.jsoup.select.o.h(Constants.SessionReplay.OFFLINE_KEY_BODY);
            org.jsoup.nodes.i iVar = null;
            org.jsoup.nodes.n nVar = iVarB;
            int i2 = 0;
            loop0: while (true) {
                if (nVar == null) {
                    NodeFilter$FilterResult nodeFilter$FilterResult2 = NodeFilter$FilterResult.CONTINUE;
                    break;
                }
                if (nVar instanceof org.jsoup.nodes.i) {
                    iVar = (org.jsoup.nodes.i) nVar;
                    if (mVarH.a(iVarB, iVar)) {
                        nodeFilter$FilterResult = NodeFilter$FilterResult.STOP;
                    } else {
                        iVar = iVar;
                        nodeFilter$FilterResult = NodeFilter$FilterResult.CONTINUE;
                    }
                } else {
                    iVar = iVar;
                    nodeFilter$FilterResult = NodeFilter$FilterResult.CONTINUE;
                }
                if (nodeFilter$FilterResult != NodeFilter$FilterResult.STOP) {
                    if (nodeFilter$FilterResult != NodeFilter$FilterResult.CONTINUE || nVar.g() <= 0) {
                        while (true) {
                            if (nVar.o() != null || i2 <= 0) {
                                NodeFilter$FilterResult nodeFilter$FilterResult3 = NodeFilter$FilterResult.CONTINUE;
                                if (nodeFilter$FilterResult == nodeFilter$FilterResult3 || nodeFilter$FilterResult == NodeFilter$FilterResult.SKIP_CHILDREN) {
                                    if (nodeFilter$FilterResult3 != NodeFilter$FilterResult.STOP) {
                                        nodeFilter$FilterResult = nodeFilter$FilterResult3;
                                        if (nVar == iVarB) {
                                            org.jsoup.nodes.n nVarO = nVar.o();
                                            if (nodeFilter$FilterResult == NodeFilter$FilterResult.REMOVE) {
                                                nVar.v();
                                            }
                                            nVar = nVarO;
                                        }
                                    }
                                } else if (nVar == iVarB) {
                                    org.jsoup.nodes.n nVarO2 = nVar.o();
                                    if (nodeFilter$FilterResult == NodeFilter$FilterResult.REMOVE) {
                                        nVar.v();
                                    }
                                    nVar = nVarO2;
                                }
                            } else {
                                NodeFilter$FilterResult nodeFilter$FilterResult4 = NodeFilter$FilterResult.CONTINUE;
                                if (nodeFilter$FilterResult == nodeFilter$FilterResult4 || nodeFilter$FilterResult == NodeFilter$FilterResult.SKIP_CHILDREN) {
                                    if (nodeFilter$FilterResult4 != NodeFilter$FilterResult.STOP) {
                                        nodeFilter$FilterResult = nodeFilter$FilterResult4;
                                    }
                                }
                                org.jsoup.nodes.n nVar2 = nVar.f90290a;
                                i2--;
                                if (nodeFilter$FilterResult == NodeFilter$FilterResult.REMOVE) {
                                    nVar.v();
                                }
                                nodeFilter$FilterResult = nodeFilter$FilterResult4;
                                nVar = nVar2;
                            }
                        }
                    } else {
                        nVar = (org.jsoup.nodes.n) nVar.k().get(0);
                        i2++;
                    }
                }
                iVar = iVar;
                break;
            }
            arrayList.add(iVar);
            return true;
        }
    },
    AfterAfterFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.22
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            if (pVar.a()) {
                bVar.u((j) pVar);
                return true;
            }
            if (pVar.b() || HtmlTreeBuilderState.isWhitespace(pVar) || (pVar.e() && ((n) pVar).f90336c.equals("html"))) {
                HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
                bVar.f90362g = pVar;
                return htmlTreeBuilderState.process(pVar, bVar);
            }
            if (pVar.c()) {
                return true;
            }
            if (!pVar.e() || !((n) pVar).f90336c.equals("noframes")) {
                bVar.i(this);
                return false;
            }
            HtmlTreeBuilderState htmlTreeBuilderState2 = HtmlTreeBuilderState.InHead;
            bVar.f90362g = pVar;
            return htmlTreeBuilderState2.process(pVar, bVar);
        }
    },
    ForeignContent { // from class: org.jsoup.parser.HtmlTreeBuilderState.23
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(p pVar, b bVar) {
            return true;
        }
    };

    private static final String nullString = String.valueOf((char) 0);

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleRawtext(n nVar, b bVar) {
        bVar.f90358c.f90346c = TokeniserState.Rawtext;
        bVar.f90300l = bVar.f90299k;
        bVar.f90299k = Text;
        bVar.s(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleRcData(n nVar, b bVar) {
        bVar.f90358c.f90346c = TokeniserState.Rcdata;
        bVar.f90300l = bVar.f90299k;
        bVar.f90299k = Text;
        bVar.s(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isWhitespace(p pVar) {
        if (pVar.f90344a == Token$TokenType.Character) {
            return org.jsoup.internal.b.d(((i) pVar).b);
        }
        return false;
    }

    public abstract boolean process(p pVar, b bVar);

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isWhitespace(String str) {
        return org.jsoup.internal.b.d(str);
    }
}
