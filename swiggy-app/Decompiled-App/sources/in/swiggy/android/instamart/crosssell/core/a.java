package in.swiggy.android.instamart.crosssell.core;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53489a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f53490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f53491d;

    public a(String str, int i2, boolean z, boolean z2) {
        str.getClass();
        this.f53489a = str;
        this.b = i2;
        this.f53490c = z;
        this.f53491d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f53489a, aVar.f53489a) && this.b == aVar.b && this.f53490c == aVar.f53490c && this.f53491d == aVar.f53491d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f53491d) + w.c(l.b(this.b, this.f53489a.hashCode() * 31, 31), 31, this.f53490c);
    }

    public final String toString() {
        return k.k(androidx.activity.a.r(this.b, "CrossSellAnchor(insertAfterAnchorKey=", this.f53489a, ", columnIndex=", ", isItemAtFirstPlace="), this.f53490c, ", isItemAtSecondPlace=", this.f53491d, ")");
    }
}
