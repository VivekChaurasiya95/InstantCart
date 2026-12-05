package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;

/* JADX INFO: loaded from: classes6.dex */
public final class s0 extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f46490a;
    public final in.swiggy.android.dodigitalmenu.usecase.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f46491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f46492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f46493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f46494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f46495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f46496h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f46497i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f46498j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.dodigitalmenu.ui.bottomsheet.a f46499k;

    public s0(in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.dodigitalmenu.usecase.l lVar) {
        kVar.getClass();
        this.f46490a = kVar;
        this.b = lVar;
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.b("", "", "", "", null, 240));
        this.f46491c = q0VarA;
        this.f46492d = kotlinx.coroutines.flow.i.d(q0VarA);
        kotlinx.coroutines.flow.q0 q0VarA2 = kotlinx.coroutines.flow.i.a(null);
        this.f46493e = q0VarA2;
        this.f46494f = kotlinx.coroutines.flow.i.d(q0VarA2);
        this.f46495g = "";
        this.f46496h = "";
        this.f46497i = "";
        this.f46498j = "";
    }

    public final void J3() {
        kotlinx.coroutines.flow.q0 q0Var = this.f46493e;
        q0Var.getClass();
        q0Var.l(null, t0.f46501a);
    }

    public final void K3(String str) {
        in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a aVar = new in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a(this.f46496h, this.f46495g.length(), new r0(this, 1), new q0(this, 3), 12);
        kotlinx.coroutines.flow.q0 q0Var = this.f46491c;
        q0Var.getClass();
        q0Var.l(null, aVar);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new TablePinBottomSheetViewModel$validatePin$3(this, str, null), 3);
    }
}
