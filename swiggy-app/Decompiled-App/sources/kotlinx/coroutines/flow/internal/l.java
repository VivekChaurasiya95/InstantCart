package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l {
    public static final Object a(kotlin.coroutines.d dVar, Function0 function0, kotlin.jvm.functions.c cVar, kotlinx.coroutines.flow.h hVar, kotlinx.coroutines.flow.g[] gVarArr) {
        CombineKt$combineInternal$2 combineKt$combineInternal$2 = new CombineKt$combineInternal$2(null, function0, cVar, hVar, gVarArr);
        n nVar = new n(dVar, dVar.getContext());
        Object objK0 = in.swiggy.android.feature.logout.a.k0(nVar, true, nVar, combineKt$combineInternal$2);
        return objK0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objK0 : Unit.f87273a;
    }
}
