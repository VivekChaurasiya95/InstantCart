package in.swiggy.android.splashcommon.usecase;

import com.google.android.gms.maps.model.LatLng;
import defpackage.e;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.f0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.splashcommon.usecase.IMReverseGeocodingUseCase$storeMapping$2", f = "IMReverseGeocodingUseCase.kt", l = {89, 98}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMReverseGeocodingUseCase$storeMapping$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64558a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.c f64559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LatLng f64560d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMReverseGeocodingUseCase$storeMapping$2(b bVar, in.swiggy.koordinates.core.c cVar, LatLng latLng, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f64559c = cVar;
        this.f64560d = latLng;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMReverseGeocodingUseCase$storeMapping$2(this.b, this.f64559c, this.f64560d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMReverseGeocodingUseCase$storeMapping$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
    
        if (in.swiggy.android.splashcommon.usecase.b.a(r3, r8, r7) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64558a;
        b bVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            this.f64558a = 1;
            Type type = b.f64562h;
            obj = bVar.d(this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        ArrayList arrayListG0 = CollectionsKt.G0((Collection) obj);
        f0.y(arrayListG0, new in.swiggy.android.orderdetails.viewmodel.account.c(15, bVar, this.f64560d), true);
        arrayListG0.add(0, new d(System.currentTimeMillis(), this.f64559c));
        List listW0 = CollectionsKt.w0(arrayListG0, 10);
        this.f64558a = 2;
    }
}
