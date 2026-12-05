package in.swiggy.android.tejas.feature.chatnotification;

import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.e;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.chatnotification.api.IChatNotificationApi;
import in.swiggy.android.tejas.feature.chatnotification.model.b;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.r;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.flow.j;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final IChatNotificationApi chatNotificationApi;

    @NotNull
    private final c exceptionTransformer;

    public a(IChatNotificationApi iChatNotificationApi, e eVar) {
        this.chatNotificationApi = iChatNotificationApi;
        this.exceptionTransformer = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(String str, b bVar, String str2, ContinuationImpl continuationImpl) {
        ChatNotificationApiManager$sendChatNotificationReply$1 chatNotificationApiManager$sendChatNotificationReply$1;
        f gVar;
        if (continuationImpl instanceof ChatNotificationApiManager$sendChatNotificationReply$1) {
            chatNotificationApiManager$sendChatNotificationReply$1 = (ChatNotificationApiManager$sendChatNotificationReply$1) continuationImpl;
            int i2 = chatNotificationApiManager$sendChatNotificationReply$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chatNotificationApiManager$sendChatNotificationReply$1.label = i2 - Integer.MIN_VALUE;
            } else {
                chatNotificationApiManager$sendChatNotificationReply$1 = new ChatNotificationApiManager$sendChatNotificationReply$1(this, continuationImpl);
            }
        } else {
            chatNotificationApiManager$sendChatNotificationReply$1 = new ChatNotificationApiManager$sendChatNotificationReply$1(this, continuationImpl);
        }
        Object objSendChatMessageApi = chatNotificationApiManager$sendChatNotificationReply$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = chatNotificationApiManager$sendChatNotificationReply$1.label;
        try {
            if (i3 == 0) {
                l.b(objSendChatMessageApi);
                IChatNotificationApi iChatNotificationApi = this.chatNotificationApi;
                chatNotificationApiManager$sendChatNotificationReply$1.L$0 = null;
                chatNotificationApiManager$sendChatNotificationReply$1.L$1 = null;
                chatNotificationApiManager$sendChatNotificationReply$1.L$2 = null;
                chatNotificationApiManager$sendChatNotificationReply$1.label = 1;
                objSendChatMessageApi = iChatNotificationApi.sendChatMessageApi(str, str2, bVar, chatNotificationApiManager$sendChatNotificationReply$1);
                if (objSendChatMessageApi == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objSendChatMessageApi);
            }
            r.INSTANCE.getClass();
            gVar = r.g((Response) objSendChatMessageApi);
        } catch (Exception e2) {
            s qVar = (s) this.exceptionTransformer.transform(e2);
            if (qVar == null) {
                qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
            }
            gVar = new g(qVar, null, null, 30);
        }
        return new j(gVar, 1);
    }
}
