package in.swiggy.android.compose.search.presearch;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.widget.compose.kit.b2;
import kotlinx.coroutines.channels.l;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SearchRoute f36473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e1 f36475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f36476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.channels.b f36477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.flow.b f36478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d0 f36479j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f36480k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e0 f36481l;

    public i(in.swiggy.android.commonapp.search.compose.presearch.e eVar, in.swiggy.android.commonapp.search.compose.presearch.d dVar, in.swiggy.android.commonapp.search.compose.presearch.c cVar, in.swiggy.android.commonapp.search.compose.location.a aVar, b2 b2Var) {
        eVar.getClass();
        dVar.getClass();
        b2Var.getClass();
        this.f36476g = kotlinx.coroutines.flow.i.a(in.swiggy.android.compose.search.core.d.f36086a);
        kotlinx.coroutines.channels.b bVarA = l.a(-2, 6, null);
        this.f36477h = bVarA;
        this.f36478i = kotlinx.coroutines.flow.i.r(bVarA);
        this.f36479j = b2Var.b;
        g gVar = new g(ViewModelKt.getViewModelScope(this), eVar, dVar, cVar, new in.swiggy.android.commonsui.ui.arch.c(this, 9), new in.swiggy.android.compose.cartcrouton.f(this, 7));
        this.f36480k = gVar;
        this.f36481l = gVar.z;
        if (aVar != null) {
            n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchPreSearchViewModel$1$1(aVar, this, null), 3);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.f36474e = true;
        this.f36480k.l();
        this.f36477h.f(null);
        super.onCleared();
    }
}
