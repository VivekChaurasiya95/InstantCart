package androidx.dynamicanimation.animation;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.z0;
import in.swiggy.android.mvvm.home.e1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ io.ktor.client.plugins.api.c f10494a;

    public a(io.ktor.client.plugins.api.c cVar) {
        this.f10494a = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX WARN: Code duplicated, block: B:20:0x009f  */
    /* JADX WARN: Code duplicated, block: B:26:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:29:0x010d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        float f2;
        long j3;
        long j4;
        float f3;
        i iVar;
        float f4;
        float f5;
        i iVar2;
        boolean z;
        b bVar = (b) ((e1) this.f10494a.b).f57568a;
        long jUptimeMillis = SystemClock.uptimeMillis();
        ArrayList arrayList = bVar.b;
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        int i2 = 0;
        while (i2 < arrayList.size()) {
            h hVar = (h) arrayList.get(i2);
            if (hVar == null) {
                i2 = i2;
            } else {
                z0 z0Var = bVar.f10496a;
                Long l2 = (Long) z0Var.get(hVar);
                if (l2 == null) {
                    f2 = hVar.f10507g;
                    j3 = hVar.f10508h;
                    if (j3 == 0) {
                        hVar.f10508h = jUptimeMillis;
                        hVar.e(hVar.b);
                        i2 = i2;
                    } else {
                        j4 = jUptimeMillis - j3;
                        hVar.f10508h = jUptimeMillis;
                        f3 = hVar.f10513m;
                        iVar = hVar.f10512l;
                        if (f3 != Float.MAX_VALUE) {
                            double d2 = iVar.f10521i;
                            long j5 = j4 / 2;
                            androidx.compose.material.pullrefresh.a aVarD = iVar.d(hVar.b, hVar.f10502a, j5);
                            i iVar3 = hVar.f10512l;
                            iVar3.f10521i = hVar.f10513m;
                            hVar.f10513m = Float.MAX_VALUE;
                            androidx.compose.material.pullrefresh.a aVarD2 = iVar3.d(aVarD.f5831a, aVarD.b, j5);
                            hVar.b = aVarD2.f5831a;
                            hVar.f10502a = aVarD2.b;
                            f4 = Float.MAX_VALUE;
                        } else {
                            f4 = Float.MAX_VALUE;
                            androidx.compose.material.pullrefresh.a aVarD3 = iVar.d(hVar.b, hVar.f10502a, j4);
                            hVar.b = aVarD3.f5831a;
                            hVar.f10502a = aVarD3.b;
                        }
                        float fMax = Math.max(hVar.b, f2);
                        hVar.b = fMax;
                        float fMin = Math.min(fMax, f4);
                        hVar.b = fMin;
                        f5 = hVar.f10502a;
                        iVar2 = hVar.f10512l;
                        iVar2.getClass();
                        if (Math.abs(f5) < iVar2.f10517e) {
                            z = false;
                        } else {
                            z = false;
                        }
                        float fMin2 = Math.min(hVar.b, f4);
                        hVar.b = fMin2;
                        float fMax2 = Math.max(fMin2, f2);
                        hVar.b = fMax2;
                        hVar.e(fMax2);
                        if (z) {
                            hVar.d(false);
                        }
                    }
                } else if (l2.longValue() < jUptimeMillis2) {
                    z0Var.remove(hVar);
                    f2 = hVar.f10507g;
                    j3 = hVar.f10508h;
                    if (j3 == 0) {
                        hVar.f10508h = jUptimeMillis;
                        hVar.e(hVar.b);
                        i2 = i2;
                    } else {
                        j4 = jUptimeMillis - j3;
                        hVar.f10508h = jUptimeMillis;
                        f3 = hVar.f10513m;
                        iVar = hVar.f10512l;
                        if (f3 != Float.MAX_VALUE) {
                            double d3 = iVar.f10521i;
                            long j6 = j4 / 2;
                            androidx.compose.material.pullrefresh.a aVarD4 = iVar.d(hVar.b, hVar.f10502a, j6);
                            i iVar4 = hVar.f10512l;
                            iVar4.f10521i = hVar.f10513m;
                            hVar.f10513m = Float.MAX_VALUE;
                            androidx.compose.material.pullrefresh.a aVarD5 = iVar4.d(aVarD4.f5831a, aVarD4.b, j6);
                            hVar.b = aVarD5.f5831a;
                            hVar.f10502a = aVarD5.b;
                            f4 = Float.MAX_VALUE;
                        } else {
                            f4 = Float.MAX_VALUE;
                            androidx.compose.material.pullrefresh.a aVarD6 = iVar.d(hVar.b, hVar.f10502a, j4);
                            hVar.b = aVarD6.f5831a;
                            hVar.f10502a = aVarD6.b;
                        }
                        float fMax3 = Math.max(hVar.b, f2);
                        hVar.b = fMax3;
                        float fMin3 = Math.min(fMax3, f4);
                        hVar.b = fMin3;
                        f5 = hVar.f10502a;
                        iVar2 = hVar.f10512l;
                        iVar2.getClass();
                        if (Math.abs(f5) < iVar2.f10517e || Math.abs(fMin3 - ((float) iVar2.f10521i)) >= iVar2.f10516d) {
                            z = false;
                        } else {
                            hVar.b = (float) hVar.f10512l.f10521i;
                            hVar.f10502a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            z = true;
                        }
                        float fMin4 = Math.min(hVar.b, f4);
                        hVar.b = fMin4;
                        float fMax4 = Math.max(fMin4, f2);
                        hVar.b = fMax4;
                        hVar.e(fMax4);
                        if (z) {
                            hVar.d(false);
                        }
                    }
                } else {
                    i2 = i2;
                }
            }
            i2++;
        }
        if (bVar.f10499e) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (arrayList.get(size) == null) {
                    arrayList.remove(size);
                }
            }
            bVar.f10499e = false;
        }
        if (arrayList.size() > 0) {
            if (bVar.f10498d == null) {
                bVar.f10498d = new io.ktor.client.plugins.api.c(bVar.f10497c);
            }
            io.ktor.client.plugins.api.c cVar = bVar.f10498d;
            ((Choreographer) cVar.f85983c).postFrameCallback((a) cVar.f85984d);
        }
    }
}
