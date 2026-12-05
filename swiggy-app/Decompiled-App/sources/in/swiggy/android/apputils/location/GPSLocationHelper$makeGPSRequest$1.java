package in.swiggy.android.apputils.location;

import android.content.SharedPreferences;
import defpackage.e;
import in.swiggy.koordinates.compass.core.dataModels.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.apputils.location.GPSLocationHelper$makeGPSRequest$1", f = "GPSLocationHelper.kt", l = {81}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GPSLocationHelper$makeGPSRequest$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30344a;
    public final /* synthetic */ a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GPSLocationHelper$makeGPSRequest$1(a aVar, d dVar) {
        super(2, dVar);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new GPSLocationHelper$makeGPSRequest$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GPSLocationHelper$makeGPSRequest$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f30344a;
        a aVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            b bVar = new b(5000L, 0, aVar.f30345a.f33069m.f84856c, Double.MAX_VALUE);
            in.swiggy.koordinates.compass.core.b bVar2 = aVar.b;
            if (bVar2 == null) {
                Intrinsics.l("locationContext");
                throw null;
            }
            this.f30344a = 1;
            if (((in.swiggy.koordinates.compass.impl.c) bVar2).c(bVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        in.swiggy.koordinates.compass.core.b bVar3 = aVar.b;
        if (bVar3 == null) {
            Intrinsics.l("locationContext");
            throw null;
        }
        in.swiggy.koordinates.compass.core.dataModels.a aVar2 = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) bVar3).f85012h.getValue();
        if (aVar2 != null) {
            SharedPreferences sharedPreferences = aVar.f30346c;
            if (sharedPreferences == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            com.facebook.appevents.internal.e.P(sharedPreferences, "GPSLocationHelper.last_fetched_location", new Long(aVar2.f84848c));
        }
        return Unit.f87273a;
    }
}
