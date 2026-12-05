package in.swiggy.android.notificationkit.chatnotification.worker;

import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.notificationkit.chatnotification.worker.ChatNotificationReplyWorker$sendAPIRequest$2", f = "ChatNotificationReplyWorker.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/chatnotification/model/c;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class ChatNotificationReplyWorker$sendAPIRequest$2 extends SuspendLambda implements Function2<f, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60347a;
    public final /* synthetic */ ChatNotificationReplyWorker b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatNotificationReplyWorker$sendAPIRequest$2(ChatNotificationReplyWorker chatNotificationReplyWorker, d dVar) {
        super(2, dVar);
        this.b = chatNotificationReplyWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        ChatNotificationReplyWorker$sendAPIRequest$2 chatNotificationReplyWorker$sendAPIRequest$2 = new ChatNotificationReplyWorker$sendAPIRequest$2(this.b, dVar);
        chatNotificationReplyWorker$sendAPIRequest$2.f60347a = obj;
        return chatNotificationReplyWorker$sendAPIRequest$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatNotificationReplyWorker$sendAPIRequest$2) create((f) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        f fVar = (f) this.f60347a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        boolean z = fVar instanceof h;
        ChatNotificationReplyWorker chatNotificationReplyWorker = this.b;
        if (z) {
            ChatNotificationReplyWorker.e(chatNotificationReplyWorker, true);
        } else {
            ChatNotificationReplyWorker.e(chatNotificationReplyWorker, false);
        }
        return Unit.f87273a;
    }
}
