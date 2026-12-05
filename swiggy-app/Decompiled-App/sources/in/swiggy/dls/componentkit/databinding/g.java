package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.coupons.ui.CouponCardViewV2;
import in.swiggy.dls.componentkit.view.dashedline.ui.DlsCkDashedLineView;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f80477a = 1;
    public final ConstraintLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f80478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f80479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f80480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DlsTextView f80481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DlsTextView f80482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConstraintLayout f80483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearLayout f80484i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsTextView f80485j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f80486k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AppCompatImageView f80487l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final View f80488m;
    public final AppCompatImageView n;
    public final View o;
    public final View p;
    public final View q;
    public final View r;

    public g(ConstraintLayout constraintLayout, DlsTextView dlsTextView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, CardContainer cardContainer, DlsTextView dlsTextView2, LinearLayout linearLayout, DlsTextView dlsTextView3, DlsTextView dlsTextView4, ConstraintLayout constraintLayout2, LinearLayout linearLayout2, AppCompatImageView appCompatImageView3, DlsTextView dlsTextView5, LinearLayout linearLayout3, LinearLayout linearLayout4, AppCompatImageView appCompatImageView4, DlsTextView dlsTextView6) {
        this.b = constraintLayout;
        this.f80478c = dlsTextView;
        this.f80486k = appCompatImageView;
        this.f80487l = appCompatImageView2;
        this.f80488m = cardContainer;
        this.f80479d = dlsTextView2;
        this.f80480e = linearLayout;
        this.f80481f = dlsTextView3;
        this.f80482g = dlsTextView4;
        this.f80483h = constraintLayout2;
        this.f80484i = linearLayout2;
        this.n = appCompatImageView3;
        this.f80485j = dlsTextView5;
        this.o = linearLayout3;
        this.p = linearLayout4;
        this.q = appCompatImageView4;
        this.r = dlsTextView6;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        switch (this.f80477a) {
            case 0:
                return (CouponCardViewV2) this.f80486k;
            default:
                return this.b;
        }
    }

    public g(CouponCardViewV2 couponCardViewV2, ShapeableImageView shapeableImageView, DlsTextView dlsTextView, LinearLayout linearLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, DlsTextView dlsTextView2, DlsCkDashedLineView dlsCkDashedLineView, DlsIcon dlsIcon, ConstraintLayout constraintLayout, DlsTextView dlsTextView3, ShapeableImageView shapeableImageView2, ConstraintLayout constraintLayout2, ShapeableImageView shapeableImageView3, DlsTextView dlsTextView4, DlsTextView dlsTextView5) {
        this.f80486k = couponCardViewV2;
        this.f80487l = shapeableImageView;
        this.f80478c = dlsTextView;
        this.f80480e = linearLayout;
        this.o = imageView;
        this.p = imageView2;
        this.f80484i = linearLayout2;
        this.f80479d = dlsTextView2;
        this.q = dlsCkDashedLineView;
        this.r = dlsIcon;
        this.b = constraintLayout;
        this.f80481f = dlsTextView3;
        this.f80488m = shapeableImageView2;
        this.f80483h = constraintLayout2;
        this.n = shapeableImageView3;
        this.f80482g = dlsTextView4;
        this.f80485j = dlsTextView5;
    }
}
