package androidx.core.app;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 extends s0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9659h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public IconCompat f9661j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public IconCompat f9662k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public IconCompat f9663l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f9656e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f9657f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9658g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9660i = true;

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
    public final void a(Bundle bundle) {
        super.a(bundle);
        if (Build.VERSION.SDK_INT < 36) {
            ArrayList arrayList = this.f9656e;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            if (arrayList != null && !arrayList.isEmpty()) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    q0 q0Var = (q0) arrayList.get(i2);
                    if (q0Var.f9652a > 0) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("length", q0Var.f9652a);
                        bundle2.putInt("id", q0Var.b);
                        bundle2.putInt("colorInt", q0Var.f9653c);
                        arrayList2.add(bundle2);
                    }
                }
            }
            bundle.putParcelableArrayList("android.progressSegments", arrayList2);
            ArrayList arrayList3 = this.f9657f;
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    p0 p0Var = (p0) arrayList3.get(i3);
                    if (p0Var.f9648a >= 0) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putInt("position", p0Var.f9648a);
                        bundle3.putInt("id", p0Var.b);
                        bundle3.putInt("colorInt", p0Var.f9649c);
                        arrayList4.add(bundle3);
                    }
                }
            }
            bundle.putParcelableArrayList("android.progressPoints", arrayList4);
            bundle.putInt("android.progress", this.f9658g);
            bundle.putBoolean("android.progressIndeterminate", this.f9659h);
            bundle.putInt("android.progressMax", g());
            bundle.putBoolean("android.styledByProgress", this.f9660i);
            z zVar = this.f9665a;
            Context context = zVar != null ? zVar.f9689a : null;
            if (context != null) {
                IconCompat iconCompat = this.f9661j;
                if (iconCompat != null) {
                    bundle.putParcelable("android.progressTrackerIcon", iconCompat.i(context));
                } else {
                    bundle.remove("android.progressTrackerIcon");
                }
                IconCompat iconCompat2 = this.f9662k;
                if (iconCompat2 != null) {
                    bundle.putParcelable("android.progressStartIcon", iconCompat2.i(context));
                } else {
                    bundle.remove("android.progressStartIcon");
                }
                IconCompat iconCompat3 = this.f9663l;
                if (iconCompat3 != null) {
                    bundle.putParcelable("android.progressEndIcon", iconCompat3.i(context));
                } else {
                    bundle.remove("android.progressEndIcon");
                }
            }
        }
    }

    @Override // androidx.core.app.s0
    public final void b(androidx.camera.camera2.internal.concurrent.a aVar) {
        Notification.Builder builder = (Notification.Builder) aVar.f1042d;
        if (Build.VERSION.SDK_INT < 36) {
            int iG = g();
            builder.setProgress(iG, Math.min(this.f9658g, iG), this.f9659h);
            return;
        }
        Context context = (Context) aVar.f1041c;
        Notification.ProgressStyle progressStyle = new Notification.ProgressStyle();
        o0.h(progressStyle, this.f9660i);
        o0.a(progressStyle, this.f9658g);
        o0.c(progressStyle, this.f9659h);
        IconCompat iconCompat = this.f9662k;
        o0.f(progressStyle, iconCompat != null ? iconCompat.i(context) : null);
        IconCompat iconCompat2 = this.f9663l;
        o0.b(progressStyle, iconCompat2 != null ? iconCompat2.i(context) : null);
        IconCompat iconCompat3 = this.f9661j;
        o0.g(progressStyle, iconCompat3 != null ? iconCompat3.i(context) : null);
        o0.d(progressStyle, this.f9657f);
        o0.e(progressStyle, this.f9656e);
        builder.setStyle(progressStyle);
    }

    @Override // androidx.core.app.s0
    public final String d() {
        return "androidx.core.app.NotificationCompat$ProgressStyle";
    }

    @Override // androidx.core.app.s0
    public final void e(Bundle bundle) {
        super.e(bundle);
        ArrayList arrayListF = Build.VERSION.SDK_INT >= 34 ? androidx.core.os.d.f(bundle, "android.progressSegments", Bundle.class) : bundle.getParcelableArrayList("android.progressSegments");
        ArrayList arrayList = new ArrayList();
        if (arrayListF != null && !arrayListF.isEmpty()) {
            for (int i2 = 0; i2 < arrayListF.size(); i2++) {
                Bundle bundle2 = (Bundle) arrayListF.get(i2);
                int i3 = bundle2.getInt("length");
                if (i3 > 0) {
                    int i4 = bundle2.getInt("id");
                    int i5 = bundle2.getInt("colorInt", 0);
                    q0 q0Var = new q0(i3);
                    q0Var.b = i4;
                    q0Var.f9653c = i5;
                    arrayList.add(q0Var);
                }
            }
        }
        this.f9656e = arrayList;
        this.f9658g = bundle.getInt("android.progress", 0);
        this.f9659h = bundle.getBoolean("android.progressIndeterminate", false);
        this.f9660i = bundle.getBoolean("android.styledByProgress", true);
        ArrayList arrayListF2 = Build.VERSION.SDK_INT >= 34 ? androidx.core.os.d.f(bundle, "android.progressPoints", Bundle.class) : bundle.getParcelableArrayList("android.progressPoints");
        ArrayList arrayList2 = new ArrayList();
        if (arrayListF2 != null && !arrayListF2.isEmpty()) {
            for (int i6 = 0; i6 < arrayListF2.size(); i6++) {
                Bundle bundle3 = (Bundle) arrayListF2.get(i6);
                int i7 = bundle3.getInt("position");
                if (i7 >= 0) {
                    int i8 = bundle3.getInt("id");
                    int i9 = bundle3.getInt("colorInt", 0);
                    p0 p0Var = new p0();
                    p0Var.f9648a = i7;
                    p0Var.b = i8;
                    p0Var.f9649c = i9;
                    arrayList2.add(p0Var);
                }
            }
        }
        this.f9657f = arrayList2;
        this.f9661j = f((Parcelable) com.bumptech.glide.e.v(bundle, "android.progressTrackerIcon", Icon.class));
        this.f9662k = f((Parcelable) com.bumptech.glide.e.v(bundle, "android.progressStartIcon", Icon.class));
        this.f9663l = f((Parcelable) com.bumptech.glide.e.v(bundle, "android.progressEndIcon", Icon.class));
    }

    public final int g() {
        ArrayList arrayList = this.f9656e;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i2 = 0;
            int iAddExact = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                int i4 = ((q0) arrayList.get(i3)).f9652a;
                if (i4 > 0) {
                    try {
                        iAddExact = Math.addExact(iAddExact, i4);
                        i2++;
                    } catch (ArithmeticException unused) {
                        return 100;
                    }
                }
            }
            if (i2 != 0) {
                return iAddExact;
            }
        }
        return 100;
    }
}
