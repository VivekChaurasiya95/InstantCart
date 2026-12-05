package in.swiggy.android.widget.quick.item.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76541a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f76544e;

    public j(String str, String str2, String str3, String str4, int i2) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.f76541a = str;
        this.b = str2;
        this.f76542c = str3;
        this.f76543d = str4;
        this.f76544e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f76541a, jVar.f76541a) && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f76542c, jVar.f76542c) && Intrinsics.e(this.f76543d, jVar.f76543d) && this.f76544e == jVar.f76544e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f76544e) + w.b(w.b(w.b(this.f76541a.hashCode() * 31, 31, this.b), 31, this.f76542c), 31, this.f76543d);
    }

    public final String toString() {
        StringBuilder sbW = w.w("QuickItemCollectionEmptyUiData(title=", this.f76541a, ", subtitle=", this.b, ", ctaText=");
        androidx.compose.ui.unit.a.z(sbW, this.f76542c, ", imageId=", this.f76543d, ", placeholderRes=");
        return androidx.camera.camera2.internal.l.r(sbW, this.f76544e, ")");
    }
}
