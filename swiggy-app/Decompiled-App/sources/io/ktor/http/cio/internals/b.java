package io.ktor.http.cio.internals;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86175a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f86176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f86177d;

    public b(c cVar, int i2, int i3) {
        this.f86177d = cVar;
        this.f86175a = i2;
        this.b = i3;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i2) {
        int i3 = this.f86175a + i2;
        if (i2 < 0) {
            kotlinx.io.a.q(l.i(i2, "index is negative: "));
            return (char) 0;
        }
        if (i3 < this.b) {
            return this.f86177d.c(i3);
        }
        StringBuilder sbR = w.r(i2, "index (", ") should be less than length (");
        sbR.append(length());
        sbR.append(')');
        throw new IllegalArgumentException(sbR.toString().toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (charSequence.length() == length()) {
                int length = length();
                for (int i2 = 0; i2 < length; i2++) {
                    if (this.f86177d.c(this.f86175a + i2) != charSequence.charAt(i2)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f86176c;
        if (str != null) {
            return str.hashCode();
        }
        int iC = 0;
        for (int i2 = this.f86175a; i2 < this.b; i2++) {
            iC = (iC * 31) + this.f86177d.c(i2);
        }
        return iC;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.b - this.f86175a;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i2, int i3) {
        if (i2 < 0) {
            kotlinx.io.a.q(l.i(i2, "start is negative: "));
            return null;
        }
        if (i2 > i3) {
            in.swiggy.android.widget.dish.compose.factory.d.g("start (", i2, i3, ") should be less or equal to end (");
            return null;
        }
        int i4 = this.b;
        int i5 = this.f86175a;
        if (i3 > i4 - i5) {
            com.google.gson.internal.c.g(length(), 41, "end should be less than length (");
            return null;
        }
        if (i2 == i3) {
            return "";
        }
        return new b(this.f86177d, i2 + i5, i5 + i3);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.f86176c;
        if (str != null) {
            return str;
        }
        String string = this.f86177d.b(this.f86175a, this.b).toString();
        this.f86176c = string;
        return string;
    }
}
