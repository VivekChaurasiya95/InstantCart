package org.jsoup.nodes;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import org.jsoup.select.Elements;

/* JADX INFO: loaded from: classes8.dex */
public class i extends n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f90279g = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f90280h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.jsoup.parser.g f90281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WeakReference f90282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f90283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f90284f;

    static {
        Pattern.compile("\\s+");
        f90280h = "/baseUri";
    }

    public i(org.jsoup.parser.g gVar, String str, b bVar) {
        coil3.network.g.M(gVar);
        this.f90283e = f90279g;
        this.f90284f = bVar;
        this.f90281c = gVar;
        if (str != null) {
            E(str);
        }
    }

    public static void A(StringBuilder sb, p pVar) {
        String strY = pVar.y();
        if (H(pVar.f90290a) || (pVar instanceof c)) {
            sb.append(strY);
            return;
        }
        boolean zB = p.B(sb);
        String[] strArr = org.jsoup.internal.b.f90262a;
        int length = strY.length();
        int iCharCount = 0;
        boolean z = false;
        boolean z2 = false;
        while (iCharCount < length) {
            int iCodePointAt = strY.codePointAt(iCharCount);
            if (iCodePointAt == 32 || iCodePointAt == 9 || iCodePointAt == 10 || iCodePointAt == 12 || iCodePointAt == 13 || iCodePointAt == 160) {
                if ((!zB || z) && !z2) {
                    sb.append(SafeJsonPrimitive.NULL_CHAR);
                    z2 = true;
                }
            } else if (iCodePointAt != 8203 && iCodePointAt != 173) {
                sb.appendCodePoint(iCodePointAt);
                z2 = false;
                z = true;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    public static boolean H(n nVar) {
        if (nVar instanceof i) {
            i iVar = (i) nVar;
            int i2 = 0;
            while (!iVar.f90281c.f90328g) {
                iVar = (i) iVar.f90290a;
                i2++;
                if (i2 >= 6 || iVar == null) {
                }
            }
            return true;
        }
        return false;
    }

    public static void y(i iVar, Elements elements) {
        i iVar2 = (i) iVar.f90290a;
        if (iVar2 == null || iVar2.f90281c.f90323a.equals("#root")) {
            return;
        }
        elements.add(iVar2);
        y(iVar2, elements);
    }

    public final List B() {
        List list;
        WeakReference weakReference = this.f90282d;
        if (weakReference != null && (list = (List) weakReference.get()) != null) {
            return list;
        }
        int size = this.f90283e.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            n nVar = (n) this.f90283e.get(i2);
            if (nVar instanceof i) {
                arrayList.add((i) nVar);
            }
        }
        this.f90282d = new WeakReference(arrayList);
        return arrayList;
    }

    @Override // org.jsoup.nodes.n
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public i h() {
        return (i) super.h();
    }

    public final String D() {
        StringBuilder sbA = org.jsoup.internal.b.a();
        for (n nVar : this.f90283e) {
            if (nVar instanceof e) {
                sbA.append(((e) nVar).y());
            } else if (nVar instanceof d) {
                sbA.append(((d) nVar).y());
            } else if (nVar instanceof i) {
                sbA.append(((i) nVar).D());
            } else if (nVar instanceof c) {
                sbA.append(((c) nVar).y());
            }
        }
        return org.jsoup.internal.b.g(sbA);
    }

    public final void E(String str) {
        e().k(f90280h, str);
    }

    public final int F() {
        i iVar = (i) this.f90290a;
        if (iVar == null) {
            return 0;
        }
        List listB = iVar.B();
        int size = listB.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (listB.get(i2) == this) {
                return i2;
            }
        }
        return 0;
    }

    public final String G() {
        StringBuilder sbA = org.jsoup.internal.b.a();
        for (n nVar : this.f90283e) {
            if (nVar instanceof p) {
                A(sbA, (p) nVar);
            } else if ((nVar instanceof i) && ((i) nVar).f90281c.f90323a.equals("br") && !p.B(sbA)) {
                sbA.append(" ");
            }
        }
        return org.jsoup.internal.b.g(sbA).trim();
    }

    public final i I() {
        n nVar = this.f90290a;
        if (nVar == null) {
            return null;
        }
        List listB = ((i) nVar).B();
        int size = listB.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (listB.get(i3) == this) {
                i2 = i3;
                break;
            }
        }
        if (i2 > 0) {
            return (i) listB.get(i2 - 1);
        }
        return null;
    }

    @Override // org.jsoup.nodes.n
    public final b e() {
        if (!m()) {
            this.f90284f = new b();
        }
        return this.f90284f;
    }

    @Override // org.jsoup.nodes.n
    public final String f() {
        while (this != null) {
            if (this.m()) {
                b bVar = this.f90284f;
                String str = f90280h;
                if (bVar.h(str) != -1) {
                    return this.f90284f.f(str);
                }
            }
            this = (i) this.f90290a;
        }
        return "";
    }

    @Override // org.jsoup.nodes.n
    public final int g() {
        return this.f90283e.size();
    }

    @Override // org.jsoup.nodes.n
    public final n i(n nVar) {
        i iVar = (i) super.i(nVar);
        b bVar = this.f90284f;
        iVar.f90284f = bVar != null ? bVar.clone() : null;
        Element$NodeList element$NodeList = new Element$NodeList(iVar, this.f90283e.size());
        iVar.f90283e = element$NodeList;
        element$NodeList.addAll(this.f90283e);
        iVar.E(f());
        return iVar;
    }

    @Override // org.jsoup.nodes.n
    public final n j() {
        this.f90283e.clear();
        return this;
    }

    @Override // org.jsoup.nodes.n
    public final List k() {
        if (this.f90283e == f90279g) {
            this.f90283e = new Element$NodeList(this, 4);
        }
        return this.f90283e;
    }

    @Override // org.jsoup.nodes.n
    public final boolean m() {
        return this.f90284f != null;
    }

    @Override // org.jsoup.nodes.n
    public String p() {
        return this.f90281c.f90323a;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:27:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055 A[ADDED_TO_REGION, REMOVE] */
    @Override // org.jsoup.nodes.n
    public void r(Appendable appendable, int i2, f fVar) throws IOException {
        boolean z;
        i iVar;
        boolean z2 = fVar.f90273e;
        org.jsoup.parser.g gVar = this.f90281c;
        if (z2 && (gVar.f90325d || ((iVar = (i) this.f90290a) != null && iVar.f90281c.f90325d))) {
            if (!gVar.f90324c && !gVar.f90326e) {
                n nVar = this.f90290a;
                if (((i) nVar).f90281c.f90324c) {
                    n nVar2 = null;
                    if (nVar != null && this.b > 0) {
                        nVar2 = (n) nVar.k().get(this.b - 1);
                    }
                    if (nVar2 == null) {
                        if (appendable instanceof StringBuilder) {
                            n.n(appendable, i2, fVar);
                        } else {
                            n.n(appendable, i2, fVar);
                        }
                    }
                } else if (appendable instanceof StringBuilder) {
                    n.n(appendable, i2, fVar);
                } else {
                    n.n(appendable, i2, fVar);
                }
            } else if ((appendable instanceof StringBuilder) || ((StringBuilder) appendable).length() > 0) {
                n.n(appendable, i2, fVar);
            }
        }
        appendable.append('<').append(gVar.f90323a);
        b bVar = this.f90284f;
        if (bVar != null) {
            bVar.g(appendable, fVar);
        }
        if (!this.f90283e.isEmpty() || (!(z = gVar.f90326e) && !gVar.f90327f)) {
            appendable.append('>');
        } else if (fVar.f90275g == Document$OutputSettings$Syntax.html && z) {
            appendable.append('>');
        } else {
            appendable.append(" />");
        }
    }

    @Override // org.jsoup.nodes.n
    public void s(Appendable appendable, int i2, f fVar) throws IOException {
        boolean zIsEmpty = this.f90283e.isEmpty();
        org.jsoup.parser.g gVar = this.f90281c;
        if (zIsEmpty && (gVar.f90326e || gVar.f90327f)) {
            return;
        }
        if (fVar.f90273e && !this.f90283e.isEmpty() && gVar.f90325d) {
            n.n(appendable, i2, fVar);
        }
        appendable.append("</").append(gVar.f90323a).append('>');
    }

    @Override // org.jsoup.nodes.n
    public final n t() {
        return (i) this.f90290a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [org.jsoup.nodes.n] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // org.jsoup.nodes.n
    public final n x() {
        ?? r1 = this;
        while (true) {
            n nVar = r1.f90290a;
            if (nVar == null) {
                return (i) r1;
            }
            r1 = nVar;
        }
    }

    public final void z(n nVar) {
        coil3.network.g.M(nVar);
        n nVar2 = nVar.f90290a;
        if (nVar2 != null) {
            nVar2.w(nVar);
        }
        nVar.f90290a = this;
        k();
        this.f90283e.add(nVar);
        nVar.b = this.f90283e.size() - 1;
    }
}
