package in.swiggy.android.compose.instamart.error;

import androidx.compose.runtime.h1;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.error.InstamartErrorScreenKt$rememberRemoteIllustration$2$1", f = "InstamartErrorScreen.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartErrorScreenKt$rememberRemoteIllustration$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f33138a;
    public final /* synthetic */ in.swiggy.android.dls.imageloading.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f33139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f33140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f33141e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartErrorScreenKt$rememberRemoteIllustration$2$1(a aVar, in.swiggy.android.dls.imageloading.a aVar2, String str, h1 h1Var, AtomicBoolean atomicBoolean, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33138a = aVar;
        this.b = aVar2;
        this.f33139c = str;
        this.f33140d = h1Var;
        this.f33141e = atomicBoolean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartErrorScreenKt$rememberRemoteIllustration$2$1(this.f33138a, this.b, this.f33139c, this.f33140d, this.f33141e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartErrorScreenKt$rememberRemoteIllustration$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        h1 h1Var = this.f33140d;
        a aVar = this.f33138a;
        h1Var.setValue(aVar);
        in.swiggy.android.dls.imageloading.a aVar2 = this.b;
        aVar2.getClass();
        String str = this.f33139c;
        str.getClass();
        aVar2.b.R(aVar2.f45171a.b(-2, 0, str), new org.jose4j.jwa.e(19, this.f33141e, h1Var, aVar));
        return Unit.f87273a;
    }
}
