package in.swiggy.android.view.snowfall;

import androidx.camera.camera2.internal.l;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f68328a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f68329c;

    public /* synthetic */ c(int i2, int i3, int i4, boolean z) {
        this.f68328a = (i2 & 1) == 0 ? false : z;
        this.b = (i2 & 2) == 0 ? 30 : i3;
        if ((i2 & 4) == 0) {
            this.f68329c = 6;
        } else {
            this.f68329c = i4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f68328a == cVar.f68328a && this.b == cVar.b && this.f68329c == cVar.f68329c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f68329c) + l.b(this.b, Boolean.hashCode(this.f68328a) * 31, 31);
    }

    public final String toString() {
        return l.r(com.google.android.gms.internal.ads.a.i("SnowfallConfigs(enabled=", ", duration=", this.b, ", count=", this.f68328a), this.f68329c, ")");
    }

    public c() {
        this.f68328a = false;
        this.b = 30;
        this.f68329c = 6;
    }
}
