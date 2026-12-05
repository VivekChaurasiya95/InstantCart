package in.swiggy.dls.componentkit.menuitem;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.dls.componentkit.databinding.t2;
import in.swiggy.dls.componentkit.databinding.u0;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import in.swiggy.dls.componentkit.overlay.Overlay;
import in.swiggy.dls.componentkit.overlay.OverlayGradient;
import in.swiggy.dls.componentkit.overlay.v2.OverlayV2;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\u0013J\u0019\u0010$\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\r2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\r2\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\r2\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b2\u00101J\u0017\u00105\u001a\u00020\r2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00109\u001a\u00020\r2\b\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\r2\u0006\u0010;\u001a\u00020\u0014H\u0002¢\u0006\u0004\b<\u0010\u0017J\u0017\u0010?\u001a\u00020\r2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\bA\u0010\u0013R\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010S\u001a\u00020N8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010PR\u0014\u0010W\u001a\u00020T8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0014\u0010Y\u001a\u00020T8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bX\u0010VR\u0014\u0010[\u001a\u00020T8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010VR\u0014\u0010^\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0014\u0010b\u001a\u00020_8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0014\u0010f\u001a\u00020c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u0014\u0010j\u001a\u00020g8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020g8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bk\u0010iR\u0014\u0010p\u001a\u00020m8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bn\u0010oR\u0014\u0010t\u001a\u00020q8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\br\u0010sR\u0014\u0010v\u001a\u00020q8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bu\u0010sR\u0014\u0010x\u001a\u00020q8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bw\u0010s¨\u0006y"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/RecommendedMenuItemValueOffer;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/menuitem/c0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/c0;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/c0;)V", "", "quantity", "setQuantity", "(I)V", "", "isUnLocked", "setOfferUnLockedState", "(Z)V", "Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;", "dietaryClassification", "setDietaryClassification", "(Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;)V", "Lin/swiggy/dls/componentkit/menuitem/n;", "imageBadge", "setImageBadge", "(Lin/swiggy/dls/componentkit/menuitem/n;)V", "bottomMarginRes", "setValueOfferBottomPadding", "Lin/swiggy/dls/componentkit/menuitem/e0;", "restDetails", "setRxInfo", "(Lin/swiggy/dls/componentkit/menuitem/e0;)V", "Lin/swiggy/dls/componentkit/menuitem/dishtagitem/d;", "metaDescription", "setMetaInfo", "(Lin/swiggy/dls/componentkit/menuitem/dishtagitem/d;)V", "Lin/swiggy/dls/componentkit/menuitem/q;", "menuItem", "setDishRating", "(Lin/swiggy/dls/componentkit/menuitem/q;)V", "Lin/swiggy/dls/componentkit/menuitem/t;", "tag", "setOverlayTag", "(Lin/swiggy/dls/componentkit/menuitem/t;)V", "setTag", "", EntityTileTextContainer.TITLE, "setTitle", "(Ljava/lang/String;)V", "Landroid/text/Spanned;", "price", "setPrice", "(Landroid/text/Spanned;)V", "isEoUnlocked", "setUpDealRushVariant", "Lin/swiggy/android/dls/a;", "componentAccessibilityInfo", "setAccessibilityInfo", "(Lin/swiggy/android/dls/a;)V", "setButtonBottomMargin", "Lin/swiggy/android/dls/haptics/Haptic;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lin/swiggy/android/dls/haptics/Haptic;", "getHapticType", "()Lin/swiggy/android/dls/haptics/Haptic;", "setHapticType", "(Lin/swiggy/android/dls/haptics/Haptic;)V", "hapticType", "Lin/swiggy/dls/componentkit/databinding/t2;", "getValueOfferBinding", "()Lin/swiggy/dls/componentkit/databinding/t2;", "valueOfferBinding", "Lin/swiggy/android/dls/imagecard/ImageCard;", "getImageCard", "()Lin/swiggy/android/dls/imagecard/ImageCard;", "imageCard", "getOutOfStockImageCard", "outOfStockImageCard", "Landroid/widget/ImageView;", "getTagIcon", "()Landroid/widget/ImageView;", "tagIcon", "getOverlayTagIcon", "overlayTagIcon", "getDietaryIcon", "dietaryIcon", "getButtonContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "buttonContainer", "Lin/swiggy/android/dls/addbutton/AddItemButtonV2;", "getAddItemButton", "()Lin/swiggy/android/dls/addbutton/AddItemButtonV2;", "addItemButton", "Lin/swiggy/android/dls/addbutton/UnavailableItemButton;", "getUnavailableItemButton", "()Lin/swiggy/android/dls/addbutton/UnavailableItemButton;", "unavailableItemButton", "Lin/swiggy/android/dls/textview/DlsTextView;", "getPriceText", "()Lin/swiggy/android/dls/textview/DlsTextView;", "priceText", "getActualPriceText", "actualPriceText", "Lin/swiggy/android/dls/textview/DlsStrikethroughTextView;", "getStruckThroughPrice", "()Lin/swiggy/android/dls/textview/DlsStrikethroughTextView;", "struckThroughPrice", "Lin/swiggy/dls/componentkit/slot/BadgeSlotView;", "getBadgeSlotTopTitle", "()Lin/swiggy/dls/componentkit/slot/BadgeSlotView;", "badgeSlotTopTitle", "getBadgeSlotTopRight", "badgeSlotTopRight", "getBadgeSlotTopLeft", "badgeSlotTopLeft", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RecommendedMenuItemValueOffer extends ConstraintLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f80999g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0 f81000a;
    public in.swiggy.dls.componentkit.databinding.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c0 f81001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public Haptic hapticType;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f81003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f81004f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendedMenuItemValueOffer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, RecommendedMenuItemValueOffer$binding$1.b);
        aVarO.getClass();
        u0 u0Var = (u0) aVarO;
        this.f81000a = u0Var;
        this.hapticType = Haptic.Weak;
        this.f81003e = new ArrayList();
        this.hapticType = kotlin.jvm.internal.m.v(context, attributeSet, this.hapticType);
        u0Var.f80725a.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, in.swiggy.android.dls.e.scale_down_on_press));
        androidx.work.impl.utils.a.k(getUnavailableItemButton());
        float dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
        u0Var.f80727d.a(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
    }

    private final DlsTextView getActualPriceText() {
        return this.f81000a.b;
    }

    private final AddItemButtonV2 getAddItemButton() {
        return this.f81000a.f80726c;
    }

    private final BadgeSlotView getBadgeSlotTopLeft() {
        return this.f81000a.f80728e;
    }

    private final BadgeSlotView getBadgeSlotTopRight() {
        return this.f81000a.f80729f;
    }

    private final BadgeSlotView getBadgeSlotTopTitle() {
        return this.f81000a.f80730g;
    }

    private final ConstraintLayout getButtonContainer() {
        return this.f81000a.f80731h;
    }

    private final ImageView getDietaryIcon() {
        return this.f81000a.f80733j;
    }

    private final ImageCard getImageCard() {
        return this.f81000a.n;
    }

    private final ImageCard getOutOfStockImageCard() {
        return this.f81000a.q;
    }

    private final ImageView getOverlayTagIcon() {
        return this.f81000a.r;
    }

    private final DlsTextView getPriceText() {
        return this.f81000a.s;
    }

    private final DlsStrikethroughTextView getStruckThroughPrice() {
        return this.f81000a.z;
    }

    private final ImageView getTagIcon() {
        return this.f81000a.A;
    }

    private final UnavailableItemButton getUnavailableItemButton() {
        return this.f81000a.D;
    }

    private final t2 getValueOfferBinding() {
        return this.f81000a.E;
    }

    public static void l(RecommendedMenuItemValueOffer recommendedMenuItemValueOffer, Function0 function0) {
        in.swiggy.android.widget.grid.meals.view.di.a.C(recommendedMenuItemValueOffer.getImageCard(), recommendedMenuItemValueOffer.hapticType);
        function0.invoke();
    }

    private final void setAccessibilityInfo(in.swiggy.android.dls.a componentAccessibilityInfo) {
        setContentDescription(componentAccessibilityInfo.f43904a);
    }

    private final void setButtonBottomMargin(int bottomMarginRes) {
        ViewGroup.LayoutParams layoutParams = getButtonContainer().getLayoutParams();
        layoutParams.getClass();
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = getResources().getDimensionPixelSize(bottomMarginRes);
        getButtonContainer().setLayoutParams(eVar);
    }

    private final void setDietaryClassification(DietaryClassification dietaryClassification) {
        getDietaryIcon().setImageResource(dietaryClassification.getMediumIcon());
    }

    private final void setDishRating(q menuItem) {
        Float f2 = menuItem.f81117f;
        String str = menuItem.f81118g;
        in.swiggy.dls.componentkit.menuitem.rating.e eVar = menuItem.f81120i;
        float fFloatValue = f2 != null ? f2.floatValue() : 0.0f;
        u0 u0Var = this.f81000a;
        if (fFloatValue == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            u0Var.t.setVisibility(4);
            u0Var.o.setVisibility(8);
            return;
        }
        if (eVar != null) {
            ConstraintLayout constraintLayout = u0Var.t;
            MenuItemRating menuItemRating = u0Var.o;
            constraintLayout.setVisibility(4);
            menuItemRating.setVisibility(0);
            menuItemRating.setDataModel(eVar);
            return;
        }
        u0Var.t.setVisibility(0);
        u0Var.o.setVisibility(8);
        Context context = getContext();
        int i2 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_0_3;
        if (3.0f <= fFloatValue && fFloatValue < 4.0f) {
            i2 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_3_4;
        } else if (fFloatValue >= 4.0f) {
            i2 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_4_5;
        }
        int color = context.getColor(i2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(color);
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp);
        gradientDrawable.setCornerRadii(new float[]{dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset});
        u0Var.t.setBackground(gradientDrawable);
        u0Var.f80734k.setText(String.valueOf(fFloatValue));
        DlsTextView dlsTextView = u0Var.f80735l;
        if (str == null || str.length() == 0) {
            dlsTextView.setVisibility(8);
        } else {
            dlsTextView.setText(str);
            dlsTextView.setVisibility(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002d  */
    private final void setImageBadge(n imageBadge) {
        float f2;
        in.swiggy.android.dls.imageloading.d dVar;
        u0 u0Var = this.f81000a;
        if (imageBadge == null) {
            u0Var.f80736m.setVisibility(8);
            return;
        }
        float f3 = imageBadge.b;
        if (f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f3 = 0.3f;
        }
        float f4 = imageBadge.f81103c;
        if (f4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f4 = 1.0f;
        }
        in.swiggy.dls.common_component_kit.model.l lVar = imageBadge.f81104d;
        float f5 = 8.0f;
        if (lVar != null) {
            f2 = lVar.b;
            if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 = 8.0f;
            }
        } else {
            f2 = 8.0f;
        }
        if (lVar != null) {
            float f6 = lVar.f79672c;
            if (f6 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f5 = f6;
            }
        }
        c0 c0Var = this.f81001c;
        if (c0Var == null || (dVar = c0Var.f81018c) == null) {
            return;
        }
        int i2 = (int) (f3 * getImageCard().getLayoutParams().width);
        int i3 = (int) (f4 * i2);
        AppCompatImageView appCompatImageView = u0Var.f80736m;
        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = i2;
        marginLayoutParams.height = i3;
        marginLayoutParams.leftMargin = 0;
        marginLayoutParams.topMargin = (int) in.swiggy.android.menupage.fragment.g.j(f2, appCompatImageView.getContext());
        marginLayoutParams.rightMargin = (int) in.swiggy.android.menupage.fragment.g.j(f5, appCompatImageView.getContext());
        marginLayoutParams.bottomMargin = 0;
        appCompatImageView.setLayoutParams(marginLayoutParams);
        dVar.b.a(dVar.f45172a.b(i3, i2, imageBadge.f81102a), u0Var.f80736m, new in.swiggy.android.imshoppinglist.databinding.f(this, 22));
    }

    private final void setMetaInfo(in.swiggy.dls.componentkit.menuitem.dishtagitem.d metaDescription) {
        u0 u0Var = this.f81000a;
        if (metaDescription == null) {
            u0Var.C.setVisibility(8);
        } else {
            u0Var.C.setVisibility(0);
            u0Var.C.setDataModel(metaDescription);
        }
    }

    private final void setOverlayTag(t tag) {
        com.bumptech.glide.c.d(getTagIcon().getContext()).m(getTagIcon());
        getTagIcon().setVisibility(8);
        getTagIcon().setImageDrawable(null);
        getTagIcon().setTag(getTagIcon().getId(), null);
        if (!(tag instanceof s)) {
            com.bumptech.glide.c.d(getOverlayTagIcon().getContext()).m(getOverlayTagIcon());
            getOverlayTagIcon().setVisibility(8);
            getOverlayTagIcon().setImageDrawable(null);
            getOverlayTagIcon().setTag(getOverlayTagIcon().getId(), null);
            return;
        }
        getOverlayTagIcon().setVisibility(8);
        getOverlayTagIcon().setImageDrawable(null);
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_overlay_tag_icon_height);
        s sVar = (s) tag;
        in.swiggy.android.dls.imageloading.e eVar = sVar.f81153a;
        String strB = eVar.b.b(dimensionPixelSize, 0, eVar.f45173a);
        getOverlayTagIcon().setTag(getOverlayTagIcon().getId(), strB);
        sVar.a(getOverlayTagIcon(), strB);
    }

    private final void setPrice(Spanned price) {
        getPriceText().setText(price);
    }

    private final void setRxInfo(e0 restDetails) {
        u0 u0Var = this.f81000a;
        if (restDetails == null) {
            DlsTextView dlsTextView = u0Var.u;
            DlsTextView dlsTextView2 = u0Var.v;
            dlsTextView.setVisibility(8);
            u0Var.x.setVisibility(8);
            dlsTextView2.setVisibility(8);
            u0Var.w.setVisibility(8);
            setValueOfferBottomPadding(in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp);
            dlsTextView2.setOnClickListener(null);
            return;
        }
        in.swiggy.dls.componentkit.restaurantlist.datamodels.d0 d0Var = restDetails.f81054e;
        DlsTextView dlsTextView3 = u0Var.u;
        DlsTextView dlsTextView4 = u0Var.u;
        DlsIcon dlsIcon = u0Var.x;
        DlsTextView dlsTextView5 = u0Var.v;
        dlsTextView3.setVisibility(0);
        dlsTextView5.setVisibility(0);
        u0Var.w.setVisibility(0);
        setValueOfferBottomPadding(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp);
        dlsTextView5.setText(restDetails.f81051a);
        dlsTextView4.setText(restDetails.b);
        TextColor textColor = d0Var.f81860c;
        Icon icon = d0Var.f81859a;
        dlsTextView4.setTextColor(textColor);
        if (icon != null) {
            dlsIcon.setIcon(icon);
        }
        IconColor iconColor = d0Var.b;
        if (iconColor != null) {
            dlsIcon.setIconTint(iconColor);
        }
        dlsIcon.setVisibility(icon != null ? 0 : 8);
        dlsTextView5.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(29, this, restDetails));
    }

    private final void setTag(t tag) {
        com.bumptech.glide.c.d(getOverlayTagIcon().getContext()).m(getOverlayTagIcon());
        getOverlayTagIcon().setVisibility(8);
        getOverlayTagIcon().setImageDrawable(null);
        getOverlayTagIcon().setTag(getOverlayTagIcon().getId(), null);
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
            androidx.work.impl.model.p.j();
            return;
        }
        com.bumptech.glide.c.d(getTagIcon().getContext()).m(getTagIcon());
        getTagIcon().setVisibility(8);
        getTagIcon().setImageDrawable(null);
        getTagIcon().setTag(getTagIcon().getId(), null);
    }

    private final void setTitle(String title) {
        this.f81000a.B.setText(title);
    }

    private final void setUpDealRushVariant(boolean isEoUnlocked) {
        c0 c0Var = this.f81001c;
        if (c0Var == null) {
            return;
        }
        q qVar = c0Var.f81017a;
        androidx.work.impl.utils.a.f(getPriceText(), false);
        androidx.work.impl.utils.a.f(getActualPriceText(), false);
        androidx.work.impl.utils.a.f(getStruckThroughPrice(), false);
        String str = c0Var.f81025j;
        String str2 = str == null ? "" : str;
        Object obj = qVar.b;
        if (obj == null) {
            obj = "";
        }
        String string = obj.toString();
        String str3 = qVar.f81123l;
        String str4 = str3 == null ? "" : str3;
        String str5 = qVar.f81124m;
        DealRushOfferDataModel dealRushOfferDataModel = new DealRushOfferDataModel(str2, string, str4, isEoUnlocked, str5 == null ? "" : str5);
        in.swiggy.dls.componentkit.databinding.j jVar = this.b;
        u0 u0Var = this.f81000a;
        if (jVar == null) {
            u0Var.f80732i.setOnInflateListener(new in.swiggy.android.clusterwidget.e(17, this, dealRushOfferDataModel));
        } else {
            jVar.Z(dealRushOfferDataModel);
        }
        androidx.work.impl.utils.a.q(u0Var.f80732i, false);
    }

    private final void setValueOfferBottomPadding(int bottomMarginRes) {
        ViewGroup.LayoutParams layoutParams = getValueOfferBinding().f80721a.getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, getResources().getDimensionPixelSize(bottomMarginRes));
    }

    @NotNull
    public final Haptic getHapticType() {
        return this.hapticType;
    }

    public final void m(String str, boolean z) {
        View view;
        View view2;
        String str2;
        c0 c0Var = this.f81001c;
        if (c0Var != null && c0Var.f81017a.f81122k == MenuItemOfferCategory.DEALRUSH && (str2 = c0Var.f81025j) != null && !StringsKt.T(str2)) {
            setUpDealRushVariant(z);
            return;
        }
        u0 u0Var = this.f81000a;
        if (str != null && !StringsKt.T(str)) {
            in.swiggy.dls.componentkit.databinding.j jVar = this.b;
            if (jVar != null) {
                jVar.Z(null);
            }
            in.swiggy.dls.componentkit.databinding.j jVar2 = this.b;
            if (jVar2 != null && (view2 = jVar2.f10142e) != null) {
                androidx.work.impl.utils.a.f(view2, false);
            }
            androidx.work.impl.utils.a.f(u0Var.f80732i, false);
            getStruckThroughPrice().setText(str);
            getStruckThroughPrice().setVisibility(0);
            DlsTextView priceText = getPriceText();
            ViewGroup.LayoutParams layoutParams = priceText.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp);
            priceText.setLayoutParams(eVar);
            return;
        }
        in.swiggy.dls.componentkit.databinding.j jVar3 = this.b;
        if (jVar3 != null) {
            jVar3.Z(null);
        }
        in.swiggy.dls.componentkit.databinding.j jVar4 = this.b;
        if (jVar4 != null && (view = jVar4.f10142e) != null) {
            androidx.work.impl.utils.a.f(view, false);
        }
        androidx.work.impl.utils.a.f(u0Var.f80732i, false);
        androidx.work.impl.utils.a.f(getActualPriceText(), false);
        getStruckThroughPrice().setVisibility(4);
        getPriceText().setVisibility(0);
        DlsTextView priceText2 = getPriceText();
        ViewGroup.LayoutParams layoutParams2 = priceText2.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
        ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp);
        priceText2.setLayoutParams(eVar2);
    }

    public final void n(boolean z) {
        int paintFlags;
        c0 c0Var;
        q qVar;
        String str;
        c0 c0Var2 = this.f81001c;
        Spanned spanned = null;
        String str2 = c0Var2 != null ? c0Var2.f81025j : null;
        if (str2 == null || StringsKt.T(str2) || z || this.f81004f || !((c0Var = this.f81001c) == null || c0Var.f81017a.f81122k != MenuItemOfferCategory.DEALRUSH || (str = c0Var.f81025j) == null || StringsKt.T(str))) {
            androidx.work.impl.utils.a.f(getActualPriceText(), false);
            getPriceText().setVisibility(0);
            if (z) {
                getPriceText().setTextColor(TextColor.TEXT_COLOR_MED_EMPHASIS);
                paintFlags = getPriceText().getPaintFlags() | 16;
            } else {
                getPriceText().setTextColor(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                paintFlags = getPriceText().getPaintFlags() & (-17);
            }
            getPriceText().setPaintFlags(paintFlags);
            return;
        }
        c0 c0Var3 = this.f81001c;
        if (c0Var3 != null && (qVar = c0Var3.f81017a) != null) {
            spanned = qVar.b;
        }
        in.swiggy.android.discovery.services.b0.r(getActualPriceText(), spanned);
        androidx.work.impl.utils.a.q(getActualPriceText(), false);
        DlsTextView actualPriceText = getActualPriceText();
        actualPriceText.setPaintFlags(actualPriceText.getPaintFlags() & (-17));
        androidx.work.impl.utils.a.f(getPriceText(), false);
    }

    public final void o(boolean z) {
        boolean z2;
        in.swiggy.dls.componentkit.srp.d dVar;
        DealRushOfferDataModel dealRushOfferDataModel;
        c0 c0Var = this.f81001c;
        u0 u0Var = this.f81000a;
        if (c0Var == null || (dVar = c0Var.F) == null) {
            z2 = z;
            u0Var.E.f80721a.setVisibility(8);
            this.f81004f = false;
        } else {
            t2 valueOfferBinding = getValueOfferBinding();
            if (valueOfferBinding != null) {
                DlsTextView dlsTextView = valueOfferBinding.f80723d;
                AppCompatImageView appCompatImageView = valueOfferBinding.f80722c;
                DlsTextView dlsTextView2 = valueOfferBinding.f80724e;
                boolean z3 = dVar.f82105h;
                TextColor textColor = dVar.f82099a;
                if (!z3) {
                    this.f81003e.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.VALUESAVER, new m(valueOfferBinding, 1)));
                }
                appCompatImageView.setVisibility(z ? 8 : 0);
                dlsTextView2.setTextColor(textColor);
                dlsTextView2.setText(dVar.f82102e);
                int i2 = z ? in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp : in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp;
                ViewGroup.LayoutParams layoutParams = dlsTextView2.getLayoutParams();
                layoutParams.getClass();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(getResources().getDimensionPixelSize(i2), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                Context context = getContext();
                context.getClass();
                appCompatImageView.setImageTintList(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context, dVar.b)));
                dlsTextView.setTextColor(textColor);
                dlsTextView.setText(z ? dVar.f82104g : dVar.f82103f);
                int color = getContext().getColor(dVar.f82100c);
                int color2 = getContext().getColor(dVar.f82101d);
                ConstraintLayout constraintLayout = valueOfferBinding.f80721a;
                constraintLayout.getClass();
                in.swiggy.android.discovery.services.b0.W(constraintLayout, color, color2, in.swiggy.android.dls.h.corner_radius_fifty_percent);
            }
            in.swiggy.dls.componentkit.databinding.j jVar = this.b;
            if (jVar != null) {
                DealRushOfferDataModel dealRushOfferDataModel2 = jVar.A;
                if (dealRushOfferDataModel2 != null) {
                    String str = dealRushOfferDataModel2.f80924a;
                    String str2 = dealRushOfferDataModel2.b;
                    String str3 = dealRushOfferDataModel2.f80925c;
                    String str4 = dealRushOfferDataModel2.f80926d;
                    str2.getClass();
                    str3.getClass();
                    str4.getClass();
                    z2 = z;
                    dealRushOfferDataModel = new DealRushOfferDataModel(str, str2, str3, z2, str4);
                } else {
                    z2 = z;
                    dealRushOfferDataModel = null;
                }
                jVar.Z(dealRushOfferDataModel);
            } else {
                z2 = z;
            }
            u0Var.E.f80721a.setVisibility(0);
            this.f81004f = true;
        }
        n(z2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        in.swiggy.android.dls.a aVar;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        c0 c0Var = this.f81001c;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = new AccessibilityNodeInfo.AccessibilityAction(16, (c0Var == null || (aVar = c0Var.f81023h) == null) ? null : aVar.b);
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.addAction(accessibilityAction);
        }
    }

    public void setDataModel(@NotNull c0 model) {
        in.swiggy.dls.componentkit.overlay.f fVar;
        in.swiggy.dls.componentkit.overlay.j hVar;
        boolean zM;
        boolean zL;
        in.swiggy.dls.componentkit.overlay.j hVar2;
        in.swiggy.dls.componentkit.overlay.v2.d dVar;
        Integer num;
        Integer num2;
        model.getClass();
        ArrayList arrayList = this.f81003e;
        arrayList.clear();
        this.f81001c = model;
        String str = model.b;
        in.swiggy.android.widget.grid.meals.view.di.a aVar = model.f81028m;
        Map map = model.r;
        in.swiggy.dls.componentkit.srp.d dVar2 = model.F;
        q qVar = model.f81017a;
        in.swiggy.android.dls.imageloading.d dVar3 = model.f81018c;
        Function0 function0 = model.f81024i;
        Boolean bool = model.u;
        ImageCard imageCard = getImageCard();
        ViewGroup.LayoutParams layoutParams = imageCard.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_small_image_card_width);
        c0 c0Var = this.f81001c;
        if ((c0Var != null ? c0Var.s : null) != null && c0Var != null && (num2 = c0Var.s) != null) {
            dimensionPixelSize = num2.intValue();
        }
        layoutParams2.width = dimensionPixelSize;
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_small_image_card_height);
        c0 c0Var2 = this.f81001c;
        if ((c0Var2 != null ? c0Var2.t : null) != null && c0Var2 != null && (num = c0Var2.t) != null) {
            dimensionPixelSize2 = num.intValue();
        }
        layoutParams2.height = dimensionPixelSize2;
        imageCard.setLayoutParams(layoutParams2);
        com.payu.crashlogger.e.M(getImageCard(), str, dVar3);
        if (function0 != null) {
            getImageCard().setOnClickListener(new d0(0, this, function0));
        } else {
            androidx.work.impl.utils.a.i(getImageCard());
        }
        getImageCard().setShouldGrayscale(Intrinsics.e(bool, Boolean.TRUE));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(0);
        Context context = getContext();
        context.getClass();
        gradientDrawable.setStroke(1, in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.colorBorderSecondary));
        gradientDrawable.setCornerRadius(getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp));
        u0 u0Var = this.f81000a;
        FrameLayout frameLayout = u0Var.p;
        frameLayout.setPadding(1, 1, 1, 1);
        frameLayout.setBackground(gradientDrawable);
        getOutOfStockImageCard().setVisibility(4);
        setDietaryClassification(qVar.f81114c);
        t tVar = model.f81020e;
        if (tVar != null) {
            setOverlayTag(tVar);
        } else {
            setTag(model.f81019d);
        }
        setTitle(qVar.f81113a);
        setPrice(qVar.b);
        m(model.f81025j, dVar2 != null && dVar2.f82105h);
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar3 = model.f81022g;
        Integer num3 = model.f81021f;
        if (hVar3 instanceof a) {
            a aVar2 = (a) hVar3;
            int iIntValue = num3 != null ? num3.intValue() : 0;
            getAddItemButton().setVisibility(0);
            Function0 function1 = aVar2.f81007a;
            Function0 function2 = aVar2.b;
            Function0 function3 = aVar2.f81008c;
            in.swiggy.android.dls.addbutton.u uVar = in.swiggy.android.dls.addbutton.u.f43985c;
            ThemeType themeType = aVar2.f81010e;
            ItemEmphasis itemEmphasis = ItemEmphasis.LOW;
            c0 c0Var3 = this.f81001c;
            getAddItemButton().setDataModel(new in.swiggy.android.dls.addbutton.g(uVar, function1, function2, function3, "", iIntValue, null, itemEmphasis, null, null, themeType, c0Var3 != null ? c0Var3.y : null, c0Var3 != null ? c0Var3.z : null, c0Var3 != null ? c0Var3.A : null, null, null, null, 231232));
            getUnavailableItemButton().setVisibility(8);
        } else {
            if (!(hVar3 instanceof b)) {
                androidx.work.impl.model.p.j();
                return;
            }
            b bVar = (b) hVar3;
            getUnavailableItemButton().setVisibility(0);
            getUnavailableItemButton().setLabel(bVar.f81014a);
            getUnavailableItemButton().setButtonSize(bVar.b);
            getAddItemButton().setVisibility(8);
        }
        setAccessibilityInfo(model.f81023h);
        boolean zE = Intrinsics.e(map.get(XPKeys.USE_OVERLAY2), "true");
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.c cVar = model.f81026k;
        boolean z = model.f81027l;
        in.swiggy.dls.componentkit.overlay.c cVar2 = in.swiggy.dls.componentkit.overlay.a.f81470a;
        in.swiggy.dls.componentkit.overlay.b bVar2 = in.swiggy.dls.componentkit.overlay.b.f81471a;
        if (zE) {
            boolean z2 = aVar instanceof in.swiggy.dls.componentkit.nuggets.imagechicletcard.b;
            if (z2) {
                hVar2 = new in.swiggy.dls.componentkit.overlay.i(Boolean.valueOf(z));
            } else {
                String str2 = cVar != null ? cVar.f81213c : null;
                if (str2 == null || StringsKt.T(str2)) {
                    hVar2 = new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(z), null, false);
                } else {
                    hVar2 = new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(z), cVar != null ? cVar.f81213c : null, false);
                }
            }
            in.swiggy.dls.componentkit.overlay.j jVar = hVar2;
            in.swiggy.android.dls.textview.q qVarD = in.swiggy.dls.componentkit.overlay.v2.c.d(cVar != null ? cVar.f81212a : null, jVar, z, false, cVar != null ? cVar.f81214d : null, false, 32);
            in.swiggy.android.dls.textview.q qVarB = in.swiggy.dls.componentkit.overlay.v2.c.b(cVar != null ? cVar.b : null, jVar);
            in.swiggy.android.dls.textview.q qVarE = in.swiggy.dls.componentkit.overlay.v2.c.e(cVar != null ? cVar.f81213c : null);
            Context context2 = getContext();
            context2.getClass();
            in.swiggy.dls.componentkit.overlay.v2.a aVarA = in.swiggy.dls.componentkit.overlay.v2.c.a(context2, cVar != null ? cVar.f81215e : null);
            if (z2) {
                cVar2 = bVar2;
            }
            in.swiggy.dls.componentkit.overlay.j jVar2 = cVar != null ? jVar : cVar2;
            boolean z3 = cVar != null || z;
            ImageCard imageCard2 = getImageCard();
            if (z3) {
                dVar = new in.swiggy.dls.componentkit.overlay.v2.d(qVarE, qVarD, qVarB, aVarA, jVar2, OverlayGradient.Regular, z, cVar != null, false, 768);
            } else {
                dVar = null;
            }
            com.google.common.util.concurrent.c.g(imageCard2, dVar);
        } else {
            if (cVar != null) {
                String str3 = cVar.f81213c;
                if (aVar instanceof in.swiggy.dls.componentkit.nuggets.imagechicletcard.b) {
                    hVar = new in.swiggy.dls.componentkit.overlay.i(Boolean.valueOf(z));
                } else {
                    if (StringsKt.T(str3)) {
                        hVar = new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(z), null, false);
                    } else {
                        hVar = new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(z), str3, false);
                    }
                    fVar = new in.swiggy.dls.componentkit.overlay.f(new in.swiggy.dls.componentkit.overlay.o(hVar, cVar.f81212a, cVar.b, cVar.f81215e, cVar.f81214d, 32));
                }
                fVar = new in.swiggy.dls.componentkit.overlay.f(new in.swiggy.dls.componentkit.overlay.o(hVar, cVar.f81212a, cVar.b, cVar.f81215e, cVar.f81214d, 32));
            } else {
                fVar = null;
            }
            boolean z4 = fVar != null || z;
            if (aVar instanceof in.swiggy.dls.componentkit.nuggets.imagechicletcard.b) {
                cVar2 = bVar2;
            }
            if (!z4) {
                fVar = null;
            } else if (fVar == null) {
                fVar = new in.swiggy.dls.componentkit.overlay.f(new in.swiggy.dls.componentkit.overlay.k(cVar2));
            }
            if (fVar != null) {
                fVar.f81475c = map;
            }
            com.google.android.play.core.splitinstall.o.v(getImageCard(), fVar);
        }
        setDishRating(qVar);
        setMetaInfo(model.n);
        setRxInfo(model.o);
        setImageBadge(model.p);
        setButtonBottomMargin(model.x);
        if (dVar2 != null) {
            o(dVar2.f82105h);
        } else {
            this.f81004f = false;
            n(false);
        }
        Function1 function4 = model.G;
        if (function4 != null) {
            function4.invoke(arrayList);
        }
        in.swiggy.dls.componentkit.slot.b bVar3 = model.H;
        getBadgeSlotTopTitle().setVisibility(8);
        getBadgeSlotTopLeft().setVisibility(8);
        getBadgeSlotTopRight().setVisibility(8);
        if (bVar3 != null) {
            bVar3.l(getBadgeSlotTopTitle(), RecommendedMenuItemDataModel$BadgePosition.ABOVE_TITLE);
        }
        if (bVar3 != null) {
            bVar3.l(getBadgeSlotTopRight(), RecommendedMenuItemDataModel$BadgePosition.IMAGE_TOP_RIGHT);
        }
        if (bVar3 != null) {
            bVar3.l(getBadgeSlotTopLeft(), RecommendedMenuItemDataModel$BadgePosition.IMAGE_TOP_LEFT);
        }
        c0 c0Var4 = this.f81001c;
        if (c0Var4 == null) {
            return;
        }
        if (!getImageCard().b()) {
            int childCount = getImageCard().getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    zM = false;
                    break;
                }
                View childAt = getImageCard().getChildAt(i2);
                if (childAt instanceof OverlayV2) {
                    zM = ((OverlayV2) childAt).m();
                    break;
                } else {
                    if (childAt instanceof Overlay) {
                        zM = ((Overlay) childAt).n();
                        break;
                    }
                    i2++;
                }
            }
        } else {
            zM = false;
            break;
        }
        boolean z5 = u0Var.f80736m.getVisibility() == 0;
        if (!getImageCard().b()) {
            int childCount2 = getImageCard().getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 >= childCount2) {
                    zL = false;
                    break;
                }
                View childAt2 = getImageCard().getChildAt(i3);
                if (childAt2 instanceof OverlayV2) {
                    zL = ((OverlayV2) childAt2).l();
                    break;
                } else {
                    if (childAt2 instanceof Overlay) {
                        zL = ((Overlay) childAt2).m();
                        break;
                    }
                    i3++;
                }
            }
        } else {
            zL = false;
            break;
        }
        c0Var4.B.invoke(new in.swiggy.dls.componentkit.menuitem.uistate.b(zM, z5, zL, u0Var.C.getVisibility() == 0));
    }

    public final void setHapticType(@NotNull Haptic haptic) {
        haptic.getClass();
        this.hapticType = haptic;
    }

    public final void setOfferUnLockedState(boolean isUnLocked) {
        o(isUnLocked);
        c0 c0Var = this.f81001c;
        m(c0Var != null ? c0Var.f81025j : null, isUnLocked);
    }

    public final void setQuantity(int quantity) {
        this.f81000a.f80726c.B(quantity);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c0 m379getDataModel() {
        return this.f81001c;
    }
}
