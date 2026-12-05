package com.caverock.androidsvg;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f15770a;

    @Override // com.caverock.androidsvg.d
    public final boolean a(x0 x0Var) {
        Iterator it = this.f15770a.iterator();
        while (it.hasNext()) {
            if (m.g((k) it.next(), x0Var)) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        return androidx.appcompat.widget.a1.m(new StringBuilder("not("), this.f15770a, ")");
    }
}
