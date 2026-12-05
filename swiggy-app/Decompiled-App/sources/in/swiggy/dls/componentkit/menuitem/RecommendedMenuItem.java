package in.swiggy.dls.componentkit.menuitem;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.ui.m0;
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
import in.swiggy.dls.componentkit.databinding.t0;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import in.swiggy.dls.componentkit.overlay.Overlay;
import in.swiggy.dls.componentkit.overlay.OverlayGradient;
import in.swiggy.dls.componentkit.overlay.v2.OverlayV2;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b(\u0010'J\u0017\u0010+\u001a\u00020\r2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\r2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\r2\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\r2\b\u00102\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b5\u00100J\u0017\u00107\u001a\u00020\r2\u0006\u00106\u001a\u00020-H\u0002¢\u0006\u0004\b7\u00100J\u0017\u0010:\u001a\u00020\r2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\r2\u0006\u0010<\u001a\u00020\u0010H\u0002¢\u0006\u0004\b=\u0010\u0013R\"\u0010E\u001a\u00020>8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010K\u001a\u00020F8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010HR\u0014\u0010O\u001a\u00020L8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020L8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010NR\u0014\u0010T\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0014\u0010V\u001a\u00020L8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010NR\u0014\u0010Z\u001a\u00020W8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0014\u0010b\u001a\u00020_8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0014\u0010f\u001a\u00020c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u0014\u0010j\u001a\u00020g8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020g8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bk\u0010iR\u0014\u0010n\u001a\u00020g8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bm\u0010iR\u0014\u0010p\u001a\u00020g8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bo\u0010iR\u0014\u0010r\u001a\u00020g8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bq\u0010i¨\u0006s"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/RecommendedMenuItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/menuitem/c0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/c0;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/c0;)V", "", "quantity", "setQuantity", "(I)V", "Lin/swiggy/dls/componentkit/menuitem/n;", "imageBadge", "setImageBadge", "(Lin/swiggy/dls/componentkit/menuitem/n;)V", "Lin/swiggy/dls/componentkit/menuitem/e0;", "restDetails", "setRxInfo", "(Lin/swiggy/dls/componentkit/menuitem/e0;)V", "Lin/swiggy/dls/componentkit/menuitem/dishtagitem/d;", "metaDescription", "setMetaInfo", "(Lin/swiggy/dls/componentkit/menuitem/dishtagitem/d;)V", "Lin/swiggy/dls/componentkit/menuitem/q;", "menuItem", "setDishRating", "(Lin/swiggy/dls/componentkit/menuitem/q;)V", "Lin/swiggy/dls/componentkit/menuitem/t;", "tag", "setOverlayTag", "(Lin/swiggy/dls/componentkit/menuitem/t;)V", "setTag", "Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;", "dietaryClassification", "setDietaryClassification", "(Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;)V", "", EntityTileTextContainer.TITLE, "setTitle", "(Ljava/lang/String;)V", "Landroid/text/Spanned;", "price", "setPrice", "(Landroid/text/Spanned;)V", "setStruckThroughPrice", "updatedPrice", "setUpDealRushVariant", "Lin/swiggy/android/dls/a;", "componentAccessibilityInfo", "setAccessibilityInfo", "(Lin/swiggy/android/dls/a;)V", "bottomMarginRes", "setButtonBottomMargin", "Lin/swiggy/android/dls/haptics/Haptic;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lin/swiggy/android/dls/haptics/Haptic;", "getHapticType", "()Lin/swiggy/android/dls/haptics/Haptic;", "setHapticType", "(Lin/swiggy/android/dls/haptics/Haptic;)V", "hapticType", "Lin/swiggy/android/dls/imagecard/ImageCard;", "getImageCard", "()Lin/swiggy/android/dls/imagecard/ImageCard;", "imageCard", "getOutOfStockImageCard", "outOfStockImageCard", "Landroid/widget/ImageView;", "getOverlayTagIcon", "()Landroid/widget/ImageView;", "overlayTagIcon", "getTagIcon", "tagIcon", "getButtonContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "buttonContainer", "getDietaryIcon", "dietaryIcon", "Lin/swiggy/android/dls/addbutton/AddItemButtonV2;", "getAddItemButton", "()Lin/swiggy/android/dls/addbutton/AddItemButtonV2;", "addItemButton", "Lin/swiggy/android/dls/addbutton/UnavailableItemButton;", "getUnavailableItemButton", "()Lin/swiggy/android/dls/addbutton/UnavailableItemButton;", "unavailableItemButton", "Lin/swiggy/android/dls/textview/DlsTextView;", "getPriceText", "()Lin/swiggy/android/dls/textview/DlsTextView;", "priceText", "Lin/swiggy/android/dls/textview/DlsStrikethroughTextView;", "getStruckThroughPrice", "()Lin/swiggy/android/dls/textview/DlsStrikethroughTextView;", "struckThroughPrice", "Lin/swiggy/dls/componentkit/slot/BadgeSlotView;", "getBadgeSlotTopTitle", "()Lin/swiggy/dls/componentkit/slot/BadgeSlotView;", "badgeSlotTopTitle", "getBadgeSlotTopRight", "badgeSlotTopRight", "getBadgeSlotTopLeft", "badgeSlotTopLeft", "getBadgeSlotBelowDishTitle", "badgeSlotBelowDishTitle", "getBadgeSlotAboveDescription", "badgeSlotAboveDescription", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RecommendedMenuItem extends ConstraintLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f80995e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t0 f80996a;
    public in.swiggy.dls.componentkit.databinding.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c0 f80997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public Haptic hapticType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendedMenuItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, RecommendedMenuItem$binding$1.b);
        aVarO.getClass();
        t0 t0Var = (t0) aVarO;
        this.f80996a = t0Var;
        this.hapticType = Haptic.Weak;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(0);
        gradientDrawable.setStroke(1, in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.colorBorderSecondary));
        gradientDrawable.setCornerRadius(getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp));
        this.hapticType = kotlin.jvm.internal.m.v(context, attributeSet, this.hapticType);
        t0Var.f80709a.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, in.swiggy.android.dls.e.scale_down_on_press));
        androidx.work.impl.utils.a.k(getUnavailableItemButton());
        float dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
        t0Var.f80711d.a(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        FrameLayout frameLayout = t0Var.s;
        frameLayout.setPadding(1, 1, 1, 1);
        frameLayout.setBackground(gradientDrawable);
    }

    private final AddItemButtonV2 getAddItemButton() {
        return this.f80996a.f80710c;
    }

    private final BadgeSlotView getBadgeSlotAboveDescription() {
        return this.f80996a.f80712e;
    }

    private final BadgeSlotView getBadgeSlotBelowDishTitle() {
        return this.f80996a.f80713f;
    }

    private final BadgeSlotView getBadgeSlotTopLeft() {
        return this.f80996a.f80714g;
    }

    private final BadgeSlotView getBadgeSlotTopRight() {
        return this.f80996a.f80715h;
    }

    private final BadgeSlotView getBadgeSlotTopTitle() {
        return this.f80996a.f80716i;
    }

    private final ConstraintLayout getButtonContainer() {
        return this.f80996a.f80717j;
    }

    private final ImageView getDietaryIcon() {
        return this.f80996a.f80719l;
    }

    private final ImageCard getImageCard() {
        return this.f80996a.q;
    }

    private final ImageCard getOutOfStockImageCard() {
        return this.f80996a.t;
    }

    private final ImageView getOverlayTagIcon() {
        return this.f80996a.u;
    }

    private final DlsTextView getPriceText() {
        return this.f80996a.v;
    }

    private final DlsStrikethroughTextView getStruckThroughPrice() {
        return this.f80996a.B;
    }

    private final ImageView getTagIcon() {
        return this.f80996a.D;
    }

    private final UnavailableItemButton getUnavailableItemButton() {
        return this.f80996a.G;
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
        if (dietaryClassification == DietaryClassification.NONE) {
            getDietaryIcon().setVisibility(8);
        } else {
            getDietaryIcon().setVisibility(0);
        }
    }

    private final void setDishRating(q menuItem) {
        Float f2 = menuItem.f81117f;
        String str = menuItem.f81118g;
        in.swiggy.dls.componentkit.menuitem.rating.e eVar = menuItem.f81120i;
        float fFloatValue = f2 != null ? f2.floatValue() : 0.0f;
        t0 t0Var = this.f80996a;
        if (fFloatValue == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            t0Var.w.setVisibility(4);
            t0Var.r.setVisibility(8);
            return;
        }
        if (eVar != null) {
            ConstraintLayout constraintLayout = t0Var.w;
            MenuItemRating menuItemRating = t0Var.r;
            constraintLayout.setVisibility(4);
            menuItemRating.setVisibility(0);
            menuItemRating.setDataModel(eVar);
            return;
        }
        t0Var.w.setVisibility(0);
        t0Var.r.setVisibility(8);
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
        t0Var.w.setBackground(gradientDrawable);
        t0Var.n.setText(String.valueOf(fFloatValue));
        DlsTextView dlsTextView = t0Var.o;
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
        t0 t0Var = this.f80996a;
        if (imageBadge == null) {
            t0Var.p.setVisibility(8);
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
        c0 c0Var = this.f80997c;
        if (c0Var == null || (dVar = c0Var.f81018c) == null) {
            return;
        }
        int i2 = (int) (f3 * getImageCard().getLayoutParams().width);
        int i3 = (int) (f4 * i2);
        AppCompatImageView appCompatImageView = t0Var.p;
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
        dVar.b.a(dVar.f45172a.b(i3, i2, imageBadge.f81102a), t0Var.p, new in.swiggy.android.dls.titleBar.delegate.f(this, 25));
    }

    private final void setMetaInfo(in.swiggy.dls.componentkit.menuitem.dishtagitem.d metaDescription) {
        t0 t0Var = this.f80996a;
        if (metaDescription == null) {
            t0Var.F.setVisibility(8);
        } else {
            t0Var.F.setVisibility(0);
            t0Var.F.setDataModel(metaDescription);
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
        t0 t0Var = this.f80996a;
        if (restDetails == null) {
            DlsTextView dlsTextView = t0Var.x;
            DlsTextView dlsTextView2 = t0Var.y;
            dlsTextView.setVisibility(8);
            t0Var.z.setVisibility(8);
            dlsTextView2.setVisibility(8);
            t0Var.f80720m.setVisibility(8);
            dlsTextView2.setOnClickListener(null);
            return;
        }
        in.swiggy.dls.componentkit.restaurantlist.datamodels.d0 d0Var = restDetails.f81054e;
        DlsTextView dlsTextView3 = t0Var.x;
        DlsTextView dlsTextView4 = t0Var.x;
        DlsIcon dlsIcon = t0Var.z;
        DlsTextView dlsTextView5 = t0Var.y;
        dlsTextView3.setVisibility(0);
        dlsTextView5.setVisibility(0);
        t0Var.f80720m.setVisibility(0);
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
        dlsTextView5.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(28, this, restDetails));
    }

    private final void setStruckThroughPrice(String price) {
        View view;
        q qVar;
        String str;
        q qVar2;
        c0 c0Var = this.f80997c;
        CharSequence charSequence = null;
        if (c0Var != null && c0Var.f81017a.f81122k == MenuItemOfferCategory.DEALRUSH && (str = c0Var.f81025j) != null && !StringsKt.T(str)) {
            c0 c0Var2 = this.f80997c;
            Spanned spanned = (c0Var2 == null || (qVar2 = c0Var2.f81017a) == null) ? null : qVar2.b;
            if (spanned != null && !StringsKt.T(spanned)) {
                charSequence = spanned;
            }
            if (charSequence == null) {
                charSequence = "";
            }
            setUpDealRushVariant(charSequence.toString());
            return;
        }
        t0 t0Var = this.f80996a;
        if (price == null || StringsKt.T(price)) {
            in.swiggy.dls.componentkit.databinding.j jVar = this.b;
            if (jVar != null) {
                jVar.Z(null);
            }
            in.swiggy.dls.componentkit.databinding.j jVar2 = this.b;
            if (jVar2 != null && (view = jVar2.f10142e) != null) {
                androidx.work.impl.utils.a.f(view, false);
            }
            androidx.work.impl.utils.a.f(t0Var.f80718k, false);
            getStruckThroughPrice().setVisibility(4);
            t0Var.C.setVisibility(4);
            t0Var.b.setVisibility(8);
            getPriceText().setVisibility(0);
            DlsTextView priceText = getPriceText();
            ViewGroup.LayoutParams layoutParams = priceText.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp);
            priceText.setLayoutParams(eVar);
            return;
        }
        in.swiggy.dls.componentkit.databinding.j jVar3 = this.b;
        if (jVar3 != null) {
            jVar3.Z(null);
        }
        getStruckThroughPrice().setText(price);
        getStruckThroughPrice().setVisibility(0);
        DlsTextView priceText2 = getPriceText();
        ViewGroup.LayoutParams layoutParams2 = priceText2.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
        ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp);
        priceText2.setLayoutParams(eVar2);
        t0Var.C.setVisibility(0);
        DlsTextView dlsTextView = t0Var.b;
        dlsTextView.setVisibility(0);
        DlsStrikethroughTextView dlsStrikethroughTextView = t0Var.C;
        c0 c0Var3 = this.f80997c;
        dlsStrikethroughTextView.setText(c0Var3 != null ? c0Var3.f81025j : null);
        c0 c0Var4 = this.f80997c;
        if (c0Var4 != null && (qVar = c0Var4.f81017a) != null) {
            charSequence = qVar.b;
        }
        in.swiggy.android.discovery.services.b0.r(dlsTextView, charSequence);
        getPriceText().setVisibility(8);
        getStruckThroughPrice().setVisibility(4);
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
        this.f80996a.E.setText(title);
    }

    private final void setUpDealRushVariant(String updatedPrice) {
        c0 c0Var = this.f80997c;
        if (c0Var == null) {
            return;
        }
        androidx.work.impl.utils.a.f(getPriceText(), false);
        t0 t0Var = this.f80996a;
        DlsTextView dlsTextView = t0Var.b;
        ViewStub viewStub = t0Var.f80718k;
        androidx.work.impl.utils.a.f(dlsTextView, false);
        androidx.work.impl.utils.a.f(getStruckThroughPrice(), false);
        String str = c0Var.f81025j;
        if (str == null) {
            str = "";
        }
        q qVar = c0Var.f81017a;
        String str2 = qVar.f81123l;
        String str3 = str2 == null ? "" : str2;
        String str4 = qVar.f81124m;
        DealRushOfferDataModel dealRushOfferDataModel = new DealRushOfferDataModel(str, updatedPrice, str3, false, str4 == null ? "" : str4);
        in.swiggy.dls.componentkit.databinding.j jVar = this.b;
        if (jVar == null) {
            viewStub.setOnInflateListener(new in.swiggy.android.clusterwidget.e(16, this, dealRushOfferDataModel));
        } else {
            jVar.Z(dealRushOfferDataModel);
        }
        androidx.work.impl.utils.a.q(viewStub, false);
    }

    @NotNull
    public final Haptic getHapticType() {
        return this.hapticType;
    }

    public final void l(String str) {
        q qVar;
        q qVar2;
        String str2;
        q qVar3;
        q qVar4;
        q qVar5;
        String str3;
        String str4;
        q qVar6;
        str.getClass();
        t0 t0Var = this.f80996a;
        DlsTextView dlsTextView = t0Var.v;
        DlsTextView dlsTextView2 = t0Var.v;
        dlsTextView.setVisibility(8);
        DlsStrikethroughTextView dlsStrikethroughTextView = t0Var.C;
        dlsStrikethroughTextView.setVisibility(8);
        DlsTextView dlsTextView3 = t0Var.b;
        dlsTextView3.setVisibility(8);
        in.swiggy.dls.componentkit.databinding.j jVar = this.b;
        CharSequence charSequence = null;
        if (jVar != null) {
            jVar.Z(null);
        }
        c0 c0Var = this.f80997c;
        if (c0Var != null && c0Var.f81017a.f81122k == MenuItemOfferCategory.DEALRUSH && (str4 = c0Var.f81025j) != null && !StringsKt.T(str4)) {
            if (StringsKt.T(str)) {
                c0 c0Var2 = this.f80997c;
                if (c0Var2 != null && (qVar6 = c0Var2.f81017a) != null) {
                    charSequence = qVar6.b;
                }
                str = String.valueOf(charSequence);
            }
            setUpDealRushVariant(str);
            return;
        }
        int length = str.length();
        c0 c0Var3 = this.f80997c;
        if (length > 0) {
            if (c0Var3 == null || (str3 = c0Var3.f81025j) == null || !(!StringsKt.T(str3))) {
                c0 c0Var4 = this.f80997c;
                if (c0Var4 != null && (qVar5 = c0Var4.f81017a) != null) {
                    charSequence = qVar5.b;
                }
            } else {
                c0 c0Var5 = this.f80997c;
                if (c0Var5 != null) {
                    charSequence = c0Var5.f81025j;
                }
            }
            if (charSequence != null && !StringsKt.T(charSequence)) {
                dlsStrikethroughTextView.setText(charSequence);
                dlsStrikethroughTextView.setVisibility(0);
                getStruckThroughPrice().setVisibility(4);
            }
            if (StringsKt.T(str)) {
                return;
            }
            in.swiggy.android.discovery.services.b0.r(dlsTextView3, str);
            dlsTextView3.setVisibility(0);
            return;
        }
        if (c0Var3 == null || (str2 = c0Var3.f81025j) == null || !(!StringsKt.T(str2))) {
            c0 c0Var6 = this.f80997c;
            Spanned spanned = (c0Var6 == null || (qVar2 = c0Var6.f81017a) == null) ? null : qVar2.b;
            if (spanned == null || StringsKt.T(spanned)) {
                return;
            }
            c0 c0Var7 = this.f80997c;
            if (c0Var7 != null && (qVar = c0Var7.f81017a) != null) {
                charSequence = qVar.b;
            }
            dlsTextView2.setText(charSequence);
            dlsTextView2.setVisibility(0);
            return;
        }
        c0 c0Var8 = this.f80997c;
        String str5 = c0Var8 != null ? c0Var8.f81025j : null;
        if (str5 != null && !StringsKt.T(str5)) {
            c0 c0Var9 = this.f80997c;
            dlsStrikethroughTextView.setText(c0Var9 != null ? c0Var9.f81025j : null);
            dlsStrikethroughTextView.setVisibility(0);
            getStruckThroughPrice().setVisibility(4);
        }
        c0 c0Var10 = this.f80997c;
        Spanned spanned2 = (c0Var10 == null || (qVar4 = c0Var10.f81017a) == null) ? null : qVar4.b;
        if (spanned2 == null || StringsKt.T(spanned2)) {
            return;
        }
        c0 c0Var11 = this.f80997c;
        if (c0Var11 != null && (qVar3 = c0Var11.f81017a) != null) {
            charSequence = qVar3.b;
        }
        in.swiggy.android.discovery.services.b0.r(dlsTextView3, charSequence);
        dlsTextView3.setVisibility(0);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        in.swiggy.android.dls.a aVar;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        c0 c0Var = this.f80997c;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = new AccessibilityNodeInfo.AccessibilityAction(16, (c0Var == null || (aVar = c0Var.f81023h) == null) ? null : aVar.b);
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.addAction(accessibilityAction);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDataModel(@NotNull c0 model) {
        in.swiggy.dls.componentkit.overlay.f fVar;
        in.swiggy.dls.componentkit.overlay.j hVar;
        in.swiggy.dls.componentkit.overlay.j hVar2;
        boolean zM;
        boolean zL;
        in.swiggy.dls.componentkit.overlay.j hVar3;
        Integer num;
        Integer num2;
        model.getClass();
        this.f80997c = model;
        String str = model.b;
        in.swiggy.android.widget.grid.meals.view.di.a aVar = model.f81028m;
        Map map = model.r;
        q qVar = model.f81017a;
        in.swiggy.android.dls.imageloading.d dVar = model.f81018c;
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
        c0 c0Var = this.f80997c;
        in.swiggy.dls.componentkit.overlay.f fVar2 = null;
        in.swiggy.dls.componentkit.overlay.v2.d dVar2 = null;
        if ((c0Var != null ? c0Var.s : null) != null && c0Var != null && (num2 = c0Var.s) != null) {
            dimensionPixelSize = num2.intValue();
        }
        layoutParams2.width = dimensionPixelSize;
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_small_image_card_height);
        c0 c0Var2 = this.f80997c;
        if ((c0Var2 != null ? c0Var2.t : null) != null && c0Var2 != null && (num = c0Var2.t) != null) {
            dimensionPixelSize2 = num.intValue();
        }
        layoutParams2.height = dimensionPixelSize2;
        imageCard.setLayoutParams(layoutParams2);
        com.payu.crashlogger.e.M(getImageCard(), str, dVar);
        if (function0 != null) {
            ImageCard imageCard2 = getImageCard();
            imageCard2.setOnClickListener(new m0(7, imageCard2, this, function0));
            imageCard2.setOnTouchListener(new l(this, 1));
        } else {
            androidx.work.impl.utils.a.i(getImageCard());
            getImageCard().setOnTouchListener(null);
        }
        getImageCard().setShouldGrayscale(Intrinsics.e(bool, Boolean.TRUE));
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
        setStruckThroughPrice(model.f81025j);
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar4 = model.f81022g;
        Integer num3 = model.f81021f;
        if (hVar4 instanceof a) {
            a aVar2 = (a) hVar4;
            int iIntValue = num3 != null ? num3.intValue() : 0;
            getAddItemButton().setVisibility(0);
            Function0 function1 = aVar2.f81007a;
            Function0 function2 = aVar2.b;
            Function0 function3 = aVar2.f81008c;
            in.swiggy.android.dls.addbutton.u uVar = in.swiggy.android.dls.addbutton.u.f43985c;
            ThemeType themeType = aVar2.f81010e;
            ItemEmphasis itemEmphasis = ItemEmphasis.LOW;
            c0 c0Var3 = this.f80997c;
            getAddItemButton().setDataModel(new in.swiggy.android.dls.addbutton.g(uVar, function1, function2, function3, "", iIntValue, null, itemEmphasis, null, null, themeType, c0Var3 != null ? c0Var3.y : null, c0Var3 != null ? c0Var3.z : null, c0Var3 != null ? c0Var3.A : null, null, null, null, 231232));
            getUnavailableItemButton().setVisibility(8);
        } else {
            if (!(hVar4 instanceof b)) {
                androidx.work.impl.model.p.j();
                return;
            }
            b bVar = (b) hVar4;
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
                hVar3 = new in.swiggy.dls.componentkit.overlay.i(Boolean.valueOf(z));
            } else {
                String str2 = cVar != null ? cVar.f81213c : null;
                if (str2 == null || StringsKt.T(str2)) {
                    hVar3 = new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(z), null, false);
                } else {
                    hVar3 = new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(z), cVar != null ? cVar.f81213c : null, false);
                }
            }
            in.swiggy.dls.componentkit.overlay.j jVar = hVar3;
            in.swiggy.android.dls.textview.q qVarD = in.swiggy.dls.componentkit.overlay.v2.c.d(cVar != null ? cVar.f81212a : null, jVar, z, false, cVar != null ? cVar.f81214d : null, false, 32);
            in.swiggy.android.dls.textview.q qVarB = in.swiggy.dls.componentkit.overlay.v2.c.b(cVar != null ? cVar.b : null, jVar);
            in.swiggy.android.dls.textview.q qVarE = in.swiggy.dls.componentkit.overlay.v2.c.e(cVar != null ? cVar.f81213c : null);
            Context context = getContext();
            context.getClass();
            in.swiggy.dls.componentkit.overlay.v2.a aVarA = in.swiggy.dls.componentkit.overlay.v2.c.a(context, cVar != null ? cVar.f81215e : null);
            if (z2) {
                cVar2 = bVar2;
            }
            in.swiggy.dls.componentkit.overlay.j jVar2 = cVar != null ? jVar : cVar2;
            Object[] objArr = cVar != null || z;
            ImageCard imageCard3 = getImageCard();
            if (objArr != false) {
                dVar2 = new in.swiggy.dls.componentkit.overlay.v2.d(qVarE, qVarD, qVarB, aVarA, jVar2, OverlayGradient.Regular, z, cVar != null, false, 768);
            }
            com.google.common.util.concurrent.c.g(imageCard3, dVar2);
        } else {
            if (cVar != null) {
                String str3 = cVar.f81213c;
                if (aVar instanceof in.swiggy.dls.componentkit.nuggets.imagechicletcard.b) {
                    hVar = new in.swiggy.dls.componentkit.overlay.i(Boolean.valueOf(z));
                } else {
                    if (StringsKt.T(str3)) {
                        hVar = new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(z), null, false);
                    } else {
                        hVar2 = new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(z), str3, false);
                    }
                    fVar = new in.swiggy.dls.componentkit.overlay.f(new in.swiggy.dls.componentkit.overlay.o(hVar2, cVar.f81212a, cVar.b, cVar.f81215e, cVar.f81214d, 32));
                }
                hVar2 = hVar;
                fVar = new in.swiggy.dls.componentkit.overlay.f(new in.swiggy.dls.componentkit.overlay.o(hVar2, cVar.f81212a, cVar.b, cVar.f81215e, cVar.f81214d, 32));
            } else {
                fVar = null;
            }
            Object[] objArr2 = fVar != null || z;
            if (aVar instanceof in.swiggy.dls.componentkit.nuggets.imagechicletcard.b) {
                cVar2 = bVar2;
            }
            if (objArr2 != false) {
                fVar2 = fVar == null ? new in.swiggy.dls.componentkit.overlay.f(new in.swiggy.dls.componentkit.overlay.k(cVar2)) : fVar;
            }
            if (fVar2 != null) {
                fVar2.f81475c = map;
            }
            com.google.android.play.core.splitinstall.o.v(getImageCard(), fVar2);
        }
        setDishRating(qVar);
        setMetaInfo(model.n);
        setRxInfo(model.o);
        setImageBadge(model.p);
        setButtonBottomMargin(model.x);
        in.swiggy.dls.componentkit.slot.b bVar3 = model.H;
        getBadgeSlotTopTitle().setVisibility(8);
        getBadgeSlotTopLeft().setVisibility(8);
        getBadgeSlotTopRight().setVisibility(8);
        getBadgeSlotBelowDishTitle().setVisibility(8);
        getBadgeSlotAboveDescription().setVisibility(8);
        if (bVar3 != null) {
            bVar3.l(getBadgeSlotTopTitle(), RecommendedMenuItemDataModel$BadgePosition.ABOVE_TITLE);
        }
        if (bVar3 != null) {
            bVar3.l(getBadgeSlotTopRight(), RecommendedMenuItemDataModel$BadgePosition.IMAGE_TOP_RIGHT);
        }
        if (bVar3 != null) {
            bVar3.l(getBadgeSlotTopLeft(), RecommendedMenuItemDataModel$BadgePosition.IMAGE_TOP_LEFT);
        }
        if (bVar3 != null) {
            bVar3.l(getBadgeSlotBelowDishTitle(), RecommendedMenuItemDataModel$BadgePosition.BELOW_DISH_TITLE);
        }
        if (bVar3 != null) {
            bVar3.l(getBadgeSlotAboveDescription(), RecommendedMenuItemDataModel$BadgePosition.ABOVE_DESCRIPTION);
        }
        c0 c0Var4 = this.f80997c;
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
        t0 t0Var = this.f80996a;
        boolean z3 = t0Var.p.getVisibility() == 0;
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
        c0Var4.B.invoke(new in.swiggy.dls.componentkit.menuitem.uistate.b(zM, z3, zL, t0Var.F.getVisibility() == 0));
    }

    public final void setHapticType(@NotNull Haptic haptic) {
        haptic.getClass();
        this.hapticType = haptic;
    }

    public final void setQuantity(int quantity) {
        this.f80996a.f80710c.B(quantity);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c0 m378getDataModel() {
        return this.f80997c;
    }
}
