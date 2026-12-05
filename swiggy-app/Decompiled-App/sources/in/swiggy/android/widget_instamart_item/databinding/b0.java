package in.swiggy.android.widget_instamart_item.databinding;

import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget.instamart.item.component.MediaDotsView;
import in.swiggy.android.widget.instamart.item.component.ThemedOpenItemV4ComponentPriceFirst;
import in.swiggy.android.widget.instamart.item.component.carousel.ListingMediaPagerView;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.SlaTextSwitcher;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79025a = 2;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f79026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f79027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f79028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f79029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f79030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f79031h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f79032i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f79033j;

    public b0(MotionLayout motionLayout, View view, SlaTextSwitcher slaTextSwitcher, DlsTextView dlsTextView, View view2, LinearLayout linearLayout, ImageView imageView, View view3, MotionLayout motionLayout2) {
        this.f79027d = motionLayout;
        this.b = view;
        this.f79028e = slaTextSwitcher;
        this.f79026c = dlsTextView;
        this.f79029f = view2;
        this.f79030g = linearLayout;
        this.f79031h = imageView;
        this.f79032i = view3;
        this.f79033j = motionLayout2;
    }

    public static b0 a(View view) {
        int i2 = in.swiggy.dls.do_component_kit.f.brand_logo_container;
        if (((FrameLayout) com.facebook.appevents.c.u(view, i2)) != null) {
            i2 = in.swiggy.dls.do_component_kit.f.chevron_arrow;
            AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(view, i2);
            if (appCompatImageView != null) {
                i2 = in.swiggy.dls.do_component_kit.f.distance;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(view, i2);
                if (dlsTextView != null) {
                    i2 = in.swiggy.dls.do_component_kit.f.dot_separator;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(view, i2);
                    if (dlsTextView2 != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i2 = in.swiggy.dls.do_component_kit.f.rating_icon;
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(view, i2);
                        if (appCompatImageView2 != null) {
                            i2 = in.swiggy.dls.do_component_kit.f.rating_info_container;
                            LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(view, i2);
                            if (linearLayout != null) {
                                i2 = in.swiggy.dls.do_component_kit.f.rating_text;
                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(view, i2);
                                if (dlsTextView3 != null) {
                                    i2 = in.swiggy.dls.do_component_kit.f.restaurant_logo;
                                    ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(view, i2);
                                    if (imageCard != null) {
                                        i2 = in.swiggy.dls.do_component_kit.f.restaurant_name;
                                        DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(view, i2);
                                        if (dlsTextView4 != null) {
                                            i2 = in.swiggy.dls.do_component_kit.f.text_block_container;
                                            if (((LinearLayout) com.facebook.appevents.c.u(view, i2)) != null) {
                                                return new b0(constraintLayout, appCompatImageView, dlsTextView, dlsTextView2, appCompatImageView2, linearLayout, dlsTextView3, imageCard, dlsTextView4);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i2 = this.f79025a;
        ConstraintLayout constraintLayout = this.f79027d;
        switch (i2) {
            case 0:
                return (ThemedOpenItemV4ComponentPriceFirst) constraintLayout;
            case 1:
                return constraintLayout;
            case 2:
                return (MotionLayout) constraintLayout;
            case 3:
            default:
                return constraintLayout;
        }
    }

    public b0(ConstraintLayout constraintLayout, DLSLottieAnimationView dLSLottieAnimationView, View view, ImageView imageView, FrameLayout frameLayout, ImageView imageView2, DlsTextView dlsTextView, DlsTextView dlsTextView2, DlsTextView dlsTextView3) {
        this.f79027d = constraintLayout;
        this.f79033j = dLSLottieAnimationView;
        this.b = view;
        this.f79028e = imageView;
        this.f79029f = frameLayout;
        this.f79030g = imageView2;
        this.f79026c = dlsTextView;
        this.f79031h = dlsTextView2;
        this.f79032i = dlsTextView3;
    }

    public b0(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, DlsTextView dlsTextView, LinearLayout linearLayout, CardView cardView, ImageView imageView, DlsTextView dlsTextView2, DlsTextView dlsTextView3, ImageView imageView2, DlsTextView dlsTextView4) {
        this.f79027d = constraintLayout;
        this.b = appCompatImageView;
        this.f79026c = dlsTextView;
        this.f79028e = linearLayout;
        this.f79029f = imageView;
        this.f79030g = dlsTextView2;
        this.f79031h = dlsTextView3;
        this.f79032i = imageView2;
        this.f79033j = dlsTextView4;
    }

    public b0(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, DlsTextView dlsTextView, DlsTextView dlsTextView2, AppCompatImageView appCompatImageView2, LinearLayout linearLayout, DlsTextView dlsTextView3, ImageCard imageCard, DlsTextView dlsTextView4) {
        this.f79027d = constraintLayout;
        this.b = appCompatImageView;
        this.f79026c = dlsTextView;
        this.f79029f = dlsTextView2;
        this.f79028e = appCompatImageView2;
        this.f79030g = linearLayout;
        this.f79031h = dlsTextView3;
        this.f79032i = imageCard;
        this.f79033j = dlsTextView4;
    }

    public b0(ThemedOpenItemV4ComponentPriceFirst themedOpenItemV4ComponentPriceFirst, AppCompatImageView appCompatImageView, MediaDotsView mediaDotsView, ListingMediaPagerView listingMediaPagerView, DlsTextView dlsTextView, ViewStub viewStub, ViewStub viewStub2, AppCompatImageView appCompatImageView2, DLSLottieAnimationView dLSLottieAnimationView) {
        this.f79027d = themedOpenItemV4ComponentPriceFirst;
        this.b = appCompatImageView;
        this.f79029f = mediaDotsView;
        this.f79030g = listingMediaPagerView;
        this.f79026c = dlsTextView;
        this.f79031h = viewStub;
        this.f79032i = viewStub2;
        this.f79028e = appCompatImageView2;
        this.f79033j = dLSLottieAnimationView;
    }
}
