package androidx.constraintlayout.compose;

import androidx.compose.ui.layout.p1;
import androidx.compose.ui.platform.t1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends com.bumptech.glide.d implements p1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f8928k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f8929l;

    public m(d dVar, Function1 function1) {
        function1.getClass();
        t1.a();
        this.f8928k = dVar;
        this.f8929l = function1;
    }

    @Override // androidx.compose.ui.o, androidx.compose.ui.q
    public final boolean all(Function1 function1) {
        return ((Boolean) function1.invoke(this)).booleanValue();
    }

    public final boolean equals(Object obj) {
        m mVar = obj instanceof m ? (m) obj : null;
        return Intrinsics.e(this.f8929l, mVar != null ? mVar.f8929l : null);
    }

    @Override // androidx.compose.ui.o, androidx.compose.ui.q
    public final Object foldIn(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // androidx.compose.ui.layout.p1
    public final Object h(androidx.compose.ui.unit.d dVar) {
        dVar.getClass();
        return new l(this.f8928k, this.f8929l);
    }

    public final int hashCode() {
        return this.f8929l.hashCode();
    }

    @Override // androidx.compose.ui.q
    public final androidx.compose.ui.q then(androidx.compose.ui.q qVar) {
        return super.then(qVar);
    }
}
