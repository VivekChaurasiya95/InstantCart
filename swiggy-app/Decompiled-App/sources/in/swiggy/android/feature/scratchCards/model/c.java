package in.swiggy.android.feature.scratchCards.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import defpackage.w;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Lazy[] f50072l = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.feature.rating.sampling.ui.c(1)), null, null, null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f50073a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f50074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f50075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f50076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f50077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f50078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f50079h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f50080i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f50081j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f50082k;

    public /* synthetic */ c(int i2, boolean z, float f2, float f3, boolean z2, boolean z3, float f4, List list, float f5, float f6, float f7, float f8) {
        if ((i2 & 1) == 0) {
            this.f50073a = true;
        } else {
            this.f50073a = z;
        }
        if ((i2 & 2) == 0) {
            this.b = 15.0f;
        } else {
            this.b = f2;
        }
        if ((i2 & 4) == 0) {
            this.f50074c = 0.7f;
        } else {
            this.f50074c = f3;
        }
        if ((i2 & 8) == 0) {
            this.f50075d = true;
        } else {
            this.f50075d = z2;
        }
        if ((i2 & 16) == 0) {
            this.f50076e = true;
        } else {
            this.f50076e = z3;
        }
        if ((i2 & 32) == 0) {
            this.f50077f = 0.15f;
        } else {
            this.f50077f = f4;
        }
        if ((i2 & 64) == 0) {
            this.f50078g = z.c("#4DFFFFFF");
        } else {
            this.f50078g = list;
        }
        if ((i2 & 128) == 0) {
            this.f50079h = 1.2f;
        } else {
            this.f50079h = f5;
        }
        if ((i2 & 256) == 0) {
            this.f50080i = 1.0f;
        } else {
            this.f50080i = f6;
        }
        if ((i2 & 512) == 0) {
            this.f50081j = 135.0f;
        } else {
            this.f50081j = f7;
        }
        if ((i2 & 1024) == 0) {
            this.f50082k = 0.4f;
        } else {
            this.f50082k = f8;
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
        return this.f50073a == cVar.f50073a && Float.compare(this.b, cVar.b) == 0 && Float.compare(this.f50074c, cVar.f50074c) == 0 && this.f50075d == cVar.f50075d && this.f50076e == cVar.f50076e && Float.compare(this.f50077f, cVar.f50077f) == 0 && Intrinsics.e(this.f50078g, cVar.f50078g) && Float.compare(this.f50079h, cVar.f50079h) == 0 && Float.compare(this.f50080i, cVar.f50080i) == 0 && Float.compare(this.f50081j, cVar.f50081j) == 0 && Float.compare(this.f50082k, cVar.f50082k) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f50082k) + a1.c(this.f50081j, a1.c(this.f50080i, a1.c(this.f50079h, l.d(a1.c(this.f50077f, w.c(w.c(a1.c(this.f50074c, a1.c(this.b, Boolean.hashCode(this.f50073a) * 31, 31), 31), 31, this.f50075d), 31, this.f50076e), 31), 31, this.f50078g), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayV2TiltConfig(isEnabled=");
        sb.append(this.f50073a);
        sb.append(", intensity=");
        sb.append(this.b);
        sb.append(", sensitivity=");
        k.z(sb, this.f50074c, ", enableX=", this.f50075d, ", enableY=");
        sb.append(this.f50076e);
        sb.append(", smoothing=");
        sb.append(this.f50077f);
        sb.append(", holographicColors=");
        sb.append(this.f50078g);
        sb.append(", glareIntensity=");
        sb.append(this.f50079h);
        sb.append(", glareWidth=");
        com.google.android.gms.internal.ads.a.x(sb, this.f50080i, ", angle=", this.f50081j, ", speed=");
        return androidx.activity.a.h(this.f50082k, ")", sb);
    }

    public c() {
        List listC = z.c("#4DFFFFFF");
        listC.getClass();
        this.f50073a = true;
        this.b = 15.0f;
        this.f50074c = 0.7f;
        this.f50075d = true;
        this.f50076e = true;
        this.f50077f = 0.15f;
        this.f50078g = listC;
        this.f50079h = 1.2f;
        this.f50080i = 1.0f;
        this.f50081j = 135.0f;
        this.f50082k = 0.4f;
    }
}
