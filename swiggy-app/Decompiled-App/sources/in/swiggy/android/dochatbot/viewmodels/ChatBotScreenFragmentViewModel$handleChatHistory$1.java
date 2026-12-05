package in.swiggy.android.dochatbot.viewmodels;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.dochatbot.model.AIBotParams;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$handleChatHistory$1", f = "ChatBotScreenFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ChatBotScreenFragmentViewModel$handleChatHistory$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f45594a;
    public final /* synthetic */ AIBotParams b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBotScreenFragmentViewModel$handleChatHistory$1(x xVar, AIBotParams aIBotParams, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f45594a = xVar;
        this.b = aIBotParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ChatBotScreenFragmentViewModel$handleChatHistory$1(this.f45594a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatBotScreenFragmentViewModel$handleChatHistory$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        x xVar = this.f45594a;
        if (xVar.V3().isEmpty()) {
            d0 viewModelScope = ViewModelKt.getViewModelScope(xVar);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new ChatBotScreenFragmentViewModel$callInitialPageApi$1(xVar, null), 2);
        } else {
            xVar.A0 = true;
            xVar.G.f(false);
            xVar.c0.postValue(new in.swiggy.android.commons.utils.l(ChatBotScreenFragmentViewModel$LogoState.FINAL_NO_ANIM));
            xVar.Y3();
            xVar.a4();
            xVar.c4();
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(xVar), null, null, new ChatBotScreenFragmentViewModel$scrollToBottomAfterHistoryLoad$1(xVar, null), 3);
        }
        AIBotParams aIBotParams = this.b;
        if (aIBotParams != null && (str = aIBotParams.f45529c) != null) {
            xVar.b2.invoke(str, new Integer(0), new Integer(0));
        }
        xVar.c4();
        return Unit.f87273a;
    }
}
