package androidx.compose.foundation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.ui.graphics.i f5310a = null;
    public androidx.compose.ui.graphics.c b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.ui.graphics.drawscope.b f5311c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.ui.graphics.l f5312d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f5310a, uVar.f5310a) && Intrinsics.e(this.b, uVar.b) && Intrinsics.e(this.f5311c, uVar.f5311c) && Intrinsics.e(this.f5312d, uVar.f5312d);
    }

    public final androidx.compose.ui.graphics.l g() {
        androidx.compose.ui.graphics.l lVar = this.f5312d;
        if (lVar != null) {
            return lVar;
        }
        androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
        this.f5312d = lVarA;
        return lVarA;
    }

    public final int hashCode() {
        androidx.compose.ui.graphics.i iVar = this.f5310a;
        int iHashCode = (iVar == null ? 0 : iVar.hashCode()) * 31;
        androidx.compose.ui.graphics.c cVar = this.b;
        int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        androidx.compose.ui.graphics.drawscope.b bVar = this.f5311c;
        int iHashCode3 = (iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        androidx.compose.ui.graphics.l lVar = this.f5312d;
        return iHashCode3 + (lVar != null ? lVar.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f5310a + ", canvas=" + this.b + ", canvasDrawScope=" + this.f5311c + ", borderPath=" + this.f5312d + ')';
    }
}
