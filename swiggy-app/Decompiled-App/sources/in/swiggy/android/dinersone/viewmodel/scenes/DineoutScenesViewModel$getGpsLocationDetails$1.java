package in.swiggy.android.dinersone.viewmodel.scenes;

import com.google.android.gms.maps.model.LatLng;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dinersone.viewmodel.scenes.DineoutScenesViewModel$getGpsLocationDetails$1", f = "DineoutScenesViewModel.kt", l = {1178}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutScenesViewModel$getGpsLocationDetails$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41579a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f41580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f41581d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutScenesViewModel$getGpsLocationDetails$1(i iVar, in.swiggy.koordinates.core.e eVar, f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
        this.f41580c = eVar;
        this.f41581d = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DineoutScenesViewModel$getGpsLocationDetails$1(this.b, this.f41580c, this.f41581d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutScenesViewModel$getGpsLocationDetails$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f41579a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.swiggylocation.reverseGeocode.a aVar = this.b.g1;
            if (aVar == null) {
                Intrinsics.l("reverseGeoCodeManager");
                throw null;
            }
            in.swiggy.koordinates.core.e eVar = this.f41580c;
            LatLng latLng = new LatLng(eVar.f85061a, eVar.b);
            this.f41579a = 1;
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
        this.f41581d.invoke((in.swiggy.koordinates.core.c) obj);
        return Unit.f87273a;
    }
}
