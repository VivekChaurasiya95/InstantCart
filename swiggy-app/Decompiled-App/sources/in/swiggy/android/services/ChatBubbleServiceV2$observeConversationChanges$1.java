package in.swiggy.android.services;

import androidx.work.impl.model.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.ChatBubbleServiceV2$observeConversationChanges$1", f = "ChatBubbleServiceV2.kt", l = {94}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ChatBubbleServiceV2$observeConversationChanges$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64250a;
    public final /* synthetic */ ChatBubbleServiceV2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBubbleServiceV2$observeConversationChanges$1(ChatBubbleServiceV2 chatBubbleServiceV2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = chatBubbleServiceV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ChatBubbleServiceV2$observeConversationChanges$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatBubbleServiceV2$observeConversationChanges$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64250a;
        if (i2 == 0) {
            l.b(obj);
            ChatBubbleServiceV2 chatBubbleServiceV2 = this.b;
            in.swiggy.android.feature.chatbubble.v2.manager.f fVar = chatBubbleServiceV2.q;
            if (fVar == null) {
                Intrinsics.l("chatConversationsManager");
                throw null;
            }
            q0 q0Var = fVar.f47925f;
            in.swiggy.android.foodcart.fragments.d dVar = new in.swiggy.android.foodcart.fragments.d(chatBubbleServiceV2, 17);
            this.f64250a = 1;
            if (q0Var.collect(dVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        p.e();
        return null;
    }
}
