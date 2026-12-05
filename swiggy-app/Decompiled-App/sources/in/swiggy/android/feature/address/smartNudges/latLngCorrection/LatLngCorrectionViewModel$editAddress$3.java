package in.swiggy.android.feature.address.smartNudges.latLngCorrection;

import androidx.camera.core.imagecapture.k;
import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.model.p;
import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.address.smartNudges.latLngCorrection.LatLngCorrectionViewModel$editAddress$3", f = "LatLngCorrectionViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/address/model/a;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class LatLngCorrectionViewModel$editAddress$3 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47667a;
    public final /* synthetic */ i b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LatLngCorrectionViewModel$editAddress$3(i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        LatLngCorrectionViewModel$editAddress$3 latLngCorrectionViewModel$editAddress$3 = new LatLngCorrectionViewModel$editAddress$3(this.b, dVar);
        latLngCorrectionViewModel$editAddress$3.f47667a = obj;
        return latLngCorrectionViewModel$editAddress$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LatLngCorrectionViewModel$editAddress$3) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String id;
        Address address;
        String addressId;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f47667a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.feature.address.model.a aVar = (in.swiggy.android.tejas.feature.address.model.a) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c()).getData();
            i iVar = this.b;
            if (aVar != null && (address = iVar.f47719m) != null) {
                aVar.b(address);
                iVar.f47719m = address;
                androidx.navigation.i iVar2 = iVar.f47718l;
                if (iVar2 != null) {
                    LatLng latLng = ((com.google.android.gms.maps.g) iVar2.f10993c).g().f21201a;
                    latLng.getClass();
                    k kVar = iVar.f47717k;
                    kVar.getClass();
                    String strValueOf = String.valueOf(latLng.f21233a);
                    String strValueOf2 = String.valueOf(latLng.b);
                    in.swiggy.android.feature.address.smartNudges.latLngCorrection.analytics.b bVar = (in.swiggy.android.feature.address.smartNudges.latLngCorrection.analytics.b) kVar.f1366d;
                    in.swiggy.android.feature.address.smartNudges.d smartNudgeAddressAnalytics = bVar != null ? bVar.getSmartNudgeAddressAnalytics() : null;
                    in.swiggy.android.feature.address.smartNudges.latLngCorrection.analytics.b bVar2 = (in.swiggy.android.feature.address.smartNudges.latLngCorrection.analytics.b) kVar.f1366d;
                    String str = (bVar2 == null || (addressId = bVar2.getAddressId()) == null) ? "" : addressId;
                    in.swiggy.android.feature.address.smartNudges.latLngCorrection.analytics.c cVar = (in.swiggy.android.feature.address.smartNudges.latLngCorrection.analytics.c) kVar.f1367e;
                    String strValueOf3 = String.valueOf(cVar != null ? cVar.getLatitude() : null);
                    in.swiggy.android.feature.address.smartNudges.latLngCorrection.analytics.c cVar2 = (in.swiggy.android.feature.address.smartNudges.latLngCorrection.analytics.c) kVar.f1367e;
                    String strValueOf4 = String.valueOf(cVar2 != null ? cVar2.getIn.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE java.lang.String() : null);
                    in.swiggy.android.feature.address.smartNudges.latLngCorrection.analytics.b bVar3 = (in.swiggy.android.feature.address.smartNudges.latLngCorrection.analytics.b) kVar.f1366d;
                    ((in.swiggy.android.analytics.interfaces.a) kVar.f1365c).d(((in.swiggy.android.analytics.interfaces.a) kVar.f1365c).q("confirm-address", "Locateme-two-step", (String) kVar.f1368f, "-", m.t().c(new in.swiggy.android.feature.address.smartNudges.latLngCorrection.analytics.a(smartNudgeAddressAnalytics, str, bVar3 != null ? bVar3.f47693c : "", strValueOf3, strValueOf4, strValueOf, strValueOf2))));
                }
            }
            Address address2 = iVar.f47719m;
            if (address2 != null && (id = address2.getId()) != null) {
                ((in.swiggy.koordinates.compass.impl.c) iVar.f47711e).g(new in.swiggy.koordinates.core.e(address2.getLatitude(), address2.getLongitude()), id);
            }
            ((MutableLiveData) iVar.f47715i.f9035h).setValue(Boolean.TRUE);
        } else if (!(fVar instanceof in.swiggy.android.tejas.g)) {
            p.j();
            return null;
        }
        return Unit.f87273a;
    }
}
