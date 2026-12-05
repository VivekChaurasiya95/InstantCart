package androidx.core.app;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f9668a;
    public IconCompat b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1[] f9669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f9673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PendingIntent f9674h;

    public t(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, h1[] h1VarArr, boolean z, boolean z2) {
        this.f9671e = true;
        this.b = iconCompat;
        if (iconCompat != null) {
            int i2 = iconCompat.f9756a;
            if ((i2 == -1 ? com.google.android.play.core.splitinstall.l.v(iconCompat.b) : i2) == 2) {
                this.f9672f = iconCompat.f();
            }
        }
        this.f9673g = z.d(charSequence);
        this.f9674h = pendingIntent;
        this.f9668a = bundle == null ? new Bundle() : bundle;
        this.f9669c = h1VarArr;
        this.f9670d = z;
        this.f9671e = z2;
    }

    public t(int i2, CharSequence charSequence, PendingIntent pendingIntent) {
        this(i2 != 0 ? IconCompat.e(null, "", i2) : null, charSequence, pendingIntent, new Bundle(), null, true, true);
    }
}
