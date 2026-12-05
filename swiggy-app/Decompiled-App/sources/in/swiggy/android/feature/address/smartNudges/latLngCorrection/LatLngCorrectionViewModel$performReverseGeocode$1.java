package in.swiggy.android.feature.address.smartNudges.latLngCorrection;

import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.address.smartNudges.latLngCorrection.LatLngCorrectionViewModel$performReverseGeocode$1", f = "LatLngCorrectionViewModel.kt", l = {266}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LatLngCorrectionViewModel$performReverseGeocode$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Address f47677a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f47678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LatLng f47679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f47680e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LatLngCorrectionViewModel$performReverseGeocode$1(i iVar, LatLng latLng, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f47678c = iVar;
        this.f47679d = latLng;
        this.f47680e = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LatLngCorrectionViewModel$performReverseGeocode$1(this.f47678c, this.f47679d, this.f47680e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LatLngCorrectionViewModel$performReverseGeocode$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Address address;
        in.swiggy.android.tejas.feature.recommends.i iVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        LatLng latLng = this.f47679d;
        i iVar2 = this.f47678c;
        try {
            if (i2 == 0) {
                l.b(obj);
                Address address2 = iVar2.f47719m;
                if (address2 != null) {
                    iVar2.f47716j.f47720a.f(true);
                    String str = latLng.f21233a + "," + latLng.b;
                    in.swiggy.android.tejas.feature.recommends.b bVar = iVar2.f47712f;
                    this.f47677a = address2;
                    this.b = 1;
                    Object objC = bVar.c(str, "", this);
                    if (objC == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    address = address2;
                    obj = objC;
                }
                return Unit.f87273a;
            }
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            address = this.f47677a;
            l.b(obj);
            Response response = (Response) obj;
            if (response.isSuccessful() && (iVar = (in.swiggy.android.tejas.feature.recommends.i) response.body()) != null) {
                iVar2.N3(iVar, latLng, address, this.f47680e);
            }
        } catch (Exception e2) {
            w.l("LatLngCorrectionViewModel", e2);
        }
        return Unit.f87273a;
    }
}
