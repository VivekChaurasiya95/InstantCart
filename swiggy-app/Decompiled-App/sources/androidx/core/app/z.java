package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class z {
    public long A;
    public final boolean B;
    public final Notification C;
    public boolean D;
    public final ArrayList E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9689a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f9690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f9691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f9692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f9693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PendingIntent f9694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IconCompat f9695h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9696i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9697j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f9698k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public s0 f9699l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f9700m;
    public int n;
    public int o;
    public boolean p;
    public String q;
    public boolean r;
    public boolean s;
    public String t;
    public Bundle u;
    public int v;
    public int w;
    public RemoteViews x;
    public RemoteViews y;
    public String z;

    public z(Context context, String str) {
        this.b = new ArrayList();
        this.f9690c = new ArrayList();
        this.f9691d = new ArrayList();
        this.f9698k = true;
        this.s = false;
        this.v = 0;
        this.w = 0;
        Notification notification = new Notification();
        this.C = notification;
        this.f9689a = context;
        this.z = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f9697j = 0;
        this.E = new ArrayList();
        this.B = true;
    }

    public static CharSequence d(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final void a(int i2, String str, PendingIntent pendingIntent) {
        this.b.add(new t(i2, str, pendingIntent));
    }

    public final Notification b() {
        Notification notificationBuild;
        Bundle bundle;
        androidx.camera.camera2.internal.concurrent.a aVar = new androidx.camera.camera2.internal.concurrent.a(this);
        z zVar = (z) aVar.f1043e;
        s0 s0Var = zVar.f9699l;
        if (s0Var != null) {
            s0Var.b(aVar);
        }
        int i2 = aVar.b;
        int i3 = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) aVar.f1042d;
        if (i3 >= 26) {
            notificationBuild = builder.build();
        } else {
            notificationBuild = builder.build();
            if (i2 != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) != 0 && i2 == 2) {
                    notificationBuild.sound = null;
                    notificationBuild.vibrate = null;
                    notificationBuild.defaults &= -4;
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) == 0 && i2 == 1) {
                    notificationBuild.sound = null;
                    notificationBuild.vibrate = null;
                    notificationBuild.defaults &= -4;
                }
            }
        }
        RemoteViews remoteViews = zVar.x;
        if (remoteViews != null) {
            notificationBuild.contentView = remoteViews;
        }
        if (s0Var != null) {
            zVar.f9699l.getClass();
        }
        if (s0Var != null && (bundle = notificationBuild.extras) != null) {
            s0Var.a(bundle);
        }
        return notificationBuild;
    }

    public final Bundle c() {
        if (this.u == null) {
            this.u = new Bundle();
        }
        return this.u;
    }

    public final void e(boolean z) {
        j(16, z);
    }

    public final void f() {
        this.z = "com.google.android.gms.availability";
    }

    public final void g(PendingIntent pendingIntent) {
        this.f9694g = pendingIntent;
    }

    public final void h(CharSequence charSequence) {
        this.f9693f = d(charSequence);
    }

    public final void i(CharSequence charSequence) {
        this.f9692e = d(charSequence);
    }

    public final void j(int i2, boolean z) {
        Notification notification = this.C;
        if (z) {
            notification.flags = i2 | notification.flags;
        } else {
            notification.flags = (~i2) & notification.flags;
        }
    }

    public final void k(Bitmap bitmap) {
        IconCompat iconCompatD;
        if (bitmap == null) {
            iconCompatD = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f9689a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(androidx.core.c.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(androidx.core.c.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
                }
            }
            iconCompatD = IconCompat.d(bitmap);
        }
        this.f9695h = iconCompatD;
    }

    public final void l() {
        this.s = true;
    }

    public final void m() {
        this.f9697j = 2;
    }

    public final void n(int i2) {
        this.C.icon = i2;
    }

    public final void o(Uri uri) {
        Notification notification = this.C;
        notification.sound = uri;
        notification.audioStreamType = -1;
        notification.audioAttributes = y.a(y.d(y.c(y.b(), 4), 5));
    }

    public final void p(s0 s0Var) {
        if (this.f9699l != s0Var) {
            this.f9699l = s0Var;
            if (s0Var == null || s0Var.f9665a == this) {
                return;
            }
            s0Var.f9665a = this;
            p(s0Var);
        }
    }

    public final void q(CharSequence charSequence) {
        this.C.tickerText = d(charSequence);
    }

    public final void r(long j2) {
        this.C.when = j2;
    }

    public z(Context context) {
        this(context, null);
    }
}
