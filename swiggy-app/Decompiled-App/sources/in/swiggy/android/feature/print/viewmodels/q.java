package in.swiggy.android.feature.print.viewmodels;

import androidx.lifecycle.ViewModelKt;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements in.swiggy.android.feature.print.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f49829a;

    public q(r rVar) {
        this.f49829a = rVar;
    }

    @Override // in.swiggy.android.feature.print.interfaces.a
    public final void i1(in.swiggy.android.feature.print.model.k kVar) {
        kVar.getClass();
        this.f49829a.f49832f.i1(kVar);
    }

    @Override // in.swiggy.android.feature.print.interfaces.a
    public final void onError() {
        this.f49829a.f49832f.onError();
    }

    @Override // in.swiggy.android.feature.print.interfaces.a
    public final void x1(String str, in.swiggy.android.feature.print.model.i iVar) {
        str.getClass();
        iVar.getClass();
        r rVar = this.f49829a;
        rVar.f49832f.x1(str, iVar);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(rVar), null, null, new PrintConfigurationControllersViewModel$setUpData$1$1$1$onPreviewConfigUpdated$1(rVar, null), 3);
    }
}
