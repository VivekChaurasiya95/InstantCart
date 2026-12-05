package in.swiggy.android.widgetitem.dishfirst.item;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.impl.model.p;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.e;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.onelabel.OneBanner;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.menupage.fragment.g;
import in.swiggy.android.nux.databinding.a0;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.componentkit.d;
import in.swiggy.dls.componentkit.databinding.m0;
import in.swiggy.dls.componentkit.f;
import in.swiggy.dls.componentkit.menuitem.DietaryClassification;
import in.swiggy.dls.componentkit.menuitem.c0;
import in.swiggy.dls.componentkit.menuitem.e0;
import in.swiggy.dls.componentkit.menuitem.n;
import in.swiggy.dls.componentkit.menuitem.q;
import in.swiggy.dls.componentkit.menuitem.r;
import in.swiggy.dls.componentkit.menuitem.s;
import in.swiggy.dls.componentkit.menuitem.t;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.d0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\r2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00106\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b6\u00107J\u0019\u00108\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b8\u00103J\u0017\u0010;\u001a\u00020\r2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bI\u0010GR\u0014\u0010N\u001a\u00020K8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010Z\u001a\u00020W8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lin/swiggy/android/widgetitem/dishfirst/item/RecommendedDishFirstImmersiveItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/menuitem/c0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/c0;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/c0;)V", "", "quantity", "setQuantity", "(I)V", "Lin/swiggy/android/dls/onelabel/e;", "oneBannerInfo", "setOneBanner", "(Lin/swiggy/android/dls/onelabel/e;)V", "Lin/swiggy/dls/componentkit/menuitem/n;", "imageBadge", "setImageBadge", "(Lin/swiggy/dls/componentkit/menuitem/n;)V", "Lin/swiggy/dls/componentkit/menuitem/e0;", "restDetails", "setRxInfo", "(Lin/swiggy/dls/componentkit/menuitem/e0;)V", "Lin/swiggy/dls/componentkit/menuitem/dishtagitem/d;", "metaDescription", "setMetaInfo", "(Lin/swiggy/dls/componentkit/menuitem/dishtagitem/d;)V", "", "rating", "setDishRating", "(F)V", "Lin/swiggy/dls/componentkit/menuitem/t;", "tag", "setTag", "(Lin/swiggy/dls/componentkit/menuitem/t;)V", "Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;", "dietaryClassification", "setDietaryClassification", "(Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;)V", "", EntityTileTextContainer.TITLE, "setTitle", "(Ljava/lang/String;)V", "Landroid/text/Spanned;", "price", "setPrice", "(Landroid/text/Spanned;)V", "setStruckThroughPrice", "Lin/swiggy/android/dls/a;", "componentAccessibilityInfo", "setAccessibilityInfo", "(Lin/swiggy/android/dls/a;)V", "Lin/swiggy/android/dls/imagecard/ImageCard;", "getImageCard", "()Lin/swiggy/android/dls/imagecard/ImageCard;", "imageCard", "Landroid/view/View;", "getOverLay", "()Landroid/view/View;", "overLay", "Landroid/widget/ImageView;", "getTagIcon", "()Landroid/widget/ImageView;", "tagIcon", "getDietaryIcon", "dietaryIcon", "Lin/swiggy/android/dls/addbutton/AddItemButtonV2;", "getAddItemButton", "()Lin/swiggy/android/dls/addbutton/AddItemButtonV2;", "addItemButton", "Lin/swiggy/android/dls/addbutton/UnavailableItemButton;", "getUnavailableItemButton", "()Lin/swiggy/android/dls/addbutton/UnavailableItemButton;", "unavailableItemButton", "Lin/swiggy/android/dls/textview/DlsTextView;", "getPriceText", "()Lin/swiggy/android/dls/textview/DlsTextView;", "priceText", "Lin/swiggy/android/dls/textview/DlsStrikethroughTextView;", "getStruckThroughPrice", "()Lin/swiggy/android/dls/textview/DlsStrikethroughTextView;", "struckThroughPrice", "Lin/swiggy/android/dls/onelabel/OneBanner;", "getOneBanner", "()Lin/swiggy/android/dls/onelabel/OneBanner;", "oneBanner", "widget-item-dishfirst"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RecommendedDishFirstImmersiveItem extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f79471c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f79472a;
    public c0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendedDishFirstImmersiveItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, RecommendedDishFirstImmersiveItem$binding$1.b);
        aVarO.getClass();
        m0 m0Var = (m0) aVarO;
        this.f79472a = m0Var;
        m0Var.f80580a.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, e.scale_down_on_press));
        androidx.work.impl.utils.a.k(getUnavailableItemButton());
        float dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
        m0Var.f80582d.a(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
    }

    private final AddItemButtonV2 getAddItemButton() {
        return this.f79472a.f80581c;
    }

    private final ImageView getDietaryIcon() {
        return this.f79472a.f80583e;
    }

    private final ImageCard getImageCard() {
        return this.f79472a.f80585g;
    }

    private final OneBanner getOneBanner() {
        return this.f79472a.f80588j;
    }

    private final View getOverLay() {
        return this.f79472a.f80589k;
    }

    private final DlsTextView getPriceText() {
        return this.f79472a.f80591m;
    }

    private final DlsStrikethroughTextView getStruckThroughPrice() {
        return this.f79472a.s;
    }

    private final ImageView getTagIcon() {
        return this.f79472a.t;
    }

    private final UnavailableItemButton getUnavailableItemButton() {
        return this.f79472a.w;
    }

    private final void setAccessibilityInfo(in.swiggy.android.dls.a componentAccessibilityInfo) {
        setContentDescription(componentAccessibilityInfo.f43904a);
    }

    private final void setDietaryClassification(DietaryClassification dietaryClassification) {
        getDietaryIcon().setImageResource(dietaryClassification.getMediumIcon());
    }

    private final void setDishRating(float rating) {
        m0 m0Var = this.f79472a;
        if (rating == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            m0Var.n.setVisibility(8);
            return;
        }
        m0Var.n.setVisibility(0);
        Context context = getContext();
        int i2 = d.dls_ck_dish_rating_text_color_0_3;
        if (3.0f <= rating && rating < 4.0f) {
            i2 = d.dls_ck_dish_rating_text_color_3_4;
        } else if (rating >= 4.0f) {
            i2 = d.dls_ck_dish_rating_text_color_4_5;
        }
        int color = context.getColor(i2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(color);
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp);
        gradientDrawable.setCornerRadii(new float[]{dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset});
        m0Var.n.setBackground(gradientDrawable);
        m0Var.f80586h.setText(String.valueOf(rating));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002d  */
    private final void setImageBadge(n imageBadge) {
        float f2;
        in.swiggy.android.dls.imageloading.d dVar;
        m0 m0Var = this.f79472a;
        if (imageBadge == null) {
            m0Var.f80587i.setVisibility(8);
            return;
        }
        l lVar = imageBadge.f81104d;
        float f3 = imageBadge.b;
        if (f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f3 = 0.2f;
        }
        float f4 = imageBadge.f81103c;
        if (f4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f4 = 1.0f;
        }
        float f5 = 24.0f;
        if (lVar != null) {
            f2 = lVar.b;
            if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 = 24.0f;
            }
        } else {
            f2 = 24.0f;
        }
        if (lVar != null) {
            float f6 = lVar.f79672c;
            if (f6 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f5 = f6;
            }
        }
        c0 c0Var = this.b;
        if (c0Var == null || (dVar = c0Var.f81018c) == null) {
            return;
        }
        int i2 = (int) (f3 * getImageCard().getLayoutParams().width);
        int i3 = (int) (f4 * i2);
        AppCompatImageView appCompatImageView = m0Var.f80587i;
        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = i2;
        marginLayoutParams.height = i3;
        marginLayoutParams.leftMargin = 0;
        marginLayoutParams.topMargin = (int) g.j(f2, appCompatImageView.getContext());
        marginLayoutParams.rightMargin = (int) g.j(f5, appCompatImageView.getContext());
        marginLayoutParams.bottomMargin = 0;
        appCompatImageView.setLayoutParams(marginLayoutParams);
        dVar.b.a(dVar.f45172a.b(i3, i2, imageBadge.f81102a), m0Var.f80587i, new a0(this, 10));
    }

    private final void setMetaInfo(in.swiggy.dls.componentkit.menuitem.dishtagitem.d metaDescription) {
        m0 m0Var = this.f79472a;
        if (metaDescription == null) {
            m0Var.v.setVisibility(8);
        } else {
            m0Var.v.setVisibility(0);
            m0Var.v.setDataModel(metaDescription);
        }
    }

    private final void setOneBanner(in.swiggy.android.dls.onelabel.e oneBannerInfo) {
        getOneBanner().setVisibility(oneBannerInfo != null ? 0 : 8);
        if (oneBannerInfo instanceof in.swiggy.android.dls.onelabel.a) {
            getOneBanner().setDataModel((in.swiggy.android.dls.onelabel.e) in.swiggy.android.dls.onelabel.a.f45178a);
            OneBanner oneBanner = getOneBanner();
            ViewGroup.LayoutParams layoutParams = oneBanner.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            eVar.setMargins(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_7dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_7dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp));
            oneBanner.setLayoutParams(eVar);
            return;
        }
        if (oneBannerInfo instanceof in.swiggy.android.dls.onelabel.c) {
            OneBanner oneBanner2 = getOneBanner();
            String str = ((in.swiggy.android.dls.onelabel.c) oneBannerInfo).f45180a;
            oneBanner2.setDataModel((in.swiggy.android.dls.onelabel.e) new in.swiggy.android.dls.onelabel.c(str));
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_7dp);
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_7dp);
            if (str.equals("BLACK")) {
                dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_14dp);
                dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_14dp);
            }
            OneBanner oneBanner3 = getOneBanner();
            ViewGroup.LayoutParams layoutParams2 = oneBanner3.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
            eVar2.setMargins(dimensionPixelSize2, dimensionPixelSize, getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp));
            oneBanner3.setLayoutParams(eVar2);
        }
    }

    private final void setPrice(Spanned price) {
        getPriceText().setText(price);
    }

    private final void setRxInfo(e0 restDetails) {
        m0 m0Var = this.f79472a;
        if (restDetails == null) {
            DlsTextView dlsTextView = m0Var.o;
            DlsTextView dlsTextView2 = m0Var.p;
            dlsTextView.setVisibility(8);
            dlsTextView2.setVisibility(8);
            m0Var.f80584f.setVisibility(8);
            m0Var.q.setVisibility(8);
            dlsTextView2.setOnClickListener(null);
            return;
        }
        d0 d0Var = restDetails.f81054e;
        DlsTextView dlsTextView3 = m0Var.o;
        DlsTextView dlsTextView4 = m0Var.o;
        DlsTextView dlsTextView5 = m0Var.p;
        dlsTextView3.setVisibility(0);
        dlsTextView5.setVisibility(0);
        m0Var.f80584f.setVisibility(0);
        dlsTextView5.setText(restDetails.f81051a);
        dlsTextView4.setText(restDetails.b);
        TextColor textColor = d0Var.f81860c;
        Icon icon = d0Var.f81859a;
        dlsTextView4.setTextColor(textColor);
        IconColor iconColor = d0Var.b;
        if (icon != null && iconColor != null) {
            m0Var.q.setIcon(icon);
            m0Var.q.setIconTint(iconColor);
        }
        m0Var.q.setVisibility(icon != null ? 0 : 8);
        dlsTextView5.setOnClickListener(new in.swiggy.android.track.v4.fragment.a(restDetails, 22));
    }

    private final void setStruckThroughPrice(String price) {
        getStruckThroughPrice().setText(price);
    }

    private final void setTag(t tag) {
        if (tag instanceof s) {
            getTagIcon().setVisibility(8);
            getTagIcon().setImageDrawable(null);
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_tag_icon_height);
            s sVar = (s) tag;
            in.swiggy.android.dls.imageloading.e eVar = sVar.f81153a;
            String strB = eVar.b.b(dimensionPixelSize, 0, eVar.f45173a);
            getTagIcon().setTag(getTagIcon().getId(), strB);
            sVar.a(getTagIcon(), strB);
            return;
        }
        if (tag instanceof r) {
            com.bumptech.glide.c.d(getTagIcon().getContext()).m(getTagIcon());
            getTagIcon().setVisibility(0);
            getTagIcon().setImageDrawable(((r) tag).f81125a);
            getTagIcon().setTag(getTagIcon().getId(), null);
            return;
        }
        if (tag != null) {
            p.j();
            return;
        }
        com.bumptech.glide.c.d(getTagIcon().getContext()).m(getTagIcon());
        getTagIcon().setVisibility(8);
        getTagIcon().setImageDrawable(null);
        getTagIcon().setTag(getTagIcon().getId(), null);
    }

    private final void setTitle(String title) {
        this.f79472a.u.setText(title);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        in.swiggy.android.dls.a aVar;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        c0 c0Var = this.b;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = new AccessibilityNodeInfo.AccessibilityAction(16, (c0Var == null || (aVar = c0Var.f81023h) == null) ? null : aVar.b);
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.addAction(accessibilityAction);
        }
    }

    public void setDataModel(@NotNull c0 model) {
        model.getClass();
        this.b = model;
        String str = model.b;
        q qVar = model.f81017a;
        in.swiggy.android.dls.imageloading.d dVar = model.f81018c;
        Function0 function0 = model.f81024i;
        e0 e0Var = model.o;
        Boolean bool = model.u;
        int i2 = e0Var == null ? in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_big_image_card_height_without_rx : in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_big_image_card_height;
        m0 m0Var = this.f79472a;
        ConstraintLayout constraintLayout = m0Var.f80590l;
        AppCompatImageView appCompatImageView = m0Var.b;
        constraintLayout.getLayoutParams().height = getResources().getDimensionPixelSize(i2);
        ImageCard imageCard = getImageCard();
        ViewGroup.LayoutParams layoutParams = imageCard.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        ((ViewGroup.MarginLayoutParams) eVar).width = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_big_image_card_width);
        ((ViewGroup.MarginLayoutParams) eVar).height = e0Var != null ? getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_big_image_card_height) : getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_big_image_card_height_without_rx);
        imageCard.setLayoutParams(eVar);
        com.payu.crashlogger.e.M(getImageCard(), str, dVar);
        if (function0 != null) {
            getImageCard().setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(16, function0));
        } else {
            androidx.work.impl.utils.a.i(getImageCard());
        }
        getImageCard().setShouldGrayscale(Intrinsics.e(bool, Boolean.TRUE));
        setRxInfo(e0Var);
        View overLay = getOverLay();
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{getContext().getColor(d.black_100), getContext().getColor(d.black_80), getContext().getColor(d.black_60), getContext().getColor(d.black_10), 0, 0});
        gradientDrawable.setGradientType(0);
        gradientDrawable.setCornerRadius(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp));
        overLay.setBackground(gradientDrawable);
        setOneBanner(model.q);
        boolean z = model.f81027l;
        DlsTextView dlsTextView = m0Var.p;
        appCompatImageView.setVisibility((!z || e0Var == null) ? 8 : 0);
        appCompatImageView.setImageResource(f.ic_ad_icon);
        if (z) {
            ViewGroup.LayoutParams layoutParams2 = dlsTextView.getLayoutParams();
            layoutParams2.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.setMarginStart(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp));
            dlsTextView.setLayoutParams(marginLayoutParams);
        } else {
            ViewGroup.LayoutParams layoutParams3 = dlsTextView.getLayoutParams();
            layoutParams3.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams2.setMarginStart(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp));
            dlsTextView.setLayoutParams(marginLayoutParams2);
        }
        setDietaryClassification(qVar.f81114c);
        setTag(model.f81019d);
        setTitle(qVar.f81113a);
        setPrice(qVar.b);
        setStruckThroughPrice(model.f81025j);
        h hVar = model.f81022g;
        Integer num = model.f81021f;
        if (hVar instanceof in.swiggy.dls.componentkit.menuitem.a) {
            in.swiggy.dls.componentkit.menuitem.a aVar = (in.swiggy.dls.componentkit.menuitem.a) hVar;
            int iIntValue = num != null ? num.intValue() : 0;
            getAddItemButton().setVisibility(0);
            getAddItemButton().setDataModel(new in.swiggy.android.dls.addbutton.g(in.swiggy.android.dls.addbutton.r.f43982c, aVar.f81007a, aVar.b, aVar.f81008c, "", iIntValue, null, null, null, null, null, null, null, null, null, null, null, 262080));
            getUnavailableItemButton().setVisibility(8);
        } else {
            if (!(hVar instanceof in.swiggy.dls.componentkit.menuitem.b)) {
                p.j();
                return;
            }
            in.swiggy.dls.componentkit.menuitem.b bVar = (in.swiggy.dls.componentkit.menuitem.b) hVar;
            getUnavailableItemButton().setVisibility(0);
            getUnavailableItemButton().setLabel(bVar.f81014a);
            getUnavailableItemButton().setButtonSize(bVar.b);
            getAddItemButton().setVisibility(8);
        }
        setAccessibilityInfo(model.f81023h);
        Float f2 = qVar.f81117f;
        setDishRating(f2 != null ? f2.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        setMetaInfo(model.n);
        setImageBadge(model.p);
    }

    public final void setQuantity(int quantity) {
        this.f79472a.f80581c.B(quantity);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c0 m354getDataModel() {
        return this.b;
    }
}
