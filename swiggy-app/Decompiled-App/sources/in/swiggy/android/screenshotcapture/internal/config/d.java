package in.swiggy.android.screenshotcapture.internal.config;

import androidx.appcompat.widget.a1;
import in.swiggy.android.pnrscan_kit.l;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f63063d = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new l(10))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f63064a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f63065c;

    public /* synthetic */ d(int i2, boolean z, int i3, Map map) {
        if ((i2 & 1) == 0) {
            this.f63064a = false;
        } else {
            this.f63064a = z;
        }
        if ((i2 & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i3;
        }
        if ((i2 & 4) == 0) {
            this.f63065c = p0.c();
        } else {
            this.f63065c = map;
        }
    }

    public final Map a() {
        return this.f63065c;
    }

    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f63064a == dVar.f63064a && this.b == dVar.b && Intrinsics.e(this.f63065c, dVar.f63065c);
    }

    public final int hashCode() {
        return this.f63065c.hashCode() + androidx.camera.camera2.internal.l.b(this.b, Boolean.hashCode(this.f63064a) * 31, 31);
    }

    public final String toString() {
        return a1.n(com.google.android.gms.internal.ads.a.i("RolloutConfigDto(enabled=", ", samplingPercent=", this.b, ", extraParams=", this.f63064a), this.f63065c, ")");
    }
}
