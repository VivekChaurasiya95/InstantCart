package in.swiggy.dls.componentkit.menuitem;

import android.animation.AnimatorInflater;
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
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.ui.m0;
import com.google.android.material.textview.MaterialTextView;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.s0;
import in.swiggy.dls.toing.componentkit.addButton.AddItemButtonV2ToingVariant;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u001f\u0010\u001b\u001a\u00020\f2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+R\u001b\u00100\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/RecommendedDishFirstRevampedItemToingV2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/menuitem/c0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "play", "", "setPlayPriceComparisonStrip", "(Z)V", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/c0;", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/c0;)V", "", "quantity", "setQuantity", "(I)V", "setRestaurantDetails", "Lkotlin/Function0;", "onImageClickListener", "setItemClickListener", "(Lkotlin/jvm/functions/Function0;)V", "Lin/swiggy/dls/componentkit/menuitem/t;", "tag", "setTag", "(Lin/swiggy/dls/componentkit/menuitem/t;)V", "Landroid/text/Spanned;", "price", "setPrice", "(Landroid/text/Spanned;)V", "", "setStruckThroughPrice", "(Ljava/lang/String;)V", "Lin/swiggy/android/dls/a;", "componentAccessibilityInfo", "setAccessibilityInfo", "(Lin/swiggy/android/dls/a;)V", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lkotlin/Lazy;", "getRxNamePrefix", "()Ljava/lang/String;", "rxNamePrefix", "Lin/swiggy/android/dls/imagecard/ImageCard;", "getImageCard", "()Lin/swiggy/android/dls/imagecard/ImageCard;", "imageCard", "Landroid/widget/ImageView;", "getTagIcon", "()Landroid/widget/ImageView;", "tagIcon", "Lin/swiggy/android/dls/textview/DlsTextView;", "getPriceText", "()Lin/swiggy/android/dls/textview/DlsTextView;", "priceText", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RecommendedDishFirstRevampedItemToingV2 extends ConstraintLayout {
    public static final /* synthetic */ int o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0 f80983a;
    public in.swiggy.android.dls.databinding.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.dls.componentkit.databinding.d0 f80984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final Lazy rxNamePrefix;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c0 f80986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Haptic f80987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f80988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f80989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f80990i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f80991j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f80992k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f80993l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f80994m;
    public final com.google.android.material.snackbar.g n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendedDishFirstRevampedItemToingV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, RecommendedDishFirstRevampedItemToingV2$binding$1.b);
        aVarO.getClass();
        s0 s0Var = (s0) aVarO;
        this.f80983a = s0Var;
        this.rxNamePrefix = LazyKt.lazy(new a0(this, 2));
        Haptic haptic = Haptic.Weak;
        this.f80987f = haptic;
        this.f80988g = new Handler(Looper.getMainLooper());
        this.f80989h = EmptyList.f87280a;
        this.n = new com.google.android.material.snackbar.g(this, 16);
        this.f80987f = kotlin.jvm.internal.m.v(context, attributeSet, haptic);
        s0Var.f80683a.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, in.swiggy.android.dls.e.scale_down_on_press));
    }

    private final ImageCard getImageCard() {
        return this.f80983a.f80685d;
    }

    private final DlsTextView getPriceText() {
        return this.f80983a.f80689h;
    }

    private final String getRxNamePrefix() {
        return (String) this.rxNamePrefix.getF87262a();
    }

    private final ImageView getTagIcon() {
        return this.f80983a.f80693l;
    }

    public static void l(RecommendedDishFirstRevampedItemToingV2 recommendedDishFirstRevampedItemToingV2, Function0 function0) {
        in.swiggy.android.widget.grid.meals.view.di.a.C(recommendedDishFirstRevampedItemToingV2.getImageCard(), recommendedDishFirstRevampedItemToingV2.f80987f);
        function0.invoke();
    }

    private final void setAccessibilityInfo(in.swiggy.android.dls.a componentAccessibilityInfo) {
        setContentDescription(componentAccessibilityInfo.f43904a);
    }

    private final void setItemClickListener(Function0<Unit> onImageClickListener) {
        if (onImageClickListener != null) {
            this.f80983a.f80683a.setOnClickListener(new f(9, onImageClickListener));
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
        s0 s0Var = this.f80983a;
        if (str == null || StringsKt.T(str)) {
            s0Var.f80691j.setVisibility(8);
            return;
        }
        DlsTextView dlsTextView = s0Var.f80691j;
        dlsTextView.setText(getRxNamePrefix() + " " + str);
        dlsTextView.setVisibility(str.length() > 0 ? 0 : 8);
        dlsTextView.setOnClickListener(new m0(6, dlsTextView, this, model));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setStruckThroughPrice(String price) {
        boolean z;
        String str;
        int i2;
        q qVar;
        q qVar2;
        String str2;
        q qVar3;
        q qVar4;
        s0 s0Var = this.f80983a;
        if (price == null || StringsKt.T(price)) {
            s0Var.f80692k.setVisibility(4);
            s0Var.f80684c.setVisibility(8);
            s0Var.f80687f.setVisibility(8);
            s0Var.f80686e.setVisibility(8);
            getPriceText().setVisibility(0);
            return;
        }
        DlsStrikethroughTextView dlsStrikethroughTextView = s0Var.f80692k;
        AppCompatTextView appCompatTextView = s0Var.f80686e;
        AppCompatTextView appCompatTextView2 = s0Var.f80687f;
        MaterialTextView materialTextView = s0Var.f80684c;
        dlsStrikethroughTextView.setVisibility(0);
        DlsStrikethroughTextView dlsStrikethroughTextView2 = s0Var.f80692k;
        c0 c0Var = this.f80986e;
        Spanned spanned = null;
        dlsStrikethroughTextView2.setText(c0Var != null ? c0Var.f81025j : null);
        c0 c0Var2 = this.f80986e;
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
        c0 c0Var3 = this.f80986e;
        String str4 = "";
        if (c0Var3 == null || (qVar3 = c0Var3.f81017a) == null || (str = qVar3.f81123l) == null) {
            str = "";
        }
        if (c0Var3 != null && (qVar2 = c0Var3.f81017a) != null && (str2 = qVar2.f81124m) != null) {
            str4 = str2;
        }
        if (z) {
            appCompatTextView2.setVisibility((str.length() <= 0 || str4.length() <= 0) ? 8 : 0);
            appCompatTextView.setVisibility((str.length() <= 0 || str4.length() <= 0) ? 8 : 0);
            appCompatTextView2.setText(str);
            appCompatTextView.setText(str4);
            Context context = getContext();
            context.getClass();
            in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.textColorHighestEmphasisInverse);
            Context context2 = getContext();
            context2.getClass();
            materialTextView.setTextColor(in.swiggy.android.feature.logout.a.g0(context2, in.swiggy.android.dls.f.textColorHighestEmphasisInverse));
        } else {
            Context context3 = getContext();
            context3.getClass();
            materialTextView.setTextColor(in.swiggy.android.feature.logout.a.g0(context3, in.swiggy.android.dls.f.specialPriceText));
            appCompatTextView2.setVisibility(8);
            appCompatTextView.setVisibility(8);
        }
        if (z && str.length() == 0) {
            i2 = in.swiggy.dls.componentkit.f.dls_ck_price_crash_without_comms_bg;
        } else {
            i2 = (!z || str.length() <= 0) ? in.swiggy.dls.componentkit.f.dls_ck_bg_coloured_price_toing : in.swiggy.dls.componentkit.f.dls_ck_price_crash_with_comms_bg;
        }
        materialTextView.setBackgroundDrawable(getContext().getDrawable(i2));
        materialTextView.setVisibility(0);
        c0 c0Var4 = this.f80986e;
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

    public final void m() {
        if (!this.f80990i || this.f80989h.size() < 2) {
            p();
            return;
        }
        if (!this.f80992k) {
            p();
            return;
        }
        Handler handler = this.f80988g;
        com.google.android.material.snackbar.g gVar = this.n;
        handler.removeCallbacks(gVar);
        this.f80994m = 0;
        handler.postDelayed(gVar, 400L);
    }

    public final void n(u uVar, in.swiggy.android.dls.imageloading.d dVar) {
        Object failure;
        FrameLayout frameLayoutS = s();
        View viewFindViewById = frameLayoutS.findViewById(in.swiggy.dls.componentkit.g.price_comparison_text);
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
            View viewFindViewById2 = frameLayoutS.findViewById(in.swiggy.dls.componentkit.g.price_comparison_image);
            viewFindViewById2.getClass();
            ((ImageView) viewFindViewById2).setVisibility(8);
            View viewFindViewById3 = frameLayoutS.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
            viewFindViewById3.getClass();
            ((LottieAnimationView) viewFindViewById3).f();
            View viewFindViewById4 = frameLayoutS.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
            viewFindViewById4.getClass();
            ((LottieAnimationView) viewFindViewById4).setVisibility(8);
            return;
        }
        if (!uVar.b) {
            View viewFindViewById5 = frameLayoutS.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
            viewFindViewById5.getClass();
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewFindViewById5;
            View viewFindViewById6 = frameLayoutS.findViewById(in.swiggy.dls.componentkit.g.price_comparison_image);
            viewFindViewById6.getClass();
            ImageView imageView = (ImageView) viewFindViewById6;
            lottieAnimationView.f();
            lottieAnimationView.setVisibility(8);
            imageView.setVisibility(0);
            dVar.b.a(strB, imageView, new e(4));
            return;
        }
        View viewFindViewById7 = frameLayoutS.findViewById(in.swiggy.dls.componentkit.g.price_comparison_image);
        viewFindViewById7.getClass();
        ImageView imageView2 = (ImageView) viewFindViewById7;
        View viewFindViewById8 = frameLayoutS.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
        viewFindViewById8.getClass();
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) viewFindViewById8;
        imageView2.setVisibility(8);
        lottieAnimationView2.setVisibility(0);
        com.bumptech.glide.c.e(imageView2).m(imageView2);
        com.airbnb.lottie.d0 d0VarK = com.airbnb.lottie.n.k(getContext(), strB);
        d0VarK.b(new com.swiggy.android.dw.renderer.view.ui.view.e(7, this, lottieAnimationView2));
        d0VarK.a(new g(lottieAnimationView2, 2));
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
        c0 c0Var = this.f80986e;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = new AccessibilityNodeInfo.AccessibilityAction(16, (c0Var == null || (aVar = c0Var.f81023h) == null) ? null : aVar.b);
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.addAction(accessibilityAction);
        }
    }

    public final void p() {
        this.f80988g.removeCallbacks(this.n);
        View viewFindViewById = findViewById(in.swiggy.dls.componentkit.g.price_comparison_viewport);
        if (viewFindViewById != null) {
            View viewFindViewById2 = viewFindViewById.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
            viewFindViewById2.getClass();
            ((LottieAnimationView) viewFindViewById2).f();
            View viewFindViewById3 = viewFindViewById.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
            viewFindViewById3.getClass();
            ((LottieAnimationView) viewFindViewById3).setProgress(1.0f);
            View viewFindViewById4 = viewFindViewById.findViewById(in.swiggy.dls.componentkit.g.price_comparison_root);
            viewFindViewById4.getClass();
            ((LinearLayout) viewFindViewById4).setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
    }

    public final void q(q qVar) {
        z zVar = qVar.f81121j;
        if (zVar == null) {
            in.swiggy.android.dls.databinding.h hVar = this.b;
            if (hVar != null) {
                ((HorizontalMenuItemRating) hVar.f44996e).setVisibility(8);
                return;
            }
            return;
        }
        float f2 = zVar.f81174a;
        in.swiggy.android.dls.databinding.h hVar2 = this.b;
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            if (hVar2 != null) {
                ((HorizontalMenuItemRating) hVar2.f44996e).setVisibility(8);
            }
        } else {
            if (hVar2 != null) {
                ((HorizontalMenuItemRating) hVar2.f44996e).setDataModel(zVar);
            }
            in.swiggy.android.dls.databinding.h hVar3 = this.b;
            if (hVar3 != null) {
                ((HorizontalMenuItemRating) hVar3.f44996e).setVisibility(0);
            }
        }
    }

    public final void r(c0 c0Var) {
        e0 e0Var = c0Var.o;
        String str = e0Var != null ? e0Var.b : null;
        if (str == null || StringsKt.T(str)) {
            in.swiggy.android.dls.databinding.h hVar = this.b;
            if (hVar != null) {
                ((DlsTextView) hVar.b).setVisibility(8);
                return;
            }
            return;
        }
        z zVar = c0Var.f81017a.f81121j;
        String strConcat = ((zVar != null && zVar.f81174a > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? defpackage.w.D(" ", getResources().getString(in.swiggy.dls.componentkit.l.dls_ck_bullet_points), " ") : "").concat(str);
        boolean z = str.length() > 0;
        in.swiggy.android.dls.databinding.h hVar2 = this.b;
        if (hVar2 != null) {
            ((DlsTextView) hVar2.b).setText(strConcat);
        }
        in.swiggy.android.dls.databinding.h hVar3 = this.b;
        if (hVar3 != null) {
            ((DlsTextView) hVar3.b).setVisibility(z ? 0 : 8);
        }
    }

    public final FrameLayout s() {
        ViewStub viewStub = this.f80983a.f80688g;
        FrameLayout frameLayout = (FrameLayout) findViewById(in.swiggy.dls.componentkit.g.price_comparison_viewport);
        if (frameLayout != null) {
            return frameLayout;
        }
        View viewInflate = viewStub.inflate();
        viewInflate.getClass();
        return (FrameLayout) viewInflate;
    }

    public void setDataModel(@NotNull c0 model) {
        float f2;
        ConstraintLayout constraintLayout;
        int i2;
        Integer num;
        Integer num2;
        model.getClass();
        this.f80986e = model;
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
        c0 c0Var = this.f80986e;
        if ((c0Var != null ? c0Var.s : null) != null && c0Var != null && (num2 = c0Var.s) != null) {
            dimensionPixelSize = num2.intValue();
        }
        layoutParams2.width = dimensionPixelSize;
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_small_image_card_height);
        c0 c0Var2 = this.f80986e;
        if ((c0Var2 != null ? c0Var2.t : null) != null && c0Var2 != null && (num = c0Var2.t) != null) {
            dimensionPixelSize2 = num.intValue();
        }
        layoutParams2.height = dimensionPixelSize2;
        imageCard.setLayoutParams(layoutParams2);
        com.payu.crashlogger.e.M(getImageCard(), str, dVar);
        if (function0 != null) {
            getImageCard().setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(27, (Object) this, (Function0) function0));
        } else {
            androidx.work.impl.utils.a.i(getImageCard());
        }
        getImageCard().setShouldGrayscale(Intrinsics.e(bool, Boolean.TRUE));
        setTag(model.f81019d);
        s0 s0Var = this.f80983a;
        DlsTextView dlsTextView = s0Var.f80694m;
        ViewStub viewStub = s0Var.f80688g;
        ViewStub viewStub2 = s0Var.n;
        ViewStub viewStub3 = s0Var.f80690i;
        e.i(dlsTextView, qVar.f81113a, qVar.f81114c, model.C, model.D);
        c0 c0Var3 = this.f80986e;
        if (c0Var3 == null) {
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            q qVar2 = c0Var3.f81017a;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            e0 e0Var = c0Var3.o;
            String str2 = e0Var != null ? e0Var.b : null;
            boolean z = str2 == null || StringsKt.T(str2);
            z zVar = qVar2.f81121j;
            boolean z2 = (zVar != null ? zVar.f81174a : 0.0f) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (!z || z2) {
                viewStub3.setOnInflateListener(new in.swiggy.android.clusterwidget.e(14, this, c0Var3));
                q(qVar2);
                r(c0Var3);
                viewStub3.setVisibility(0);
            } else {
                in.swiggy.android.dls.databinding.h hVar = this.b;
                if (hVar != null && (constraintLayout = (ConstraintLayout) hVar.f44994c) != null) {
                    constraintLayout.setVisibility(8);
                }
            }
        }
        setRestaurantDetails(model);
        setPrice(qVar.b);
        setStruckThroughPrice(model.f81025j);
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar2 = model.f81022g;
        Integer num3 = model.f81021f;
        if (hVar2 instanceof a) {
            a aVar = (a) hVar2;
            in.swiggy.android.dls.addbutton.g gVar = new in.swiggy.android.dls.addbutton.g(new in.swiggy.android.dls.addbutton.s(in.swiggy.android.dls.addbutton.t.f43984c), aVar.f81007a, aVar.b, aVar.f81008c, "", num3 != null ? num3.intValue() : 0, null, ItemEmphasis.LOW, null, null, aVar.f81010e, null, null, null, null, null, null, 259904);
            in.swiggy.dls.componentkit.databinding.b bVar = s0Var.b;
            AddItemButtonV2ToingVariant addItemButtonV2ToingVariant = bVar.f80343c;
            addItemButtonV2ToingVariant.setVisibility(0);
            addItemButtonV2ToingVariant.setDataModel(gVar);
            in.swiggy.dls.componentkit.databinding.d0 d0Var = this.f80984c;
            if (d0Var != null) {
                d0Var.f80415c.setVisibility(8);
            }
            bVar.b.setVisibility(0);
        } else {
            if (!(hVar2 instanceof b)) {
                androidx.work.impl.model.p.j();
                return;
            }
            viewStub2.setOnInflateListener(new in.swiggy.android.clusterwidget.e(15, this, hVar2));
            s0Var.b.f80343c.setVisibility(8);
            b bVar2 = (b) hVar2;
            in.swiggy.dls.componentkit.databinding.d0 d0Var2 = this.f80984c;
            if (d0Var2 != null) {
                d0Var2.f80415c.setVisibility(0);
            }
            in.swiggy.dls.componentkit.databinding.d0 d0Var3 = this.f80984c;
            if (d0Var3 != null) {
                d0Var3.f80415c.setLabel(bVar2.f81014a);
            }
            viewStub2.setVisibility(0);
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
                if (viewStub.getParent() != null) {
                    viewStub.setVisibility(0);
                }
                FrameLayout frameLayoutS = s();
                frameLayoutS.setVisibility(0);
                frameLayoutS.setClipChildren(true);
                frameLayoutS.setClipToPadding(true);
                frameLayoutS.setOutlineProvider(ViewOutlineProvider.BOUNDS);
                frameLayoutS.setClipToOutline(true);
                this.f80989h = arrayList;
                this.f80990i = vVar.b;
                this.f80991j = 0;
                c0 c0Var4 = this.f80986e;
                if (c0Var4 == null || (i2 = c0Var4.N) < 0) {
                    i2 = 0;
                }
                this.f80993l = i2;
                this.f80994m = 0;
                View viewFindViewById2 = s().findViewById(in.swiggy.dls.componentkit.g.price_comparison_root);
                viewFindViewById2.getClass();
                ((LinearLayout) viewFindViewById2).setTranslationY(f2);
                n((u) arrayList.get(0), dVar);
                m();
                return;
            }
        }
        View viewFindViewById3 = findViewById(in.swiggy.dls.componentkit.g.price_comparison_viewport);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(8);
        }
        if (viewStub.getParent() != null) {
            viewStub.setVisibility(8);
        }
        this.f80989h = EmptyList.f87280a;
        this.f80990i = false;
        this.f80993l = 0;
        this.f80994m = 0;
    }

    public final void setPlayPriceComparisonStrip(boolean play) {
        if (this.f80992k == play) {
            return;
        }
        this.f80992k = play;
        m();
    }

    public final void setQuantity(int quantity) {
        this.f80983a.b.f80343c.B(quantity);
    }

    public final void t(y yVar) {
        c0 c0Var;
        q qVar;
        if (yVar != null) {
            c0 c0Var2 = this.f80986e;
            c0 c0VarA = null;
            q qVarA = (c0Var2 == null || (qVar = c0Var2.f81017a) == null) ? null : q.a(qVar, yVar.b);
            if (qVarA != null && (c0Var = this.f80986e) != null) {
                c0VarA = c0.a(c0Var, qVarA, String.valueOf(yVar.f81173a));
            }
            this.f80986e = c0VarA;
            if (c0VarA != null) {
                setPrice(c0VarA.f81017a.b);
                setStruckThroughPrice(c0VarA.f81025j);
            }
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c0 m377getDataModel() {
        return this.f80986e;
    }
}
