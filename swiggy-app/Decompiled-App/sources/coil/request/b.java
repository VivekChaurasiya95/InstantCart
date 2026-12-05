package coil.request;

import android.graphics.Bitmap;
import coil.size.Precision;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f13319a;
    public final z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f13320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f13321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final coil.transition.c f13322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Precision f13323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bitmap.Config f13324g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f13325h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CachePolicy f13326i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CachePolicy f13327j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CachePolicy f13328k;

    public b() {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a.f87714d;
        kotlinx.coroutines.scheduling.d dVar2 = kotlinx.coroutines.scheduling.d.f88225a;
        Precision precision = Precision.AUTOMATIC;
        Bitmap.Config config = coil.util.h.b;
        CachePolicy cachePolicy = CachePolicy.ENABLED;
        this.f13319a = dVar;
        this.b = dVar2;
        this.f13320c = dVar2;
        this.f13321d = dVar2;
        this.f13322e = coil.transition.e.f13412a;
        this.f13323f = precision;
        this.f13324g = config;
        this.f13325h = true;
        this.f13326i = cachePolicy;
        this.f13327j = cachePolicy;
        this.f13328k = cachePolicy;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f13319a, bVar.f13319a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f13320c, bVar.f13320c) && Intrinsics.e(this.f13321d, bVar.f13321d) && Intrinsics.e(this.f13322e, bVar.f13322e) && this.f13323f == bVar.f13323f && this.f13324g == bVar.f13324g && this.f13325h == bVar.f13325h && this.f13326i == bVar.f13326i && this.f13327j == bVar.f13327j && this.f13328k == bVar.f13328k;
    }

    public final int hashCode() {
        int iHashCode = (this.f13321d.hashCode() + ((this.f13320c.hashCode() + ((this.b.hashCode() + (this.f13319a.hashCode() * 31)) * 31)) * 31)) * 31;
        this.f13322e.getClass();
        return this.f13328k.hashCode() + ((this.f13327j.hashCode() + ((this.f13326i.hashCode() + defpackage.w.c(defpackage.w.c((this.f13324g.hashCode() + ((this.f13323f.hashCode() + ((coil.transition.c.class.hashCode() + iHashCode) * 31)) * 31)) * 31, 31, this.f13325h), 923521, false)) * 31)) * 31);
    }
}
