package in.swiggy.android.compose.search.state;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.result.overlays.n;
import java.util.List;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.l0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q0 f37508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.channels.b f37509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.flow.b f37510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e0 f37511g;

    public h(p0 p0Var, p0 p0Var2, p0 p0Var3, p0 p0Var4) {
        p0Var.getClass();
        p0Var2.getClass();
        p0Var3.getClass();
        p0Var4.getClass();
        q0 q0VarA = kotlinx.coroutines.flow.i.a(null);
        this.f37508d = q0VarA;
        kotlinx.coroutines.channels.b bVarA = kotlinx.coroutines.channels.l.a(-2, 6, null);
        this.f37509e = bVarA;
        this.f37510f = kotlinx.coroutines.flow.i.r(bVarA);
        this.f37511g = kotlinx.coroutines.flow.i.u(kotlinx.coroutines.flow.m.b(p0Var, p0Var2, p0Var3, p0Var4, q0VarA, new SearchBarStateHolder$state$1(null)), ViewModelKt.getViewModelScope(this), l0.f88055a, com.bumptech.glide.f.K((f1) p0Var.getValue(), (List) p0Var2.getValue(), (n) p0Var3.getValue(), (in.swiggy.android.compose.search.result.veg.f) p0Var4.getValue(), null, false, null, true));
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, CoroutineStart.UNDISPATCHED, new SearchBarStateHolder$1(p0Var, this, null), 1);
    }
}
