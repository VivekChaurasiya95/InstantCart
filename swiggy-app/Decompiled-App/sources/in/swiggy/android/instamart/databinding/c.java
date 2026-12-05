package in.swiggy.android.instamart.databinding;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.instamart.d;
import in.swiggy.dls.common_component_kit.view.CircleImageView;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import in.swiggy.dls.componentkit.view.dashedline.ui.DlsCkDashedLineView;
import in.swiggy.dls.giftstore_component_kit.product_item.view.ProductCardView;
import in.swiggy.dls.im.componentkit.stackedWidget.StackedWidgetImageProgressBarTab;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53523a = 0;
    public final ConstraintLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f53524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f53525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f53526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f53527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f53528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f53529h;

    public c(ProductCardView productCardView, AddItemButtonV2 addItemButtonV2, DlsTextView dlsTextView, LinearLayout linearLayout, MaterialTextView materialTextView, DlsCkDashedLineView dlsCkDashedLineView, ImageCard imageCard, DlsTextView dlsTextView2, CardContainer cardContainer, DlsStrikethroughTextView dlsStrikethroughTextView, ImageView imageView, DlsTextView dlsTextView3, DlsTextView dlsTextView4, ViewStub viewStub, AppCompatImageView appCompatImageView, DlsTextView dlsTextView5, MenuItemRating menuItemRating, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, LinearLayoutCompat linearLayoutCompat, DlsTextView dlsTextView6) {
        this.f53524c = productCardView;
        this.f53525d = linearLayout;
        this.f53526e = materialTextView;
        this.f53527f = cardContainer;
        this.f53528g = dlsTextView4;
        this.b = constraintLayout;
        this.f53529h = linearLayoutCompat;
    }

    public static c a(View view) {
        View viewU;
        View viewU2;
        View viewU3;
        View viewU4;
        View viewU5;
        int i2 = d.view15;
        View viewU6 = com.facebook.appevents.c.u(view, i2);
        if (viewU6 != null && (viewU = com.facebook.appevents.c.u(view, (i2 = d.view16))) != null && (viewU2 = com.facebook.appevents.c.u(view, (i2 = d.view19))) != null && (viewU3 = com.facebook.appevents.c.u(view, (i2 = d.view20))) != null && (viewU4 = com.facebook.appevents.c.u(view, (i2 = d.view21))) != null && (viewU5 = com.facebook.appevents.c.u(view, (i2 = d.view22))) != null) {
            return new c((ConstraintLayout) view, viewU6, viewU, viewU2, viewU3, viewU4, viewU5);
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i2 = this.f53523a;
        View view = this.f53524c;
        switch (i2) {
            case 0:
                return this.b;
            case 1:
                return (ProductCardView) view;
            default:
                return (StackedWidgetImageProgressBarTab) view;
        }
    }

    public c(StackedWidgetImageProgressBarTab stackedWidgetImageProgressBarTab, ConstraintLayout constraintLayout, CircleImageView circleImageView, AppCompatImageView appCompatImageView, ProgressBar progressBar, DlsTextView dlsTextView, DlsTextView dlsTextView2) {
        this.f53524c = stackedWidgetImageProgressBarTab;
        this.b = constraintLayout;
        this.f53525d = circleImageView;
        this.f53526e = appCompatImageView;
        this.f53527f = progressBar;
        this.f53528g = dlsTextView;
        this.f53529h = dlsTextView2;
    }

    public c(ConstraintLayout constraintLayout, View view, View view2, View view3, View view4, View view5, View view6) {
        this.b = constraintLayout;
        this.f53524c = view;
        this.f53525d = view2;
        this.f53526e = view3;
        this.f53527f = view4;
        this.f53528g = view5;
        this.f53529h = view6;
    }
}
