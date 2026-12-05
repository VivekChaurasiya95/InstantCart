package in.swiggy.android.screenshotcapture.kit;

import androidx.appcompat.widget.a1;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class t {

    @NotNull
    public static final s Companion = new s();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f63375d = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.nux.feature.fraudDetection.a(19))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f63376a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f63377c;

    public /* synthetic */ t(int i2, boolean z, int i3, Map map) {
        if ((i2 & 1) == 0) {
            this.f63376a = false;
        } else {
            this.f63376a = z;
        }
        if ((i2 & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i3;
        }
        if ((i2 & 4) == 0) {
            this.f63377c = p0.c();
        } else {
            this.f63377c = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f63376a == tVar.f63376a && this.b == tVar.b && Intrinsics.e(this.f63377c, tVar.f63377c);
    }

    public final int hashCode() {
        return this.f63377c.hashCode() + androidx.camera.camera2.internal.l.b(this.b, Boolean.hashCode(this.f63376a) * 31, 31);
    }

    public final String toString() {
        return a1.n(com.google.android.gms.internal.ads.a.i("ScreenshotRolloutConfig(enabled=", ", samplingPercent=", this.b, ", extraParams=", this.f63376a), this.f63377c, ")");
    }

    public t() {
        Map mapC = p0.c();
        this.f63376a = false;
        this.b = 0;
        this.f63377c = mapC;
    }
}
