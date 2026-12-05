package in.swiggy.dls.componentkit.menuitem;

import android.animation.AnimatorInflater;
import android.animation.StateListAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.ui.m0;
import com.google.android.material.textview.MaterialTextView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.componentkit.databinding.r0;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u001f\u0010\u001b\u001a\u00020\f2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+R\u001b\u00101\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00109\u001a\u0002068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010;\u001a\u0002068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u00108R\u0014\u0010?\u001a\u00020<8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/RecommendedDishFirstRevampedItemToingBoldV2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/menuitem/c0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "play", "", "setPlayPriceComparisonStrip", "(Z)V", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/c0;", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/c0;)V", "", "quantity", "setQuantity", "(I)V", "setRestaurantDetails", "Lkotlin/Function0;", "onImageClickListener", "setItemClickListener", "(Lkotlin/jvm/functions/Function0;)V", "Lin/swiggy/dls/componentkit/menuitem/t;", "tag", "setTag", "(Lin/swiggy/dls/componentkit/menuitem/t;)V", "Landroid/text/Spanned;", "price", "setPrice", "(Landroid/text/Spanned;)V", "", "setStruckThroughPrice", "(Ljava/lang/String;)V", "Lin/swiggy/android/dls/a;", "componentAccessibilityInfo", "setAccessibilityInfo", "(Lin/swiggy/android/dls/a;)V", "Lin/swiggy/dls/componentkit/databinding/r0;", "a", "Lkotlin/Lazy;", "getBinding", "()Lin/swiggy/dls/componentkit/databinding/r0;", CLConstants.CRED_TYPE_BINDING, "Lin/swiggy/android/dls/imagecard/ImageCard;", "getImageCard", "()Lin/swiggy/android/dls/imagecard/ImageCard;", "imageCard", "Landroid/widget/ImageView;", "getTagIcon", "()Landroid/widget/ImageView;", "tagIcon", "getRatingBackGround", "ratingBackGround", "Lin/swiggy/dls/componentkit/menuitem/rating/MenuItemRating;", "getRatingsBinding", "()Lin/swiggy/dls/componentkit/menuitem/rating/MenuItemRating;", "ratingsBinding", "Lin/swiggy/android/dls/textview/DlsTextView;", "getPriceText", "()Lin/swiggy/android/dls/textview/DlsTextView;", "priceText", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RecommendedDishFirstRevampedItemToingBoldV2 extends ConstraintLayout {
    public static StateListAnimator n;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final Lazy binding;
    public in.swiggy.dls.componentkit.databinding.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c0 f80972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Haptic f80973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f80974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.bumptech.glide.o f80975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f80976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f80977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f80978i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f80979j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f80980k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f80981l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.material.snackbar.g f80982m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendedDishFirstRevampedItemToingBoldV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.binding = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new a0(this, 0));
        Haptic haptic = Haptic.Weak;
        this.f80973d = haptic;
        this.f80974e = new Handler(Looper.getMainLooper());
        com.bumptech.glide.o oVarF = com.bumptech.glide.c.b(context).f(context);
        oVarF.getClass();
        this.f80975f = oVarF;
        this.f80976g = EmptyList.f87280a;
        this.f80982m = new com.google.android.material.snackbar.g(this, 15);
        setClipChildren(false);
        setClipToPadding(false);
        this.f80973d = kotlin.jvm.internal.m.v(context, attributeSet, haptic);
        StateListAnimator stateListAnimatorLoadStateListAnimator = n;
        if (stateListAnimatorLoadStateListAnimator == null) {
            stateListAnimatorLoadStateListAnimator = AnimatorInflater.loadStateListAnimator(context.getApplicationContext(), in.swiggy.android.dls.e.scale_down_on_press);
            n = stateListAnimatorLoadStateListAnimator;
        }
        StateListAnimator stateListAnimatorClone = stateListAnimatorLoadStateListAnimator.clone();
        stateListAnimatorClone.getClass();
        setStateListAnimator(stateListAnimatorClone);
    }

    private final r0 getBinding() {
        return (r0) this.binding.getF87262a();
    }

    private final ImageCard getImageCard() {
        return getBinding().f80673d;
    }

    private final DlsTextView getPriceText() {
        return getBinding().f80677h;
    }

    private final ImageView getRatingBackGround() {
        return getBinding().f80678i;
    }

    private final MenuItemRating getRatingsBinding() {
        return getBinding().f80679j;
    }

    private final ImageView getTagIcon() {
        return getBinding().f80682m;
    }

    public static void l(RecommendedDishFirstRevampedItemToingBoldV2 recommendedDishFirstRevampedItemToingBoldV2, Function0 function0) {
        in.swiggy.android.widget.grid.meals.view.di.a.C(recommendedDishFirstRevampedItemToingBoldV2.getImageCard(), recommendedDishFirstRevampedItemToingBoldV2.f80973d);
        function0.invoke();
    }

    private final void setAccessibilityInfo(in.swiggy.android.dls.a componentAccessibilityInfo) {
        setContentDescription(componentAccessibilityInfo.f43904a);
    }

    private final void setItemClickListener(Function0<Unit> onImageClickListener) {
        if (onImageClickListener != null) {
            getBinding().f80671a.setOnClickListener(new f(8, onImageClickListener));
        } else {
            androidx.work.impl.utils.a.i(getImageCard());
        }
    }

    private final void setPrice(Spanned price) {
        getPriceText().setText(price);
    }

    @SuppressLint({"SetTextI18n"})
    private final void setRestaurantDetails(c0 model) {
        e0 e0Var = model.o;
        String str = e0Var != null ? e0Var.f81051a : null;
        if (str == null || StringsKt.T(str)) {
            getBinding().f80680k.setVisibility(4);
            getBinding().f80680k.setHeight(0);
        } else {
            DlsTextView dlsTextView = getBinding().f80680k;
            dlsTextView.setText(str);
            dlsTextView.setVisibility(str.length() <= 0 ? 8 : 0);
            dlsTextView.setOnClickListener(new m0(5, dlsTextView, this, model));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0047  */
    private final void setStruckThroughPrice(String price) {
        boolean z;
        String str;
        int i2;
        q qVar;
        q qVar2;
        String str2;
        q qVar3;
        q qVar4;
        if (price == null || StringsKt.T(price)) {
            getBinding().f80681l.setVisibility(4);
            getBinding().f80672c.setVisibility(8);
            getBinding().f80675f.setVisibility(8);
            getBinding().f80674e.setVisibility(8);
            getPriceText().setVisibility(0);
            return;
        }
        r0 binding = getBinding();
        DlsStrikethroughTextView dlsStrikethroughTextView = binding.f80681l;
        MaterialTextView materialTextView = binding.f80672c;
        dlsStrikethroughTextView.setVisibility(0);
        DlsStrikethroughTextView dlsStrikethroughTextView2 = binding.f80681l;
        c0 c0Var = this.f80972c;
        Spanned spanned = null;
        dlsStrikethroughTextView2.setText(c0Var != null ? c0Var.f81025j : null);
        c0 c0Var2 = this.f80972c;
        if (((c0Var2 == null || (qVar4 = c0Var2.f81017a) == null) ? null : qVar4.f81122k) != MenuItemOfferCategory.DEALRUSH) {
            z = false;
        } else {
            String str3 = c0Var2 != null ? c0Var2.f81025j : null;
            if (str3 == null || StringsKt.T(str3)) {
                z = false;
            } else {
                z = true;
            }
        }
        c0 c0Var3 = this.f80972c;
        String str4 = "";
        if (c0Var3 == null || (qVar3 = c0Var3.f81017a) == null || (str = qVar3.f81123l) == null) {
            str = "";
        }
        if (c0Var3 != null && (qVar2 = c0Var3.f81017a) != null && (str2 = qVar2.f81124m) != null) {
            str4 = str2;
        }
        if (z) {
            getBinding().f80675f.setVisibility((str.length() <= 0 || str4.length() <= 0) ? 8 : 0);
            getBinding().f80674e.setVisibility((str.length() <= 0 || str4.length() <= 0) ? 8 : 0);
            getBinding().f80675f.setText(str);
            getBinding().f80674e.setText(str4);
            Context context = getContext();
            context.getClass();
            in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.textColorHighestEmphasisInverse);
            MaterialTextView materialTextView2 = getBinding().f80672c;
            Context context2 = getContext();
            context2.getClass();
            materialTextView2.setTextColor(in.swiggy.android.feature.logout.a.g0(context2, in.swiggy.android.dls.f.textColorHighestEmphasisInverse));
        } else {
            MaterialTextView materialTextView3 = getBinding().f80672c;
            Context context3 = getContext();
            context3.getClass();
            materialTextView3.setTextColor(in.swiggy.android.feature.logout.a.g0(context3, in.swiggy.android.dls.f.specialPriceText));
            getBinding().f80675f.setVisibility(8);
            getBinding().f80674e.setVisibility(8);
        }
        if (z && str.length() == 0) {
            i2 = in.swiggy.dls.componentkit.f.dls_ck_price_crash_without_comms_bg;
        } else {
            i2 = (!z || str.length() <= 0) ? in.swiggy.dls.componentkit.f.dls_ck_bg_coloured_price_toing : in.swiggy.dls.componentkit.f.dls_ck_price_crash_with_comms_bg;
        }
        getBinding().f80672c.setBackgroundDrawable(getContext().getDrawable(i2));
        materialTextView.setVisibility(0);
        c0 c0Var4 = this.f80972c;
        if (c0Var4 != null && (qVar = c0Var4.f81017a) != null) {
            spanned = qVar.b;
        }
        materialTextView.setText(spanned);
        in.swiggy.android.restaurantlistingpage.repeatitems.e.y(materialTextView, in.swiggy.android.dls.f.textAppearanceBody3Bold);
        getPriceText().setVisibility(8);
    }

    private final void setTag(t tag) {
        if (tag instanceof s) {
            getTagIcon().setVisibility(8);
            getTagIcon().setImageDrawable(null);
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_recommended_revamped_menu_item_tag_icon_height);
            s sVar = (s) tag;
            in.swiggy.android.dls.imageloading.e eVar = sVar.f81153a;
            String strB = eVar.b.b(dimensionPixelSize, 0, eVar.f45173a);
            getTagIcon().setTag(getTagIcon().getId(), strB);
            sVar.a(getTagIcon(), strB);
            return;
        }
        boolean z = tag instanceof r;
        com.bumptech.glide.o oVar = this.f80975f;
        if (z) {
            oVar.m(getTagIcon());
            getTagIcon().setVisibility(0);
            getTagIcon().setImageDrawable(((r) tag).f81125a);
            getTagIcon().setTag(getTagIcon().getId(), null);
            return;
        }
        if (tag != null) {
            androidx.work.impl.model.p.j();
            return;
        }
        oVar.m(getTagIcon());
        getTagIcon().setVisibility(8);
        getTagIcon().setImageDrawable(null);
        getTagIcon().setTag(getTagIcon().getId(), null);
    }

    public final void m() {
        if (!this.f80977h || this.f80976g.size() < 2) {
            p();
            return;
        }
        if (!this.f80979j) {
            p();
            return;
        }
        Handler handler = this.f80974e;
        com.google.android.material.snackbar.g gVar = this.f80982m;
        handler.removeCallbacks(gVar);
        this.f80981l = 0;
        handler.postDelayed(gVar, 400L);
    }

    public final void n(u uVar, in.swiggy.android.dls.imageloading.d dVar) {
        Object failure;
        FrameLayout frameLayoutR = r();
        View viewFindViewById = frameLayoutR.findViewById(in.swiggy.dls.componentkit.g.price_comparison_text);
        viewFindViewById.getClass();
        DlsTextView dlsTextView = (DlsTextView) viewFindViewById;
        String str = uVar.f81155c;
        String str2 = uVar.f81154a;
        dlsTextView.setText(str);
        dlsTextView.setMaxLines(1);
        dlsTextView.setTextStyleV2(uVar.f81158f);
        dlsTextView.setTextColor(uVar.f81157e);
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_20dp);
        try {
            kotlin.k kVar = Result.b;
            failure = URLDecoder.decode(str2, StandardCharsets.UTF_8.name());
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = str2;
        if (Result.a(failure) == null) {
            obj = failure;
        }
        String str3 = (String) obj;
        in.swiggy.android.dls.imageloading.h hVar = dVar.f45172a;
        str3.getClass();
        String strB = hVar.b(dimensionPixelSize, 0, str3);
        if (!o()) {
            View viewFindViewById2 = frameLayoutR.findViewById(in.swiggy.dls.componentkit.g.price_comparison_image);
            viewFindViewById2.getClass();
            ((ImageView) viewFindViewById2).setVisibility(8);
            View viewFindViewById3 = frameLayoutR.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
            viewFindViewById3.getClass();
            ((LottieAnimationView) viewFindViewById3).f();
            View viewFindViewById4 = frameLayoutR.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
            viewFindViewById4.getClass();
            ((LottieAnimationView) viewFindViewById4).setVisibility(8);
            return;
        }
        if (!uVar.b) {
            View viewFindViewById5 = frameLayoutR.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
            viewFindViewById5.getClass();
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewFindViewById5;
            View viewFindViewById6 = frameLayoutR.findViewById(in.swiggy.dls.componentkit.g.price_comparison_image);
            viewFindViewById6.getClass();
            ImageView imageView = (ImageView) viewFindViewById6;
            lottieAnimationView.f();
            lottieAnimationView.setVisibility(8);
            imageView.setVisibility(0);
            dVar.b.a(strB, imageView, new e(3));
            return;
        }
        View viewFindViewById7 = frameLayoutR.findViewById(in.swiggy.dls.componentkit.g.price_comparison_image);
        viewFindViewById7.getClass();
        ImageView imageView2 = (ImageView) viewFindViewById7;
        View viewFindViewById8 = frameLayoutR.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
        viewFindViewById8.getClass();
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) viewFindViewById8;
        imageView2.setVisibility(8);
        lottieAnimationView2.setVisibility(0);
        this.f80975f.m(imageView2);
        com.airbnb.lottie.d0 d0VarK = com.airbnb.lottie.n.k(getContext(), strB);
        d0VarK.b(new com.swiggy.android.dw.renderer.view.ui.view.e(6, this, lottieAnimationView2));
        d0VarK.a(new g(lottieAnimationView2, 1));
    }

    public final boolean o() {
        Context context = getContext();
        context.getClass();
        Activity activityC = androidx.work.impl.utils.a.c(context);
        if (activityC == null) {
            return true;
        }
        return (activityC.isFinishing() || activityC.isDestroyed()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        p();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        in.swiggy.android.dls.a aVar;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        c0 c0Var = this.f80972c;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = new AccessibilityNodeInfo.AccessibilityAction(16, (c0Var == null || (aVar = c0Var.f81023h) == null) ? null : aVar.b);
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.addAction(accessibilityAction);
        }
    }

    public final void p() {
        this.f80974e.removeCallbacks(this.f80982m);
        View viewFindViewById = findViewById(in.swiggy.dls.componentkit.g.price_comparison_viewport);
        if (viewFindViewById != null) {
            View viewFindViewById2 = viewFindViewById.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
            viewFindViewById2.getClass();
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewFindViewById2;
            if (lottieAnimationView.f13953e.l() || lottieAnimationView.getProgress() < 1.0f) {
                lottieAnimationView.f();
                lottieAnimationView.setProgress(1.0f);
            }
            View viewFindViewById3 = viewFindViewById.findViewById(in.swiggy.dls.componentkit.g.price_comparison_root);
            viewFindViewById3.getClass();
            ((LinearLayout) viewFindViewById3).setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
    }

    public final void q() {
        getBinding().b.f80343c.setVisibility(8);
    }

    public final FrameLayout r() {
        ViewStub viewStub = getBinding().f80676g;
        FrameLayout frameLayout = (FrameLayout) findViewById(in.swiggy.dls.componentkit.g.price_comparison_viewport);
        if (frameLayout != null) {
            return frameLayout;
        }
        View viewInflate = viewStub.inflate();
        viewInflate.getClass();
        return (FrameLayout) viewInflate;
    }

    public final void s(y yVar) {
        c0 c0Var;
        q qVar;
        if (yVar != null) {
            c0 c0Var2 = this.f80972c;
            c0 c0VarA = null;
            q qVarA = (c0Var2 == null || (qVar = c0Var2.f81017a) == null) ? null : q.a(qVar, yVar.b);
            if (qVarA != null && (c0Var = this.f80972c) != null) {
                c0VarA = c0.a(c0Var, qVarA, String.valueOf(yVar.f81173a));
            }
            this.f80972c = c0VarA;
            if (c0VarA != null) {
                setPrice(c0VarA.f81017a.b);
                setStruckThroughPrice(c0VarA.f81025j);
            }
        }
    }

    public void setDataModel(@NotNull c0 model) {
        int i2;
        int i3;
        Integer num;
        Integer num2;
        model.getClass();
        this.f80972c = model;
        String str = model.b;
        q qVar = model.f81017a;
        in.swiggy.android.dls.imageloading.d dVar = model.f81018c;
        Function0<Unit> function0 = model.f81024i;
        Boolean bool = model.u;
        ImageCard imageCard = getImageCard();
        ViewGroup.LayoutParams layoutParams = imageCard.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_small_image_card_width);
        c0 c0Var = this.f80972c;
        if ((c0Var != null ? c0Var.s : null) != null && c0Var != null && (num2 = c0Var.s) != null) {
            dimensionPixelSize = num2.intValue();
        }
        layoutParams2.width = dimensionPixelSize;
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_small_image_card_height);
        c0 c0Var2 = this.f80972c;
        if ((c0Var2 != null ? c0Var2.t : null) != null && c0Var2 != null && (num = c0Var2.t) != null) {
            dimensionPixelSize2 = num.intValue();
        }
        layoutParams2.height = dimensionPixelSize2;
        imageCard.setLayoutParams(layoutParams2);
        com.payu.crashlogger.e.M(getImageCard(), str, dVar);
        if (function0 != null) {
            getImageCard().setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(26, (Object) this, (Function0) function0));
        } else {
            androidx.work.impl.utils.a.i(getImageCard());
        }
        getImageCard().setShouldGrayscale(Intrinsics.e(bool, Boolean.TRUE));
        setTag(model.f81019d);
        e.i(getBinding().n, qVar.f81113a, qVar.f81114c, model.C, model.D);
        in.swiggy.dls.componentkit.menuitem.rating.e eVar = qVar.f81120i;
        if (eVar == null || eVar.f81141a <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            getRatingsBinding().setVisibility(8);
            getRatingBackGround().setVisibility(8);
        } else {
            in.swiggy.dls.componentkit.menuitem.rating.d dVar2 = eVar.f81150k;
            if (dVar2 == null) {
                dVar2 = new in.swiggy.dls.componentkit.menuitem.rating.d(null, null, null, null, null);
            }
            Integer numValueOf = Integer.valueOf(in.swiggy.dls.componentkit.e.dls_ck_dimen_17dp);
            int i4 = in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp;
            int i5 = in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp;
            in.swiggy.dls.componentkit.menuitem.rating.c cVar = new in.swiggy.dls.componentkit.menuitem.rating.c(i4, i5, 0, 0, 12);
            in.swiggy.dls.componentkit.menuitem.rating.c cVar2 = dVar2.f81140e;
            if (cVar2 == null) {
                cVar2 = new in.swiggy.dls.componentkit.menuitem.rating.c(0, 0, 0, 0, 15);
            }
            in.swiggy.dls.componentkit.menuitem.rating.d dVar3 = new in.swiggy.dls.componentkit.menuitem.rating.d(numValueOf, dVar2.b, dVar2.f81138c, cVar, new in.swiggy.dls.componentkit.menuitem.rating.c(i5, cVar2.b, cVar2.f81135c, cVar2.f81136d));
            MenuItemRating ratingsBinding = getRatingsBinding();
            float f2 = eVar.f81141a;
            float f3 = eVar.b;
            String str2 = eVar.f81142c;
            TextColor textColor = eVar.f81143d;
            TextColor textColor2 = eVar.f81144e;
            TextColor textColor3 = eVar.f81145f;
            in.swiggy.dls.componentkit.menuitem.rating.b bVar = eVar.f81146g;
            Integer num3 = eVar.f81147h;
            TextStyleV2 textStyleV2 = eVar.f81148i;
            TextStyleV2 textStyleV3 = eVar.f81149j;
            in.swiggy.dls.componentkit.menuitem.rating.a aVar = eVar.f81151l;
            boolean z = eVar.f81152m;
            textColor.getClass();
            textColor2.getClass();
            textColor3.getClass();
            ratingsBinding.setDataModel(new in.swiggy.dls.componentkit.menuitem.rating.e(f2, f3, str2, textColor, textColor2, textColor3, bVar, num3, textStyleV2, textStyleV3, dVar3, aVar, z));
            getRatingsBinding().setVisibility(0);
            getRatingBackGround().setVisibility(0);
        }
        setRestaurantDetails(model);
        setPrice(qVar.b);
        setStruckThroughPrice(model.f81025j);
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar = model.f81022g;
        Integer num4 = model.f81021f;
        if (hVar instanceof a) {
            a aVar2 = (a) hVar;
            in.swiggy.android.dls.addbutton.g gVar = new in.swiggy.android.dls.addbutton.g(new in.swiggy.android.dls.addbutton.s(in.swiggy.android.dls.addbutton.t.f43984c), aVar2.f81007a, aVar2.b, aVar2.f81008c, "", num4 != null ? num4.intValue() : 0, null, ItemEmphasis.LOW, null, null, aVar2.f81010e, null, null, null, null, null, null, 259904);
            getBinding().b.f80343c.setVisibility(0);
            getBinding().b.f80343c.setDataModel(gVar);
            in.swiggy.dls.componentkit.databinding.d0 d0Var = this.b;
            if (d0Var != null) {
                d0Var.f80415c.setVisibility(8);
            }
            getBinding().b.b.setVisibility(0);
        } else {
            if (!(hVar instanceof b)) {
                androidx.work.impl.model.p.j();
                return;
            }
            getBinding().o.setOnInflateListener(new in.swiggy.android.clusterwidget.e(13, this, hVar));
            q();
            b bVar2 = (b) hVar;
            in.swiggy.dls.componentkit.databinding.d0 d0Var2 = this.b;
            if (d0Var2 != null) {
                d0Var2.f80415c.setVisibility(0);
            }
            in.swiggy.dls.componentkit.databinding.d0 d0Var3 = this.b;
            if (d0Var3 != null) {
                d0Var3.f80415c.setLabel(bVar2.f81014a);
            }
            getBinding().o.setVisibility(0);
        }
        setAccessibilityInfo(model.f81023h);
        setItemClickListener(function0);
        v vVar = model.M;
        p();
        View viewFindViewById = findViewById(in.swiggy.dls.componentkit.g.price_comparison_viewport);
        if (viewFindViewById != null) {
            viewFindViewById.setTag(null);
        }
        if (vVar != null) {
            ArrayList arrayList = vVar.f81167a;
            if (!arrayList.isEmpty()) {
                ViewStub viewStub = getBinding().f80676g;
                if (viewStub.getParent() != null) {
                    i2 = 0;
                    viewStub.setVisibility(0);
                } else {
                    i2 = 0;
                }
                FrameLayout frameLayoutR = r();
                frameLayoutR.setVisibility(i2);
                frameLayoutR.setClipChildren(true);
                frameLayoutR.setClipToPadding(true);
                frameLayoutR.setOutlineProvider(ViewOutlineProvider.BOUNDS);
                frameLayoutR.setClipToOutline(true);
                this.f80976g = arrayList;
                this.f80977h = vVar.b;
                this.f80978i = i2;
                c0 c0Var3 = this.f80972c;
                if (c0Var3 != null) {
                    int i6 = c0Var3.N;
                    i3 = i6 < 0 ? i2 : i6;
                } else {
                    i3 = i2;
                }
                this.f80980k = i3;
                this.f80981l = i2;
                View viewFindViewById2 = r().findViewById(in.swiggy.dls.componentkit.g.price_comparison_root);
                viewFindViewById2.getClass();
                ((LinearLayout) viewFindViewById2).setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                n((u) arrayList.get(i2), dVar);
                m();
                return;
            }
        }
        ViewStub viewStub2 = getBinding().f80676g;
        View viewFindViewById3 = findViewById(in.swiggy.dls.componentkit.g.price_comparison_viewport);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(8);
        }
        if (viewStub2.getParent() != null) {
            viewStub2.setVisibility(8);
        }
        this.f80976g = EmptyList.f87280a;
        this.f80977h = false;
        this.f80980k = 0;
        this.f80981l = 0;
    }

    public final void setPlayPriceComparisonStrip(boolean play) {
        if (this.f80979j == play) {
            return;
        }
        this.f80979j = play;
        m();
    }

    public final void setQuantity(int quantity) {
        getBinding().b.f80343c.B(quantity);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c0 m376getDataModel() {
        return this.f80972c;
    }
}
