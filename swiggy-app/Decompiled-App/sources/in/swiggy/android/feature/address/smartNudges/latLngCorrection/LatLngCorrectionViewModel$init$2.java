package in.swiggy.android.feature.address.smartNudges.latLngCorrection;

import androidx.camera.core.imagecapture.k;
import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.address.smartNudges.latLngCorrection.LatLngCorrectionViewModel$init$2", f = "LatLngCorrectionViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/address/model/Address;", "apiResponse", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class LatLngCorrectionViewModel$init$2 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47672a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nudge f47673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f47674d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LatLngCorrectionViewModel$init$2(i iVar, Nudge nudge, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
        this.f47673c = nudge;
        this.f47674d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        LatLngCorrectionViewModel$init$2 latLngCorrectionViewModel$init$2 = new LatLngCorrectionViewModel$init$2(this.b, this.f47673c, this.f47674d, dVar);
        latLngCorrectionViewModel$init$2.f47672a = obj;
        return latLngCorrectionViewModel$init$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LatLngCorrectionViewModel$init$2) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Address address;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f47672a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        boolean z = fVar instanceof in.swiggy.android.tejas.h;
        String str = this.f47674d;
        Nudge nudge = this.f47673c;
        i iVar = this.b;
        if (!z || (address = (Address) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c()).getData()) == null) {
            i.J3(iVar, nudge, str);
        } else {
            iVar.f47719m = address;
            iVar.T3();
            iVar.R3(new LatLng(address.getLatitude(), address.getLongitude()), false);
            k kVar = iVar.f47717k;
            Address address2 = iVar.f47719m;
            LatLng latLng = iVar.s;
            kVar.getClass();
            if (nudge != null) {
                String str2 = nudge.f60499e;
                String str3 = nudge.f60502h;
                in.swiggy.android.feature.address.smartNudges.d dVar = new in.swiggy.android.feature.address.smartNudges.d(str3, nudge.f60501g.name(), nudge.f60500f.name());
                in.swiggy.android.feature.address.smartNudges.latLngCorrection.analytics.b bVar = new in.swiggy.android.feature.address.smartNudges.latLngCorrection.analytics.b(dVar, str2 == null ? "" : str2, "inapp-nudge-".concat(str3), String.valueOf(address2 != null ? Double.valueOf(address2.getLatitude()) : null), String.valueOf(address2 != null ? Double.valueOf(address2.getLongitude()) : null));
                kVar.f1366d = bVar;
                String strC = m.t().c(bVar);
                strC.getClass();
                String str4 = nudge.f60502h;
                kVar.f1368f = str4;
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) kVar.f1365c;
                aVar.a(aVar.q("confirm-address", "Locateme-two-step", str4, "-", strC));
                if (latLng != null) {
                    in.swiggy.android.feature.address.smartNudges.latLngCorrection.analytics.c cVar = new in.swiggy.android.feature.address.smartNudges.latLngCorrection.analytics.c(dVar, str2 == null ? "" : str2, "inapp-nudge-".concat(str3), String.valueOf(latLng.f21233a), String.valueOf(latLng.b));
                    kVar.f1367e = cVar;
                    String strC2 = m.t().c(cVar);
                    strC2.getClass();
                    kVar.b = strC2;
                    ((in.swiggy.android.analytics.interfaces.a) kVar.f1365c).a(((in.swiggy.android.analytics.interfaces.a) kVar.f1365c).q("confirm-address", "suggested-pin-tooltip", (String) kVar.f1368f, "-", strC2));
                }
            }
        }
        return Unit.f87273a;
    }
}
