package defpackage;

import com.bureau.devicefingerprint.datacollectors.LocationInfoProvider$a0b1c2;
import com.bureau.devicefingerprint.datacollectors.f;
import com.bureau.devicefingerprint.usecases.IOCoroutineDispatcher;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "com.bureau.devicefingerprint.BureauAPIInternal$submitData$2", f = "BureauAPIInternal.kt", l = {}, m = "invokeSuspend")
public final class x9y8z7 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b2 f91176a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9y8z7(b2 b2Var, d dVar) {
        super(2, dVar);
        this.f91176a = b2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new x9y8z7(this.f91176a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((x9y8z7) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        f fVar = this.f91176a.a().I;
        if (fVar.f15730d.incrementAndGet() <= 1) {
            IOCoroutineDispatcher.launch$default(fVar.b, null, new LocationInfoProvider$a0b1c2(fVar, null), 1, null);
        }
        return Unit.f87273a;
    }
}
