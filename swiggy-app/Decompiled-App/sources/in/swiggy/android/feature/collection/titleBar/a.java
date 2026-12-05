package in.swiggy.android.feature.collection.titleBar;

import in.swiggy.android.dls.icon.IconColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IconColor f48199a;
    public final in.swiggy.android.widget.griddishfirst.view.di.a b;

    public a(IconColor iconColor, in.swiggy.android.widget.griddishfirst.view.di.a aVar) {
        iconColor.getClass();
        aVar.getClass();
        this.f48199a = iconColor;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f48199a == aVar.f48199a && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f48199a.hashCode() * 31);
    }

    public final String toString() {
        return "TitleBarIconPreset(iconColor=" + this.f48199a + ", background=" + this.b + ")";
    }
}
