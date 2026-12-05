package in.swiggy.koordinates.compass.impl;

import android.location.Location;
import in.swiggy.koordinates.compass.core.dataModels.f;
import in.swiggy.koordinates.compass.core.dataModels.i;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements com.google.android.gms.location.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84999a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.compass.core.dataModels.b f85000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f85001d;

    public a(b bVar, in.swiggy.koordinates.compass.core.dataModels.b bVar2, long j2) {
        this.b = bVar;
        this.f85000c = bVar2;
        this.f85001d = j2;
    }

    public final void a(Location location) {
        location.getClass();
        int i2 = this.f84999a;
        in.swiggy.koordinates.compass.core.dataModels.b bVar = this.f85000c;
        long j2 = this.f85001d;
        b bVar2 = this.b;
        i iVarB = b.b(bVar2, location, i2, bVar, j2);
        if (iVarB instanceof f) {
            e eVar = o0.f88175a;
            n.w(n.a(d.f88225a), null, null, new AndroidGoogleGpsProvider$removeLocationUpdates$1(bVar2, (f) iVarB, this, null), 3);
        } else {
            if (b.a(bVar2, bVar2.b, iVarB) < 0) {
                bVar2.b = iVarB;
            }
            this.f84999a++;
        }
    }
}
