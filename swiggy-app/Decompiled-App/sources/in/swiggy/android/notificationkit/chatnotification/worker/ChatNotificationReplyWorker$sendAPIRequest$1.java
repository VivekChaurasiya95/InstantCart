package in.swiggy.android.notificationkit.chatnotification.worker;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.notificationkit.chatnotification.worker.ChatNotificationReplyWorker", f = "ChatNotificationReplyWorker.kt", l = {75, 75, 81}, m = "sendAPIRequest", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ChatNotificationReplyWorker$sendAPIRequest$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ChatNotificationReplyWorker f60344a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ChatNotificationReplyWorker f60345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f60346d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatNotificationReplyWorker$sendAPIRequest$1(ChatNotificationReplyWorker chatNotificationReplyWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f60345c = chatNotificationReplyWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f60346d |= Integer.MIN_VALUE;
        return ChatNotificationReplyWorker.d(this.f60345c, this);
    }
}
