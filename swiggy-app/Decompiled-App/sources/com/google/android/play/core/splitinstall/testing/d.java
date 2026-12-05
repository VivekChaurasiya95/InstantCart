package com.google.android.play.core.splitinstall.testing;

import android.os.SystemClock;
import androidx.appcompat.view.l;
import com.google.android.play.core.splitinstall.j;
import com.google.android.play.core.splitinstall.zzo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22853a = 1;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f22854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f22855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f22856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f22857f;

    public /* synthetic */ d(a aVar, long j2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.b = aVar;
        this.f22854c = j2;
        this.f22855d = arrayList;
        this.f22856e = arrayList2;
        this.f22857f = arrayList3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22853a) {
            case 0:
                a aVar = this.b;
                zzo zzoVar = aVar.f22844i;
                if (!aVar.n.get()) {
                    j jVarZza = zzoVar.zza();
                    ArrayList arrayList = this.f22856e;
                    ArrayList arrayList2 = this.f22857f;
                    long j2 = this.f22854c;
                    if (jVarZza == null) {
                        aVar.f22847l.addAll(arrayList);
                        aVar.f22848m.addAll(arrayList2);
                        Long lValueOf = Long.valueOf(j2);
                        aVar.h(5, 0, lValueOf, lValueOf, null, null, null);
                    } else {
                        j jVarZza2 = zzoVar.zza();
                        ArrayList arrayList3 = this.f22855d;
                        l lVar = new l(aVar, arrayList, arrayList2, j2, false, arrayList3);
                        com.google.android.play.core.splitinstall.internal.d dVar = (com.google.android.play.core.splitinstall.internal.d) jVarZza2;
                        dVar.getClass();
                        if (com.google.android.play.core.splitcompat.a.f22752e.get() == null) {
                            defpackage.e.f("Ingestion should only be called in SplitCompat mode.");
                        } else {
                            dVar.f22800d.execute(new androidx.core.provider.j(dVar, arrayList3, lVar, false, 14));
                        }
                    }
                } else {
                    aVar.h(6, -6, null, null, null, null, null);
                }
                break;
            default:
                int i2 = 0;
                long jMin = 0;
                while (true) {
                    a aVar2 = this.b;
                    long j3 = this.f22854c;
                    if (i2 >= 3) {
                        aVar2.f22843h.execute(new d(aVar2, this.f22855d, this.f22856e, this.f22857f, j3));
                        break;
                    } else {
                        jMin = Math.min(j3, (j3 / 3) + jMin);
                        aVar2.h(2, 0, Long.valueOf(jMin), Long.valueOf(j3), null, null, null);
                        SystemClock.sleep(1000L);
                        int i3 = ((com.google.android.play.core.splitinstall.b) aVar2.f22846k.get()).b;
                        if (i3 != 9 && i3 != 7 && i3 != 6) {
                            i2++;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ d(a aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, long j2) {
        this.b = aVar;
        this.f22855d = arrayList;
        this.f22856e = arrayList2;
        this.f22857f = arrayList3;
        this.f22854c = j2;
    }
}
