package in.swiggy.android.commonsui.ui.view.quickfilter;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f32533a;
    public final in.swiggy.android.dls.a b;

    public a(View view, in.swiggy.android.dls.a aVar) {
        view.getClass();
        aVar.getClass();
        this.f32533a = view;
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
        return Intrinsics.e(this.f32533a, aVar.f32533a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f32533a.hashCode() * 31);
    }

    public final String toString() {
        return "ChipInfo(view=" + this.f32533a + ", componentAccessibilityInfo=" + this.b + ")";
    }
}
