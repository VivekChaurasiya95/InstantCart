package in.swiggy.android.widget_instamart_item.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ScreenIdleAndInViewportShimmerFrameLayout;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f79130a;
    public final ConstraintLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageCard f79131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScreenIdleAndInViewportShimmerFrameLayout f79132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f79133e;

    public j(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageCard imageCard, ScreenIdleAndInViewportShimmerFrameLayout screenIdleAndInViewportShimmerFrameLayout, DlsTextView dlsTextView) {
        this.f79130a = constraintLayout;
        this.b = constraintLayout2;
        this.f79131c = imageCard;
        this.f79132d = screenIdleAndInViewportShimmerFrameLayout;
        this.f79133e = dlsTextView;
    }

    public static j a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i2 = in.swiggy.android.widget_instamart_item.e.badge_handpicked_icon;
        ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(view, i2);
        if (imageCard != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.badge_handpicked_shimmer;
            ScreenIdleAndInViewportShimmerFrameLayout screenIdleAndInViewportShimmerFrameLayout = (ScreenIdleAndInViewportShimmerFrameLayout) com.facebook.appevents.c.u(view, i2);
            if (screenIdleAndInViewportShimmerFrameLayout != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.badge_handpicked_text;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(view, i2);
                if (dlsTextView != null) {
                    return new j(constraintLayout, constraintLayout, imageCard, screenIdleAndInViewportShimmerFrameLayout, dlsTextView);
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f79130a;
    }
}
