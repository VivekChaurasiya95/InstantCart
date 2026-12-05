package io.ktor.http.cio.internals;

import androidx.camera.camera2.internal.l;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements CharSequence, Appendable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.ktor.utils.io.pool.c f86178a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char[] f86179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f86180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f86181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f86182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f86183g;

    public c() {
        io.ktor.utils.io.pool.c cVar = e.f86184a;
        cVar.getClass();
        this.f86178a = cVar;
    }

    public final char[] a(int i2) {
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            char[] cArr = this.f86179c;
            cArr.getClass();
            return (char[]) arrayList.get(i2 / cArr.length);
        }
        if (i2 >= 2048) {
            e(i2);
            throw null;
        }
        char[] cArr2 = this.f86179c;
        if (cArr2 != null) {
            return cArr2;
        }
        e(i2);
        throw null;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i2, int i3) {
        if (charSequence == null) {
            return this;
        }
        int i4 = i2;
        while (i4 < i3) {
            char[] cArrD = d();
            int length = cArrD.length;
            int i5 = this.f86182f;
            int i6 = length - i5;
            int iMin = Math.min(i3 - i4, i5);
            for (int i7 = 0; i7 < iMin; i7++) {
                cArrD[i6 + i7] = charSequence.charAt(i4 + i7);
            }
            i4 += iMin;
            this.f86182f -= iMin;
        }
        this.f86180d = null;
        this.f86183g = (i3 - i2) + this.f86183g;
        return this;
    }

    public final CharSequence b(int i2, int i3) {
        if (i2 == i3) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i3 - i2);
        for (int i4 = i2 - (i2 % Barcode.FORMAT_PDF417); i4 < i3; i4 += Barcode.FORMAT_PDF417) {
            char[] cArrA = a(i4);
            int iMin = Math.min(i3 - i4, Barcode.FORMAT_PDF417);
            for (int iMax = Math.max(0, i2 - i4); iMax < iMin; iMax++) {
                sb.append(cArrA[iMax]);
            }
        }
        return sb;
    }

    public final char c(int i2) {
        char[] cArrA = a(i2);
        char[] cArr = this.f86179c;
        cArr.getClass();
        return cArrA[i2 % cArr.length];
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i2) {
        if (i2 < 0) {
            kotlinx.io.a.q(l.i(i2, "index is negative: "));
            return (char) 0;
        }
        if (i2 < this.f86183g) {
            return c(i2);
        }
        kotlinx.io.a.q(w.o(w.r(i2, "index ", " is not in range [0, "), this.f86183g, ')'));
        return (char) 0;
    }

    public final char[] d() {
        if (this.f86182f != 0) {
            char[] cArr = this.f86179c;
            cArr.getClass();
            return cArr;
        }
        char[] cArr2 = (char[]) this.f86178a.t0();
        char[] cArr3 = this.f86179c;
        this.f86179c = cArr2;
        this.f86182f = cArr2.length;
        this.f86181e = false;
        if (cArr3 != null) {
            ArrayList arrayList = this.b;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.b = arrayList;
                arrayList.add(cArr3);
            }
            arrayList.add(cArr2);
        }
        return cArr2;
    }

    public final void e(int i2) {
        if (this.f86181e) {
            throw new IllegalStateException("Buffer is already released");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append(" is not in range [0; ");
        char[] cArr = this.f86179c;
        cArr.getClass();
        sb.append(cArr.length - this.f86182f);
        sb.append(')');
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (this.f86183g == charSequence.length()) {
                int i2 = this.f86183g;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (c(i3) != charSequence.charAt(i3)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f86180d;
        if (str != null) {
            return str.hashCode();
        }
        int i2 = this.f86183g;
        int iC = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iC = (iC * 31) + c(i3);
        }
        return iC;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f86183g;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i2, int i3) {
        if (i2 > i3) {
            in.swiggy.android.widget.dish.compose.factory.d.g("startIndex (", i2, i3, ") should be less or equal to endIndex (");
            return null;
        }
        if (i2 < 0) {
            kotlinx.io.a.q(l.i(i2, "startIndex is negative: "));
            return null;
        }
        if (i3 <= this.f86183g) {
            return new b(this, i2, i3);
        }
        kotlinx.io.a.q(w.o(w.r(i3, "endIndex (", ") is greater than length ("), this.f86183g, ')'));
        return null;
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.f86180d;
        if (str != null) {
            return str;
        }
        String string = b(0, this.f86183g).toString();
        this.f86180d = string;
        return string;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c2) {
        char[] cArrD = d();
        char[] cArr = this.f86179c;
        cArr.getClass();
        int length = cArr.length;
        int i2 = this.f86182f;
        cArrD[length - i2] = c2;
        this.f86180d = null;
        this.f86182f = i2 - 1;
        this.f86183g++;
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            return this;
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }
}
