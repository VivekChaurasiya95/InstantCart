package in.swiggy.android.dls.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget.instamart.item.component.OfferFreebieDescriptionView;
import in.swiggy.android.widget.instamart.item.component.OpenItemEmiInfo;
import in.swiggy.android.widget.instamart.item.component.SlaTag;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItemRating;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import in.swiggy.dls.componentkit.scenes.DLSTextSwitcher;
import in.swiggy.dls.componentkit.view.dashedline.ui.DlsCkDashedLineView;
import in.swiggy.dls.do_component_kit.dineout.stackedwidget.DineoutCustomSizeImageTab;
import in.swiggy.dls.giftstore_component_kit.product_item.view.HamperCardView;
import in.swiggy.dls.im.componentkit.stackedWidget.StackedWidgetImageSquareTab;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44993a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f44994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewGroup f44995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f44996e;

    public h(HamperCardView hamperCardView, AddItemButtonV2 addItemButtonV2, DlsTextView dlsTextView, DlsCkDashedLineView dlsCkDashedLineView, ImageCard imageCard, DlsTextView dlsTextView2, CardContainer cardContainer, DlsStrikethroughTextView dlsStrikethroughTextView, ImageView imageView, DlsTextView dlsTextView3, DlsTextView dlsTextView4, AppCompatImageView appCompatImageView, DlsTextView dlsTextView5, MenuItemRating menuItemRating, ConstraintLayout constraintLayout, LinearLayoutCompat linearLayoutCompat, DlsTextView dlsTextView6) {
        this.f44993a = 15;
        this.f44995d = hamperCardView;
        this.f44996e = cardContainer;
        this.b = dlsTextView4;
        this.f44994c = linearLayoutCompat;
    }

    public static h a(View view) {
        int i2 = in.swiggy.dls.componentkit.g.tensDigitSwitcher;
        DLSTextSwitcher dLSTextSwitcher = (DLSTextSwitcher) com.facebook.appevents.c.u(view, i2);
        if (dLSTextSwitcher != null) {
            i2 = in.swiggy.dls.componentkit.g.timerblock_label;
            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(view, i2);
            if (dlsTextView != null) {
                i2 = in.swiggy.dls.componentkit.g.unitsDigitSwitcher;
                DLSTextSwitcher dLSTextSwitcher2 = (DLSTextSwitcher) com.facebook.appevents.c.u(view, i2);
                if (dLSTextSwitcher2 != null) {
                    return new h((ViewGroup) view, (Object) dLSTextSwitcher, (View) dlsTextView, (View) dLSTextSwitcher2, 5);
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    public static h b(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i2 = in.swiggy.dls.componentkit.g.logo_image;
        ShapeableImageView shapeableImageView = (ShapeableImageView) com.facebook.appevents.c.u(view, i2);
        if (shapeableImageView != null) {
            i2 = in.swiggy.dls.componentkit.g.primary_text;
            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(view, i2);
            if (dlsTextView != null) {
                return new h((ViewGroup) linearLayout, (View) linearLayout, (View) shapeableImageView, dlsTextView, 6);
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    public static h c(View view) {
        int i2 = in.swiggy.dls.componentkit.g.rating_card_container;
        HorizontalMenuItemRating horizontalMenuItemRating = (HorizontalMenuItemRating) com.facebook.appevents.c.u(view, i2);
        if (horizontalMenuItemRating != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i2 = in.swiggy.dls.componentkit.g.rest_sla;
            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(view, i2);
            if (dlsTextView != null) {
                return new h((ViewGroup) constraintLayout, (View) horizontalMenuItemRating, (View) constraintLayout, dlsTextView, 8);
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i2 = this.f44993a;
        ViewGroup viewGroup = this.f44995d;
        switch (i2) {
            case 0:
                return (FullWidthButton) viewGroup;
            case 1:
                return (OpenItemEmiInfo) viewGroup;
            case 2:
                return (ConstraintLayout) viewGroup;
            case 3:
                return (OfferFreebieDescriptionView) viewGroup;
            case 4:
                return (SlaTag) viewGroup;
            case 5:
                return (LinearLayout) viewGroup;
            case 6:
                return (LinearLayout) viewGroup;
            case 7:
                return (FrameLayout) viewGroup;
            case 8:
                return (ConstraintLayout) viewGroup;
            case 9:
                return (FrameLayout) viewGroup;
            case 10:
                return (FrameLayout) viewGroup;
            case 11:
                return (DineoutCustomSizeImageTab) viewGroup;
            case 12:
                return (ConstraintLayout) viewGroup;
            case 13:
                return (ConstraintLayout) viewGroup;
            case 14:
                return (ConstraintLayout) viewGroup;
            case 15:
                return (HamperCardView) viewGroup;
            case 16:
                return (ConstraintLayout) viewGroup;
            case 17:
                return (FrameLayout) viewGroup;
            default:
                return (StackedWidgetImageSquareTab) viewGroup;
        }
    }

    public /* synthetic */ h(ViewGroup viewGroup, View view, View view2, DlsTextView dlsTextView, int i2) {
        this.f44993a = i2;
        this.f44995d = viewGroup;
        this.f44996e = view;
        this.f44994c = view2;
        this.b = dlsTextView;
    }

    public /* synthetic */ h(ViewGroup viewGroup, Object obj, View view, View view2, int i2) {
        this.f44993a = i2;
        this.f44995d = viewGroup;
        this.f44996e = obj;
        this.b = view;
        this.f44994c = view2;
    }

    public h(DineoutCustomSizeImageTab dineoutCustomSizeImageTab, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, DlsTextView dlsTextView) {
        this.f44993a = 11;
        this.f44995d = dineoutCustomSizeImageTab;
        this.f44994c = constraintLayout;
        this.f44996e = appCompatImageView;
        this.b = dlsTextView;
    }

    public h(ConstraintLayout constraintLayout, DlsTextView dlsTextView, View view, DlsTextView dlsTextView2) {
        this.f44993a = 14;
        this.f44995d = constraintLayout;
        this.b = dlsTextView;
        this.f44996e = view;
        this.f44994c = dlsTextView2;
    }

    public /* synthetic */ h(ViewGroup viewGroup, View view, View view2, View view3, int i2) {
        this.f44993a = i2;
        this.f44995d = viewGroup;
        this.b = view;
        this.f44994c = view2;
        this.f44996e = view3;
    }
}
