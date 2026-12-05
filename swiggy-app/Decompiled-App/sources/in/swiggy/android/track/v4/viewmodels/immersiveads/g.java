package in.swiggy.android.track.v4.viewmodels.immersiveads;

import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.MutableLiveData;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackDisplayState;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f67548a;

    public /* synthetic */ g(h hVar) {
        this.f67548a = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        i iVar;
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        h hVar = this.f67548a;
        hVar.H.f(num);
        hVar.k(iIntValue);
        hVar.e(iIntValue);
        hVar.d(iIntValue);
        hVar.C = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        hVar.D = hVar.a(iIntValue);
        ObservableArrayList observableArrayList = hVar.z;
        e eVar = (e) CollectionsKt.W(iIntValue, observableArrayList);
        if (eVar != null) {
            HashMap mapE = p0.e(new Pair("bannerId", eVar.b()));
            String strC = eVar.c();
            if (strC != null && (iVar = hVar.M) != null) {
                iVar.f67562c.f(in.swiggy.android.commons.utils.contextservice.c.f(iVar.f67561a, 200, 200, strC, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
            }
        }
        hVar.h();
        MutableLiveData mutableLiveData = hVar.N;
        if (com.facebook.appevents.j.C(mutableLiveData != null ? (Boolean) mutableLiveData.getValue() : null)) {
            e eVar2 = (e) CollectionsKt.W(iIntValue, observableArrayList);
            if (eVar2 != null) {
                eVar2.g(hVar.F);
            }
        } else {
            u1 u1Var = hVar.E;
            if (u1Var != null) {
                p.c(u1Var);
            }
        }
        hVar.F = false;
        String str = hVar.b().f66964a;
        String strB = ((e) observableArrayList.get(iIntValue)).b();
        String strValueOf = String.valueOf(iIntValue);
        MutableLiveData mutableLiveData2 = hVar.N;
        Boolean bool = mutableLiveData2 != null ? (Boolean) mutableLiveData2.getValue() : null;
        hVar.i(str, new in.swiggy.android.track.v4.repository.f(strB, strValueOf, ((bool == null || bool.booleanValue()) ? TrackDisplayState.TRACK_DISPLAY_STATE_MAPS : TrackDisplayState.TRACK_DISPLAY_STATE_IMMERSIVE_ADS).toString(), 8));
        return Unit.f87273a;
    }
}
