package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.j0;
import com.google.firebase.messaging.Constants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.dls.componentkit.databinding.a1;
import in.swiggy.dls.componentkit.databinding.c2;
import in.swiggy.dls.componentkit.databinding.i1;
import in.swiggy.dls.componentkit.databinding.l1;
import in.swiggy.dls.componentkit.databinding.n1;
import in.swiggy.dls.componentkit.databinding.n2;
import in.swiggy.dls.componentkit.databinding.x0;
import in.swiggy.dls.componentkit.icon.DlsCkIcon;
import in.swiggy.dls.componentkit.icon.Icon;
import in.swiggy.dls.componentkit.overlay.Overlay;
import in.swiggy.dls.componentkit.overlay.OverlayGradient;
import in.swiggy.dls.componentkit.overlay.v2.OverlayV2;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001b\u0010\u000fJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b(\u0010'J\u0017\u0010+\u001a\u00020\r2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\r2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b-\u0010,J\u0017\u0010/\u001a\u00020\r2\u0006\u0010*\u001a\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\r2\u0006\u0010*\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00100J\u0019\u00104\u001a\u00020\r2\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\r2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\r2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\r2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020\r2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\r2\u0006\u0010F\u001a\u00020)H\u0002¢\u0006\u0004\bG\u0010,R\u001b\u0010M\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010J\u001a\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010UR\u0014\u0010\\\u001a\u00020Y8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0014\u0010b\u001a\u00020S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\ba\u0010UR\u0014\u0010d\u001a\u00020S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010UR\u0014\u0010f\u001a\u00020S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\be\u0010UR\u0014\u0010h\u001a\u00020S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bg\u0010UR\u0014\u0010l\u001a\u00020i8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010kR\u0014\u0010p\u001a\u00020m8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bn\u0010oR\u0014\u0010r\u001a\u00020i8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bq\u0010kR\u0014\u0010v\u001a\u00020s8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bt\u0010uR\u0014\u0010z\u001a\u00020w8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bx\u0010yR\u0014\u0010|\u001a\u00020i8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b{\u0010kR\u0014\u0010~\u001a\u00020S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b}\u0010UR\u0015\u0010\u0080\u0001\u001a\u00020S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010UR\u0016\u0010\u0082\u0001\u001a\u00020S8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010UR\u0016\u0010\u0084\u0001\u001a\u00020m8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010oR\u0018\u0010\u0088\u0001\u001a\u00030\u0085\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0016\u0010\u008a\u0001\u001a\u00020i8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010k¨\u0006\u008b\u0001"}, d2 = {"Lin/swiggy/dls/componentkit/restaurantlist/datamodels/RestaurantListItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/restaurantlist/datamodels/m;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/restaurantlist/datamodels/m;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/restaurantlist/datamodels/m;)V", "", "favorite", "setFavorite", "(Z)V", "Lin/swiggy/dls/componentkit/restaurantlist/datamodels/RestoNetworkState;", "state", "setRestoLoadingState", "(Lin/swiggy/dls/componentkit/restaurantlist/datamodels/RestoNetworkState;)V", "isPopupShowing", "setCrossIcon", "dataModel", "setExtraActions", "", "getXOffsetForTooltip", "()I", "getYOffsetForTooltip", "", "alpha", "setOuterItemsAlpha", "(F)V", "Lin/swiggy/dls/componentkit/restaurantlist/datamodels/c0;", "moreOutletsInfo", "setMoreOutletsData", "(Lin/swiggy/dls/componentkit/restaurantlist/datamodels/c0;)V", "setMoreOutletView", "Lin/swiggy/dls/componentkit/restaurantlist/datamodels/k;", "freeDelComm", "setFreeDeliveryView", "(Lin/swiggy/dls/componentkit/restaurantlist/datamodels/k;)V", "setFreeDeliveryViewToing", "Lin/swiggy/dls/componentkit/restaurantlist/datamodels/j;", "setFreeDeliveryCommsView", "(Lin/swiggy/dls/componentkit/restaurantlist/datamodels/j;)V", "setFreeDeliveryCommsViewToing", "Lin/swiggy/dls/componentkit/restaurantlist/datamodels/d;", "itemLogo", "setItemLogo", "(Lin/swiggy/dls/componentkit/restaurantlist/datamodels/d;)V", "Lin/swiggy/dls/componentkit/restaurantlist/datamodels/e0;", "value", "setSubtext1", "(Lin/swiggy/dls/componentkit/restaurantlist/datamodels/e0;)V", "Lin/swiggy/android/dls/imageloading/e;", "imageData", "setBadgeIcon", "(Lin/swiggy/android/dls/imageloading/e;)V", "Lin/swiggy/dls/componentkit/restaurantlist/datamodels/b0;", "restaurantState", "setInactiveOrDisabledState", "(Lin/swiggy/dls/componentkit/restaurantlist/datamodels/b0;)V", "", Constants.ScionAnalytics.PARAM_LABEL, "setAccessibilityLabel", "(Ljava/lang/String;)V", "oneLabel", "setBlackView", "Lin/swiggy/dls/componentkit/databinding/x0;", "q", "Lkotlin/Lazy;", "getTooltipBinding", "()Lin/swiggy/dls/componentkit/databinding/x0;", "tooltipBinding", "Landroid/widget/PopupWindow;", "r", "getTooltipPopup", "()Landroid/widget/PopupWindow;", "tooltipPopup", "Lin/swiggy/android/dls/textview/DlsTextView;", "getDescription1TextView", "()Lin/swiggy/android/dls/textview/DlsTextView;", "description1TextView", "getDescription2Text1TextView", "description2Text1TextView", "Landroid/widget/ImageView;", "getBadgeIcon", "()Landroid/widget/ImageView;", "badgeIcon", "Lin/swiggy/android/dls/imagecard/ImageCard;", "getImageCard", "()Lin/swiggy/android/dls/imagecard/ImageCard;", "imageCard", "getSubtextSeparator", "subtextSeparator", "getSubtext1TextView", "subtext1TextView", "getSubtext2TextView", "subtext2TextView", "getSubtextSlaTextView", "subtextSlaTextView", "Landroidx/appcompat/widget/AppCompatImageView;", "getFavImage", "()Landroidx/appcompat/widget/AppCompatImageView;", "favImage", "Landroid/view/View;", "getFavIconOverlay", "()Landroid/view/View;", "favIconOverlay", "getStoreLogo", "storeLogo", "Landroid/widget/FrameLayout;", "getBrandHeaderContainer", "()Landroid/widget/FrameLayout;", "brandHeaderContainer", "Lin/swiggy/dls/componentkit/slot/BadgeSlotView;", "getBadgeSlotAboveTitle", "()Lin/swiggy/dls/componentkit/slot/BadgeSlotView;", "badgeSlotAboveTitle", "getItemLogoImageView", "itemLogoImageView", "getItemLogoDescription", "itemLogoDescription", "getDescription2Separator", "description2Separator", "getDescription2Text2TextView", "description2Text2TextView", "getFavOverlay", "favOverlay", "Lin/swiggy/dls/componentkit/rating/RestaurantRatingComponent;", "getListItemRatingLayout", "()Lin/swiggy/dls/componentkit/rating/RestaurantRatingComponent;", "listItemRatingLayout", "getAdIcon", "adIcon", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"PrivateResource"})
public final class RestaurantListItem extends ConstraintLayout {
    public static final /* synthetic */ int t = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c2 f81838a;
    public m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LottieAnimationView f81839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.dls.componentkit.util.b f81840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f81841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.dls.componentkit.databinding.s f81842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.dls.componentkit.databinding.u f81843g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i1 f81844h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n2 f81845i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n1 f81846j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public l1 f81847k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f81848l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ObjectAnimator f81849m;
    public in.swiggy.dls.componentkit.databinding.o n;
    public String o;
    public final int[] p;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy tooltipBinding;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy tooltipPopup;
    public a1 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestaurantListItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, RestaurantListItem$binding$1.b);
        aVarO.getClass();
        c2 c2Var = (c2) aVarO;
        this.f81838a = c2Var;
        this.f81848l = true;
        this.p = new int[2];
        this.tooltipBinding = LazyKt.lazy(new o(context, 0));
        this.tooltipPopup = LazyKt.lazy(new p(this, 0));
        c2Var.f80390a.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, in.swiggy.android.dls.e.scale_down_on_press));
        getFavImage().setElevation(getImageCard().getElevation() + getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xx_small));
        getAdIcon().setElevation(getImageCard().getElevation() + getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xx_small));
        getFavOverlay().setElevation(getImageCard().getElevation() + getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xxx_small));
    }

    public static boolean C(LinkedHashMap linkedHashMap) {
        XPKeys xPKeys = XPKeys.POCKET_HERO_3_XP;
        if (linkedHashMap.containsKey(xPKeys)) {
            String str = (String) linkedHashMap.get(xPKeys);
            if (str != null ? Intrinsics.e(StringsKt.q0(str), Boolean.TRUE) : false) {
                return true;
            }
        }
        return false;
    }

    private final AppCompatImageView getAdIcon() {
        return this.f81838a.b;
    }

    private final ImageView getBadgeIcon() {
        return this.f81838a.f80401m;
    }

    private final BadgeSlotView getBadgeSlotAboveTitle() {
        return this.f81838a.n;
    }

    private final FrameLayout getBrandHeaderContainer() {
        return this.f81838a.o;
    }

    private final DlsTextView getDescription1TextView() {
        return this.f81838a.s;
    }

    private final DlsTextView getDescription2Separator() {
        return this.f81838a.r;
    }

    private final DlsTextView getDescription2Text1TextView() {
        return this.f81838a.p;
    }

    private final DlsTextView getDescription2Text2TextView() {
        return this.f81838a.q;
    }

    private final View getFavIconOverlay() {
        return this.f81838a.v;
    }

    private final AppCompatImageView getFavImage() {
        return this.f81838a.w.f30562c;
    }

    private final View getFavOverlay() {
        return this.f81838a.v;
    }

    private final ImageCard getImageCard() {
        return this.f81838a.y;
    }

    private final DlsTextView getItemLogoDescription() {
        return this.f81838a.C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppCompatImageView getItemLogoImageView() {
        return this.f81838a.B;
    }

    private final RestaurantRatingComponent getListItemRatingLayout() {
        return this.f81838a.F;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppCompatImageView getStoreLogo() {
        return this.f81838a.H;
    }

    private final DlsTextView getSubtext1TextView() {
        return this.f81838a.I;
    }

    private final DlsTextView getSubtext2TextView() {
        return this.f81838a.J;
    }

    private final DlsTextView getSubtextSeparator() {
        return this.f81838a.K;
    }

    private final DlsTextView getSubtextSlaTextView() {
        return this.f81838a.G;
    }

    private final x0 getTooltipBinding() {
        Object f87262a = this.tooltipBinding.getF87262a();
        f87262a.getClass();
        return (x0) f87262a;
    }

    private final PopupWindow getTooltipPopup() {
        return (PopupWindow) this.tooltipPopup.getF87262a();
    }

    private final int getXOffsetForTooltip() {
        return this.p[0] - getTooltipBinding().f10142e.getMeasuredWidth();
    }

    private final int getYOffsetForTooltip() {
        return ((this.f81838a.O.getHeight() / 2) + this.p[1]) - (getTooltipBinding().f10142e.getMeasuredHeight() / 2);
    }

    public static void l(RestaurantListItem restaurantListItem, j jVar, View view) {
        int i2 = in.swiggy.dls.componentkit.databinding.u.z;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        restaurantListItem.f81843g = (in.swiggy.dls.componentkit.databinding.u) androidx.databinding.z.e(in.swiggy.dls.componentkit.i.dls_ck_free_delivery_toing, view, null);
        restaurantListItem.setFreeDeliveryCommsViewToing(jVar);
    }

    public static void m(RestaurantListItem restaurantListItem, j jVar, View view) {
        int i2 = in.swiggy.dls.componentkit.databinding.s.z;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        restaurantListItem.f81842f = (in.swiggy.dls.componentkit.databinding.s) androidx.databinding.z.e(in.swiggy.dls.componentkit.i.dls_ck_free_delivery, view, null);
        restaurantListItem.setFreeDeliveryCommsView(jVar);
    }

    public static void n(RestaurantListItem restaurantListItem, k kVar, View view) {
        int i2 = in.swiggy.dls.componentkit.databinding.s.z;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        restaurantListItem.f81842f = (in.swiggy.dls.componentkit.databinding.s) androidx.databinding.z.e(in.swiggy.dls.componentkit.i.dls_ck_free_delivery, view, null);
        restaurantListItem.setFreeDeliveryView(kVar);
    }

    public static Unit o(RestaurantListItem restaurantListItem) {
        restaurantListItem.getFavOverlay().setClickable(false);
        LottieAnimationView lottieAnimationView = restaurantListItem.f81839c;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        restaurantListItem.getFavImage().setVisibility(0);
        restaurantListItem.E(restaurantListItem.f81841e);
        return Unit.f87273a;
    }

    public static void p(RestaurantListItem restaurantListItem) {
        Function0 function0;
        boolean z = !restaurantListItem.f81841e;
        m mVar = restaurantListItem.b;
        if (mVar != null && mVar.q) {
            in.swiggy.android.widget.grid.meals.view.di.a.C(restaurantListItem.getFavImage(), Haptic.Weak);
            restaurantListItem.E(z);
            m mVar2 = restaurantListItem.b;
            if (mVar2 == null || (function0 = mVar2.p.b) == null) {
                return;
            }
            function0.invoke();
            return;
        }
        in.swiggy.dls.componentkit.util.b bVar = restaurantListItem.f81840d;
        if (bVar == null) {
            View viewInflate = restaurantListItem.f81838a.x.inflate();
            viewInflate.getClass();
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewInflate;
            bVar = new in.swiggy.dls.componentkit.util.b(lottieAnimationView);
            restaurantListItem.f81839c = lottieAnimationView;
            restaurantListItem.f81840d = bVar;
        }
        in.swiggy.dls.componentkit.util.b bVar2 = bVar;
        bVar2.f82233a.setVisibility(0);
        float elevation = restaurantListItem.getImageCard().getElevation();
        m mVar3 = restaurantListItem.b;
        bVar2.c(z, elevation, mVar3 != null ? mVar3.p : null, new p(restaurantListItem, 1), new p(restaurantListItem, 2));
    }

    public static PopupWindow q(RestaurantListItem restaurantListItem) {
        PopupWindow popupWindow = new PopupWindow(restaurantListItem.getTooltipBinding().f10142e, -2, -2);
        popupWindow.setFocusable(true);
        popupWindow.setAnimationStyle(in.swiggy.dls.componentkit.m.DlsCkFadeInFadeOutAnimation);
        popupWindow.setOnDismissListener(new in.swiggy.android.commonsui.ui.view.quickfilter.b(restaurantListItem, 5));
        return popupWindow;
    }

    public static void r(RestaurantListItem restaurantListItem, k kVar, View view) {
        int i2 = in.swiggy.dls.componentkit.databinding.u.z;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        restaurantListItem.f81843g = (in.swiggy.dls.componentkit.databinding.u) androidx.databinding.z.e(in.swiggy.dls.componentkit.i.dls_ck_free_delivery_toing, view, null);
        restaurantListItem.setFreeDeliveryViewToing(kVar);
    }

    public static Unit s(RestaurantListItem restaurantListItem, RestaurantItemExtras restaurantItemExtras) {
        restaurantListItem.getSubtext2TextView().setVisibility(8);
        restaurantListItem.f81838a.R.setVisibility(8);
        restaurantItemExtras.f81837d.invoke();
        return Unit.f87273a;
    }

    private final void setAccessibilityLabel(String label) {
        setContentDescription(label);
    }

    private final void setBadgeIcon(in.swiggy.android.dls.imageloading.e imageData) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_restaurant_list_item_badge_icon_size);
        imageData.f45174c.a(imageData.b.b(dimensionPixelSize, dimensionPixelSize, imageData.f45173a), this.f81838a.f80401m, new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(this, 15));
    }

    private final void setBlackView(k oneLabel) {
        DlsTextView dlsTextView;
        n2 n2Var = this.f81845i;
        if (n2Var == null || (dlsTextView = n2Var.x) == null) {
            return;
        }
        dlsTextView.setText(oneLabel.f81883a);
    }

    private final void setExtraActions(m dataModel) {
        h hVar = dataModel.r;
        boolean z = dataModel.A;
        int i2 = 1;
        c2 c2Var = this.f81838a;
        if (hVar == null) {
            if (z) {
                getFavImage().setVisibility(0);
                c2Var.f80400l.setVisibility(0);
                return;
            }
            getFavImage().setVisibility(8);
            View view = c2Var.v;
            FrameLayout frameLayout = c2Var.f80400l;
            view.setVisibility(8);
            frameLayout.setVisibility(8);
            frameLayout.setVisibility(8);
            return;
        }
        DlsCkIcon dlsCkIcon = c2Var.O;
        DlsCkIcon dlsCkIcon2 = c2Var.O;
        ViewGroup.LayoutParams layoutParams = dlsCkIcon.getLayoutParams();
        layoutParams.width = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp);
        layoutParams.height = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp);
        dlsCkIcon2.setLayoutParams(layoutParams);
        FrameLayout frameLayout2 = c2Var.f80400l;
        if (z) {
            frameLayout2.setVisibility(0);
        } else {
            frameLayout2.setVisibility(8);
        }
        dlsCkIcon2.setVisibility(0);
        Boolean bool = hVar.f81875a;
        in.swiggy.android.dls.a aVar = hVar.b;
        if (bool.equals(Boolean.TRUE)) {
            getFavImage().setVisibility(0);
        } else {
            getFavImage().setVisibility(8);
            c2Var.v.setVisibility(8);
        }
        String string = aVar.f43904a;
        if (string == null) {
            string = getContext().getString(in.swiggy.dls.componentkit.l.dls_ck_restaurant_options);
            string.getClass();
        }
        dlsCkIcon2.setContentDescription(string);
        String string2 = aVar.b;
        if (string2 == null) {
            string2 = getContext().getString(in.swiggy.dls.componentkit.l.dls_ck_open_restaurant_options);
            string2.getClass();
        }
        String str = string2;
        String string3 = aVar.f43904a;
        if (string3 == null) {
            string3 = getContext().getString(in.swiggy.dls.componentkit.l.dls_ck_restaurant_options);
            string3.getClass();
        }
        in.swiggy.android.discovery.b.O(dlsCkIcon2, str, null, null, string3, null, 94);
        q qVar = new q(hVar, i2);
        c2Var.P.setOnClickListener(qVar);
        dlsCkIcon2.setOnClickListener(qVar);
    }

    private final void setFreeDeliveryCommsView(j freeDelComm) {
        if (this.f81842f == null) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small);
        in.swiggy.dls.componentkit.databinding.s sVar = this.f81842f;
        sVar.getClass();
        DlsTextView dlsTextView = sVar.w;
        sVar.y.setVisibility(0);
        dlsTextView.setText(freeDelComm.f81882a);
        DlsTextView dlsTextView2 = sVar.x;
        dlsTextView2.getClass();
        dlsTextView2.setVisibility(8);
        dlsTextView.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
    }

    private final void setFreeDeliveryCommsViewToing(j freeDelComm) {
        in.swiggy.dls.componentkit.databinding.u uVar = this.f81843g;
        if (uVar == null) {
            return;
        }
        uVar.y.setVisibility(0);
        uVar.x.setText(freeDelComm.f81882a);
    }

    private final void setFreeDeliveryView(k freeDelComm) {
        if (this.f81842f == null) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_4_5dp);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_neg_2dp);
        in.swiggy.dls.componentkit.databinding.s sVar = this.f81842f;
        sVar.getClass();
        DlsTextView dlsTextView = sVar.w;
        dlsTextView.setText(freeDelComm.f81883a);
        DlsTextView dlsTextView2 = sVar.x;
        dlsTextView2.getClass();
        dlsTextView2.setVisibility(0);
        dlsTextView2.setText(freeDelComm.f81884c);
        dlsTextView2.setAllCaps(false);
        sVar.y.setVisibility(0);
        if (dlsTextView != null) {
            dlsTextView.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize2);
        }
    }

    private final void setFreeDeliveryViewToing(k freeDelComm) {
        in.swiggy.dls.componentkit.databinding.u uVar = this.f81843g;
        if (uVar == null) {
            return;
        }
        uVar.getClass();
        uVar.x.setText(freeDelComm.f81883a);
        uVar.y.setVisibility(0);
    }

    private final void setInactiveOrDisabledState(b0 restaurantState) {
        String str;
        boolean z = restaurantState instanceof a0;
        if (z) {
            str = ((a0) restaurantState).f81851a.f81899c;
        } else {
            str = restaurantState instanceof z ? ((z) restaurantState).f81922a : null;
        }
        boolean z2 = ((!z && !(restaurantState instanceof z)) || str == null || StringsKt.T(str)) ? false : true;
        c2 c2Var = this.f81838a;
        ConstraintLayout constraintLayout = c2Var.A;
        DlsTextView dlsTextView = c2Var.z;
        constraintLayout.setVisibility(z2 ? 0 : 8);
        if (restaurantState instanceof z) {
            dlsTextView.setTextColor(TextColor.COLOR_NEGATIVE);
        } else {
            dlsTextView.setTextColor(TextColor.TEXT_COLOR_MED_EMPHASIS);
        }
        dlsTextView.setText(str);
    }

    private final void setItemLogo(d itemLogo) {
        if (itemLogo == null) {
            getItemLogoImageView().setVisibility(8);
            getItemLogoDescription().setVisibility(8);
            return;
        }
        getItemLogoImageView().setVisibility(0);
        getItemLogoDescription().setVisibility(0);
        getItemLogoDescription().setText(itemLogo.f81858f);
        in.swiggy.android.widget.rxcards.viewmodels.k kVar = itemLogo.f81857e;
        Context context = getContext();
        context.getClass();
        in.swiggy.android.dls.imageloading.e eVarA = kVar.a(kotlin.jvm.internal.m.s0(context));
        String str = eVarA.f45173a;
        eVarA.f45174c.a(eVarA.b.b(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_restaurant_list_logo_height), 0, str), getItemLogoImageView(), new in.swiggy.android.dls.titleBar.delegate.f(this, 26));
    }

    private final void setMoreOutletView(c0 moreOutletsInfo) {
        a1 a1Var;
        View view;
        DlsTextView dlsTextView;
        if (moreOutletsInfo == null || (a1Var = this.s) == null) {
            return;
        }
        View view2 = a1Var.f10142e;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        a1 a1Var2 = this.s;
        if (a1Var2 != null && (dlsTextView = a1Var2.y) != null) {
            dlsTextView.setText(moreOutletsInfo.f81855a);
        }
        a1 a1Var3 = this.s;
        if (a1Var3 == null || (view = a1Var3.f10142e) == null) {
            return;
        }
        view.setOnClickListener(new in.swiggy.dls.componentkit.menuitem.d0(4, this, moreOutletsInfo));
    }

    private final void setMoreOutletsData(c0 moreOutletsInfo) {
        c2 c2Var = this.f81838a;
        if (moreOutletsInfo == null) {
            c2Var.D.setVisibility(8);
            return;
        }
        LinearLayout linearLayout = c2Var.D;
        ViewStub viewStub = c2Var.f80393e;
        linearLayout.setVisibility(0);
        setMoreOutletView(moreOutletsInfo);
        viewStub.setOnInflateListener(new in.swiggy.android.clusterwidget.e(18, this, moreOutletsInfo));
        viewStub.setVisibility(0);
    }

    private final void setOuterItemsAlpha(float alpha) {
        c2 c2Var = this.f81838a;
        c2Var.y.setAlpha(alpha);
        c2Var.v.setAlpha(alpha);
        getFavImage().setAlpha(alpha);
        LottieAnimationView lottieAnimationView = this.f81839c;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAlpha(alpha);
        }
        c2Var.t.setAlpha(alpha);
        c2Var.A.setAlpha(alpha);
        c2Var.E.setAlpha(alpha);
    }

    private final void setSubtext1(e0 value) {
        c2 c2Var = this.f81838a;
        c2Var.I.setVisibility(0);
        RatingAssetBracket ratingAssetBracket = value.f81864d;
        RatingAssetBracket ratingAssetBracket2 = RatingAssetBracket.EXPERIMENT_OFF;
        DlsTextView dlsTextView = c2Var.I;
        if (ratingAssetBracket == ratingAssetBracket2) {
            dlsTextView.setText(value.f81862a);
        } else {
            dlsTextView.setText(value.f81866f);
        }
        dlsTextView.setTextColor(value.b);
    }

    public static void t(RestaurantListItem restaurantListItem, c0 c0Var, View view) {
        int i2 = a1.z;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        restaurantListItem.s = (a1) androidx.databinding.z.e(in.swiggy.dls.componentkit.i.dls_ck_more_outlets, view, null);
        restaurantListItem.setMoreOutletView(c0Var);
    }

    public static void u(RestaurantListItem restaurantListItem, k kVar, View view) {
        int i2 = n2.y;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        restaurantListItem.f81845i = (n2) androidx.databinding.z.e(in.swiggy.dls.componentkit.i.dls_ck_swiggy_black_layout, view, null);
        restaurantListItem.setBlackView(kVar);
    }

    public static void v(RestaurantListItem restaurantListItem) {
        restaurantListItem.getTooltipPopup().dismiss();
        restaurantListItem.A();
    }

    public static Unit w(RestaurantListItem restaurantListItem) {
        h hVar;
        restaurantListItem.getFavImage().setVisibility(4);
        restaurantListItem.getFavOverlay().setClickable(true);
        restaurantListItem.getFavOverlay().setOnClickListener(null);
        m mVar = restaurantListItem.b;
        if (mVar != null && (hVar = mVar.r) != null) {
            hVar.f81877d.invoke();
        }
        return Unit.f87273a;
    }

    public static Unit x(RestaurantListItem restaurantListItem, RestaurantItemExtras restaurantItemExtras) {
        restaurantListItem.getSubtextSlaTextView().setVisibility(8);
        restaurantListItem.f81838a.S.setVisibility(8);
        restaurantItemExtras.f81837d.invoke();
        return Unit.f87273a;
    }

    public final void A() {
        this.f81838a.N.setVisibility(8);
        ObjectAnimator objectAnimator = this.f81849m;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.f81849m = null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    public final void B(m mVar, boolean z) {
        m mVar2;
        boolean z2;
        int i2;
        RestaurantRatingComponent listItemRatingLayout = getListItemRatingLayout();
        e0 e0Var = mVar.f81888d;
        RatingAssetBracket ratingAssetBracket = e0Var.f81863c;
        RatingAssetBracket ratingAssetBracket2 = e0Var.f81864d;
        String str = e0Var.f81862a;
        LinkedHashMap linkedHashMap = mVar.w;
        XPKeys xPKeys = XPKeys.SLA_FONT_MIGRATION_ENABLED;
        if (linkedHashMap.containsKey(xPKeys)) {
            String str2 = (String) linkedHashMap.get(xPKeys);
            if (str2 != null ? Boolean.TRUE.equals(StringsKt.q0(str2)) : false) {
                i2 = in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp;
            } else {
                mVar2 = this.b;
                if (mVar2 == null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    i2 = in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp;
                } else {
                    i2 = in.swiggy.dls.componentkit.e.dls_ck_dimen_20dp;
                }
            }
        } else {
            mVar2 = this.b;
            if (mVar2 == null && mVar2.u) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                i2 = in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp;
            } else {
                i2 = in.swiggy.dls.componentkit.e.dls_ck_dimen_20dp;
            }
        }
        listItemRatingLayout.setDataModel(new in.swiggy.dls.componentkit.rating.b(ratingAssetBracket, ratingAssetBracket2, e0Var.f81865e, str, i2));
        if (z) {
            getListItemRatingLayout().setVisibility(8);
            return;
        }
        getListItemRatingLayout().setVisibility(0);
        getSubtext1TextView().setVisibility(0);
        if (x.b[e0Var.f81864d.ordinal()] == 1) {
            ViewGroup.LayoutParams layoutParams = getListItemRatingLayout().getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd((int) getResources().getDimension(in.swiggy.android.dls.h.spacing_xx_small));
                getListItemRatingLayout().setLayoutParams(marginLayoutParams);
            }
        }
    }

    public final void D(final String str, final RestaurantItemExtras restaurantItemExtras, final Function0 function0) {
        final DLSLottieAnimationView dLSLottieAnimationView;
        in.swiggy.dls.componentkit.databinding.o oVar = this.n;
        if (oVar == null || (dLSLottieAnimationView = oVar.w) == null) {
            return;
        }
        final String str2 = restaurantItemExtras.b;
        com.airbnb.lottie.d0 d0VarK = com.airbnb.lottie.n.k(dLSLottieAnimationView.getContext(), str2);
        d0VarK.b(new com.airbnb.lottie.z() { // from class: in.swiggy.dls.componentkit.restaurantlist.datamodels.t
            @Override // com.airbnb.lottie.z
            public final void onResult(Object obj) {
                com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
                int i2 = RestaurantListItem.t;
                String str3 = str2;
                String str4 = str;
                String strM = defpackage.w.m(str3, CLConstants.SALT_DELIMETER, str4);
                RestaurantListItem restaurantListItem = this.f81908a;
                restaurantListItem.o = strM;
                String str5 = restaurantItemExtras.f81836c;
                if (str5 == null) {
                    str5 = "duration";
                }
                String str6 = str5.length() != 0 ? str5 : "duration";
                DLSLottieAnimationView dLSLottieAnimationView2 = dLSLottieAnimationView;
                j0 j0Var = new j0(dLSLottieAnimationView2);
                j0Var.a(str6, str4);
                dLSLottieAnimationView2.setComposition(jVar);
                Context applicationContext = dLSLottieAnimationView2.getContext().getApplicationContext();
                applicationContext.getClass();
                in.swiggy.android.dls.utils.a aVar = new in.swiggy.android.dls.utils.a(applicationContext);
                dLSLottieAnimationView2.setTextDelegate(j0Var);
                dLSLottieAnimationView2.setFontAssetDelegate(aVar);
                dLSLottieAnimationView2.setRepeatCount(0);
                dLSLottieAnimationView2.j();
                dLSLottieAnimationView2.setVisibility(0);
                restaurantListItem.f81838a.f80398j.setVisibility(0);
                function0.invoke();
            }
        });
        d0VarK.a(new com.swiggy.android.dw.renderer.view.ui.view.d(this, 6));
    }

    public final void E(boolean z) {
        String string;
        String string2;
        String string3;
        String str;
        getFavImage().setImageResource(z ? in.swiggy.dls.componentkit.f.dls_ck_fav_heart_filled : in.swiggy.dls.componentkit.f.dls_ck_fav_heart_unfilled);
        m mVar = this.b;
        if (mVar == null || (str = mVar.f81886a) == null || (string = str.toString()) == null) {
            string = "";
        }
        if (string.length() > 0) {
            string2 = getResources().getString(z ? in.swiggy.dls.componentkit.l.dls_ck_added_as_favourite_description_with_name : in.swiggy.dls.componentkit.l.dls_ck_favorite_button_description_with_name, string);
        } else {
            string2 = getResources().getString(z ? in.swiggy.dls.componentkit.l.dls_ck_added_as_favourite_description : in.swiggy.dls.componentkit.l.dls_ck_favorite_button_description);
        }
        string2.getClass();
        if (string.length() > 0) {
            string3 = getResources().getString(z ? in.swiggy.dls.componentkit.l.dls_ck_remove_from_favorites_action_with_name : in.swiggy.dls.componentkit.l.dls_ck_add_as_favourite_action_with_name, string);
        } else {
            string3 = getResources().getString(z ? in.swiggy.dls.componentkit.l.dls_ck_remove_from_favorites_action : in.swiggy.dls.componentkit.l.dls_ck_add_as_favourite_action);
        }
        String str2 = string3;
        str2.getClass();
        m mVar2 = this.b;
        if (mVar2 != null) {
            in.swiggy.android.dls.c cVar = mVar2.p;
            AppCompatImageView favImage = getFavImage();
            favImage.getClass();
            Function0 function0 = cVar.f44037c;
            in.swiggy.android.dls.a aVar = function0 != null ? (in.swiggy.android.dls.a) function0.invoke() : null;
            if (aVar != null) {
                favImage.setContentDescription(aVar.f43904a);
                in.swiggy.android.discovery.b.O(favImage, aVar.b, null, null, null, null, 126);
            } else {
                favImage.setContentDescription(string2);
                in.swiggy.android.discovery.b.O(favImage, str2, null, null, null, null, 126);
            }
        }
    }

    public final void F(final String str, final RestaurantItemExtras restaurantItemExtras, final Function0 function0) {
        boolean z = restaurantItemExtras.f81835a;
        String str2 = restaurantItemExtras.b;
        c2 c2Var = this.f81838a;
        if (!z || str2 == null || str2.length() == 0) {
            c2Var.f80398j.setVisibility(8);
            this.o = null;
            return;
        }
        LinearLayout linearLayout = c2Var.f80398j;
        ViewStub viewStub = c2Var.f80399k;
        linearLayout.setVisibility(0);
        in.swiggy.dls.componentkit.databinding.o oVar = this.n;
        if (oVar == null) {
            viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: in.swiggy.dls.componentkit.restaurantlist.datamodels.s
                @Override // android.view.ViewStub.OnInflateListener
                public final void onInflate(ViewStub viewStub2, View view) {
                    int i2 = RestaurantListItem.t;
                    int i3 = in.swiggy.dls.componentkit.databinding.o.x;
                    DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                    in.swiggy.dls.componentkit.databinding.o oVar2 = (in.swiggy.dls.componentkit.databinding.o) androidx.databinding.z.e(in.swiggy.dls.componentkit.i.dls_ck_express_lottie, view, null);
                    RestaurantListItem restaurantListItem = this.f81905a;
                    restaurantListItem.n = oVar2;
                    restaurantListItem.D(str, restaurantItemExtras, function0);
                }
            });
            viewStub.setVisibility(0);
            return;
        }
        DLSLottieAnimationView dLSLottieAnimationView = oVar.w;
        String strM = defpackage.w.m(str2, CLConstants.SALT_DELIMETER, str);
        if (dLSLottieAnimationView != null && dLSLottieAnimationView.getVisibility() == 0 && Intrinsics.e(this.o, strM)) {
            function0.invoke();
        } else {
            D(str, restaurantItemExtras, function0);
        }
    }

    public final void G(k kVar, boolean z) {
        i1 i1Var = this.f81844h;
        if (i1Var == null) {
            return;
        }
        i1Var.getClass();
        DlsTextView dlsTextView = i1Var.y;
        DlsTextView dlsTextView2 = i1Var.x;
        i1Var.z.setImageResource(in.swiggy.dls.componentkit.f.dls_ck_now_on_one);
        String str = kVar.f81883a;
        String str2 = kVar.b;
        dlsTextView.setText(str);
        dlsTextView2.getClass();
        dlsTextView2.setVisibility(str2 == null || str2.length() == 0 ? 8 : 0);
        dlsTextView2.setText(str2);
        if (z) {
            dlsTextView.setTextStyle(TextStyle.DISCOUNT_HEADER2);
            dlsTextView2.setTextStyle(TextStyle.DISCOUNT_SUBHEADER1);
        } else {
            dlsTextView.setTextStyle(TextStyle.DISCOUNT_HEADER3);
            dlsTextView2.setTextStyle(TextStyle.DISCOUNT_SUBHEADER2);
        }
    }

    public final void H(k kVar, boolean z) {
        l1 l1Var = this.f81847k;
        if (l1Var == null) {
            return;
        }
        l1Var.getClass();
        DlsTextView dlsTextView = l1Var.y;
        DlsTextView dlsTextView2 = l1Var.x;
        l1Var.z.setImageResource(in.swiggy.dls.componentkit.f.dls_ck_one_benefits);
        String str = kVar.f81883a;
        String str2 = kVar.b;
        dlsTextView.setText(str);
        dlsTextView2.getClass();
        dlsTextView2.setVisibility(str2 == null || str2.length() == 0 ? 8 : 0);
        dlsTextView2.setText(str2);
        if (z) {
            dlsTextView.setTextStyle(TextStyle.DISCOUNT_HEADER2);
            dlsTextView2.setTextStyle(TextStyle.DISCOUNT_SUBHEADER1);
        } else {
            dlsTextView.setTextStyle(TextStyle.DISCOUNT_HEADER3);
            dlsTextView2.setTextStyle(TextStyle.DISCOUNT_SUBHEADER2);
        }
    }

    public final void I(k kVar, boolean z) {
        n1 n1Var = this.f81846j;
        if (n1Var == null) {
            return;
        }
        n1Var.getClass();
        DlsTextView dlsTextView = n1Var.y;
        DlsTextView dlsTextView2 = n1Var.x;
        n1Var.z.setImageResource(in.swiggy.dls.componentkit.f.dls_ck_one_lite_vertical_logo);
        String str = kVar.f81883a;
        String str2 = kVar.b;
        dlsTextView.setText(str);
        dlsTextView2.getClass();
        dlsTextView2.setVisibility(str2 == null || str2.length() == 0 ? 8 : 0);
        dlsTextView2.setText(str2);
        if (z) {
            dlsTextView.setTextStyle(TextStyle.DISCOUNT_HEADER2);
            dlsTextView2.setTextStyle(TextStyle.DISCOUNT_SUBHEADER1);
        } else {
            dlsTextView.setTextStyle(TextStyle.DISCOUNT_HEADER3);
            dlsTextView2.setTextStyle(TextStyle.DISCOUNT_SUBHEADER2);
        }
    }

    public final void K(g0 g0Var) {
        if (g0Var == null) {
            A();
            return;
        }
        getTooltipBinding().x.setText(g0Var.f81873a);
        getTooltipBinding().f10142e.setContentDescription(g0Var.f81874c.f43904a);
        c2 c2Var = this.f81838a;
        c2Var.O.getLocationOnScreen(this.p);
        getTooltipBinding().f10142e.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        PopupWindow tooltipPopup = getTooltipPopup();
        View view = c2Var.f80390a;
        view.getClass();
        com.google.android.play.core.splitinstall.o.O(tooltipPopup, view, getXOffsetForTooltip(), getYOffsetForTooltip());
        this.f81849m = in.swiggy.android.restaurantlistingpage.repeatitems.e.t(1.0f, c2Var.N);
        postDelayed(new in.swiggy.android.widget.multisizemxn.item.e(this, 12), g0Var.b.longValue());
    }

    public final void L(b0 b0Var) {
        if (b0Var instanceof z) {
            getBrandHeaderContainer().setVisibility(8);
            return;
        }
        boolean z = true;
        boolean z2 = getBadgeSlotAboveTitle().getVisibility() == 0 && getBadgeSlotAboveTitle().getChildCount() > 0;
        FrameLayout brandHeaderContainer = getBrandHeaderContainer();
        if (getStoreLogo().getVisibility() != 0 && !z2) {
            z = false;
        }
        brandHeaderContainer.setVisibility(z ? 0 : 8);
    }

    public final void M(int i2, Float f2) {
        c2 c2Var = this.f81838a;
        ImageCard imageCard = c2Var.y;
        ViewGroup.LayoutParams layoutParams = imageCard.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        eVar.setMargins(marginLayoutParams != null ? marginLayoutParams.leftMargin : 0, i2, eVar.getMarginEnd(), i2);
        imageCard.setLayoutParams(eVar);
        FrameLayout frameLayout = c2Var.f80400l;
        ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
        if (layoutParams3 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams3;
        ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        int i3 = marginLayoutParams2 != null ? marginLayoutParams2.leftMargin : 0;
        int marginEnd = eVar2.getMarginEnd();
        ViewGroup.LayoutParams layoutParams5 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
        eVar2.setMargins(i3, i2, marginEnd, marginLayoutParams3 != null ? marginLayoutParams3.bottomMargin : 0);
        frameLayout.setLayoutParams(eVar2);
        ConstraintLayout constraintLayout = c2Var.t;
        ViewGroup.LayoutParams layoutParams6 = constraintLayout.getLayoutParams();
        if (layoutParams6 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar3 = (androidx.constraintlayout.widget.e) layoutParams6;
        ViewGroup.LayoutParams layoutParams7 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
        eVar3.setMargins(marginLayoutParams4 != null ? marginLayoutParams4.leftMargin : 0, i2, eVar3.getMarginEnd(), i2);
        constraintLayout.setLayoutParams(eVar3);
        ConstraintLayout constraintLayout2 = c2Var.A;
        ViewGroup.LayoutParams layoutParams8 = constraintLayout2.getLayoutParams();
        if (layoutParams8 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar4 = (androidx.constraintlayout.widget.e) layoutParams8;
        ViewGroup.LayoutParams layoutParams9 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams9 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams9 : null;
        int i4 = marginLayoutParams5 != null ? marginLayoutParams5.leftMargin : 0;
        ViewGroup.LayoutParams layoutParams10 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams10 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams10 : null;
        eVar4.setMargins(i4, marginLayoutParams6 != null ? marginLayoutParams6.topMargin : 0, eVar4.getMarginEnd(), i2);
        constraintLayout2.setLayoutParams(eVar4);
        LinearLayout linearLayout = c2Var.E;
        ViewGroup.LayoutParams layoutParams11 = linearLayout.getLayoutParams();
        if (layoutParams11 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar5 = (androidx.constraintlayout.widget.e) layoutParams11;
        ViewGroup.LayoutParams layoutParams12 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams12 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams12 : null;
        int i5 = marginLayoutParams7 != null ? marginLayoutParams7.leftMargin : 0;
        ViewGroup.LayoutParams layoutParams13 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams8 = layoutParams13 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams13 : null;
        eVar5.setMargins(i5, marginLayoutParams8 != null ? marginLayoutParams8.topMargin : 0, eVar5.getMarginEnd(), i2);
        linearLayout.setLayoutParams(eVar5);
        c2Var.y.setElevation(f2.floatValue());
    }

    public final void N(int i2) {
        DlsTextView dlsTextView = this.f81838a.L;
        ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        eVar.setMarginEnd(i2);
        dlsTextView.setLayoutParams(eVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        in.swiggy.dls.componentkit.util.b bVar = this.f81840d;
        if (bVar != null) {
            bVar.a();
        }
        A();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        m mVar = this.b;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = new AccessibilityNodeInfo.AccessibilityAction(16, mVar != null ? mVar.f81896l : null);
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.addAction(accessibilityAction);
        }
    }

    public final void setCrossIcon(boolean isPopupShowing) {
        c2 c2Var = this.f81838a;
        if (isPopupShowing) {
            c2Var.O.setIcon(Icon.DLS_CK_CLOSE_ICON_24_DP);
        } else {
            c2Var.O.setIcon(Icon.DLS_CK_HAMBURGER_ICON_15_DP);
        }
        c2Var.O.setIconTint(IconColor.TEXT_COLOR_HIGHEST_EMPHASIS);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:106:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:107:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:235:0x0582  */
    /* JADX WARN: Code duplicated, block: B:237:0x0586  */
    /* JADX WARN: Code duplicated, block: B:239:0x0596  */
    /* JADX WARN: Code duplicated, block: B:246:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:269:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:275:0x060e  */
    /* JADX WARN: Code duplicated, block: B:327:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:330:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:333:0x0703  */
    /* JADX WARN: Code duplicated, block: B:338:0x0710  */
    /* JADX WARN: Code duplicated, block: B:340:0x0714  */
    /* JADX WARN: Code duplicated, block: B:342:0x0718  */
    /* JADX WARN: Code duplicated, block: B:353:0x0744 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:354:0x0746  */
    /* JADX WARN: Code duplicated, block: B:355:0x0749  */
    /* JADX WARN: Code duplicated, block: B:357:0x074c  */
    /* JADX WARN: Code duplicated, block: B:358:0x074f  */
    /* JADX WARN: Code duplicated, block: B:361:0x075e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:362:0x0760  */
    /* JADX WARN: Code duplicated, block: B:363:0x0767  */
    /* JADX WARN: Code duplicated, block: B:365:0x076b  */
    /* JADX WARN: Code duplicated, block: B:366:0x076e  */
    /* JADX WARN: Code duplicated, block: B:368:0x0771  */
    /* JADX WARN: Code duplicated, block: B:369:0x0774  */
    /* JADX WARN: Code duplicated, block: B:372:0x0783  */
    /* JADX WARN: Code duplicated, block: B:374:0x078a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:375:0x078c  */
    /* JADX WARN: Code duplicated, block: B:376:0x0791  */
    /* JADX WARN: Code duplicated, block: B:379:0x0799  */
    /* JADX WARN: Code duplicated, block: B:380:0x079b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:381:0x079d  */
    /* JADX WARN: Code duplicated, block: B:382:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:384:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:386:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:389:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:397:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:404:0x07db  */
    /* JADX WARN: Code duplicated, block: B:405:0x07de  */
    /* JADX WARN: Code duplicated, block: B:407:0x07e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:408:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:410:0x07e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:411:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:412:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:415:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:417:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:418:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:420:0x080d  */
    /* JADX WARN: Code duplicated, block: B:573:0x0b5f  */
    /* JADX WARN: Code duplicated, block: B:579:0x0b69  */
    /* JADX WARN: Multi-variable type inference failed */
    public void setDataModel(@NotNull m model) {
        int iO;
        Context context;
        LinkedHashMap linkedHashMap;
        LinearLayout linearLayout;
        Boolean bool;
        String str;
        boolean z;
        in.swiggy.dls.componentkit.overlay.f fVar;
        f0 f0Var;
        int i2;
        View view;
        boolean z2;
        int i3;
        int i4;
        boolean zM;
        boolean z3;
        boolean zL;
        View view2;
        f0 f0Var2;
        boolean z4;
        in.swiggy.dls.componentkit.slot.b bVar;
        boolean z5;
        boolean z6;
        String str2;
        String str3;
        boolean z7;
        int i5;
        in.swiggy.dls.componentkit.overlay.j jVar;
        String str4;
        in.swiggy.dls.componentkit.overlay.o oVar;
        boolean z8;
        in.swiggy.android.dls.textview.q qVarD;
        String str5;
        in.swiggy.android.dls.textview.q qVarB;
        in.swiggy.android.dls.textview.q qVar;
        in.swiggy.dls.componentkit.overlay.o oVar2;
        in.swiggy.dls.componentkit.overlay.j jVar2;
        String str6;
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.g gVar;
        in.swiggy.dls.componentkit.overlay.v2.a aVarA;
        in.swiggy.android.dls.textview.q qVarE;
        boolean z9;
        boolean z10;
        in.swiggy.dls.componentkit.overlay.j jVar3;
        OverlayGradient overlayGradient;
        in.swiggy.dls.componentkit.overlay.v2.d dVar;
        boolean z11;
        OverlayGradient overlayGradient2;
        in.swiggy.dls.componentkit.overlay.o oVar3;
        boolean z12;
        final k kVar;
        int i6;
        int i7;
        i1 i1Var;
        l1 l1Var;
        n1 n1Var;
        n2 n2Var;
        RestaurantFreeDelCommsViewType restaurantFreeDelCommsViewType;
        ViewStub viewStub;
        in.swiggy.dls.componentkit.databinding.u uVar;
        ViewStub viewStub2;
        View view3;
        in.swiggy.dls.componentkit.databinding.s sVar;
        View view4;
        View view5;
        View view6;
        View view7;
        View view8;
        String str7;
        View view9;
        View view10;
        View view11;
        View view12;
        View view13;
        int i8;
        int i9;
        View view14;
        View view15;
        View view16;
        int i10;
        View view17;
        View view18;
        View view19;
        int i11;
        View view20;
        View view21;
        View view22;
        int i12;
        View view23;
        View view24;
        View view25;
        View view26;
        View view27;
        m mVar = model;
        mVar.getClass();
        in.swiggy.dls.componentkit.util.b bVar2 = this.f81840d;
        if (bVar2 != null) {
            bVar2.a();
        }
        LottieAnimationView lottieAnimationView = this.f81839c;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        this.b = mVar;
        in.swiggy.android.dls.c cVar = mVar.p;
        b0 b0Var = mVar.f81894j;
        l lVar = mVar.n;
        boolean z13 = mVar.C;
        in.swiggy.android.feature.egregiouscart.d dVar2 = mVar.o;
        boolean z14 = cVar.f44036a;
        this.f81841e = z14;
        E(z14);
        getFavImage().setOnClickListener(new q(this, 0));
        this.f81848l = (mVar.r == null || (dVar2 instanceof e) || z13 || lVar == null || (b0Var instanceof z)) ? false : true;
        LinkedHashMap linkedHashMap2 = mVar.w;
        Boolean bool2 = mVar.f81893i;
        i iVar = mVar.z;
        RestaurantFreeDelCommsViewType restaurantFreeDelCommsViewType2 = iVar.f81881e;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_10dp);
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
        float dimensionPixelSize3 = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp);
        XPKeys xPKeys = XPKeys.RESTAURANT_LIST_ITEM_REDUCED_SPACING;
        if (linkedHashMap2.containsKey(xPKeys)) {
            String str8 = (String) linkedHashMap2.get(xPKeys);
            if (Intrinsics.e(str8 != null ? StringsKt.q0(str8) : null, Boolean.TRUE)) {
                M(dimensionPixelSize, Float.valueOf(dimensionPixelSize3));
            } else {
                M(dimensionPixelSize2, Float.valueOf(dimensionPixelSize3));
            }
        } else {
            M(dimensionPixelSize2, Float.valueOf(dimensionPixelSize3));
        }
        androidx.constraintlayout.widget.q qVar2 = new androidx.constraintlayout.widget.q();
        qVar2.g(this);
        boolean z15 = b0Var instanceof z;
        c2 c2Var = this.f81838a;
        if (z15 || (b0Var instanceof a0)) {
            ConstraintLayout constraintLayout = c2Var.t;
            ConstraintLayout constraintLayout2 = c2Var.A;
            qVar2.h(constraintLayout.getId(), 4, constraintLayout2.getId(), 3);
            qVar2.h(constraintLayout2.getId(), 3, constraintLayout.getId(), 4);
            qVar2.n(constraintLayout.getId()).f9491e.y = 0.5f;
        } else if (lVar == null || restaurantFreeDelCommsViewType2 == RestaurantFreeDelCommsViewType.Toing) {
            qVar2.n(c2Var.t.getId()).f9491e.y = 0.5f;
        } else {
            ConstraintLayout constraintLayout3 = c2Var.t;
            LinearLayout linearLayout2 = c2Var.E;
            qVar2.h(constraintLayout3.getId(), 4, linearLayout2.getId(), 3);
            qVar2.n(constraintLayout3.getId()).f9491e.y = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            qVar2.h(linearLayout2.getId(), 3, constraintLayout3.getId(), 4);
        }
        qVar2.b(this);
        String str9 = mVar.f81886a;
        if (z15 != 0) {
            c2Var.L.setTextColor(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        } else {
            c2Var.L.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
        }
        DlsTextView dlsTextView = c2Var.L;
        ConstraintLayout constraintLayout4 = c2Var.A;
        ViewStub viewStub3 = c2Var.f80395g;
        DlsTextView dlsTextView2 = c2Var.z;
        DlsTextView dlsTextView3 = c2Var.I;
        DlsTextView dlsTextView4 = c2Var.r;
        DlsTextView dlsTextView5 = c2Var.q;
        DlsTextView dlsTextView6 = c2Var.p;
        DlsTextView dlsTextView7 = c2Var.s;
        DlsTextView dlsTextView8 = c2Var.J;
        DlsTextView dlsTextView9 = c2Var.K;
        DlsTextView dlsTextView10 = c2Var.G;
        DlsTextView dlsTextView11 = c2Var.M;
        ViewStub viewStub4 = c2Var.f80392d;
        ViewStub viewStub5 = c2Var.f80391c;
        LinearLayout linearLayout3 = c2Var.E;
        dlsTextView.setText(str9);
        com.payu.otpparser.d dVar3 = mVar.b;
        if (z15 != 0) {
            getDescription1TextView().setTextColor(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        } else {
            getDescription1TextView().setTextColor(TextColor.TEXT_COLOR_MED_EMPHASIS);
        }
        if (dVar3 instanceof b) {
            if (!z15) {
                getBadgeIcon().setVisibility(0);
                setBadgeIcon(((b) dVar3).f81853e);
            }
            getDescription1TextView().setText(in.swiggy.android.dodineoutwidgets.di.a.i(((b) dVar3).f81852d));
        } else if (!(dVar3 instanceof c)) {
            androidx.work.impl.model.p.j();
            return;
        } else {
            getDescription1TextView().setText(in.swiggy.android.dodineoutwidgets.di.a.i(((c) dVar3).f81854d));
            getBadgeIcon().setVisibility(8);
        }
        a aVar = mVar.f81887c;
        String str10 = aVar.f81850a;
        boolean z16 = iVar.f81880d;
        String str11 = aVar.b;
        if (str10 == null || StringsKt.T(str10) || z16) {
            getDescription2Text1TextView().setVisibility(8);
            getDescription2Text1TextView().setText((CharSequence) null);
        } else {
            getDescription2Text1TextView().setVisibility(0);
            getDescription2Text1TextView().setText(str10);
        }
        if (str11 == null || StringsKt.T(str11) || z16) {
            getDescription2Separator().setVisibility(8);
            getDescription2Text2TextView().setVisibility(8);
            getDescription2Text2TextView().setText((CharSequence) null);
        } else {
            getDescription2Separator().setVisibility(0);
            getDescription2Text2TextView().setVisibility(0);
            getDescription2Text2TextView().setText(str11);
        }
        boolean z17 = (dVar2 != null || z13) && (lVar != null || (b0Var instanceof a0));
        int i13 = iVar.b;
        int i14 = iVar.f81878a;
        int i15 = iVar.f81879c;
        ImageCard imageCard = getImageCard();
        ViewGroup.LayoutParams layoutParams = imageCard.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        boolean z18 = z17;
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        ((ViewGroup.MarginLayoutParams) eVar).height = z15 != 0 ? imageCard.getResources().getDimensionPixelSize(i13) : z18 ? imageCard.getResources().getDimensionPixelSize(i14) : imageCard.getResources().getDimensionPixelSize(i15);
        m mVar2 = this.b;
        ((ViewGroup.MarginLayoutParams) eVar).width = (mVar2 == null || !mVar2.u) ? imageCard.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_restaurant_list_image_width) : imageCard.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_restaurant_list_big_image_width);
        imageCard.setLayoutParams(eVar);
        if (z15 != 0) {
            iO = in.swiggy.dls.componentkit.f.dls_ck_disabled_restaurant_placeholder;
        } else if (z18) {
            Context context2 = imageCard.getContext();
            context2.getClass();
            if (kotlin.jvm.internal.m.s0(context2) == ThemeColorMode.Light) {
                iO = in.swiggy.dls.componentkit.f.dls_ck_imagecard_placeholder_medium_light;
            } else if (z18) {
                context = imageCard.getContext();
                context.getClass();
                if (kotlin.jvm.internal.m.s0(context) == ThemeColorMode.Dark) {
                    iO = in.swiggy.dls.componentkit.f.dls_ck_imagecard_placeholder_medium_dark;
                } else {
                    Resources.Theme theme = imageCard.getContext().getTheme();
                    theme.getClass();
                    iO = kotlin.jvm.internal.m.O(theme, in.swiggy.android.dls.f.imageCardDefaultPlaceholder);
                }
            } else {
                Resources.Theme theme2 = imageCard.getContext().getTheme();
                theme2.getClass();
                iO = kotlin.jvm.internal.m.O(theme2, in.swiggy.android.dls.f.imageCardDefaultPlaceholder);
            }
        } else if (z18) {
            context = imageCard.getContext();
            context.getClass();
            if (kotlin.jvm.internal.m.s0(context) == ThemeColorMode.Dark) {
                iO = in.swiggy.dls.componentkit.f.dls_ck_imagecard_placeholder_medium_dark;
            } else {
                Resources.Theme theme3 = imageCard.getContext().getTheme();
                theme3.getClass();
                iO = kotlin.jvm.internal.m.O(theme3, in.swiggy.android.dls.f.imageCardDefaultPlaceholder);
            }
        } else {
            Resources.Theme theme4 = imageCard.getContext().getTheme();
            theme4.getClass();
            iO = kotlin.jvm.internal.m.O(theme4, in.swiggy.android.dls.f.imageCardDefaultPlaceholder);
        }
        imageCard.setPlaceholder(com.bumptech.glide.e.q(imageCard.getContext(), iO));
        boolean z19 = mVar.u;
        DlsTextView dlsTextView12 = c2Var.L;
        if (z19) {
            dlsTextView12.setTextStyle(TextStyle.BODY1_BOLD);
            TextStyle textStyle = TextStyle.BODY2_BOLD;
            dlsTextView10.setTextStyle(textStyle);
            dlsTextView9.setTextStyle(textStyle);
            dlsTextView8.setTextStyle(textStyle);
            TextStyle textStyle2 = TextStyle.BODY2_REGULAR;
            dlsTextView7.setTextStyle(textStyle2);
            dlsTextView6.setTextStyle(textStyle2);
            dlsTextView5.setTextStyle(textStyle2);
            dlsTextView4.setTextStyle(textStyle2);
            dlsTextView3.setTextStyle(textStyle);
            getItemLogoDescription().setTextStyle(TextStyle.BODY2_MEDIUM);
            dlsTextView2.setTextStyle(textStyle2);
            linkedHashMap = linkedHashMap2;
        } else {
            dlsTextView12.setTextStyle(TextStyle.HEADER5);
            dlsTextView3.setCompoundDrawablePadding(0);
            getItemLogoDescription().setTextStyle(TextStyle.BODY1_MEDIUM);
            dlsTextView2.setTextStyle(TextStyle.BODY1_REGULAR);
            XPKeys xPKeys2 = XPKeys.SLA_FONT_MIGRATION_ENABLED;
            linkedHashMap = linkedHashMap2;
            if (linkedHashMap.containsKey(xPKeys2)) {
                String str12 = (String) linkedHashMap.get(xPKeys2);
                if (Intrinsics.e(str12 != null ? StringsKt.q0(str12) : null, Boolean.TRUE)) {
                    TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
                    dlsTextView3.setTextStyleV2(textStyleV2);
                    dlsTextView9.setTextStyleV2(textStyleV2);
                    dlsTextView8.setTextStyleV2(textStyleV2);
                    dlsTextView10.setTextStyleV2(textStyleV2);
                    TextStyleV2 textStyleV3 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
                    dlsTextView6.setTextStyleV2(textStyleV3);
                    dlsTextView4.setTextStyleV2(textStyleV3);
                    dlsTextView5.setTextStyleV2(textStyleV3);
                    dlsTextView7.setTextStyleV2(textStyleV3);
                } else {
                    TextStyle textStyle3 = TextStyle.BODY1_BOLD;
                    dlsTextView3.setTextStyle(textStyle3);
                    dlsTextView9.setTextStyle(textStyle3);
                    dlsTextView8.setTextStyle(textStyle3);
                    dlsTextView10.setTextStyle(textStyle3);
                    TextStyle textStyle4 = TextStyle.BODY2_REGULAR;
                    dlsTextView6.setTextStyle(textStyle4);
                    dlsTextView4.setTextStyle(textStyle4);
                    dlsTextView5.setTextStyle(textStyle4);
                    dlsTextView7.setTextStyle(textStyle4);
                }
            }
        }
        in.swiggy.android.dls.imageloading.e eVar2 = mVar.f81897m;
        if (eVar2 == null) {
            getImageCard().setDrawable(null);
        } else {
            ImageCard imageCard2 = getImageCard();
            String str13 = eVar2.f45173a;
            in.swiggy.android.dls.imageloading.h hVar = eVar2.b;
            in.swiggy.android.dls.imageloading.g gVar2 = eVar2.f45174c;
            hVar.getClass();
            gVar2.getClass();
            imageCard2.getClass();
            str13.getClass();
            o6.w(imageCard2, gVar2, hVar.b(imageCard2.getLayoutParams().height, imageCard2.getLayoutParams().width, str13), imageCard2.getImageView$lib_release());
            getImageCard().setShouldGrayscale(b0Var instanceof a0);
        }
        setAccessibilityLabel(mVar.f81895k);
        if (lVar == null || (b0Var instanceof a0) || z15 != 0) {
            linearLayout = linearLayout3;
            linearLayout.setVisibility(8);
            viewStub5.setVisibility(8);
        } else {
            boolean z20 = lVar instanceof k;
            k kVar2 = z20 ? (k) lVar : null;
            final int i16 = 2;
            if (z20) {
                if (Intrinsics.e(kVar2 != null ? kVar2.f81885d : null, g.f81870e)) {
                    linearLayout = linearLayout3;
                    if (z20) {
                        mVar.t.invoke();
                        kVar = (k) lVar;
                        if (StringsKt.T(kVar.f81883a)) {
                            str7 = kVar.f81884c;
                            if (str7 != null) {
                            }
                            linearLayout.setVisibility(8);
                        } else {
                            i6 = 8;
                            i7 = 0;
                        }
                        linearLayout.setVisibility(i7);
                        i1Var = this.f81844h;
                        if (i1Var != null) {
                            view8.setVisibility(i6);
                        }
                        l1Var = this.f81847k;
                        if (l1Var != null) {
                            view7.setVisibility(i6);
                        }
                        n1Var = this.f81846j;
                        if (n1Var != null) {
                            view6.setVisibility(i6);
                        }
                        n2Var = this.f81845i;
                        if (n2Var != null) {
                            view5.setVisibility(i6);
                        }
                        restaurantFreeDelCommsViewType = restaurantFreeDelCommsViewType2;
                        if (restaurantFreeDelCommsViewType == RestaurantFreeDelCommsViewType.Toing) {
                            c2Var.f80392d.setVisibility(i6);
                            sVar = this.f81842f;
                            if (sVar != null) {
                                view4.setVisibility(i6);
                            }
                            this.f81842f = null;
                            setFreeDeliveryViewToing(kVar);
                            final int i17 = 1;
                            ViewStub.OnInflateListener onInflateListener = new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.restaurantlist.datamodels.w
                                public final /* synthetic */ RestaurantListItem b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.ViewStub.OnInflateListener
                                public final void onInflate(ViewStub viewStub6, View view28) {
                                    int i18 = i17;
                                    k kVar3 = kVar;
                                    RestaurantListItem restaurantListItem = this.b;
                                    switch (i18) {
                                        case 0:
                                            RestaurantListItem.u(restaurantListItem, kVar3, view28);
                                            break;
                                        case 1:
                                            RestaurantListItem.r(restaurantListItem, kVar3, view28);
                                            break;
                                        default:
                                            RestaurantListItem.n(restaurantListItem, kVar3, view28);
                                            break;
                                    }
                                }
                            };
                            viewStub = viewStub5;
                            viewStub.setOnInflateListener(onInflateListener);
                            viewStub.setVisibility(0);
                            linearLayout.setVisibility(i6);
                            viewStub2 = viewStub4;
                        } else {
                            viewStub = viewStub5;
                            c2Var.f80391c.setVisibility(i6);
                            uVar = this.f81843g;
                            if (uVar != null) {
                                view3.setVisibility(i6);
                            }
                            this.f81843g = null;
                            setFreeDeliveryView(kVar);
                            ViewStub.OnInflateListener onInflateListener2 = new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.restaurantlist.datamodels.w
                                public final /* synthetic */ RestaurantListItem b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.ViewStub.OnInflateListener
                                public final void onInflate(ViewStub viewStub6, View view28) {
                                    int i18 = i16;
                                    k kVar3 = kVar;
                                    RestaurantListItem restaurantListItem = this.b;
                                    switch (i18) {
                                        case 0:
                                            RestaurantListItem.u(restaurantListItem, kVar3, view28);
                                            break;
                                        case 1:
                                            RestaurantListItem.r(restaurantListItem, kVar3, view28);
                                            break;
                                        default:
                                            RestaurantListItem.n(restaurantListItem, kVar3, view28);
                                            break;
                                    }
                                }
                            };
                            viewStub2 = viewStub4;
                            viewStub2.setOnInflateListener(onInflateListener2);
                            viewStub2.setVisibility(0);
                        }
                    }
                } else {
                    final k kVar3 = (k) lVar;
                    m mVar3 = this.b;
                    boolean z21 = mVar3 != null ? mVar3.u : false;
                    ViewStub viewStub6 = c2Var.f80397i;
                    ViewStub viewStub7 = c2Var.f80396h;
                    ViewStub viewStub8 = c2Var.f80394f;
                    linearLayout = linearLayout3;
                    linearLayout.setVisibility(0);
                    in.swiggy.dls.componentkit.databinding.s sVar2 = this.f81842f;
                    if (sVar2 == null || (view27 = sVar2.f10142e) == null) {
                        i8 = 8;
                    } else {
                        i8 = 8;
                        view27.setVisibility(8);
                    }
                    in.swiggy.dls.componentkit.databinding.u uVar2 = this.f81843g;
                    if (uVar2 != null && (view26 = uVar2.f10142e) != null) {
                        view26.setVisibility(i8);
                    }
                    final boolean z22 = getResources().getConfiguration().smallestScreenWidthDp > getResources().getInteger(in.swiggy.dls.componentkit.h.dls_ck_restaurant_list_one_benefit_smallest_width) && !z21;
                    in.swiggy.android.commons.utils.c cVar2 = kVar3.f81885d;
                    if (cVar2.equals(g.f81869d)) {
                        l1 l1Var2 = this.f81847k;
                        if (l1Var2 == null || (view25 = l1Var2.f10142e) == null) {
                            i12 = 8;
                        } else {
                            i12 = 8;
                            view25.setVisibility(8);
                        }
                        n1 n1Var2 = this.f81846j;
                        if (n1Var2 != null && (view24 = n1Var2.f10142e) != null) {
                            view24.setVisibility(i12);
                        }
                        n2 n2Var2 = this.f81845i;
                        if (n2Var2 != null && (view23 = n2Var2.f10142e) != null) {
                            view23.setVisibility(i12);
                        }
                        G(kVar3, z22);
                        final int i18 = 0;
                        viewStub8.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.restaurantlist.datamodels.v
                            public final /* synthetic */ RestaurantListItem b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.ViewStub.OnInflateListener
                            public final void onInflate(ViewStub viewStub9, View view28) {
                                int i19 = i18;
                                boolean z23 = z22;
                                k kVar4 = kVar3;
                                RestaurantListItem restaurantListItem = this.b;
                                switch (i19) {
                                    case 0:
                                        int i20 = RestaurantListItem.t;
                                        int i21 = i1.A;
                                        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                                        restaurantListItem.f81844h = (i1) androidx.databinding.z.e(in.swiggy.dls.componentkit.i.dls_ck_now_on_one, view28, null);
                                        restaurantListItem.G(kVar4, z23);
                                        break;
                                    case 1:
                                        int i22 = RestaurantListItem.t;
                                        int i23 = n1.A;
                                        DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.h.f10124a;
                                        restaurantListItem.f81846j = (n1) androidx.databinding.z.e(in.swiggy.dls.componentkit.i.dls_ck_one_lite, view28, null);
                                        restaurantListItem.I(kVar4, z23);
                                        break;
                                    default:
                                        int i24 = RestaurantListItem.t;
                                        int i25 = l1.A;
                                        DataBinderMapperImpl dataBinderMapperImpl3 = androidx.databinding.h.f10124a;
                                        restaurantListItem.f81847k = (l1) androidx.databinding.z.e(in.swiggy.dls.componentkit.i.dls_ck_one_label, view28, null);
                                        restaurantListItem.H(kVar4, z23);
                                        break;
                                }
                            }
                        });
                        viewStub8.setVisibility(0);
                    } else if (cVar2.equals(g.f81872g)) {
                        i1 i1Var2 = this.f81844h;
                        if (i1Var2 == null || (view22 = i1Var2.f10142e) == null) {
                            i11 = 8;
                        } else {
                            i11 = 8;
                            view22.setVisibility(8);
                        }
                        l1 l1Var3 = this.f81847k;
                        if (l1Var3 != null && (view21 = l1Var3.f10142e) != null) {
                            view21.setVisibility(i11);
                        }
                        n2 n2Var3 = this.f81845i;
                        if (n2Var3 != null && (view20 = n2Var3.f10142e) != null) {
                            view20.setVisibility(i11);
                        }
                        I(kVar3, z22);
                        final int i19 = 1;
                        viewStub7.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.restaurantlist.datamodels.v
                            public final /* synthetic */ RestaurantListItem b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.ViewStub.OnInflateListener
                            public final void onInflate(ViewStub viewStub9, View view28) {
                                int i110 = i19;
                                boolean z23 = z22;
                                k kVar4 = kVar3;
                                RestaurantListItem restaurantListItem = this.b;
                                switch (i110) {
                                    case 0:
                                        int i20 = RestaurantListItem.t;
                                        int i21 = i1.A;
                                        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                                        restaurantListItem.f81844h = (i1) androidx.databinding.z.e(in.swiggy.dls.componentkit.i.dls_ck_now_on_one, view28, null);
                                        restaurantListItem.G(kVar4, z23);
                                        break;
                                    case 1:
                                        int i22 = RestaurantListItem.t;
                                        int i23 = n1.A;
                                        DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.h.f10124a;
                                        restaurantListItem.f81846j = (n1) androidx.databinding.z.e(in.swiggy.dls.componentkit.i.dls_ck_one_lite, view28, null);
                                        restaurantListItem.I(kVar4, z23);
                                        break;
                                    default:
                                        int i24 = RestaurantListItem.t;
                                        int i25 = l1.A;
                                        DataBinderMapperImpl dataBinderMapperImpl3 = androidx.databinding.h.f10124a;
                                        restaurantListItem.f81847k = (l1) androidx.databinding.z.e(in.swiggy.dls.componentkit.i.dls_ck_one_label, view28, null);
                                        restaurantListItem.H(kVar4, z23);
                                        break;
                                }
                            }
                        });
                        viewStub7.setVisibility(0);
                    } else {
                        boolean zEquals = cVar2.equals(f.f81867d);
                        i1 i1Var3 = this.f81844h;
                        if (zEquals) {
                            if (i1Var3 == null || (view19 = i1Var3.f10142e) == null) {
                                i10 = 8;
                            } else {
                                i10 = 8;
                                view19.setVisibility(8);
                            }
                            l1 l1Var4 = this.f81847k;
                            if (l1Var4 != null && (view18 = l1Var4.f10142e) != null) {
                                view18.setVisibility(i10);
                            }
                            n1 n1Var3 = this.f81846j;
                            if (n1Var3 != null && (view17 = n1Var3.f10142e) != null) {
                                view17.setVisibility(i10);
                            }
                            setBlackView(kVar3);
                            final int i20 = 0;
                            viewStub6.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.restaurantlist.datamodels.w
                                public final /* synthetic */ RestaurantListItem b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.ViewStub.OnInflateListener
                                public final void onInflate(ViewStub viewStub9, View view28) {
                                    int i110 = i20;
                                    k kVar4 = kVar3;
                                    RestaurantListItem restaurantListItem = this.b;
                                    switch (i110) {
                                        case 0:
                                            RestaurantListItem.u(restaurantListItem, kVar4, view28);
                                            break;
                                        case 1:
                                            RestaurantListItem.r(restaurantListItem, kVar4, view28);
                                            break;
                                        default:
                                            RestaurantListItem.n(restaurantListItem, kVar4, view28);
                                            break;
                                    }
                                }
                            });
                            viewStub6.setVisibility(0);
                        } else {
                            if (i1Var3 == null || (view16 = i1Var3.f10142e) == null) {
                                i9 = 8;
                            } else {
                                i9 = 8;
                                view16.setVisibility(8);
                            }
                            n1 n1Var4 = this.f81846j;
                            if (n1Var4 != null && (view15 = n1Var4.f10142e) != null) {
                                view15.setVisibility(i9);
                            }
                            n2 n2Var4 = this.f81845i;
                            if (n2Var4 != null && (view14 = n2Var4.f10142e) != null) {
                                view14.setVisibility(i9);
                            }
                            H(kVar3, z22);
                            viewStub3.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.restaurantlist.datamodels.v
                                public final /* synthetic */ RestaurantListItem b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.ViewStub.OnInflateListener
                                public final void onInflate(ViewStub viewStub9, View view28) {
                                    int i110 = i16;
                                    boolean z23 = z22;
                                    k kVar4 = kVar3;
                                    RestaurantListItem restaurantListItem = this.b;
                                    switch (i110) {
                                        case 0:
                                            int i21 = RestaurantListItem.t;
                                            int i22 = i1.A;
                                            DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                                            restaurantListItem.f81844h = (i1) androidx.databinding.z.e(in.swiggy.dls.componentkit.i.dls_ck_now_on_one, view28, null);
                                            restaurantListItem.G(kVar4, z23);
                                            break;
                                        case 1:
                                            int i23 = RestaurantListItem.t;
                                            int i24 = n1.A;
                                            DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.h.f10124a;
                                            restaurantListItem.f81846j = (n1) androidx.databinding.z.e(in.swiggy.dls.componentkit.i.dls_ck_one_lite, view28, null);
                                            restaurantListItem.I(kVar4, z23);
                                            break;
                                        default:
                                            int i25 = RestaurantListItem.t;
                                            int i26 = l1.A;
                                            DataBinderMapperImpl dataBinderMapperImpl3 = androidx.databinding.h.f10124a;
                                            restaurantListItem.f81847k = (l1) androidx.databinding.z.e(in.swiggy.dls.componentkit.i.dls_ck_one_label, view28, null);
                                            restaurantListItem.H(kVar4, z23);
                                            break;
                                    }
                                }
                            });
                            viewStub3.setVisibility(0);
                        }
                    }
                }
                restaurantFreeDelCommsViewType = restaurantFreeDelCommsViewType2;
                viewStub2 = viewStub4;
                viewStub = viewStub5;
            } else {
                linearLayout = linearLayout3;
                if (z20) {
                    mVar.t.invoke();
                    kVar = (k) lVar;
                    if (StringsKt.T(kVar.f81883a)) {
                        str7 = kVar.f81884c;
                        if (str7 != null || StringsKt.T(str7)) {
                            linearLayout.setVisibility(8);
                            restaurantFreeDelCommsViewType = restaurantFreeDelCommsViewType2;
                            viewStub2 = viewStub4;
                            viewStub = viewStub5;
                        } else {
                            i7 = 0;
                            i6 = 8;
                        }
                    } else {
                        i6 = 8;
                        i7 = 0;
                    }
                    linearLayout.setVisibility(i7);
                    i1Var = this.f81844h;
                    if (i1Var != null && (view8 = i1Var.f10142e) != null) {
                        view8.setVisibility(i6);
                    }
                    l1Var = this.f81847k;
                    if (l1Var != null && (view7 = l1Var.f10142e) != null) {
                        view7.setVisibility(i6);
                    }
                    n1Var = this.f81846j;
                    if (n1Var != null && (view6 = n1Var.f10142e) != null) {
                        view6.setVisibility(i6);
                    }
                    n2Var = this.f81845i;
                    if (n2Var != null && (view5 = n2Var.f10142e) != null) {
                        view5.setVisibility(i6);
                    }
                    restaurantFreeDelCommsViewType = restaurantFreeDelCommsViewType2;
                    if (restaurantFreeDelCommsViewType == RestaurantFreeDelCommsViewType.Toing) {
                        c2Var.f80392d.setVisibility(i6);
                        sVar = this.f81842f;
                        if (sVar != null && (view4 = sVar.f10142e) != null) {
                            view4.setVisibility(i6);
                        }
                        this.f81842f = null;
                        setFreeDeliveryViewToing(kVar);
                        final int i110 = 1;
                        ViewStub.OnInflateListener onInflateListener3 = new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.restaurantlist.datamodels.w
                            public final /* synthetic */ RestaurantListItem b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.ViewStub.OnInflateListener
                            public final void onInflate(ViewStub viewStub9, View view28) {
                                int i111 = i110;
                                k kVar4 = kVar;
                                RestaurantListItem restaurantListItem = this.b;
                                switch (i111) {
                                    case 0:
                                        RestaurantListItem.u(restaurantListItem, kVar4, view28);
                                        break;
                                    case 1:
                                        RestaurantListItem.r(restaurantListItem, kVar4, view28);
                                        break;
                                    default:
                                        RestaurantListItem.n(restaurantListItem, kVar4, view28);
                                        break;
                                }
                            }
                        };
                        viewStub = viewStub5;
                        viewStub.setOnInflateListener(onInflateListener3);
                        viewStub.setVisibility(0);
                        linearLayout.setVisibility(i6);
                        viewStub2 = viewStub4;
                    } else {
                        viewStub = viewStub5;
                        c2Var.f80391c.setVisibility(i6);
                        uVar = this.f81843g;
                        if (uVar != null && (view3 = uVar.f10142e) != null) {
                            view3.setVisibility(i6);
                        }
                        this.f81843g = null;
                        setFreeDeliveryView(kVar);
                        ViewStub.OnInflateListener onInflateListener4 = new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.restaurantlist.datamodels.w
                            public final /* synthetic */ RestaurantListItem b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.ViewStub.OnInflateListener
                            public final void onInflate(ViewStub viewStub9, View view28) {
                                int i111 = i16;
                                k kVar4 = kVar;
                                RestaurantListItem restaurantListItem = this.b;
                                switch (i111) {
                                    case 0:
                                        RestaurantListItem.u(restaurantListItem, kVar4, view28);
                                        break;
                                    case 1:
                                        RestaurantListItem.r(restaurantListItem, kVar4, view28);
                                        break;
                                    default:
                                        RestaurantListItem.n(restaurantListItem, kVar4, view28);
                                        break;
                                }
                            }
                        };
                        viewStub2 = viewStub4;
                        viewStub2.setOnInflateListener(onInflateListener4);
                        viewStub2.setVisibility(0);
                    }
                } else {
                    restaurantFreeDelCommsViewType = restaurantFreeDelCommsViewType2;
                    viewStub2 = viewStub4;
                    viewStub = viewStub5;
                }
            }
            if (lVar instanceof j) {
                final j jVar4 = (j) lVar;
                if (StringsKt.T(jVar4.f81882a)) {
                    linearLayout.setVisibility(8);
                } else {
                    linearLayout.setVisibility(0);
                    i1 i1Var4 = this.f81844h;
                    if (i1Var4 != null && (view13 = i1Var4.f10142e) != null) {
                        view13.setVisibility(8);
                    }
                    l1 l1Var5 = this.f81847k;
                    if (l1Var5 != null && (view12 = l1Var5.f10142e) != null) {
                        view12.setVisibility(8);
                    }
                    n1 n1Var5 = this.f81846j;
                    if (n1Var5 != null && (view11 = n1Var5.f10142e) != null) {
                        view11.setVisibility(8);
                    }
                    if (restaurantFreeDelCommsViewType == RestaurantFreeDelCommsViewType.Toing) {
                        c2Var.f80392d.setVisibility(8);
                        in.swiggy.dls.componentkit.databinding.s sVar3 = this.f81842f;
                        if (sVar3 != null && (view10 = sVar3.f10142e) != null) {
                            view10.setVisibility(8);
                        }
                        this.f81842f = null;
                        setFreeDeliveryCommsViewToing(jVar4);
                        final int i21 = 0;
                        viewStub.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.restaurantlist.datamodels.u
                            public final /* synthetic */ RestaurantListItem b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.ViewStub.OnInflateListener
                            public final void onInflate(ViewStub viewStub9, View view28) {
                                int i22 = i21;
                                j jVar5 = jVar4;
                                RestaurantListItem restaurantListItem = this.b;
                                switch (i22) {
                                    case 0:
                                        RestaurantListItem.l(restaurantListItem, jVar5, view28);
                                        break;
                                    default:
                                        RestaurantListItem.m(restaurantListItem, jVar5, view28);
                                        break;
                                }
                            }
                        });
                        viewStub.setVisibility(0);
                        linearLayout.setVisibility(8);
                    } else {
                        c2Var.f80391c.setVisibility(8);
                        in.swiggy.dls.componentkit.databinding.u uVar3 = this.f81843g;
                        if (uVar3 != null && (view9 = uVar3.f10142e) != null) {
                            view9.setVisibility(8);
                        }
                        this.f81843g = null;
                        setFreeDeliveryCommsView(jVar4);
                        final int i22 = 1;
                        viewStub2.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.restaurantlist.datamodels.u
                            public final /* synthetic */ RestaurantListItem b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.ViewStub.OnInflateListener
                            public final void onInflate(ViewStub viewStub9, View view28) {
                                int i23 = i22;
                                j jVar5 = jVar4;
                                RestaurantListItem restaurantListItem = this.b;
                                switch (i23) {
                                    case 0:
                                        RestaurantListItem.l(restaurantListItem, jVar5, view28);
                                        break;
                                    default:
                                        RestaurantListItem.m(restaurantListItem, jVar5, view28);
                                        break;
                                }
                            }
                        });
                        viewStub2.setVisibility(0);
                    }
                }
            }
        }
        boolean zE = Intrinsics.e(linkedHashMap.get(XPKeys.USE_OVERLAY2), "true");
        in.swiggy.dls.componentkit.overlay.d dVar4 = mVar.f81892h;
        in.swiggy.dls.componentkit.overlay.a aVar2 = in.swiggy.dls.componentkit.overlay.a.f81470a;
        String str14 = "";
        if (zE) {
            if (C(linkedHashMap)) {
                bool = bool2;
            } else {
                bool = bool2;
                z5 = bool.equals(Boolean.TRUE);
                z6 = b0Var instanceof a0;
                if (z6) {
                    n nVar = ((a0) b0Var).f81851a;
                    String str15 = nVar.f81898a;
                    str14 = str15 != null ? str15 : "";
                    str2 = nVar.b;
                } else {
                    str2 = null;
                }
                str3 = str14;
                if (z6 || StringsKt.T(str3)) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (z7) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                constraintLayout4.setVisibility(i5);
                if (!z7 || dVar4 == null || (hVar = dVar4.f81472a.f81486f) == null) {
                }
                jVar = hVar;
                if (z7) {
                    if (dVar4 != null) {
                        oVar3 = dVar4.f81472a;
                    } else {
                        oVar3 = null;
                    }
                    if (oVar3 != null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    qVarD = in.swiggy.dls.componentkit.overlay.v2.c.d(str3, jVar, z5, true, null, z12, 16);
                } else {
                    if (dVar4 != null) {
                        str4 = dVar4.f81472a.f81487a;
                    } else {
                        str4 = null;
                    }
                    if (dVar4 != null) {
                        oVar = dVar4.f81472a;
                    } else {
                        oVar = null;
                    }
                    if (oVar != null) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    qVarD = in.swiggy.dls.componentkit.overlay.v2.c.d(str4, jVar, z5, false, null, z8, 16);
                }
                if (z7) {
                    qVarB = in.swiggy.dls.componentkit.overlay.v2.c.b(str2, jVar);
                } else {
                    if (dVar4 != null) {
                        str5 = dVar4.f81472a.b;
                    } else {
                        str5 = null;
                    }
                    qVarB = in.swiggy.dls.componentkit.overlay.v2.c.b(str5, jVar);
                }
                qVar = qVarB;
                if (z7) {
                    str6 = null;
                } else {
                    if (dVar4 != null) {
                        oVar2 = dVar4.f81472a;
                    } else {
                        oVar2 = null;
                    }
                    if (oVar2 != null) {
                        jVar2 = dVar4.f81472a.f81486f;
                        if (jVar2 instanceof in.swiggy.dls.componentkit.overlay.h) {
                            str6 = ((in.swiggy.dls.componentkit.overlay.h) jVar2).b;
                        } else {
                            str6 = null;
                        }
                    } else {
                        str6 = null;
                    }
                }
                Context context3 = getContext();
                context3.getClass();
                if (z7 && dVar4 != null) {
                    gVar = dVar4.f81472a.f81488c;
                } else {
                    gVar = null;
                }
                aVarA = in.swiggy.dls.componentkit.overlay.v2.c.a(context3, gVar);
                qVarE = in.swiggy.dls.componentkit.overlay.v2.c.e(str6);
                if (dVar4 == null || z7) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = (!z9 || z5) && z15 == 0;
                if (z9) {
                    jVar3 = jVar;
                } else {
                    jVar3 = aVar2;
                }
                if (z9) {
                    if (z7) {
                        overlayGradient2 = OverlayGradient.Inactive;
                    } else if (dVar4 != null) {
                        overlayGradient2 = dVar4.f81472a.f81485e;
                    } else {
                        overlayGradient = null;
                    }
                    overlayGradient = overlayGradient2;
                } else {
                    overlayGradient = null;
                }
                ImageCard imageCard3 = getImageCard();
                if (z10) {
                    if (dVar4 != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    dVar = new in.swiggy.dls.componentkit.overlay.v2.d(qVarE, qVarD, qVar, aVarA, jVar3, overlayGradient, z5, z11, z7, 256);
                } else {
                    dVar = null;
                }
                com.google.common.util.concurrent.c.g(imageCard3, dVar);
            }
            z6 = b0Var instanceof a0;
            if (z6) {
                n nVar2 = ((a0) b0Var).f81851a;
                String str16 = nVar2.f81898a;
                if (str16 != null) {
                }
                str2 = nVar2.b;
            } else {
                str2 = null;
            }
            str3 = str14;
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (z7) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            constraintLayout4.setVisibility(i5);
            in.swiggy.dls.componentkit.overlay.j hVar2 = !z7 ? new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(z5), null, false) : new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(z5), null, false);
            jVar = hVar2;
            if (z7) {
                if (dVar4 != null) {
                    oVar3 = dVar4.f81472a;
                } else {
                    oVar3 = null;
                }
                if (oVar3 != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                qVarD = in.swiggy.dls.componentkit.overlay.v2.c.d(str3, jVar, z5, true, null, z12, 16);
            } else {
                if (dVar4 != null) {
                    str4 = dVar4.f81472a.f81487a;
                } else {
                    str4 = null;
                }
                if (dVar4 != null) {
                    oVar = dVar4.f81472a;
                } else {
                    oVar = null;
                }
                if (oVar != null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                qVarD = in.swiggy.dls.componentkit.overlay.v2.c.d(str4, jVar, z5, false, null, z8, 16);
            }
            if (z7) {
                qVarB = in.swiggy.dls.componentkit.overlay.v2.c.b(str2, jVar);
            } else {
                if (dVar4 != null) {
                    str5 = dVar4.f81472a.b;
                } else {
                    str5 = null;
                }
                qVarB = in.swiggy.dls.componentkit.overlay.v2.c.b(str5, jVar);
            }
            qVar = qVarB;
            if (z7) {
                if (dVar4 != null) {
                    oVar2 = dVar4.f81472a;
                } else {
                    oVar2 = null;
                }
                if (oVar2 != null) {
                    jVar2 = dVar4.f81472a.f81486f;
                    if (jVar2 instanceof in.swiggy.dls.componentkit.overlay.h) {
                        str6 = ((in.swiggy.dls.componentkit.overlay.h) jVar2).b;
                    } else {
                        str6 = null;
                    }
                } else {
                    str6 = null;
                }
            } else {
                str6 = null;
            }
            Context context4 = getContext();
            context4.getClass();
            if (z7) {
                gVar = null;
            } else {
                gVar = dVar4.f81472a.f81488c;
            }
            aVarA = in.swiggy.dls.componentkit.overlay.v2.c.a(context4, gVar);
            qVarE = in.swiggy.dls.componentkit.overlay.v2.c.e(str6);
            if (dVar4 == null) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (z9) {
            }
            if (z9) {
                jVar3 = jVar;
            } else {
                jVar3 = aVar2;
            }
            if (z9) {
                overlayGradient = null;
            } else {
                if (z7) {
                    overlayGradient2 = OverlayGradient.Inactive;
                } else if (dVar4 != null) {
                    overlayGradient2 = dVar4.f81472a.f81485e;
                } else {
                    overlayGradient = null;
                }
                overlayGradient = overlayGradient2;
            }
            ImageCard imageCard4 = getImageCard();
            if (z10) {
                if (dVar4 != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                dVar = new in.swiggy.dls.componentkit.overlay.v2.d(qVarE, qVarD, qVar, aVarA, jVar3, overlayGradient, z5, z11, z7, 256);
            } else {
                dVar = null;
            }
            com.google.common.util.concurrent.c.g(imageCard4, dVar);
        } else {
            bool = bool2;
            boolean z23 = !C(linkedHashMap) && bool.equals(Boolean.TRUE);
            boolean z24 = b0Var instanceof a0;
            if (z24) {
                n nVar3 = ((a0) b0Var).f81851a;
                String str17 = nVar3.f81898a;
                str14 = str17 != null ? str17 : "";
                str = nVar3.b;
            } else {
                str = null;
            }
            boolean z25 = z24 && !StringsKt.T(str14);
            constraintLayout4.setVisibility(z25 ? 0 : 8);
            if (z25) {
                z = z23;
                fVar = new in.swiggy.dls.componentkit.overlay.f(new in.swiggy.dls.componentkit.overlay.n(new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(z23), null, false), str14, str));
            } else {
                z = z23;
                fVar = dVar4 != null ? new in.swiggy.dls.componentkit.overlay.f(dVar4.f81472a) : null;
            }
            if ((fVar == null && !z) || z15 != 0) {
                fVar = null;
            } else if (fVar == null) {
                fVar = new in.swiggy.dls.componentkit.overlay.f(new in.swiggy.dls.componentkit.overlay.k(aVar2));
            }
            if (fVar != null) {
                fVar.f81475c = linkedHashMap;
            }
            com.google.android.play.core.splitinstall.o.v(getImageCard(), fVar);
        }
        setMoreOutletsData(mVar.s);
        setInactiveOrDisabledState(b0Var);
        b0 b0Var2 = mVar.f81894j;
        final RestaurantItemExtras restaurantItemExtras = mVar.x;
        in.swiggy.android.dls.u uVar4 = mVar.f81889e;
        d0 d0Var = mVar.f81890f;
        TextColor textColor = d0Var.f81860c;
        IconColor iconColor = d0Var.b;
        in.swiggy.android.dls.icon.Icon icon = d0Var.f81859a;
        e0 e0Var = mVar.f81888d;
        if (b0Var2 instanceof z) {
            B(mVar, true);
            f0Var = null;
            c2Var.f80390a.setStateListAnimator(null);
            i2 = 8;
            getStoreLogo().setVisibility(8);
            getBadgeSlotAboveTitle().removeAllViews();
            getBadgeSlotAboveTitle().setVisibility(8);
            getBrandHeaderContainer().setVisibility(8);
            getBadgeIcon().setVisibility(8);
            getItemLogoImageView().setVisibility(8);
            getItemLogoDescription().setVisibility(8);
            c2Var.I.setVisibility(8);
            getSubtext2TextView().setVisibility(8);
            c2Var.R.setVisibility(8);
            getSubtextSeparator().setVisibility(8);
            getDescription2Text1TextView().setVisibility(8);
            getDescription2Separator().setVisibility(8);
            getDescription2Text2TextView().setVisibility(8);
            getFavImage().setVisibility(8);
            getFavIconOverlay().setVisibility(8);
            a1 a1Var = this.s;
            if (a1Var != null && (view = a1Var.f10142e) != null) {
                view.setVisibility(8);
            }
            c2Var.f80398j.setVisibility(8);
            c2Var.f80391c.setVisibility(8);
        } else {
            in.swiggy.android.feature.egregiouscart.d dVar5 = mVar.o;
            e eVar3 = dVar5 instanceof e ? (e) dVar5 : null;
            d dVar6 = dVar5 instanceof d ? (d) dVar5 : null;
            B(mVar, false);
            View view28 = c2Var.f80390a;
            DlsIcon dlsIcon = c2Var.S;
            DlsIcon dlsIcon2 = c2Var.R;
            view28.setStateListAnimator(AnimatorInflater.loadStateListAnimator(getContext(), in.swiggy.android.dls.e.scale_down_on_press));
            in.swiggy.android.widget.rxcards.viewmodels.k kVar4 = eVar3 != null ? eVar3.f81861e : null;
            if (kVar4 == null) {
                getStoreLogo().setVisibility(8);
                L(b0Var2);
            } else {
                Context context5 = getContext();
                context5.getClass();
                in.swiggy.android.dls.imageloading.e eVarA = kVar4.a(kotlin.jvm.internal.m.s0(context5));
                eVarA.f45174c.a(eVarA.b.b(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_restaurant_list_logo_height), 0, eVarA.f45173a), getStoreLogo(), new com.airbnb.lottie.network.f(25, this, b0Var2));
            }
            setItemLogo(dVar6);
            String str18 = e0Var.f81862a;
            if (str18 == null || StringsKt.T(str18)) {
                boolean z26 = (uVar4 == null || (b0Var2 instanceof a0) || (b0Var2 instanceof z)) ? false : true;
                c2Var.I.setVisibility(8);
                if (z26) {
                    getListItemRatingLayout().setVisibility(8);
                    getSubtextSeparator().setVisibility(8);
                    getSubtext2TextView().setVisibility(8);
                    dlsIcon2.setVisibility(8);
                    getSubtextSlaTextView().setVisibility(0);
                    dlsIcon.setVisibility(icon != null ? 0 : 8);
                    if (icon != null && iconColor != null) {
                        dlsIcon.setIcon(icon);
                        dlsIcon.setIconTint(iconColor);
                    }
                    getSubtextSlaTextView().setTextColor(textColor);
                    if (uVar4 != null) {
                        uVar4.b(getSubtextSlaTextView());
                    }
                    String strA = uVar4 != null ? uVar4.a() : null;
                    if (strA != null) {
                        final int i23 = 0;
                        F(strA, restaurantItemExtras, new Function0(this) { // from class: in.swiggy.dls.componentkit.restaurantlist.datamodels.r
                            public final /* synthetic */ RestaurantListItem b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i24 = i23;
                                RestaurantItemExtras restaurantItemExtras2 = restaurantItemExtras;
                                RestaurantListItem restaurantListItem = this.b;
                                switch (i24) {
                                    case 0:
                                        return RestaurantListItem.x(restaurantListItem, restaurantItemExtras2);
                                    default:
                                        return RestaurantListItem.s(restaurantListItem, restaurantItemExtras2);
                                }
                            }
                        });
                    }
                } else {
                    getListItemRatingLayout().setVisibility(8);
                    getSubtextSeparator().setVisibility(8);
                    getSubtext2TextView().setVisibility(8);
                    dlsIcon2.setVisibility(8);
                    getSubtextSlaTextView().setVisibility(8);
                    dlsIcon.setVisibility(8);
                }
            } else {
                setSubtext1(e0Var);
                boolean z27 = (uVar4 == null || (b0Var2 instanceof a0) || (b0Var2 instanceof z)) ? false : true;
                getSubtext2TextView().setVisibility(z27 ? 0 : 8);
                getSubtextSeparator().setVisibility(z27 ? 0 : 8);
                dlsIcon2.setVisibility((!z27 || icon == null) ? 8 : 0);
                if (icon != null && iconColor != null) {
                    dlsIcon2.setIcon(icon);
                    dlsIcon2.setIconTint(iconColor);
                }
                if (uVar4 != null) {
                    uVar4.b(getSubtext2TextView());
                }
                getSubtext2TextView().setTextColor(textColor);
                getSubtextSlaTextView().setVisibility(8);
                dlsIcon.setVisibility(8);
                if (z27) {
                    String strA2 = uVar4 != null ? uVar4.a() : null;
                    if (strA2 != null) {
                        final int i24 = 1;
                        F(strA2, restaurantItemExtras, new Function0(this) { // from class: in.swiggy.dls.componentkit.restaurantlist.datamodels.r
                            public final /* synthetic */ RestaurantListItem b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i25 = i24;
                                RestaurantItemExtras restaurantItemExtras2 = restaurantItemExtras;
                                RestaurantListItem restaurantListItem = this.b;
                                switch (i25) {
                                    case 0:
                                        return RestaurantListItem.x(restaurantListItem, restaurantItemExtras2);
                                    default:
                                        return RestaurantListItem.s(restaurantListItem, restaurantItemExtras2);
                                }
                            }
                        });
                    }
                }
            }
            getFavImage().setVisibility(0);
            getFavIconOverlay().setVisibility(0);
            mVar = model;
            f0Var = null;
            i2 = 8;
        }
        if (z13 == 0 || (bVar = mVar.B) == null || z15 != 0) {
            getBadgeSlotAboveTitle().removeAllViews();
            getBadgeSlotAboveTitle().setVisibility(8);
            L(b0Var);
        } else {
            RestaurantListBadgesPosition restaurantListBadgesPosition = RestaurantListBadgesPosition.ABOVE_RESTAURANT_NAME;
            if (restaurantListBadgesPosition == null) {
                getBadgeSlotAboveTitle().removeAllViews();
                getBadgeSlotAboveTitle().setVisibility(i2);
            } else {
                bVar.l(getBadgeSlotAboveTitle(), restaurantListBadgesPosition);
            }
            L(b0Var);
        }
        setExtraActions(model);
        boolean zBooleanValue = bool.booleanValue();
        if (C(linkedHashMap)) {
            XPKeys xPKeys3 = XPKeys.POCKET_HERO_4_XP;
            LinkedHashMap linkedHashMap3 = linkedHashMap;
            if (linkedHashMap3.containsKey(xPKeys3)) {
                String str19 = (String) linkedHashMap3.get(xPKeys3);
                if (str19 != null ? Intrinsics.e(StringsKt.q0(str19), Boolean.TRUE) : false) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            if (!z4 && zBooleanValue && z15 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (z2) {
            getAdIcon().setVisibility(0);
            i3 = 8;
        } else {
            i3 = 8;
            getAdIcon().setVisibility(8);
        }
        if (this.f81848l) {
            N(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp));
            i4 = 0;
        } else {
            i4 = 0;
            N(0);
        }
        m mVar4 = this.b;
        if (((mVar4 != null ? mVar4.f81891g : f0Var) != null ? 1 : i4) != 0) {
            i3 = i4;
        }
        dlsTextView11.setVisibility(i3);
        m mVar5 = this.b;
        if (mVar5 != null && (f0Var2 = mVar5.f81891g) != null) {
            dlsTextView11.setText(f0Var2.f81868a);
            dlsTextView11.setTextColor(f0Var2.b);
        }
        m mVar6 = this.b;
        if (mVar6 == null) {
            return;
        }
        if (getImageCard().b()) {
            z3 = i4;
        } else {
            int childCount = getImageCard().getChildCount();
            int i25 = i4;
            while (true) {
                if (i25 < childCount) {
                    View childAt = getImageCard().getChildAt(i25);
                    if (childAt instanceof OverlayV2) {
                        zM = ((OverlayV2) childAt).m();
                    } else if (childAt instanceof Overlay) {
                        zM = ((Overlay) childAt).n();
                    } else {
                        i25++;
                    }
                    z3 = zM;
                } else {
                    z3 = i4;
                }
            }
        }
        boolean z28 = linearLayout.getVisibility() == 0 ? 1 : i4;
        boolean z29 = linearLayout.getVisibility() == 0 ? 1 : i4;
        in.swiggy.dls.componentkit.databinding.s sVar4 = this.f81842f;
        boolean z30 = (sVar4 == null || (view2 = sVar4.f10142e) == null || view2.getVisibility() != 0) ? i4 : 1;
        if (getImageCard().b()) {
            zL = i4;
        } else {
            int childCount2 = getImageCard().getChildCount();
            for (int i26 = i4; i26 < childCount2; i26++) {
                View childAt2 = getImageCard().getChildAt(i26);
                if (childAt2 instanceof OverlayV2) {
                    zL = ((OverlayV2) childAt2).l();
                } else if (childAt2 instanceof Overlay) {
                    zL = ((Overlay) childAt2).m();
                }
            }
            zL = i4;
        }
        mVar6.y.invoke(new in.swiggy.dls.componentkit.restaurantlist.uistate.a(z3, z28, z29, z30, zL, !getImageCard().b()));
    }

    public final void setFavorite(boolean favorite) {
        this.f81841e = favorite;
        LottieAnimationView lottieAnimationView = this.f81839c;
        if (lottieAnimationView == null || !lottieAnimationView.f13953e.l()) {
            E(favorite);
            m mVar = this.b;
            if (mVar != null) {
                in.swiggy.android.dls.c cVar = mVar.p;
                AppCompatImageView favImage = getFavImage();
                String string = getResources().getString(favorite ? in.swiggy.android.dls.p.added_as_favorite_announcement : in.swiggy.android.dls.p.removed_from_favorites_announcement);
                string.getClass();
                favImage.getClass();
                Function0 function0 = cVar.f44038d;
                if (function0 != null) {
                    favImage.announceForAccessibility((CharSequence) function0.invoke());
                } else {
                    favImage.announceForAccessibility(string);
                }
            }
        }
    }

    public final void setRestoLoadingState(@NotNull RestoNetworkState state) {
        state.getClass();
        int i2 = x.f81920a[state.ordinal()];
        c2 c2Var = this.f81838a;
        if (i2 == 1) {
            c2Var.P.setClickable(false);
            getFavImage().setClickable(false);
            setOuterItemsAlpha(0.3f);
            c2Var.O.setVisibility(8);
            c2Var.Q.setVisibility(0);
            if (this.f81848l) {
                N(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp));
                return;
            }
            return;
        }
        if (i2 != 2) {
            androidx.work.impl.model.p.j();
            return;
        }
        c2Var.P.setClickable(true);
        getFavImage().setClickable(true);
        setOuterItemsAlpha(1.0f);
        c2Var.Q.setVisibility(8);
        c2Var.O.setVisibility(0);
        if (this.f81848l) {
            N(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp));
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public m m404getDataModel() {
        return this.b;
    }
}
