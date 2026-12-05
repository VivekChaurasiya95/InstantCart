package in.swiggy.android.dochatbot.viewmodels;

import androidx.databinding.ObservableInt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$scrollToBottomAfterHistoryLoad$1", f = "ChatBotScreenFragmentViewModel.kt", l = {1254, 1259}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ChatBotScreenFragmentViewModel$scrollToBottomAfterHistoryLoad$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45613a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f45614c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBotScreenFragmentViewModel$scrollToBottomAfterHistoryLoad$1(x xVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f45614c = xVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ChatBotScreenFragmentViewModel$scrollToBottomAfterHistoryLoad$1(this.f45614c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatBotScreenFragmentViewModel$scrollToBottomAfterHistoryLoad$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        x xVar = this.f45614c;
        ObservableInt observableInt = xVar.w;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.b;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                this.b = 1;
                if (kotlinx.coroutines.n.l(200L, this) == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = this.f45613a;
                kotlin.l.b(obj);
            }
            observableInt.f(i2);
            xVar.P.f(0);
            xVar.O.b();
            return Unit.f87273a;
            if (!xVar.V3().isEmpty()) {
                int size = xVar.V3().size() - 1;
                observableInt.f(size);
                observableInt.b();
                this.f45613a = size;
                this.b = 2;
                if (kotlinx.coroutines.n.l(50L, this) != coroutineSingletons) {
                    i2 = size;
                    observableInt.f(i2);
                    xVar.P.f(0);
                    xVar.O.b();
                }
                return coroutineSingletons;
            }
        } catch (Exception unused) {
        }
        return Unit.f87273a;
    }
}
