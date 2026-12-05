package in.swiggy.android.utils;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.utils.OFOUtil$saveNudgesCountMap$$inlined$ioWith$1", f = "OFOUtil.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class OFOUtil$saveNudgesCountMap$$inlined$ioWith$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67984a;
    public final /* synthetic */ w b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OFOUtil$saveNudgesCountMap$$inlined$ioWith$1(kotlin.coroutines.d dVar, w wVar) {
        super(2, dVar);
        this.b = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        OFOUtil$saveNudgesCountMap$$inlined$ioWith$1 oFOUtil$saveNudgesCountMap$$inlined$ioWith$1 = new OFOUtil$saveNudgesCountMap$$inlined$ioWith$1(dVar, this.b);
        oFOUtil$saveNudgesCountMap$$inlined$ioWith$1.f67984a = obj;
        return oFOUtil$saveNudgesCountMap$$inlined$ioWith$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OFOUtil$saveNudgesCountMap$$inlined$ioWith$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        w wVar = this.b;
        SharedPreferences sharedPreferences = wVar.f68111c;
        if (sharedPreferences != null) {
            com.facebook.appevents.internal.e.P(sharedPreferences, "OFO_NUDGES_COUNT_CACHE", in.swiggy.android.tejas.commons.utils.a.a().c(wVar.f68113e));
            return Unit.f87273a;
        }
        Intrinsics.l("mSharedPreferences");
        throw null;
    }
}
