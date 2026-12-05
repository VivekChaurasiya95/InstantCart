package in.swiggy.android.notificationkit.chatnotification.worker;

import android.app.Notification;
import android.content.Context;
import android.os.Build;
import androidx.concurrent.futures.n;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.j;
import defpackage.e;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.commons.utils.s;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.notificationkit.chatnotification.utils.a;
import in.swiggy.android.tejas.feature.chatnotification.model.TYPE;
import in.swiggy.android.tejas.feature.chatnotification.model.b;
import in.swiggy.android.tejas.feature.chatnotification.model.d;
import in.swiggy.android.tejas.oldapi.models.usercomms.ChatNotificationEventData;
import in.swiggy.android.tejas.oldapi.models.usercomms.ChatSmartChoice;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.l;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000fB5\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/notificationkit/chatnotification/worker/ChatNotificationReplyWorker;", "Landroidx/work/CoroutineWorker;", "Lin/swiggy/android/commons/utils/s;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/notificationkit/chatnotification/utils/a;", "chatNotificationUtils", "Lin/swiggy/android/tejas/feature/chatnotification/a;", "chatNotifApi", "Lin/swiggy/android/analytics/interfaces/a;", "swiggyEventHandler", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/notificationkit/chatnotification/utils/a;Lin/swiggy/android/tejas/feature/chatnotification/a;Lin/swiggy/android/analytics/interfaces/a;)V", "in/swiggy/android/widget/list/unserviceable/restaurant/di/b", "notification-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ChatNotificationReplyWorker extends CoroutineWorker implements s {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f60333m = "";
    public static String n = "";
    public static String o = "";
    public static String p = "";
    public static ChatSmartChoice q = null;
    public static String r = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f60334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f60335h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.chatnotification.a f60336i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f60337j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d0 f60338k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public u1 f60339l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatNotificationReplyWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull a aVar, @NotNull in.swiggy.android.tejas.feature.chatnotification.a aVar2, @NotNull in.swiggy.android.analytics.interfaces.a aVar3) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f60334g = f.b();
        this.f60335h = aVar;
        this.f60336i = aVar2;
        this.f60337j = aVar3;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x007c A[Catch: Exception -> 0x0032, TryCatch #1 {Exception -> 0x0032, blocks: (B:14:0x002e, B:49:0x0095, B:51:0x00a5, B:52:0x00ac, B:53:0x00b2, B:42:0x0078, B:44:0x007c, B:45:0x007f, B:41:0x0075, B:28:0x004a, B:20:0x003b, B:25:0x0043, B:35:0x005c, B:38:0x0070, B:31:0x0050), top: B:57:0x0024, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0093  */
    /* JADX WARN: Code duplicated, block: B:48:0x0094  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5 A[Catch: Exception -> 0x0032, TryCatch #1 {Exception -> 0x0032, blocks: (B:14:0x002e, B:49:0x0095, B:51:0x00a5, B:52:0x00ac, B:53:0x00b2, B:42:0x0078, B:44:0x007c, B:45:0x007f, B:41:0x0075, B:28:0x004a, B:20:0x003b, B:25:0x0043, B:35:0x005c, B:38:0x0070, B:31:0x0050), top: B:57:0x0024, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac A[Catch: Exception -> 0x0032, TryCatch #1 {Exception -> 0x0032, blocks: (B:14:0x002e, B:49:0x0095, B:51:0x00a5, B:52:0x00ac, B:53:0x00b2, B:42:0x0078, B:44:0x007c, B:45:0x007f, B:41:0x0075, B:28:0x004a, B:20:0x003b, B:25:0x0043, B:35:0x005c, B:38:0x0070, B:31:0x0050), top: B:57:0x0024, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(ChatNotificationReplyWorker chatNotificationReplyWorker, ContinuationImpl continuationImpl) throws Throwable {
        ChatNotificationReplyWorker$sendAPIRequest$1 chatNotificationReplyWorker$sendAPIRequest$1;
        u1 u1Var;
        ChatNotificationReplyWorker chatNotificationReplyWorker2;
        q qVar;
        d0 d0Var;
        ChatNotificationReplyWorker chatNotificationReplyWorker3;
        if (continuationImpl instanceof ChatNotificationReplyWorker$sendAPIRequest$1) {
            chatNotificationReplyWorker$sendAPIRequest$1 = (ChatNotificationReplyWorker$sendAPIRequest$1) continuationImpl;
            int i2 = chatNotificationReplyWorker$sendAPIRequest$1.f60346d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chatNotificationReplyWorker$sendAPIRequest$1.f60346d = i2 - Integer.MIN_VALUE;
            } else {
                chatNotificationReplyWorker$sendAPIRequest$1 = new ChatNotificationReplyWorker$sendAPIRequest$1(chatNotificationReplyWorker, continuationImpl);
            }
        } else {
            chatNotificationReplyWorker$sendAPIRequest$1 = new ChatNotificationReplyWorker$sendAPIRequest$1(chatNotificationReplyWorker, continuationImpl);
        }
        Object objA = chatNotificationReplyWorker$sendAPIRequest$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = chatNotificationReplyWorker$sendAPIRequest$1.f60346d;
        try {
            try {
                if (i3 == 0) {
                    l.b(objA);
                    if (Build.VERSION.SDK_INT >= 26) {
                        chatNotificationReplyWorker$sendAPIRequest$1.f60344a = chatNotificationReplyWorker;
                        chatNotificationReplyWorker$sendAPIRequest$1.f60346d = 1;
                        objA = chatNotificationReplyWorker.b();
                        if (objA == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        chatNotificationReplyWorker3 = chatNotificationReplyWorker;
                    }
                    return Unit.f87273a;
                }
                if (i3 == 1) {
                    chatNotificationReplyWorker3 = chatNotificationReplyWorker$sendAPIRequest$1.f60344a;
                    l.b(objA);
                } else if (i3 == 2) {
                    l.b(objA);
                    u1Var = chatNotificationReplyWorker.f60339l;
                    if (u1Var != null) {
                        u1Var.e(null);
                    }
                    in.swiggy.android.tejas.feature.chatnotification.a aVar = chatNotificationReplyWorker.f60336i;
                    String str = f60333m;
                    b bVarG = g();
                    String str2 = o;
                    chatNotificationReplyWorker$sendAPIRequest$1.f60344a = chatNotificationReplyWorker;
                    chatNotificationReplyWorker$sendAPIRequest$1.f60346d = 3;
                    objA = aVar.a(str, bVarG, str2, chatNotificationReplyWorker$sendAPIRequest$1);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    chatNotificationReplyWorker2 = chatNotificationReplyWorker;
                } else {
                    if (i3 != 3) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    chatNotificationReplyWorker2 = chatNotificationReplyWorker$sendAPIRequest$1.f60344a;
                    l.b(objA);
                }
                qVar = new q((g) objA, new ChatNotificationReplyWorker$sendAPIRequest$2(chatNotificationReplyWorker, null), 3);
                d0Var = chatNotificationReplyWorker.f60338k;
                if (d0Var != null) {
                    chatNotificationReplyWorker2.f60339l = i.o(qVar, d0Var);
                    return Unit.f87273a;
                }
                Intrinsics.l("parentScope");
                throw null;
                chatNotificationReplyWorker$sendAPIRequest$1.f60344a = null;
                chatNotificationReplyWorker$sendAPIRequest$1.f60346d = 2;
                j foregroundAsync = chatNotificationReplyWorker3.setForegroundAsync((androidx.work.j) objA);
                foregroundAsync.getClass();
                Object objA2 = n.a(foregroundAsync, chatNotificationReplyWorker$sendAPIRequest$1);
                if (objA2 != coroutineSingletons) {
                    objA2 = Unit.f87273a;
                }
                if (objA2 == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (Exception e2) {
                w.l("ChatNotificationReplyWorker", e2);
            }
            u1Var = chatNotificationReplyWorker.f60339l;
            if (u1Var != null) {
                u1Var.e(null);
            }
            in.swiggy.android.tejas.feature.chatnotification.a aVar2 = chatNotificationReplyWorker.f60336i;
            String str3 = f60333m;
            b bVarG2 = g();
            String str4 = o;
            chatNotificationReplyWorker$sendAPIRequest$1.f60344a = chatNotificationReplyWorker;
            chatNotificationReplyWorker$sendAPIRequest$1.f60346d = 3;
            objA = aVar2.a(str3, bVarG2, str4, chatNotificationReplyWorker$sendAPIRequest$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            chatNotificationReplyWorker2 = chatNotificationReplyWorker;
            qVar = new q((g) objA, new ChatNotificationReplyWorker$sendAPIRequest$2(chatNotificationReplyWorker, null), 3);
            d0Var = chatNotificationReplyWorker.f60338k;
            if (d0Var != null) {
                chatNotificationReplyWorker2.f60339l = i.o(qVar, d0Var);
                return Unit.f87273a;
            }
            Intrinsics.l("parentScope");
            throw null;
        } catch (Exception e3) {
            w.l("ChatNotificationReplyWorker", e3);
        }
    }

    public static final void e(ChatNotificationReplyWorker chatNotificationReplyWorker, boolean z) {
        String strC = m.t().c(new ChatNotificationEventData(p, z ? 1 : 0));
        strC.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = chatNotificationReplyWorker.f60337j;
        aVar.d(aVar.f(9999, "notification", "click-decx-chat-reply-pn", o, strC));
    }

    public static b g() {
        ArrayList arrayList = new ArrayList();
        ChatSmartChoice chatSmartChoice = q;
        if (chatSmartChoice != null) {
            String enhancedText = chatSmartChoice.getEnhancedText();
            if (enhancedText != null && enhancedText.length() > 0) {
                n = enhancedText;
            }
            arrayList.add(new in.swiggy.android.tejas.feature.chatnotification.model.e(TYPE.SMART_CHOICE.getType(), new in.swiggy.android.tejas.feature.chatnotification.model.a(null, r, chatSmartChoice.getSelectionResponseId())));
        }
        arrayList.add(new in.swiggy.android.tejas.feature.chatnotification.model.e(TYPE.TEXT.getType(), new in.swiggy.android.tejas.feature.chatnotification.model.a(n, null, null)));
        return new b(new d(arrayList));
    }

    @Override // in.swiggy.android.commons.utils.s
    public final b0 L1() {
        return this.f60334g.L1();
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z R0() {
        return this.f60334g.R0();
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z Z2() {
        return this.f60334g.Z2();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(kotlin.coroutines.d dVar) throws Throwable {
        ChatNotificationReplyWorker$doWork$1 chatNotificationReplyWorker$doWork$1;
        if (dVar instanceof ChatNotificationReplyWorker$doWork$1) {
            chatNotificationReplyWorker$doWork$1 = (ChatNotificationReplyWorker$doWork$1) dVar;
            int i2 = chatNotificationReplyWorker$doWork$1.f60341c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chatNotificationReplyWorker$doWork$1.f60341c = i2 - Integer.MIN_VALUE;
            } else {
                chatNotificationReplyWorker$doWork$1 = new ChatNotificationReplyWorker$doWork$1(this, (ContinuationImpl) dVar);
            }
        } else {
            chatNotificationReplyWorker$doWork$1 = new ChatNotificationReplyWorker$doWork$1(this, (ContinuationImpl) dVar);
        }
        Object objD = chatNotificationReplyWorker$doWork$1.f60340a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = chatNotificationReplyWorker$doWork$1.f60341c;
        if (i3 == 0) {
            l.b(objD);
            z zVarR0 = this.f60334g.R0();
            ChatNotificationReplyWorker$doWork$2 chatNotificationReplyWorker$doWork$2 = new ChatNotificationReplyWorker$doWork$2(this, null);
            chatNotificationReplyWorker$doWork$1.f60341c = 1;
            objD = kotlinx.coroutines.n.D(zVarR0, chatNotificationReplyWorker$doWork$2, chatNotificationReplyWorker$doWork$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objD);
        }
        objD.getClass();
        return objD;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object b() {
        a aVar = this.f60335h;
        Notification notificationA = aVar.a();
        androidx.work.j jVar = notificationA != null ? new androidx.work.j(notificationA) : null;
        return jVar == null ? new androidx.work.j(aVar.b(f60333m, false)) : jVar;
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z getDefault() {
        return this.f60334g.getDefault();
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z w2() {
        return this.f60334g.w2();
    }
}
