package in.swiggy.android.notificationkit.chatnotification.worker;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.notificationkit.chatnotification.worker.ChatNotificationReplyWorker", f = "ChatNotificationReplyWorker.kt", l = {58}, m = "doWork", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ChatNotificationReplyWorker$doWork$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60340a;
    public final /* synthetic */ ChatNotificationReplyWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60341c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatNotificationReplyWorker$doWork$1(ChatNotificationReplyWorker chatNotificationReplyWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = chatNotificationReplyWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f60340a = obj;
        this.f60341c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
