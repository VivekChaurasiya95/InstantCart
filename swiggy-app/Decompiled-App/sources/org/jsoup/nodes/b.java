package org.jsoup.nodes;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import org.jsoup.SerializationException;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements Iterable, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f90267d = new String[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90268a = 0;
    public String[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f90269c;

    public b() {
        String[] strArr = f90267d;
        this.b = strArr;
        this.f90269c = strArr;
    }

    public static boolean j(String str) {
        return str != null && str.length() > 1 && str.charAt(0) == '/';
    }

    public final void a(String str, String str2) {
        c(this.f90268a + 1);
        String[] strArr = this.b;
        int i2 = this.f90268a;
        strArr[i2] = str;
        this.f90269c[i2] = str2;
        this.f90268a = i2 + 1;
    }

    public final void b(b bVar) {
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i2 = bVar.f90268a;
            if (i4 >= i2) {
                break;
            }
            if (!j(bVar.b[i4])) {
                i5++;
            }
            i4++;
        }
        if (i5 == 0) {
            return;
        }
        c(this.f90268a + i2);
        while (true) {
            if (i3 < bVar.f90268a && j(bVar.b[i3])) {
                i3++;
            } else {
                if (i3 >= bVar.f90268a) {
                    return;
                }
                String str = bVar.b[i3];
                String str2 = bVar.f90269c[i3];
                coil3.network.g.M(str);
                String strTrim = str.trim();
                coil3.network.g.K(strTrim);
                i3++;
                if (str2 == null) {
                    str2 = "";
                }
                k(strTrim, str2);
            }
        }
    }

    public final void c(int i2) {
        coil3.network.g.F(i2 >= this.f90268a);
        String[] strArr = this.b;
        int length = strArr.length;
        if (length >= i2) {
            return;
        }
        int i3 = length >= 2 ? 2 * this.f90268a : 2;
        if (i2 <= i3) {
            i2 = i3;
        }
        String[] strArr2 = new String[i2];
        System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i2));
        this.b = strArr2;
        String[] strArr3 = this.f90269c;
        String[] strArr4 = new String[i2];
        System.arraycopy(strArr3, 0, strArr4, 0, Math.min(strArr3.length, i2));
        this.f90269c = strArr4;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final b clone() {
        try {
            b bVar = (b) super.clone();
            bVar.f90268a = this.f90268a;
            String[] strArr = this.b;
            int i2 = this.f90268a;
            String[] strArr2 = new String[i2];
            System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i2));
            this.b = strArr2;
            String[] strArr3 = this.f90269c;
            int i3 = this.f90268a;
            String[] strArr4 = new String[i3];
            System.arraycopy(strArr3, 0, strArr4, 0, Math.min(strArr3.length, i3));
            this.f90269c = strArr4;
            return bVar;
        } catch (CloneNotSupportedException e2) {
            kotlinx.io.a.n(e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f90268a == bVar.f90268a && Arrays.equals(this.b, bVar.b)) {
            return Arrays.equals(this.f90269c, bVar.f90269c);
        }
        return false;
    }

    public final String f(String str) {
        String str2;
        int iH = h(str);
        return (iH == -1 || (str2 = this.f90269c[iH]) == null) ? "" : str2;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    public final void g(Appendable appendable, f fVar) {
        Appendable appendable2;
        f fVar2;
        int i2 = this.f90268a;
        int i3 = 0;
        while (i3 < i2) {
            if (j(this.b[i3])) {
                appendable2 = appendable;
                fVar2 = fVar;
            } else {
                String str = this.b[i3];
                String str2 = this.f90269c[i3];
                appendable.append(SafeJsonPrimitive.NULL_CHAR).append(str);
                if (a.a(str, str2, fVar)) {
                    appendable2 = appendable;
                    fVar2 = fVar;
                } else {
                    appendable.append("=\"");
                    if (str2 == null) {
                        str2 = "";
                    }
                    appendable2 = appendable;
                    fVar2 = fVar;
                    k.b(appendable2, str2, fVar2, true, false, false);
                    appendable2.append('\"');
                }
            }
            i3++;
            appendable = appendable2;
            fVar = fVar2;
        }
    }

    public final int h(String str) {
        coil3.network.g.M(str);
        for (int i2 = 0; i2 < this.f90268a; i2++) {
            if (str.equals(this.b[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public final int hashCode() {
        return (((this.f90268a * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.f90269c);
    }

    public final int i(String str) {
        coil3.network.g.M(str);
        for (int i2 = 0; i2 < this.f90268a; i2++) {
            if (str.equalsIgnoreCase(this.b[i2])) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new org.bouncycastle.util.a(this, 1);
    }

    public final void k(String str, String str2) {
        coil3.network.g.M(str);
        int iH = h(str);
        if (iH != -1) {
            this.f90269c[iH] = str2;
        } else {
            a(str, str2);
        }
    }

    public final void l(int i2) {
        int i3 = this.f90268a;
        if (i2 >= i3) {
            com.google.gson.internal.c.t("Must be false");
            return;
        }
        int i4 = (i3 - i2) - 1;
        if (i4 > 0) {
            String[] strArr = this.b;
            int i5 = i2 + 1;
            System.arraycopy(strArr, i5, strArr, i2, i4);
            String[] strArr2 = this.f90269c;
            System.arraycopy(strArr2, i5, strArr2, i2, i4);
        }
        int i6 = this.f90268a - 1;
        this.f90268a = i6;
        this.b[i6] = null;
        this.f90269c[i6] = null;
    }

    public final String toString() {
        StringBuilder sbA = org.jsoup.internal.b.a();
        try {
            g(sbA, new g("").f90276i);
            return org.jsoup.internal.b.g(sbA);
        } catch (IOException e2) {
            throw new SerializationException(e2);
        }
    }
}
