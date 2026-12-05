package androidx.compose.foundation;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f3035a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f3036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.semantics.k f3037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f3038e;

    public f0(h1 h1Var, boolean z, String str, androidx.compose.ui.semantics.k kVar, Function0 function0) {
        this.f3035a = h1Var;
        this.b = z;
        this.f3036c = str;
        this.f3037d = kVar;
        this.f3038e = function0;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
        i0Var.j0(-1525724089);
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = androidx.camera.camera2.internal.l.e(i0Var);
        }
        androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
        androidx.compose.ui.q qVarThen = e1.b(lVar, this.f3035a).then(new d0(lVar, null, false, this.b, this.f3036c, this.f3037d, this.f3038e));
        i0Var.s(false);
        return qVarThen;
    }
}
