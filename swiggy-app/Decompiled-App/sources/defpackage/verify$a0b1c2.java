package defpackage;

import com.bureau.backendconfig.BureauBackendConfigInternal;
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
@c(c = "com.bureau.devicefingerprint.BureauAPIInternal$beginBackendConfigRefresh$1", f = "BureauAPIInternal.kt", l = {184}, m = "invokeSuspend")
public final class verify$a0b1c2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f91133a;
    public final /* synthetic */ b2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public verify$a0b1c2(b2 b2Var, d dVar) {
        super(2, dVar);
        this.b = b2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new verify$a0b1c2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((verify$a0b1c2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f91133a;
        if (i2 == 0) {
            l.b(obj);
            BureauBackendConfigInternal bureauBackendConfigInternal = this.b.f12945k;
            if (bureauBackendConfigInternal == null) {
                Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-76606887286147L));
                throw null;
            }
            this.f91133a = 1;
            if (bureauBackendConfigInternal.updateBackendConfigIfRequired(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f(Deobfuscator$devicefingerprint$Release.getString(-69232428438915L));
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
