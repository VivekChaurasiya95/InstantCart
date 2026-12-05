package in.swiggy.dls.componentkit.orderTracking.orderStatus;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Property;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.d0;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.referral.y;
import in.swiggy.android.track.v4.viewmodels.widgetvm.z;
import in.swiggy.android.widget.dish.compose.v;
import in.swiggy.android.widget_instamart_item.databinding.b0;
import in.swiggy.dls.componentkit.databinding.m2;
import in.swiggy.dls.componentkit.databinding.w0;
import in.swiggy.dls.componentkit.orderTracking.DlsCkCancelOrderProgressView;
import in.swiggy.dls.componentkit.util.DlsWordEllipsisTextView;
import in.swiggy.dls.componentkit.view.BlockTouchFrameLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0017\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B%\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0015R$\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u0011R\u001a\u0010!\u001a\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\"\u0010'\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\u0015R(\u0010.\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R(\u00101\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-R\"\u00105\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u0010#\u001a\u0004\b3\u0010%\"\u0004\b4\u0010\u0015R\"\u00109\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b6\u0010#\u001a\u0004\b7\u0010%\"\u0004\b8\u0010\u0015R\u0017\u0010?\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010E\u001a\u00020@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010K\u001a\u00020F8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010HR\u0014\u0010M\u001a\u00020F8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010HR\u0014\u0010O\u001a\u00020F8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010HR\u0014\u0010Q\u001a\u00020F8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010HR\u0014\u0010S\u001a\u00020F8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010HR\u0014\u0010U\u001a\u00020F8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010H¨\u0006V"}, d2 = {"Lin/swiggy/dls/componentkit/orderTracking/orderStatus/OrderTrackingStatusCardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/orderTracking/orderStatus/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDataModel", "()Lin/swiggy/dls/componentkit/orderTracking/orderStatus/b;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/orderTracking/orderStatus/b;)V", "", "visible", "setDividerVisibility", "(Z)V", "isOtgStampPresent", "setupOtgStampPlaceHolderVisibility", "a", "Lin/swiggy/dls/componentkit/orderTracking/orderStatus/b;", "getModel", "setModel", "Lin/swiggy/dls/componentkit/databinding/w0;", "b", "Lin/swiggy/dls/componentkit/databinding/w0;", "getBinding$dls_component_kit", "()Lin/swiggy/dls/componentkit/databinding/w0;", CLConstants.CRED_TYPE_BINDING, "B", "Z", "isSecondaryCTAPillExpandAnimating$dls_component_kit", "()Z", "setSecondaryCTAPillExpandAnimating$dls_component_kit", "isSecondaryCTAPillExpandAnimating", "Lin/swiggy/dls/componentkit/databinding/m2;", "value", "H", "Lin/swiggy/dls/componentkit/databinding/m2;", "getSecondaryCtaPillBinding", "()Lin/swiggy/dls/componentkit/databinding/m2;", "secondaryCtaPillBinding", "I", "getMinimizedSecondaryCtaPillBinding", "minimizedSecondaryCtaPillBinding", "J", "isMinimized$dls_component_kit", "setMinimized$dls_component_kit", "isMinimized", "K", "isSetDataModelFromMinimized$dls_component_kit", "setSetDataModelFromMinimized$dls_component_kit", "isSetDataModelFromMinimized", "Landroid/widget/FrameLayout;", "L", "Landroid/widget/FrameLayout;", "getMiniMapHolder", "()Landroid/widget/FrameLayout;", "miniMapHolder", "Landroid/widget/ImageView;", "M", "Landroid/widget/ImageView;", "getMiniMapExpandIcon", "()Landroid/widget/ImageView;", "miniMapExpandIcon", "Landroid/view/ViewStub;", "getSecondaryCtaPillStub$dls_component_kit", "()Landroid/view/ViewStub;", "secondaryCtaPillStub", "getMinimizedSecondaryCtaPillStub$dls_component_kit", "minimizedSecondaryCtaPillStub", "getRatingViewStub", "ratingViewStub", "getRatingItemsRowStub", "ratingItemsRowStub", "getModifyOrderStub", "modifyOrderStub", "getExpressLottieContainer", "expressLottieContainer", "getExpressSlaPill", "expressSlaPill", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class OrderTrackingStatusCardView extends ConstraintLayout {
    public static final /* synthetic */ int N = 0;
    public boolean A;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public boolean isSecondaryCTAPillExpandAnimating;
    public in.swiggy.android.commonsui.ui.databinding.j C;
    public DlsCkRatingItemsRow D;
    public in.swiggy.android.dls.databinding.h E;
    public in.swiggy.android.blpathways.databinding.h F;
    public b0 G;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public m2 secondaryCtaPillBinding;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public m2 minimizedSecondaryCtaPillBinding;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public boolean isMinimized;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public boolean isSetDataModelFromMinimized;
    public final BlockTouchFrameLayout L;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final ImageView miniMapExpandIcon;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public b model;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final w0 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f81250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f81251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f81252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f81253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f81254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f81255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f81256i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f81257j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f81258k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f81259l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f81260m;
    public final int n;
    public final int o;
    public Drawable p;
    public String q;
    public Drawable r;
    public String s;
    public Drawable t;
    public Drawable u;
    public String v;
    public String w;
    public Drawable x;
    public String y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderTrackingStatusCardView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, OrderTrackingStatusCardView$binding$1.b);
        aVarO.getClass();
        w0 w0Var = (w0) aVarO;
        this.binding = w0Var;
        View view = w0Var.f80776a;
        this.f81250c = view.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_20dp);
        this.f81251d = view.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_10dp);
        this.f81252e = view.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
        this.f81253f = view.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_34dp);
        this.f81254g = view.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_28dp);
        this.f81255h = view.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_36dp);
        this.f81256i = view.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_60dp);
        this.f81257j = view.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_70dp);
        this.f81258k = view.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_20dp);
        this.f81259l = a0.l(-1, -1);
        this.f81260m = getResources().getDimensionPixelOffset(in.swiggy.dls.componentkit.e.dls_ck_dimen_20dp);
        this.n = getResources().getDimensionPixelOffset(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
        this.o = view.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
        this.L = w0Var.x;
        this.miniMapExpandIcon = w0Var.w;
        setBackgroundResource(in.swiggy.dls.componentkit.f.dls_ck_status_card_bg);
        androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e(-1, -2);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(in.swiggy.android.dls.h.spacing_medium);
        eVar.setMargins(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
        view.setLayoutParams(eVar);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineSpotShadowColor(context.getColor(in.swiggy.android.dls.g.slate100));
        }
        final int i3 = 0;
        setClipChildren(false);
        setClipToPadding(false);
        getRatingViewStub().setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.p
            public final /* synthetic */ OrderTrackingStatusCardView b;

            {
                this.b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view2) {
                View viewU;
                View viewU2;
                int i4 = i3;
                OrderTrackingStatusCardView orderTrackingStatusCardView = this.b;
                switch (i4) {
                    case 0:
                        int i5 = OrderTrackingStatusCardView.N;
                        LinearLayout linearLayout = (LinearLayout) view2;
                        int i6 = in.swiggy.dls.componentkit.g.star_1;
                        ImageView imageView = (ImageView) com.facebook.appevents.c.u(view2, i6);
                        if (imageView != null) {
                            i6 = in.swiggy.dls.componentkit.g.star_2;
                            ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(view2, i6);
                            if (imageView2 != null) {
                                i6 = in.swiggy.dls.componentkit.g.star_3;
                                ImageView imageView3 = (ImageView) com.facebook.appevents.c.u(view2, i6);
                                if (imageView3 != null) {
                                    i6 = in.swiggy.dls.componentkit.g.star_4;
                                    ImageView imageView4 = (ImageView) com.facebook.appevents.c.u(view2, i6);
                                    if (imageView4 != null) {
                                        i6 = in.swiggy.dls.componentkit.g.star_5;
                                        ImageView imageView5 = (ImageView) com.facebook.appevents.c.u(view2, i6);
                                        if (imageView5 != null) {
                                            orderTrackingStatusCardView.C = new in.swiggy.android.commonsui.ui.databinding.j(linearLayout, imageView, imageView2, imageView3, imageView4, imageView5, 4);
                                        }
                                    }
                                }
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i6)));
                        break;
                    case 1:
                        int i7 = OrderTrackingStatusCardView.N;
                        view2.getClass();
                        orderTrackingStatusCardView.D = (DlsCkRatingItemsRow) view2;
                        break;
                    case 2:
                        int i8 = OrderTrackingStatusCardView.N;
                        FrameLayout frameLayout = (FrameLayout) view2;
                        int i9 = in.swiggy.dls.componentkit.g.modify_order_text;
                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(view2, i9);
                        if (dlsTextView != null) {
                            i9 = in.swiggy.dls.componentkit.g.small_timer_progress;
                            DlsCkCancelOrderProgressView dlsCkCancelOrderProgressView = (DlsCkCancelOrderProgressView) com.facebook.appevents.c.u(view2, i9);
                            if (dlsCkCancelOrderProgressView != null) {
                                orderTrackingStatusCardView.E = new in.swiggy.android.dls.databinding.h((ViewGroup) frameLayout, (Object) frameLayout, (View) dlsTextView, (View) dlsCkCancelOrderProgressView, 10);
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i9)));
                        break;
                    case 3:
                        int i10 = OrderTrackingStatusCardView.N;
                        int i11 = in.swiggy.dls.componentkit.g.express_lottie_animation;
                        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(view2, i11);
                        if (dLSLottieAnimationView == null) {
                            com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i11)));
                        } else {
                            orderTrackingStatusCardView.F = new in.swiggy.android.blpathways.databinding.h((FrameLayout) view2, dLSLottieAnimationView);
                        }
                        break;
                    case 4:
                        int i12 = OrderTrackingStatusCardView.N;
                        int i13 = in.swiggy.dls.componentkit.g.background;
                        View viewU3 = com.facebook.appevents.c.u(view2, i13);
                        if (viewU3 != null) {
                            i13 = in.swiggy.dls.componentkit.g.eta_time;
                            SlaTextSwitcher slaTextSwitcher = (SlaTextSwitcher) com.facebook.appevents.c.u(view2, i13);
                            if (slaTextSwitcher != null) {
                                i13 = in.swiggy.dls.componentkit.g.eta_unit;
                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(view2, i13);
                                if (dlsTextView2 != null && (viewU = com.facebook.appevents.c.u(view2, (i13 = in.swiggy.dls.componentkit.g.foreground))) != null) {
                                    i13 = in.swiggy.dls.componentkit.g.header;
                                    LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(view2, i13);
                                    if (linearLayout2 != null) {
                                        i13 = in.swiggy.dls.componentkit.g.header_image;
                                        ImageView imageView6 = (ImageView) com.facebook.appevents.c.u(view2, i13);
                                        if (imageView6 != null && (viewU2 = com.facebook.appevents.c.u(view2, (i13 = in.swiggy.dls.componentkit.g.shimmer_view))) != null) {
                                            MotionLayout motionLayout = (MotionLayout) view2;
                                            orderTrackingStatusCardView.G = new b0(motionLayout, viewU3, slaTextSwitcher, dlsTextView2, viewU, linearLayout2, imageView6, viewU2, motionLayout);
                                        }
                                    }
                                }
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i13)));
                        break;
                    case 5:
                        int i14 = OrderTrackingStatusCardView.N;
                        orderTrackingStatusCardView.secondaryCtaPillBinding = m2.a(view2);
                        break;
                    default:
                        int i15 = OrderTrackingStatusCardView.N;
                        orderTrackingStatusCardView.minimizedSecondaryCtaPillBinding = m2.a(view2);
                        break;
                }
            }
        });
        final int i4 = 1;
        getRatingItemsRowStub().setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.p
            public final /* synthetic */ OrderTrackingStatusCardView b;

            {
                this.b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view2) {
                View viewU;
                View viewU2;
                int i5 = i4;
                OrderTrackingStatusCardView orderTrackingStatusCardView = this.b;
                switch (i5) {
                    case 0:
                        int i6 = OrderTrackingStatusCardView.N;
                        LinearLayout linearLayout = (LinearLayout) view2;
                        int i7 = in.swiggy.dls.componentkit.g.star_1;
                        ImageView imageView = (ImageView) com.facebook.appevents.c.u(view2, i7);
                        if (imageView != null) {
                            i7 = in.swiggy.dls.componentkit.g.star_2;
                            ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(view2, i7);
                            if (imageView2 != null) {
                                i7 = in.swiggy.dls.componentkit.g.star_3;
                                ImageView imageView3 = (ImageView) com.facebook.appevents.c.u(view2, i7);
                                if (imageView3 != null) {
                                    i7 = in.swiggy.dls.componentkit.g.star_4;
                                    ImageView imageView4 = (ImageView) com.facebook.appevents.c.u(view2, i7);
                                    if (imageView4 != null) {
                                        i7 = in.swiggy.dls.componentkit.g.star_5;
                                        ImageView imageView5 = (ImageView) com.facebook.appevents.c.u(view2, i7);
                                        if (imageView5 != null) {
                                            orderTrackingStatusCardView.C = new in.swiggy.android.commonsui.ui.databinding.j(linearLayout, imageView, imageView2, imageView3, imageView4, imageView5, 4);
                                        }
                                    }
                                }
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i7)));
                        break;
                    case 1:
                        int i8 = OrderTrackingStatusCardView.N;
                        view2.getClass();
                        orderTrackingStatusCardView.D = (DlsCkRatingItemsRow) view2;
                        break;
                    case 2:
                        int i9 = OrderTrackingStatusCardView.N;
                        FrameLayout frameLayout = (FrameLayout) view2;
                        int i10 = in.swiggy.dls.componentkit.g.modify_order_text;
                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(view2, i10);
                        if (dlsTextView != null) {
                            i10 = in.swiggy.dls.componentkit.g.small_timer_progress;
                            DlsCkCancelOrderProgressView dlsCkCancelOrderProgressView = (DlsCkCancelOrderProgressView) com.facebook.appevents.c.u(view2, i10);
                            if (dlsCkCancelOrderProgressView != null) {
                                orderTrackingStatusCardView.E = new in.swiggy.android.dls.databinding.h((ViewGroup) frameLayout, (Object) frameLayout, (View) dlsTextView, (View) dlsCkCancelOrderProgressView, 10);
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i10)));
                        break;
                    case 3:
                        int i11 = OrderTrackingStatusCardView.N;
                        int i12 = in.swiggy.dls.componentkit.g.express_lottie_animation;
                        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(view2, i12);
                        if (dLSLottieAnimationView == null) {
                            com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i12)));
                        } else {
                            orderTrackingStatusCardView.F = new in.swiggy.android.blpathways.databinding.h((FrameLayout) view2, dLSLottieAnimationView);
                        }
                        break;
                    case 4:
                        int i13 = OrderTrackingStatusCardView.N;
                        int i14 = in.swiggy.dls.componentkit.g.background;
                        View viewU3 = com.facebook.appevents.c.u(view2, i14);
                        if (viewU3 != null) {
                            i14 = in.swiggy.dls.componentkit.g.eta_time;
                            SlaTextSwitcher slaTextSwitcher = (SlaTextSwitcher) com.facebook.appevents.c.u(view2, i14);
                            if (slaTextSwitcher != null) {
                                i14 = in.swiggy.dls.componentkit.g.eta_unit;
                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(view2, i14);
                                if (dlsTextView2 != null && (viewU = com.facebook.appevents.c.u(view2, (i14 = in.swiggy.dls.componentkit.g.foreground))) != null) {
                                    i14 = in.swiggy.dls.componentkit.g.header;
                                    LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(view2, i14);
                                    if (linearLayout2 != null) {
                                        i14 = in.swiggy.dls.componentkit.g.header_image;
                                        ImageView imageView6 = (ImageView) com.facebook.appevents.c.u(view2, i14);
                                        if (imageView6 != null && (viewU2 = com.facebook.appevents.c.u(view2, (i14 = in.swiggy.dls.componentkit.g.shimmer_view))) != null) {
                                            MotionLayout motionLayout = (MotionLayout) view2;
                                            orderTrackingStatusCardView.G = new b0(motionLayout, viewU3, slaTextSwitcher, dlsTextView2, viewU, linearLayout2, imageView6, viewU2, motionLayout);
                                        }
                                    }
                                }
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i14)));
                        break;
                    case 5:
                        int i15 = OrderTrackingStatusCardView.N;
                        orderTrackingStatusCardView.secondaryCtaPillBinding = m2.a(view2);
                        break;
                    default:
                        int i16 = OrderTrackingStatusCardView.N;
                        orderTrackingStatusCardView.minimizedSecondaryCtaPillBinding = m2.a(view2);
                        break;
                }
            }
        });
        final int i5 = 2;
        getModifyOrderStub().setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.p
            public final /* synthetic */ OrderTrackingStatusCardView b;

            {
                this.b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view2) {
                View viewU;
                View viewU2;
                int i6 = i5;
                OrderTrackingStatusCardView orderTrackingStatusCardView = this.b;
                switch (i6) {
                    case 0:
                        int i7 = OrderTrackingStatusCardView.N;
                        LinearLayout linearLayout = (LinearLayout) view2;
                        int i8 = in.swiggy.dls.componentkit.g.star_1;
                        ImageView imageView = (ImageView) com.facebook.appevents.c.u(view2, i8);
                        if (imageView != null) {
                            i8 = in.swiggy.dls.componentkit.g.star_2;
                            ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(view2, i8);
                            if (imageView2 != null) {
                                i8 = in.swiggy.dls.componentkit.g.star_3;
                                ImageView imageView3 = (ImageView) com.facebook.appevents.c.u(view2, i8);
                                if (imageView3 != null) {
                                    i8 = in.swiggy.dls.componentkit.g.star_4;
                                    ImageView imageView4 = (ImageView) com.facebook.appevents.c.u(view2, i8);
                                    if (imageView4 != null) {
                                        i8 = in.swiggy.dls.componentkit.g.star_5;
                                        ImageView imageView5 = (ImageView) com.facebook.appevents.c.u(view2, i8);
                                        if (imageView5 != null) {
                                            orderTrackingStatusCardView.C = new in.swiggy.android.commonsui.ui.databinding.j(linearLayout, imageView, imageView2, imageView3, imageView4, imageView5, 4);
                                        }
                                    }
                                }
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i8)));
                        break;
                    case 1:
                        int i9 = OrderTrackingStatusCardView.N;
                        view2.getClass();
                        orderTrackingStatusCardView.D = (DlsCkRatingItemsRow) view2;
                        break;
                    case 2:
                        int i10 = OrderTrackingStatusCardView.N;
                        FrameLayout frameLayout = (FrameLayout) view2;
                        int i11 = in.swiggy.dls.componentkit.g.modify_order_text;
                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(view2, i11);
                        if (dlsTextView != null) {
                            i11 = in.swiggy.dls.componentkit.g.small_timer_progress;
                            DlsCkCancelOrderProgressView dlsCkCancelOrderProgressView = (DlsCkCancelOrderProgressView) com.facebook.appevents.c.u(view2, i11);
                            if (dlsCkCancelOrderProgressView != null) {
                                orderTrackingStatusCardView.E = new in.swiggy.android.dls.databinding.h((ViewGroup) frameLayout, (Object) frameLayout, (View) dlsTextView, (View) dlsCkCancelOrderProgressView, 10);
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i11)));
                        break;
                    case 3:
                        int i12 = OrderTrackingStatusCardView.N;
                        int i13 = in.swiggy.dls.componentkit.g.express_lottie_animation;
                        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(view2, i13);
                        if (dLSLottieAnimationView == null) {
                            com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i13)));
                        } else {
                            orderTrackingStatusCardView.F = new in.swiggy.android.blpathways.databinding.h((FrameLayout) view2, dLSLottieAnimationView);
                        }
                        break;
                    case 4:
                        int i14 = OrderTrackingStatusCardView.N;
                        int i15 = in.swiggy.dls.componentkit.g.background;
                        View viewU3 = com.facebook.appevents.c.u(view2, i15);
                        if (viewU3 != null) {
                            i15 = in.swiggy.dls.componentkit.g.eta_time;
                            SlaTextSwitcher slaTextSwitcher = (SlaTextSwitcher) com.facebook.appevents.c.u(view2, i15);
                            if (slaTextSwitcher != null) {
                                i15 = in.swiggy.dls.componentkit.g.eta_unit;
                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(view2, i15);
                                if (dlsTextView2 != null && (viewU = com.facebook.appevents.c.u(view2, (i15 = in.swiggy.dls.componentkit.g.foreground))) != null) {
                                    i15 = in.swiggy.dls.componentkit.g.header;
                                    LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(view2, i15);
                                    if (linearLayout2 != null) {
                                        i15 = in.swiggy.dls.componentkit.g.header_image;
                                        ImageView imageView6 = (ImageView) com.facebook.appevents.c.u(view2, i15);
                                        if (imageView6 != null && (viewU2 = com.facebook.appevents.c.u(view2, (i15 = in.swiggy.dls.componentkit.g.shimmer_view))) != null) {
                                            MotionLayout motionLayout = (MotionLayout) view2;
                                            orderTrackingStatusCardView.G = new b0(motionLayout, viewU3, slaTextSwitcher, dlsTextView2, viewU, linearLayout2, imageView6, viewU2, motionLayout);
                                        }
                                    }
                                }
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i15)));
                        break;
                    case 5:
                        int i16 = OrderTrackingStatusCardView.N;
                        orderTrackingStatusCardView.secondaryCtaPillBinding = m2.a(view2);
                        break;
                    default:
                        int i17 = OrderTrackingStatusCardView.N;
                        orderTrackingStatusCardView.minimizedSecondaryCtaPillBinding = m2.a(view2);
                        break;
                }
            }
        });
        final int i6 = 3;
        getExpressLottieContainer().setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.p
            public final /* synthetic */ OrderTrackingStatusCardView b;

            {
                this.b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view2) {
                View viewU;
                View viewU2;
                int i7 = i6;
                OrderTrackingStatusCardView orderTrackingStatusCardView = this.b;
                switch (i7) {
                    case 0:
                        int i8 = OrderTrackingStatusCardView.N;
                        LinearLayout linearLayout = (LinearLayout) view2;
                        int i9 = in.swiggy.dls.componentkit.g.star_1;
                        ImageView imageView = (ImageView) com.facebook.appevents.c.u(view2, i9);
                        if (imageView != null) {
                            i9 = in.swiggy.dls.componentkit.g.star_2;
                            ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(view2, i9);
                            if (imageView2 != null) {
                                i9 = in.swiggy.dls.componentkit.g.star_3;
                                ImageView imageView3 = (ImageView) com.facebook.appevents.c.u(view2, i9);
                                if (imageView3 != null) {
                                    i9 = in.swiggy.dls.componentkit.g.star_4;
                                    ImageView imageView4 = (ImageView) com.facebook.appevents.c.u(view2, i9);
                                    if (imageView4 != null) {
                                        i9 = in.swiggy.dls.componentkit.g.star_5;
                                        ImageView imageView5 = (ImageView) com.facebook.appevents.c.u(view2, i9);
                                        if (imageView5 != null) {
                                            orderTrackingStatusCardView.C = new in.swiggy.android.commonsui.ui.databinding.j(linearLayout, imageView, imageView2, imageView3, imageView4, imageView5, 4);
                                        }
                                    }
                                }
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i9)));
                        break;
                    case 1:
                        int i10 = OrderTrackingStatusCardView.N;
                        view2.getClass();
                        orderTrackingStatusCardView.D = (DlsCkRatingItemsRow) view2;
                        break;
                    case 2:
                        int i11 = OrderTrackingStatusCardView.N;
                        FrameLayout frameLayout = (FrameLayout) view2;
                        int i12 = in.swiggy.dls.componentkit.g.modify_order_text;
                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(view2, i12);
                        if (dlsTextView != null) {
                            i12 = in.swiggy.dls.componentkit.g.small_timer_progress;
                            DlsCkCancelOrderProgressView dlsCkCancelOrderProgressView = (DlsCkCancelOrderProgressView) com.facebook.appevents.c.u(view2, i12);
                            if (dlsCkCancelOrderProgressView != null) {
                                orderTrackingStatusCardView.E = new in.swiggy.android.dls.databinding.h((ViewGroup) frameLayout, (Object) frameLayout, (View) dlsTextView, (View) dlsCkCancelOrderProgressView, 10);
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i12)));
                        break;
                    case 3:
                        int i13 = OrderTrackingStatusCardView.N;
                        int i14 = in.swiggy.dls.componentkit.g.express_lottie_animation;
                        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(view2, i14);
                        if (dLSLottieAnimationView == null) {
                            com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i14)));
                        } else {
                            orderTrackingStatusCardView.F = new in.swiggy.android.blpathways.databinding.h((FrameLayout) view2, dLSLottieAnimationView);
                        }
                        break;
                    case 4:
                        int i15 = OrderTrackingStatusCardView.N;
                        int i16 = in.swiggy.dls.componentkit.g.background;
                        View viewU3 = com.facebook.appevents.c.u(view2, i16);
                        if (viewU3 != null) {
                            i16 = in.swiggy.dls.componentkit.g.eta_time;
                            SlaTextSwitcher slaTextSwitcher = (SlaTextSwitcher) com.facebook.appevents.c.u(view2, i16);
                            if (slaTextSwitcher != null) {
                                i16 = in.swiggy.dls.componentkit.g.eta_unit;
                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(view2, i16);
                                if (dlsTextView2 != null && (viewU = com.facebook.appevents.c.u(view2, (i16 = in.swiggy.dls.componentkit.g.foreground))) != null) {
                                    i16 = in.swiggy.dls.componentkit.g.header;
                                    LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(view2, i16);
                                    if (linearLayout2 != null) {
                                        i16 = in.swiggy.dls.componentkit.g.header_image;
                                        ImageView imageView6 = (ImageView) com.facebook.appevents.c.u(view2, i16);
                                        if (imageView6 != null && (viewU2 = com.facebook.appevents.c.u(view2, (i16 = in.swiggy.dls.componentkit.g.shimmer_view))) != null) {
                                            MotionLayout motionLayout = (MotionLayout) view2;
                                            orderTrackingStatusCardView.G = new b0(motionLayout, viewU3, slaTextSwitcher, dlsTextView2, viewU, linearLayout2, imageView6, viewU2, motionLayout);
                                        }
                                    }
                                }
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i16)));
                        break;
                    case 5:
                        int i17 = OrderTrackingStatusCardView.N;
                        orderTrackingStatusCardView.secondaryCtaPillBinding = m2.a(view2);
                        break;
                    default:
                        int i18 = OrderTrackingStatusCardView.N;
                        orderTrackingStatusCardView.minimizedSecondaryCtaPillBinding = m2.a(view2);
                        break;
                }
            }
        });
        final int i7 = 4;
        getExpressSlaPill().setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.p
            public final /* synthetic */ OrderTrackingStatusCardView b;

            {
                this.b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view2) {
                View viewU;
                View viewU2;
                int i8 = i7;
                OrderTrackingStatusCardView orderTrackingStatusCardView = this.b;
                switch (i8) {
                    case 0:
                        int i9 = OrderTrackingStatusCardView.N;
                        LinearLayout linearLayout = (LinearLayout) view2;
                        int i10 = in.swiggy.dls.componentkit.g.star_1;
                        ImageView imageView = (ImageView) com.facebook.appevents.c.u(view2, i10);
                        if (imageView != null) {
                            i10 = in.swiggy.dls.componentkit.g.star_2;
                            ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(view2, i10);
                            if (imageView2 != null) {
                                i10 = in.swiggy.dls.componentkit.g.star_3;
                                ImageView imageView3 = (ImageView) com.facebook.appevents.c.u(view2, i10);
                                if (imageView3 != null) {
                                    i10 = in.swiggy.dls.componentkit.g.star_4;
                                    ImageView imageView4 = (ImageView) com.facebook.appevents.c.u(view2, i10);
                                    if (imageView4 != null) {
                                        i10 = in.swiggy.dls.componentkit.g.star_5;
                                        ImageView imageView5 = (ImageView) com.facebook.appevents.c.u(view2, i10);
                                        if (imageView5 != null) {
                                            orderTrackingStatusCardView.C = new in.swiggy.android.commonsui.ui.databinding.j(linearLayout, imageView, imageView2, imageView3, imageView4, imageView5, 4);
                                        }
                                    }
                                }
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i10)));
                        break;
                    case 1:
                        int i11 = OrderTrackingStatusCardView.N;
                        view2.getClass();
                        orderTrackingStatusCardView.D = (DlsCkRatingItemsRow) view2;
                        break;
                    case 2:
                        int i12 = OrderTrackingStatusCardView.N;
                        FrameLayout frameLayout = (FrameLayout) view2;
                        int i13 = in.swiggy.dls.componentkit.g.modify_order_text;
                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(view2, i13);
                        if (dlsTextView != null) {
                            i13 = in.swiggy.dls.componentkit.g.small_timer_progress;
                            DlsCkCancelOrderProgressView dlsCkCancelOrderProgressView = (DlsCkCancelOrderProgressView) com.facebook.appevents.c.u(view2, i13);
                            if (dlsCkCancelOrderProgressView != null) {
                                orderTrackingStatusCardView.E = new in.swiggy.android.dls.databinding.h((ViewGroup) frameLayout, (Object) frameLayout, (View) dlsTextView, (View) dlsCkCancelOrderProgressView, 10);
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i13)));
                        break;
                    case 3:
                        int i14 = OrderTrackingStatusCardView.N;
                        int i15 = in.swiggy.dls.componentkit.g.express_lottie_animation;
                        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(view2, i15);
                        if (dLSLottieAnimationView == null) {
                            com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i15)));
                        } else {
                            orderTrackingStatusCardView.F = new in.swiggy.android.blpathways.databinding.h((FrameLayout) view2, dLSLottieAnimationView);
                        }
                        break;
                    case 4:
                        int i16 = OrderTrackingStatusCardView.N;
                        int i17 = in.swiggy.dls.componentkit.g.background;
                        View viewU3 = com.facebook.appevents.c.u(view2, i17);
                        if (viewU3 != null) {
                            i17 = in.swiggy.dls.componentkit.g.eta_time;
                            SlaTextSwitcher slaTextSwitcher = (SlaTextSwitcher) com.facebook.appevents.c.u(view2, i17);
                            if (slaTextSwitcher != null) {
                                i17 = in.swiggy.dls.componentkit.g.eta_unit;
                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(view2, i17);
                                if (dlsTextView2 != null && (viewU = com.facebook.appevents.c.u(view2, (i17 = in.swiggy.dls.componentkit.g.foreground))) != null) {
                                    i17 = in.swiggy.dls.componentkit.g.header;
                                    LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(view2, i17);
                                    if (linearLayout2 != null) {
                                        i17 = in.swiggy.dls.componentkit.g.header_image;
                                        ImageView imageView6 = (ImageView) com.facebook.appevents.c.u(view2, i17);
                                        if (imageView6 != null && (viewU2 = com.facebook.appevents.c.u(view2, (i17 = in.swiggy.dls.componentkit.g.shimmer_view))) != null) {
                                            MotionLayout motionLayout = (MotionLayout) view2;
                                            orderTrackingStatusCardView.G = new b0(motionLayout, viewU3, slaTextSwitcher, dlsTextView2, viewU, linearLayout2, imageView6, viewU2, motionLayout);
                                        }
                                    }
                                }
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i17)));
                        break;
                    case 5:
                        int i18 = OrderTrackingStatusCardView.N;
                        orderTrackingStatusCardView.secondaryCtaPillBinding = m2.a(view2);
                        break;
                    default:
                        int i19 = OrderTrackingStatusCardView.N;
                        orderTrackingStatusCardView.minimizedSecondaryCtaPillBinding = m2.a(view2);
                        break;
                }
            }
        });
        final int i8 = 5;
        getSecondaryCtaPillStub$dls_component_kit().setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.p
            public final /* synthetic */ OrderTrackingStatusCardView b;

            {
                this.b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view2) {
                View viewU;
                View viewU2;
                int i9 = i8;
                OrderTrackingStatusCardView orderTrackingStatusCardView = this.b;
                switch (i9) {
                    case 0:
                        int i10 = OrderTrackingStatusCardView.N;
                        LinearLayout linearLayout = (LinearLayout) view2;
                        int i11 = in.swiggy.dls.componentkit.g.star_1;
                        ImageView imageView = (ImageView) com.facebook.appevents.c.u(view2, i11);
                        if (imageView != null) {
                            i11 = in.swiggy.dls.componentkit.g.star_2;
                            ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(view2, i11);
                            if (imageView2 != null) {
                                i11 = in.swiggy.dls.componentkit.g.star_3;
                                ImageView imageView3 = (ImageView) com.facebook.appevents.c.u(view2, i11);
                                if (imageView3 != null) {
                                    i11 = in.swiggy.dls.componentkit.g.star_4;
                                    ImageView imageView4 = (ImageView) com.facebook.appevents.c.u(view2, i11);
                                    if (imageView4 != null) {
                                        i11 = in.swiggy.dls.componentkit.g.star_5;
                                        ImageView imageView5 = (ImageView) com.facebook.appevents.c.u(view2, i11);
                                        if (imageView5 != null) {
                                            orderTrackingStatusCardView.C = new in.swiggy.android.commonsui.ui.databinding.j(linearLayout, imageView, imageView2, imageView3, imageView4, imageView5, 4);
                                        }
                                    }
                                }
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i11)));
                        break;
                    case 1:
                        int i12 = OrderTrackingStatusCardView.N;
                        view2.getClass();
                        orderTrackingStatusCardView.D = (DlsCkRatingItemsRow) view2;
                        break;
                    case 2:
                        int i13 = OrderTrackingStatusCardView.N;
                        FrameLayout frameLayout = (FrameLayout) view2;
                        int i14 = in.swiggy.dls.componentkit.g.modify_order_text;
                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(view2, i14);
                        if (dlsTextView != null) {
                            i14 = in.swiggy.dls.componentkit.g.small_timer_progress;
                            DlsCkCancelOrderProgressView dlsCkCancelOrderProgressView = (DlsCkCancelOrderProgressView) com.facebook.appevents.c.u(view2, i14);
                            if (dlsCkCancelOrderProgressView != null) {
                                orderTrackingStatusCardView.E = new in.swiggy.android.dls.databinding.h((ViewGroup) frameLayout, (Object) frameLayout, (View) dlsTextView, (View) dlsCkCancelOrderProgressView, 10);
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i14)));
                        break;
                    case 3:
                        int i15 = OrderTrackingStatusCardView.N;
                        int i16 = in.swiggy.dls.componentkit.g.express_lottie_animation;
                        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(view2, i16);
                        if (dLSLottieAnimationView == null) {
                            com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i16)));
                        } else {
                            orderTrackingStatusCardView.F = new in.swiggy.android.blpathways.databinding.h((FrameLayout) view2, dLSLottieAnimationView);
                        }
                        break;
                    case 4:
                        int i17 = OrderTrackingStatusCardView.N;
                        int i18 = in.swiggy.dls.componentkit.g.background;
                        View viewU3 = com.facebook.appevents.c.u(view2, i18);
                        if (viewU3 != null) {
                            i18 = in.swiggy.dls.componentkit.g.eta_time;
                            SlaTextSwitcher slaTextSwitcher = (SlaTextSwitcher) com.facebook.appevents.c.u(view2, i18);
                            if (slaTextSwitcher != null) {
                                i18 = in.swiggy.dls.componentkit.g.eta_unit;
                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(view2, i18);
                                if (dlsTextView2 != null && (viewU = com.facebook.appevents.c.u(view2, (i18 = in.swiggy.dls.componentkit.g.foreground))) != null) {
                                    i18 = in.swiggy.dls.componentkit.g.header;
                                    LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(view2, i18);
                                    if (linearLayout2 != null) {
                                        i18 = in.swiggy.dls.componentkit.g.header_image;
                                        ImageView imageView6 = (ImageView) com.facebook.appevents.c.u(view2, i18);
                                        if (imageView6 != null && (viewU2 = com.facebook.appevents.c.u(view2, (i18 = in.swiggy.dls.componentkit.g.shimmer_view))) != null) {
                                            MotionLayout motionLayout = (MotionLayout) view2;
                                            orderTrackingStatusCardView.G = new b0(motionLayout, viewU3, slaTextSwitcher, dlsTextView2, viewU, linearLayout2, imageView6, viewU2, motionLayout);
                                        }
                                    }
                                }
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i18)));
                        break;
                    case 5:
                        int i19 = OrderTrackingStatusCardView.N;
                        orderTrackingStatusCardView.secondaryCtaPillBinding = m2.a(view2);
                        break;
                    default:
                        int i110 = OrderTrackingStatusCardView.N;
                        orderTrackingStatusCardView.minimizedSecondaryCtaPillBinding = m2.a(view2);
                        break;
                }
            }
        });
        final int i9 = 6;
        getMinimizedSecondaryCtaPillStub$dls_component_kit().setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.p
            public final /* synthetic */ OrderTrackingStatusCardView b;

            {
                this.b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view2) {
                View viewU;
                View viewU2;
                int i10 = i9;
                OrderTrackingStatusCardView orderTrackingStatusCardView = this.b;
                switch (i10) {
                    case 0:
                        int i11 = OrderTrackingStatusCardView.N;
                        LinearLayout linearLayout = (LinearLayout) view2;
                        int i12 = in.swiggy.dls.componentkit.g.star_1;
                        ImageView imageView = (ImageView) com.facebook.appevents.c.u(view2, i12);
                        if (imageView != null) {
                            i12 = in.swiggy.dls.componentkit.g.star_2;
                            ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(view2, i12);
                            if (imageView2 != null) {
                                i12 = in.swiggy.dls.componentkit.g.star_3;
                                ImageView imageView3 = (ImageView) com.facebook.appevents.c.u(view2, i12);
                                if (imageView3 != null) {
                                    i12 = in.swiggy.dls.componentkit.g.star_4;
                                    ImageView imageView4 = (ImageView) com.facebook.appevents.c.u(view2, i12);
                                    if (imageView4 != null) {
                                        i12 = in.swiggy.dls.componentkit.g.star_5;
                                        ImageView imageView5 = (ImageView) com.facebook.appevents.c.u(view2, i12);
                                        if (imageView5 != null) {
                                            orderTrackingStatusCardView.C = new in.swiggy.android.commonsui.ui.databinding.j(linearLayout, imageView, imageView2, imageView3, imageView4, imageView5, 4);
                                        }
                                    }
                                }
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i12)));
                        break;
                    case 1:
                        int i13 = OrderTrackingStatusCardView.N;
                        view2.getClass();
                        orderTrackingStatusCardView.D = (DlsCkRatingItemsRow) view2;
                        break;
                    case 2:
                        int i14 = OrderTrackingStatusCardView.N;
                        FrameLayout frameLayout = (FrameLayout) view2;
                        int i15 = in.swiggy.dls.componentkit.g.modify_order_text;
                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(view2, i15);
                        if (dlsTextView != null) {
                            i15 = in.swiggy.dls.componentkit.g.small_timer_progress;
                            DlsCkCancelOrderProgressView dlsCkCancelOrderProgressView = (DlsCkCancelOrderProgressView) com.facebook.appevents.c.u(view2, i15);
                            if (dlsCkCancelOrderProgressView != null) {
                                orderTrackingStatusCardView.E = new in.swiggy.android.dls.databinding.h((ViewGroup) frameLayout, (Object) frameLayout, (View) dlsTextView, (View) dlsCkCancelOrderProgressView, 10);
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i15)));
                        break;
                    case 3:
                        int i16 = OrderTrackingStatusCardView.N;
                        int i17 = in.swiggy.dls.componentkit.g.express_lottie_animation;
                        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(view2, i17);
                        if (dLSLottieAnimationView == null) {
                            com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i17)));
                        } else {
                            orderTrackingStatusCardView.F = new in.swiggy.android.blpathways.databinding.h((FrameLayout) view2, dLSLottieAnimationView);
                        }
                        break;
                    case 4:
                        int i18 = OrderTrackingStatusCardView.N;
                        int i19 = in.swiggy.dls.componentkit.g.background;
                        View viewU3 = com.facebook.appevents.c.u(view2, i19);
                        if (viewU3 != null) {
                            i19 = in.swiggy.dls.componentkit.g.eta_time;
                            SlaTextSwitcher slaTextSwitcher = (SlaTextSwitcher) com.facebook.appevents.c.u(view2, i19);
                            if (slaTextSwitcher != null) {
                                i19 = in.swiggy.dls.componentkit.g.eta_unit;
                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(view2, i19);
                                if (dlsTextView2 != null && (viewU = com.facebook.appevents.c.u(view2, (i19 = in.swiggy.dls.componentkit.g.foreground))) != null) {
                                    i19 = in.swiggy.dls.componentkit.g.header;
                                    LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(view2, i19);
                                    if (linearLayout2 != null) {
                                        i19 = in.swiggy.dls.componentkit.g.header_image;
                                        ImageView imageView6 = (ImageView) com.facebook.appevents.c.u(view2, i19);
                                        if (imageView6 != null && (viewU2 = com.facebook.appevents.c.u(view2, (i19 = in.swiggy.dls.componentkit.g.shimmer_view))) != null) {
                                            MotionLayout motionLayout = (MotionLayout) view2;
                                            orderTrackingStatusCardView.G = new b0(motionLayout, viewU3, slaTextSwitcher, dlsTextView2, viewU, linearLayout2, imageView6, viewU2, motionLayout);
                                        }
                                    }
                                }
                            }
                        }
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i19)));
                        break;
                    case 5:
                        int i110 = OrderTrackingStatusCardView.N;
                        orderTrackingStatusCardView.secondaryCtaPillBinding = m2.a(view2);
                        break;
                    default:
                        int i111 = OrderTrackingStatusCardView.N;
                        orderTrackingStatusCardView.minimizedSecondaryCtaPillBinding = m2.a(view2);
                        break;
                }
            }
        });
    }

    private final ViewStub getExpressLottieContainer() {
        return this.binding.r;
    }

    private final ViewStub getExpressSlaPill() {
        return this.binding.s;
    }

    private final ViewStub getModifyOrderStub() {
        return this.binding.z;
    }

    private final ViewStub getRatingItemsRowStub() {
        return this.binding.D;
    }

    private final ViewStub getRatingViewStub() {
        return this.binding.E;
    }

    public static in.swiggy.android.dls.span.e r(OrderTrackingStatusCardView orderTrackingStatusCardView, Drawable drawable, Drawable drawable2, in.swiggy.android.dls.span.e eVar, Function1 function1) {
        int dimensionPixelSize = orderTrackingStatusCardView.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
        in.swiggy.android.dls.span.e eVar2 = new in.swiggy.android.dls.span.e();
        Context context = orderTrackingStatusCardView.getContext();
        context.getClass();
        String string = eVar.a(context).toString();
        if (drawable != null) {
            drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            eVar2.d((ImageSpan) function1.invoke(drawable), null, 33);
            eVar2.i(" ");
        }
        eVar2.i(string);
        if (drawable2 != null) {
            eVar2.i(" ");
            drawable2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            eVar2.d((ImageSpan) function1.invoke(drawable2), null, 33);
        }
        return eVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setExpressLottieVisibiltiy$lambda$0(Throwable th) {
    }

    public static /* synthetic */ void y(OrderTrackingStatusCardView orderTrackingStatusCardView, in.swiggy.android.dls.imageloading.e eVar, androidx.compose.foundation.text.contextmenu.provider.d dVar, m2 m2Var) {
        orderTrackingStatusCardView.x(eVar, orderTrackingStatusCardView.f81256i, dVar, m2Var);
    }

    public final int A(in.swiggy.dls.componentkit.orderTracking.orderStatus.models.l lVar, ImageView imageView) {
        lVar.getClass();
        in.swiggy.android.dls.imageloading.e eVar = lVar.f81330a;
        if (eVar == null) {
            return 8;
        }
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        in.swiggy.android.dls.imageloading.h hVar = eVar.b;
        String str = eVar.f45173a;
        int i2 = this.f81258k;
        gVar.a(hVar.b(i2, i2, str), imageView, new in.swiggy.android.commonsui.view.k(imageView));
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: getBinding$dls_component_kit, reason: from getter */
    public final w0 getBinding() {
        return this.binding;
    }

    @NotNull
    public final ImageView getMiniMapExpandIcon() {
        return this.miniMapExpandIcon;
    }

    @NotNull
    public final FrameLayout getMiniMapHolder() {
        return this.L;
    }

    public final m2 getMinimizedSecondaryCtaPillBinding() {
        return this.minimizedSecondaryCtaPillBinding;
    }

    @NotNull
    public final ViewStub getMinimizedSecondaryCtaPillStub$dls_component_kit() {
        return (ViewStub) this.binding.y.p;
    }

    public final b getModel() {
        return this.model;
    }

    public final m2 getSecondaryCtaPillBinding() {
        return this.secondaryCtaPillBinding;
    }

    @NotNull
    public final ViewStub getSecondaryCtaPillStub$dls_component_kit() {
        return this.binding.F;
    }

    public final void m(Function0 function0) {
        w0 w0Var = this.binding;
        w0Var.G.setVisibility(function0 != null ? 0 : 8);
        w0Var.G.setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(18, function0));
    }

    public final void n(in.swiggy.dls.componentkit.lottie.a aVar) {
        if (aVar == null) {
            this.binding.I.setVisibility(8);
            return;
        }
        d0 d0VarK = com.airbnb.lottie.n.k(getContext(), aVar.f80911a);
        int i2 = 0;
        d0VarK.b(new j(this, aVar, i2));
        d0VarK.a(new k(this, i2));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    public final void o(in.swiggy.android.dls.imageloading.e eVar, ImageView imageView, int i2) {
        int dimensionPixelSize;
        int iIntValue;
        if (eVar == null) {
            imageView.setVisibility(8);
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            int i3 = layoutParams.width;
            Integer numValueOf = Integer.valueOf(i3);
            if (i3 <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                dimensionPixelSize = numValueOf.intValue();
            } else {
                dimensionPixelSize = getResources().getDimensionPixelSize(i2);
            }
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(i2);
        }
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        if (layoutParams2 != null) {
            int i4 = layoutParams2.height;
            Integer numValueOf2 = i4 > 0 ? Integer.valueOf(i4) : null;
            if (numValueOf2 != null) {
                iIntValue = numValueOf2.intValue();
            } else {
                iIntValue = dimensionPixelSize;
            }
        } else {
            iIntValue = dimensionPixelSize;
        }
        eVar.f45174c.a(eVar.b.b(iIntValue, dimensionPixelSize, eVar.f45173a), imageView, new in.swiggy.android.commonsui.view.k(imageView));
    }

    public final void p(Drawable drawable, in.swiggy.android.dls.span.e eVar, ImageSpan imageSpan, int i2) {
        Context context = getContext();
        context.getClass();
        SpannableStringBuilder spannableStringBuilderA = eVar.a(context);
        Object[] spans = spannableStringBuilderA.getSpans(0, spannableStringBuilderA.length(), ImageSpan.class);
        spans.getClass();
        if (spans.length != 0 || drawable == null) {
            return;
        }
        eVar.i(" ");
        drawable.setBounds(0, 0, i2, i2);
        com.payu.otpparser.d.O(eVar, imageSpan, null, 6);
    }

    public final void s(in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d dVar, in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d dVar2, Function0 function0, ViewStub viewStub, Boolean bool) {
        int i2;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        b bVar;
        ConstraintLayout constraintLayout3;
        dVar.getClass();
        dVar2.getClass();
        viewStub.getClass();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Object objInvoke = function0.invoke();
        ref$ObjectRef.f87429a = objInvoke;
        m2 m2Var = (m2) objInvoke;
        boolean z = (m2Var == null || (constraintLayout3 = m2Var.f80592a) == null || constraintLayout3.getVisibility() != 0) ? false : true;
        viewStub.setVisibility(0);
        ref$ObjectRef.f87429a = function0.invoke();
        if (z || !Intrinsics.e(bool, Boolean.TRUE) || (bVar = this.model) == null || !bVar.o.f81264d) {
            if (this.isSecondaryCTAPillExpandAnimating) {
                return;
            }
            viewStub.setVisibility(0);
            m2 m2Var2 = (m2) ref$ObjectRef.f87429a;
            if (m2Var2 != null && (constraintLayout2 = m2Var2.f80592a) != null) {
                ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                } else {
                    layoutParams.width = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_104dp);
                    constraintLayout2.setLayoutParams(layoutParams);
                }
            }
            m2 m2Var3 = (m2) ref$ObjectRef.f87429a;
            if (m2Var3 != null) {
                ImageView imageView = m2Var3.f80593c;
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                if (layoutParams2 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                } else {
                    layoutParams2.width = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_60dp);
                    imageView.setLayoutParams(layoutParams2);
                }
            }
            m2 m2Var4 = (m2) ref$ObjectRef.f87429a;
            if (m2Var4 != null) {
                i2 = 0;
                m2Var4.f80594d.setVisibility(0);
            } else {
                i2 = 0;
            }
            m2 m2Var5 = (m2) ref$ObjectRef.f87429a;
            if (m2Var5 != null && (constraintLayout = m2Var5.f80592a) != null) {
                constraintLayout.setVisibility(i2);
            }
            w(dVar.f81310a, dVar.b, (m2) ref$ObjectRef.f87429a);
            y(this, dVar2.f81310a, dVar2.b, (m2) ref$ObjectRef.f87429a);
            return;
        }
        m2 m2Var6 = (m2) ref$ObjectRef.f87429a;
        g1 g1Var = new g1(this, dVar, ref$ObjectRef, dVar2);
        if (m2Var6 != null) {
            View view = m2Var6.f80594d;
            ImageView imageView2 = m2Var6.b;
            ImageView imageView3 = m2Var6.f80593c;
            ConstraintLayout constraintLayout4 = m2Var6.f80592a;
            if (this.isSecondaryCTAPillExpandAnimating) {
                return;
            }
            setSecondaryCTAPillExpandAnimating$dls_component_kit(true);
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_104dp);
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_36dp);
            imageView2.setVisibility(4);
            imageView3.setVisibility(4);
            view.setVisibility(4);
            ViewGroup.LayoutParams layoutParams3 = imageView3.getLayoutParams();
            if (layoutParams3 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            layoutParams3.width = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_60dp);
            imageView3.setLayoutParams(layoutParams3);
            constraintLayout4.getClass();
            ViewGroup.LayoutParams layoutParams4 = constraintLayout4.getLayoutParams();
            if (layoutParams4 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            layoutParams4.width = dimensionPixelSize2;
            layoutParams4.height = dimensionPixelSize2;
            constraintLayout4.setLayoutParams(layoutParams4);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.addListener(new androidx.camera.view.n(m2Var6, 29));
            AnimatorSet animatorSet2 = new AnimatorSet();
            Property property = View.SCALE_X;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(constraintLayout4, (Property<ConstraintLayout, Float>) property, 1.0f, 1.2f);
            Property property2 = View.SCALE_Y;
            animatorSet2.playTogether(objectAnimatorOfFloat, ObjectAnimator.ofFloat(constraintLayout4, (Property<ConstraintLayout, Float>) property2, 1.0f, 1.2f));
            animatorSet2.setDuration(250L);
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playTogether(ObjectAnimator.ofFloat(constraintLayout4, (Property<ConstraintLayout, Float>) property, 1.2f, 1.0f), ObjectAnimator.ofFloat(constraintLayout4, (Property<ConstraintLayout, Float>) property2, 1.2f, 1.0f));
            animatorSet3.setDuration(250L);
            animatorSet.playSequentially(animatorSet2, animatorSet3);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(dimensionPixelSize2, dimensionPixelSize);
            valueAnimatorOfInt.setDuration(400L);
            valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new in.swiggy.android.widget.instamart.item.component.carousel.b(m2Var6, 7));
            AnimatorSet animatorSet4 = new AnimatorSet();
            imageView2.setVisibility(0);
            imageView2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            imageView3.setVisibility(0);
            imageView3.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.setVisibility(0);
            view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            float[] fArr = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f};
            Property property3 = View.ALPHA;
            animatorSet4.playTogether(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property3, fArr), ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
            animatorSet4.setDuration(300L);
            AnimatorSet animatorSet5 = new AnimatorSet();
            animatorSet5.setStartDelay(750L);
            animatorSet5.playSequentially(animatorSet, valueAnimatorOfInt, animatorSet4);
            animatorSet5.addListener(new in.swiggy.android.dochatbot.viewmodels.p(5, g1Var, m2Var6, this));
            animatorSet5.start();
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:279:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:280:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:282:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:289:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:293:0x0706  */
    /* JADX WARN: Code duplicated, block: B:295:0x070c  */
    /* JADX WARN: Code duplicated, block: B:296:0x0710  */
    /* JADX WARN: Code duplicated, block: B:297:0x0718  */
    /* JADX WARN: Code duplicated, block: B:302:0x0734  */
    /* JADX WARN: Code duplicated, block: B:303:0x0746  */
    /* JADX WARN: Code duplicated, block: B:305:0x0758  */
    /* JADX WARN: Code duplicated, block: B:307:0x077a  */
    /* JADX WARN: Code duplicated, block: B:310:0x0783  */
    /* JADX WARN: Code duplicated, block: B:321:0x07ce A[Catch: Exception -> 0x07d3, TRY_LEAVE, TryCatch #2 {Exception -> 0x07d3, blocks: (B:312:0x0790, B:314:0x0799, B:316:0x07a0, B:317:0x07b1, B:319:0x07b7, B:320:0x07c9, B:321:0x07ce), top: B:558:0x0790 }] */
    /* JADX WARN: Code duplicated, block: B:325:0x0812  */
    /* JADX WARN: Code duplicated, block: B:327:0x0816  */
    /* JADX WARN: Code duplicated, block: B:329:0x082b  */
    /* JADX WARN: Code duplicated, block: B:336:0x0843  */
    /* JADX WARN: Code duplicated, block: B:338:0x0847  */
    /* JADX WARN: Code duplicated, block: B:341:0x0854  */
    /* JADX WARN: Code duplicated, block: B:344:0x085f  */
    /* JADX WARN: Code duplicated, block: B:346:0x0867  */
    /* JADX WARN: Code duplicated, block: B:350:0x0870  */
    /* JADX WARN: Code duplicated, block: B:352:0x0876  */
    /* JADX WARN: Code duplicated, block: B:367:0x08ec A[Catch: Exception -> 0x08f1, TRY_LEAVE, TryCatch #3 {Exception -> 0x08f1, blocks: (B:358:0x08ac, B:360:0x08b7, B:362:0x08be, B:363:0x08cf, B:365:0x08d5, B:366:0x08e7, B:367:0x08ec), top: B:559:0x08ac }] */
    /* JADX WARN: Code duplicated, block: B:373:0x092d  */
    /* JADX WARN: Code duplicated, block: B:383:0x096d A[Catch: Exception -> 0x097c, TRY_LEAVE, TryCatch #0 {Exception -> 0x097c, blocks: (B:374:0x092f, B:376:0x0938, B:378:0x093f, B:379:0x0950, B:381:0x0956, B:382:0x0968, B:383:0x096d), top: B:556:0x092f }] */
    /* JADX WARN: Code duplicated, block: B:389:0x0997  */
    /* JADX WARN: Code duplicated, block: B:390:0x099a  */
    /* JADX WARN: Code duplicated, block: B:398:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:400:0x09c9  */
    /* JADX WARN: Code duplicated, block: B:403:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:408:0x09fc  */
    /* JADX WARN: Code duplicated, block: B:412:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:414:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:430:0x0a46  */
    /* JADX WARN: Code duplicated, block: B:432:0x0a4c  */
    /* JADX WARN: Code duplicated, block: B:439:0x0a68  */
    /* JADX WARN: Code duplicated, block: B:440:0x0a6b  */
    /* JADX WARN: Code duplicated, block: B:444:0x0a7d  */
    /* JADX WARN: Code duplicated, block: B:446:0x0a9d  */
    /* JADX WARN: Code duplicated, block: B:449:0x0ab7  */
    /* JADX WARN: Code duplicated, block: B:452:0x0abe  */
    /* JADX WARN: Code duplicated, block: B:463:0x0b15 A[Catch: Exception -> 0x0b1a, TRY_LEAVE, TryCatch #1 {Exception -> 0x0b1a, blocks: (B:454:0x0ad7, B:456:0x0ae0, B:458:0x0ae7, B:459:0x0af8, B:461:0x0afe, B:462:0x0b10, B:463:0x0b15), top: B:557:0x0ad7 }] */
    /* JADX WARN: Code duplicated, block: B:467:0x0b41  */
    /* JADX WARN: Code duplicated, block: B:469:0x0b4b  */
    /* JADX WARN: Code duplicated, block: B:471:0x0b62  */
    /* JADX WARN: Code duplicated, block: B:473:0x0b79  */
    /* JADX WARN: Code duplicated, block: B:475:0x0b89  */
    /* JADX WARN: Code duplicated, block: B:476:0x0b8c  */
    /* JADX WARN: Code duplicated, block: B:478:0x0b8f  */
    /* JADX WARN: Code duplicated, block: B:481:0x0b98  */
    /* JADX WARN: Code duplicated, block: B:483:0x0ba4  */
    /* JADX WARN: Code duplicated, block: B:484:0x0ba8  */
    /* JADX WARN: Code duplicated, block: B:487:0x0bb7  */
    /* JADX WARN: Code duplicated, block: B:489:0x0bc1  */
    /* JADX WARN: Code duplicated, block: B:490:0x0bc6  */
    /* JADX WARN: Code duplicated, block: B:492:0x0bc9  */
    /* JADX WARN: Code duplicated, block: B:493:0x0bce  */
    /* JADX WARN: Code duplicated, block: B:495:0x0bd1  */
    /* JADX WARN: Code duplicated, block: B:496:0x0bd6  */
    /* JADX WARN: Code duplicated, block: B:498:0x0bd9  */
    /* JADX WARN: Code duplicated, block: B:499:0x0bde  */
    /* JADX WARN: Code duplicated, block: B:501:0x0be1  */
    /* JADX WARN: Code duplicated, block: B:502:0x0be6  */
    /* JADX WARN: Code duplicated, block: B:506:0x0bfd  */
    /* JADX WARN: Code duplicated, block: B:508:0x0c05  */
    /* JADX WARN: Code duplicated, block: B:510:0x0c09  */
    /* JADX WARN: Code duplicated, block: B:514:0x0c19  */
    /* JADX WARN: Code duplicated, block: B:520:0x0c29  */
    /* JADX WARN: Code duplicated, block: B:523:0x0c2e  */
    /* JADX WARN: Code duplicated, block: B:524:0x0c30  */
    /* JADX WARN: Code duplicated, block: B:527:0x0c40  */
    /* JADX WARN: Code duplicated, block: B:530:0x0c4c  */
    /* JADX WARN: Code duplicated, block: B:531:0x0c52  */
    /* JADX WARN: Code duplicated, block: B:533:0x0c5a  */
    /* JADX WARN: Code duplicated, block: B:536:0x0c65  */
    /* JADX WARN: Code duplicated, block: B:545:0x0c8a  */
    /* JADX WARN: Code duplicated, block: B:547:0x0c8e  */
    /* JADX WARN: Code duplicated, block: B:550:0x0c9e  */
    /* JADX WARN: Code duplicated, block: B:562:0x0c13 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:564:0x0c11 A[SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setDataModel(@NotNull b model) {
        ConstraintLayout constraintLayout;
        int i2;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d dVar;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d dVar2;
        int i3;
        ConstraintLayout constraintLayout2;
        ConstraintLayout constraintLayout3;
        ConstraintLayout constraintLayout4;
        int i4;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d dVar3;
        ConstraintLayout constraintLayout5;
        in.swiggy.android.dls.span.e eVar;
        String str;
        DlsTextView dlsTextView;
        int i5;
        int i6;
        boolean z;
        in.swiggy.android.widget.list.expandable.cta.di.a aVar;
        ArrayList arrayList;
        in.swiggy.android.dls.databinding.h hVar;
        FrameLayout frameLayout;
        ViewStub viewStub;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.n nVar;
        List list;
        b0 b0Var;
        b0 b0Var2;
        b0 b0Var3;
        float dimensionPixelOffset;
        float[] fArr;
        b0 b0Var4;
        b0 b0Var5;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.k kVar;
        String str2;
        b0 b0Var6;
        b0 b0Var7;
        b0 b0Var8;
        MotionLayout motionLayout;
        y yVar;
        b0 b0Var9;
        MotionLayout motionLayout2;
        b bVar;
        long j2;
        a aVar2;
        ObservableBoolean observableBoolean;
        String str3;
        LinearLayout linearLayout;
        int color;
        TextColor textColor;
        int[] iArrD0;
        MotionLayout motionLayout3;
        int[] iArrD1;
        List list2;
        TextColor textColor2;
        TextColor textColor3;
        b0 b0Var10;
        List list3;
        TextColor textColor4;
        TextColor textColor5;
        int[] iArrD2;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.o oVar;
        int i7;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.j jVar;
        int i8;
        in.swiggy.android.dls.imageloading.e eVar2;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.e eVar3;
        boolean z2;
        z zVar;
        boolean z3;
        int i9;
        String str4;
        ObservableBoolean observableBoolean2;
        int length;
        ViewStub viewStub2;
        in.swiggy.android.blpathways.databinding.h hVar2;
        in.swiggy.android.blpathways.databinding.h hVar3;
        in.swiggy.android.blpathways.databinding.h hVar4;
        in.swiggy.android.blpathways.databinding.h hVar5;
        in.swiggy.android.commonsui.ui.databinding.j jVar2;
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        List listJ;
        int i10;
        int i11;
        ImageView imageView6;
        DlsCkRatingItemsRow dlsCkRatingItemsRow;
        ImageView imageView7;
        in.swiggy.android.dls.imageloading.e eVar4;
        in.swiggy.android.dls.span.e eVar5;
        List list4;
        String str5;
        ImageView imageView8;
        in.swiggy.android.widget.text.info.widget.compose.b bVar2;
        in.swiggy.android.dls.imageloading.e eVar6;
        int[] iArrD3;
        ConstraintLayout constraintLayout6;
        final OrderTrackingStatusCardView orderTrackingStatusCardView = this;
        model.getClass();
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.a aVar3 = model.s;
        final in.swiggy.dls.componentkit.orderTracking.orderStatus.models.l lVar = model.f81268e;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d dVar4 = model.f81274k;
        orderTrackingStatusCardView.model = model;
        androidx.camera.core.c cVar = model.f81267d;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.c cVar2 = model.r;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d dVar5 = model.f81273j;
        final int i12 = 3;
        final int i13 = 2;
        if (dVar5 != null && dVar4 != null) {
            orderTrackingStatusCardView.s(dVar5, dVar4, new Function0(orderTrackingStatusCardView) { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.c
                public final /* synthetic */ OrderTrackingStatusCardView b;

                {
                    this.b = orderTrackingStatusCardView;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i14 = i13;
                    OrderTrackingStatusCardView orderTrackingStatusCardView2 = this.b;
                    switch (i14) {
                        case 0:
                            return orderTrackingStatusCardView2.getSecondaryCtaPillBinding();
                        case 1:
                            return orderTrackingStatusCardView2.getSecondaryCtaPillBinding();
                        case 2:
                            return orderTrackingStatusCardView2.getMinimizedSecondaryCtaPillBinding();
                        default:
                            return orderTrackingStatusCardView2.getMinimizedSecondaryCtaPillBinding();
                    }
                }
            }, orderTrackingStatusCardView.getMinimizedSecondaryCtaPillStub$dls_component_kit(), cVar2 != null ? Boolean.valueOf(cVar2.f81308i) : null);
        } else if (dVar5 != null) {
            orderTrackingStatusCardView.t(dVar5, new Function0(orderTrackingStatusCardView) { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.c
                public final /* synthetic */ OrderTrackingStatusCardView b;

                {
                    this.b = orderTrackingStatusCardView;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i14 = i12;
                    OrderTrackingStatusCardView orderTrackingStatusCardView2 = this.b;
                    switch (i14) {
                        case 0:
                            return orderTrackingStatusCardView2.getSecondaryCtaPillBinding();
                        case 1:
                            return orderTrackingStatusCardView2.getSecondaryCtaPillBinding();
                        case 2:
                            return orderTrackingStatusCardView2.getMinimizedSecondaryCtaPillBinding();
                        default:
                            return orderTrackingStatusCardView2.getMinimizedSecondaryCtaPillBinding();
                    }
                }
            }, orderTrackingStatusCardView.getMinimizedSecondaryCtaPillStub$dls_component_kit());
        } else {
            ViewStub minimizedSecondaryCtaPillStub$dls_component_kit = orderTrackingStatusCardView.getMinimizedSecondaryCtaPillStub$dls_component_kit();
            minimizedSecondaryCtaPillStub$dls_component_kit.getClass();
            minimizedSecondaryCtaPillStub$dls_component_kit.setVisibility(8);
            m2 minimizedSecondaryCtaPillBinding = orderTrackingStatusCardView.getMinimizedSecondaryCtaPillBinding();
            if (minimizedSecondaryCtaPillBinding != null && (constraintLayout = minimizedSecondaryCtaPillBinding.f80592a) != null) {
                constraintLayout.setVisibility(8);
            }
        }
        in.swiggy.android.widget_instamart_item.databinding.z zVar2 = orderTrackingStatusCardView.getBinding().y;
        LinearLayout linearLayout2 = (LinearLayout) zVar2.f79271k;
        if (cVar2 == null) {
            linearLayout2.setVisibility(8);
            dVar = dVar5;
            dVar2 = dVar4;
            aVar3 = aVar3;
            i2 = 5;
        } else {
            i2 = 5;
            TextColor textColor6 = cVar2.f81307h;
            List list5 = cVar2.f81301a;
            in.swiggy.android.dls.imageloading.e eVar7 = cVar2.f81304e;
            String str6 = cVar2.f81305f;
            DlsTextView dlsTextView2 = (DlsTextView) zVar2.o;
            DlsTextView dlsTextView3 = (DlsTextView) zVar2.f79268h;
            dVar = dVar5;
            ImageView imageView9 = (ImageView) zVar2.f79267g;
            dVar2 = dVar4;
            linearLayout2.setVisibility(0);
            if (list5.size() >= 2) {
                List list6 = list5;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list6, 10));
                Iterator it = list6.iterator();
                int i14 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        a0.p();
                        throw null;
                    }
                    Iterator it2 = it;
                    int iN = in.swiggy.android.foodcartcommons.services.c.N((String) next, 0);
                    Float f2 = (Float) CollectionsKt.W(i14, cVar2.f81302c);
                    arrayList2.add(Integer.valueOf((r.d((int) ((f2 != null ? f2.floatValue() : 1.0f) * 255.0f), 0, 255) << 24) | (iN & 16777215)));
                    i14 = i15;
                    it = it2;
                }
                int[] iArrD4 = CollectionsKt.D0(arrayList2);
                float dimensionPixelSize = orderTrackingStatusCardView.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_medium);
                float dimensionPixelSize2 = orderTrackingStatusCardView.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_xxx_small);
                GradientDrawable.Orientation orientation = cVar2.b;
                float[] fArr2 = {dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2};
                orientation.getClass();
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColors(iArrD4);
                gradientDrawable.setOrientation(orientation);
                gradientDrawable.setShape(0);
                gradientDrawable.setGradientType(0);
                gradientDrawable.setCornerRadii(fArr2);
                linearLayout2.setBackground(new LayerDrawable(new GradientDrawable[]{gradientDrawable}));
            }
            if (str6.length() == 0) {
                dlsTextView3.setVisibility(8);
            } else {
                dlsTextView3.setVisibility(0);
                dlsTextView3.setText(str6);
                dlsTextView3.setTextColor(textColor6);
            }
            if (eVar7 != null) {
                eVar7.f45174c.a(eVar7.b.b(orderTrackingStatusCardView.getBinding().f80776a.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_15dp), -1, eVar7.f45173a), imageView9, new in.swiggy.android.commonsui.view.k(imageView9));
                ViewGroup.LayoutParams layoutParams = imageView9.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginEnd(StringsKt.T(str6) ? 0 : (int) in.swiggy.android.menupage.fragment.g.j(4.0f, orderTrackingStatusCardView.getContext()));
                }
                imageView9.setLayoutParams(marginLayoutParams);
            } else {
                imageView9.setVisibility(8);
            }
            ViewGroup.LayoutParams layoutParams2 = dlsTextView3.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginStart((eVar7 == null && StringsKt.T(str6)) ? (int) in.swiggy.android.menupage.fragment.g.j(4.0f, orderTrackingStatusCardView.getContext()) : 0);
            }
            dlsTextView3.setLayoutParams(marginLayoutParams2);
            String str7 = cVar2.f81306g;
            if (str7.length() == 0) {
                dlsTextView2.setVisibility(8);
            } else {
                dlsTextView2.setVisibility(0);
                dlsTextView2.setText(str7);
                dlsTextView2.setTextColor(textColor6);
            }
            boolean z4 = (eVar7 == null && StringsKt.T(str6)) ? false : true;
            View view = zVar2.n;
            view.setVisibility(((StringsKt.T(str7) ^ true) && z4) ? 0 : 8);
            Drawable background = view.getBackground();
            GradientDrawable gradientDrawable2 = background instanceof GradientDrawable ? (GradientDrawable) background : null;
            if (gradientDrawable2 != null) {
                gradientDrawable2.setColor(dlsTextView2.getCurrentTextColor());
            }
            final in.swiggy.dls.componentkit.lottie.a aVar4 = cVar2.f81309j;
            final LottieAnimationView lottieAnimationView = orderTrackingStatusCardView.getBinding().f80785k;
            if (aVar4 == null) {
                lottieAnimationView.setVisibility(8);
            } else {
                final float dimensionPixelSize3 = orderTrackingStatusCardView.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_medium);
                d0 d0VarK = com.airbnb.lottie.n.k(orderTrackingStatusCardView.getContext(), aVar4.f80911a);
                d0VarK.b(new com.airbnb.lottie.z() { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.f
                    @Override // com.airbnb.lottie.z
                    public final void onResult(Object obj) {
                        LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                        lottieAnimationView2.setComposition((com.airbnb.lottie.j) obj);
                        lottieAnimationView2.setVisibility(orderTrackingStatusCardView.isMinimized ? 0 : 8);
                        lottieAnimationView2.setClipToOutline(true);
                        lottieAnimationView2.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(dimensionPixelSize3, 14));
                        in.swiggy.dls.componentkit.lottie.a aVar5 = aVar4;
                        lottieAnimationView2.setRepeatMode(aVar5.b);
                        lottieAnimationView2.setRepeatCount(aVar5.f80912c);
                        lottieAnimationView2.j();
                    }
                });
                d0VarK.a(new in.swiggy.android.itemcollection.a(lottieAnimationView, 1));
            }
        }
        in.swiggy.android.widget_instamart_item.databinding.z zVar3 = orderTrackingStatusCardView.getBinding().y;
        DlsTextView dlsTextView4 = (DlsTextView) zVar3.f79273m;
        boolean z5 = cVar instanceof in.swiggy.dls.componentkit.orderTracking.orderStatus.models.i;
        if (z5) {
            in.swiggy.dls.componentkit.orderTracking.orderStatus.models.i iVar = (in.swiggy.dls.componentkit.orderTracking.orderStatus.models.i) cVar;
            dlsTextView4.setText(iVar.b);
            dlsTextView4.setVisibility(0);
            dlsTextView4.setTextColor(iVar.f81323c);
        } else if (cVar instanceof in.swiggy.dls.componentkit.orderTracking.orderStatus.models.h) {
            dlsTextView4.setText(((in.swiggy.dls.componentkit.orderTracking.orderStatus.models.h) cVar).b);
            dlsTextView4.setVisibility(0);
        } else {
            if (cVar != null) {
                androidx.work.impl.model.p.j();
                return;
            }
            dlsTextView4.setVisibility(8);
        }
        m2 minimizedSecondaryCtaPillBinding2 = orderTrackingStatusCardView.getMinimizedSecondaryCtaPillBinding();
        boolean z6 = (minimizedSecondaryCtaPillBinding2 == null || (constraintLayout6 = minimizedSecondaryCtaPillBinding2.f80592a) == null || constraintLayout6.getVisibility() != 0) ? false : true;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.i iVar2 = z5 ? (in.swiggy.dls.componentkit.orderTracking.orderStatus.models.i) cVar : null;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f fVar = iVar2 != null ? iVar2.f81324d : null;
        DlsTextView dlsTextView5 = (DlsTextView) zVar3.f79272l;
        DlsTextView dlsTextView6 = zVar3.f79263c;
        DlsTextView dlsTextView7 = zVar3.b;
        ImageView imageView10 = (ImageView) zVar3.f79266f;
        if (z6) {
            i3 = 8;
            dlsTextView5.setVisibility(8);
        } else {
            String str8 = lVar != null ? lVar.f81331c : null;
            if (str8 != null && str8.length() != 0) {
                i3 = 8;
                dlsTextView5.setVisibility(8);
            } else if ((fVar != null ? fVar.f81313a : null) != null) {
                dlsTextView5.setVisibility(0);
                in.swiggy.android.dls.span.e eVar8 = fVar.f81313a;
                Context context = dlsTextView5.getContext();
                context.getClass();
                dlsTextView5.setText(eVar8.a(context));
                i3 = 8;
            } else {
                i3 = 8;
                dlsTextView5.setVisibility(8);
            }
        }
        if (lVar == null) {
            dlsTextView7.setVisibility(i3);
            imageView10.setVisibility(i3);
            dlsTextView6.setVisibility(i3);
        } else {
            String str9 = lVar.f81331c;
            imageView10.setVisibility(orderTrackingStatusCardView.A(lVar, imageView10));
            final int i16 = 0;
            dlsTextView7.setVisibility(0);
            dlsTextView7.setText(lVar.b);
            dlsTextView7.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i17 = i16;
                    in.swiggy.dls.componentkit.orderTracking.orderStatus.models.l lVar2 = lVar;
                    switch (i17) {
                        case 0:
                            lVar2.f81332d.invoke();
                            break;
                        case 1:
                            lVar2.f81332d.invoke();
                            break;
                        case 2:
                            int i18 = OrderTrackingStatusCardView.N;
                            lVar2.f81332d.invoke();
                            break;
                        default:
                            int i19 = OrderTrackingStatusCardView.N;
                            lVar2.f81332d.invoke();
                            break;
                    }
                }
            });
            if (str9 == null || str9.length() == 0) {
                dlsTextView6.setVisibility(8);
            } else {
                dlsTextView6.setVisibility(0);
                dlsTextView6.setText(str9);
            }
            final int i17 = 1;
            imageView10.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i18 = i17;
                    in.swiggy.dls.componentkit.orderTracking.orderStatus.models.l lVar2 = lVar;
                    switch (i18) {
                        case 0:
                            lVar2.f81332d.invoke();
                            break;
                        case 1:
                            lVar2.f81332d.invoke();
                            break;
                        case 2:
                            int i19 = OrderTrackingStatusCardView.N;
                            lVar2.f81332d.invoke();
                            break;
                        default:
                            int i110 = OrderTrackingStatusCardView.N;
                            lVar2.f81332d.invoke();
                            break;
                    }
                }
            });
            if (orderTrackingStatusCardView.isMinimized && !orderTrackingStatusCardView.isSecondaryCTAPillExpandAnimating) {
                lVar.f81334f.invoke(new WeakReference((LinearLayout) zVar3.f79265e), Boolean.valueOf(!(str9 == null || str9.length() == 0)));
            }
            m2 minimizedSecondaryCtaPillBinding3 = orderTrackingStatusCardView.getMinimizedSecondaryCtaPillBinding();
            ViewGroup.LayoutParams layoutParams3 = (minimizedSecondaryCtaPillBinding3 == null || (constraintLayout4 = minimizedSecondaryCtaPillBinding3.f80592a) == null) ? null : constraintLayout4.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            boolean z7 = str9 != null && (StringsKt.T(str9) ^ true);
            m2 minimizedSecondaryCtaPillBinding4 = orderTrackingStatusCardView.getMinimizedSecondaryCtaPillBinding();
            if (minimizedSecondaryCtaPillBinding4 != null && (constraintLayout3 = minimizedSecondaryCtaPillBinding4.f80592a) != null && constraintLayout3.getVisibility() == 0) {
                if (marginLayoutParams3 != null) {
                    marginLayoutParams3.topMargin = (int) (z7 ? in.swiggy.android.menupage.fragment.g.j(9.0f, orderTrackingStatusCardView.getContext()) : in.swiggy.android.menupage.fragment.g.j(26.0f, orderTrackingStatusCardView.getContext()));
                }
                if (marginLayoutParams3 != null) {
                    marginLayoutParams3.bottomMargin = (int) in.swiggy.android.menupage.fragment.g.j(14.0f, orderTrackingStatusCardView.getContext());
                }
            }
            m2 minimizedSecondaryCtaPillBinding5 = orderTrackingStatusCardView.getMinimizedSecondaryCtaPillBinding();
            if (minimizedSecondaryCtaPillBinding5 != null && (constraintLayout2 = minimizedSecondaryCtaPillBinding5.f80592a) != null) {
                constraintLayout2.setLayoutParams(marginLayoutParams3);
            }
        }
        b bVar3 = orderTrackingStatusCardView.model;
        if (bVar3 != null) {
            bVar3.n.invoke(new WeakReference(orderTrackingStatusCardView));
        }
        if (orderTrackingStatusCardView.isMinimized) {
            orderTrackingStatusCardView.v(aVar3);
            return;
        }
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.a aVar5 = aVar3;
        in.swiggy.android.dls.imageloading.e eVar9 = model.b;
        a aVar6 = model.o;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.j jVar3 = model.f81269f;
        w0 w0Var = orderTrackingStatusCardView.binding;
        if (eVar9 != null) {
            String strB = eVar9.b.b(orderTrackingStatusCardView.getHeight(), orderTrackingStatusCardView.getWidth(), eVar9.f45173a);
            in.swiggy.android.dls.imageloading.g gVar = eVar9.f45174c;
            ImageView imageView11 = w0Var.b;
            gVar.a(strB, imageView11, new in.swiggy.android.commonsui.view.k(imageView11));
        } else {
            w0Var.b.setVisibility(8);
        }
        in.swiggy.dls.componentkit.lottie.a aVar7 = model.f81265a;
        if (aVar7 != null) {
            d0 d0VarK2 = com.airbnb.lottie.n.k(orderTrackingStatusCardView.getContext(), aVar7.f80911a);
            int i18 = 1;
            d0VarK2.b(new j(orderTrackingStatusCardView, aVar7, i18));
            d0VarK2.a(new k(orderTrackingStatusCardView, i18));
        } else {
            w0Var.f80777c.setVisibility(8);
        }
        if (dVar == null || dVar2 == null) {
            i4 = i2;
            dVar3 = dVar;
            final int i19 = 1;
            if (dVar3 != null) {
                orderTrackingStatusCardView.t(dVar3, new Function0(orderTrackingStatusCardView) { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.c
                    public final /* synthetic */ OrderTrackingStatusCardView b;

                    {
                        this.b = orderTrackingStatusCardView;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i110 = i19;
                        OrderTrackingStatusCardView orderTrackingStatusCardView2 = this.b;
                        switch (i110) {
                            case 0:
                                return orderTrackingStatusCardView2.getSecondaryCtaPillBinding();
                            case 1:
                                return orderTrackingStatusCardView2.getSecondaryCtaPillBinding();
                            case 2:
                                return orderTrackingStatusCardView2.getMinimizedSecondaryCtaPillBinding();
                            default:
                                return orderTrackingStatusCardView2.getMinimizedSecondaryCtaPillBinding();
                        }
                    }
                }, orderTrackingStatusCardView.getSecondaryCtaPillStub$dls_component_kit());
            } else {
                ViewStub secondaryCtaPillStub$dls_component_kit = orderTrackingStatusCardView.getSecondaryCtaPillStub$dls_component_kit();
                secondaryCtaPillStub$dls_component_kit.getClass();
                secondaryCtaPillStub$dls_component_kit.setVisibility(8);
                m2 secondaryCtaPillBinding = orderTrackingStatusCardView.getSecondaryCtaPillBinding();
                if (secondaryCtaPillBinding != null && (constraintLayout5 = secondaryCtaPillBinding.f80592a) != null) {
                    constraintLayout5.setVisibility(8);
                }
            }
        } else {
            final int i20 = 0;
            Function0 function0 = new Function0(orderTrackingStatusCardView) { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.c
                public final /* synthetic */ OrderTrackingStatusCardView b;

                {
                    this.b = orderTrackingStatusCardView;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i110 = i20;
                    OrderTrackingStatusCardView orderTrackingStatusCardView2 = this.b;
                    switch (i110) {
                        case 0:
                            return orderTrackingStatusCardView2.getSecondaryCtaPillBinding();
                        case 1:
                            return orderTrackingStatusCardView2.getSecondaryCtaPillBinding();
                        case 2:
                            return orderTrackingStatusCardView2.getMinimizedSecondaryCtaPillBinding();
                        default:
                            return orderTrackingStatusCardView2.getMinimizedSecondaryCtaPillBinding();
                    }
                }
            };
            i4 = i2;
            in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d dVar6 = dVar;
            orderTrackingStatusCardView.s(dVar6, dVar2, function0, orderTrackingStatusCardView.getSecondaryCtaPillStub$dls_component_kit(), Boolean.valueOf(cVar2 != null && (cVar2.f81308i ^ true)));
            dVar3 = dVar6;
        }
        if (!(cVar instanceof in.swiggy.dls.componentkit.orderTracking.orderStatus.models.i)) {
            if (cVar == null) {
                w0Var.M.setVisibility(8);
                w0Var.J.setVisibility(8);
                w0Var.f80783i.setVisibility(8);
            } else {
                if (!(cVar instanceof in.swiggy.dls.componentkit.orderTracking.orderStatus.models.h)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                DlsTextView dlsTextView8 = w0Var.M;
                in.swiggy.dls.componentkit.orderTracking.orderStatus.models.h hVar6 = (in.swiggy.dls.componentkit.orderTracking.orderStatus.models.h) cVar;
                dlsTextView8.setText(hVar6.b);
                dlsTextView8.setVisibility(0);
                w0Var.J.setVisibility(8);
                w0Var.f80783i.setVisibility(0);
                final in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f fVar2 = hVar6.f81320c;
                String str10 = fVar2.b;
                final in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f fVar3 = hVar6.f81321d;
                String str11 = fVar3.b;
                in.swiggy.android.dls.span.e eVar10 = fVar2.f81313a;
                if (!Intrinsics.e(str10, orderTrackingStatusCardView.s)) {
                    orderTrackingStatusCardView.r = null;
                    orderTrackingStatusCardView.s = null;
                }
                in.swiggy.android.dls.span.e eVar11 = fVar3.f81313a;
                String str12 = fVar3.f81316e;
                if (!Intrinsics.e(str11, orderTrackingStatusCardView.v)) {
                    orderTrackingStatusCardView.u = null;
                    orderTrackingStatusCardView.v = null;
                }
                if (!Intrinsics.e(str12, orderTrackingStatusCardView.w)) {
                    orderTrackingStatusCardView.t = null;
                    orderTrackingStatusCardView.w = null;
                }
                DlsTextView dlsTextView9 = w0Var.f80781g;
                Context context2 = dlsTextView9.getContext();
                context2.getClass();
                dlsTextView9.setText(eVar10.a(context2));
                final int i21 = 2;
                dlsTextView9.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i22 = i21;
                        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f fVar4 = fVar2;
                        switch (i22) {
                            case 0:
                                int i23 = OrderTrackingStatusCardView.N;
                                fVar4.f81315d.invoke();
                                break;
                            case 1:
                                int i24 = OrderTrackingStatusCardView.N;
                                if (fVar4 != null) {
                                    fVar4.f81315d.invoke();
                                }
                                break;
                            case 2:
                                int i25 = OrderTrackingStatusCardView.N;
                                fVar4.f81315d.invoke();
                                break;
                            default:
                                int i26 = OrderTrackingStatusCardView.N;
                                fVar4.f81315d.invoke();
                                break;
                        }
                    }
                });
                v vVar = new v(fVar2, this, dlsTextView9, cVar, 13);
                orderTrackingStatusCardView = this;
                if (str10 != null) {
                    vVar.invoke(str10, eVar10);
                }
                DlsTextView dlsTextView10 = w0Var.f80782h;
                Context context3 = dlsTextView10.getContext();
                context3.getClass();
                dlsTextView10.setText(eVar11.a(context3));
                dlsTextView10.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i22 = i12;
                        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f fVar4 = fVar3;
                        switch (i22) {
                            case 0:
                                int i23 = OrderTrackingStatusCardView.N;
                                fVar4.f81315d.invoke();
                                break;
                            case 1:
                                int i24 = OrderTrackingStatusCardView.N;
                                if (fVar4 != null) {
                                    fVar4.f81315d.invoke();
                                }
                                break;
                            case 2:
                                int i25 = OrderTrackingStatusCardView.N;
                                fVar4.f81315d.invoke();
                                break;
                            default:
                                int i26 = OrderTrackingStatusCardView.N;
                                fVar4.f81315d.invoke();
                                break;
                        }
                    }
                });
                in.swiggy.android.dls.imageloading.a aVar8 = fVar3.f81314c;
                in.swiggy.android.dls.imageloading.h hVar7 = aVar8.f45171a;
                in.swiggy.android.dls.imageloading.c cVar3 = aVar8.b;
                int i22 = orderTrackingStatusCardView.o;
                if (str12 == null || str12.equals(orderTrackingStatusCardView.w)) {
                    eVar = eVar11;
                } else {
                    orderTrackingStatusCardView.t = null;
                    orderTrackingStatusCardView.w = str12;
                    eVar = eVar11;
                    orderTrackingStatusCardView = this;
                    cVar3.R(hVar7.b(i22, i22, str12), new in.swiggy.android.menupage.utils.cart.j(new o(this, dlsTextView10, eVar, cVar, 0)));
                }
                if (str11 != null && !str11.equals(orderTrackingStatusCardView.v)) {
                    orderTrackingStatusCardView.u = null;
                    orderTrackingStatusCardView.v = str11;
                    orderTrackingStatusCardView = this;
                    cVar3.R(hVar7.b(i22, i22, str11), new in.swiggy.android.menupage.utils.cart.j(new o(this, dlsTextView10, eVar, cVar, 1)));
                }
                in.swiggy.android.dls.span.e eVarR = r(orderTrackingStatusCardView, orderTrackingStatusCardView.t, orderTrackingStatusCardView.u, eVar, hVar6.f81322e);
                Context context4 = dlsTextView10.getContext();
                context4.getClass();
                dlsTextView10.setText(eVarR.a(context4));
            }
            if (lVar == null) {
                w0Var.p.setVisibility(8);
                w0Var.f80787m.setVisibility(8);
                w0Var.o.setVisibility(8);
                w0Var.C.setVisibility(8);
            } else {
                str = lVar.f81331c;
                ImageView imageView12 = w0Var.p;
                imageView12.setVisibility(orderTrackingStatusCardView.A(lVar, imageView12));
                DlsTextView dlsTextView11 = w0Var.f80787m;
                dlsTextView11.setVisibility(0);
                dlsTextView11.setText(lVar.b);
                dlsTextView11.setTextColor(lVar.f81333e);
                final int i23 = 2;
                dlsTextView11.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i110 = i23;
                        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.l lVar2 = lVar;
                        switch (i110) {
                            case 0:
                                lVar2.f81332d.invoke();
                                break;
                            case 1:
                                lVar2.f81332d.invoke();
                                break;
                            case 2:
                                int i111 = OrderTrackingStatusCardView.N;
                                lVar2.f81332d.invoke();
                                break;
                            default:
                                int i112 = OrderTrackingStatusCardView.N;
                                lVar2.f81332d.invoke();
                                break;
                        }
                    }
                });
                if (!orderTrackingStatusCardView.isSecondaryCTAPillExpandAnimating) {
                    Function2 function2 = lVar.f81334f;
                    WeakReference weakReference = new WeakReference(w0Var.n);
                    if (str != null || str.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    function2.invoke(weakReference, Boolean.valueOf(!z));
                }
                dlsTextView = w0Var.o;
                if (str != null) {
                    if (str.length() == 0) {
                        i6 = 8;
                        i5 = 0;
                    } else {
                        i5 = 0;
                        dlsTextView.setVisibility(0);
                        dlsTextView.setText(str);
                    }
                    final int i24 = 3;
                    w0Var.p.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.g
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            int i110 = i24;
                            in.swiggy.dls.componentkit.orderTracking.orderStatus.models.l lVar2 = lVar;
                            switch (i110) {
                                case 0:
                                    lVar2.f81332d.invoke();
                                    break;
                                case 1:
                                    lVar2.f81332d.invoke();
                                    break;
                                case 2:
                                    int i111 = OrderTrackingStatusCardView.N;
                                    lVar2.f81332d.invoke();
                                    break;
                                default:
                                    int i112 = OrderTrackingStatusCardView.N;
                                    lVar2.f81332d.invoke();
                                    break;
                            }
                        }
                    });
                    w0Var.C.setVisibility(i5);
                } else {
                    i5 = 0;
                    i6 = 8;
                }
                dlsTextView.setVisibility(i6);
                final int i25 = 3;
                w0Var.p.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i110 = i25;
                        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.l lVar2 = lVar;
                        switch (i110) {
                            case 0:
                                lVar2.f81332d.invoke();
                                break;
                            case 1:
                                lVar2.f81332d.invoke();
                                break;
                            case 2:
                                int i111 = OrderTrackingStatusCardView.N;
                                lVar2.f81332d.invoke();
                                break;
                            default:
                                int i112 = OrderTrackingStatusCardView.N;
                                lVar2.f81332d.invoke();
                                break;
                        }
                    }
                });
                w0Var.C.setVisibility(i5);
            }
            aVar = model.f81270g;
            arrayList = orderTrackingStatusCardView.f81259l;
            if (aVar == null) {
                w0Var.H.setVisibility(8);
                w0Var.I.setVisibility(8);
                orderTrackingStatusCardView.m(null);
            } else {
                FrameLayout frameLayout2 = w0Var.H;
                hVar = w0Var.f80786l;
                frameLayout = (FrameLayout) hVar.f44995d;
                viewStub = w0Var.s;
                frameLayout2.setVisibility(0);
                if (aVar instanceof in.swiggy.dls.componentkit.orderTracking.orderStatus.models.m) {
                    in.swiggy.dls.componentkit.orderTracking.orderStatus.models.m mVar = (in.swiggy.dls.componentkit.orderTracking.orderStatus.models.m) aVar;
                    viewStub.setVisibility(8);
                    frameLayout.setVisibility(0);
                    DlsTextView dlsTextView12 = (DlsTextView) hVar.b;
                    String str13 = mVar.f81335d;
                    list3 = mVar.f81337f;
                    dlsTextView12.setText(str13);
                    DlsTextView dlsTextView13 = (DlsTextView) hVar.f44994c;
                    dlsTextView13.setText(mVar.f81336e);
                    textColor4 = mVar.f81342k;
                    if (textColor4 == null) {
                        textColor4 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                    }
                    dlsTextView12.setTextColor(textColor4);
                    textColor5 = mVar.f81343l;
                    if (textColor5 == null) {
                        textColor5 = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                    }
                    dlsTextView13.setTextColor(textColor5);
                    FrameLayout frameLayout3 = (FrameLayout) hVar.f44996e;
                    frameLayout3.setVisibility(0);
                    try {
                        if (!list3.isEmpty() || list3.size() < 2) {
                            iArrD2 = CollectionsKt.D0(arrayList);
                        } else {
                            List list7 = list3;
                            ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(list7, 10));
                            Iterator it3 = list7.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add(Integer.valueOf(Color.parseColor((String) it3.next())));
                            }
                            iArrD2 = CollectionsKt.D0(arrayList3);
                        }
                    } catch (Exception unused) {
                        iArrD2 = CollectionsKt.D0(arrayList);
                    }
                    float dimensionPixelOffset2 = frameLayout3.getResources().getDimensionPixelOffset(in.swiggy.dls.componentkit.e.dls_ck_corner_radius_16dp);
                    float[] fArr3 = new float[8];
                    fArr3[0] = dimensionPixelOffset2;
                    fArr3[1] = dimensionPixelOffset2;
                    fArr3[2] = dimensionPixelOffset2;
                    fArr3[3] = dimensionPixelOffset2;
                    fArr3[4] = dimensionPixelOffset2;
                    fArr3[i4] = dimensionPixelOffset2;
                    fArr3[6] = dimensionPixelOffset2;
                    fArr3[7] = dimensionPixelOffset2;
                    frameLayout3.setBackground(d.a(mVar.f81338g, fArr3, iArrD2));
                    orderTrackingStatusCardView.n(mVar.f81341j);
                    orderTrackingStatusCardView.m(null);
                } else {
                    if (aVar instanceof in.swiggy.dls.componentkit.orderTracking.orderStatus.models.n) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    nVar = (in.swiggy.dls.componentkit.orderTracking.orderStatus.models.n) aVar;
                    list = nVar.f81349i;
                    frameLayout.setVisibility(8);
                    viewStub.setVisibility(0);
                    if (!orderTrackingStatusCardView.A) {
                        if (nVar.T() || orderTrackingStatusCardView.z) {
                            b0Var10 = orderTrackingStatusCardView.G;
                            if (b0Var10 != null) {
                                ((SlaTextSwitcher) b0Var10.f79028e).setCurrentText(nVar.f81344d);
                            }
                        } else {
                            b0 b0Var11 = orderTrackingStatusCardView.G;
                            if (b0Var11 != null) {
                                ((SlaTextSwitcher) b0Var11.f79028e).setCurrentText(nVar.f81345e);
                            }
                        }
                    }
                    b0Var = orderTrackingStatusCardView.G;
                    if (b0Var != null) {
                        b0Var.f79026c.setText(nVar.f81346f);
                    }
                    b0Var2 = orderTrackingStatusCardView.G;
                    if (b0Var2 != null) {
                        SlaTextSwitcher slaTextSwitcher = (SlaTextSwitcher) b0Var2.f79028e;
                        textColor3 = nVar.o;
                        if (textColor3 == null) {
                            textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                        }
                        slaTextSwitcher.setTextColor(textColor3);
                    }
                    b0Var3 = orderTrackingStatusCardView.G;
                    if (b0Var3 != null) {
                        DlsTextView dlsTextView14 = b0Var3.f79026c;
                        textColor2 = nVar.p;
                        if (textColor2 == null) {
                            textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                        }
                        dlsTextView14.setTextColor(textColor2);
                    }
                    dimensionPixelOffset = orderTrackingStatusCardView.getResources().getDimensionPixelOffset(in.swiggy.dls.componentkit.e.dls_ck_corner_radius_12dp);
                    fArr = new float[8];
                    fArr[0] = dimensionPixelOffset;
                    fArr[1] = dimensionPixelOffset;
                    fArr[2] = dimensionPixelOffset;
                    fArr[3] = dimensionPixelOffset;
                    fArr[4] = dimensionPixelOffset;
                    fArr[i4] = dimensionPixelOffset;
                    fArr[6] = dimensionPixelOffset;
                    fArr[7] = dimensionPixelOffset;
                    b0Var4 = orderTrackingStatusCardView.G;
                    if (b0Var4 != null && (motionLayout3 = (MotionLayout) b0Var4.f79033j) != null) {
                        try {
                            list2 = nVar.f81347g;
                            if (!list2.isEmpty() || list2.size() < 2) {
                                iArrD1 = CollectionsKt.D0(arrayList);
                            } else {
                                List list8 = list2;
                                ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(list8, 10));
                                Iterator it4 = list8.iterator();
                                while (it4.hasNext()) {
                                    arrayList4.add(Integer.valueOf(Color.parseColor((String) it4.next())));
                                }
                                iArrD1 = CollectionsKt.D0(arrayList4);
                            }
                        } catch (Exception unused2) {
                            iArrD1 = CollectionsKt.D0(arrayList);
                        }
                        motionLayout3.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(dimensionPixelOffset, 15));
                        motionLayout3.setClipToOutline(true);
                        GradientDrawable.Orientation orientation2 = nVar.f81348h;
                        orientation2.getClass();
                        GradientDrawable gradientDrawable3 = new GradientDrawable();
                        gradientDrawable3.setColors(iArrD1);
                        gradientDrawable3.setOrientation(orientation2);
                        gradientDrawable3.setShape(0);
                        gradientDrawable3.setGradientType(0);
                        gradientDrawable3.setCornerRadii(fArr);
                        motionLayout3.setBackground(new LayerDrawable(new GradientDrawable[]{gradientDrawable3}));
                    }
                    b0Var5 = orderTrackingStatusCardView.G;
                    if (b0Var5 != null) {
                        View view2 = b0Var5.f79029f;
                        try {
                            if (!list.isEmpty() || list.size() < 2) {
                                iArrD0 = CollectionsKt.D0(a0.j(0, 0));
                            } else {
                                List list9 = list;
                                ArrayList arrayList5 = new ArrayList(kotlin.collections.b0.q(list9, 10));
                                Iterator it5 = list9.iterator();
                                while (it5.hasNext()) {
                                    arrayList5.add(Integer.valueOf(Color.parseColor((String) it5.next())));
                                }
                                iArrD0 = CollectionsKt.D0(arrayList5);
                            }
                        } catch (Exception unused3) {
                            iArrD0 = CollectionsKt.D0(a0.j(0, 0));
                        }
                        view2.setBackground(d.a(nVar.f81350j, fArr, iArrD0));
                    }
                    kVar = nVar.f81352l;
                    if (kVar != null) {
                        str2 = kVar.f81328a;
                    } else {
                        str2 = null;
                    }
                    if (str2 != null || str2.length() == 0) {
                        b0Var6 = orderTrackingStatusCardView.G;
                        if (b0Var6 != null) {
                            ((ImageView) b0Var6.f79031h).setVisibility(8);
                        }
                    } else {
                        b0 b0Var12 = orderTrackingStatusCardView.G;
                        if (b0Var12 != null) {
                            ImageView imageView13 = (ImageView) b0Var12.f79031h;
                            nVar.n.a(nVar.f81353m.b(imageView13.getHeight(), imageView13.getWidth(), str2), imageView13, new in.swiggy.android.commonsui.view.k(imageView13));
                        }
                    }
                    b0Var7 = orderTrackingStatusCardView.G;
                    if (b0Var7 != null) {
                        linearLayout = (LinearLayout) b0Var7.f79030g;
                        if (kVar != null || (textColor = kVar.b) == null) {
                            color = linearLayout.getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_transparent);
                        } else {
                            Context context5 = linearLayout.getContext();
                            Resources.Theme theme = linearLayout.getContext().getTheme();
                            theme.getClass();
                            color = context5.getColor(kotlin.jvm.internal.m.O(theme, textColor.getColorAttr()));
                        }
                        linearLayout.setBackgroundColor(color);
                    }
                    if (nVar.T()) {
                        orderTrackingStatusCardView.z = true;
                        orderTrackingStatusCardView.A = false;
                        b0Var8 = orderTrackingStatusCardView.G;
                        if (b0Var8 != null && (motionLayout = (MotionLayout) b0Var8.f79033j) != null) {
                            motionLayout.setProgress(1.0f);
                        }
                    } else if (!orderTrackingStatusCardView.z) {
                        orderTrackingStatusCardView.z = true;
                        orderTrackingStatusCardView.A = true;
                        b0Var9 = orderTrackingStatusCardView.G;
                        if (b0Var9 != null && (motionLayout2 = (MotionLayout) b0Var9.f79033j) != null) {
                            in.swiggy.android.splashrevamped.helper.e eVar12 = new in.swiggy.android.splashrevamped.helper.e(21, orderTrackingStatusCardView, nVar);
                            bVar = orderTrackingStatusCardView.model;
                            if (bVar != null || (observableBoolean = (aVar2 = bVar.o).b) == null || !observableBoolean.b || (str3 = aVar2.f81262a) == null || str3.length() == 0) {
                                j2 = 800;
                            } else {
                                j2 = 3100;
                            }
                            motionLayout2.postDelayed(eVar12, j2);
                        }
                    }
                    orderTrackingStatusCardView.n(nVar.f81351k);
                    if (kVar != null) {
                        yVar = kVar.f81329c;
                    } else {
                        yVar = null;
                    }
                    orderTrackingStatusCardView.m(yVar);
                }
            }
            orderTrackingStatusCardView.z(model.f81271h);
            orderTrackingStatusCardView.setDividerVisibility(model.f81272i);
            oVar = model.f81266c;
            if (oVar != null) {
                final in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f fVar4 = oVar.f81354a;
                eVar5 = fVar4.f81313a;
                list4 = oVar.f81355c;
                str5 = fVar4.b;
                DlsTextView dlsTextView15 = w0Var.v;
                Context context6 = orderTrackingStatusCardView.getContext();
                context6.getClass();
                dlsTextView15.setText(eVar5.a(context6));
                if (!Intrinsics.e(str5, orderTrackingStatusCardView.y)) {
                    orderTrackingStatusCardView.x = null;
                    orderTrackingStatusCardView.y = null;
                }
                LinearLayout linearLayout3 = w0Var.t;
                imageView8 = w0Var.u;
                final int i26 = 0;
                linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        int i27 = i26;
                        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f fVar5 = fVar4;
                        switch (i27) {
                            case 0:
                                int i28 = OrderTrackingStatusCardView.N;
                                fVar5.f81315d.invoke();
                                break;
                            case 1:
                                int i29 = OrderTrackingStatusCardView.N;
                                if (fVar5 != null) {
                                    fVar5.f81315d.invoke();
                                }
                                break;
                            case 2:
                                int i210 = OrderTrackingStatusCardView.N;
                                fVar5.f81315d.invoke();
                                break;
                            default:
                                int i211 = OrderTrackingStatusCardView.N;
                                fVar5.f81315d.invoke();
                                break;
                        }
                    }
                });
                bVar2 = new in.swiggy.android.widget.text.info.widget.compose.b(3, fVar4, orderTrackingStatusCardView, oVar);
                if (str5 != null) {
                    bVar2.invoke(eVar5, str5);
                }
                eVar6 = oVar.f81356d;
                if (eVar6 != null) {
                    in.swiggy.android.dls.imageloading.h hVar8 = eVar6.b;
                    String str14 = eVar6.f45173a;
                    int i27 = orderTrackingStatusCardView.f81250c;
                    eVar6.f45174c.a(hVar8.b(i27, i27, str14), imageView8, new in.swiggy.android.commonsui.view.k(imageView8));
                }
                GradientDrawable gradientDrawable4 = new GradientDrawable();
                try {
                    if (!list4.isEmpty() || list4.size() < 2) {
                        iArrD3 = CollectionsKt.D0(arrayList);
                    } else {
                        List list10 = list4;
                        ArrayList arrayList6 = new ArrayList(kotlin.collections.b0.q(list10, 10));
                        Iterator it6 = list10.iterator();
                        while (it6.hasNext()) {
                            arrayList6.add(Integer.valueOf(Color.parseColor((String) it6.next())));
                        }
                        iArrD3 = CollectionsKt.D0(arrayList6);
                    }
                } catch (Exception unused4) {
                    iArrD3 = CollectionsKt.D0(arrayList);
                }
                gradientDrawable4.setColors(iArrD3);
                gradientDrawable4.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                i7 = 0;
                gradientDrawable4.setGradientType(0);
                gradientDrawable4.setShape(0);
                linearLayout3.setBackground(gradientDrawable4);
                linearLayout3.setClipToOutline(true);
                linearLayout3.setOutlineProvider(new q(orderTrackingStatusCardView, 3));
                linearLayout3.setVisibility(0);
            } else {
                i7 = 0;
                w0Var.t.setVisibility(8);
            }
            if (jVar3 != 0) {
                DlsTextView dlsTextView16 = w0Var.L;
                imageView7 = w0Var.K;
                jVar = jVar3;
                dlsTextView16.setText(jVar.b);
                dlsTextView16.setVisibility(i7);
                dlsTextView16.setTextColor(jVar.f81327c);
                eVar4 = jVar.f81326a;
                if (eVar4 != null) {
                    in.swiggy.android.dls.imageloading.g gVar2 = eVar4.f45174c;
                    in.swiggy.android.dls.imageloading.h hVar9 = eVar4.b;
                    String str15 = eVar4.f45173a;
                    int i28 = orderTrackingStatusCardView.f81252e;
                    gVar2.a(hVar9.b(i28, i28, str15), imageView7, new in.swiggy.android.commonsui.view.k(imageView7));
                }
                i8 = 8;
            } else {
                jVar = jVar3;
                i8 = 8;
                w0Var.L.setVisibility(8);
                w0Var.K.setVisibility(8);
            }
            if (jVar != null) {
                eVar2 = jVar.f81326a;
            } else {
                eVar2 = null;
            }
            if (eVar2 == null) {
                w0Var.K.setVisibility(i8);
            }
            eVar3 = model.p;
            if (eVar3 != null) {
                orderTrackingStatusCardView.getRatingItemsRowStub().setVisibility(0);
                dlsCkRatingItemsRow = orderTrackingStatusCardView.D;
                if (dlsCkRatingItemsRow != null) {
                    dlsCkRatingItemsRow.setDataModel(eVar3);
                }
            } else {
                orderTrackingStatusCardView.getRatingItemsRowStub().setVisibility(8);
            }
            z2 = model.f81275l;
            zVar = model.f81276m;
            if (z2) {
                w0Var.E.setVisibility(0);
                jVar2 = orderTrackingStatusCardView.C;
                if (jVar2 != null) {
                    imageView = (ImageView) jVar2.f32420c;
                } else {
                    imageView = null;
                }
                if (jVar2 != null) {
                    imageView2 = (ImageView) jVar2.f32421d;
                } else {
                    imageView2 = null;
                }
                if (jVar2 != null) {
                    imageView3 = (ImageView) jVar2.f32422e;
                } else {
                    imageView3 = null;
                }
                if (jVar2 != null) {
                    imageView4 = (ImageView) jVar2.f32423f;
                } else {
                    imageView4 = null;
                }
                if (jVar2 != null) {
                    imageView5 = (ImageView) jVar2.f32424g;
                } else {
                    imageView5 = null;
                }
                listJ = a0.j(imageView, imageView2, imageView3, imageView4, imageView5);
                i10 = 0;
                for (Object obj : listJ) {
                    i11 = i10 + 1;
                    if (i10 >= 0) {
                        a0.p();
                        throw null;
                    }
                    imageView6 = (ImageView) obj;
                    if (imageView6 != null) {
                        imageView6.setOnClickListener(new in.swiggy.android.categoryTab.e(orderTrackingStatusCardView, listJ, i10, zVar));
                    }
                    i10 = i11;
                }
            } else {
                w0Var.E.setVisibility(8);
            }
            if (lVar != null && dVar3 == null && dVar2 == null) {
                z3 = false;
            } else {
                z3 = true;
            }
            ConstraintLayout constraintLayout7 = w0Var.B;
            if (z3) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            constraintLayout7.setVisibility(i9);
            orderTrackingStatusCardView.v(aVar5);
            str4 = aVar6.f81262a;
            if (str4 == null) {
                str4 = "";
            }
            observableBoolean2 = aVar6.b;
            length = str4.length();
            viewStub2 = w0Var.r;
            if (length == 0) {
                viewStub2.setVisibility(8);
            } else {
                viewStub2.setVisibility(0);
                hVar2 = orderTrackingStatusCardView.F;
                if (hVar2 != null) {
                    ((DLSLottieAnimationView) hVar2.b).setAnimationFromUrl(str4);
                }
                hVar3 = orderTrackingStatusCardView.F;
                if (hVar3 != null) {
                    ((DLSLottieAnimationView) hVar3.b).setFailureListener(new com.airbnb.lottie.f(i4));
                }
                if (observableBoolean2 != null || !observableBoolean2.b) {
                    hVar4 = orderTrackingStatusCardView.F;
                    if (hVar4 != null) {
                        ((DLSLottieAnimationView) hVar4.b).i();
                    }
                } else if (!orderTrackingStatusCardView.isSetDataModelFromMinimized && (hVar5 = orderTrackingStatusCardView.F) != null) {
                    ((DLSLottieAnimationView) hVar5.b).j();
                }
            }
            orderTrackingStatusCardView.setupOtgStampPlaceHolderVisibility(aVar6.f81263c);
            orderTrackingStatusCardView.isSetDataModelFromMinimized = false;
        }
        DlsTextView dlsTextView17 = w0Var.M;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.i iVar3 = (in.swiggy.dls.componentkit.orderTracking.orderStatus.models.i) cVar;
        dlsTextView17.setText(iVar3.b);
        dlsTextView17.setTextColor(iVar3.f81323c);
        dlsTextView17.setVisibility(0);
        final in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f fVar5 = iVar3.f81324d;
        if (!Intrinsics.e(fVar5 != null ? fVar5.b : null, orderTrackingStatusCardView.q)) {
            orderTrackingStatusCardView.p = null;
            orderTrackingStatusCardView.q = null;
        }
        DlsWordEllipsisTextView dlsWordEllipsisTextView = w0Var.J;
        if (fVar5 != null) {
            in.swiggy.android.dls.span.e eVar13 = fVar5.f81313a;
            eVar13.b(TextColor.TEXT_COLOR_LOW_EMPHASIS);
            Context context7 = dlsWordEllipsisTextView.getContext();
            context7.getClass();
            SpannableStringBuilder spannableStringBuilderA = eVar13.a(context7);
            String str16 = fVar5.b;
            if (str16 == null || str16.length() == 0) {
                dlsWordEllipsisTextView.setEllipsize(null);
                dlsWordEllipsisTextView.setOriginalText(spannableStringBuilderA);
                dlsWordEllipsisTextView.setText(spannableStringBuilderA);
            } else {
                dlsWordEllipsisTextView.setPlainEllipsisText(spannableStringBuilderA);
            }
            dlsWordEllipsisTextView.setVisibility(0);
        } else {
            dlsWordEllipsisTextView.setVisibility(8);
        }
        final int i29 = 1;
        dlsWordEllipsisTextView.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i210 = i29;
                in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f fVar6 = fVar5;
                switch (i210) {
                    case 0:
                        int i211 = OrderTrackingStatusCardView.N;
                        fVar6.f81315d.invoke();
                        break;
                    case 1:
                        int i212 = OrderTrackingStatusCardView.N;
                        if (fVar6 != null) {
                            fVar6.f81315d.invoke();
                        }
                        break;
                    case 2:
                        int i213 = OrderTrackingStatusCardView.N;
                        fVar6.f81315d.invoke();
                        break;
                    default:
                        int i214 = OrderTrackingStatusCardView.N;
                        fVar6.f81315d.invoke();
                        break;
                }
            }
        });
        String str17 = fVar5 != null ? fVar5.b : null;
        in.swiggy.android.dls.span.e eVar14 = fVar5 != null ? fVar5.f81313a : null;
        v vVar2 = new v(fVar5, this, cVar, dlsWordEllipsisTextView, 12);
        orderTrackingStatusCardView = this;
        if (str17 != null && eVar14 != null) {
            vVar2.invoke(str17, eVar14);
        }
        w0Var.f80783i.setVisibility(8);
        if (lVar == null) {
            w0Var.p.setVisibility(8);
            w0Var.f80787m.setVisibility(8);
            w0Var.o.setVisibility(8);
            w0Var.C.setVisibility(8);
        } else {
            str = lVar.f81331c;
            ImageView imageView14 = w0Var.p;
            imageView14.setVisibility(orderTrackingStatusCardView.A(lVar, imageView14));
            DlsTextView dlsTextView18 = w0Var.f80787m;
            dlsTextView18.setVisibility(0);
            dlsTextView18.setText(lVar.b);
            dlsTextView18.setTextColor(lVar.f81333e);
            final int i210 = 2;
            dlsTextView18.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    int i110 = i210;
                    in.swiggy.dls.componentkit.orderTracking.orderStatus.models.l lVar2 = lVar;
                    switch (i110) {
                        case 0:
                            lVar2.f81332d.invoke();
                            break;
                        case 1:
                            lVar2.f81332d.invoke();
                            break;
                        case 2:
                            int i111 = OrderTrackingStatusCardView.N;
                            lVar2.f81332d.invoke();
                            break;
                        default:
                            int i112 = OrderTrackingStatusCardView.N;
                            lVar2.f81332d.invoke();
                            break;
                    }
                }
            });
            if (!orderTrackingStatusCardView.isSecondaryCTAPillExpandAnimating) {
                Function2 function3 = lVar.f81334f;
                WeakReference weakReference2 = new WeakReference(w0Var.n);
                if (str != null) {
                    z = true;
                } else {
                    z = true;
                }
                function3.invoke(weakReference2, Boolean.valueOf(!z));
            }
            dlsTextView = w0Var.o;
            if (str != null) {
                if (str.length() == 0) {
                    i6 = 8;
                    i5 = 0;
                } else {
                    i5 = 0;
                    dlsTextView.setVisibility(0);
                    dlsTextView.setText(str);
                }
                final int i211 = 3;
                w0Var.p.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        int i110 = i211;
                        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.l lVar2 = lVar;
                        switch (i110) {
                            case 0:
                                lVar2.f81332d.invoke();
                                break;
                            case 1:
                                lVar2.f81332d.invoke();
                                break;
                            case 2:
                                int i111 = OrderTrackingStatusCardView.N;
                                lVar2.f81332d.invoke();
                                break;
                            default:
                                int i112 = OrderTrackingStatusCardView.N;
                                lVar2.f81332d.invoke();
                                break;
                        }
                    }
                });
                w0Var.C.setVisibility(i5);
            } else {
                i5 = 0;
                i6 = 8;
            }
            dlsTextView.setVisibility(i6);
            final int i212 = 3;
            w0Var.p.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    int i110 = i212;
                    in.swiggy.dls.componentkit.orderTracking.orderStatus.models.l lVar2 = lVar;
                    switch (i110) {
                        case 0:
                            lVar2.f81332d.invoke();
                            break;
                        case 1:
                            lVar2.f81332d.invoke();
                            break;
                        case 2:
                            int i111 = OrderTrackingStatusCardView.N;
                            lVar2.f81332d.invoke();
                            break;
                        default:
                            int i112 = OrderTrackingStatusCardView.N;
                            lVar2.f81332d.invoke();
                            break;
                    }
                }
            });
            w0Var.C.setVisibility(i5);
        }
        aVar = model.f81270g;
        arrayList = orderTrackingStatusCardView.f81259l;
        if (aVar == null) {
            w0Var.H.setVisibility(8);
            w0Var.I.setVisibility(8);
            orderTrackingStatusCardView.m(null);
        } else {
            FrameLayout frameLayout4 = w0Var.H;
            hVar = w0Var.f80786l;
            frameLayout = (FrameLayout) hVar.f44995d;
            viewStub = w0Var.s;
            frameLayout4.setVisibility(0);
            if (aVar instanceof in.swiggy.dls.componentkit.orderTracking.orderStatus.models.m) {
                in.swiggy.dls.componentkit.orderTracking.orderStatus.models.m mVar2 = (in.swiggy.dls.componentkit.orderTracking.orderStatus.models.m) aVar;
                viewStub.setVisibility(8);
                frameLayout.setVisibility(0);
                DlsTextView dlsTextView19 = (DlsTextView) hVar.b;
                String str18 = mVar2.f81335d;
                list3 = mVar2.f81337f;
                dlsTextView19.setText(str18);
                DlsTextView dlsTextView110 = (DlsTextView) hVar.f44994c;
                dlsTextView110.setText(mVar2.f81336e);
                textColor4 = mVar2.f81342k;
                if (textColor4 == null) {
                    textColor4 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                }
                dlsTextView19.setTextColor(textColor4);
                textColor5 = mVar2.f81343l;
                if (textColor5 == null) {
                    textColor5 = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                }
                dlsTextView110.setTextColor(textColor5);
                FrameLayout frameLayout5 = (FrameLayout) hVar.f44996e;
                frameLayout5.setVisibility(0);
                if (list3.isEmpty()) {
                    iArrD2 = CollectionsKt.D0(arrayList);
                } else {
                    iArrD2 = CollectionsKt.D0(arrayList);
                }
                float dimensionPixelOffset3 = frameLayout5.getResources().getDimensionPixelOffset(in.swiggy.dls.componentkit.e.dls_ck_corner_radius_16dp);
                float[] fArr4 = new float[8];
                fArr4[0] = dimensionPixelOffset3;
                fArr4[1] = dimensionPixelOffset3;
                fArr4[2] = dimensionPixelOffset3;
                fArr4[3] = dimensionPixelOffset3;
                fArr4[4] = dimensionPixelOffset3;
                fArr4[i4] = dimensionPixelOffset3;
                fArr4[6] = dimensionPixelOffset3;
                fArr4[7] = dimensionPixelOffset3;
                frameLayout5.setBackground(d.a(mVar2.f81338g, fArr4, iArrD2));
                orderTrackingStatusCardView.n(mVar2.f81341j);
                orderTrackingStatusCardView.m(null);
            } else {
                if (aVar instanceof in.swiggy.dls.componentkit.orderTracking.orderStatus.models.n) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                nVar = (in.swiggy.dls.componentkit.orderTracking.orderStatus.models.n) aVar;
                list = nVar.f81349i;
                frameLayout.setVisibility(8);
                viewStub.setVisibility(0);
                if (!orderTrackingStatusCardView.A) {
                    if (nVar.T()) {
                        b0Var10 = orderTrackingStatusCardView.G;
                        if (b0Var10 != null) {
                            ((SlaTextSwitcher) b0Var10.f79028e).setCurrentText(nVar.f81344d);
                        }
                    } else {
                        b0Var10 = orderTrackingStatusCardView.G;
                        if (b0Var10 != null) {
                            ((SlaTextSwitcher) b0Var10.f79028e).setCurrentText(nVar.f81344d);
                        }
                    }
                }
                b0Var = orderTrackingStatusCardView.G;
                if (b0Var != null) {
                    b0Var.f79026c.setText(nVar.f81346f);
                }
                b0Var2 = orderTrackingStatusCardView.G;
                if (b0Var2 != null) {
                    SlaTextSwitcher slaTextSwitcher2 = (SlaTextSwitcher) b0Var2.f79028e;
                    textColor3 = nVar.o;
                    if (textColor3 == null) {
                        textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                    }
                    slaTextSwitcher2.setTextColor(textColor3);
                }
                b0Var3 = orderTrackingStatusCardView.G;
                if (b0Var3 != null) {
                    DlsTextView dlsTextView111 = b0Var3.f79026c;
                    textColor2 = nVar.p;
                    if (textColor2 == null) {
                        textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                    }
                    dlsTextView111.setTextColor(textColor2);
                }
                dimensionPixelOffset = orderTrackingStatusCardView.getResources().getDimensionPixelOffset(in.swiggy.dls.componentkit.e.dls_ck_corner_radius_12dp);
                fArr = new float[8];
                fArr[0] = dimensionPixelOffset;
                fArr[1] = dimensionPixelOffset;
                fArr[2] = dimensionPixelOffset;
                fArr[3] = dimensionPixelOffset;
                fArr[4] = dimensionPixelOffset;
                fArr[i4] = dimensionPixelOffset;
                fArr[6] = dimensionPixelOffset;
                fArr[7] = dimensionPixelOffset;
                b0Var4 = orderTrackingStatusCardView.G;
                if (b0Var4 != null) {
                    list2 = nVar.f81347g;
                    if (list2.isEmpty()) {
                        iArrD1 = CollectionsKt.D0(arrayList);
                    } else {
                        iArrD1 = CollectionsKt.D0(arrayList);
                    }
                    motionLayout3.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(dimensionPixelOffset, 15));
                    motionLayout3.setClipToOutline(true);
                    GradientDrawable.Orientation orientation3 = nVar.f81348h;
                    orientation3.getClass();
                    GradientDrawable gradientDrawable5 = new GradientDrawable();
                    gradientDrawable5.setColors(iArrD1);
                    gradientDrawable5.setOrientation(orientation3);
                    gradientDrawable5.setShape(0);
                    gradientDrawable5.setGradientType(0);
                    gradientDrawable5.setCornerRadii(fArr);
                    motionLayout3.setBackground(new LayerDrawable(new GradientDrawable[]{gradientDrawable5}));
                }
                b0Var5 = orderTrackingStatusCardView.G;
                if (b0Var5 != null) {
                    View view3 = b0Var5.f79029f;
                    if (list.isEmpty()) {
                        iArrD0 = CollectionsKt.D0(a0.j(0, 0));
                    } else {
                        iArrD0 = CollectionsKt.D0(a0.j(0, 0));
                    }
                    view3.setBackground(d.a(nVar.f81350j, fArr, iArrD0));
                }
                kVar = nVar.f81352l;
                if (kVar != null) {
                    str2 = kVar.f81328a;
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    b0Var6 = orderTrackingStatusCardView.G;
                    if (b0Var6 != null) {
                        ((ImageView) b0Var6.f79031h).setVisibility(8);
                    }
                } else {
                    b0Var6 = orderTrackingStatusCardView.G;
                    if (b0Var6 != null) {
                        ((ImageView) b0Var6.f79031h).setVisibility(8);
                    }
                }
                b0Var7 = orderTrackingStatusCardView.G;
                if (b0Var7 != null) {
                    linearLayout = (LinearLayout) b0Var7.f79030g;
                    if (kVar != null) {
                        color = linearLayout.getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_transparent);
                    } else {
                        color = linearLayout.getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_transparent);
                    }
                    linearLayout.setBackgroundColor(color);
                }
                if (nVar.T()) {
                    orderTrackingStatusCardView.z = true;
                    orderTrackingStatusCardView.A = false;
                    b0Var8 = orderTrackingStatusCardView.G;
                    if (b0Var8 != null) {
                        motionLayout.setProgress(1.0f);
                    }
                } else if (!orderTrackingStatusCardView.z) {
                    orderTrackingStatusCardView.z = true;
                    orderTrackingStatusCardView.A = true;
                    b0Var9 = orderTrackingStatusCardView.G;
                    if (b0Var9 != null) {
                        in.swiggy.android.splashrevamped.helper.e eVar15 = new in.swiggy.android.splashrevamped.helper.e(21, orderTrackingStatusCardView, nVar);
                        bVar = orderTrackingStatusCardView.model;
                        if (bVar != null) {
                            j2 = 800;
                        } else {
                            j2 = 800;
                        }
                        motionLayout2.postDelayed(eVar15, j2);
                    }
                }
                orderTrackingStatusCardView.n(nVar.f81351k);
                if (kVar != null) {
                    yVar = kVar.f81329c;
                } else {
                    yVar = null;
                }
                orderTrackingStatusCardView.m(yVar);
            }
        }
        orderTrackingStatusCardView.z(model.f81271h);
        orderTrackingStatusCardView.setDividerVisibility(model.f81272i);
        oVar = model.f81266c;
        if (oVar != null) {
            final in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f fVar6 = oVar.f81354a;
            eVar5 = fVar6.f81313a;
            list4 = oVar.f81355c;
            str5 = fVar6.b;
            DlsTextView dlsTextView112 = w0Var.v;
            Context context8 = orderTrackingStatusCardView.getContext();
            context8.getClass();
            dlsTextView112.setText(eVar5.a(context8));
            if (!Intrinsics.e(str5, orderTrackingStatusCardView.y)) {
                orderTrackingStatusCardView.x = null;
                orderTrackingStatusCardView.y = null;
            }
            LinearLayout linearLayout4 = w0Var.t;
            imageView8 = w0Var.u;
            final int i213 = 0;
            linearLayout4.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.orderTracking.orderStatus.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    int i214 = i213;
                    in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f fVar7 = fVar6;
                    switch (i214) {
                        case 0:
                            int i215 = OrderTrackingStatusCardView.N;
                            fVar7.f81315d.invoke();
                            break;
                        case 1:
                            int i216 = OrderTrackingStatusCardView.N;
                            if (fVar7 != null) {
                                fVar7.f81315d.invoke();
                            }
                            break;
                        case 2:
                            int i217 = OrderTrackingStatusCardView.N;
                            fVar7.f81315d.invoke();
                            break;
                        default:
                            int i218 = OrderTrackingStatusCardView.N;
                            fVar7.f81315d.invoke();
                            break;
                    }
                }
            });
            bVar2 = new in.swiggy.android.widget.text.info.widget.compose.b(3, fVar6, orderTrackingStatusCardView, oVar);
            if (str5 != null) {
                bVar2.invoke(eVar5, str5);
            }
            eVar6 = oVar.f81356d;
            if (eVar6 != null) {
                in.swiggy.android.dls.imageloading.h hVar10 = eVar6.b;
                String str19 = eVar6.f45173a;
                int i214 = orderTrackingStatusCardView.f81250c;
                eVar6.f45174c.a(hVar10.b(i214, i214, str19), imageView8, new in.swiggy.android.commonsui.view.k(imageView8));
            }
            GradientDrawable gradientDrawable6 = new GradientDrawable();
            if (list4.isEmpty()) {
                iArrD3 = CollectionsKt.D0(arrayList);
            } else {
                iArrD3 = CollectionsKt.D0(arrayList);
            }
            gradientDrawable6.setColors(iArrD3);
            gradientDrawable6.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            i7 = 0;
            gradientDrawable6.setGradientType(0);
            gradientDrawable6.setShape(0);
            linearLayout4.setBackground(gradientDrawable6);
            linearLayout4.setClipToOutline(true);
            linearLayout4.setOutlineProvider(new q(orderTrackingStatusCardView, 3));
            linearLayout4.setVisibility(0);
        } else {
            i7 = 0;
            w0Var.t.setVisibility(8);
        }
        if (jVar3 != 0) {
            DlsTextView dlsTextView113 = w0Var.L;
            imageView7 = w0Var.K;
            jVar = jVar3;
            dlsTextView113.setText(jVar.b);
            dlsTextView113.setVisibility(i7);
            dlsTextView113.setTextColor(jVar.f81327c);
            eVar4 = jVar.f81326a;
            if (eVar4 != null) {
                in.swiggy.android.dls.imageloading.g gVar3 = eVar4.f45174c;
                in.swiggy.android.dls.imageloading.h hVar11 = eVar4.b;
                String str110 = eVar4.f45173a;
                int i215 = orderTrackingStatusCardView.f81252e;
                gVar3.a(hVar11.b(i215, i215, str110), imageView7, new in.swiggy.android.commonsui.view.k(imageView7));
            }
            i8 = 8;
        } else {
            jVar = jVar3;
            i8 = 8;
            w0Var.L.setVisibility(8);
            w0Var.K.setVisibility(8);
        }
        if (jVar != null) {
            eVar2 = jVar.f81326a;
        } else {
            eVar2 = null;
        }
        if (eVar2 == null) {
            w0Var.K.setVisibility(i8);
        }
        eVar3 = model.p;
        if (eVar3 != null) {
            orderTrackingStatusCardView.getRatingItemsRowStub().setVisibility(0);
            dlsCkRatingItemsRow = orderTrackingStatusCardView.D;
            if (dlsCkRatingItemsRow != null) {
                dlsCkRatingItemsRow.setDataModel(eVar3);
            }
        } else {
            orderTrackingStatusCardView.getRatingItemsRowStub().setVisibility(8);
        }
        z2 = model.f81275l;
        zVar = model.f81276m;
        if (z2) {
            w0Var.E.setVisibility(0);
            jVar2 = orderTrackingStatusCardView.C;
            if (jVar2 != null) {
                imageView = (ImageView) jVar2.f32420c;
            } else {
                imageView = null;
            }
            if (jVar2 != null) {
                imageView2 = (ImageView) jVar2.f32421d;
            } else {
                imageView2 = null;
            }
            if (jVar2 != null) {
                imageView3 = (ImageView) jVar2.f32422e;
            } else {
                imageView3 = null;
            }
            if (jVar2 != null) {
                imageView4 = (ImageView) jVar2.f32423f;
            } else {
                imageView4 = null;
            }
            if (jVar2 != null) {
                imageView5 = (ImageView) jVar2.f32424g;
            } else {
                imageView5 = null;
            }
            listJ = a0.j(imageView, imageView2, imageView3, imageView4, imageView5);
            i10 = 0;
            while (r3.hasNext()) {
                i11 = i10 + 1;
                if (i10 >= 0) {
                    a0.p();
                    throw null;
                }
                imageView6 = (ImageView) obj;
                if (imageView6 != null) {
                    imageView6.setOnClickListener(new in.swiggy.android.categoryTab.e(orderTrackingStatusCardView, listJ, i10, zVar));
                }
                i10 = i11;
            }
        } else {
            w0Var.E.setVisibility(8);
        }
        if (lVar != null) {
            z3 = true;
        } else {
            z3 = true;
        }
        ConstraintLayout constraintLayout8 = w0Var.B;
        if (z3) {
            i9 = 0;
        } else {
            i9 = 8;
        }
        constraintLayout8.setVisibility(i9);
        orderTrackingStatusCardView.v(aVar5);
        str4 = aVar6.f81262a;
        if (str4 == null) {
            str4 = "";
        }
        observableBoolean2 = aVar6.b;
        length = str4.length();
        viewStub2 = w0Var.r;
        if (length == 0) {
            viewStub2.setVisibility(8);
        } else {
            viewStub2.setVisibility(0);
            hVar2 = orderTrackingStatusCardView.F;
            if (hVar2 != null) {
                ((DLSLottieAnimationView) hVar2.b).setAnimationFromUrl(str4);
            }
            hVar3 = orderTrackingStatusCardView.F;
            if (hVar3 != null) {
                ((DLSLottieAnimationView) hVar3.b).setFailureListener(new com.airbnb.lottie.f(i4));
            }
            if (observableBoolean2 != null) {
                hVar4 = orderTrackingStatusCardView.F;
                if (hVar4 != null) {
                    ((DLSLottieAnimationView) hVar4.b).i();
                }
            } else {
                hVar4 = orderTrackingStatusCardView.F;
                if (hVar4 != null) {
                    ((DLSLottieAnimationView) hVar4.b).i();
                }
            }
        }
        orderTrackingStatusCardView.setupOtgStampPlaceHolderVisibility(aVar6.f81263c);
        orderTrackingStatusCardView.isSetDataModelFromMinimized = false;
    }

    public final void setDividerVisibility(boolean visible) {
        this.binding.q.setVisibility(visible ? 0 : 8);
    }

    public final void setMinimized$dls_component_kit(boolean z) {
        this.isMinimized = z;
    }

    public final void setModel(b bVar) {
        this.model = bVar;
    }

    public final void setSecondaryCTAPillExpandAnimating$dls_component_kit(boolean z) {
        this.isSecondaryCTAPillExpandAnimating = z;
    }

    public final void setSetDataModelFromMinimized$dls_component_kit(boolean z) {
        this.isSetDataModelFromMinimized = z;
    }

    public final void setupOtgStampPlaceHolderVisibility(boolean isOtgStampPresent) {
        Resources resources;
        w0 w0Var = this.binding;
        ViewGroup.LayoutParams layoutParams = w0Var.v.getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        View view = w0Var.A;
        if (isOtgStampPresent) {
            view.setVisibility(0);
            marginLayoutParams.setMarginEnd(0);
        } else {
            view.setVisibility(8);
            Context context = getContext();
            marginLayoutParams.setMarginEnd((int) TypedValue.applyDimension(1, 8.0f, (context == null || (resources = context.getResources()) == null) ? null : resources.getDisplayMetrics()));
        }
        w0Var.v.setLayoutParams(marginLayoutParams);
    }

    public final void t(in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d dVar, Function0 function0, ViewStub viewStub) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        dVar.getClass();
        viewStub.getClass();
        viewStub.setVisibility(0);
        m2 m2Var = (m2) function0.invoke();
        if (m2Var != null && (constraintLayout2 = m2Var.f80592a) != null) {
            constraintLayout2.setVisibility(0);
        }
        if (m2Var != null && (constraintLayout = m2Var.f80592a) != null) {
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams.width = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_72dp);
                constraintLayout.setLayoutParams(layoutParams);
            }
        }
        if (m2Var != null) {
            ImageView imageView = m2Var.f80593c;
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams2.width = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_72dp);
                imageView.setLayoutParams(layoutParams2);
            }
        }
        if (m2Var != null) {
            m2Var.b.setVisibility(8);
        }
        if (m2Var != null) {
            m2Var.f80594d.setVisibility(8);
        }
        x(dVar.f81310a, this.f81257j, dVar.b, m2Var);
    }

    public final void u() {
        boolean z = this.isMinimized;
        w0 w0Var = this.binding;
        boolean z2 = z && w0Var.f80784j.getVisibility() == 0;
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_161dp);
        if (z2) {
            dimensionPixelSize -= getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_chest_of_drawer_height);
        }
        ConstraintLayout constraintLayout = w0Var.y.f79264d;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        ((ViewGroup.MarginLayoutParams) eVar).height = dimensionPixelSize;
        constraintLayout.setLayoutParams(eVar);
        LottieAnimationView lottieAnimationView = w0Var.f80785k;
        ViewGroup.LayoutParams layoutParams2 = lottieAnimationView.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
        ((ViewGroup.MarginLayoutParams) eVar2).height = dimensionPixelSize;
        lottieAnimationView.setLayoutParams(eVar2);
        LinearLayout linearLayout = w0Var.f80784j;
        ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
        if (layoutParams3 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar3 = (androidx.constraintlayout.widget.e) layoutParams3;
        if (z2) {
            eVar3.f9453i = -1;
            eVar3.f9454j = in.swiggy.dls.componentkit.g.minimized_mode_container;
            eVar3.f9456l = -1;
            ((ViewGroup.MarginLayoutParams) eVar3).topMargin = 0;
        } else {
            eVar3.f9453i = -1;
            eVar3.f9454j = in.swiggy.dls.componentkit.g.primary_bottom_cta_container;
            eVar3.f9456l = 0;
            ((ViewGroup.MarginLayoutParams) eVar3).topMargin = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_chest_of_drawer_margin_top);
        }
        linearLayout.setLayoutParams(eVar3);
        boolean z3 = w0Var.f80784j.getVisibility() == 0;
        int i2 = (int) (getResources().getDisplayMetrics().density * 5.0f);
        BlockTouchFrameLayout blockTouchFrameLayout = w0Var.x;
        ViewGroup.LayoutParams layoutParams4 = blockTouchFrameLayout.getLayoutParams();
        if (layoutParams4 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar4 = (androidx.constraintlayout.widget.e) layoutParams4;
        if (z3) {
            ((ViewGroup.MarginLayoutParams) eVar4).height = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_mini_map_height_with_chest_of_drawer);
            eVar4.f9453i = 0;
            eVar4.f9455k = in.swiggy.dls.componentkit.g.chest_of_drawer_container;
            eVar4.f9456l = -1;
            ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_chest_of_drawer_map_gap);
            eVar4.F = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            ((ViewGroup.MarginLayoutParams) eVar4).height = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_151dp);
            eVar4.f9453i = 0;
            eVar4.f9455k = -1;
            eVar4.f9456l = 0;
            ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin = i2;
            eVar4.F = 0.5f;
        }
        blockTouchFrameLayout.setLayoutParams(eVar4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.LayoutInflater, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final void v(in.swiggy.dls.componentkit.orderTracking.orderStatus.models.a aVar) {
        boolean z;
        w0 w0Var = this.binding;
        ?? r3 = w0Var.f80784j;
        if (aVar != null) {
            ArrayList arrayList = aVar.f81293a;
            if (!arrayList.isEmpty()) {
                w0Var.q.setVisibility(8);
                ?? r2 = 0;
                r3.setVisibility(0);
                r3.removeAllViews();
                ?? From = LayoutInflater.from(getContext());
                int i2 = 0;
                for (Object obj : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    in.swiggy.dls.componentkit.orderTracking.orderStatus.models.b bVar = (in.swiggy.dls.componentkit.orderTracking.orderStatus.models.b) obj;
                    if (i2 > 0) {
                        From.getClass();
                        ?? linearLayout = new LinearLayout(getContext());
                        linearLayout.setOrientation(r2);
                        linearLayout.setGravity(17);
                        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
                        linearLayout.addView(From.inflate(in.swiggy.dls.componentkit.i.dls_ck_status_card_chest_of_drawer_divider, linearLayout, r2));
                        r3.addView(linearLayout);
                    }
                    View viewInflate = From.inflate(in.swiggy.dls.componentkit.i.dls_ck_status_card_chest_of_drawer_item, r3, r2);
                    ?? r14 = i2 == 0 ? 1 : r2;
                    ?? r6 = i2 == arrayList.size() - 1 ? 1 : r2;
                    float f2 = bVar.f81297e;
                    String str = bVar.f81295c;
                    Float fValueOf = Float.valueOf(f2);
                    if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fValueOf = null;
                    }
                    viewInflate.setLayoutParams(new LinearLayout.LayoutParams(r2, -1, fValueOf != null ? fValueOf.floatValue() : 1.0f));
                    LinearLayout linearLayout2 = (LinearLayout) viewInflate;
                    linearLayout2.setGravity(r14 != 0 ? 8388627 : r6 != 0 ? 8388629 : 17);
                    if (r14 != 0) {
                        linearLayout2.setPadding(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_chest_of_drawer_item_padding_start), linearLayout2.getPaddingTop(), linearLayout2.getPaddingEnd(), linearLayout2.getPaddingBottom());
                    }
                    if (r6 != 0) {
                        linearLayout2.setPadding(linearLayout2.getPaddingStart(), linearLayout2.getPaddingTop(), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_chest_of_drawer_item_padding_end), linearLayout2.getPaddingBottom());
                    }
                    int i4 = in.swiggy.dls.componentkit.g.chest_of_drawer_end_icon;
                    ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewInflate, i4);
                    if (imageView != null) {
                        i4 = in.swiggy.dls.componentkit.g.chest_of_drawer_start_icon;
                        ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(viewInflate, i4);
                        if (imageView2 != null) {
                            i4 = in.swiggy.dls.componentkit.g.chest_of_drawer_text;
                            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i4);
                            if (dlsTextView != null) {
                                in.swiggy.android.dls.imageloading.e eVar = bVar.b;
                                dlsTextView.setText(str);
                                dlsTextView.setTextColor(bVar.f81296d);
                                viewInflate.setContentDescription(str);
                                o(bVar.f81294a, imageView2, in.swiggy.dls.componentkit.e.dls_ck_chest_of_drawer_icon_size);
                                o(eVar, imageView, in.swiggy.dls.componentkit.e.dls_ck_chest_of_drawer_end_image_width);
                                if (eVar != null) {
                                    imageView.setClipToOutline(true);
                                    imageView.setOutlineProvider(new q(this, 0));
                                    imageView.addOnLayoutChangeListener(new l(0));
                                }
                                if (bVar.f81299g != null) {
                                    viewInflate.setClickable(true);
                                    viewInflate.setFocusable(true);
                                    viewInflate.setOnClickListener(new in.swiggy.android.track.v4.fragment.a(bVar, 28));
                                    z = false;
                                } else {
                                    z = false;
                                    viewInflate.setClickable(false);
                                    viewInflate.setFocusable(false);
                                    viewInflate.setOnClickListener(null);
                                }
                                bVar.f81300h.invoke();
                                r3.addView(viewInflate);
                                i2 = i3;
                                r2 = z;
                            }
                        }
                    }
                    com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i4)));
                    return;
                }
                u();
                return;
            }
        }
        r3.removeAllViews();
        r3.setVisibility(8);
        u();
    }

    public final void w(in.swiggy.android.dls.imageloading.e eVar, androidx.compose.foundation.text.contextmenu.provider.d dVar, m2 m2Var) {
        if (m2Var != null) {
            ImageView imageView = m2Var.b;
            eVar.f45174c.a(eVar.b.b(this.f81253f, this.f81254g, eVar.f45173a), imageView, new in.swiggy.android.commonsui.view.k(imageView));
            imageView.setOnClickListener(new m(dVar, m2Var, this, 1));
        }
    }

    public final void x(in.swiggy.android.dls.imageloading.e eVar, int i2, androidx.compose.foundation.text.contextmenu.provider.d dVar, m2 m2Var) {
        if (m2Var != null) {
            ImageView imageView = m2Var.f80593c;
            eVar.f45174c.a(eVar.b.b(this.f81255h, i2, eVar.f45173a), imageView, new in.swiggy.android.commonsui.view.k(imageView));
            imageView.setOnClickListener(new m(dVar, m2Var, this, 0));
        }
    }

    public final void z(in.swiggy.dls.componentkit.orderTracking.orderStatus.models.g gVar) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        if (gVar == null) {
            in.swiggy.android.dls.databinding.h hVar = this.E;
            if (hVar == null || (frameLayout2 = (FrameLayout) hVar.f44995d) == null) {
                return;
            }
            frameLayout2.setVisibility(8);
            return;
        }
        int i2 = gVar.b;
        this.binding.z.setVisibility(0);
        in.swiggy.android.dls.databinding.h hVar2 = this.E;
        if (hVar2 != null && (frameLayout = (FrameLayout) hVar2.f44996e) != null) {
            frameLayout.setOnClickListener(new in.swiggy.android.track.v4.fragment.a(gVar, 27));
        }
        in.swiggy.android.dls.databinding.h hVar3 = this.E;
        if (hVar3 != null) {
            ((DlsTextView) hVar3.b).setText(gVar.f81317a);
        }
        in.swiggy.android.dls.databinding.h hVar4 = this.E;
        if (hVar4 != null) {
            ((DlsCkCancelOrderProgressView) hVar4.f44994c).setActiveBarCount(i2);
        }
        in.swiggy.android.dls.databinding.h hVar5 = this.E;
        if (hVar5 != null) {
            ((DlsCkCancelOrderProgressView) hVar5.f44994c).setMaxBarCount(i2 + gVar.f81318c);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public b m388getDataModel() {
        return this.model;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OrderTrackingStatusCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ OrderTrackingStatusCardView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
