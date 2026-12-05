package in.swiggy.android.notificationkit.chatnotification.worker;

import androidx.work.m;
import androidx.work.p;
import defpackage.e;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.notificationkit.chatnotification.worker.ChatNotificationReplyWorker$doWork$2", f = "ChatNotificationReplyWorker.kt", l = {61}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/work/p;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/work/p;"}, k = 3, mv = {2, 2, 0})
final class ChatNotificationReplyWorker$doWork$2 extends SuspendLambda implements Function2<d0, d<? super p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60342a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ChatNotificationReplyWorker f60343c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatNotificationReplyWorker$doWork$2(ChatNotificationReplyWorker chatNotificationReplyWorker, d dVar) {
        super(2, dVar);
        this.f60343c = chatNotificationReplyWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        ChatNotificationReplyWorker$doWork$2 chatNotificationReplyWorker$doWork$2 = new ChatNotificationReplyWorker$doWork$2(this.f60343c, dVar);
        chatNotificationReplyWorker$doWork$2.b = obj;
        return chatNotificationReplyWorker$doWork$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatNotificationReplyWorker$doWork$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60342a;
        try {
            if (i2 == 0) {
                l.b(obj);
                ChatNotificationReplyWorker chatNotificationReplyWorker = this.f60343c;
                chatNotificationReplyWorker.f60338k = d0Var;
                this.b = null;
                this.f60342a = 1;
                if (ChatNotificationReplyWorker.d(chatNotificationReplyWorker, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return p.b();
        } catch (Exception e2) {
            w.l("ChatNotificationReplyWorker", e2);
            return new m();
        }
    }
}
