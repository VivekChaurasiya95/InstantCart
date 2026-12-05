package in.swiggy.android.dls.bottomhalfcards;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f44014a;
    public final LinearLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f44015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f44016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final NestedScrollView f44017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FrameLayout f44018f;

    public k(ViewGroup viewGroup, LinearLayout linearLayout, View view, View view2, NestedScrollView nestedScrollView, FrameLayout frameLayout) {
        viewGroup.getClass();
        linearLayout.getClass();
        view.getClass();
        view2.getClass();
        nestedScrollView.getClass();
        frameLayout.getClass();
        this.f44014a = viewGroup;
        this.b = linearLayout;
        this.f44015c = view;
        this.f44016d = view2;
        this.f44017e = nestedScrollView;
        this.f44018f = frameLayout;
    }

    public final View a() {
        return this.f44015c;
    }

    public final View b() {
        return this.f44016d;
    }

    public final FrameLayout c() {
        return this.f44018f;
    }

    public final NestedScrollView d() {
        return this.f44017e;
    }

    public final LinearLayout e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f44014a, kVar.f44014a) && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f44015c, kVar.f44015c) && Intrinsics.e(this.f44016d, kVar.f44016d) && Intrinsics.e(this.f44017e, kVar.f44017e) && Intrinsics.e(this.f44018f, kVar.f44018f);
    }

    public final ViewGroup f() {
        return this.f44014a;
    }

    public final int hashCode() {
        return this.f44018f.hashCode() + ((this.f44017e.hashCode() + ((this.f44016d.hashCode() + ((this.f44015c.hashCode() + ((this.b.hashCode() + (this.f44014a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "HalfCardViewRefs(root=" + this.f44014a + ", panel=" + this.b + ", closeButton=" + this.f44015c + ", contentBoundary=" + this.f44016d + ", nestedScrollView=" + this.f44017e + ", contentSlot=" + this.f44018f + ")";
    }
}
