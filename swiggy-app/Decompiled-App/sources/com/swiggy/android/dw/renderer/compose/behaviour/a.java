package com.swiggy.android.dw.renderer.compose.behaviour;

import androidx.compose.ui.layout.c0;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f25480a;
    public final androidx.compose.ui.geometry.c b;

    public a(c0 c0Var, androidx.compose.ui.geometry.c cVar) {
        this.f25480a = c0Var;
        this.b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f25480a.equals(aVar.f25480a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f25480a.hashCode() * 31);
    }

    public final String toString() {
        return "AnchorEmitter(anchor=" + this.f25480a + ", bounds=" + this.b + ")";
    }
}
