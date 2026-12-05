package in.swiggy.android.swiggylynx.plugin.location;

import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.location.LocationPlugin$getReverseGeocodeData$1", f = "LocationPlugin.kt", l = {102}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LocationPlugin$getReverseGeocodeData$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65384a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LatLng f65385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f65387e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationPlugin$getReverseGeocodeData$1(g gVar, LatLng latLng, SwiggyLynxWebView swiggyLynxWebView, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
        this.f65385c = latLng;
        this.f65386d = swiggyLynxWebView;
        this.f65387e = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LocationPlugin$getReverseGeocodeData$1(this.b, this.f65385c, this.f65386d, this.f65387e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationPlugin$getReverseGeocodeData$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f65384a;
        g gVar = this.b;
        try {
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.android.swiggylocation.reverseGeocode.a aVar = gVar.f65396f;
                LatLng latLng = this.f65385c;
                this.f65384a = 1;
                obj = aVar.e(latLng, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            in.swiggy.koordinates.core.c cVar = (in.swiggy.koordinates.core.c) obj;
            in.swiggy.android.swiggylocation.helpers.a aVar2 = new in.swiggy.android.swiggylocation.helpers.a(cVar.f85048c, null, cVar.f85049d, cVar.f85050e, cVar.f85052g);
            SwiggyLynxWebView swiggyLynxWebView = this.f65386d;
            String str = this.f65387e;
            f fVar = g.Companion;
            gVar.D(swiggyLynxWebView, str, aVar2);
        } catch (Exception e2) {
            if (!(e2 instanceof CancellationException)) {
                w.l("LocationPlugin", e2);
            }
        }
        return Unit.f87273a;
    }
}
