package in.swiggy.dls.componentkit.orderTracking.orderStatus.models;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends androidx.camera.core.c {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f81320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f81321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f81322e;

    public h(String str, f fVar, f fVar2, in.swiggy.android.tejas.feature.tracking.a aVar) {
        str.getClass();
        aVar.getClass();
        this.b = str;
        this.f81320c = fVar;
        this.f81321d = fVar2;
        this.f81322e = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.b, hVar.b) && this.f81320c.equals(hVar.f81320c) && this.f81321d.equals(hVar.f81321d) && Intrinsics.e(this.f81322e, hVar.f81322e);
    }

    public final int hashCode() {
        return this.f81322e.hashCode() + ((this.f81321d.hashCode() + ((this.f81320c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "BulletView(title=" + this.b + ", line1Info=" + this.f81320c + ", line2Info=" + this.f81321d + ", getImageSpan=" + this.f81322e + ")";
    }
}
