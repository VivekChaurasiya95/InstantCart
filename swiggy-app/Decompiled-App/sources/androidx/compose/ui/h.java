package androidx.compose.ui;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h implements q {
    public final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f7449c;

    public h(q qVar, q qVar2) {
        this.b = qVar;
        this.f7449c = qVar2;
    }

    @Override // androidx.compose.ui.q
    public final boolean all(Function1 function1) {
        return this.b.all(function1) && this.f7449c.all(function1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.b.equals(hVar.b) && Intrinsics.e(this.f7449c, hVar.f7449c);
    }

    @Override // androidx.compose.ui.q
    public final Object foldIn(Object obj, Function2 function2) {
        return this.f7449c.foldIn(this.b.foldIn(obj, function2), function2);
    }

    public final int hashCode() {
        return (this.f7449c.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("["), (String) foldIn("", CombinedModifier$toString$1.b), ']');
    }
}
