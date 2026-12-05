package in.swiggy.android.application;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.application.BackgroundThreadInitialisation$initializeGpsRequests$1", f = "BackgroundThreadInitialisation.kt", l = {638}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BackgroundThreadInitialisation$initializeGpsRequests$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30169a;
    public final /* synthetic */ b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundThreadInitialisation$initializeGpsRequests$1(b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BackgroundThreadInitialisation$initializeGpsRequests$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BackgroundThreadInitialisation$initializeGpsRequests$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f30169a;
        if (i2 == 0) {
            l.b(obj);
            b bVar = this.b;
            String string = bVar.g().getString("android_gps_last_known_location_time_threshold_in_min_v2", "10");
            long j2 = 0;
            try {
                if (string == null) {
                    j2 = Long.parseLong("10");
                } else {
                    try {
                        j2 = Long.parseLong(string);
                    } catch (Exception unused) {
                        j2 = Long.parseLong("10");
                    }
                }
            } catch (Exception unused2) {
            }
            in.swiggy.koordinates.compass.core.dataModels.b bVar2 = new in.swiggy.koordinates.compass.core.dataModels.b(5000L, 0, j2 * 60000, Double.MAX_VALUE);
            dagger.a aVar = bVar.f30182l;
            if (aVar == null) {
                Intrinsics.l("mLocationContext");
                throw null;
            }
            in.swiggy.koordinates.compass.core.b bVar3 = (in.swiggy.koordinates.compass.core.b) aVar.get();
            this.f30169a = 1;
            if (((in.swiggy.koordinates.compass.impl.c) bVar3).c(bVar2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
