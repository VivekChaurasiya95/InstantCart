package defpackage;

import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "com.bureau.devicefingerprint.BureauAPIInternal$sendData$5$getResultWithPayload$1$1", f = "BureauAPIInternal.kt", l = {765}, m = "invokeSuspend")
public final class verify$finally$LPT9 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f91137a;
    public final /* synthetic */ b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f91138c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public verify$finally$LPT9(b2 b2Var, u uVar, d dVar) {
        super(2, dVar);
        this.b = b2Var;
        this.f91138c = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new verify$finally$LPT9(this.b, this.f91138c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((verify$finally$LPT9) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f91137a;
        try {
            if (i2 == 0) {
                l.b(obj);
                d2 d2Var = this.b.f12946l;
                if (d2Var == null) {
                    Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-76761506108803L));
                    throw null;
                }
                u uVar = this.f91138c;
                String str = uVar.f91097a;
                String str2 = uVar.b;
                this.f91137a = 1;
                if (d2Var.a(str, str2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-65293943428483L));
                    return null;
                }
                l.b(obj);
            }
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
        }
        return Unit.f87273a;
    }
}
