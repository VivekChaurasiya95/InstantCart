package com.caverock.androidsvg;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f15776a;
    public final String b;

    public i(boolean z, String str) {
        this.f15776a = z;
        this.b = str;
    }

    @Override // com.caverock.androidsvg.d
    public final boolean a(x0 x0Var) {
        int i2;
        boolean z = this.f15776a;
        String strO = this.b;
        if (z && strO == null) {
            strO = x0Var.o();
        }
        v0 v0Var = x0Var.b;
        if (v0Var != null) {
            Iterator it = v0Var.d().iterator();
            i2 = 0;
            while (it.hasNext()) {
                x0 x0Var2 = (x0) ((z0) it.next());
                if (strO == null || x0Var2.o().equals(strO)) {
                    i2++;
                }
            }
        } else {
            i2 = 1;
        }
        return i2 == 1;
    }

    public final String toString() {
        return this.f15776a ? defpackage.w.D("only-of-type <", this.b, ">") : "only-child";
    }
}
