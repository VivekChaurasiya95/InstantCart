package in.swiggy.android.overlay.handler;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.overlay.handler.OverlayUseCase$logOverlaysData$1", f = "OverlayUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OverlayUseCase$logOverlaysData$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f61273a;
    public final /* synthetic */ ArrayList b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayUseCase$logOverlaysData$1(b bVar, ArrayList arrayList, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f61273a = bVar;
        this.b = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OverlayUseCase$logOverlaysData$1(this.f61273a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OverlayUseCase$logOverlaysData$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        SharedPreferences sharedPreferences = this.f61273a.f61315a;
        String string = sharedPreferences.getString("overlay_log_dump", "");
        in.swiggy.android.commons.utils.gson.c cVarT = m.t();
        cVarT.getClass();
        List list = (List) cVarT.b(string, new OverlayUseCase$logOverlaysData$1$invokeSuspend$$inlined$fromJson$1().getType());
        ArrayList arrayList = this.b;
        if (list != null) {
            list.addAll(arrayList);
            sharedPreferences.edit().putString("overlay_log_dump", m.t().c(list)).apply();
        } else {
            sharedPreferences.edit().putString("overlay_log_dump", m.t().c(arrayList)).apply();
        }
        return Unit.f87273a;
    }
}
