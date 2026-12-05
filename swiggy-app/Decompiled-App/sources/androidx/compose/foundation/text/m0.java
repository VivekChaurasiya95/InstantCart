package androidx.compose.foundation.text;

import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f4916a;
    public final /* synthetic */ androidx.compose.ui.text.input.z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.text.selection.p0 f4917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.input.j f4918d;

    public m0(i1 i1Var, androidx.compose.ui.text.input.z zVar, androidx.compose.foundation.text.selection.p0 p0Var, androidx.compose.ui.text.input.j jVar) {
        this.f4916a = i1Var;
        this.b = zVar;
        this.f4917c = p0Var;
        this.f4918d = jVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        i1 i1Var = this.f4916a;
        if (zBooleanValue && i1Var.b()) {
            androidx.compose.foundation.text.selection.p0 p0Var = this.f4917c;
            t0.p(this.b, i1Var, p0Var.o(), this.f4918d, p0Var.b);
        } else {
            t0.n(i1Var);
        }
        return Unit.f87273a;
    }
}
