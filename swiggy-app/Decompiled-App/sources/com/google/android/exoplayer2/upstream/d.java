package com.google.android.exoplayer2.upstream;

import android.os.SystemClock;
import com.google.common.collect.ImmutableList;
import com.payu.threedsui.constants.UIConstant;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19561a;
    public final ArrayList b = new ArrayList(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f19563d;

    public d(boolean z) {
        this.f19561a = z;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void C(q qVar) {
        qVar.getClass();
        ArrayList arrayList = this.b;
        if (arrayList.contains(qVar)) {
            return;
        }
        arrayList.add(qVar);
        this.f19562c++;
    }

    public final void b(int i2) {
        m mVar = this.f19563d;
        int i3 = com.google.android.exoplayer2.util.x.f19759a;
        for (int i4 = 0; i4 < this.f19562c; i4++) {
            q qVar = (q) this.b.get(i4);
            boolean z = this.f19561a;
            synchronized (qVar) {
                ImmutableList immutableList = q.n;
                if (z && (mVar.f19619i & 8) != 8) {
                    qVar.f19652h += (long) i2;
                }
            }
        }
    }

    public final void d() {
        m mVar = this.f19563d;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        for (int i3 = 0; i3 < this.f19562c; i3++) {
            q qVar = (q) this.b.get(i3);
            boolean z = this.f19561a;
            synchronized (qVar) {
                try {
                    ImmutableList immutableList = q.n;
                    if (z && (mVar.f19619i & 8) != 8) {
                        com.google.android.exoplayer2.util.c.i(qVar.f19650f > 0);
                        qVar.f19648d.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int i4 = (int) (jElapsedRealtime - qVar.f19651g);
                        qVar.f19654j += (long) i4;
                        long j2 = qVar.f19655k;
                        long j3 = qVar.f19652h;
                        qVar.f19655k = j2 + j3;
                        if (i4 > 0) {
                            qVar.f19647c.a((j3 * 8000.0f) / i4, (int) Math.sqrt(j3));
                            if (qVar.f19654j >= UIConstant.DOUBLE_CLICK_TIME_INTERVAL || qVar.f19655k >= 524288) {
                                qVar.f19656l = (long) qVar.f19647c.b();
                            }
                            qVar.b(i4, qVar.f19652h, qVar.f19656l);
                            qVar.f19651g = jElapsedRealtime;
                            qVar.f19652h = 0L;
                        }
                        qVar.f19650f--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f19563d = null;
    }

    public final void e() {
        for (int i2 = 0; i2 < this.f19562c; i2++) {
            ((q) this.b.get(i2)).getClass();
        }
    }

    public final void f(m mVar) {
        this.f19563d = mVar;
        for (int i2 = 0; i2 < this.f19562c; i2++) {
            q qVar = (q) this.b.get(i2);
            boolean z = this.f19561a;
            synchronized (qVar) {
                try {
                    ImmutableList immutableList = q.n;
                    if (z && (mVar.f19619i & 8) != 8) {
                        if (qVar.f19650f == 0) {
                            qVar.f19648d.getClass();
                            qVar.f19651g = SystemClock.elapsedRealtime();
                        }
                        qVar.f19650f++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
