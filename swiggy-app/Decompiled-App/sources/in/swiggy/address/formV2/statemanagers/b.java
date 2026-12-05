package in.swiggy.address.formV2.statemanagers;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.s;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f27911a;
    public final s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f27912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q0 f27913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f27914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u1 f27915f;

    public b(p0 p0Var, s sVar) {
        this.f27911a = p0Var;
        this.b = sVar;
        q0 q0VarA = kotlinx.coroutines.flow.i.a("");
        this.f27912c = q0VarA;
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a("");
        this.f27913d = q0VarA2;
        this.f27914e = new a(kotlinx.coroutines.flow.i.d(q0VarA), kotlinx.coroutines.flow.i.d(q0VarA2));
    }

    public final void J3() {
        u1 u1Var = this.f27915f;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f27915f = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), this.b.getDefault(), null, new AddressToolbarStateManager$initialize$1(this, null), 2);
    }
}
