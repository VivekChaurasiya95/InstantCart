package androidx.compose.animation.core;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.a4;
import com.google.android.gms.measurement.internal.i3;
import com.google.android.gms.measurement.internal.k3;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class d2 implements y1, com.google.android.exoplayer2.extractor.ogg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2505a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2507d;

    public d2(long j2, int i2) {
        com.google.android.exoplayer2.util.c.i(((com.google.android.exoplayer2.upstream.a) this.f2506c) == null);
        this.f2505a = j2;
        this.b = j2 + ((long) i2);
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    public void B(long j2) {
        long[] jArr = (long[]) ((com.airbnb.lottie.network.f) this.f2507d).b;
        this.b = jArr[com.google.android.exoplayer2.util.x.e(jArr, j2, true)];
    }

    @Override // androidx.compose.animation.core.y1
    public boolean a() {
        return true;
    }

    @Override // androidx.compose.animation.core.y1
    public long b(o oVar, o oVar2, o oVar3) {
        return Long.MAX_VALUE;
    }

    @Override // androidx.compose.animation.core.y1
    public o f(long j2, o oVar, o oVar2, o oVar3) {
        return ((a2) this.f2506c).f(j(j2), oVar, oVar2, k(j2, oVar, oVar3, oVar2));
    }

    @Override // androidx.compose.animation.core.y1
    public o g(long j2, o oVar, o oVar2, o oVar3) {
        return ((a2) this.f2506c).g(j(j2), oVar, oVar2, k(j2, oVar, oVar3, oVar2));
    }

    public void h(Object obj, Object obj2, coil3.memory.e eVar) {
        coil3.memory.e eVar2 = (coil3.memory.e) obj2;
        ((coil.memory.f) ((androidx.camera.core.streamsharing.h) this.f2507d).b).e((coil3.memory.a) obj, eVar2.f13687a, eVar2.b, eVar2.f13688c);
    }

    public long i() {
        if (this.b == -1) {
            long jL = 0;
            for (Map.Entry entry : ((LinkedHashMap) this.f2506c).entrySet()) {
                jL += l(entry.getKey(), entry.getValue());
            }
            this.b = jL;
        }
        return this.b;
    }

    public long j(long j2) {
        long j3 = this.b;
        if (j2 + j3 <= 0) {
            return 0L;
        }
        long j4 = j2 + j3;
        long j5 = this.f2505a;
        long j6 = j4 / j5;
        return (((RepeatMode) this.f2507d) == RepeatMode.Restart || j6 % 2 == 0) ? j4 - (j6 * j5) : ((j6 + 1) * j5) - j4;
    }

    public o k(long j2, o oVar, o oVar2, o oVar3) {
        long j3 = this.b;
        long j4 = j2 + j3;
        long j5 = this.f2505a;
        return j4 > j5 ? ((a2) this.f2506c).f(j5 - j3, oVar, oVar3, oVar2) : oVar2;
    }

    public long l(Object obj, Object obj2) throws Exception {
        try {
            long j2 = ((coil3.memory.e) obj2).f13688c;
            if (j2 >= 0) {
                return j2;
            }
            throw new IllegalStateException(("sizeOf(" + obj + ", " + obj2 + ") returned a negative value: " + j2).toString());
        } catch (Exception e2) {
            this.b = -1L;
            throw e2;
        }
    }

    public void m(long j2) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f2506c;
        while (i() > j2) {
            if (linkedHashMap.isEmpty()) {
                if (i() == 0) {
                    return;
                }
                defpackage.e.f("sizeOf() is returning inconsistent values");
                return;
            } else {
                Map.Entry entry = (Map.Entry) CollectionsKt.T(linkedHashMap.entrySet());
                Object key = entry.getKey();
                Object value = entry.getValue();
                linkedHashMap.remove(key);
                this.b = i() - l(key, value);
                h(key, value, null);
            }
        }
    }

    public boolean n(long j2, boolean z, boolean z2) {
        k3 k3Var = (k3) this.f2506c;
        i3 i3Var = (i3) this.f2507d;
        i3Var.v();
        i3Var.z();
        com.google.android.gms.measurement.internal.f1 f1Var = (com.google.android.gms.measurement.internal.f1) i3Var.b;
        if (f1Var.e()) {
            com.google.android.exoplayer2.util.s sVar = i3Var.t().r;
            f1Var.n.getClass();
            sVar.g(System.currentTimeMillis());
        }
        long j3 = j2 - this.f2505a;
        if (!z && j3 < 1000) {
            i3Var.zzj().o.c("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j3));
            return false;
        }
        if (!z2) {
            j3 = j2 - this.b;
            this.b = j2;
        }
        i3Var.zzj().o.c("Recording user engagement, ms", Long.valueOf(j3));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j3);
        a4.W(i3Var.x().C(!f1Var.f21416g.L()), bundle, true);
        if (!z2) {
            i3Var.w().b0(ComposeSessionReplayConstants.CSS.AUTO, "_e", bundle);
        }
        this.f2505a = j2;
        k3Var.a();
        k3Var.b(((Long) com.google.android.gms.measurement.internal.t.c0.a(null)).longValue());
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    public com.google.android.exoplayer2.extractor.s u() {
        com.google.android.exoplayer2.util.c.i(this.f2505a != -1);
        return new com.google.android.exoplayer2.extractor.n((com.google.android.exoplayer2.extractor.o) this.f2506c, this.f2505a);
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    public long y(com.google.android.exoplayer2.extractor.k kVar) {
        long j2 = this.b;
        if (j2 < 0) {
            return -1L;
        }
        long j3 = -(j2 + 2);
        this.b = -1L;
        return j3;
    }
}
