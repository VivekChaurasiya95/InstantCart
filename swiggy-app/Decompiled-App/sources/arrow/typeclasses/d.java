package arrow.typeclasses;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static arrow.a a(Function2 function2) {
        c cVar = new c();
        kotlin.coroutines.d dVarC = kotlin.coroutines.intrinsics.a.c(kotlin.coroutines.intrinsics.a.b(new MonadFx$monad$wrapReturn$1(function2, null), cVar, cVar));
        Unit unit = Unit.f87273a;
        k kVar = Result.b;
        dVarC.resumeWith(unit);
        arrow.a aVar = cVar.f12925a;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("returnedMonad");
        throw null;
    }
}
