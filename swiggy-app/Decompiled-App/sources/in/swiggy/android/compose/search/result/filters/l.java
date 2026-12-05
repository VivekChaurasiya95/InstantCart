package in.swiggy.android.compose.search.result.filters;

import androidx.compose.runtime.h1;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.j1;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f2 f36775a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f36776c;

    public l(f2 f2Var, h1 h1Var, h1 h1Var2) {
        this.f36775a = f2Var;
        this.b = h1Var;
        this.f36776c = h1Var2;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        f2 f2Var;
        this.b.setValue(Boolean.FALSE);
        if (!((Boolean) this.f36776c.getValue()).booleanValue() || (f2Var = this.f36775a) == null) {
            return;
        }
        ((j1) f2Var).a();
    }
}
