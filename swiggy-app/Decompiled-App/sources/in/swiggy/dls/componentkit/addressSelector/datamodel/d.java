package in.swiggy.dls.componentkit.addressSelector.datamodel;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends in.swiggy.android.restaurantlistingpage.repeatitems.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f79950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.a f79951g;

    public d(Drawable drawable, in.swiggy.android.dls.a aVar) {
        drawable.getClass();
        this.f79950f = drawable;
        this.f79951g = aVar;
    }

    public final in.swiggy.android.dls.a L() {
        return this.f79951g;
    }

    public final Drawable M() {
        return this.f79950f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f79950f, dVar.f79950f) && this.f79951g.equals(dVar.f79951g);
    }

    public final int hashCode() {
        return this.f79951g.hashCode() + (this.f79950f.hashCode() * 31);
    }

    public final String toString() {
        return "Enabled(imageDrawable=" + this.f79950f + ", componentAccessibilityInfo=" + this.f79951g + ")";
    }
}
