package androidx.compose.foundation.shape;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.p0;
import androidx.compose.ui.graphics.q0;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class f implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f4511a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f4512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f4513d;

    public f(a aVar, a aVar2, a aVar3, a aVar4) {
        this.f4511a = aVar;
        this.b = aVar2;
        this.f4512c = aVar3;
        this.f4513d = aVar4;
    }

    @Override // androidx.compose.ui.graphics.z0
    public final i0 a(long j2, LayoutDirection layoutDirection, androidx.compose.ui.unit.d dVar) {
        float fA = this.f4511a.a(j2, dVar);
        float fA2 = this.b.a(j2, dVar);
        float fA3 = this.f4512c.a(j2, dVar);
        float fA4 = this.f4513d.a(j2, dVar);
        float fC = androidx.compose.ui.geometry.e.c(j2);
        float f2 = fA + fA4;
        if (f2 > fC) {
            float f3 = fC / f2;
            fA *= f3;
            fA4 *= f3;
        }
        float f4 = fA2 + fA3;
        if (f4 > fC) {
            float f5 = fC / f4;
            fA2 *= f5;
            fA3 *= f5;
        }
        if (fA < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fA2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fA3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fA4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            StringBuilder sbT = w.t("Corner size in Px can't be negative(topStart = ", fA, ", topEnd = ", fA2, ", bottomEnd = ");
            sbT.append(fA3);
            sbT.append(", bottomStart = ");
            sbT.append(fA4);
            sbT.append(")!");
            androidx.compose.foundation.internal.a.a(sbT.toString());
        }
        if (fA + fA2 + fA3 + fA4 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return new p0(u.a(0L, j2));
        }
        androidx.compose.ui.geometry.c cVarA = u.a(0L, j2);
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        float f6 = layoutDirection == layoutDirection2 ? fA : fA2;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
        if (layoutDirection == layoutDirection2) {
            fA = fA2;
        }
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fA)) << 32) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L);
        float f7 = layoutDirection == layoutDirection2 ? fA3 : fA4;
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f7)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L);
        if (layoutDirection != layoutDirection2) {
            fA4 = fA3;
        }
        return new q0(new androidx.compose.ui.geometry.d(cVarA.f6993a, cVarA.b, cVarA.f6994c, cVarA.f6995d, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(fA4)) << 32) | (((long) Float.floatToRawIntBits(fA4)) & 4294967295L)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f4511a, fVar.f4511a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f4512c, fVar.f4512c) && Intrinsics.e(this.f4513d, fVar.f4513d);
    }

    public final int hashCode() {
        return this.f4513d.hashCode() + ((this.f4512c.hashCode() + ((this.b.hashCode() + (this.f4511a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f4511a + ", topEnd = " + this.b + ", bottomEnd = " + this.f4512c + ", bottomStart = " + this.f4513d + ')';
    }
}
