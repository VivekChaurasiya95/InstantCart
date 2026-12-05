package in.swiggy.dls.im.componentkit.croutons.cart;

import android.animation.AnimatorSet;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.text.Spannable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.d1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.airbnb.lottie.j0;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.payu.threedsui.constants.UIConstant;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget.restaurant.card.compose.r1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\b\u0007*\u00028B\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002:\u0001GB\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010\u001eR$\u0010'\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010*\u001a\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010*\u001a\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010*\u001a\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lin/swiggy/dls/im/componentkit/croutons/cart/InstamartCartCroutonV2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/croutons/cart/f;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/croutons/cart/f;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/croutons/cart/f;)V", "Lin/swiggy/dls/im/componentkit/croutons/cart/g0;", "preNudge", "setPreNudge", "(Lin/swiggy/dls/im/componentkit/croutons/cart/g0;)V", "", "isLowDevice", "setIsLowEndDevice", "(Z)V", "Lkotlin/Function0;", "onCLick", "setCartClickListener", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/animation/AnimatorSet;", "getBasketItemAnimation", "()Landroid/animation/AnimatorSet;", "getBasketAppearAnimation", "getFloatingCroutonScaleAnimation", "Lin/swiggy/dls/im/componentkit/databinding/c;", "value", "b", "Lin/swiggy/dls/im/componentkit/databinding/c;", "getBinding", "()Lin/swiggy/dls/im/componentkit/databinding/c;", CLConstants.CRED_TYPE_BINDING, "Lin/swiggy/dls/im/componentkit/croutons/cart/l;", "c", "Lkotlin/Lazy;", "getAnimationHelper", "()Lin/swiggy/dls/im/componentkit/croutons/cart/l;", "animationHelper", "Lin/swiggy/dls/im/componentkit/croutons/cart/q;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getBindingService", "()Lin/swiggy/dls/im/componentkit/croutons/cart/q;", "bindingService", "", "f", "getDefaultProgressNudgeText", "()Ljava/lang/String;", "defaultProgressNudgeText", "in/swiggy/dls/im/componentkit/croutons/cart/a0", "g", "getPostNudgeOutline", "()Lin/swiggy/dls/im/componentkit/croutons/cart/a0;", "postNudgeOutline", "", "h", "getDeviceWidth", "()I", "deviceWidth", "in/swiggy/dls/im/componentkit/croutons/cart/x", "J", "getAppearAnimationListener", "()Lin/swiggy/dls/im/componentkit/croutons/cart/x;", "appearAnimationListener", "in/swiggy/dls/im/componentkit/croutons/cart/v", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InstamartCartCroutonV2 extends ConstraintLayout {
    public static final /* synthetic */ int M = 0;
    public u1 A;
    public u1 B;
    public u1 C;
    public u1 D;
    public boolean E;
    public int F;
    public v G;
    public boolean H;
    public boolean I;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Lazy appearAnimationListener;
    public final z K;
    public final y L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f83446a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final in.swiggy.dls.im.componentkit.databinding.c binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final Lazy animationHelper;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final Lazy bindingService;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f83449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final Lazy defaultProgressNudgeText;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final Lazy postNudgeOutline;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final Lazy deviceWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f83453i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PathInterpolator f83454j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f83455k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f83456l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f83457m;
    public final LinkedList n;
    public in.swiggy.android.dls.imageloading.d o;
    public final ArrayList p;
    public final ArrayList q;
    public AnimatorSet r;
    public AnimatorSet s;
    public AnimatorSet t;
    public AnimatorSet u;
    public AnimatorSet v;
    public f0 w;
    public boolean x;
    public w1 y;
    public androidx.concurrent.futures.q z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartCroutonV2(Context context, AttributeSet attributeSet) {
        View viewU;
        super(context, attributeSet);
        context.getClass();
        this.f83446a = true;
        LayoutInflater.from(context).inflate(in.swiggy.dls.im.componentkit.e.im_ck_cart_crouton_v2, this);
        int i2 = in.swiggy.dls.im.componentkit.d.basketAnimGroup;
        Group group = (Group) com.facebook.appevents.c.u(this, i2);
        if (group != null) {
            i2 = in.swiggy.dls.im.componentkit.d.basket_item_image_frame;
            FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(this, i2);
            if (frameLayout != null) {
                i2 = in.swiggy.dls.im.componentkit.d.basket_item_imageView;
                ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(this, i2);
                if (imageCard != null) {
                    i2 = in.swiggy.dls.im.componentkit.d.bottom_barrier;
                    if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                        i2 = in.swiggy.dls.im.componentkit.d.crouton_base_layout;
                        ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                        if (constraintLayout != null) {
                            i2 = in.swiggy.dls.im.componentkit.d.croutonTrailingIcon;
                            if (((DlsIcon) com.facebook.appevents.c.u(this, i2)) != null) {
                                i2 = in.swiggy.dls.im.componentkit.d.floating_crouton;
                                FrameLayout frameLayout2 = (FrameLayout) com.facebook.appevents.c.u(this, i2);
                                if (frameLayout2 != null) {
                                    i2 = in.swiggy.dls.im.componentkit.d.im_ck_back_image;
                                    AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                                    if (appCompatImageView != null) {
                                        i2 = in.swiggy.dls.im.componentkit.d.im_ck_front_image;
                                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                                        if (appCompatImageView2 != null) {
                                            i2 = in.swiggy.dls.im.componentkit.d.items_barrier;
                                            if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                                                i2 = in.swiggy.dls.im.componentkit.d.multiSegmentProgressBar;
                                                MultiSegmentProgressBar multiSegmentProgressBar = (MultiSegmentProgressBar) com.facebook.appevents.c.u(this, i2);
                                                if (multiSegmentProgressBar != null) {
                                                    i2 = in.swiggy.dls.im.componentkit.d.postNudgeLottie;
                                                    DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(this, i2);
                                                    if (dLSLottieAnimationView != null) {
                                                        i2 = in.swiggy.dls.im.componentkit.d.preNudgeText;
                                                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                        if (dlsTextView != null) {
                                                            i2 = in.swiggy.dls.im.componentkit.d.progressNudgeText;
                                                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                            if (dlsTextView2 != null) {
                                                                i2 = in.swiggy.dls.im.componentkit.d.root_layout;
                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                                                                if (constraintLayout2 != null && (viewU = com.facebook.appevents.c.u(this, (i2 = in.swiggy.dls.im.componentkit.d.stackedItemsShadow))) != null) {
                                                                    i2 = in.swiggy.dls.im.componentkit.d.textContainer;
                                                                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) com.facebook.appevents.c.u(this, i2);
                                                                    if (linearLayoutCompat != null) {
                                                                        i2 = in.swiggy.dls.im.componentkit.d.top_barrier;
                                                                        if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                            i2 = in.swiggy.dls.im.componentkit.d.tvCart;
                                                                            if (((DlsTextView) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                                i2 = in.swiggy.dls.im.componentkit.d.tvCartItems;
                                                                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                if (dlsTextView3 != null) {
                                                                                    this.binding = new in.swiggy.dls.im.componentkit.databinding.c(this, group, frameLayout, imageCard, constraintLayout, frameLayout2, appCompatImageView, appCompatImageView2, multiSegmentProgressBar, dLSLottieAnimationView, dlsTextView, dlsTextView2, constraintLayout2, viewU, linearLayoutCompat, dlsTextView3);
                                                                                    final int i3 = 0;
                                                                                    this.animationHelper = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.im.componentkit.croutons.cart.r
                                                                                        public final /* synthetic */ InstamartCartCroutonV2 b;

                                                                                        {
                                                                                            this.b = this;
                                                                                        }

                                                                                        @Override // kotlin.jvm.functions.Function0
                                                                                        public final Object invoke() {
                                                                                            int i4 = i3;
                                                                                            InstamartCartCroutonV2 instamartCartCroutonV2 = this.b;
                                                                                            switch (i4) {
                                                                                                case 0:
                                                                                                    int i5 = InstamartCartCroutonV2.M;
                                                                                                    return new l(instamartCartCroutonV2);
                                                                                                case 1:
                                                                                                    int i6 = InstamartCartCroutonV2.M;
                                                                                                    return new q(instamartCartCroutonV2);
                                                                                                case 2:
                                                                                                    int i7 = InstamartCartCroutonV2.M;
                                                                                                    return new a0(instamartCartCroutonV2);
                                                                                                default:
                                                                                                    int i8 = InstamartCartCroutonV2.M;
                                                                                                    return new x(instamartCartCroutonV2);
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    final int i4 = 1;
                                                                                    this.bindingService = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.im.componentkit.croutons.cart.r
                                                                                        public final /* synthetic */ InstamartCartCroutonV2 b;

                                                                                        {
                                                                                            this.b = this;
                                                                                        }

                                                                                        @Override // kotlin.jvm.functions.Function0
                                                                                        public final Object invoke() {
                                                                                            int i5 = i4;
                                                                                            InstamartCartCroutonV2 instamartCartCroutonV2 = this.b;
                                                                                            switch (i5) {
                                                                                                case 0:
                                                                                                    int i6 = InstamartCartCroutonV2.M;
                                                                                                    return new l(instamartCartCroutonV2);
                                                                                                case 1:
                                                                                                    int i7 = InstamartCartCroutonV2.M;
                                                                                                    return new q(instamartCartCroutonV2);
                                                                                                case 2:
                                                                                                    int i8 = InstamartCartCroutonV2.M;
                                                                                                    return new a0(instamartCartCroutonV2);
                                                                                                default:
                                                                                                    int i9 = InstamartCartCroutonV2.M;
                                                                                                    return new x(instamartCartCroutonV2);
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    this.f83449e = context.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
                                                                                    this.defaultProgressNudgeText = LazyKt.lazy(new in.swiggy.dls.componentkit.restaurantlist.datamodels.o(context, 5));
                                                                                    final int i5 = 2;
                                                                                    this.postNudgeOutline = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.im.componentkit.croutons.cart.r
                                                                                        public final /* synthetic */ InstamartCartCroutonV2 b;

                                                                                        {
                                                                                            this.b = this;
                                                                                        }

                                                                                        @Override // kotlin.jvm.functions.Function0
                                                                                        public final Object invoke() {
                                                                                            int i6 = i5;
                                                                                            InstamartCartCroutonV2 instamartCartCroutonV2 = this.b;
                                                                                            switch (i6) {
                                                                                                case 0:
                                                                                                    int i7 = InstamartCartCroutonV2.M;
                                                                                                    return new l(instamartCartCroutonV2);
                                                                                                case 1:
                                                                                                    int i8 = InstamartCartCroutonV2.M;
                                                                                                    return new q(instamartCartCroutonV2);
                                                                                                case 2:
                                                                                                    int i9 = InstamartCartCroutonV2.M;
                                                                                                    return new a0(instamartCartCroutonV2);
                                                                                                default:
                                                                                                    int i10 = InstamartCartCroutonV2.M;
                                                                                                    return new x(instamartCartCroutonV2);
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    this.deviceWidth = LazyKt.lazy(new in.swiggy.dls.componentkit.searchbar.hint.c(10, context, this));
                                                                                    this.f83453i = (int) getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_40dp);
                                                                                    this.f83454j = new PathInterpolator(0.5f, 1.0f, 0.89f, 1.0f);
                                                                                    final int i6 = 3;
                                                                                    this.f83456l = 3;
                                                                                    this.f83457m = new ArrayList();
                                                                                    this.n = new LinkedList(kotlin.collections.z.c(x()));
                                                                                    this.p = new ArrayList();
                                                                                    this.q = new ArrayList();
                                                                                    w1 w1VarD = kotlinx.coroutines.n.d();
                                                                                    this.y = w1VarD;
                                                                                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                                                                                    this.z = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a));
                                                                                    this.E = true;
                                                                                    this.appearAnimationListener = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.im.componentkit.croutons.cart.r
                                                                                        public final /* synthetic */ InstamartCartCroutonV2 b;

                                                                                        {
                                                                                            this.b = this;
                                                                                        }

                                                                                        @Override // kotlin.jvm.functions.Function0
                                                                                        public final Object invoke() {
                                                                                            int i7 = i6;
                                                                                            InstamartCartCroutonV2 instamartCartCroutonV2 = this.b;
                                                                                            switch (i7) {
                                                                                                case 0:
                                                                                                    int i8 = InstamartCartCroutonV2.M;
                                                                                                    return new l(instamartCartCroutonV2);
                                                                                                case 1:
                                                                                                    int i9 = InstamartCartCroutonV2.M;
                                                                                                    return new q(instamartCartCroutonV2);
                                                                                                case 2:
                                                                                                    int i10 = InstamartCartCroutonV2.M;
                                                                                                    return new a0(instamartCartCroutonV2);
                                                                                                default:
                                                                                                    int i11 = InstamartCartCroutonV2.M;
                                                                                                    return new x(instamartCartCroutonV2);
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    this.K = new z(this);
                                                                                    this.L = new y(this);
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

    public static void H(InstamartCartCroutonV2 instamartCartCroutonV2, View view, boolean z, long j2) {
        in.swiggy.dls.im.componentkit.databinding.c cVar = instamartCartCroutonV2.binding;
        int i2 = 0;
        if (!instamartCartCroutonV2.I) {
            view.setVisibility(z ? 0 : 8);
            return;
        }
        FrameLayout frameLayout = cVar.f83622f;
        DlsTextView dlsTextView = cVar.f83627k;
        if (view.equals(frameLayout)) {
            AnimatorSet animatorSet = instamartCartCroutonV2.t;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            instamartCartCroutonV2.t = null;
        } else if (view.equals(dlsTextView)) {
            AnimatorSet animatorSet2 = instamartCartCroutonV2.u;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            instamartCartCroutonV2.u = null;
        }
        if (z) {
            if (view.getVisibility() == 8) {
                view.setVisibility(4);
                instamartCartCroutonV2.K(view, j2);
                return;
            } else {
                if (view.getVisibility() == 4) {
                    instamartCartCroutonV2.K(view, j2);
                    return;
                }
                return;
            }
        }
        if (view.getVisibility() == 0) {
            AnimatorSet animatorSetA = l.a(instamartCartCroutonV2.getAnimationHelper(), view, j2, 12);
            animatorSetA.addListener(new c0(view, instamartCartCroutonV2, i2));
            if (view.equals(cVar.f83622f)) {
                instamartCartCroutonV2.t = animatorSetA;
            } else if (view.equals(dlsTextView)) {
                instamartCartCroutonV2.u = animatorSetA;
            }
            animatorSetA.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l getAnimationHelper() {
        return (l) this.animationHelper.getF87262a();
    }

    private final x getAppearAnimationListener() {
        return (x) this.appearAnimationListener.getF87262a();
    }

    private final AnimatorSet getBasketAppearAnimation() {
        l animationHelper = getAnimationHelper();
        InstamartCartCroutonV2 instamartCartCroutonV2 = animationHelper.f83560a;
        in.swiggy.dls.im.componentkit.databinding.c binding = instamartCartCroutonV2.getBinding();
        AppCompatImageView appCompatImageView = binding.f83624h;
        AppCompatImageView appCompatImageView2 = binding.f83623g;
        appCompatImageView.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        appCompatImageView2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        float dimension = instamartCartCroutonV2.getContext().getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_65dp);
        appCompatImageView.setTranslationY(dimension);
        appCompatImageView2.setTranslationY(dimension);
        appCompatImageView.setAlpha(0.5f);
        appCompatImageView.setScaleX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        appCompatImageView.setScaleY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        appCompatImageView2.setAlpha(0.5f);
        appCompatImageView2.setScaleX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        appCompatImageView2.setScaleY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        float[] fArr = {dimension, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO};
        Property property = View.TRANSLATION_Y;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appCompatImageView, (Property<AppCompatImageView, Float>) property, fArr);
        objectAnimatorOfFloat.setDuration(400L);
        DecelerateInterpolator decelerateInterpolator = animationHelper.b;
        objectAnimatorOfFloat.setInterpolator(decelerateInterpolator);
        float[] fArr2 = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f};
        Property property2 = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(appCompatImageView, (Property<AppCompatImageView, Float>) property2, fArr2);
        objectAnimatorOfFloat2.setDuration(400L);
        objectAnimatorOfFloat2.setInterpolator(decelerateInterpolator);
        float[] fArr3 = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f};
        Property property3 = View.SCALE_X;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(appCompatImageView, (Property<AppCompatImageView, Float>) property3, fArr3);
        objectAnimatorOfFloat3.setDuration(400L);
        OvershootInterpolator overshootInterpolator = animationHelper.f83561c;
        objectAnimatorOfFloat3.setInterpolator(overshootInterpolator);
        float[] fArr4 = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f};
        Property property4 = View.SCALE_Y;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(appCompatImageView, (Property<AppCompatImageView, Float>) property4, fArr4);
        objectAnimatorOfFloat4.setDuration(400L);
        objectAnimatorOfFloat4.setInterpolator(overshootInterpolator);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(appCompatImageView2, (Property<AppCompatImageView, Float>) property, dimension, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        objectAnimatorOfFloat5.setDuration(400L);
        objectAnimatorOfFloat5.setInterpolator(decelerateInterpolator);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(appCompatImageView2, (Property<AppCompatImageView, Float>) property2, 0.5f, 1.0f);
        objectAnimatorOfFloat6.setDuration(400L);
        objectAnimatorOfFloat6.setInterpolator(decelerateInterpolator);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(appCompatImageView2, (Property<AppCompatImageView, Float>) property3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        objectAnimatorOfFloat7.setDuration(400L);
        objectAnimatorOfFloat7.setInterpolator(overshootInterpolator);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(appCompatImageView2, (Property<AppCompatImageView, Float>) property4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        objectAnimatorOfFloat8.setDuration(400L);
        objectAnimatorOfFloat8.setInterpolator(overshootInterpolator);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat6, objectAnimatorOfFloat5, objectAnimatorOfFloat7, objectAnimatorOfFloat8);
        return animatorSet;
    }

    private final AnimatorSet getBasketItemAnimation() {
        FrameLayout frameLayout = this.binding.f83619c;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(frameLayout, 0, false);
        frameLayout.setAlpha(1.0f);
        frameLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        frameLayout.setRotation(-10.0f);
        frameLayout.setScaleY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        frameLayout.setScaleX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        l animationHelper = getAnimationHelper();
        in.swiggy.dls.componentkit.searchbar.hint.c cVar = new in.swiggy.dls.componentkit.searchbar.hint.c(11, this, frameLayout);
        animationHelper.getClass();
        InstamartCartCroutonV2 instamartCartCroutonV2 = animationHelper.f83560a;
        FrameLayout frameLayout2 = instamartCartCroutonV2.getBinding().f83619c;
        frameLayout2.setVisibility(0);
        frameLayout2.setAlpha(1.0f);
        frameLayout2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        frameLayout2.setRotation(-10.0f);
        frameLayout2.setScaleY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        frameLayout2.setScaleX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        float fFloatValue = ((Number) animationHelper.f83563e.getF87262a()).floatValue();
        frameLayout2.setTranslationY(fFloatValue);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) View.SCALE_Y, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        OvershootInterpolator overshootInterpolator = animationHelper.f83561c;
        objectAnimatorOfFloat.setInterpolator(overshootInterpolator);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) View.SCALE_X, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        objectAnimatorOfFloat2.setDuration(200L);
        objectAnimatorOfFloat2.setInterpolator(overshootInterpolator);
        float[] fArr = {fFloatValue, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO};
        Property property = View.TRANSLATION_Y;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property, fArr);
        objectAnimatorOfFloat3.setDuration(200L);
        PathInterpolator pathInterpolator = animationHelper.f83562d;
        objectAnimatorOfFloat3.setInterpolator(pathInterpolator);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) View.ROTATION, -10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        objectAnimatorOfFloat4.setDuration(200L);
        objectAnimatorOfFloat4.setInterpolator(pathInterpolator);
        AnimatorSet animatorSet = new AnimatorSet();
        in.swiggy.dls.im.componentkit.databinding.c binding = instamartCartCroutonV2.getBinding();
        AppCompatImageView appCompatImageView = binding.f83624h;
        AppCompatImageView appCompatImageView2 = binding.f83623g;
        Lazy lazy = animationHelper.f83564f;
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(appCompatImageView, (Property<AppCompatImageView, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((Number) lazy.getF87262a()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        objectAnimatorOfFloat5.setDuration(400L);
        DecelerateInterpolator decelerateInterpolator = animationHelper.b;
        objectAnimatorOfFloat5.setInterpolator(decelerateInterpolator);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(appCompatImageView2, (Property<AppCompatImageView, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((Number) lazy.getF87262a()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        objectAnimatorOfFloat6.setDuration(400L);
        objectAnimatorOfFloat6.setInterpolator(decelerateInterpolator);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6);
        animatorSet2.setStartDelay(100L);
        animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat4, animatorSet2);
        animatorSet.addListener(new androidx.appcompat.widget.c(cVar, 22));
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q getBindingService() {
        return (q) this.bindingService.getF87262a();
    }

    private final String getDefaultProgressNudgeText() {
        return (String) this.defaultProgressNudgeText.getF87262a();
    }

    private final int getDeviceWidth() {
        return ((Number) this.deviceWidth.getF87262a()).intValue();
    }

    private final AnimatorSet getFloatingCroutonScaleAnimation() {
        l animationHelper = getAnimationHelper();
        InstamartCartCroutonV2 instamartCartCroutonV2 = animationHelper.f83560a;
        in.swiggy.dls.im.componentkit.databinding.c binding = instamartCartCroutonV2.getBinding();
        binding.f83622f.setScaleX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        FrameLayout frameLayout = binding.f83622f;
        frameLayout.setAlpha(1.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.setInterpolator(animationHelper.f83561c);
        AnimatorSet animatorSet = new AnimatorSet();
        in.swiggy.dls.im.componentkit.databinding.c binding2 = instamartCartCroutonV2.getBinding();
        binding2.f83621e.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        ConstraintLayout constraintLayout = binding2.f83621e;
        constraintLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        constraintLayout.setVisibility(0);
        List listJ = kotlin.collections.a0.j(ObjectAnimator.ofFloat(constraintLayout, (Property<ConstraintLayout, Float>) View.ALPHA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), ObjectAnimator.ofFloat(constraintLayout, (Property<ConstraintLayout, Float>) View.TRANSLATION_Y, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(listJ);
        animatorSet2.setDuration(400L);
        animatorSet2.setStartDelay(300L);
        animatorSet2.setInterpolator(animationHelper.f83562d);
        animatorSet.playTogether(objectAnimatorOfFloat, animatorSet2);
        return animatorSet;
    }

    private final a0 getPostNudgeOutline() {
        return (a0) this.postNudgeOutline.getF87262a();
    }

    public static void l(InstamartCartCroutonV2 instamartCartCroutonV2, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        Property property = View.SCALE_Y;
        Property property2 = View.SCALE_X;
        if (action == 0) {
            l animationHelper = instamartCartCroutonV2.getAnimationHelper();
            view.getClass();
            animationHelper.getClass();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 0.95f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.95f);
            objectAnimatorOfFloat.setDuration(150L);
            objectAnimatorOfFloat2.setDuration(150L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
            animatorSet.start();
            return;
        }
        if (action != 1) {
            return;
        }
        l animationHelper2 = instamartCartCroutonV2.getAnimationHelper();
        view.getClass();
        in.swiggy.android.food.utils.a aVar = new in.swiggy.android.food.utils.a(view, 5);
        animationHelper2.getClass();
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 1.0f);
        objectAnimatorOfFloat3.setDuration(150L);
        objectAnimatorOfFloat4.setDuration(150L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
        animatorSet2.addListener(new androidx.appcompat.widget.c(aVar, 23));
        animatorSet2.start();
    }

    public static void m(FrameLayout frameLayout, InstamartCartCroutonV2 instamartCartCroutonV2, int i2, int i3) {
        InstamartCartCroutonV2 instamartCartCroutonV3;
        ObjectAnimator objectAnimatorC;
        frameLayout.setTranslationY(((Number) instamartCartCroutonV2.getAnimationHelper().f83563e.getF87262a()).floatValue());
        ArrayList arrayList = new ArrayList();
        LinkedList linkedList = instamartCartCroutonV2.n;
        int i4 = 1;
        FrameLayout frameLayout2 = (FrameLayout) CollectionsKt.W(1, linkedList);
        FrameLayout frameLayout3 = (FrameLayout) CollectionsKt.W(2, linkedList);
        List<FrameLayout> listP = CollectionsKt.P(linkedList, 3);
        if (frameLayout2 != null) {
            arrayList.addAll(instamartCartCroutonV2.s(frameLayout2, 1, 200L, false));
        }
        if (frameLayout3 != null) {
            instamartCartCroutonV3 = instamartCartCroutonV2;
            arrayList.addAll(instamartCartCroutonV3.s(frameLayout3, 2, 200L, false));
        } else {
            instamartCartCroutonV3 = instamartCartCroutonV2;
        }
        for (FrameLayout frameLayout4 : listP) {
            frameLayout4.setTranslationZ(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            l animationHelper = instamartCartCroutonV3.getAnimationHelper();
            animationHelper.getClass();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout4, (Property<FrameLayout, Float>) View.ALPHA, frameLayout4.getAlpha(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.setInterpolator(animationHelper.f83562d);
            objectAnimatorOfFloat.addListener(new androidx.appcompat.widget.c(frameLayout4, 24));
            arrayList.add(objectAnimatorOfFloat);
        }
        r1 r1Var = new r1(9, instamartCartCroutonV3, frameLayout, listP);
        l animationHelper2 = instamartCartCroutonV3.getAnimationHelper();
        animationHelper2.getClass();
        in.swiggy.dls.im.componentkit.databinding.c binding = animationHelper2.f83560a.getBinding();
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        OvershootInterpolator overshootInterpolator = animationHelper2.f83561c;
        objectAnimatorOfFloat2.setInterpolator(overshootInterpolator);
        objectAnimatorOfFloat2.setDuration(400L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        objectAnimatorOfFloat3.setInterpolator(overshootInterpolator);
        objectAnimatorOfFloat3.setDuration(400L);
        float[] fArr = {((Number) animationHelper2.f83563e.getF87262a()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO};
        Property property = View.TRANSLATION_Y;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, fArr);
        objectAnimatorOfFloat4.setInterpolator(new OvershootInterpolator(1.2f));
        objectAnimatorOfFloat4.setDuration(500L);
        objectAnimatorOfFloat4.setStartDelay(100L);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(binding.f83622f, (Property<FrameLayout, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((Number) animationHelper2.f83565g.getF87262a()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        objectAnimatorOfFloat5.setDuration(700L);
        objectAnimatorOfFloat5.setInterpolator(animationHelper2.b);
        objectAnimatorOfFloat5.setStartDelay(140L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        arrayList.add(animatorSet);
        if (Intrinsics.e(instamartCartCroutonV3.getBindingService().f83581e, Boolean.TRUE) && ((i2 < 3 || i3 < 3) && (objectAnimatorC = instamartCartCroutonV3.getAnimationHelper().c(200L, InstamartCartCroutonAnimationHelper$TextContainerAnimationDirection.LEFT)) != null)) {
            arrayList.add(objectAnimatorC);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(arrayList);
        instamartCartCroutonV3.p.add(animatorSet2);
        animatorSet2.addListener(new in.swiggy.android.widget.instamart.item.component.shoppingList.c(i4, r1Var, instamartCartCroutonV3, animatorSet2));
        animatorSet2.start();
    }

    /* JADX WARN: Code duplicated, block: B:158:0x03dd A[PHI: r3
  0x03dd: PHI (r3v9 long) = (r3v8 long), (r3v8 long), (r3v8 long), (r3v13 long), (r3v13 long), (r3v14 long) binds: [B:175:0x045d, B:177:0x0463, B:179:0x0472, B:165:0x040b, B:167:0x0411, B:157:0x03dc] A[DONT_GENERATE, DONT_INLINE]] */
    public static void n(f fVar, InstamartCartCroutonV2 instamartCartCroutonV2) {
        FrameLayout frameLayout;
        LayoutTransition layoutTransition;
        long j2;
        InstamartCartCroutonV2 instamartCartCroutonV3;
        ObjectAnimator objectAnimatorC;
        g gVar;
        String str;
        h hVar;
        g gVar2;
        in.swiggy.dls.im.componentkit.databinding.c cVar = instamartCartCroutonV2.binding;
        if (fVar == null) {
            instamartCartCroutonV2.E();
            AnimatorSet animatorSet = instamartCartCroutonV2.r;
            if (animatorSet != null) {
                animatorSet.pause();
            }
            AnimatorSet animatorSet2 = instamartCartCroutonV2.r;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
            }
            AnimatorSet animatorSet3 = instamartCartCroutonV2.r;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            instamartCartCroutonV2.r = null;
            cVar.f83621e.setAlpha(1.0f);
            cVar.f83621e.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            AnimatorSet animatorSet4 = instamartCartCroutonV2.s;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
            AnimatorSet animatorSet5 = instamartCartCroutonV2.s;
            if (animatorSet5 != null) {
                animatorSet5.removeAllListeners();
            }
            instamartCartCroutonV2.s = null;
            in.swiggy.dls.im.componentkit.databinding.c cVar2 = instamartCartCroutonV2.getBindingService().b;
            cVar2.f83629m.setLayoutTransition(null);
            cVar2.f83621e.setLayoutTransition(null);
            List<View> listJ = kotlin.collections.a0.j(cVar.f83622f, cVar.f83623g, cVar.f83624h, cVar.f83619c);
            ArrayList arrayList = new ArrayList();
            for (View view : listJ) {
                if (view.getVisibility() == 0) {
                    arrayList.add(l.a(instamartCartCroutonV2.getAnimationHelper(), view, UIConstant.DOUBLE_CLICK_TIME_INTERVAL, 12));
                } else {
                    view.setVisibility(8);
                }
            }
            if (!arrayList.isEmpty()) {
                AnimatorSet animatorSet6 = new AnimatorSet();
                instamartCartCroutonV2.s = animatorSet6;
                animatorSet6.playTogether(arrayList);
                AnimatorSet animatorSet7 = instamartCartCroutonV2.s;
                if (animatorSet7 != null) {
                    animatorSet7.addListener(new androidx.appcompat.widget.c(listJ, 26));
                }
                AnimatorSet animatorSet8 = instamartCartCroutonV2.s;
                if (animatorSet8 != null) {
                    animatorSet8.start();
                }
            }
            if (instamartCartCroutonV2.r != null) {
                instamartCartCroutonV2.t(false);
                return;
            }
            return;
        }
        in.swiggy.android.swiggylynx.utils.f fVar2 = fVar.n;
        h hVar2 = fVar.f83520f;
        AnimatorSet animatorSet9 = instamartCartCroutonV2.s;
        LinkedList linkedList = instamartCartCroutonV2.n;
        if (animatorSet9 != null) {
            animatorSet9.cancel();
        }
        AnimatorSet animatorSet10 = instamartCartCroutonV2.s;
        if (animatorSet10 != null) {
            animatorSet10.removeAllListeners();
        }
        instamartCartCroutonV2.s = null;
        FrameLayout frameLayout2 = cVar.f83622f;
        DlsTextView dlsTextView = cVar.f83627k;
        frameLayout2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        cVar.f83621e.setAlpha(1.0f);
        instamartCartCroutonV2.o = new in.swiggy.android.dls.imageloading.d(fVar.b, fVar.f83517c);
        DlsTextView dlsTextView2 = cVar.p;
        String str2 = hVar2.b;
        ArrayList arrayList2 = hVar2.f83545a;
        dlsTextView2.setText(str2);
        if (fVar.f83525k && instamartCartCroutonV2.I) {
            instamartCartCroutonV2.t(true);
            in.swiggy.dls.im.componentkit.databinding.c cVar3 = instamartCartCroutonV2.getBindingService().b;
            cVar3.f83629m.setLayoutTransition(null);
            cVar3.f83621e.setLayoutTransition(null);
            if (linkedList.isEmpty()) {
                linkedList.add(instamartCartCroutonV2.x());
            }
            FrameLayout frameLayout3 = (FrameLayout) CollectionsKt.U(linkedList);
            f fVar3 = instamartCartCroutonV2.f83455k;
            String str3 = (fVar3 == null || (hVar = fVar3.f83520f) == null || (gVar2 = (g) CollectionsKt.firstOrNull(hVar.f83545a)) == null) ? null : gVar2.f83531a;
            q bindingService = instamartCartCroutonV2.getBindingService();
            in.swiggy.android.dls.imageloading.d dVar = instamartCartCroutonV2.o;
            String defaultProgressNudgeText = instamartCartCroutonV2.getDefaultProgressNudgeText();
            bindingService.getClass();
            frameLayout3.getClass();
            defaultProgressNudgeText.getClass();
            in.swiggy.dls.im.componentkit.databinding.c cVar4 = bindingService.b;
            Group group = cVar4.b;
            MultiSegmentProgressBar multiSegmentProgressBar = cVar4.f83625i;
            group.setVisibility(0);
            cVar4.f83620d.setVisibility(0);
            cVar4.f83622f.setVisibility(0);
            cVar4.f83628l.setVisibility(0);
            multiSegmentProgressBar.setVisibility(0);
            bindingService.c(defaultProgressNudgeText);
            if (str3 != null) {
                frameLayout3.setVisibility(0);
                frameLayout3.setScaleX(1.0f);
                frameLayout3.setScaleY(1.0f);
                ViewGroup.LayoutParams layoutParams = frameLayout3.getLayoutParams();
                androidx.constraintlayout.widget.e eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
                if (eVar != null) {
                    eVar.E = 1.0f;
                }
                frameLayout3.setLayoutParams(eVar);
                bindingService.a(frameLayout3, str3, dVar);
            }
            multiSegmentProgressBar.setVisibility(0);
            if (!multiSegmentProgressBar.isLaidOut() || multiSegmentProgressBar.isLayoutRequested()) {
                multiSegmentProgressBar.addOnLayoutChangeListener(new o(bindingService));
            } else {
                multiSegmentProgressBar.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false);
                multiSegmentProgressBar.c(1, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0);
                multiSegmentProgressBar.f83477k = q.f83575h;
                multiSegmentProgressBar.f83478l = -1;
                multiSegmentProgressBar.f83479m = -1;
                multiSegmentProgressBar.n = -1;
                multiSegmentProgressBar.a();
                multiSegmentProgressBar.setCompletedSegmentCount(0);
            }
            instamartCartCroutonV2.L(true, false);
            AnimatorSet animatorSet11 = instamartCartCroutonV2.t;
            if (animatorSet11 != null) {
                animatorSet11.cancel();
            }
            instamartCartCroutonV2.t = null;
            in.swiggy.android.dls.imageloading.d dVar2 = instamartCartCroutonV2.o;
            if (dVar2 != null) {
                ImageCard imageCard = cVar.f83620d;
                g gVar3 = (g) CollectionsKt.firstOrNull(arrayList2);
                com.payu.crashlogger.e.M(imageCard, String.valueOf(gVar3 != null ? gVar3.f83531a : null), dVar2);
            }
            AnimatorSet basketAppearAnimation = instamartCartCroutonV2.getBasketAppearAnimation();
            AnimatorSet basketItemAnimation = instamartCartCroutonV2.getBasketItemAnimation();
            if (dlsTextView.getVisibility() == 0) {
                H(instamartCartCroutonV2, dlsTextView, false, 400L);
            }
            AnimatorSet floatingCroutonScaleAnimation = instamartCartCroutonV2.getFloatingCroutonScaleAnimation();
            AnimatorSet animatorSet12 = new AnimatorSet();
            animatorSet12.playSequentially(basketAppearAnimation, basketItemAnimation, floatingCroutonScaleAnimation);
            animatorSet12.addListener(instamartCartCroutonV2.getAppearAnimationListener());
            instamartCartCroutonV2.r = animatorSet12;
            animatorSet12.start();
            return;
        }
        if (fVar2 == null || instamartCartCroutonV2.f83446a || instamartCartCroutonV2.r != null || cVar.f83622f.getVisibility() != 0) {
            instamartCartCroutonV2.A(hVar2);
            instamartCartCroutonV2.O();
            return;
        }
        int i2 = instamartCartCroutonV2.f83456l;
        ArrayList arrayList3 = instamartCartCroutonV2.f83457m;
        if (fVar2 instanceof c) {
            arrayList3.clear();
            arrayList3.addAll(CollectionsKt.n0(arrayList2));
            String str4 = ((c) fVar2).f83484a;
            instamartCartCroutonV2.v();
            u1 u1Var = instamartCartCroutonV2.C;
            if (u1Var != null && u1Var.a()) {
                instamartCartCroutonV2.I(false);
            }
            int size = CollectionsKt.w0(arrayList3, i2).size();
            if (instamartCartCroutonV2.o != null) {
                instamartCartCroutonV2.N(null);
                int i3 = size - 1;
                FrameLayout frameLayoutX = instamartCartCroutonV2.x();
                frameLayoutX.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                frameLayoutX.setAlpha(1.0f);
                instamartCartCroutonV2.getBindingService().a(frameLayoutX, str4, instamartCartCroutonV2.o);
                in.swiggy.dls.im.componentkit.databinding.c cVar5 = instamartCartCroutonV2.getBindingService().b;
                cVar5.f83629m.setLayoutTransition(null);
                cVar5.f83621e.setLayoutTransition(null);
                ViewGroup.LayoutParams layoutParams2 = frameLayoutX.getLayoutParams();
                androidx.constraintlayout.widget.e eVar2 = layoutParams2 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams2 : null;
                if (eVar2 != null) {
                    eVar2.E = instamartCartCroutonV2.z(0);
                }
                frameLayoutX.setLayoutParams(eVar2);
                frameLayoutX.setScaleX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                frameLayoutX.setScaleY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                frameLayoutX.setTranslationZ((i2 * 2.0f) + 1.0f);
                frameLayoutX.setVisibility(0);
                frameLayoutX.setAlpha(1.0f);
                frameLayoutX.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                linkedList.addFirst(frameLayoutX);
                frameLayoutX.post(new in.swiggy.android.dodineoutwidgets.views.a(frameLayoutX, instamartCartCroutonV2, i3, size));
            }
        }
        if (fVar2 instanceof b) {
            Iterator it = arrayList3.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                } else if (Intrinsics.e(((g) it.next()).b, ((b) fVar2).f83482a)) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 < 0 || i4 >= arrayList3.size()) {
                instamartCartCroutonV2.B(hVar2);
                return;
            }
            g gVar4 = (g) arrayList3.remove(i4);
            arrayList3.clear();
            arrayList3.addAll(CollectionsKt.n0(arrayList2));
            instamartCartCroutonV2.u();
            u1 u1Var2 = instamartCartCroutonV2.C;
            if (u1Var2 != null && u1Var2.a()) {
                instamartCartCroutonV2.I(false);
            }
            if (i4 >= i2 || i4 >= linkedList.size()) {
                FrameLayout frameLayoutX2 = instamartCartCroutonV2.x();
                in.swiggy.android.dls.imageloading.d dVar3 = instamartCartCroutonV2.o;
                if (dVar3 != null) {
                    View childAt = frameLayoutX2.getChildAt(0);
                    childAt.getClass();
                    com.payu.crashlogger.e.M((ImageCard) childAt, String.valueOf(gVar4.f83531a), dVar3);
                }
                frameLayout = frameLayoutX2;
            } else {
                Object objRemove = linkedList.remove(i4);
                objRemove.getClass();
                linkedList.add(instamartCartCroutonV2.x());
                frameLayout = (FrameLayout) objRemove;
            }
            List listW0 = CollectionsKt.w0(arrayList3, i2);
            if (arrayList3.size() < 3) {
                layoutTransition = null;
                instamartCartCroutonV2.N(null);
            } else {
                layoutTransition = null;
            }
            in.swiggy.dls.im.componentkit.databinding.c cVar6 = instamartCartCroutonV2.getBindingService().b;
            cVar6.f83629m.setLayoutTransition(layoutTransition);
            cVar6.f83621e.setLayoutTransition(layoutTransition);
            frameLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            frameLayout.setAlpha(1.0f);
            frameLayout.setScaleX(1.0f);
            frameLayout.setScaleY(1.0f);
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(frameLayout, 0, false);
            ArrayList arrayList4 = new ArrayList();
            if (i4 == 0) {
                j2 = 400;
                if (!linkedList.isEmpty()) {
                    Object obj = linkedList.get(0);
                    obj.getClass();
                    if (((View) obj).getVisibility() == 0) {
                        Object obj2 = linkedList.get(0);
                        obj2.getClass();
                        arrayList4.addAll(instamartCartCroutonV2.s((FrameLayout) obj2, 0, 400L, false));
                    }
                }
                if (listW0.size() <= 1 || linkedList.size() <= 1) {
                    instamartCartCroutonV3 = instamartCartCroutonV2;
                } else {
                    Object obj3 = linkedList.get(1);
                    obj3.getClass();
                    if (((View) obj3).getVisibility() == 0) {
                        Object obj4 = linkedList.get(1);
                        obj4.getClass();
                        FrameLayout frameLayout4 = (FrameLayout) obj4;
                        instamartCartCroutonV3 = instamartCartCroutonV2;
                        arrayList4.addAll(instamartCartCroutonV3.s(frameLayout4, 1, 400L, false));
                    } else {
                        instamartCartCroutonV3 = instamartCartCroutonV2;
                    }
                }
            } else if (i4 == 1) {
                j2 = 400;
                if (listW0.size() <= 2 && !linkedList.isEmpty()) {
                    Object obj5 = linkedList.get(0);
                    obj5.getClass();
                    arrayList4.addAll(instamartCartCroutonV2.s((FrameLayout) obj5, 0, 400L, false));
                }
                if (listW0.size() <= 2 || linkedList.size() <= 2) {
                    instamartCartCroutonV3 = instamartCartCroutonV2;
                } else {
                    Object obj6 = linkedList.get(1);
                    obj6.getClass();
                    instamartCartCroutonV3 = instamartCartCroutonV2;
                    arrayList4.addAll(instamartCartCroutonV3.s((FrameLayout) obj6, 1, 400L, false));
                }
            } else if (i4 != 2) {
                instamartCartCroutonV3 = instamartCartCroutonV2;
                j2 = 400;
            } else if (listW0.size() != 2 || linkedList.size() < 2) {
                j2 = 400;
                instamartCartCroutonV3 = instamartCartCroutonV2;
            } else {
                Object obj7 = linkedList.get(0);
                obj7.getClass();
                j2 = 400;
                arrayList4.addAll(instamartCartCroutonV2.s((FrameLayout) obj7, 0, 400L, false));
                Object obj8 = linkedList.get(1);
                obj8.getClass();
                instamartCartCroutonV3 = instamartCartCroutonV2;
                arrayList4.addAll(instamartCartCroutonV3.s((FrameLayout) obj8, 1, 400L, false));
            }
            if (listW0.size() > 2 && (gVar = (g) CollectionsKt.W(2, arrayList3)) != null && (str = gVar.f83531a) != null) {
                FrameLayout frameLayoutX3 = (FrameLayout) CollectionsKt.W(2, linkedList);
                if (frameLayoutX3 == null) {
                    frameLayoutX3 = instamartCartCroutonV3.x();
                    linkedList.add(frameLayoutX3);
                }
                instamartCartCroutonV3.getBindingService().a(frameLayoutX3, str, instamartCartCroutonV3.o);
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(frameLayoutX3, 0, false);
                frameLayoutX3.setAlpha(1.0f);
                arrayList4.addAll(instamartCartCroutonV3.s(frameLayoutX3, 2, j2, true));
            }
            in.swiggy.android.widget_item_textbanner.c cVar7 = new in.swiggy.android.widget_item_textbanner.c(frameLayout, 16);
            l animationHelper = instamartCartCroutonV3.getAnimationHelper();
            animationHelper.getClass();
            in.swiggy.dls.im.componentkit.databinding.c binding = animationHelper.f83560a.getBinding();
            float[] fArr = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((Number) animationHelper.f83563e.getF87262a()).floatValue()};
            Property property = View.TRANSLATION_Y;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, fArr);
            objectAnimatorOfFloat.setInterpolator(new OvershootInterpolator(1.2f));
            objectAnimatorOfFloat.setDuration(700L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.ALPHA, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat2.setDuration(j2);
            PathInterpolator pathInterpolator = animationHelper.f83562d;
            objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, 1.0f, 0.5f);
            objectAnimatorOfFloat3.setDuration(j2);
            objectAnimatorOfFloat3.setInterpolator(pathInterpolator);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, 1.0f, 0.5f);
            objectAnimatorOfFloat4.setDuration(j2);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(binding.f83622f, (Property<FrameLayout, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -((Number) animationHelper.f83565g.getF87262a()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat5.setDuration(700L);
            objectAnimatorOfFloat5.setInterpolator(animationHelper.b);
            AnimatorSet animatorSet13 = new AnimatorSet();
            animatorSet13.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat, objectAnimatorOfFloat5);
            arrayList4.add(animatorSet13);
            int size2 = arrayList3.size() + 1;
            int size3 = arrayList3.size();
            if (Intrinsics.e(instamartCartCroutonV3.getBindingService().f83581e, Boolean.TRUE) && ((size2 < 3 || size3 < 3) && (objectAnimatorC = instamartCartCroutonV3.getAnimationHelper().c(j2, InstamartCartCroutonAnimationHelper$TextContainerAnimationDirection.RIGHT)) != null)) {
                arrayList4.add(objectAnimatorC);
            }
            AnimatorSet animatorSet14 = new AnimatorSet();
            animatorSet14.playTogether(arrayList4);
            instamartCartCroutonV3.q.add(animatorSet14);
            animatorSet14.addListener(new in.swiggy.android.widget.instamart.item.component.shoppingList.c(2, cVar7, instamartCartCroutonV3, animatorSet14));
            animatorSet14.start();
        }
    }

    public static void o(DLSLottieAnimationView dLSLottieAnimationView, InstamartCartCroutonV2 instamartCartCroutonV2, com.airbnb.lottie.j jVar) {
        if (jVar != null) {
            if (!dLSLottieAnimationView.isAttachedToWindow()) {
                jVar = null;
            }
            if (jVar != null) {
                dLSLottieAnimationView.setComposition(jVar);
                instamartCartCroutonV2.x = true;
                instamartCartCroutonV2.getBindingService().b(true);
                instamartCartCroutonV2.G();
            }
        }
    }

    public static final void r(InstamartCartCroutonV2 instamartCartCroutonV2) {
        in.swiggy.dls.im.componentkit.databinding.c cVar = instamartCartCroutonV2.binding;
        AnimatorSet animatorSet = instamartCartCroutonV2.v;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        instamartCartCroutonV2.v = null;
        u1 u1Var = instamartCartCroutonV2.A;
        if (u1Var != null) {
            u1Var.e(null);
        }
        instamartCartCroutonV2.A = null;
        if (cVar.f83629m.getVisibility() == 0) {
            return;
        }
        AnimatorSet animatorSetB = l.b(instamartCartCroutonV2.getAnimationHelper(), cVar.f83629m, 400L);
        instamartCartCroutonV2.v = animatorSetB;
        animatorSetB.addListener(new b0(instamartCartCroutonV2, 1));
        animatorSetB.start();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x003d  */
    public final void A(h hVar) {
        boolean z;
        i0 i0Var;
        boolean z2 = (hVar == null || hVar.f83545a.isEmpty()) ? false : true;
        if (this.r != null) {
            getAnimationHelper().d(hVar != null ? hVar.f83545a.size() : 1, true);
        }
        f fVar = this.f83455k;
        if ((fVar != null ? fVar.f83518d : null) == null) {
            z = true;
        } else {
            if ((fVar == null || (i0Var = fVar.f83518d) == null) ? false : i0Var.b) {
                z = false;
            } else {
                z = true;
            }
        }
        if (this.E && z && this.r == null) {
            L(false, false);
        }
        this.E = false;
        if (this.I) {
            in.swiggy.dls.im.componentkit.databinding.c cVar = this.binding;
            if (!z2) {
                if (cVar.f83622f.getVisibility() == 0) {
                    in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(cVar.f83626j, 8, false);
                    L(false, true);
                    H(this, cVar.f83622f, false, 1500L);
                }
            }
            if (z2) {
                FrameLayout frameLayout = cVar.f83622f;
                FrameLayout frameLayout2 = cVar.f83622f;
                if (frameLayout.getVisibility() == 0) {
                    return;
                }
                frameLayout2.setVisibility(4);
                H(this, frameLayout2, true, 400L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [in.swiggy.dls.im.componentkit.croutons.cart.q, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.view.View, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.ViewGroup$LayoutParams, androidx.constraintlayout.widget.e] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public final void B(h hVar) throws Throwable {
        Throwable th;
        ArrayList arrayList = this.f83457m;
        Throwable th2 = null;
        LinkedList linkedList = this.n;
        if (hVar == null) {
            FrameLayout frameLayoutX = (FrameLayout) CollectionsKt.firstOrNull(linkedList);
            if (frameLayoutX == null) {
                frameLayoutX = x();
            }
            List<FrameLayout> listP = CollectionsKt.P(linkedList, 1);
            linkedList.clear();
            for (FrameLayout frameLayout : listP) {
                ViewParent parent = frameLayout.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(frameLayout);
                }
            }
            linkedList.add(frameLayoutX);
            getBindingService().getClass();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((FrameLayout) it.next()).setVisibility(8);
            }
            arrayList.clear();
            return;
        }
        this.binding.p.setText(hVar.b);
        arrayList.clear();
        arrayList.addAll(CollectionsKt.n0(hVar.f83545a));
        int i2 = this.f83456l;
        List listW0 = CollectionsKt.w0(arrayList, i2);
        N(null);
        while (linkedList.size() < listW0.size()) {
            linkedList.add(x());
        }
        while (linkedList.size() > listW0.size()) {
            FrameLayout frameLayout2 = (FrameLayout) CollectionsKt.c0(linkedList);
            linkedList.remove(frameLayout2);
            ViewParent parent2 = frameLayout2.getParent();
            ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(frameLayout2);
            }
        }
        ?? bindingService = getBindingService();
        in.swiggy.android.dls.imageloading.d dVar = this.o;
        InstamartCartCroutonV2$handleStackedItemData$2 instamartCartCroutonV2$handleStackedItemData$2 = new InstamartCartCroutonV2$handleStackedItemData$2(1, this, InstamartCartCroutonV2.class, "getScaleForPosition", "getScaleForPosition(I)F", 0);
        InstamartCartCroutonV2$handleStackedItemData$3 instamartCartCroutonV2$handleStackedItemData$3 = new InstamartCartCroutonV2$handleStackedItemData$3(1, this, InstamartCartCroutonV2.class, "getHorizontalBiasForPosition", "getHorizontalBiasForPosition(I)F", 0);
        bindingService.getClass();
        int i3 = 0;
        for (Object obj : listW0) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                Throwable th3 = th2;
                kotlin.collections.a0.p();
                throw th3;
            }
            g gVar = (g) obj;
            if (i3 < linkedList.size()) {
                ?? r6 = (FrameLayout) linkedList.get(i3);
                bindingService.a(r6, gVar.f83531a, dVar);
                float fFloatValue = ((Number) instamartCartCroutonV2$handleStackedItemData$2.invoke(Integer.valueOf(i3))).floatValue();
                float fFloatValue2 = ((Number) instamartCartCroutonV2$handleStackedItemData$3.invoke(Integer.valueOf(i3))).floatValue();
                th = th2;
                ViewGroup.LayoutParams layoutParams = r6.getLayoutParams();
                ?? r8 = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : th;
                r6.setScaleX(fFloatValue);
                r6.setScaleY(fFloatValue);
                r6.setAlpha(1.0f);
                r6.setTranslationZ((i2 - i3) * 2.0f);
                r6.setVisibility(0);
                if (r8 != 0) {
                    r8.E = fFloatValue2;
                }
                r6.setLayoutParams(r8);
            } else {
                th = th2;
            }
            i3 = i4;
            th2 = th;
        }
        int size = linkedList.size();
        for (int size2 = listW0.size(); size2 < size; size2++) {
            ((FrameLayout) linkedList.get(size2)).setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0080  */
    /* JADX WARN: Code duplicated, block: B:37:0x0084  */
    /* JADX WARN: Code duplicated, block: B:38:0x0087  */
    public final void C(boolean z) {
        h0 h0Var;
        f0 f0Var;
        CharSequence charSequence;
        i0 i0Var;
        i0 i0Var2;
        int color;
        i0 i0Var3;
        in.swiggy.dls.im.componentkit.databinding.c cVar = this.binding;
        DLSLottieAnimationView dLSLottieAnimationView = cVar.f83626j;
        DLSLottieAnimationView dLSLottieAnimationView2 = cVar.f83626j;
        DlsTextView dlsTextView = cVar.f83628l;
        if (dLSLottieAnimationView.getVisibility() == 0) {
            Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
            f fVar = this.f83455k;
            ref$FloatRef.f87426a = (fVar == null || (i0Var3 = fVar.f83518d) == null) ? 1.0f : i0Var3.f83554a * 0.01f;
            if (this.H || z) {
                this.H = false;
                if (fVar != null && (h0Var = fVar.f83519e) != null) {
                    M(h0Var);
                }
                if (ref$FloatRef.f87426a < 1.0f) {
                    getBindingService().b.f83625i.b(0.1f, false);
                } else {
                    getBindingService().b.f83625i.b(1.0f, false);
                }
            }
            f fVar2 = this.f83455k;
            if (fVar2 == null || (i0Var2 = fVar2.f83518d) == null) {
                f0Var = this.w;
                if (f0Var != null) {
                    charSequence = f0Var.f83528a;
                } else {
                    charSequence = null;
                }
            } else {
                Function2 function2 = fVar2.f83523i;
                String str = i0Var2.f83556d;
                String str2 = i0Var2.f83557e;
                if (str2 != null) {
                    color = q.f83576i;
                    try {
                        color = Color.parseColor(str2);
                    } catch (Exception unused) {
                    }
                } else {
                    color = q.f83576i;
                }
                charSequence = (Spannable) function2.invoke(str, Integer.valueOf(color));
                if (charSequence == null) {
                    f0Var = this.w;
                    if (f0Var != null) {
                        charSequence = f0Var.f83528a;
                    } else {
                        charSequence = null;
                    }
                }
            }
            getBindingService().c(charSequence);
            if (dlsTextView.getVisibility() != 0) {
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(dlsTextView, 0, false);
            }
            dLSLottieAnimationView2.l(this.K);
            getBindingService().b(false);
            dLSLottieAnimationView2.i();
            kotlinx.coroutines.n.w(this.z, null, null, new InstamartCartCroutonV2$hidePostNudgeLottie$2(ref$FloatRef, this, z, null), 3);
            f fVar3 = this.f83455k;
            if (((fVar3 == null || (i0Var = fVar3.f83518d) == null) ? false : i0Var.b) || !z) {
                I(false);
            } else {
                L(false, false);
            }
            this.w = null;
            this.x = false;
        }
    }

    public final boolean D() {
        f fVar = this.f83455k;
        if (fVar == null) {
            return false;
        }
        i0 i0Var = fVar.f83518d;
        h0 h0Var = fVar.f83519e;
        return h0Var != null && h0Var.b == h0Var.f83546a - 1 && (i0Var == null || ((int) i0Var.f83554a) == 100);
    }

    public final void E() throws Throwable {
        this.E = true;
        this.G = null;
        this.F = 0;
        B(null);
        in.swiggy.dls.im.componentkit.databinding.c cVar = this.binding;
        DlsTextView dlsTextView = cVar.f83628l;
        DLSLottieAnimationView dLSLottieAnimationView = cVar.f83626j;
        dlsTextView.setText((CharSequence) null);
        getBindingService().f83581e = null;
        u1 u1Var = this.C;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.C = null;
        dLSLottieAnimationView.l(this.K);
        dLSLottieAnimationView.setVisibility(8);
        dLSLottieAnimationView.i();
        this.w = null;
        this.x = false;
    }

    public final void F() {
        this.binding.f83626j.setAnimation("offer_unlocked.lottie");
        this.x = true;
        getBindingService().b(true);
        G();
    }

    public final void G() {
        final f0 f0Var = this.w;
        if (f0Var == null) {
            return;
        }
        final DLSLottieAnimationView dLSLottieAnimationView = this.binding.f83626j;
        Context context = dLSLottieAnimationView.getContext();
        context.getClass();
        dLSLottieAnimationView.setFontAssetDelegate(new in.swiggy.android.dls.utils.a(context));
        j0 j0Var = new j0(dLSLottieAnimationView);
        j0Var.a("InfoValue", f0Var.f83528a);
        j0Var.a("SavingsValue", f0Var.b);
        dLSLottieAnimationView.setTextDelegate(j0Var);
        z zVar = this.K;
        dLSLottieAnimationView.l(zVar);
        dLSLottieAnimationView.c(zVar);
        if (dLSLottieAnimationView.getComposition() == null) {
            dLSLottieAnimationView.d(new com.airbnb.lottie.a0() { // from class: in.swiggy.dls.im.componentkit.croutons.cart.t
                @Override // com.airbnb.lottie.a0
                public final void a(com.airbnb.lottie.j jVar) {
                    if (this.f83587a.I) {
                        DLSLottieAnimationView dLSLottieAnimationView2 = dLSLottieAnimationView;
                        j0 j0Var2 = new j0(dLSLottieAnimationView2);
                        f0 f0Var2 = f0Var;
                        j0Var2.a("InfoValue", f0Var2.f83528a);
                        j0Var2.a("SavingsValue", f0Var2.b);
                        dLSLottieAnimationView2.setTextDelegate(j0Var2);
                        dLSLottieAnimationView2.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        dLSLottieAnimationView2.j();
                    }
                }
            });
        } else {
            dLSLottieAnimationView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            dLSLottieAnimationView.j();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001e  */
    public final void I(boolean z) {
        Long lValueOf;
        u1 u1Var = this.C;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.C = null;
        f fVar = this.f83455k;
        i0 i0Var = fVar != null ? fVar.f83518d : null;
        if (!z) {
            f0 f0Var = this.w;
            if (f0Var != null) {
                lValueOf = Long.valueOf(f0Var.f83529c);
            } else {
                lValueOf = null;
            }
        } else if (i0Var != null) {
            lValueOf = Long.valueOf(i0Var.f83555c);
        } else {
            lValueOf = null;
        }
        this.C = kotlinx.coroutines.n.w(this.z, null, null, new InstamartCartCroutonV2$startProgressNudgeTimer$1(lValueOf != null ? lValueOf.longValue() : 3000L, this, null), 3);
    }

    public final void K(View view, long j2) {
        AnimatorSet animatorSetB = l.b(getAnimationHelper(), view, j2);
        animatorSetB.addListener(new c0(view, this, 1));
        in.swiggy.dls.im.componentkit.databinding.c cVar = this.binding;
        if (view.equals(cVar.f83622f)) {
            this.t = animatorSetB;
        } else if (view.equals(cVar.f83627k)) {
            this.u = animatorSetB;
        }
        animatorSetB.start();
    }

    public final void L(boolean z, boolean z2) {
        final q bindingService = getBindingService();
        int deviceWidth = getDeviceWidth();
        InstamartCartCroutonV2 instamartCartCroutonV2 = bindingService.f83578a;
        in.swiggy.dls.im.componentkit.databinding.c cVar = bindingService.b;
        if (!Intrinsics.e(bindingService.f83581e, Boolean.valueOf(z)) && instamartCartCroutonV2.isAttachedToWindow()) {
            cVar.f83629m.setLayoutTransition(null);
            cVar.f83621e.setLayoutTransition(null);
            final int dimensionPixelSize = deviceWidth - (instamartCartCroutonV2.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_28dp) * 2);
            final int dimensionPixelSize2 = instamartCartCroutonV2.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_160dp);
            int i2 = 1;
            boolean z3 = bindingService.f83581e == null;
            bindingService.f83581e = Boolean.valueOf(z);
            int i3 = z ? dimensionPixelSize : dimensionPixelSize2;
            if (z) {
                cVar.f83628l.setVisibility(0);
            } else {
                cVar.f83628l.setVisibility(8);
            }
            LinearLayoutCompat linearLayoutCompat = cVar.o;
            FrameLayout frameLayout = cVar.f83622f;
            linearLayoutCompat.setGravity(z ? 8388613 : 8388611);
            int i4 = z ? bindingService.f83579c : bindingService.f83580d;
            LinearLayoutCompat linearLayoutCompat2 = cVar.o;
            ViewGroup.LayoutParams layoutParams = linearLayoutCompat2.getLayoutParams();
            layoutParams.getClass();
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            eVar.setMarginEnd(i4);
            linearLayoutCompat2.setLayoutParams(eVar);
            N(Boolean.valueOf(z));
            if (!z2 || z3) {
                ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = i3;
                    frameLayout.setLayoutParams(layoutParams2);
                    frameLayout.requestLayout();
                } else if (!frameLayout.isLaidOut() || frameLayout.isLayoutRequested()) {
                    frameLayout.addOnLayoutChangeListener(new p(i3, 0));
                } else {
                    ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
                    if (layoutParams3 != null) {
                        layoutParams3.width = i3;
                        frameLayout.setLayoutParams(layoutParams3);
                        frameLayout.requestLayout();
                    }
                }
            } else {
                in.swiggy.android.widget.grid.meals.view.di.a.C(frameLayout, Haptic.Strong);
                int i5 = z ? dimensionPixelSize : dimensionPixelSize2;
                cVar.f83625i.setLayoutTransition(null);
                androidx.dynamicanimation.animation.h hVar = new androidx.dynamicanimation.animation.h(frameLayout, new com.google.android.material.progressindicator.i(i2), i5);
                hVar.f10512l.c(240.0f);
                hVar.f10512l.a(0.5f);
                hVar.a(new androidx.dynamicanimation.animation.f() { // from class: in.swiggy.dls.im.componentkit.croutons.cart.n
                    @Override // androidx.dynamicanimation.animation.f
                    public final void a(float f2) {
                        int i6 = dimensionPixelSize2;
                        float fC = kotlin.ranges.r.c((f2 - i6) / (dimensionPixelSize - i6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                        in.swiggy.dls.im.componentkit.databinding.c cVar2 = bindingService.b;
                        cVar2.f83628l.setAlpha(fC);
                        cVar2.f83628l.setVisibility(fC < 0.05f ? 8 : 0);
                    }
                });
                in.swiggy.android.mxn.utils.e eVar2 = new in.swiggy.android.mxn.utils.e(bindingService);
                ArrayList arrayList = hVar.f10510j;
                if (!arrayList.contains(eVar2)) {
                    arrayList.add(eVar2);
                }
                hVar.h();
            }
        }
        int size = this.f83457m.size();
        this.binding.f83625i.setExpanded(z);
        getAnimationHelper().d(size, z);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0038 A[PHI: r4
  0x0038: PHI (r4v1 float) = (r4v0 float), (r4v4 float) binds: [B:11:0x0022, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    public final void M(final h0 h0Var) {
        float f2;
        float f3;
        final int iMax = Math.max(h0Var.f83546a, 1);
        float f4 = h0Var.f83547c;
        Float fValueOf = Float.valueOf(f4);
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO > f4 || f4 > 1.0f) {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 1.0f;
        if (iMax > 1) {
            float f6 = iMax - 1;
            f5 = (1.0f - fFloatValue) / f6;
            if (f5 < 0.01f) {
                f2 = 1.0f - (f6 * 0.01f);
                f3 = 0.01f;
            } else {
                f2 = fFloatValue;
                f3 = f5;
            }
        } else {
            f2 = fFloatValue;
            f3 = f5;
        }
        String str = h0Var.f83548d;
        int color = -1;
        if (str != null) {
            try {
                color = Color.parseColor(str);
            } catch (Exception unused) {
            }
        }
        int i2 = color;
        this.G = new v(iMax, i2, androidx.core.graphics.b.e(i2, 102), f2, f3);
        this.F = h0Var.b;
        final q bindingService = getBindingService();
        final float f7 = f3;
        final float f8 = f2;
        final int i3 = h0Var.b;
        bindingService.getClass();
        bindingService.b.f83625i.post(new Runnable() { // from class: in.swiggy.dls.im.componentkit.croutons.cart.m
            @Override // java.lang.Runnable
            public final void run() {
                int color2;
                h0 h0Var2 = h0Var;
                String str2 = h0Var2.f83548d;
                int color3 = -1;
                if (str2 != null) {
                    try {
                        color2 = Color.parseColor(str2);
                    } catch (Exception unused2) {
                        color2 = -1;
                    }
                } else {
                    color2 = -1;
                }
                int iE = androidx.core.graphics.b.e(color2, 102);
                MultiSegmentProgressBar multiSegmentProgressBar = bindingService.b.f83625i;
                int i4 = q.f83575h;
                String str3 = h0Var2.f83549e;
                if (str3 != null) {
                    try {
                        color3 = Color.parseColor(str3);
                    } catch (Exception unused3) {
                    }
                }
                multiSegmentProgressBar.f83477k = i4;
                multiSegmentProgressBar.f83478l = iE;
                multiSegmentProgressBar.f83479m = color2;
                multiSegmentProgressBar.n = color3;
                multiSegmentProgressBar.a();
                int i5 = iMax;
                float f9 = f8;
                float f10 = f7;
                int i6 = i3;
                multiSegmentProgressBar.c(i5, f9, f10, i6);
                multiSegmentProgressBar.setCompletedSegmentCount(i6);
            }
        });
    }

    public final void N(Boolean bool) {
        boolean zBooleanValue;
        i0 i0Var;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            f fVar = this.f83455k;
            zBooleanValue = !(fVar == null || (i0Var = fVar.f83518d) == null || !i0Var.b) || Intrinsics.e(getBindingService().f83581e, Boolean.TRUE);
        }
        int dimension = (int) (zBooleanValue ? getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_40dp) : getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_64dp));
        if (this.f83453i == dimension) {
            return;
        }
        this.f83453i = dimension;
        q bindingService = getBindingService();
        int i2 = this.f83453i;
        View view = bindingService.b.n;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i2;
            view.setLayoutParams(layoutParams);
            view.requestLayout();
        } else {
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new p(i2, 1));
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = i2;
                view.setLayoutParams(layoutParams2);
                view.requestLayout();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0187  */
    /* JADX WARN: Code duplicated, block: B:68:0x011b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0120  */
    public final void O() throws Throwable {
        boolean z;
        float fFloatValue;
        int color;
        Float fValueOf;
        float f2;
        f fVar = this.f83455k;
        if (fVar == null) {
            return;
        }
        h hVar = fVar.f83520f;
        if (this.I && hVar.f83545a.size() <= 3) {
            q bindingService = getBindingService();
            in.swiggy.dls.im.componentkit.databinding.c cVar = bindingService.b;
            Lazy lazy = bindingService.f83583g;
            if (cVar.f83629m.getLayoutTransition() == null) {
                cVar.f83629m.setLayoutTransition((LayoutTransition) lazy.getF87262a());
                cVar.f83621e.setLayoutTransition((LayoutTransition) lazy.getF87262a());
            }
        }
        B(hVar);
        h0 h0Var = fVar.f83519e;
        if (this.G != null || h0Var == null) {
            z = true;
        } else {
            M(new h0(h0Var.f83546a, D() ? h0Var.b : 0, h0Var.f83547c, h0Var.f83548d, h0Var.f83549e));
            z = false;
        }
        List list = fVar.f83521g;
        CharSequence defaultProgressNudgeText = null;
        f0 f0Var = list != null ? (f0) CollectionsKt.d0(list) : null;
        if (f0Var != null && this.I) {
            fVar.o.invoke();
            getBindingService().b.f83625i.setVisibility(0);
            f fVar2 = this.f83455k;
            if (fVar2 == null) {
                return;
            }
            h0 h0Var2 = fVar2.f83519e;
            int i2 = h0Var2 != null ? h0Var2.b : -1;
            int i3 = this.F;
            if (i3 > i2) {
                this.H = false;
                y(f0Var);
                return;
            }
            this.H = i3 < i2;
            this.F = i2;
            getBindingService().c(f0Var.f83528a);
            getBindingService().b.f83625i.b(1.0f, true);
            kotlinx.coroutines.n.w(this.z, null, null, new InstamartCartCroutonV2$handlePostNudgeData$1(this, f0Var, null), 3);
            return;
        }
        boolean z2 = this.r != null;
        if (h0Var != null) {
            if (!z2 && this.binding.f83625i.getVisibility() != 0) {
                getBindingService().b.f83625i.setVisibility(0);
            }
            M(h0Var);
        } else if (!z2) {
            getBindingService().b.f83625i.setVisibility(8);
        }
        i0 i0Var = fVar.f83518d;
        f fVar3 = this.f83455k;
        if (fVar3 == null || fVar3.f83519e == null) {
            fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            if (D()) {
                f2 = 100.0f;
            } else {
                if (i0Var != null) {
                    f2 = i0Var.f83554a;
                } else {
                    fValueOf = null;
                }
                if (fValueOf != null) {
                    fFloatValue = fValueOf.floatValue();
                } else {
                    fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            }
            fValueOf = Float.valueOf(f2);
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
        }
        getBindingService().b.f83625i.b(fFloatValue * 0.01f, z);
        boolean z3 = this.r != null;
        boolean z4 = i0Var != null ? i0Var.b : false;
        Boolean bool = getBindingService().f83581e;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        if (!z3) {
            if (z4) {
                L(true, this.I);
            } else if (zBooleanValue && this.I) {
                I(true);
            } else {
                L(false, false);
            }
        }
        if (i0Var == null) {
            defaultProgressNudgeText = getDefaultProgressNudgeText();
        } else {
            f fVar4 = this.f83455k;
            if (fVar4 != null) {
                Function2 function2 = fVar4.f83523i;
                String str = i0Var.f83556d;
                String str2 = i0Var.f83557e;
                if (str2 != null) {
                    color = q.f83576i;
                    try {
                        color = Color.parseColor(str2);
                    } catch (Exception unused) {
                    }
                } else {
                    color = q.f83576i;
                }
                defaultProgressNudgeText = (Spannable) function2.invoke(str, Integer.valueOf(color));
            }
            if (defaultProgressNudgeText == null) {
                defaultProgressNudgeText = getDefaultProgressNudgeText();
            }
        }
        getBindingService().c(defaultProgressNudgeText);
    }

    @NotNull
    public final in.swiggy.dls.im.componentkit.databinding.c getBinding() {
        return this.binding;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Lifecycle lifecycle;
        super.onAttachedToWindow();
        this.I = true;
        if (this.y.isCancelled()) {
            w1 w1VarD = kotlinx.coroutines.n.d();
            this.y = w1VarD;
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            this.z = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a));
        }
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this.L);
        }
        in.swiggy.dls.im.componentkit.databinding.c cVar = this.binding;
        cVar.f83626j.setOutlineProvider(getPostNudgeOutline());
        cVar.f83626j.setClipToOutline(true);
        cVar.f83629m.setMinimumHeight(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Lifecycle lifecycle;
        super.onDetachedFromWindow();
        this.I = false;
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this.L);
        }
        t(true);
        AnimatorSet animatorSet = this.t;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.t = null;
        AnimatorSet animatorSet2 = this.u;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.u = null;
        AnimatorSet animatorSet3 = this.v;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        this.v = null;
        in.swiggy.dls.im.componentkit.databinding.c cVar = this.binding;
        cVar.f83626j.l(this.K);
        cVar.f83626j.i();
        u1 u1Var = this.C;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.C = null;
        u1 u1Var2 = this.B;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.B = null;
        u1 u1Var3 = this.D;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
        this.D = null;
        this.y.e(null);
        LinkedList linkedList = this.n;
        FrameLayout frameLayout = (FrameLayout) CollectionsKt.firstOrNull(linkedList);
        List<FrameLayout> listP = CollectionsKt.P(linkedList, 1);
        linkedList.clear();
        for (FrameLayout frameLayout2 : listP) {
            ViewParent parent = frameLayout2.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(frameLayout2);
            }
        }
        if (frameLayout != null) {
            linkedList.add(frameLayout);
        } else {
            linkedList.add(x());
        }
    }

    public final List s(FrameLayout frameLayout, int i2, long j2, boolean z) {
        float f2;
        if (i2 != 0) {
            f2 = i2 != 1 ? 0.85f : 0.92f;
        } else {
            f2 = 1.0f;
        }
        float fZ = z(i2);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        androidx.constraintlayout.widget.e eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
        frameLayout.setTranslationZ((this.f83456l - i2) * 2.0f);
        if (z) {
            frameLayout.setScaleX(f2);
            frameLayout.setScaleY(f2);
            if (eVar != null) {
                eVar.E = fZ;
            }
            frameLayout.setScaleY(f2);
            frameLayout.setLayoutParams(eVar);
            return EmptyList.f87280a;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) ViewGroup.SCALE_X, frameLayout.getScaleX(), f2);
        objectAnimatorOfFloat.setDuration(j2);
        PathInterpolator pathInterpolator = this.f83454j;
        objectAnimatorOfFloat.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat.addListener(new w(frameLayout, f2, 0));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) ViewGroup.SCALE_Y, frameLayout.getScaleY(), f2);
        objectAnimatorOfFloat2.setDuration(j2);
        objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat2.addListener(new w(frameLayout, f2, 1));
        ArrayList arrayList = new ArrayList();
        arrayList.add(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat2);
        if (eVar != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(eVar.E, fZ);
            valueAnimatorOfFloat.setDuration(j2);
            valueAnimatorOfFloat.addListener(new in.swiggy.android.widget.stackedDiscovery.animation.f(eVar, fZ, frameLayout));
            valueAnimatorOfFloat.addUpdateListener(new d1(12, eVar, frameLayout));
            arrayList.add(valueAnimatorOfFloat);
        }
        return arrayList;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setCartClickListener(@NotNull Function0<Unit> onCLick) {
        onCLick.getClass();
        FrameLayout frameLayout = this.binding.f83622f;
        frameLayout.setOnTouchListener(new in.swiggy.android.commonsui.view.otp.a(this, 14));
        frameLayout.setOnClickListener(new in.swiggy.dls.componentkit.menuitem.d0(16, this, onCLick));
    }

    public void setDataModel(f model) throws Throwable {
        this.f83455k = model;
        boolean z = this.I;
        int i2 = 0;
        in.swiggy.dls.im.componentkit.databinding.c cVar = this.binding;
        if (z) {
            in.swiggy.dls.im.componentkit.databinding.c cVar2 = getBindingService().b;
            cVar2.f83629m.setLayoutTransition(null);
            cVar2.f83621e.setLayoutTransition(null);
            cVar.f83629m.post(new u(i2, model, this));
            return;
        }
        if (model == null) {
            E();
            cVar.f83622f.setVisibility(8);
            return;
        }
        this.o = new in.swiggy.android.dls.imageloading.d(model.b, model.f83517c);
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.s;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
        }
        this.s = null;
        cVar.f83622f.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        cVar.f83621e.setAlpha(1.0f);
        cVar.f83622f.setVisibility(0);
        A(model.f83520f);
        O();
    }

    public final void setIsLowEndDevice(boolean isLowDevice) {
        this.f83446a = isLowDevice;
        this.binding.f83625i.setLowEndDevice(isLowDevice);
    }

    public final void setPreNudge(g0 preNudge) {
        Spannable spannable = preNudge != null ? preNudge.f83532a : null;
        boolean z = preNudge != null ? preNudge.b : false;
        boolean z2 = this.I;
        in.swiggy.dls.im.componentkit.databinding.c cVar = this.binding;
        if (!z2) {
            cVar.f83627k.setVisibility(z ? 0 : 8);
            return;
        }
        DlsTextView dlsTextView = cVar.f83627k;
        dlsTextView.setText(spannable);
        if (!z && dlsTextView.getVisibility() == 0) {
            u1 u1Var = this.B;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.B = null;
            AnimatorSet animatorSet = this.u;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            this.u = null;
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(dlsTextView, 8, false);
        }
        if (!z || dlsTextView.getVisibility() == 0) {
            return;
        }
        this.B = kotlinx.coroutines.n.w(this.z, null, null, new InstamartCartCroutonV2$handlePreNudge$1(this, null), 3);
    }

    public final void t(boolean z) {
        if (z) {
            AnimatorSet animatorSet = this.r;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.r;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
            }
            this.r = null;
            AnimatorSet animatorSet3 = this.t;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.t;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
            }
            this.t = null;
            AnimatorSet animatorSet5 = this.s;
            if (animatorSet5 != null) {
                animatorSet5.cancel();
            }
            AnimatorSet animatorSet6 = this.s;
            if (animatorSet6 != null) {
                animatorSet6.removeAllListeners();
            }
            this.s = null;
        }
        u();
        v();
        AnimatorSet animatorSet7 = this.u;
        if (animatorSet7 != null) {
            animatorSet7.cancel();
        }
        AnimatorSet animatorSet8 = this.u;
        if (animatorSet8 != null) {
            animatorSet8.removeAllListeners();
        }
        this.u = null;
    }

    public final void u() {
        ArrayList arrayList = this.p;
        List<AnimatorSet> listE0 = CollectionsKt.E0(arrayList);
        arrayList.clear();
        for (AnimatorSet animatorSet : listE0) {
            animatorSet.cancel();
            animatorSet.removeAllListeners();
        }
    }

    public final void v() {
        ArrayList arrayList = this.q;
        List<AnimatorSet> listE0 = CollectionsKt.E0(arrayList);
        arrayList.clear();
        for (AnimatorSet animatorSet : listE0) {
            animatorSet.cancel();
            animatorSet.removeAllListeners();
        }
    }

    public final void w(boolean z) {
        if (this.f83455k != null) {
            if (z) {
                in.swiggy.dls.im.componentkit.databinding.c cVar = this.binding;
                cVar.f83621e.setAlpha(1.0f);
                cVar.f83621e.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            } else {
                in.swiggy.dls.im.componentkit.databinding.c cVar2 = getBindingService().b;
                AppCompatImageView appCompatImageView = cVar2.f83624h;
                AppCompatImageView appCompatImageView2 = cVar2.f83623g;
                FrameLayout frameLayout = cVar2.f83619c;
                appCompatImageView.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                appCompatImageView.setAlpha(1.0f);
                appCompatImageView.setScaleX(1.0f);
                appCompatImageView.setScaleY(1.0f);
                appCompatImageView2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                appCompatImageView2.setAlpha(1.0f);
                appCompatImageView2.setScaleX(1.0f);
                appCompatImageView2.setScaleY(1.0f);
                frameLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                frameLayout.setAlpha(1.0f);
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(1.0f);
                frameLayout.setRotation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                frameLayout.setVisibility(8);
                cVar2.f83622f.setScaleX(1.0f);
                cVar2.b.setVisibility(8);
                I(true);
            }
        }
        this.r = null;
    }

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
    public final FrameLayout x() {
        in.swiggy.dls.im.componentkit.databinding.c cVar = this.binding;
        ConstraintLayout constraintLayout = cVar.f83621e;
        View view = cVar.n;
        FrameLayout frameLayout = new FrameLayout(getContext());
        androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e(-2, -2);
        eVar.t = view.getId();
        eVar.v = view.getId();
        eVar.f9453i = view.getId();
        eVar.f9456l = view.getId();
        eVar.E = 1.0f;
        frameLayout.setLayoutParams(eVar);
        frameLayout.setBackground(frameLayout.getContext().getDrawable(in.swiggy.dls.im.componentkit.c.im_ck_cart_latest_item_bg_v2));
        int dimensionPixelSize = frameLayout.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_1dp);
        frameLayout.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        frameLayout.setVisibility(4);
        Context context = getContext();
        context.getClass();
        ImageCard imageCard = new ImageCard(context, null);
        int dimensionPixelSize2 = imageCard.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_cart_latest_item_size_v2);
        imageCard.setLayoutParams(new FrameLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2));
        imageCard.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(1, imageCard.getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp), false));
        imageCard.setClipToOutline(true);
        imageCard.setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        imageCard.setPlaceholder(imageCard.getContext().getDrawable(in.swiggy.dls.im.componentkit.c.instamart_placeholder));
        frameLayout.addView(imageCard);
        constraintLayout.addView(frameLayout);
        return frameLayout;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    public final void y(f0 f0Var) {
        String str;
        boolean zBooleanValue;
        final int i2 = 1;
        L(true, true);
        final DLSLottieAnimationView dLSLottieAnimationView = this.binding.f83626j;
        if (dLSLottieAnimationView.f13953e.l()) {
            dLSLottieAnimationView.f();
        }
        dLSLottieAnimationView.i();
        dLSLottieAnimationView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        dLSLottieAnimationView.l(this.K);
        this.w = f0Var;
        getBindingService().getClass();
        String str2 = f0Var.f83530d;
        if (str2 == null) {
            str = null;
        } else {
            int iHashCode = str2.hashCode();
            if (iHashCode != -1065478024) {
                if (iHashCode != -754438248) {
                    if (iHashCode == -334625738 && str2.equals("MAX_SAVER_NUDGE")) {
                        str = "https://instamart-media-assets.swiggy.com/IM-PD-Assets/cart-crouton-2-0/max_saver_unlocked.lottie";
                    } else {
                        str = null;
                    }
                } else if (str2.equals("FREE_DEL")) {
                    str = "https://instamart-media-assets.swiggy.com/IM-PD-Assets/cart-crouton-2-0/free_del_unlocked.lottie";
                } else {
                    str = null;
                }
            } else if (str2.equals("FREE_DEL_BLACK")) {
                str = "https://instamart-media-assets.swiggy.com/IM-PD-Assets/cart-crouton-2-0/free_del_black.lottie";
            } else {
                str = null;
            }
        }
        if (str == null) {
            F();
            return;
        }
        f fVar = this.f83455k;
        final int i3 = 0;
        if (fVar != null) {
            in.swiggy.android.dls.compose.filterchip.c cVar = fVar.f83527m;
            Context context = getContext();
            context.getClass();
            zBooleanValue = ((Boolean) cVar.invoke(context, str)).booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            F();
            return;
        }
        com.airbnb.lottie.d0 d0VarK = com.airbnb.lottie.n.k(dLSLottieAnimationView.getContext(), str);
        d0VarK.b(new com.airbnb.lottie.z() { // from class: in.swiggy.dls.im.componentkit.croutons.cart.s
            @Override // com.airbnb.lottie.z
            public final void onResult(Object obj) {
                int i4 = i3;
                InstamartCartCroutonV2 instamartCartCroutonV2 = this;
                DLSLottieAnimationView dLSLottieAnimationView2 = dLSLottieAnimationView;
                switch (i4) {
                    case 0:
                        InstamartCartCroutonV2.o(dLSLottieAnimationView2, instamartCartCroutonV2, (com.airbnb.lottie.j) obj);
                        break;
                    default:
                        int i5 = InstamartCartCroutonV2.M;
                        if (dLSLottieAnimationView2.isAttachedToWindow()) {
                            instamartCartCroutonV2.F();
                        }
                        break;
                }
            }
        });
        d0VarK.a(new com.airbnb.lottie.z() { // from class: in.swiggy.dls.im.componentkit.croutons.cart.s
            @Override // com.airbnb.lottie.z
            public final void onResult(Object obj) {
                int i4 = i2;
                InstamartCartCroutonV2 instamartCartCroutonV2 = this;
                DLSLottieAnimationView dLSLottieAnimationView2 = dLSLottieAnimationView;
                switch (i4) {
                    case 0:
                        InstamartCartCroutonV2.o(dLSLottieAnimationView2, instamartCartCroutonV2, (com.airbnb.lottie.j) obj);
                        break;
                    default:
                        int i5 = InstamartCartCroutonV2.M;
                        if (dLSLottieAnimationView2.isAttachedToWindow()) {
                            instamartCartCroutonV2.F();
                        }
                        break;
                }
            }
        });
    }

    public final float z(int i2) {
        int size = this.f83457m.size();
        if (i2 != 0) {
            if (i2 == 1) {
                return size == 2 ? 1.0f : 0.531f;
            }
            if (i2 != 2) {
                return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            return 1.0f;
        }
        if (size == 1) {
            return 1.0f;
        }
        if (size != 2) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        return 0.531f;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public f m471getDataModel() {
        return this.f83455k;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InstamartCartCroutonV2(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ InstamartCartCroutonV2(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
