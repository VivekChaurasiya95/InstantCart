package androidx.compose.ui.semantics;

import androidx.collection.l0;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.state.ToggleableState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f8252a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.collection.p f8253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l0 f8254d = new l0(2);

    public v(f0 f0Var, g gVar, androidx.collection.b0 b0Var) {
        this.f8252a = f0Var;
        this.b = gVar;
        this.f8253c = b0Var;
    }

    public final t a() {
        return new t(this.b, false, this.f8252a, new n());
    }

    public final void b(f0 f0Var, n nVar) {
        androidx.compose.ui.text.h hVar;
        androidx.compose.ui.text.h hVar2;
        l0 l0Var = this.f8254d;
        Object[] objArr = l0Var.f2162a;
        int i2 = l0Var.b;
        for (int i3 = 0; i3 < i2; i3++) {
            androidx.compose.ui.autofill.c cVar = (androidx.compose.ui.autofill.c) ((p) objArr[i3]);
            androidx.compose.ui.autofill.t tVar = cVar.f6861a;
            androidx.compose.ui.platform.u uVar = cVar.f6862c;
            n nVarX = f0Var.x();
            int i4 = f0Var.b;
            String str = (nVar == null || (hVar2 = (androidx.compose.ui.text.h) o.e(nVar, w.F)) == null) ? null : hVar2.b;
            String str2 = (nVarX == null || (hVar = (androidx.compose.ui.text.h) o.e(nVarX, w.F)) == null) ? null : hVar.b;
            if (str != str2) {
                if (str == null) {
                    tVar.h(uVar, i4, true);
                } else if (str2 == null) {
                    tVar.h(uVar, i4, false);
                } else if (Intrinsics.e((androidx.compose.ui.autofill.e) o.e(nVarX, w.s), androidx.compose.ui.autofill.o.f6873a)) {
                    tVar.e(uVar, i4, androidx.compose.ui.autofill.i.b(str2));
                }
            }
            ToggleableState toggleableState = nVar != null ? (ToggleableState) o.e(nVar, w.K) : null;
            ToggleableState toggleableState2 = nVarX != null ? (ToggleableState) o.e(nVarX, w.K) : null;
            if (toggleableState != toggleableState2) {
                if (toggleableState == null) {
                    tVar.h(uVar, i4, true);
                } else if (toggleableState2 == null) {
                    tVar.h(uVar, i4, false);
                } else if (Intrinsics.e((androidx.compose.ui.autofill.e) o.e(nVarX, w.s), androidx.compose.ui.autofill.o.b)) {
                    int i5 = androidx.compose.ui.autofill.b.f6860a[toggleableState2.ordinal()];
                    Boolean bool = i5 != 1 ? i5 != 2 ? null : Boolean.FALSE : Boolean.TRUE;
                    if (bool != null) {
                        tVar.e(uVar, i4, androidx.compose.ui.autofill.i.c(bool.booleanValue()));
                    }
                }
            }
            androidx.compose.ui.autofill.r rVar = nVar != null ? (androidx.compose.ui.autofill.r) o.e(nVar, w.t) : null;
            androidx.compose.ui.autofill.r rVar2 = nVarX != null ? (androidx.compose.ui.autofill.r) o.e(nVarX, w.t) : null;
            if (!Intrinsics.e(rVar, rVar2)) {
                if (rVar == null) {
                    tVar.h(uVar, i4, true);
                } else if (rVar2 == null) {
                    tVar.h(uVar, i4, false);
                } else {
                    tVar.e(uVar, i4, ((androidx.compose.ui.autofill.g) rVar2).f6870a);
                }
            }
            boolean z = nVar != null && nVar.f8241a.b(w.r);
            boolean z2 = nVarX != null && nVarX.f8241a.b(w.r);
            if (z != z2) {
                androidx.collection.c0 c0Var = cVar.f6867h;
                if (z2) {
                    c0Var.a(i4);
                } else {
                    c0Var.g(i4);
                }
            }
        }
    }
}
