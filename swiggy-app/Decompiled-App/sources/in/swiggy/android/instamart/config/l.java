package in.swiggy.android.instamart.config;

import androidx.appcompat.widget.a1;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class l {

    @NotNull
    public static final k Companion = new k();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Lazy[] f53422m = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.imOverlay.multivariant.viewmodel.j(29)), null, null, null, null, null, null, null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f53423a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f53424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImReelSneakPeekTriggerMode f53425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f53426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f53427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f53428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double f53429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final double f53430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final double f53431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f53432k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final o f53433l;

    static {
        com.google.common.util.concurrent.c.G();
    }

    public /* synthetic */ l(int i2, boolean z, int i3, int i4, ImReelSneakPeekTriggerMode imReelSneakPeekTriggerMode, double d2, double d3, double d4, double d5, double d6, double d7, String str, o oVar) {
        this.f53423a = (i2 & 1) == 0 ? false : z;
        if ((i2 & 2) == 0) {
            this.b = 1;
        } else {
            this.b = i3;
        }
        if ((i2 & 4) == 0) {
            this.f53424c = 2;
        } else {
            this.f53424c = i4;
        }
        if ((i2 & 8) == 0) {
            this.f53425d = ImReelSneakPeekTriggerMode.THRESHOLD_PERCENTAGE;
        } else {
            this.f53425d = imReelSneakPeekTriggerMode;
        }
        if ((i2 & 16) == 0) {
            this.f53426e = 2.0d;
        } else {
            this.f53426e = d2;
        }
        if ((i2 & 32) == 0) {
            this.f53427f = 0.25d;
        } else {
            this.f53427f = d3;
        }
        if ((i2 & 64) == 0) {
            this.f53428g = 0.5d;
        } else {
            this.f53428g = d4;
        }
        if ((i2 & 128) == 0) {
            this.f53429h = 3.0d;
        } else {
            this.f53429h = d5;
        }
        this.f53430i = (i2 & 256) == 0 ? 0.3d : d6;
        this.f53431j = (i2 & 512) == 0 ? 84.0d : d7;
        this.f53432k = (i2 & 1024) == 0 ? "Swipe up to see more" : str;
        this.f53433l = (i2 & Barcode.FORMAT_PDF417) == 0 ? new o() : oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f53423a == lVar.f53423a && this.b == lVar.b && this.f53424c == lVar.f53424c && this.f53425d == lVar.f53425d && Double.compare(this.f53426e, lVar.f53426e) == 0 && Double.compare(this.f53427f, lVar.f53427f) == 0 && Double.compare(this.f53428g, lVar.f53428g) == 0 && Double.compare(this.f53429h, lVar.f53429h) == 0 && Double.compare(this.f53430i, lVar.f53430i) == 0 && Double.compare(this.f53431j, lVar.f53431j) == 0 && Intrinsics.e(this.f53432k, lVar.f53432k) && Intrinsics.e(this.f53433l, lVar.f53433l);
    }

    public final int hashCode() {
        return this.f53433l.hashCode() + w.b(a1.b(this.f53431j, a1.b(this.f53430i, a1.b(this.f53429h, a1.b(this.f53428g, a1.b(this.f53427f, a1.b(this.f53426e, (this.f53425d.hashCode() + androidx.camera.camera2.internal.l.b(this.f53424c, androidx.camera.camera2.internal.l.b(this.b, Boolean.hashCode(this.f53423a) * 31, 31), 31)) * 31, 31), 31), 31), 31), 31), 31), 31, this.f53432k);
    }

    public final String toString() {
        StringBuilder sbI = com.google.android.gms.internal.ads.a.i("ImReelSneakPeekConfig(isEnabled=", ", maxPerSession=", this.b, ", maxPerUserLifetime=", this.f53423a);
        sbI.append(this.f53424c);
        sbI.append(", triggerMode=");
        sbI.append(this.f53425d);
        sbI.append(", minTriggerDelay=");
        sbI.append(this.f53426e);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbI, ", thresholdPercentage=", this.f53427f, ", upAnimationDuration=");
        sbI.append(this.f53428g);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbI, ", holdDuration=", this.f53429h, ", downAnimationDuration=");
        sbI.append(this.f53430i);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbI, ", offset=", this.f53431j, ", labelText=");
        sbI.append(this.f53432k);
        sbI.append(", overlay=");
        sbI.append(this.f53433l);
        sbI.append(")");
        return sbI.toString();
    }

    public l() {
        ImReelSneakPeekTriggerMode imReelSneakPeekTriggerMode = ImReelSneakPeekTriggerMode.THRESHOLD_PERCENTAGE;
        o oVar = new o();
        imReelSneakPeekTriggerMode.getClass();
        this.f53423a = false;
        this.b = 1;
        this.f53424c = 2;
        this.f53425d = imReelSneakPeekTriggerMode;
        this.f53426e = 2.0d;
        this.f53427f = 0.25d;
        this.f53428g = 0.5d;
        this.f53429h = 3.0d;
        this.f53430i = 0.3d;
        this.f53431j = 84.0d;
        this.f53432k = "Swipe up to see more";
        this.f53433l = oVar;
    }
}
