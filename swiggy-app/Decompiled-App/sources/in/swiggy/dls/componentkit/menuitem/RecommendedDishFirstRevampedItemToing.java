package in.swiggy.dls.componentkit.menuitem;

import android.animation.AnimatorInflater;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.ui.m0;
import com.google.android.material.textview.MaterialTextView;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.q0;
import in.swiggy.dls.toing.componentkit.addButton.AddItemButtonV2ToingVariant;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u001f\u0010\u0017\u001a\u00020\r2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'R\u001b\u0010,\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/RecommendedDishFirstRevampedItemToing;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/menuitem/c0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/c0;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/c0;)V", "", "quantity", "setQuantity", "(I)V", "setRestaurantDetails", "Lkotlin/Function0;", "onImageClickListener", "setItemClickListener", "(Lkotlin/jvm/functions/Function0;)V", "Lin/swiggy/dls/componentkit/menuitem/t;", "tag", "setTag", "(Lin/swiggy/dls/componentkit/menuitem/t;)V", "Landroid/text/Spanned;", "price", "setPrice", "(Landroid/text/Spanned;)V", "", "setStruckThroughPrice", "(Ljava/lang/String;)V", "Lin/swiggy/android/dls/a;", "componentAccessibilityInfo", "setAccessibilityInfo", "(Lin/swiggy/android/dls/a;)V", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lkotlin/Lazy;", "getRxNamePrefix", "()Ljava/lang/String;", "rxNamePrefix", "Lin/swiggy/android/dls/imagecard/ImageCard;", "getImageCard", "()Lin/swiggy/android/dls/imagecard/ImageCard;", "imageCard", "Landroid/widget/ImageView;", "getTagIcon", "()Landroid/widget/ImageView;", "tagIcon", "Lin/swiggy/android/dls/textview/DlsTextView;", "getPriceText", "()Lin/swiggy/android/dls/textview/DlsTextView;", "priceText", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RecommendedDishFirstRevampedItemToing extends ConstraintLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f80965g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f80966a;
    public in.swiggy.android.dls.databinding.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.dls.componentkit.databinding.d0 f80967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final Lazy rxNamePrefix;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c0 f80969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Haptic f80970f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendedDishFirstRevampedItemToing(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, RecommendedDishFirstRevampedItemToing$binding$1.b);
        aVarO.getClass();
        q0 q0Var = (q0) aVarO;
        this.f80966a = q0Var;
        this.rxNamePrefix = LazyKt.lazy(new a0(this, 1));
        Haptic haptic = Haptic.Weak;
        this.f80970f = haptic;
        setClipChildren(false);
        setClipToPadding(false);
        this.f80970f = kotlin.jvm.internal.m.v(context, attributeSet, haptic);
        q0Var.f80637a.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, in.swiggy.android.dls.e.scale_down_on_press));
    }

    private final ImageCard getImageCard() {
        return this.f80966a.f80639d;
    }

    private final DlsTextView getPriceText() {
        return this.f80966a.f80642g;
    }

    private final String getRxNamePrefix() {
        return (String) this.rxNamePrefix.getF87262a();
    }

    private final ImageView getTagIcon() {
        return this.f80966a.f80646k;
    }

    public static void l(RecommendedDishFirstRevampedItemToing recommendedDishFirstRevampedItemToing, Function0 function0) {
        in.swiggy.android.widget.grid.meals.view.di.a.C(recommendedDishFirstRevampedItemToing.getImageCard(), recommendedDishFirstRevampedItemToing.f80970f);
        function0.invoke();
    }

    private final void setAccessibilityInfo(in.swiggy.android.dls.a componentAccessibilityInfo) {
        setContentDescription(componentAccessibilityInfo.f43904a);
    }

    private final void setItemClickListener(Function0<Unit> onImageClickListener) {
        if (onImageClickListener != null) {
            this.f80966a.f80637a.setOnClickListener(new f(7, onImageClickListener));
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
        q0 q0Var = this.f80966a;
        if (str == null || StringsKt.T(str)) {
            q0Var.f80644i.setVisibility(8);
            return;
        }
        DlsTextView dlsTextView = q0Var.f80644i;
        dlsTextView.setText(getRxNamePrefix() + " " + str);
        dlsTextView.setVisibility(str.length() > 0 ? 0 : 8);
        dlsTextView.setOnClickListener(new m0(4, dlsTextView, this, model));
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
        q0 q0Var = this.f80966a;
        if (price == null || StringsKt.T(price)) {
            q0Var.f80645j.setVisibility(4);
            q0Var.f80638c.setVisibility(8);
            q0Var.f80641f.setVisibility(8);
            q0Var.f80640e.setVisibility(8);
            getPriceText().setVisibility(0);
            return;
        }
        DlsStrikethroughTextView dlsStrikethroughTextView = q0Var.f80645j;
        AppCompatTextView appCompatTextView = q0Var.f80640e;
        AppCompatTextView appCompatTextView2 = q0Var.f80641f;
        MaterialTextView materialTextView = q0Var.f80638c;
        dlsStrikethroughTextView.setVisibility(0);
        DlsStrikethroughTextView dlsStrikethroughTextView2 = q0Var.f80645j;
        c0 c0Var = this.f80969e;
        Spanned spanned = null;
        dlsStrikethroughTextView2.setText(c0Var != null ? c0Var.f81025j : null);
        c0 c0Var2 = this.f80969e;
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
        c0 c0Var3 = this.f80969e;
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
        c0 c0Var4 = this.f80969e;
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

    public final void m(q qVar) {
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

    public final void n(c0 c0Var) {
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

    public final void o(y yVar) {
        c0 c0Var;
        q qVar;
        if (yVar != null) {
            c0 c0Var2 = this.f80969e;
            c0 c0VarA = null;
            q qVarA = (c0Var2 == null || (qVar = c0Var2.f81017a) == null) ? null : q.a(qVar, yVar.b);
            if (qVarA != null && (c0Var = this.f80969e) != null) {
                c0VarA = c0.a(c0Var, qVarA, String.valueOf(yVar.f81173a));
            }
            this.f80969e = c0VarA;
            if (c0VarA != null) {
                setPrice(c0VarA.f81017a.b);
                setStruckThroughPrice(c0VarA.f81025j);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        in.swiggy.android.dls.a aVar;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        c0 c0Var = this.f80969e;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = new AccessibilityNodeInfo.AccessibilityAction(16, (c0Var == null || (aVar = c0Var.f81023h) == null) ? null : aVar.b);
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.addAction(accessibilityAction);
        }
    }

    public void setDataModel(@NotNull c0 model) {
        ConstraintLayout constraintLayout;
        Integer num;
        Integer num2;
        model.getClass();
        this.f80969e = model;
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
        c0 c0Var = this.f80969e;
        if ((c0Var != null ? c0Var.s : null) != null && c0Var != null && (num2 = c0Var.s) != null) {
            dimensionPixelSize = num2.intValue();
        }
        layoutParams2.width = dimensionPixelSize;
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_small_image_card_height);
        c0 c0Var2 = this.f80969e;
        if ((c0Var2 != null ? c0Var2.t : null) != null && c0Var2 != null && (num = c0Var2.t) != null) {
            dimensionPixelSize2 = num.intValue();
        }
        layoutParams2.height = dimensionPixelSize2;
        imageCard.setLayoutParams(layoutParams2);
        com.payu.crashlogger.e.M(getImageCard(), str, dVar);
        if (function0 != null) {
            getImageCard().setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(25, (Object) this, (Function0) function0));
        } else {
            androidx.work.impl.utils.a.i(getImageCard());
        }
        getImageCard().setShouldGrayscale(Intrinsics.e(bool, Boolean.TRUE));
        setTag(model.f81019d);
        q0 q0Var = this.f80966a;
        DlsTextView dlsTextView = q0Var.f80647l;
        ViewStub viewStub = q0Var.f80648m;
        ViewStub viewStub2 = q0Var.f80643h;
        e.i(dlsTextView, qVar.f81113a, qVar.f81114c, model.C, model.D);
        c0 c0Var3 = this.f80969e;
        if (c0Var3 != null) {
            q qVar2 = c0Var3.f81017a;
            e0 e0Var = c0Var3.o;
            String str2 = e0Var != null ? e0Var.b : null;
            boolean z = str2 == null || StringsKt.T(str2);
            z zVar = qVar2.f81121j;
            boolean z2 = (zVar != null ? zVar.f81174a : 0.0f) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (!z || z2) {
                viewStub2.setOnInflateListener(new in.swiggy.android.clusterwidget.e(12, this, c0Var3));
                m(qVar2);
                n(c0Var3);
                viewStub2.setVisibility(0);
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
            in.swiggy.dls.componentkit.databinding.b bVar = q0Var.b;
            AddItemButtonV2ToingVariant addItemButtonV2ToingVariant = bVar.f80343c;
            addItemButtonV2ToingVariant.setVisibility(0);
            addItemButtonV2ToingVariant.setDataModel(gVar);
            in.swiggy.dls.componentkit.databinding.d0 d0Var = this.f80967c;
            if (d0Var != null) {
                d0Var.f80415c.setVisibility(8);
            }
            bVar.b.setVisibility(0);
        } else {
            if (!(hVar2 instanceof b)) {
                androidx.work.impl.model.p.j();
                return;
            }
            viewStub.setOnInflateListener(new in.swiggy.android.clusterwidget.e(11, this, hVar2));
            q0Var.b.f80343c.setVisibility(8);
            b bVar2 = (b) hVar2;
            in.swiggy.dls.componentkit.databinding.d0 d0Var2 = this.f80967c;
            if (d0Var2 != null) {
                d0Var2.f80415c.setVisibility(0);
            }
            in.swiggy.dls.componentkit.databinding.d0 d0Var3 = this.f80967c;
            if (d0Var3 != null) {
                d0Var3.f80415c.setLabel(bVar2.f81014a);
            }
            viewStub.setVisibility(0);
        }
        setAccessibilityInfo(model.f81023h);
        setItemClickListener(function0);
    }

    public final void setQuantity(int quantity) {
        this.f80966a.b.f80343c.B(quantity);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c0 m375getDataModel() {
        return this.f80969e;
    }
}
