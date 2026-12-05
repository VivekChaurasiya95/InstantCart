package com.swiggy.app.core.deviceid.lib;

import com.swiggy.app.core.deviceid.lib.info.a0;
import com.swiggy.app.core.deviceid.lib.info.e1;
import com.swiggy.app.core.deviceid.lib.info.f2;
import com.swiggy.app.core.deviceid.lib.info.g0;
import com.swiggy.app.core.deviceid.lib.info.i2;
import com.swiggy.app.core.deviceid.lib.info.j0;
import com.swiggy.app.core.deviceid.lib.info.k1;
import com.swiggy.app.core.deviceid.lib.info.l2;
import com.swiggy.app.core.deviceid.lib.info.m0;
import com.swiggy.app.core.deviceid.lib.info.n1;
import com.swiggy.app.core.deviceid.lib.info.p0;
import com.swiggy.app.core.deviceid.lib.info.q1;
import com.swiggy.app.core.deviceid.lib.info.r;
import com.swiggy.app.core.deviceid.lib.info.t1;
import com.swiggy.app.core.deviceid.lib.info.v0;
import com.swiggy.app.core.deviceid.lib.info.w1;
import com.swiggy.app.core.deviceid.lib.info.y0;
import com.swiggy.app.core.deviceid.lib.info.z1;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();
    public static final KSerializer[] w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f26355a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f26356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0 f26357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.swiggy.app.core.deviceid.lib.info.l f26358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f26359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g0 f26360g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j0 f26361h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m0 f26362i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p0 f26363j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final y0 f26364k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e1 f26365l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k1 f26366m;
    public final n1 n;
    public final q1 o;
    public final t1 p;
    public final w1 q;
    public final f2 r;
    public final i2 s;
    public final l2 t;
    public final z1 u;
    public final v0 v;

    static {
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        w = new KSerializer[]{null, new r0(z1Var, z1Var), new r0(z1Var, z1Var), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    }

    public c(long j2, Map map, Map map2, a0 a0Var, com.swiggy.app.core.deviceid.lib.info.l lVar, r rVar, g0 g0Var, j0 j0Var, m0 m0Var, p0 p0Var, y0 y0Var, e1 e1Var, k1 k1Var, n1 n1Var, q1 q1Var, t1 t1Var, w1 w1Var, f2 f2Var, i2 i2Var, l2 l2Var, z1 z1Var, v0 v0Var) {
        map.getClass();
        map2.getClass();
        a0Var.getClass();
        lVar.getClass();
        rVar.getClass();
        g0Var.getClass();
        j0Var.getClass();
        m0Var.getClass();
        p0Var.getClass();
        y0Var.getClass();
        e1Var.getClass();
        k1Var.getClass();
        n1Var.getClass();
        q1Var.getClass();
        t1Var.getClass();
        w1Var.getClass();
        f2Var.getClass();
        i2Var.getClass();
        l2Var.getClass();
        z1Var.getClass();
        v0Var.getClass();
        this.f26355a = j2;
        this.b = map;
        this.f26356c = map2;
        this.f26357d = a0Var;
        this.f26358e = lVar;
        this.f26359f = rVar;
        this.f26360g = g0Var;
        this.f26361h = j0Var;
        this.f26362i = m0Var;
        this.f26363j = p0Var;
        this.f26364k = y0Var;
        this.f26365l = e1Var;
        this.f26366m = k1Var;
        this.n = n1Var;
        this.o = q1Var;
        this.p = t1Var;
        this.q = w1Var;
        this.r = f2Var;
        this.s = i2Var;
        this.t = l2Var;
        this.u = z1Var;
        this.v = v0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f26355a == cVar.f26355a && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f26356c, cVar.f26356c) && Intrinsics.e(this.f26357d, cVar.f26357d) && Intrinsics.e(this.f26358e, cVar.f26358e) && Intrinsics.e(this.f26359f, cVar.f26359f) && Intrinsics.e(this.f26360g, cVar.f26360g) && Intrinsics.e(this.f26361h, cVar.f26361h) && Intrinsics.e(this.f26362i, cVar.f26362i) && Intrinsics.e(this.f26363j, cVar.f26363j) && Intrinsics.e(this.f26364k, cVar.f26364k) && Intrinsics.e(this.f26365l, cVar.f26365l) && Intrinsics.e(this.f26366m, cVar.f26366m) && Intrinsics.e(this.n, cVar.n) && Intrinsics.e(this.o, cVar.o) && Intrinsics.e(this.p, cVar.p) && Intrinsics.e(this.q, cVar.q) && Intrinsics.e(this.r, cVar.r) && Intrinsics.e(this.s, cVar.s) && Intrinsics.e(this.t, cVar.t) && Intrinsics.e(this.u, cVar.u) && Intrinsics.e(this.v, cVar.v);
    }

    public final int hashCode() {
        return this.v.f26498a.hashCode() + ((this.u.hashCode() + ((this.t.hashCode() + ((this.s.hashCode() + ((this.r.hashCode() + ((this.q.hashCode() + ((this.p.hashCode() + ((this.o.hashCode() + ((this.n.hashCode() + ((this.f26366m.hashCode() + androidx.camera.camera2.internal.l.d((this.f26364k.hashCode() + ((this.f26363j.hashCode() + ((this.f26362i.hashCode() + ((this.f26361h.hashCode() + ((this.f26360g.hashCode() + androidx.camera.camera2.internal.l.d((this.f26358e.hashCode() + androidx.camera.camera2.internal.l.d(androidx.activity.a.d(this.f26356c, androidx.activity.a.d(this.b, Long.hashCode(this.f26355a) * 31, 31), 31), 31, this.f26357d.f26385a)) * 31, 31, this.f26359f.f26476a)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f26365l.f26402a)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DeviceId(timestamp=" + this.f26355a + ", injectedSignals=" + this.b + ", generatedSignals=" + this.f26356c + ", codecInfo=" + this.f26357d + ", batteryInfo=" + this.f26358e + ", cameraInfo=" + this.f26359f + ", cpuInfo=" + this.f26360g + ", devicePersonalizationInfo=" + this.f26361h + ", deviceSecurityInfo=" + this.f26362i + ", fingerPrintSensorInfo=" + this.f26363j + ", gpuInfo=" + this.f26364k + ", inputDevicesInfo=" + this.f26365l + ", locationInfo=" + this.f26366m + ", memoryInfo=" + this.n + ", networkInfo=" + this.o + ", osBuildInfo=" + this.p + ", packageManagerInfo=" + this.q + ", sensorsInfo=" + this.r + ", settingsInfo=" + this.s + ", systemInfo=" + this.t + ", screenInfo=" + this.u + ", fjsSignalsInfo=" + this.v + ")";
    }

    public /* synthetic */ c(int i2, long j2, Map map, Map map2, a0 a0Var, com.swiggy.app.core.deviceid.lib.info.l lVar, r rVar, g0 g0Var, j0 j0Var, m0 m0Var, p0 p0Var, y0 y0Var, e1 e1Var, k1 k1Var, n1 n1Var, q1 q1Var, t1 t1Var, w1 w1Var, f2 f2Var, i2 i2Var, l2 l2Var, z1 z1Var, v0 v0Var) {
        if (4194303 != (i2 & 4194303)) {
            a2.b(i2, 4194303, a.f26354a.getDescriptor());
            throw null;
        }
        this.f26355a = j2;
        this.b = map;
        this.f26356c = map2;
        this.f26357d = a0Var;
        this.f26358e = lVar;
        this.f26359f = rVar;
        this.f26360g = g0Var;
        this.f26361h = j0Var;
        this.f26362i = m0Var;
        this.f26363j = p0Var;
        this.f26364k = y0Var;
        this.f26365l = e1Var;
        this.f26366m = k1Var;
        this.n = n1Var;
        this.o = q1Var;
        this.p = t1Var;
        this.q = w1Var;
        this.r = f2Var;
        this.s = i2Var;
        this.t = l2Var;
        this.u = z1Var;
        this.v = v0Var;
    }
}
