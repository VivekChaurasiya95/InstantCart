package in.swiggy.android.notificationkit.chatnotification.utils;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import androidx.core.app.e1;
import androidx.core.app.h1;
import androidx.core.app.m0;
import androidx.core.app.n0;
import androidx.core.app.s0;
import androidx.core.app.t;
import androidx.core.app.z;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.notificationkit.b;
import in.swiggy.android.notificationkit.chatnotification.receiver.ChatNotificationReplyReceiver;
import in.swiggy.android.notificationkit.g;
import in.swiggy.android.notificationkit.utils.l;
import in.swiggy.android.tejas.oldapi.models.usercomms.ChatNotificationSmartChoices;
import in.swiggy.android.tejas.oldapi.models.usercomms.ChatSmartChoice;
import in.swiggy.android.utils.c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f60325a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f60326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f60327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f60328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f60329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ChatNotificationSmartChoices f60330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f60331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bundle f60332i;

    public a(Context context, k kVar, l lVar, c cVar) {
        context.getClass();
        kVar.getClass();
        lVar.getClass();
        this.f60325a = context;
        this.b = kVar;
        this.f60326c = lVar;
        this.f60327d = new LinkedHashMap();
        this.f60328e = "";
        this.f60329f = "";
        this.f60331h = LazyKt.lazy(new x(this, 25));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    /* JADX WARN: Code duplicated, block: B:13:0x002a A[RETURN] */
    public final Notification a() {
        StatusBarNotification[] activeNotifications = ((NotificationManager) this.f60331h.getF87262a()).getActiveNotifications();
        activeNotifications.getClass();
        for (StatusBarNotification statusBarNotification : activeNotifications) {
            if (statusBarNotification.getId() == 145) {
                if (statusBarNotification != null) {
                    return statusBarNotification.getNotification();
                }
                return null;
            }
        }
        statusBarNotification = null;
        if (statusBarNotification != null) {
            return statusBarNotification.getNotification();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:55:0x013c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0192  */
    public final Notification b(String str, boolean z) {
        Uri defaultUri;
        CharSequence[] charSequenceArr;
        String str2;
        k kVar;
        n0 n0Var;
        int i2 = g.chat_notification_channel_id;
        k kVar2 = this.b;
        String string = kVar2.getString(i2);
        int i3 = in.swiggy.android.notificationkit.c.swiggy_notification_white;
        Bundle bundle = this.f60332i;
        String string2 = bundle != null ? bundle.getString("sound") : null;
        l lVar = this.f60326c;
        lVar.getClass();
        if (string2 != null) {
            Map map = l.b;
            Integer num = (Integer) map.get(string2);
            if ((num != null ? num.intValue() : -1) != -1) {
                k kVar3 = lVar.f60458a;
                Integer num2 = (Integer) map.get(string2);
                defaultUri = kVar3.r(num2 != null ? num2.intValue() : -1);
            } else {
                defaultUri = RingtoneManager.getDefaultUri(2);
            }
        } else {
            defaultUri = RingtoneManager.getDefaultUri(2);
        }
        Context context = this.f60325a;
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) DeepLinkActivity.class);
        Bundle bundle2 = this.f60332i;
        if (bundle2 != null) {
            intent.putExtras(bundle2);
        }
        PendingIntent activity = PendingIntent.getActivity(context, 0, intent, Build.VERSION.SDK_INT >= 31 ? 301989888 : 268435456);
        int color = context.getColor(b.notification_color);
        z zVar = new z(context, string);
        Object systemService = context.getSystemService("notification");
        systemService.getClass();
        NotificationManager notificationManager = (NotificationManager) systemService;
        ChatNotificationSmartChoices chatNotificationSmartChoices = this.f60330g;
        if (chatNotificationSmartChoices != null) {
            ArrayList arrayList = new ArrayList();
            List listA = chatNotificationSmartChoices.getChoices();
            if (listA != null) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ChatSmartChoice) it.next()).getText());
                }
            }
            charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        } else {
            charSequenceArr = null;
        }
        HashSet hashSet = new HashSet();
        Bundle bundle3 = new Bundle();
        if (!z) {
            charSequenceArr = null;
        }
        Intent intent2 = new Intent(context, (Class<?>) ChatNotificationReplyReceiver.class);
        intent2.putExtra("ConversationId", str);
        Uri uri = defaultUri;
        intent2.putExtra("KEY_SENDER", kVar2.getString(g.chat_notification_user_text));
        androidx.camera.camera2.interop.c cVar = new androidx.camera.camera2.interop.c(null, kVar2.getString(g.chat_notification_reply_action_text), PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 301989888 : 268435456));
        h1 h1Var = new h1(charSequenceArr, bundle3, hashSet);
        cVar.f1288g = new ArrayList();
        ((ArrayList) cVar.f1288g).add(h1Var);
        t tVarA = cVar.a();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        try {
            Notification notificationA = a();
            if (notificationA == null || !kotlin.text.x.q(notificationA.extras.getString("ConversationId"), str, false)) {
                n0Var = null;
            } else {
                s0 s0VarC = s0.c(notificationA);
                if (s0VarC instanceof n0) {
                    n0Var = (n0) s0VarC;
                } else {
                    n0Var = null;
                }
            }
            ref$ObjectRef.f87429a = n0Var;
            in.swiggy.android.tejas.oldapi.models.usercomms.a aVar = (in.swiggy.android.tejas.oldapi.models.usercomms.a) this.f60327d.get(str);
            if (aVar == null) {
                str2 = string;
                kVar = kVar2;
            } else {
                if (ref$ObjectRef.f87429a == null) {
                    e1 e1VarA = aVar.a();
                    ref$ObjectRef.f87429a = e1VarA != null ? new n0(e1VarA) : null;
                }
                if (aVar.d()) {
                    aVar.e();
                }
                n0 n0Var2 = (n0) ref$ObjectRef.f87429a;
                if (n0Var2 != null) {
                    str2 = string;
                    kVar = kVar2;
                    try {
                        m0 m0Var = new m0(aVar.b(), aVar.c(), aVar.a());
                        ArrayList arrayList2 = n0Var2.f9640e;
                        arrayList2.add(m0Var);
                        if (arrayList2.size() > 25) {
                            arrayList2.remove(0);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        w.l("ChatNotificationUtils", e);
                    }
                } else {
                    str2 = string;
                    kVar = kVar2;
                }
            }
        } catch (Exception e3) {
            e = e3;
            str2 = string;
            kVar = kVar2;
        }
        n0 n0Var3 = (n0) ref$ObjectRef.f87429a;
        Bundle bundleB = com.airbnb.lottie.compose.a.b("ConversationId", str);
        zVar.C.icon = i3;
        zVar.j(16, true);
        zVar.p(n0Var3);
        zVar.v = color;
        zVar.b.add(tVarA);
        zVar.f9694g = activity;
        zVar.t = APIConstants.BIN_INFO_ERROR_MESSAGE;
        zVar.u = bundleB;
        if (Build.VERSION.SDK_INT >= 26) {
            String string3 = kVar.getString(g.chat_notification_name);
            String string4 = kVar.getString(g.notification_description);
            NotificationChannel notificationChannel = new NotificationChannel(str2, string3, 3);
            notificationChannel.setDescription(string4);
            if (uri != null) {
                notificationChannel.setSound(uri, null);
            }
            if (notificationManager.getNotificationChannel(str2) == null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
            notificationManager.createNotificationChannel(notificationChannel);
            zVar.z = str2;
        }
        Notification notificationB = zVar.b();
        notificationB.getClass();
        return notificationB;
    }

    public final String c() {
        return this.f60328e;
    }

    public final String d() {
        return this.f60329f;
    }

    public final ChatSmartChoice e(String str) {
        List<ChatSmartChoice> listA;
        ChatNotificationSmartChoices chatNotificationSmartChoices = this.f60330g;
        if (chatNotificationSmartChoices == null || (listA = chatNotificationSmartChoices.getChoices()) == null) {
            return null;
        }
        for (ChatSmartChoice chatSmartChoice : listA) {
            if (Intrinsics.e(chatSmartChoice.getText(), str)) {
                return chatSmartChoice;
            }
        }
        return null;
    }

    public final void f(String str, boolean z) {
        ((NotificationManager) this.f60331h.getF87262a()).notify(145, b(str, z));
    }

    public final void g(String str, String str2, String str3, boolean z) {
        this.f60327d.put(str3, new in.swiggy.android.tejas.oldapi.models.usercomms.a(str, str2, str3, z));
    }
}
