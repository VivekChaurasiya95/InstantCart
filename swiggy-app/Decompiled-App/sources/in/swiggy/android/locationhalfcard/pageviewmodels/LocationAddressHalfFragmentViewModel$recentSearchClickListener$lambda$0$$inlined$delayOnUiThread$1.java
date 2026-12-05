package in.swiggy.android.locationhalfcard.pageviewmodels;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.locationhalfcard.pageviewmodels.LocationAddressHalfFragmentViewModel$recentSearchClickListener$lambda$0$$inlined$delayOnUiThread$1", f = "LocationAddressHalfFragmentViewModel.kt", l = {138}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class LocationAddressHalfFragmentViewModel$recentSearchClickListener$lambda$0$$inlined$delayOnUiThread$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55520a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f55521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f55522d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationAddressHalfFragmentViewModel$recentSearchClickListener$lambda$0$$inlined$delayOnUiThread$1(long j2, d dVar, c cVar) {
        super(2, dVar);
        this.f55521c = j2;
        this.f55522d = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        LocationAddressHalfFragmentViewModel$recentSearchClickListener$lambda$0$$inlined$delayOnUiThread$1 locationAddressHalfFragmentViewModel$recentSearchClickListener$lambda$0$$inlined$delayOnUiThread$1 = new LocationAddressHalfFragmentViewModel$recentSearchClickListener$lambda$0$$inlined$delayOnUiThread$1(this.f55521c, dVar, this.f55522d);
        locationAddressHalfFragmentViewModel$recentSearchClickListener$lambda$0$$inlined$delayOnUiThread$1.b = obj;
        return locationAddressHalfFragmentViewModel$recentSearchClickListener$lambda$0$$inlined$delayOnUiThread$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationAddressHalfFragmentViewModel$recentSearchClickListener$lambda$0$$inlined$delayOnUiThread$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55520a;
        if (i2 == 0) {
            l.b(obj);
            this.b = d0Var;
            this.f55520a = 1;
            if (n.l(this.f55521c, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        this.f55522d.c4();
        return Unit.f87273a;
    }
}
