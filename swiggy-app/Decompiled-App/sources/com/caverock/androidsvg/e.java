package com.caverock.androidsvg;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15763a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f15765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15766e;

    public e(String str, int i2, int i3, boolean z, boolean z2) {
        this.f15763a = i2;
        this.b = i3;
        this.f15764c = z;
        this.f15765d = z2;
        this.f15766e = str;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0065 A[RETURN] */
    @Override // com.caverock.androidsvg.d
    public final boolean a(x0 x0Var) {
        int i2;
        int i3;
        boolean z = this.f15765d;
        String strO = this.f15766e;
        if (z && strO == null) {
            strO = x0Var.o();
        }
        v0 v0Var = x0Var.b;
        if (v0Var != null) {
            Iterator it = v0Var.d().iterator();
            i2 = 0;
            i3 = 0;
            while (it.hasNext()) {
                x0 x0Var2 = (x0) ((z0) it.next());
                if (x0Var2 == x0Var) {
                    i2 = i3;
                }
                if (strO == null || x0Var2.o().equals(strO)) {
                    i3++;
                }
            }
        } else {
            i2 = 0;
            i3 = 1;
        }
        int i4 = this.f15764c ? i2 + 1 : i3 - i2;
        int i5 = this.b;
        int i6 = this.f15763a;
        if (i6 == 0) {
            if (i4 == i5) {
                return true;
            }
            return false;
        }
        int i7 = i4 - i5;
        if (i7 % i6 == 0 && (Integer.signum(i7) == 0 || Integer.signum(i7) == Integer.signum(i6))) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String str = this.f15764c ? "" : "last-";
        int i2 = this.b;
        boolean z = this.f15765d;
        int i3 = this.f15763a;
        return z ? String.format("nth-%schild(%dn%+d of type <%s>)", str, Integer.valueOf(i3), Integer.valueOf(i2), this.f15766e) : String.format("nth-%schild(%dn%+d)", str, Integer.valueOf(i3), Integer.valueOf(i2));
    }
}
