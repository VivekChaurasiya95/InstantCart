package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.collections.immutable.b f72690a;
    public final OpenItemV4GradientDirection b;

    public s(kotlinx.collections.immutable.b bVar, OpenItemV4GradientDirection openItemV4GradientDirection) {
        bVar.getClass();
        openItemV4GradientDirection.getClass();
        this.f72690a = bVar;
        this.b = openItemV4GradientDirection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f72690a, sVar.f72690a) && this.b == sVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f72690a.hashCode() * 31);
    }

    public final String toString() {
        return "OpenItemV4MediaBackgroundUiModel(colorsArgb=" + this.f72690a + ", direction=" + this.b + ")";
    }
}
