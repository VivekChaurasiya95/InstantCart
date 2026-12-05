package in.swiggy.android.searchcommons.tabs;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63534a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Drawable f63535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ColorStateList f63536d;

    public d(String str, int i2, Drawable drawable, ColorStateList colorStateList) {
        this.f63534a = str;
        this.b = i2;
        this.f63535c = drawable;
        this.f63536d = colorStateList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f63534a.equals(dVar.f63534a) && this.b == dVar.b && Intrinsics.e(this.f63535c, dVar.f63535c) && Intrinsics.e(this.f63536d, dVar.f63536d);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.b, this.f63534a.hashCode() * 31, 31);
        Drawable drawable = this.f63535c;
        int iHashCode = (iB + (drawable == null ? 0 : drawable.hashCode())) * 31;
        ColorStateList colorStateList = this.f63536d;
        return iHashCode + (colorStateList != null ? colorStateList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "BadgeUiState(imageUrl=", this.f63534a, ", heightPx=", ", bgColor=");
        sbR.append(this.f63535c);
        sbR.append(", iconTint=");
        sbR.append(this.f63536d);
        sbR.append(")");
        return sbR.toString();
    }
}
