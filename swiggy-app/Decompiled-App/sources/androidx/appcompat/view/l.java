package androidx.appcompat.view;

import android.view.animation.Interpolator;
import androidx.core.view.f1;
import androidx.core.view.g1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements com.google.android.play.core.splitinstall.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f396a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f400f;

    public l() {
        this.b = -1L;
        this.f400f = new k(this);
        this.f396a = new ArrayList();
    }

    public void a() {
        if (this.f397c) {
            Iterator it = this.f396a.iterator();
            while (it.hasNext()) {
                ((f1) it.next()).b();
            }
            this.f397c = false;
        }
    }

    public void b() {
        if (this.f397c) {
            return;
        }
        for (f1 f1Var : this.f396a) {
            long j2 = this.b;
            if (j2 >= 0) {
                f1Var.c(j2);
            }
            Interpolator interpolator = (Interpolator) this.f398d;
            if (interpolator != null) {
                f1Var.d(interpolator);
            }
            if (((g1) this.f399e) != null) {
                f1Var.e((k) this.f400f);
            }
            f1Var.f();
        }
        this.f397c = true;
    }

    @Override // com.google.android.play.core.splitinstall.i
    /* JADX INFO: renamed from: zza */
    public void mo0zza() {
        com.google.android.play.core.splitinstall.testing.a aVar = (com.google.android.play.core.splitinstall.testing.a) this.f400f;
        ArrayList arrayList = (ArrayList) this.f398d;
        long j2 = this.b;
        aVar.f22847l.addAll(this.f396a);
        aVar.f22848m.addAll(arrayList);
        Long lValueOf = Long.valueOf(j2);
        aVar.h(5, 0, lValueOf, lValueOf, null, null, null);
    }

    @Override // com.google.android.play.core.splitinstall.i
    public void zzb(int i2) {
        ((com.google.android.play.core.splitinstall.testing.a) this.f400f).h(6, i2, null, null, null, null, null);
    }

    @Override // com.google.android.play.core.splitinstall.i
    public void zzc() {
        if (this.f397c) {
            return;
        }
        com.google.android.play.core.splitinstall.testing.a aVar = (com.google.android.play.core.splitinstall.testing.a) this.f400f;
        ArrayList arrayList = (ArrayList) this.f399e;
        ArrayList arrayList2 = (ArrayList) this.f398d;
        long j2 = this.b;
        com.google.android.play.core.splitinstall.j jVarZza = aVar.f22844i.zza();
        l lVar = new l(aVar, this.f396a, arrayList2, j2, true, arrayList);
        com.google.android.play.core.splitinstall.internal.d dVar = (com.google.android.play.core.splitinstall.internal.d) jVarZza;
        dVar.getClass();
        if (com.google.android.play.core.splitcompat.a.f22752e.get() == null) {
            defpackage.e.f("Ingestion should only be called in SplitCompat mode.");
        } else {
            dVar.f22800d.execute(new androidx.core.provider.j(dVar, arrayList, lVar, false, 14));
        }
    }

    public l(com.google.android.play.core.splitinstall.testing.a aVar, ArrayList arrayList, ArrayList arrayList2, long j2, boolean z, ArrayList arrayList3) {
        this.f400f = aVar;
        this.f396a = arrayList;
        this.f398d = arrayList2;
        this.b = j2;
        this.f397c = z;
        this.f399e = arrayList3;
    }
}
