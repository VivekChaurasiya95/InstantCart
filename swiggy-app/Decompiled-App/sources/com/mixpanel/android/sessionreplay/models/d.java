package com.mixpanel.android.sessionreplay.models;

import androidx.appcompat.widget.a1;
import com.mixpanel.android.sessionreplay.sensitive_views.AutoMaskedView;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final KSerializer[] f23654g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f23655a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f23657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Set f23658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23659f;

    static {
        AutoMaskedView[] autoMaskedViewArrValues = AutoMaskedView.values();
        autoMaskedViewArrValues.getClass();
        f23654g = new KSerializer[]{null, null, null, null, new kotlinx.serialization.internal.e(new kotlinx.serialization.internal.b0("com.mixpanel.android.sessionreplay.sensitive_views.AutoMaskedView", autoMaskedViewArrValues), 1), null};
        kotlinx.serialization.json.s.a(new a(0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f23655a == dVar.f23655a && this.b == dVar.b && this.f23656c == dVar.f23656c && Double.compare(this.f23657d, dVar.f23657d) == 0 && Intrinsics.e(this.f23658e, dVar.f23658e) && this.f23659f == dVar.f23659f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f23659f) + androidx.compose.ui.unit.a.c(this.f23658e, a1.b(this.f23657d, defpackage.w.c(androidx.camera.camera2.internal.l.c(Boolean.hashCode(this.f23655a) * 31, 31, this.b), 31, this.f23656c), 31), 31);
    }

    public final String toString() {
        boolean z = this.f23655a;
        long j2 = this.b;
        boolean z2 = this.f23656c;
        double d2 = this.f23657d;
        Set set = this.f23658e;
        boolean z3 = this.f23659f;
        StringBuilder sb = new StringBuilder("MPSessionReplayConfig(wifiOnly=");
        sb.append(z);
        sb.append(", flushInterval=");
        sb.append(j2);
        sb.append(", autoStartRecording=");
        sb.append(z2);
        sb.append(", recordingSessionsPercent=");
        sb.append(d2);
        sb.append(", autoMaskedViews=");
        sb.append(set);
        return com.airbnb.lottie.compose.a.q(sb, ", enableLogging=", z3, ")");
    }
}
