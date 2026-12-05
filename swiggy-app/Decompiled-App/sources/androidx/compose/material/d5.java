package androidx.compose.material;

/* JADX INFO: loaded from: classes3.dex */
public final class d5 implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r0 f5536a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.interaction.l f5537c;

    public d5(r0 r0Var, boolean z, androidx.compose.foundation.interaction.l lVar) {
        this.f5536a = r0Var;
        this.b = z;
        this.f5537c = lVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
        i0Var.j0(1423138213);
        InputPhase inputPhase = InputPhase.Focused;
        long j2 = ((androidx.compose.ui.graphics.a0) this.f5536a.b(this.b, false, this.f5537c, i0Var, 0).getValue()).f7017a;
        i0Var.s(false);
        return new androidx.compose.ui.graphics.a0(j2);
    }
}
