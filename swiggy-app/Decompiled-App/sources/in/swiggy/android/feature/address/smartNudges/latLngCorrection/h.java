package in.swiggy.android.feature.address.smartNudges.latLngCorrection;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.android.gms.maps.model.LatLng;
import com.swiggy.locationplatform.centraladdressservice.v1.UpdateType;
import in.swiggy.android.feature.address.smartNudges.latLngCorrection.mapMarker.LatLngCorrectionMarkerState;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.address.model.k;
import in.swiggy.android.tejas.feature.address.model.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47707a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i2) {
        this.f47707a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LatLng latLng;
        int i2 = this.f47707a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                i iVar = (i) obj;
                if (!iVar.f47716j.f47720a.b) {
                    androidx.navigation.i iVar2 = iVar.f47718l;
                    if (iVar2 != null) {
                        latLng = ((com.google.android.gms.maps.g) iVar2.f10993c).g().f21201a;
                        latLng.getClass();
                    } else {
                        latLng = null;
                    }
                    Address address = iVar.f47719m;
                    if (latLng != null && address != null) {
                        address.T0(latLng.f21233a);
                        address.U0(latLng.b);
                        u1 u1Var = iVar.q;
                        if (u1Var != null) {
                            u1Var.e(null);
                        }
                        in.swiggy.android.tejas.feature.address.v2.usecase.g gVar = iVar.b;
                        k kVarE = address.e();
                        kVarE.U(((in.swiggy.android.repositories.saveablecontexts.f) iVar.f47709c).t());
                        kVarE.I("DS-NUDGE");
                        iVar.q = kotlinx.coroutines.flow.i.o(new n(new q(new q(new LatLngCorrectionViewModel$editAddress$2(iVar, null), gVar.b(new l(kVarE, UpdateType.UPDATE_TYPE_INVALID.INSTANCE))), new LatLngCorrectionViewModel$editAddress$3(iVar, null), 3), new LatLngCorrectionViewModel$editAddress$4(iVar, null), 0), ViewModelKt.getViewModelScope(iVar));
                    }
                }
                break;
            case 1:
                ((MutableLiveData) ((i) obj).f47715i.f9035h).setValue(Boolean.TRUE);
                break;
            case 2:
                ((MutableLiveData) ((i) obj).f47715i.f9035h).setValue(Boolean.TRUE);
                break;
            case 3:
                i iVar3 = (i) obj;
                androidx.camera.core.imagecapture.k kVar = iVar3.f47717k;
                kVar.getClass();
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) kVar.f1365c;
                aVar.d(aVar.t("confirm-address", "map-change-button", "-", 9999));
                ((MutableLiveData) iVar3.f47715i.b).setValue(Boolean.valueOf(!iVar3.f47716j.f47720a.b));
                break;
            case 4:
                i iVar4 = (i) obj;
                j jVar = iVar4.f47716j;
                if (!jVar.f47720a.b) {
                    jVar.f47723e.f(false);
                    ((MutableLiveData) iVar4.f47715i.f9032e).setValue(Boolean.TRUE);
                }
                break;
            case 5:
                i iVar5 = (i) obj;
                iVar5.f47716j.f47723e.f(false);
                ((MutableLiveData) iVar5.f47715i.f9032e).setValue(Boolean.TRUE);
                break;
            default:
                String str = LatLngCorrectionActivity.t;
                i iVarE0 = ((LatLngCorrectionActivity) obj).E0();
                LatLng latLng2 = iVarE0.s;
                if (latLng2 != null) {
                    ((MutableLiveData) iVarE0.f47715i.f9034g).setValue(LatLngCorrectionMarkerState.HIDDEN);
                    androidx.navigation.i iVar6 = iVarE0.f47718l;
                    if (iVar6 != null) {
                        iVar6.f10992a = true;
                        iVar6.a(latLng2, ((com.google.android.gms.maps.g) iVar6.f10993c).g().b);
                    }
                }
                androidx.camera.core.imagecapture.k kVar2 = iVarE0.f47717k;
                ((in.swiggy.android.analytics.interfaces.a) kVar2.f1365c).d(((in.swiggy.android.analytics.interfaces.a) kVar2.f1365c).q("confirm-address", "suggested-pin-tooltip", (String) kVar2.f1368f, "-", (String) kVar2.b));
                break;
        }
        return Unit.f87273a;
    }
}
