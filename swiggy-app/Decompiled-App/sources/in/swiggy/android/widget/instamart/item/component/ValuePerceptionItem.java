package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.items.productRating.IMProductRating;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ValuePerceptionItem extends FrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f73870d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.componentkit.snackbar.helpers.c f73871a;
    public final in.swiggy.android.mxn.feature.floatingwidget.view.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.clustercard.databinding.d f73872c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValuePerceptionItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f73871a = new in.swiggy.dls.componentkit.snackbar.helpers.c(7);
        this.b = new in.swiggy.android.mxn.feature.floatingwidget.view.a(23);
        LayoutInflater.from(context).inflate(in.swiggy.android.widget_instamart_item.f.im_ck_item_with_background, this);
        int i2 = in.swiggy.android.widget_instamart_item.e.add_cta;
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(this, i2);
        if (addItemButtonV2 != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.final_price;
            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
            if (dlsTextView != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.item_background;
                AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                if (appCompatImageView != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.item_image;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                    if (appCompatImageView2 != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.label_barrier;
                        if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.offer_text_1;
                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                            if (dlsTextView2 != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.offer_text_2;
                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                if (dlsTextView3 != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.price_icon;
                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                                    if (appCompatImageView3 != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.product_label;
                                        DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                        if (dlsTextView4 != null) {
                                            i2 = in.swiggy.android.widget_instamart_item.e.product_proportion;
                                            DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                            if (dlsTextView5 != null) {
                                                i2 = in.swiggy.android.widget_instamart_item.e.ratingSection;
                                                IMProductRating iMProductRating = (IMProductRating) com.facebook.appevents.c.u(this, i2);
                                                if (iMProductRating != null) {
                                                    i2 = in.swiggy.android.widget_instamart_item.e.strike_price;
                                                    DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                    if (dlsTextView6 != null) {
                                                        this.f73872c = new in.swiggy.android.widget.clustercard.databinding.d(this, addItemButtonV2, dlsTextView, appCompatImageView, appCompatImageView2, dlsTextView2, dlsTextView3, appCompatImageView3, dlsTextView4, dlsTextView5, iMProductRating, dlsTextView6);
                                                        return;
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
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    @NotNull
    public final View getEntryView() {
        return (ValuePerceptionItem) this.f73872c.f69290h;
    }

    public final void setDataModel(@NotNull c1 c1Var) {
        c1Var.getClass();
        in.swiggy.android.widget.clustercard.databinding.d dVar = this.f73872c;
        dVar.f69286d.setText(c1Var.f73902f);
        dVar.f69287e.setText(c1Var.f73903g);
        in.swiggy.android.dls.imageloading.e eVar = c1Var.f73899c;
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        in.swiggy.android.dls.imageloading.h hVar = eVar.b;
        String str = eVar.f45173a;
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.widget_instamart_item.c.im_ck_dimen_value_perception_bg_height);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.android.widget_instamart_item.c.im_ck_dimen_value_perception_bg_width);
        HashMap map = c1Var.f73909m;
        String strA = hVar.a(str, dimensionPixelSize, dimensionPixelSize2, map);
        AppCompatImageView appCompatImageView = (AppCompatImageView) dVar.f69291i;
        in.swiggy.android.mxn.feature.floatingwidget.view.a aVar = this.b;
        gVar.a(strA, appCompatImageView, aVar);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(in.swiggy.android.widget_instamart_item.c.im_ck_dimen_value_perception_price_icon);
        in.swiggy.android.dls.imageloading.e eVar2 = c1Var.b;
        in.swiggy.android.dls.imageloading.g gVar2 = eVar2.f45174c;
        in.swiggy.android.dls.imageloading.h hVar2 = eVar2.b;
        gVar2.a(hVar2.a(c1Var.f73904h, dimensionPixelSize3, dimensionPixelSize3, map), (AppCompatImageView) dVar.f69293k, aVar);
        String strA2 = hVar2.a(eVar2.f45173a, getResources().getDimensionPixelSize(in.swiggy.android.widget_instamart_item.c.im_ck_dimen_value_perception_product_height), getResources().getDimensionPixelSize(in.swiggy.android.widget_instamart_item.c.im_ck_dimen_value_perception_product_width), map);
        AppCompatImageView appCompatImageView2 = dVar.f69292j;
        gVar2.a(strA2, appCompatImageView2, aVar);
        dVar.f69285c.setText(c1Var.f73900d);
        DlsTextView dlsTextView = dVar.f69295m;
        dlsTextView.setPaintFlags(dlsTextView.getPaintFlags() | 16);
        dlsTextView.setText(c1Var.f73901e);
        dVar.f69288f.setText(c1Var.f73898a);
        dVar.f69289g.setText(c1Var.f73905i);
        dVar.b.setDataModel(c1Var.f73906j);
        appCompatImageView2.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(20, c1Var, this));
        IMProductRating iMProductRating = (IMProductRating) dVar.f69294l;
        in.swiggy.dls.im.componentkit.items.productRating.b bVar = c1Var.f73908l;
        this.f73871a.getClass();
        in.swiggy.dls.componentkit.snackbar.helpers.c.u(iMProductRating, bVar, null, true);
    }

    public final void setQuantity(int i2) {
        this.f73872c.b.B(i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ValuePerceptionItem(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ ValuePerceptionItem(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
