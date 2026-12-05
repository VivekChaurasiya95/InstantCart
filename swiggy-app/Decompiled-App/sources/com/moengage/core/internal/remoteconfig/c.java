package com.moengage.core.internal.remoteconfig;

import androidx.camera.camera2.internal.l;
import com.moengage.core.internal.model.remoteconfig.e;
import com.moengage.core.internal.model.remoteconfig.f;
import com.moengage.core.internal.model.remoteconfig.g;
import com.moengage.core.internal.model.remoteconfig.h;
import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24494a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moengage.core.internal.model.remoteconfig.c f24495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moengage.core.internal.model.remoteconfig.b f24496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.play.core.splitcompat.c f24497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f24498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f24499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.moengage.core.internal.model.remoteconfig.d f24500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f24501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f24502j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.moengage.core.internal.model.remoteconfig.a f24503k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.moengage.core.internal.model.f f24504l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f24505m;

    public c(boolean z, f fVar, com.moengage.core.internal.model.remoteconfig.c cVar, com.moengage.core.internal.model.remoteconfig.b bVar, com.google.android.play.core.splitcompat.c cVar2, e eVar, h hVar, com.moengage.core.internal.model.remoteconfig.d dVar, g gVar, long j2, com.moengage.core.internal.model.remoteconfig.a aVar, com.moengage.core.internal.model.f fVar2, a aVar2) {
        this.f24494a = z;
        this.b = fVar;
        this.f24495c = cVar;
        this.f24496d = bVar;
        this.f24497e = cVar2;
        this.f24498f = eVar;
        this.f24499g = hVar;
        this.f24500h = dVar;
        this.f24501i = gVar;
        this.f24502j = j2;
        this.f24503k = aVar;
        this.f24504l = fVar2;
        this.f24505m = aVar2;
    }

    public static c a(c cVar, e eVar) {
        boolean z = cVar.f24494a;
        f fVar = cVar.b;
        com.moengage.core.internal.model.remoteconfig.c cVar2 = cVar.f24495c;
        com.moengage.core.internal.model.remoteconfig.b bVar = cVar.f24496d;
        com.google.android.play.core.splitcompat.c cVar3 = cVar.f24497e;
        h hVar = cVar.f24499g;
        com.moengage.core.internal.model.remoteconfig.d dVar = cVar.f24500h;
        g gVar = cVar.f24501i;
        long j2 = cVar.f24502j;
        com.moengage.core.internal.model.remoteconfig.a aVar = cVar.f24503k;
        com.moengage.core.internal.model.f fVar2 = cVar.f24504l;
        a aVar2 = cVar.f24505m;
        cVar.getClass();
        return new c(z, fVar, cVar2, bVar, cVar3, eVar, hVar, dVar, gVar, j2, aVar, fVar2, aVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f24494a == cVar.f24494a && this.b.equals(cVar.b) && this.f24495c.equals(cVar.f24495c) && this.f24496d.equals(cVar.f24496d) && this.f24497e == cVar.f24497e && this.f24498f.equals(cVar.f24498f) && this.f24499g.equals(cVar.f24499g) && this.f24500h.equals(cVar.f24500h) && this.f24501i.equals(cVar.f24501i) && this.f24502j == cVar.f24502j && this.f24503k.equals(cVar.f24503k) && this.f24504l == cVar.f24504l && this.f24505m.equals(cVar.f24505m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f24505m.hashCode() + ((this.f24504l.hashCode() + ((this.f24503k.hashCode() + l.c(w.c(w.c(l.c((this.f24498f.hashCode() + ((this.f24497e.hashCode() + ((this.f24496d.hashCode() + ((this.f24495c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.f24494a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f24499g.f24451a), 31, this.f24500h.f24443a), 31, this.f24501i.f24450a), 31, this.f24502j)) * 31)) * 31);
    }

    public final String toString() {
        return "RemoteConfig(isAppEnabled=" + this.f24494a + ", moduleStatus=" + this.b + ", dataTrackingConfig=" + this.f24495c + ", analyticsConfig=" + this.f24496d + ", pushConfig=" + this.f24497e + ", logConfig=" + this.f24498f + ", rttConfig=" + this.f24499g + ", inAppConfig=" + this.f24500h + ", networkConfig=" + this.f24501i + ", syncInterval=" + this.f24502j + ", crashTrackerConfig=" + this.f24503k + ", accessibilityConfig=" + this.f24504l + ", dataCenterConfig=" + this.f24505m + ')';
    }
}
