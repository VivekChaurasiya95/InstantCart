package in.swiggy.address.v5.ui.errorDialog;

import in.swiggy.address.v5.ui.errorDialog.data.f;
import in.swiggy.address.v5.ui.errorDialog.data.g;
import in.swiggy.address.v5.ui.errorDialog.data.j;
import in.swiggy.koordinates.core.e;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f29032a;
    public final q0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f29033c;

    public c(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f29032a = aVar;
        q0 q0VarA = i.a(j.f29046a);
        this.b = q0VarA;
        this.f29033c = i.d(q0VarA);
    }

    public final void a() {
        q0 q0Var = this.b;
        q0Var.getClass();
        q0Var.l(null, j.f29046a);
    }

    public final void b(e eVar, boolean z) {
        in.swiggy.address.v5.ui.errorDialog.data.i iVar = new in.swiggy.address.v5.ui.errorDialog.data.i("Oops, we are unable to identify current location", "Search Manually", "Retry", true, g.f29040a, new f(eVar, z));
        q0 q0Var = this.b;
        q0Var.getClass();
        q0Var.l(null, iVar);
    }
}
