package androidx.core.app;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes3.dex */
public final class w extends s0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IconCompat f9675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IconCompat f9676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9677g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f9678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9679i;

    public static IconCompat f(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        if (parcelable instanceof Icon) {
            return IconCompat.b((Icon) parcelable);
        }
        if (parcelable instanceof Bitmap) {
            return IconCompat.d((Bitmap) parcelable);
        }
        return null;
    }

    @Override // androidx.core.app.s0
    public final void b(androidx.camera.camera2.internal.concurrent.a aVar) {
        Bitmap bitmapC;
        Notification.Builder builder = (Notification.Builder) aVar.f1042d;
        Context context = (Context) aVar.f1041c;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.f9675e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                v.a(bigContentTitle, iconCompat.i(context));
            } else {
                int iV = iconCompat.f9756a;
                if (iV == -1) {
                    iV = com.google.android.play.core.splitinstall.l.v(iconCompat.b);
                }
                if (iV == 1) {
                    IconCompat iconCompat2 = this.f9675e;
                    int i2 = iconCompat2.f9756a;
                    if (i2 == -1) {
                        Object obj = iconCompat2.b;
                        bitmapC = obj instanceof Bitmap ? (Bitmap) obj : null;
                    } else if (i2 == 1) {
                        bitmapC = (Bitmap) iconCompat2.b;
                    } else {
                        if (i2 != 5) {
                            com.facebook.appevents.h.j(iconCompat2, "called getBitmap() on ");
                            return;
                        }
                        bitmapC = IconCompat.c((Bitmap) iconCompat2.b, true);
                    }
                    bigContentTitle = bigContentTitle.bigPicture(bitmapC);
                }
            }
        }
        if (this.f9677g) {
            IconCompat iconCompat3 = this.f9676f;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                u.a(bigContentTitle, iconCompat3.i(context));
            }
        }
        if (this.f9667d) {
            bigContentTitle.setSummaryText(this.f9666c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            v.c(bigContentTitle, this.f9679i);
            v.b(bigContentTitle, this.f9678h);
        }
    }

    @Override // androidx.core.app.s0
    public final String d() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }

    @Override // androidx.core.app.s0
    public final void e(Bundle bundle) {
        super.e(bundle);
        if (bundle.containsKey("android.largeIcon.big")) {
            this.f9676f = f(bundle.getParcelable("android.largeIcon.big"));
            this.f9677g = true;
        }
        Parcelable parcelable = bundle.getParcelable("android.picture");
        this.f9675e = parcelable != null ? f(parcelable) : f(bundle.getParcelable("android.pictureIcon"));
        this.f9679i = bundle.getBoolean("android.showBigPictureWhenCollapsed");
    }
}
