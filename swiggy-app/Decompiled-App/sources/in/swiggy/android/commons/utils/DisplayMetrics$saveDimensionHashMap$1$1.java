package in.swiggy.android.commons.utils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commons.utils.DisplayMetrics$saveDimensionHashMap$1$1", f = "DisplayMetrics.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DisplayMetrics$saveDimensionHashMap$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31935a;
    public final /* synthetic */ androidx.collection.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f31936c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayMetrics$saveDimensionHashMap$1$1(androidx.collection.g gVar, j jVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
        this.f31936c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DisplayMetrics$saveDimensionHashMap$1$1 displayMetrics$saveDimensionHashMap$1$1 = new DisplayMetrics$saveDimensionHashMap$1$1(this.b, this.f31936c, dVar);
        displayMetrics$saveDimensionHashMap$1$1.f31935a = obj;
        return displayMetrics$saveDimensionHashMap$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DisplayMetrics$saveDimensionHashMap$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String name;
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f31935a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        String strC = kotlin.jvm.internal.m.t().c(this.b);
        strC.getClass();
        if (d0Var.getClass().isAnonymousClass()) {
            name = d0Var.getClass().getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = d0Var.getClass().getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        String strConcat = name.concat("-saved");
        j jVar = this.f31936c;
        w.e(strConcat, String.valueOf(jVar.f32004d));
        com.facebook.appevents.internal.e.P(jVar.f32002a, "android_device_dimension_map_v1", strC);
        return Unit.f87273a;
    }
}
