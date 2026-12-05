package com.google.common.base;

import androidx.camera.camera2.internal.u1;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f22924a;
    public final /* synthetic */ u1 b;

    public p(u1 u1Var, String str) {
        this.b = u1Var;
        this.f22924a = str;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        u1 u1Var = this.b;
        return new o((com.google.android.material.snackbar.e) u1Var.f1239d, u1Var, this.f22924a);
    }

    public final String toString() {
        k kVar = new k(", ", 0);
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        kVar.a(sb, iterator());
        sb.append(']');
        return sb.toString();
    }
}
