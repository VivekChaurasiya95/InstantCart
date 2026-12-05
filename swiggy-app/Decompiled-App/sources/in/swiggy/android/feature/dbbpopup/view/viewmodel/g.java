package in.swiggy.android.feature.dbbpopup.view.viewmodel;

import in.swiggy.android.feature.explicitSignals.views.FtuePopupDialog;

/* JADX INFO: loaded from: classes.dex */
public final class g implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48460a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f48461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f48462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f48463e;

    public /* synthetic */ g(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, int i2) {
        this.f48460a = i2;
        this.b = eVar;
        this.f48461c = eVar2;
        this.f48462d = eVar3;
        this.f48463e = eVar4;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f48460a;
        dagger.internal.e eVar = this.f48463e;
        dagger.internal.e eVar2 = this.f48462d;
        dagger.internal.e eVar3 = this.f48461c;
        dagger.internal.e eVar4 = this.b;
        switch (i2) {
            case 0:
                f fVar = (f) obj;
                fVar.getClass();
                fVar.b = (in.swiggy.android.commonsui.utils.dls.j) eVar3.get();
                fVar.f48450c = (in.swiggy.android.commonsui.utils.dls.i) eVar2.get();
                fVar.f48451d = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
                break;
            default:
                FtuePopupDialog ftuePopupDialog = (FtuePopupDialog) obj;
                dagger.android.support.a.d(ftuePopupDialog, (dagger.android.c) eVar4.get());
                dagger.android.support.a.d0(ftuePopupDialog, eVar3);
                ftuePopupDialog.Z1 = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                ftuePopupDialog.a2 = (in.swiggy.android.mvvm.services.k) eVar.get();
                break;
        }
    }
}
