package in.swiggy.android.clusterwidget;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f31192a;

    public j(k kVar) {
        this.f31192a = kVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        k kVar = this.f31192a;
        ObservableField observableField = kVar.w;
        ObservableBoolean observableBoolean = kVar.H;
        in.swiggy.android.mxn.instamart.pathways.g gVar = kVar.S;
        if (gVar != null) {
            in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVar = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b) gVar.f59920m.b;
            if (bVar != null) {
                observableBoolean.f(true);
                in.swiggy.android.clusterwidget.datamodel.i iVar = (in.swiggy.android.clusterwidget.datamodel.i) observableField.b;
                if (iVar != null) {
                    in.swiggy.android.mxn.instamart.pathways.g gVar2 = kVar.S;
                    iVar.f31168l = gVar2 != null ? gVar2.T3() : null;
                }
                in.swiggy.android.widget.rxcards.viewmodels.rig.h hVarV0 = kVar.V0(bVar);
                in.swiggy.android.clusterwidget.datamodel.i iVar2 = (in.swiggy.android.clusterwidget.datamodel.i) observableField.b;
                if (iVar2 != null) {
                    iVar2.f31158a = hVarV0;
                }
                if (iVar2 != null) {
                    iVar2.r = kVar.Q0(hVarV0);
                }
                observableBoolean.b();
                kVar.u1(false);
                return;
            }
            observableBoolean.f(true);
            in.swiggy.android.clusterwidget.datamodel.i iVar3 = (in.swiggy.android.clusterwidget.datamodel.i) observableField.b;
            if (iVar3 != null) {
                iVar3.f31168l = null;
            }
            if (iVar3 != null) {
                iVar3.f31158a = null;
            }
            if (iVar3 != null) {
                iVar3.r = null;
            }
            observableBoolean.b();
            in.swiggy.android.mxn.instamart.pathways.g gVar3 = kVar.S;
            if (gVar3 != null) {
                gVar3.T3();
            }
        }
    }
}
