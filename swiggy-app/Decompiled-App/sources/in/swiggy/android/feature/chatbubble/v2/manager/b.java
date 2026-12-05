package in.swiggy.android.feature.chatbubble.v2.manager;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.provider.Settings;
import androidx.compose.ui.text.font.n;
import androidx.concurrent.futures.q;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.mvvm.home.e1;
import in.swiggy.android.mvvm.home.f1;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.android.services.ChatBubbleServiceV2;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.utils.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f47904a = new b();
    public static Application b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static f1 f47905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static g f47906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f47907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static u1 f47908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final q f47909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f47910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f47911i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f47912j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean f47913k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f47914l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static boolean f47915m;
    public static boolean n;
    public static boolean o;
    public static boolean p;
    public static Function0 q;

    static {
        n nVar = new n(a0.f87708a, 3);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        f47909g = kotlinx.coroutines.n.a(kotlinx.coroutines.scheduling.d.f88225a.plus(nVar));
    }

    public static void b(Context context) {
        Application application = b;
        if (application == null && context == null) {
            return;
        }
        if (context == null) {
            if (application == null) {
                Intrinsics.l("mContext");
                throw null;
            }
            context = application;
        }
        if (!Settings.canDrawOverlays(context) || !h.b(context.getApplicationContext()).b || androidx.camera.camera2.internal.compat.a.n(context).booleanValue() || p) {
            return;
        }
        LynxActivity.Companion.getClass();
        if (in.swiggy.android.swiggylynx.ui.h.c() || !f47913k) {
            return;
        }
        if (!f47910h) {
            in.swiggy.android.tejas.apiServices.f fVar = ChatBubbleService.y;
            com.facebook.appevents.cloudbridge.c.H(context);
        } else {
            if (o && n) {
                return;
            }
            int i2 = ChatBubbleServiceV2.w;
            org.slf4j.helpers.g.g0(context);
        }
    }

    public static void c() {
        boolean z = f47911i;
        if (z) {
            if (!f47910h || f47906d == null) {
                f1 f1Var = f47905c;
                if (f1Var != null) {
                    SharedPreferences sharedPreferences = f1Var.f57572c;
                    if (((in.swiggy.android.repositories.saveablecontexts.f) f1Var.b).T() && z && "true".equals(sharedPreferences.getString("enable_chat_bubble_v6", "true"))) {
                        f1Var.b();
                        String string = sharedPreferences.getString("chat_bubble_polling", "30000");
                        ((in.swiggy.android.chat.polling.a) f1Var.f57573d.get()).R3(f1Var.f57571a, new in.swiggy.android.tejas.feature.chathead.polling.a(string != null ? Long.parseLong(string) : 0L), new e1(f1Var));
                        return;
                    }
                    return;
                }
                return;
            }
            u1 u1Var = f47908f;
            if (u1Var != null) {
                p.c(u1Var);
            }
            f47908f = kotlinx.coroutines.n.w(f47909g, null, null, new ChatBubbleManager$listenToChatBubbleV2Events$1(), 3);
            g gVar = f47906d;
            if (gVar == null) {
                Intrinsics.l("chatPollingV2Manager");
                throw null;
            }
            if (((in.swiggy.android.repositories.saveablecontexts.f) gVar.f47926a).T()) {
                ((in.swiggy.android.feature.chatbubble.v2.viewmodel.a) gVar.b.get()).b(new com.google.android.gms.dynamic.d(gVar, 24));
            }
        }
    }

    public static void d(b bVar) {
        Application application = b;
        if (application == null) {
            return;
        }
        if (application == null) {
            Intrinsics.l("mContext");
            throw null;
        }
        if (f47910h) {
            int i2 = ChatBubbleServiceV2.w;
            org.slf4j.helpers.g.h0(application);
        } else {
            in.swiggy.android.tejas.apiServices.f fVar = ChatBubbleService.y;
            application.stopService(new Intent(application, (Class<?>) ChatBubbleService.class));
        }
    }

    public final void a() {
        g gVar;
        if (!f47910h || (gVar = f47906d) == null) {
            f1 f1Var = f47905c;
            if (f1Var != null) {
                f1Var.b();
            }
        } else {
            ((in.swiggy.android.feature.chatbubble.v2.viewmodel.a) gVar.b.get()).a();
        }
        d(this);
        f47912j = false;
        f47915m = false;
        u1 u1Var = f47908f;
        if (u1Var != null) {
            p.c(u1Var);
        }
    }
}
