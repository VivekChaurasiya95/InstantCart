package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget.instamart.item.component.BaseItemV4Component;
import in.swiggy.android.widget.instamart.item.component.ImageContainerV4View;
import in.swiggy.android.widget.instamart.item.component.MediaDotsView;
import in.swiggy.android.widget.instamart.item.component.carousel.ListingMediaPagerView;

/* JADX INFO: loaded from: classes4.dex */
public final class y5 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31331a = 0;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f31332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f31333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f31334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f31335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f31336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f31337h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f31338i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f31339j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f31340k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f31341l;

    public y5(CardView cardView, View view, View view2, View view3, View view4, View view5, View view6, View view7, View view8, View view9, View view10) {
        this.f31332c = cardView;
        this.b = view;
        this.f31333d = view2;
        this.f31334e = view3;
        this.f31335f = view4;
        this.f31336g = view5;
        this.f31337h = view6;
        this.f31338i = view7;
        this.f31339j = view8;
        this.f31340k = view9;
        this.f31341l = view10;
    }

    public static y5 a(View view) {
        View viewU;
        View viewU2;
        View viewU3;
        View viewU4;
        View viewU5;
        View viewU6;
        View viewU7;
        View viewU8;
        View viewU9;
        int i2 = in.swiggy.android.commonapp.h.fake_view;
        View viewU10 = com.facebook.appevents.c.u(view, i2);
        if (viewU10 != null && (viewU = com.facebook.appevents.c.u(view, (i2 = in.swiggy.android.commonapp.h.shimmer_1))) != null && (viewU2 = com.facebook.appevents.c.u(view, (i2 = in.swiggy.android.commonapp.h.shimmer_2))) != null && (viewU3 = com.facebook.appevents.c.u(view, (i2 = in.swiggy.android.commonapp.h.shimmer_3))) != null && (viewU4 = com.facebook.appevents.c.u(view, (i2 = in.swiggy.android.commonapp.h.shimmer_4))) != null && (viewU5 = com.facebook.appevents.c.u(view, (i2 = in.swiggy.android.commonapp.h.shimmer_5))) != null && (viewU6 = com.facebook.appevents.c.u(view, (i2 = in.swiggy.android.commonapp.h.shimmer_6))) != null && (viewU7 = com.facebook.appevents.c.u(view, (i2 = in.swiggy.android.commonapp.h.shimmer_7))) != null && (viewU8 = com.facebook.appevents.c.u(view, (i2 = in.swiggy.android.commonapp.h.shimmer_8))) != null && (viewU9 = com.facebook.appevents.c.u(view, (i2 = in.swiggy.android.commonapp.h.shimmer_9))) != null) {
            return new y5((CardView) view, viewU10, viewU, viewU2, viewU3, viewU4, viewU5, viewU6, viewU7, viewU8, viewU9);
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    public static y5 b(BaseItemV4Component baseItemV4Component) {
        View viewU;
        int i2 = in.swiggy.android.widget_instamart_item.e.adIcon;
        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(baseItemV4Component, i2);
        if (dlsTextView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.badge_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(baseItemV4Component, i2);
            if (appCompatImageView != null && (viewU = com.facebook.appevents.c.u(baseItemV4Component, (i2 = in.swiggy.android.widget_instamart_item.e.container_stroke))) != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.dot_indicator_and_type_classifier_spacer;
                if (((Space) com.facebook.appevents.c.u(baseItemV4Component, i2)) != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.dot_indicator_barrier;
                    if (((Barrier) com.facebook.appevents.c.u(baseItemV4Component, i2)) != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.media_dots;
                        MediaDotsView mediaDotsView = (MediaDotsView) com.facebook.appevents.c.u(baseItemV4Component, i2);
                        if (mediaDotsView != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.media_recycler;
                            ListingMediaPagerView listingMediaPagerView = (ListingMediaPagerView) com.facebook.appevents.c.u(baseItemV4Component, i2);
                            if (listingMediaPagerView != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.new_badge;
                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                if (dlsTextView2 != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.sold_out_stamp_stub;
                                    ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                    if (viewStub != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.switch_item_lottie_stub;
                                        ViewStub viewStub2 = (ViewStub) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                        if (viewStub2 != null) {
                                            i2 = in.swiggy.android.widget_instamart_item.e.type_classifier_img;
                                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                            if (appCompatImageView2 != null) {
                                                i2 = in.swiggy.android.widget_instamart_item.e.wishlist_icon;
                                                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                                if (dLSLottieAnimationView != null) {
                                                    return new y5(baseItemV4Component, dlsTextView, appCompatImageView, viewU, mediaDotsView, listingMediaPagerView, dlsTextView2, viewStub, viewStub2, appCompatImageView2, dLSLottieAnimationView);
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
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(baseItemV4Component.getResources().getResourceName(i2)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i2 = this.f31331a;
        ViewGroup viewGroup = this.f31332c;
        switch (i2) {
            case 0:
                return (CardView) viewGroup;
            case 1:
                return (ImageContainerV4View) viewGroup;
            default:
                return (BaseItemV4Component) viewGroup;
        }
    }

    public y5(ImageContainerV4View imageContainerV4View, DlsTextView dlsTextView, AppCompatImageView appCompatImageView, Space space, View view, in.swiggy.android.clusterwidget.databinding.g gVar, DlsTextView dlsTextView2, ViewStub viewStub, ViewStub viewStub2, AppCompatImageView appCompatImageView2, DLSLottieAnimationView dLSLottieAnimationView) {
        this.f31332c = imageContainerV4View;
        this.f31333d = dlsTextView;
        this.f31334e = appCompatImageView;
        this.f31335f = space;
        this.b = view;
        this.f31336g = gVar;
        this.f31337h = dlsTextView2;
        this.f31338i = viewStub;
        this.f31339j = viewStub2;
        this.f31340k = appCompatImageView2;
        this.f31341l = dLSLottieAnimationView;
    }

    public y5(BaseItemV4Component baseItemV4Component, DlsTextView dlsTextView, AppCompatImageView appCompatImageView, View view, MediaDotsView mediaDotsView, ListingMediaPagerView listingMediaPagerView, DlsTextView dlsTextView2, ViewStub viewStub, ViewStub viewStub2, AppCompatImageView appCompatImageView2, DLSLottieAnimationView dLSLottieAnimationView) {
        this.f31332c = baseItemV4Component;
        this.f31333d = dlsTextView;
        this.f31334e = appCompatImageView;
        this.b = view;
        this.f31335f = mediaDotsView;
        this.f31336g = listingMediaPagerView;
        this.f31337h = dlsTextView2;
        this.f31338i = viewStub;
        this.f31339j = viewStub2;
        this.f31340k = appCompatImageView2;
        this.f31341l = dLSLottieAnimationView;
    }
}
