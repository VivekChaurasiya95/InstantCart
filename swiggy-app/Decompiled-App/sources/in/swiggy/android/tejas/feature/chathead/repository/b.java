package in.swiggy.android.tejas.feature.chathead.repository;

import defpackage.e;
import in.swiggy.android.tejas.commons.error.g;
import in.swiggy.android.tejas.feature.chathead.api.IChatV2Api;
import in.swiggy.android.tejas.feature.chathead.f;
import in.swiggy.android.tejas.feature.chathead.i;
import in.swiggy.android.tejas.feature.chathead.j;
import in.swiggy.android.tejas.feature.chathead.k;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a Companion = new a(0);
    private static final int SESSION_EXPIRED = 999;
    private static final int SUCCESS_CODE = 0;

    @NotNull
    private final IChatV2Api chatV2Api;

    public b(IChatV2Api iChatV2Api) {
        this.chatV2Api = iChatV2Api;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        ChatPollingV2Repository$fetchActiveChats$1 chatPollingV2Repository$fetchActiveChats$1;
        if (continuationImpl instanceof ChatPollingV2Repository$fetchActiveChats$1) {
            chatPollingV2Repository$fetchActiveChats$1 = (ChatPollingV2Repository$fetchActiveChats$1) continuationImpl;
            int i2 = chatPollingV2Repository$fetchActiveChats$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chatPollingV2Repository$fetchActiveChats$1.label = i2 - Integer.MIN_VALUE;
            } else {
                chatPollingV2Repository$fetchActiveChats$1 = new ChatPollingV2Repository$fetchActiveChats$1(this, continuationImpl);
            }
        } else {
            chatPollingV2Repository$fetchActiveChats$1 = new ChatPollingV2Repository$fetchActiveChats$1(this, continuationImpl);
        }
        Object objFetchActiveChats = chatPollingV2Repository$fetchActiveChats$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = chatPollingV2Repository$fetchActiveChats$1.label;
        try {
            if (i3 == 0) {
                l.b(objFetchActiveChats);
                IChatV2Api iChatV2Api = this.chatV2Api;
                chatPollingV2Repository$fetchActiveChats$1.label = 1;
                objFetchActiveChats = iChatV2Api.fetchActiveChats(chatPollingV2Repository$fetchActiveChats$1);
                if (objFetchActiveChats == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objFetchActiveChats);
            }
            in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) ((Response) objFetchActiveChats).body();
            if (aVar == null) {
                f.a aVar2 = f.Companion;
                g gVar = new g(6, null, "", null);
                aVar2.getClass();
                return new in.swiggy.android.tejas.feature.chathead.g(gVar);
            }
            Integer statusCode = aVar.getStatusCode();
            Integer num = statusCode != null ? new Integer(statusCode.intValue()) : null;
            int i4 = SUCCESS_CODE;
            if (num != null && num.intValue() == i4) {
                f.Companion.getClass();
                return new k(aVar);
            }
            int i5 = SESSION_EXPIRED;
            if (num != null && num.intValue() == i5) {
                f.Companion.getClass();
                return new j(aVar);
            }
            f.Companion.getClass();
            return new i(aVar);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            f.a aVar3 = f.Companion;
            String message = e3.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            g gVar2 = new g(6, null, message, null);
            aVar3.getClass();
            return new in.swiggy.android.tejas.feature.chathead.g(gVar2);
        }
    }
}
