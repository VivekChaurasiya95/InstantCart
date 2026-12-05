package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAdView;
import in.swiggy.android.dls.cardcontainer.CardContainer;

/* JADX INFO: loaded from: classes8.dex */
public final class c1 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80385a;
    public final AppCompatImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CardContainer f80386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaView f80387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final NativeAdView f80388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ShimmerFrameLayout f80389f;

    public c1(ViewGroup viewGroup, AppCompatImageView appCompatImageView, CardContainer cardContainer, MediaView mediaView, NativeAdView nativeAdView, ShimmerFrameLayout shimmerFrameLayout) {
        this.f80385a = viewGroup;
        this.b = appCompatImageView;
        this.f80386c = cardContainer;
        this.f80387d = mediaView;
        this.f80388e = nativeAdView;
        this.f80389f = shimmerFrameLayout;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80385a;
    }
}
