package in.swiggy.android.chat.polling;

import androidx.compose.material.k0;
import defpackage.e;
import in.swiggy.android.mvvm.home.e1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.chat.polling.ChatPollingViewModel$invoke$1", f = "ChatPollingViewModel.kt", l = {30}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ChatPollingViewModel$invoke$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31080a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.chathead.polling.a f31081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f31082d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatPollingViewModel$invoke$1(a aVar, in.swiggy.android.tejas.feature.chathead.polling.a aVar2, e1 e1Var, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f31081c = aVar2;
        this.f31082d = e1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new ChatPollingViewModel$invoke$1(this.b, this.f31081c, this.f31082d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatPollingViewModel$invoke$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f31080a;
        if (i2 == 0) {
            l.b(obj);
            g gVarB = this.b.f31083d.b(this.f31081c);
            k0 k0Var = new k0(this.f31082d, 10);
            this.f31080a = 1;
            if (gVarB.collect(k0Var, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
