package com.caverock.androidsvg;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class h2 implements k0 {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Serializable f15774c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15773a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f15775d = new o();

    public h2(String str) {
        this.b = 0;
        String strTrim = str.trim();
        this.f15774c = strTrim;
        this.b = strTrim.length();
    }

    public static boolean o(int i2) {
        return i2 == 32 || i2 == 10 || i2 == 13 || i2 == 9;
    }

    @Override // com.caverock.androidsvg.k0
    public void a(float f2, float f3, float f4, float f5) {
        f((byte) 3);
        l(4);
        float[] fArr = (float[]) this.f15775d;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        fArr[i2] = f2;
        int i4 = i2 + 2;
        this.b = i4;
        fArr[i3] = f3;
        int i5 = i2 + 3;
        this.b = i5;
        fArr[i4] = f4;
        this.b = i2 + 4;
        fArr[i5] = f5;
    }

    @Override // com.caverock.androidsvg.k0
    public void b(float f2, float f3) {
        f((byte) 0);
        l(2);
        float[] fArr = (float[]) this.f15775d;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        fArr[i2] = f2;
        this.b = i2 + 2;
        fArr[i3] = f3;
    }

    @Override // com.caverock.androidsvg.k0
    public void c(float f2, float f3, float f4, float f5, float f6, float f7) {
        f((byte) 2);
        l(6);
        float[] fArr = (float[]) this.f15775d;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        fArr[i2] = f2;
        int i4 = i2 + 2;
        this.b = i4;
        fArr[i3] = f3;
        int i5 = i2 + 3;
        this.b = i5;
        fArr[i4] = f4;
        int i6 = i2 + 4;
        this.b = i6;
        fArr[i5] = f5;
        int i7 = i2 + 5;
        this.b = i7;
        fArr[i6] = f6;
        this.b = i2 + 6;
        fArr[i7] = f7;
    }

    @Override // com.caverock.androidsvg.k0
    public void close() {
        f((byte) 8);
    }

    @Override // com.caverock.androidsvg.k0
    public void d(float f2, float f3, float f4, boolean z, boolean z2, float f5, float f6) {
        f((byte) ((z ? 2 : 0) | 4 | (z2 ? 1 : 0)));
        l(5);
        float[] fArr = (float[]) this.f15775d;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        fArr[i2] = f2;
        int i4 = i2 + 2;
        this.b = i4;
        fArr[i3] = f3;
        int i5 = i2 + 3;
        this.b = i5;
        fArr[i4] = f4;
        int i6 = i2 + 4;
        this.b = i6;
        fArr[i5] = f5;
        this.b = i2 + 5;
        fArr[i6] = f6;
    }

    @Override // com.caverock.androidsvg.k0
    public void e(float f2, float f3) {
        f((byte) 1);
        l(2);
        float[] fArr = (float[]) this.f15775d;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        fArr[i2] = f2;
        this.b = i2 + 2;
        fArr[i3] = f3;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [byte[], java.io.Serializable, java.lang.Object] */
    public void f(byte b) {
        int i2 = this.f15773a;
        byte[] bArr = (byte[]) this.f15774c;
        if (i2 == bArr.length) {
            ?? r0 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, r0, 0, bArr.length);
            this.f15774c = r0;
        }
        byte[] bArr2 = (byte[]) this.f15774c;
        int i3 = this.f15773a;
        this.f15773a = i3 + 1;
        bArr2[i3] = b;
    }

    public int g() {
        int i2 = this.f15773a;
        int i3 = this.b;
        if (i2 == i3) {
            return -1;
        }
        int i4 = i2 + 1;
        this.f15773a = i4;
        if (i4 < i3) {
            return ((String) this.f15774c).charAt(i4);
        }
        return -1;
    }

    public Boolean h(Object obj) {
        if (obj == null) {
            return null;
        }
        x();
        int i2 = this.f15773a;
        if (i2 == this.b) {
            return null;
        }
        char cCharAt = ((String) this.f15774c).charAt(i2);
        if (cCharAt != '0' && cCharAt != '1') {
            return null;
        }
        this.f15773a++;
        return Boolean.valueOf(cCharAt == '1');
    }

    public float i(float f2) {
        if (Float.isNaN(f2)) {
            return Float.NaN;
        }
        x();
        return q();
    }

    public boolean j(char c2) {
        int i2 = this.f15773a;
        boolean z = i2 < this.b && ((String) this.f15774c).charAt(i2) == c2;
        if (z) {
            this.f15773a++;
        }
        return z;
    }

    public boolean k(String str) {
        int length = str.length();
        int i2 = this.f15773a;
        boolean z = i2 <= this.b - length && ((String) this.f15774c).substring(i2, i2 + length).equals(str);
        if (z) {
            this.f15773a += length;
        }
        return z;
    }

    public void l(int i2) {
        float[] fArr = (float[]) this.f15775d;
        if (fArr.length < this.b + i2) {
            float[] fArr2 = new float[fArr.length * 2];
            System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            this.f15775d = fArr2;
        }
    }

    public boolean m() {
        return this.f15773a == this.b;
    }

    public void n(k0 k0Var) {
        int i2 = 0;
        for (int i3 = 0; i3 < this.f15773a; i3++) {
            byte b = ((byte[]) this.f15774c)[i3];
            if (b == 0) {
                float[] fArr = (float[]) this.f15775d;
                int i4 = i2 + 1;
                float f2 = fArr[i2];
                i2 += 2;
                k0Var.b(f2, fArr[i4]);
            } else if (b == 1) {
                float[] fArr2 = (float[]) this.f15775d;
                int i5 = i2 + 1;
                float f3 = fArr2[i2];
                i2 += 2;
                k0Var.e(f3, fArr2[i5]);
            } else if (b == 2) {
                float[] fArr3 = (float[]) this.f15775d;
                k0Var.c(fArr3[i2], fArr3[i2 + 1], fArr3[i2 + 2], fArr3[i2 + 3], fArr3[i2 + 4], fArr3[i2 + 5]);
                i2 += 6;
            } else if (b == 3) {
                float[] fArr4 = (float[]) this.f15775d;
                float f4 = fArr4[i2];
                float f5 = fArr4[i2 + 1];
                int i6 = i2 + 3;
                float f6 = fArr4[i2 + 2];
                i2 += 4;
                k0Var.a(f4, f5, f6, fArr4[i6]);
            } else if (b != 8) {
                boolean z = (b & 2) != 0;
                boolean z2 = (b & 1) != 0;
                float[] fArr5 = (float[]) this.f15775d;
                k0Var.d(fArr5[i2], fArr5[i2 + 1], fArr5[i2 + 2], z, z2, fArr5[i2 + 3], fArr5[i2 + 4]);
                i2 += 5;
            } else {
                k0Var.close();
            }
        }
    }

    public Integer p() {
        int i2 = this.f15773a;
        if (i2 == this.b) {
            return null;
        }
        String str = (String) this.f15774c;
        this.f15773a = i2 + 1;
        return Integer.valueOf(str.charAt(i2));
    }

    public float q() {
        o oVar = (o) this.f15775d;
        float fA = oVar.a(this.f15773a, this.b, (String) this.f15774c);
        if (!Float.isNaN(fA)) {
            this.f15773a = oVar.f15798a;
        }
        return fA;
    }

    public d0 r() {
        float fQ = q();
        if (Float.isNaN(fQ)) {
            return null;
        }
        SVG$Unit sVG$UnitV = v();
        return sVG$UnitV == null ? new d0(fQ, SVG$Unit.px) : new d0(fQ, sVG$UnitV);
    }

    public String s() {
        String str = (String) this.f15774c;
        if (m()) {
            return null;
        }
        int i2 = this.f15773a;
        char cCharAt = str.charAt(i2);
        if (cCharAt != '\'' && cCharAt != '\"') {
            return null;
        }
        int iG = g();
        while (iG != -1 && iG != cCharAt) {
            iG = g();
        }
        if (iG == -1) {
            this.f15773a = i2;
            return null;
        }
        int i3 = this.f15773a;
        this.f15773a = i3 + 1;
        return str.substring(i2 + 1, i3);
    }

    public String t() {
        return u(SafeJsonPrimitive.NULL_CHAR, false);
    }

    public String u(char c2, boolean z) {
        String str = (String) this.f15774c;
        if (m()) {
            return null;
        }
        char cCharAt = str.charAt(this.f15773a);
        if ((!z && o(cCharAt)) || cCharAt == c2) {
            return null;
        }
        int i2 = this.f15773a;
        int iG = g();
        while (iG != -1 && iG != c2 && (z || !o(iG))) {
            iG = g();
        }
        return str.substring(i2, this.f15773a);
    }

    public SVG$Unit v() {
        String str = (String) this.f15774c;
        if (m()) {
            return null;
        }
        char cCharAt = str.charAt(this.f15773a);
        int i2 = this.f15773a;
        if (cCharAt == '%') {
            this.f15773a = i2 + 1;
            return SVG$Unit.percent;
        }
        if (i2 > this.b - 2) {
            return null;
        }
        try {
            SVG$Unit sVG$UnitValueOf = SVG$Unit.valueOf(str.substring(i2, i2 + 2).toLowerCase(Locale.US));
            this.f15773a += 2;
            return sVG$UnitValueOf;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public float w() {
        x();
        o oVar = (o) this.f15775d;
        float fA = oVar.a(this.f15773a, this.b, (String) this.f15774c);
        if (!Float.isNaN(fA)) {
            this.f15773a = oVar.f15798a;
        }
        return fA;
    }

    public boolean x() {
        y();
        int i2 = this.f15773a;
        if (i2 == this.b || ((String) this.f15774c).charAt(i2) != ',') {
            return false;
        }
        this.f15773a++;
        y();
        return true;
    }

    public void y() {
        while (true) {
            int i2 = this.f15773a;
            if (i2 >= this.b || !o(((String) this.f15774c).charAt(i2))) {
                return;
            } else {
                this.f15773a++;
            }
        }
    }
}
