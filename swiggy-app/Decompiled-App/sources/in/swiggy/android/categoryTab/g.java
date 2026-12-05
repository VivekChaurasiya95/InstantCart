package in.swiggy.android.categoryTab;

import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialTextView f31075a;
    public final AppCompatImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LottieAnimationView f31076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f31077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatImageView f31078e;

    public g(MaterialTextView materialTextView, AppCompatImageView appCompatImageView, LottieAnimationView lottieAnimationView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3) {
        this.f31075a = materialTextView;
        this.b = appCompatImageView;
        this.f31076c = lottieAnimationView;
        this.f31077d = appCompatImageView2;
        this.f31078e = appCompatImageView3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            return this.f31075a.equals(gVar.f31075a) && this.b == gVar.b && this.f31076c == gVar.f31076c && this.f31077d == gVar.f31077d && this.f31078e == gVar.f31078e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f31078e.hashCode() + ((this.f31077d.hashCode() + ((this.f31076c.hashCode() + ((this.b.hashCode() + (this.f31075a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ContentViewDataModel(tabTextView=" + this.f31075a + ", tabImageView=" + this.b + ", tabLottieView=" + this.f31076c + ", tabShadowView=" + this.f31077d + ", tabSpotlightView=" + this.f31078e + ")";
    }
}
