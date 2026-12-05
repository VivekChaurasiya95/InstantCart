package androidx.compose.foundation.selection;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import androidx.compose.ui.state.ToggleableState;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f4495a;
    public final /* synthetic */ ToggleableState b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.semantics.k f4497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f4498e;

    public f(h1 h1Var, ToggleableState toggleableState, boolean z, androidx.compose.ui.semantics.k kVar, Function0 function0) {
        this.f4495a = h1Var;
        this.b = toggleableState;
        this.f4496c = z;
        this.f4497d = kVar;
        this.f4498e = function0;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        i0 i0Var = (i0) ((m) obj2);
        i0Var.j0(-1525724089);
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = androidx.camera.camera2.internal.l.e(i0Var);
        }
        androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
        q qVarThen = e1.b(lVar, this.f4495a).then(new k(this.b, lVar, null, this.f4496c, this.f4497d, this.f4498e));
        i0Var.s(false);
        return qVarThen;
    }
}
