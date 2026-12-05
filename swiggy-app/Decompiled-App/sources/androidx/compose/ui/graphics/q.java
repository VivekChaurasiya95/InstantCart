package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class q extends b0 {
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7215c;

    /* JADX WARN: Illegal instructions before constructor call */
    public q(long j2, int i2) {
        ColorFilter porterDuffColorFilter;
        if (Build.VERSION.SDK_INT >= 29) {
            s.a();
            porterDuffColorFilter = r.a(i0.o(j2), b.o(i2));
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(i0.o(j2), b.p(i2));
        }
        super(porterDuffColorFilter);
        this.b = j2;
        this.f7215c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return a0.d(this.b, qVar.b) && this.f7215c == qVar.f7215c;
    }

    public final int hashCode() {
        int i2 = a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        return Integer.hashCode(this.f7215c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        androidx.appcompat.widget.a1.u(this.b, ", blendMode=", sb);
        sb.append((Object) com.facebook.appevents.cloudbridge.c.h0(this.f7215c));
        sb.append(')');
        return sb.toString();
    }
}
