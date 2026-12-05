package androidx.constraintlayout.compose;

import androidx.compose.ui.layout.h0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f8926a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8927c;

    public l(d dVar, Function1 function1) {
        dVar.getClass();
        function1.getClass();
        this.f8926a = dVar;
        this.b = function1;
        this.f8927c = dVar.f8912a;
    }

    @Override // androidx.compose.ui.layout.h0
    public final Object a0() {
        return this.f8927c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f8926a.f8912a.equals(lVar.f8926a.f8912a) && Intrinsics.e(this.b, lVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f8926a.f8912a.hashCode() * 31);
    }
}
