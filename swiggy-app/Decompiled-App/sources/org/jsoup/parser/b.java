package org.jsoup.parser;

import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.oldapi.models.order.t;
import java.io.StringReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends r {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HtmlTreeBuilderState f90299k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HtmlTreeBuilderState f90300l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f90301m;
    public org.jsoup.nodes.i n;
    public org.jsoup.nodes.l o;
    public org.jsoup.nodes.i p;
    public ArrayList q;
    public ArrayList r;
    public m s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final String[] w;
    public static final String[] x = {"applet", "caption", "html", "marquee", "object", "table", "td", "th"};
    public static final String[] y = {"ol", "ul"};
    public static final String[] z = {"button"};
    public static final String[] A = {"html", "table"};
    public static final String[] B = {"optgroup", "option"};
    public static final String[] C = {"dd", "dt", "li", "optgroup", "option", "p", "rp", "rt"};
    public static final String[] D = {"address", "applet", EntityTileTextContainer.AREA, "article", "aside", "base", "basefont", "bgsound", "blockquote", Constants.SessionReplay.OFFLINE_KEY_BODY, "br", "button", "caption", ComposeSessionReplayConstants.CSS.CENTER, "col", "colgroup", PayU3DS2Constants.COMMAND, "dd", "details", "dir", "div", "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", "head", "header", "hgroup", "hr", "html", "iframe", "img", "input", "isindex", "li", "link", "listing", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "section", "select", ComposeSessionReplayConstants.CSS.STYLE, t.TYPE_SUMMARY, "table", "tbody", "td", "textarea", "tfoot", "th", "thead", EntityTileTextContainer.TITLE, "tr", "ul", "wbr", "xmp"};

    public b() {
        this.f90364i = new n();
        this.f90365j = new m();
        this.w = new String[]{null};
    }

    public static boolean z(ArrayList arrayList, org.jsoup.nodes.i iVar) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((org.jsoup.nodes.i) arrayList.get(size)) == iVar) {
                return true;
            }
        }
        return false;
    }

    public final void A() {
    }

    public final org.jsoup.nodes.i B(String str) {
        for (int size = this.f90360e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.i iVar = (org.jsoup.nodes.i) this.f90360e.get(size);
            this.f90360e.remove(size);
            if (iVar.f90281c.b.equals(str)) {
                return iVar;
            }
        }
        return null;
    }

    public final void C(org.jsoup.nodes.i iVar) {
        int i2 = 0;
        for (int size = this.q.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.i iVar2 = (org.jsoup.nodes.i) this.q.get(size);
            if (iVar2 == null) {
                break;
            }
            if (iVar.f90281c.b.equals(iVar2.f90281c.b) && iVar.e().equals(iVar2.e())) {
                i2++;
            }
            if (i2 == 3) {
                this.q.remove(size);
                break;
            }
        }
        this.q.add(iVar);
    }

    public final void D() {
        boolean z2 = true;
        org.jsoup.nodes.i iVar = this.q.size() > 0 ? (org.jsoup.nodes.i) androidx.camera.camera2.internal.l.g(1, this.q) : null;
        if (iVar == null || z(this.f90360e, iVar)) {
            return;
        }
        int size = this.q.size() - 1;
        int i2 = size;
        while (i2 != 0) {
            i2--;
            iVar = (org.jsoup.nodes.i) this.q.get(i2);
            if (iVar == null || z(this.f90360e, iVar)) {
                z2 = false;
                break;
            }
        }
        while (true) {
            if (!z2) {
                i2++;
                iVar = (org.jsoup.nodes.i) this.q.get(i2);
            }
            coil3.network.g.M(iVar);
            org.jsoup.nodes.i iVar2 = new org.jsoup.nodes.i(g.valueOf(iVar.f90281c.b, this.f90363h), null, null);
            y(iVar2);
            this.f90360e.add(iVar2);
            iVar2.e().b(iVar.e());
            this.q.set(i2, iVar2);
            if (i2 == size) {
                return;
            } else {
                z2 = false;
            }
        }
    }

    public final void E(org.jsoup.nodes.i iVar) {
        for (int size = this.q.size() - 1; size >= 0; size--) {
            if (((org.jsoup.nodes.i) this.q.get(size)) == iVar) {
                this.q.remove(size);
                return;
            }
        }
    }

    public final void F(org.jsoup.nodes.i iVar) {
        for (int size = this.f90360e.size() - 1; size >= 0; size--) {
            if (((org.jsoup.nodes.i) this.f90360e.get(size)) == iVar) {
                this.f90360e.remove(size);
                return;
            }
        }
    }

    public final void G() {
        boolean z2 = false;
        for (int size = this.f90360e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.i iVar = (org.jsoup.nodes.i) this.f90360e.get(size);
            if (size == 0) {
                iVar = this.p;
                z2 = true;
            }
            String str = iVar.f90281c.b;
            if ("select".equals(str)) {
                this.f90299k = HtmlTreeBuilderState.InSelect;
                return;
            }
            if ("td".equals(str) || ("th".equals(str) && !z2)) {
                this.f90299k = HtmlTreeBuilderState.InCell;
                return;
            }
            if ("tr".equals(str)) {
                this.f90299k = HtmlTreeBuilderState.InRow;
                return;
            }
            if ("tbody".equals(str) || "thead".equals(str) || "tfoot".equals(str)) {
                this.f90299k = HtmlTreeBuilderState.InTableBody;
                return;
            }
            if ("caption".equals(str)) {
                this.f90299k = HtmlTreeBuilderState.InCaption;
                return;
            }
            if ("colgroup".equals(str)) {
                this.f90299k = HtmlTreeBuilderState.InColumnGroup;
                return;
            }
            if ("table".equals(str)) {
                this.f90299k = HtmlTreeBuilderState.InTable;
                return;
            }
            if ("head".equals(str)) {
                this.f90299k = HtmlTreeBuilderState.InBody;
                return;
            }
            if (Constants.SessionReplay.OFFLINE_KEY_BODY.equals(str)) {
                this.f90299k = HtmlTreeBuilderState.InBody;
                return;
            }
            if ("frameset".equals(str)) {
                this.f90299k = HtmlTreeBuilderState.InFrameset;
                return;
            } else if ("html".equals(str)) {
                this.f90299k = HtmlTreeBuilderState.BeforeHead;
                return;
            } else {
                if (z2) {
                    this.f90299k = HtmlTreeBuilderState.InBody;
                    return;
                }
            }
        }
    }

    @Override // org.jsoup.parser.r
    public final boolean b(p pVar) {
        this.f90362g = pVar;
        return this.f90299k.process(pVar, this);
    }

    public final org.jsoup.nodes.i f(org.jsoup.nodes.i iVar) {
        for (int size = this.f90360e.size() - 1; size >= 0; size--) {
            if (((org.jsoup.nodes.i) this.f90360e.get(size)) == iVar) {
                return (org.jsoup.nodes.i) this.f90360e.get(size - 1);
            }
        }
        return null;
    }

    public final void g() {
        while (!this.q.isEmpty()) {
            int size = this.q.size();
            if ((size > 0 ? (org.jsoup.nodes.i) this.q.remove(size - 1) : null) == null) {
                return;
            }
        }
    }

    public final void h(String... strArr) {
        for (int size = this.f90360e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.i iVar = (org.jsoup.nodes.i) this.f90360e.get(size);
            if (org.jsoup.internal.b.b(iVar.f90281c.b, strArr) || iVar.f90281c.b.equals("html")) {
                return;
            }
            this.f90360e.remove(size);
        }
    }

    public final void i(HtmlTreeBuilderState htmlTreeBuilderState) {
        if (this.f90357a.b.a()) {
            this.f90357a.b.add(new com.moengage.core.internal.ads.b("Unexpected token [%s] when in state [%s]", this.b.r(), new Object[]{this.f90362g.getClass().getSimpleName(), htmlTreeBuilderState}));
        }
    }

    public final void j(String str) {
        while (str != null && !a().f90281c.b.equals(str) && org.jsoup.internal.b.c(a().f90281c.b, C)) {
            A();
        }
    }

    public final org.jsoup.nodes.i k(String str) {
        for (int size = this.q.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.i iVar = (org.jsoup.nodes.i) this.q.get(size);
            if (iVar == null) {
                return null;
            }
            if (iVar.f90281c.b.equals(str)) {
                return iVar;
            }
        }
        return null;
    }

    public final org.jsoup.nodes.i l(String str) {
        for (int size = this.f90360e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.i iVar = (org.jsoup.nodes.i) this.f90360e.get(size);
            if (iVar.f90281c.b.equals(str)) {
                return iVar;
            }
        }
        return null;
    }

    public final boolean m(String str) {
        String[] strArr = this.w;
        strArr[0] = str;
        return p(strArr, x, z);
    }

    public final boolean n(String str) {
        String[] strArr = this.w;
        strArr[0] = str;
        return p(strArr, x, null);
    }

    public final boolean o(String str) {
        for (int size = this.f90360e.size() - 1; size >= 0; size--) {
            String str2 = ((org.jsoup.nodes.i) this.f90360e.get(size)).f90281c.b;
            if (str2.equals(str)) {
                return true;
            }
            if (!org.jsoup.internal.b.c(str2, B)) {
                return false;
            }
        }
        com.google.gson.internal.c.t("Should not be reachable");
        return false;
    }

    public final boolean p(String[] strArr, String[] strArr2, String[] strArr3) {
        int size = this.f90360e.size();
        int i2 = size - 1;
        int i3 = i2 > 100 ? size + GenAiException.ErrorCode.AICORE_INCOMPATIBLE : 0;
        while (i2 >= i3) {
            String str = ((org.jsoup.nodes.i) this.f90360e.get(i2)).f90281c.b;
            if (!org.jsoup.internal.b.c(str, strArr)) {
                if (org.jsoup.internal.b.c(str, strArr2) || (strArr3 != null && org.jsoup.internal.b.c(str, strArr3))) {
                    break;
                }
                i2--;
            } else {
                return true;
            }
        }
        return false;
    }

    public final boolean q(String str) {
        String[] strArr = this.w;
        strArr[0] = str;
        return p(strArr, A, null);
    }

    public final void r(StringReader stringReader, String str, f fVar) {
        org.jsoup.nodes.g gVar = new org.jsoup.nodes.g(str);
        this.f90359d = gVar;
        gVar.f90277j = fVar;
        this.f90357a = fVar;
        this.f90363h = e.f90315c;
        this.b = new a(stringReader, MessageValidator.MAX_MESSAGE_LEN);
        this.f90362g = null;
        this.f90358c = new q(this.b, fVar.b);
        this.f90360e = new ArrayList(32);
        this.f90361f = str;
        this.f90299k = HtmlTreeBuilderState.Initial;
        this.f90300l = null;
        this.f90301m = false;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.s = new m();
        this.t = true;
        this.u = false;
        this.v = false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x003c  */
    public final org.jsoup.nodes.i s(n nVar) {
        int i2;
        String str;
        org.jsoup.nodes.b bVar = nVar.f90343j;
        if (bVar != null && (i2 = bVar.f90268a) != 0) {
            e eVar = this.f90363h;
            int i3 = 0;
            if (i2 != 0) {
                boolean z2 = eVar.b;
                int i4 = 0;
                while (i3 < bVar.b.length) {
                    int i5 = i3 + 1;
                    int i6 = i5;
                    while (true) {
                        String[] strArr = bVar.b;
                        if (i6 >= strArr.length || (str = strArr[i6]) == null) {
                            break;
                        }
                        if (z2 && strArr[i3].equals(str)) {
                            i4++;
                            bVar.l(i6);
                            i6--;
                        } else if (!z2) {
                            String[] strArr2 = bVar.b;
                            if (strArr2[i3].equalsIgnoreCase(strArr2[i6])) {
                                i4++;
                                bVar.l(i6);
                                i6--;
                            }
                        }
                        i6++;
                    }
                    i3 = i5;
                }
                i3 = i4;
            }
            if (i3 > 0) {
                ParseErrorList parseErrorList = this.f90357a.b;
                if (parseErrorList.a()) {
                    parseErrorList.add(new com.moengage.core.internal.ads.b(this.b.r(), "Duplicate attribute"));
                }
            }
        }
        if (!nVar.f90342i) {
            g gVarValueOf = g.valueOf(nVar.m(), this.f90363h);
            e eVar2 = this.f90363h;
            org.jsoup.nodes.b bVar2 = nVar.f90343j;
            eVar2.a(bVar2);
            org.jsoup.nodes.i iVar = new org.jsoup.nodes.i(gVarValueOf, null, bVar2);
            y(iVar);
            this.f90360e.add(iVar);
            return iVar;
        }
        org.jsoup.nodes.i iVarV = v(nVar);
        this.f90360e.add(iVarV);
        q qVar = this.f90358c;
        qVar.f90346c = TokeniserState.Data;
        m mVar = this.s;
        mVar.f();
        mVar.n(iVarV.f90281c.f90323a);
        qVar.h(mVar);
        return iVarV;
    }

    public final void t(i iVar) {
        org.jsoup.nodes.m eVar;
        org.jsoup.nodes.i iVarA = a();
        if (iVarA == null) {
            iVarA = this.f90359d;
        }
        String str = iVarA.f90281c.b;
        String str2 = iVar.b;
        if (iVar instanceof h) {
            eVar = new org.jsoup.nodes.c(str2);
        } else if (str.equals("script") || str.equals(ComposeSessionReplayConstants.CSS.STYLE)) {
            eVar = new org.jsoup.nodes.e();
            eVar.f90289c = str2;
        } else {
            eVar = new org.jsoup.nodes.p(str2);
        }
        iVarA.z(eVar);
    }

    public final String toString() {
        return "TreeBuilder{currentToken=" + this.f90362g + ", state=" + this.f90299k + ", currentElement=" + a() + '}';
    }

    public final void u(j jVar) {
        String string = jVar.f90331c;
        if (string == null) {
            string = jVar.b.toString();
        }
        org.jsoup.nodes.d dVar = new org.jsoup.nodes.d();
        dVar.f90289c = string;
        y(dVar);
    }

    public final org.jsoup.nodes.i v(n nVar) {
        g gVarValueOf = g.valueOf(nVar.m(), this.f90363h);
        e eVar = this.f90363h;
        org.jsoup.nodes.b bVar = nVar.f90343j;
        eVar.a(bVar);
        org.jsoup.nodes.i iVar = new org.jsoup.nodes.i(gVarValueOf, null, bVar);
        y(iVar);
        if (nVar.f90342i) {
            if (!g.f90319j.containsKey(gVarValueOf.f90323a)) {
                gVarValueOf.f90327f = true;
            } else if (!gVarValueOf.f90326e) {
                q qVar = this.f90358c;
                ParseErrorList parseErrorList = qVar.b;
                if (parseErrorList.a()) {
                    parseErrorList.add(new com.moengage.core.internal.ads.b(qVar.f90345a.r(), "Tag cannot be self closing; not a void tag"));
                    return iVar;
                }
            }
        }
        return iVar;
    }

    public final void w(n nVar, boolean z2) {
        g gVarValueOf = g.valueOf(nVar.m(), this.f90363h);
        e eVar = this.f90363h;
        org.jsoup.nodes.b bVar = nVar.f90343j;
        eVar.a(bVar);
        org.jsoup.nodes.l lVar = new org.jsoup.nodes.l(gVarValueOf, bVar);
        this.o = lVar;
        y(lVar);
        if (z2) {
            this.f90360e.add(lVar);
        }
    }

    public final void x(org.jsoup.nodes.n nVar) {
        org.jsoup.nodes.i iVarF;
        org.jsoup.nodes.i iVarL = l("table");
        boolean z2 = false;
        if (iVarL != null) {
            iVarF = (org.jsoup.nodes.i) iVarL.f90290a;
            if (iVarF != null) {
                z2 = true;
            } else {
                iVarF = f(iVarL);
            }
        } else {
            iVarF = (org.jsoup.nodes.i) this.f90360e.get(0);
        }
        if (!z2) {
            iVarF.z(nVar);
            return;
        }
        coil3.network.g.M(iVarL);
        coil3.network.g.M(iVarL.f90290a);
        iVarL.f90290a.b(iVarL.b, nVar);
    }

    public final void y(org.jsoup.nodes.n nVar) {
        org.jsoup.nodes.l lVar;
        if (this.f90360e.isEmpty()) {
            this.f90359d.z(nVar);
        } else if (this.u) {
            x(nVar);
        } else {
            a().z(nVar);
        }
        if (nVar instanceof org.jsoup.nodes.i) {
            org.jsoup.nodes.i iVar = (org.jsoup.nodes.i) nVar;
            if (!iVar.f90281c.f90329h || (lVar = this.o) == null) {
                return;
            }
            lVar.f90287i.add(iVar);
        }
    }
}
