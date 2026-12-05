package in.swiggy.android.feature.header.location;

import com.google.android.gms.maps.model.LatLng;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.header.location.LocationHeaderViewModel$getGpsLocationDetails$1", f = "LocationHeaderViewModel.kt", l = {345, 348}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LocationHeaderViewModel$getGpsLocationDetails$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48924a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f48925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f48926d;

    /* JADX INFO: renamed from: in.swiggy.android.feature.header.location.LocationHeaderViewModel$getGpsLocationDetails$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.header.location.LocationHeaderViewModel$getGpsLocationDetails$1$1", f = "LocationHeaderViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f48927a;
        public final /* synthetic */ in.swiggy.koordinates.core.c b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function1 function1, in.swiggy.koordinates.core.c cVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f48927a = function1;
            this.b = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f48927a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            ((LocationHeaderViewModel$onLocationChanged$1) this.f48927a).invoke(this.b);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationHeaderViewModel$getGpsLocationDetails$1(e eVar, in.swiggy.koordinates.core.e eVar2, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f48925c = eVar2;
        this.f48926d = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LocationHeaderViewModel$getGpsLocationDetails$1(this.b, this.f48925c, this.f48926d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationHeaderViewModel$getGpsLocationDetails$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        if (kotlinx.coroutines.n.D(r1, r4, r10) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f48924a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        in.swiggy.android.swiggylocation.reverseGeocode.a aVar = this.b.w;
        in.swiggy.koordinates.core.e eVar = this.f48925c;
        LatLng latLng = new LatLng(eVar.f85061a, eVar.b);
        this.f48924a = 1;
        obj = aVar.e(latLng, this);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        kotlinx.coroutines.android.d dVar = m.f88127a;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f48926d, (in.swiggy.koordinates.core.c) obj, null);
        this.f48924a = 2;
    }
}
