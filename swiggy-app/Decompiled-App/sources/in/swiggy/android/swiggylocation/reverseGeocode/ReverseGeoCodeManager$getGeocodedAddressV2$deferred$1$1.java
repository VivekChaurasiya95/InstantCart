package in.swiggy.android.swiggylocation.reverseGeocode;

import com.facebook.appevents.j;
import com.google.android.gms.maps.model.LatLng;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.swiggylocation.reverseGeocode.ReverseGeoCodeManager$getGeocodedAddressV2$deferred$1$1", f = "ReverseGeoCodeManager.kt", l = {75, 77}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/koordinates/core/c;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/koordinates/core/c;"}, k = 3, mv = {2, 2, 0})
final class ReverseGeoCodeManager$getGeocodedAddressV2$deferred$1$1 extends SuspendLambda implements Function2<d0, d<? super in.swiggy.koordinates.core.c>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64807a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LatLng f64808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f64809d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReverseGeoCodeManager$getGeocodedAddressV2$deferred$1$1(a aVar, LatLng latLng, String str, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f64808c = latLng;
        this.f64809d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new ReverseGeoCodeManager$getGeocodedAddressV2$deferred$1$1(this.b, this.f64808c, this.f64809d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReverseGeoCodeManager$getGeocodedAddressV2$deferred$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        if (r7 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (r7 == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64807a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return (in.swiggy.koordinates.core.c) obj;
            }
            if (i2 == 2) {
                l.b(obj);
                return (in.swiggy.koordinates.core.c) obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        a aVar = this.b;
        boolean zO = j.O(aVar.f64811c.getValue("enable_kmm_rg_api"), false);
        String str = this.f64809d;
        LatLng latLng = this.f64808c;
        if (zO) {
            this.f64807a = 1;
            obj = aVar.d(latLng, str, this);
        } else {
            this.f64807a = 2;
            obj = aVar.c(latLng, str, this);
        }
        return coroutineSingletons;
    }
}
