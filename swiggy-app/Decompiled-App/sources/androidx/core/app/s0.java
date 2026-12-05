package androidx.core.app;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f9665a;
    public CharSequence b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f9666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9667d = false;

    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:97:0x0179  */
    public static s0 c(Notification notification) {
        s0 n0Var;
        Bundle bundle = notification.extras;
        if (bundle != null) {
            String string = bundle.getString("androidx.core.app.extra.COMPAT_TEMPLATE");
            boolean z = false;
            if (string != null) {
                switch (string) {
                    case "androidx.core.app.NotificationCompat$ProgressStyle":
                        n0Var = new r0();
                        break;
                    case "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle":
                        n0Var = new g0();
                        break;
                    case "androidx.core.app.NotificationCompat$BigPictureStyle":
                        n0Var = new w();
                        break;
                    case "androidx.core.app.NotificationCompat$CallStyle":
                        n0Var = new e0();
                        break;
                    case "androidx.core.app.NotificationCompat$InboxStyle":
                        n0Var = new x(1);
                        break;
                    case "androidx.core.app.NotificationCompat$BigTextStyle":
                        n0Var = new x(z);
                        break;
                    case "androidx.core.app.NotificationCompat$MessagingStyle":
                        n0Var = new n0();
                        break;
                    default:
                        n0Var = null;
                        break;
                }
            } else {
                n0Var = null;
            }
            if (n0Var == null) {
                if (bundle.containsKey("android.selfDisplayName") || bundle.containsKey("android.messagingStyleUser")) {
                    n0Var = new n0();
                } else if (bundle.containsKey("android.picture") || bundle.containsKey("android.pictureIcon")) {
                    n0Var = new w();
                } else if (bundle.containsKey("android.bigText")) {
                    n0Var = new x(z);
                } else if (bundle.containsKey("android.textLines")) {
                    n0Var = new x(1);
                } else if (bundle.containsKey("android.callType")) {
                    n0Var = new e0();
                } else if (bundle.containsKey("android.progressSegments") || bundle.containsKey("android.progressPoints")) {
                    n0Var = new r0();
                } else {
                    String string2 = bundle.getString("android.template");
                    if (string2 == null) {
                        n0Var = null;
                    } else if (string2.equals(Notification.BigPictureStyle.class.getName())) {
                        n0Var = new w();
                    } else if (string2.equals(Notification.BigTextStyle.class.getName())) {
                        n0Var = new x(z);
                    } else if (string2.equals(Notification.InboxStyle.class.getName())) {
                        n0Var = new x(1);
                    } else if (Build.VERSION.SDK_INT >= 36 && string2.equals(Notification.ProgressStyle.class.getName())) {
                        n0Var = new r0();
                    } else if (string2.equals(Notification.MessagingStyle.class.getName())) {
                        n0Var = new n0();
                    } else if (string2.equals(Notification.DecoratedCustomViewStyle.class.getName())) {
                        n0Var = new g0();
                    } else {
                        n0Var = null;
                    }
                }
            }
            if (n0Var != null) {
                try {
                    n0Var.e(bundle);
                    return n0Var;
                } catch (ClassCastException unused) {
                    return null;
                }
            }
        }
        return null;
    }

    public void a(Bundle bundle) {
        if (this.f9667d) {
            bundle.putCharSequence("android.summaryText", this.f9666c);
        }
        CharSequence charSequence = this.b;
        if (charSequence != null) {
            bundle.putCharSequence("android.title.big", charSequence);
        }
        bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", d());
    }

    public abstract void b(androidx.camera.camera2.internal.concurrent.a aVar);

    public abstract String d();

    public void e(Bundle bundle) {
        if (bundle.containsKey("android.summaryText")) {
            this.f9666c = bundle.getCharSequence("android.summaryText");
            this.f9667d = true;
        }
        this.b = bundle.getCharSequence("android.title.big");
    }
}
