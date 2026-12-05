package in.swiggy.android.widget_instamart_item.databinding;

import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget.instamart.item.component.SwiggyFlowView;
import in.swiggy.android.widget.instamart.item.component.ThemedOpenItemV4ComponentPriceFirst;
import in.swiggy.dls.componentkit.coupons.ui.CouponCardView;
import in.swiggy.dls.componentkit.view.dashedline.ui.DlsCkDashedLineView;
import in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2;
import in.swiggy.dls.im.componentkit.items.OfferFlippingView;

/* JADX INFO: loaded from: classes8.dex */
public final class z implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79262a = 3;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f79263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f79264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f79265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f79266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f79267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f79268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f79269i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f79270j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f79271k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f79272l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final View f79273m;
    public final View n;
    public final View o;
    public final View p;

    public z(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, AppCompatImageView appCompatImageView5, DlsTextView dlsTextView, DlsTextView dlsTextView2, DlsTextView dlsTextView3, DlsTextView dlsTextView4, DlsTextView dlsTextView5, DlsTextView dlsTextView6, DlsTextView dlsTextView7, View view, DlsTextView dlsTextView8) {
        this.f79264d = constraintLayout;
        this.f79265e = appCompatImageView;
        this.f79266f = appCompatImageView2;
        this.f79267g = appCompatImageView3;
        this.f79268h = appCompatImageView4;
        this.f79269i = appCompatImageView5;
        this.b = dlsTextView;
        this.f79263c = dlsTextView2;
        this.f79270j = dlsTextView3;
        this.f79271k = dlsTextView4;
        this.f79272l = dlsTextView5;
        this.f79273m = dlsTextView6;
        this.n = dlsTextView7;
        this.o = view;
        this.p = dlsTextView8;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i2 = this.f79262a;
        ConstraintLayout constraintLayout = this.f79264d;
        switch (i2) {
            case 0:
                return (ThemedOpenItemV4ComponentPriceFirst) constraintLayout;
            case 1:
                return (CouponCardView) constraintLayout;
            case 2:
            default:
                return constraintLayout;
        }
    }

    public z(CouponCardView couponCardView, ImageView imageView, FrameLayout frameLayout, DlsTextView dlsTextView, NormalButton normalButton, ImageView imageView2, DlsTextView dlsTextView2, DlsCkDashedLineView dlsCkDashedLineView, ImageView imageView3, ConstraintLayout constraintLayout, ShapeableImageView shapeableImageView, DlsTextView dlsTextView3, FrameLayout frameLayout2, DlsTextView dlsTextView4, View view) {
        this.f79264d = couponCardView;
        this.f79265e = imageView;
        this.f79266f = frameLayout;
        this.b = dlsTextView;
        this.f79267g = normalButton;
        this.f79268h = imageView2;
        this.f79263c = dlsTextView2;
        this.f79269i = dlsCkDashedLineView;
        this.f79270j = imageView3;
        this.f79271k = constraintLayout;
        this.f79272l = shapeableImageView;
        this.f79273m = dlsTextView3;
        this.n = frameLayout2;
        this.o = dlsTextView4;
        this.p = view;
    }

    public z(ConstraintLayout constraintLayout, LinearLayout linearLayout, DlsTextView dlsTextView, DlsTextView dlsTextView2, ImageView imageView, ImageView imageView2, DlsTextView dlsTextView3, LinearLayout linearLayout2, ConstraintLayout constraintLayout2, LinearLayout linearLayout3, DlsTextView dlsTextView4, DlsTextView dlsTextView5, ViewStub viewStub, View view, DlsTextView dlsTextView6) {
        this.f79264d = constraintLayout;
        this.f79265e = linearLayout;
        this.b = dlsTextView;
        this.f79263c = dlsTextView2;
        this.f79266f = imageView;
        this.f79267g = imageView2;
        this.f79268h = dlsTextView3;
        this.f79269i = linearLayout2;
        this.f79270j = constraintLayout2;
        this.f79271k = linearLayout3;
        this.f79272l = dlsTextView4;
        this.f79273m = dlsTextView5;
        this.p = viewStub;
        this.n = view;
        this.o = dlsTextView6;
    }

    public z(ThemedOpenItemV4ComponentPriceFirst themedOpenItemV4ComponentPriceFirst, DlsStrikethroughTextView dlsStrikethroughTextView, DlsStrikethroughTextView dlsStrikethroughTextView2, Space space, OfferFlippingView offerFlippingView, DlsTextView dlsTextView, MaxSaverPriceV2 maxSaverPriceV2, Space space2, Barrier barrier, Barrier barrier2, DlsTextView dlsTextView2, Barrier barrier3, SwiggyFlowView swiggyFlowView, SwiggyFlowView swiggyFlowView2, ViewStub viewStub) {
        this.f79264d = themedOpenItemV4ComponentPriceFirst;
        this.f79265e = dlsStrikethroughTextView;
        this.f79266f = dlsStrikethroughTextView2;
        this.f79267g = space;
        this.f79269i = offerFlippingView;
        this.b = dlsTextView;
        this.f79270j = maxSaverPriceV2;
        this.f79268h = space2;
        this.f79271k = barrier;
        this.f79272l = barrier2;
        this.f79263c = dlsTextView2;
        this.f79273m = barrier3;
        this.n = swiggyFlowView;
        this.o = swiggyFlowView2;
        this.p = viewStub;
    }
}
