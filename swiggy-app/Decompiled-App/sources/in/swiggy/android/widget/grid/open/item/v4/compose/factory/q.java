package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4MediaType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72556a;
    public final OpenItemV4MediaType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f72557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f72558d;

    public q(String str, OpenItemV4MediaType openItemV4MediaType, boolean z, String str2) {
        str.getClass();
        openItemV4MediaType.getClass();
        this.f72556a = str;
        this.b = openItemV4MediaType;
        this.f72557c = z;
        this.f72558d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f72556a, qVar.f72556a) && this.b == qVar.b && this.f72557c == qVar.f72557c && Intrinsics.e(this.f72558d, qVar.f72558d);
    }

    public final int hashCode() {
        int iC = defpackage.w.c((this.b.hashCode() + (this.f72556a.hashCode() * 31)) * 31, 31, this.f72557c);
        String str = this.f72558d;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ProductMedia(assetId=" + this.f72556a + ", type=" + this.b + ", hasMedia=" + this.f72557c + ", videoAssetId=" + this.f72558d + ")";
    }
}
