package in.swiggy.android.widget.instamart.tooltip.compose.kit;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74467a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f74468c;

    public a(String str, float f2, float f3) {
        str.getClass();
        this.f74467a = str;
        this.b = f2;
        this.f74468c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f74467a, aVar.f74467a) && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.f74468c, aVar.f74468c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f74468c) + a1.c(this.b, this.f74467a.hashCode() * 31, 31);
    }

    public final String toString() {
        return androidx.activity.a.h(this.f74468c, ")", com.google.android.gms.internal.ads.a.j("ImageLabel(imageUrl=", this.f74467a, ", widthDp=", this.b, ", heightDp="));
    }
}
