package in.swiggy.android.commonapp_kit.feature.header;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.feature.header.model.AnimationSequence;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.header.model.g f31842a;
    public final in.swiggy.android.tejas.feature.header.model.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.header.model.a f31843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnimationSequence f31846f;

    public f(in.swiggy.android.tejas.feature.header.model.g gVar, in.swiggy.android.tejas.feature.header.model.b bVar, in.swiggy.android.tejas.feature.header.model.a aVar, boolean z, int i2, AnimationSequence animationSequence) {
        gVar.getClass();
        this.f31842a = gVar;
        this.b = bVar;
        this.f31843c = aVar;
        this.f31844d = z;
        this.f31845e = i2;
        this.f31846f = animationSequence;
    }

    @Override // in.swiggy.android.commonapp_kit.feature.header.g
    public final in.swiggy.android.tejas.feature.header.model.a a() {
        return this.f31843c;
    }

    public final int b() {
        return this.f31845e;
    }

    public final AnimationSequence c() {
        return this.f31846f;
    }

    public final boolean d() {
        return this.f31844d;
    }

    public final in.swiggy.android.tejas.feature.header.model.g e() {
        return this.f31842a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f31842a, fVar.f31842a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f31843c, fVar.f31843c) && this.f31844d == fVar.f31844d && this.f31845e == fVar.f31845e && this.f31846f == fVar.f31846f;
    }

    public final int hashCode() {
        int iHashCode = this.f31842a.hashCode() * 31;
        in.swiggy.android.tejas.feature.header.model.b bVar = this.b;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        in.swiggy.android.tejas.feature.header.model.a aVar = this.f31843c;
        int iB = l.b(this.f31845e, w.c((iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31, 31, this.f31844d), 31);
        AnimationSequence animationSequence = this.f31846f;
        return iB + (animationSequence != null ? animationSequence.hashCode() : 0);
    }

    public final String toString() {
        return "SurgeActive(surge=" + this.f31842a + ", logoWidget=" + this.b + ", account=" + this.f31843c + ", skipAnimation=" + this.f31844d + ", animationKey=" + this.f31845e + ", animationSequence=" + this.f31846f + ")";
    }
}
