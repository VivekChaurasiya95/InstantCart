package in.swiggy.android.feature.header.location;

import androidx.databinding.ObservableField;
import androidx.databinding.m;
import androidx.databinding.n;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.q;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f48934a;

    public d(e eVar) {
        this.f48934a = eVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        in.swiggy.koordinates.core.e eVar;
        nVar.getClass();
        e eVar2 = this.f48934a;
        ObservableField observableField = eVar2.z;
        in.swiggy.koordinates.core.e eVar3 = (in.swiggy.koordinates.core.e) observableField.b;
        if (eVar3 != null) {
            if ((eVar3.f85061a == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && eVar3.b == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) || eVar3 == null) {
                return;
            }
            List listP = ((f) eVar2.d4()).p();
            listP.getClass();
            List listE0 = CollectionsKt.E0(listP);
            String strK = in.swiggy.android.utils.toolargetool.d.k(eVar2.X3(), listE0);
            String strL = in.swiggy.android.utils.toolargetool.d.l(eVar2.X3(), listE0);
            if (strK != null && strL != null) {
                if (com.bumptech.glide.d.e0(strL)) {
                    in.swiggy.android.analytics.firebase.b bVar = eVar2.y;
                    if (bVar == null) {
                        Intrinsics.l("firebaseAnalyticsUtils");
                        throw null;
                    }
                    bVar.d(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, strL);
                }
                if (com.bumptech.glide.d.e0(strK)) {
                    in.swiggy.android.analytics.firebase.b bVar2 = eVar2.y;
                    if (bVar2 == null) {
                        Intrinsics.l("firebaseAnalyticsUtils");
                        throw null;
                    }
                    bVar2.d(EntityTileTextContainer.AREA, strK);
                }
            }
            j jVar = (j) ((in.swiggy.koordinates.compass.impl.c) eVar2.X3()).f85010f.getValue();
            q qVar = jVar.b;
            in.swiggy.koordinates.core.e eVar4 = jVar.f84864a;
            if (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.n) {
                LocationHeaderViewModel$onLocationChanged$1 locationHeaderViewModel$onLocationChanged$1 = new LocationHeaderViewModel$onLocationChanged$1(1, eVar2, e.class, "onGeocodeRequestSucceeded", "onGeocodeRequestSucceeded(Lin/swiggy/koordinates/core/GeocodedAddress;)V", 0);
                d0 viewModelScope = ViewModelKt.getViewModelScope(eVar2);
                kotlinx.coroutines.scheduling.e eVar5 = o0.f88175a;
                kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new LocationHeaderViewModel$getGpsLocationDetails$1(eVar2, eVar3, locationHeaderViewModel$onLocationChanged$1, null), 2);
            }
            in.swiggy.koordinates.core.e eVar6 = (in.swiggy.koordinates.core.e) observableField.b;
            if (eVar6 == null || (eVar = eVar2.B) == null || eVar6.f85061a != eVar.f85061a || eVar6.b != eVar.b) {
                eVar2.A.t(eVar3);
            }
            in.swiggy.android.analytics.impl.a aVarC4 = eVar2.c4();
            double d2 = eVar4.f85061a;
            double d3 = eVar4.b;
            try {
                ((in.swiggy.android.analytics.thirdparty.a) aVarC4.b()).getClass();
                ((in.swiggy.android.analytics.thirdparty.a) aVarC4.b()).t(d2, d3);
            } catch (Throwable th) {
                in.swiggy.android.analytics.impl.a.i(th);
            }
            if (g0.f30332e) {
                g0.f30332e = false;
            } else {
                g0.f30331d = true;
            }
        }
    }
}
