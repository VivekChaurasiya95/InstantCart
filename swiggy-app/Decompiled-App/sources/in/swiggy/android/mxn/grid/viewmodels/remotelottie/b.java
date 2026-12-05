package in.swiggy.android.mxn.grid.viewmodels.remotelottie;

import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.model.multicreative.LottieBehaviour;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59690a;
    public final /* synthetic */ e b;

    public /* synthetic */ b(e eVar, int i2) {
        this.f59690a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f59690a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    RemoteLottieEntity remoteLottieEntity = eVar.f59694k;
                    if (zBooleanValue && remoteLottieEntity.getData().getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK && eVar.Y) {
                        eVar.P0(remoteLottieEntity.getData().getCtaAction());
                    }
                    eVar.R0().f(zBooleanValue && eVar.Z);
                    in.swiggy.android.widget.multisizemxn.item.d dVarQ0 = eVar.Q0();
                    dVarQ0.a();
                    if (zBooleanValue) {
                        dVarQ0.c();
                    }
                }
                break;
            default:
                CTA cta = (CTA) obj;
                cta.getClass();
                eVar.P0(cta);
                break;
        }
        return Unit.f87273a;
    }
}
