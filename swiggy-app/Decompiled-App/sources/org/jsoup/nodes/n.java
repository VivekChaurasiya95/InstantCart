package org.jsoup.nodes;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import org.jsoup.parser.ParseErrorList;

/* JADX INFO: loaded from: classes8.dex */
public abstract class n implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f90290a;
    public int b;

    public static void n(Appendable appendable, int i2, f fVar) {
        String strValueOf;
        Appendable appendableAppend = appendable.append('\n');
        int i3 = i2 * fVar.f90274f;
        if (i3 < 0) {
            String[] strArr = org.jsoup.internal.b.f90262a;
            com.google.gson.internal.c.t("width must be > 0");
            return;
        }
        String[] strArr2 = org.jsoup.internal.b.f90262a;
        if (i3 < 21) {
            strValueOf = strArr2[i3];
        } else {
            char[] cArr = new char[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                cArr[i4] = SafeJsonPrimitive.NULL_CHAR;
            }
            strValueOf = String.valueOf(cArr);
        }
        appendableAppend.append(strValueOf);
    }

    public String a(String str) {
        coil3.network.g.K(str);
        if (!l(str)) {
            return "";
        }
        String strF = f();
        String strC = c(str);
        String[] strArr = org.jsoup.internal.b.f90262a;
        try {
            try {
                return org.jsoup.internal.b.h(new URL(strF), strC).toExternalForm();
            } catch (MalformedURLException unused) {
                return new URL(strC).toExternalForm();
            }
        } catch (MalformedURLException unused2) {
            return "";
        }
    }

    public final void b(int i2, n... nVarArr) {
        coil3.network.g.M(nVarArr);
        if (nVarArr.length == 0) {
            return;
        }
        List listK = k();
        n nVarT = nVarArr[0].t();
        if (nVarT == null || nVarT.g() != nVarArr.length) {
            for (n nVar : nVarArr) {
                if (nVar == null) {
                    com.google.gson.internal.c.t("Array must not contain any null objects");
                    return;
                }
            }
            for (n nVar2 : nVarArr) {
                nVar2.getClass();
                n nVar3 = nVar2.f90290a;
                if (nVar3 != null) {
                    nVar3.w(nVar2);
                }
                nVar2.f90290a = this;
            }
            listK.addAll(i2, Arrays.asList(nVarArr));
            u(i2);
            return;
        }
        List listUnmodifiableList = Collections.unmodifiableList(nVarT.k());
        int length = nVarArr.length;
        while (true) {
            int i3 = length - 1;
            if (length <= 0 || nVarArr[i3] != listUnmodifiableList.get(i3)) {
                break;
            } else {
                length = i3;
            }
        }
        nVarT.j();
        listK.addAll(i2, Arrays.asList(nVarArr));
        int length2 = nVarArr.length;
        while (true) {
            int i4 = length2 - 1;
            if (length2 <= 0) {
                u(i2);
                return;
            } else {
                nVarArr[i4].f90290a = this;
                length2 = i4;
            }
        }
    }

    public String c(String str) {
        String str2;
        coil3.network.g.M(str);
        if (m()) {
            b bVarE = e();
            int i2 = bVarE.i(str);
            if (i2 == -1 || (str2 = bVarE.f90269c[i2]) == null) {
                str2 = "";
            }
            if (str2.length() > 0) {
                return str2;
            }
            if (str.startsWith("abs:")) {
                return a(str.substring(4));
            }
        }
        return "";
    }

    public void d(String str, String str2) {
        n nVarX = x();
        g gVar = nVarX instanceof g ? (g) nVarX : null;
        if (gVar == null || gVar.f90277j == null) {
            new org.jsoup.parser.n();
            new org.jsoup.parser.m();
            new ParseErrorList(0);
        }
        String strA = org.jsoup.internal.a.a(str.trim());
        b bVarE = e();
        int i2 = bVarE.i(strA);
        if (i2 == -1) {
            bVarE.a(strA, str2);
            return;
        }
        bVarE.f90269c[i2] = str2;
        if (bVarE.b[i2].equals(strA)) {
            return;
        }
        bVarE.b[i2] = strA;
    }

    public abstract b e();

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public abstract String f();

    public abstract int g();

    @Override // 
    public n h() {
        n nVarI = i(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(nVarI);
        while (!linkedList.isEmpty()) {
            n nVar = (n) linkedList.remove();
            int iG = nVar.g();
            for (int i2 = 0; i2 < iG; i2++) {
                List listK = nVar.k();
                n nVarI2 = ((n) listK.get(i2)).i(nVar);
                listK.set(i2, nVarI2);
                linkedList.add(nVarI2);
            }
        }
        return nVarI;
    }

    public n i(n nVar) {
        try {
            n nVar2 = (n) super.clone();
            nVar2.f90290a = nVar;
            nVar2.b = nVar == null ? 0 : this.b;
            return nVar2;
        } catch (CloneNotSupportedException e2) {
            kotlinx.io.a.n(e2);
            return null;
        }
    }

    public abstract n j();

    public abstract List k();

    public boolean l(String str) {
        coil3.network.g.M(str);
        if (str.startsWith("abs:")) {
            String strSubstring = str.substring(4);
            if (e().i(strSubstring) != -1 && !a(strSubstring).equals("")) {
                return true;
            }
        }
        return e().i(str) != -1;
    }

    public abstract boolean m();

    public final n o() {
        n nVar = this.f90290a;
        if (nVar == null) {
            return null;
        }
        List listK = nVar.k();
        int i2 = this.b + 1;
        if (listK.size() > i2) {
            return (n) listK.get(i2);
        }
        return null;
    }

    public abstract String p();

    public String q() {
        StringBuilder sbA = org.jsoup.internal.b.a();
        n nVarX = x();
        g gVar = nVarX instanceof g ? (g) nVarX : null;
        if (gVar == null) {
            gVar = new g("");
        }
        f fVar = gVar.f90276i;
        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
        bVar.f23455a = sbA;
        bVar.b = fVar;
        CharsetEncoder charsetEncoderNewEncoder = fVar.b.newEncoder();
        fVar.f90271c.set(charsetEncoderNewEncoder);
        fVar.f90272d = Entities$CoreCharset.byName(charsetEncoderNewEncoder.charset().name());
        coil3.svg.internal.a.Y(bVar, this);
        return org.jsoup.internal.b.g(sbA);
    }

    public abstract void r(Appendable appendable, int i2, f fVar);

    public abstract void s(Appendable appendable, int i2, f fVar);

    public n t() {
        return this.f90290a;
    }

    public String toString() {
        return q();
    }

    public final void u(int i2) {
        List listK = k();
        while (i2 < listK.size()) {
            ((n) listK.get(i2)).b = i2;
            i2++;
        }
    }

    public final void v() {
        coil3.network.g.M(this.f90290a);
        this.f90290a.w(this);
    }

    public void w(n nVar) {
        coil3.network.g.F(nVar.f90290a == this);
        int i2 = nVar.b;
        k().remove(i2);
        u(i2);
        nVar.f90290a = null;
    }

    public n x() {
        while (true) {
            n nVar = this.f90290a;
            if (nVar == null) {
                return this;
            }
            this = nVar;
        }
    }
}
