package in.swiggy.dls.componentkit.combinedinventory.paymodal.ui;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.n;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.play.core.splitinstall.o;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commons.utils.z;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.imshoppinglist.databinding.f;
import in.swiggy.android.menupage.fragment.g;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.u;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d;
import in.swiggy.dls.componentkit.databinding.t1;
import in.swiggy.dls.componentkit.databinding.u1;
import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.m;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001aR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lin/swiggy/dls/componentkit/combinedinventory/paymodal/ui/PayModalOfferWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/combinedinventory/paymodal/datamodels/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getXOffsetForTooltip", "()I", "getYOffsetForTooltip", "Lin/swiggy/dls/common_component_kit/model/u;", "tooltip", "", "setupToolTip", "(Lin/swiggy/dls/common_component_kit/model/u;)V", "Landroid/animation/ObjectAnimator;", "getRecyclerAnimator", "()Landroid/animation/ObjectAnimator;", "getDataModel", "()Lin/swiggy/dls/componentkit/combinedinventory/paymodal/datamodels/b;", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/combinedinventory/paymodal/datamodels/b;)V", "value", "a", "Lin/swiggy/dls/componentkit/combinedinventory/paymodal/datamodels/b;", "setModel", "Lin/swiggy/dls/componentkit/databinding/u1;", "c", "Lkotlin/Lazy;", "getTooltipBinding", "()Lin/swiggy/dls/componentkit/databinding/u1;", "tooltipBinding", "Landroid/widget/PopupWindow;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getTooltipPopup", "()Landroid/widget/PopupWindow;", "tooltipPopup", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PayModalOfferWidget extends ConstraintLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f80285e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.b model;
    public final t1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final Lazy tooltipBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final Lazy tooltipPopup;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayModalOfferWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = (t1) h.d(LayoutInflater.from(context), i.dls_ck_pay_modal_offer_widget, this, true, null);
        this.tooltipBinding = LazyKt.lazy(new z(context, 27));
        this.tooltipPopup = LazyKt.lazy(new in.swiggy.android.widget_item_textbanner.c(this, 7));
    }

    private final ObjectAnimator getRecyclerAnimator() {
        t1 t1Var = this.b;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(t1Var.A, (Property<MaterialCardView, Float>) View.TRANSLATION_X, t1Var.A.getResources().getDisplayMetrics().widthPixels, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        objectAnimatorOfFloat.getClass();
        objectAnimatorOfFloat.addListener(new n(this, 24));
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.setInterpolator(new c());
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u1 getTooltipBinding() {
        Object f87262a = this.tooltipBinding.getF87262a();
        f87262a.getClass();
        return (u1) f87262a;
    }

    private final PopupWindow getTooltipPopup() {
        return (PopupWindow) this.tooltipPopup.getF87262a();
    }

    private final int getXOffsetForTooltip() {
        return 0;
    }

    private final int getYOffsetForTooltip() {
        return -((getTooltipBinding().f10142e.getMeasuredHeight() + this.b.z.getHeight()) - ((int) g.j(4.0f, getContext())));
    }

    public static PopupWindow l(PayModalOfferWidget payModalOfferWidget) {
        PopupWindow popupWindow = new PopupWindow(payModalOfferWidget.getTooltipBinding().f10142e, -2, -2);
        popupWindow.setFocusable(true);
        popupWindow.setAnimationStyle(m.DlsCkFadeInFadeOutAnimation);
        return popupWindow;
    }

    public static void m(PayModalOfferWidget payModalOfferWidget) {
        ObjectAnimator recyclerAnimator = payModalOfferWidget.getRecyclerAnimator();
        if (recyclerAnimator != null) {
            recyclerAnimator.start();
        }
    }

    public static void n(PayModalOfferWidget payModalOfferWidget, int i2) {
        AppCompatImageView appCompatImageView = payModalOfferWidget.getTooltipBinding().x;
        appCompatImageView.getClass();
        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            return;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = 8388611;
        layoutParams2.setMarginEnd(0);
        layoutParams2.setMarginStart(i2);
        appCompatImageView.setLayoutParams(layoutParams2);
    }

    public static Unit o(PayModalOfferWidget payModalOfferWidget, d dVar) {
        dVar.getClass();
        u uVar = dVar.f80274e;
        t1 t1Var = payModalOfferWidget.b;
        t1Var.y.f();
        t1Var.y.setVisibility(8);
        payModalOfferWidget.setupToolTip(uVar);
        dVar.f80277h.invoke(uVar);
        return Unit.f87273a;
    }

    public static void p(PayModalOfferWidget payModalOfferWidget) {
        payModalOfferWidget.getTooltipPopup().dismiss();
    }

    public static void q(PayModalOfferWidget payModalOfferWidget, u uVar) {
        Number numberValueOf;
        t1 t1Var = payModalOfferWidget.b;
        Integer num = uVar.f79717f;
        if (payModalOfferWidget.getVisibility() == 0) {
            int iK = (int) g.k(payModalOfferWidget.getContext(), 20);
            payModalOfferWidget.getTooltipBinding().w.setDataModel(new in.swiggy.android.dls.cardcontainer.a(l.b, new in.swiggy.android.dls.cardcontainer.d(e.dls_ck_dimen_16dp), in.swiggy.android.dls.cardcontainer.h.f44054a, uVar.f79714c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
            boolean z = false;
            if ((num != null ? num.intValue() : 0) <= 0) {
                numberValueOf = 4000L;
            } else {
                numberValueOf = num != null ? Integer.valueOf(num.intValue() * 1000) : null;
            }
            int dimensionPixelSize = t1Var.f10142e.getResources().getDimensionPixelSize(e.dls_ck_dimen_16dp);
            in.swiggy.android.dls.imageloading.e eVar = uVar.f79718g;
            if (eVar != null) {
                String str = eVar.f45173a;
                if (!(str.length() == 0)) {
                    String strB = eVar.b.b(-1, dimensionPixelSize, str);
                    in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
                    ImageView imageView = payModalOfferWidget.getTooltipBinding().y;
                    imageView.getClass();
                    gVar.a(strB, imageView, new f(payModalOfferWidget, 21));
                }
            } else {
                payModalOfferWidget.getTooltipBinding().y.setVisibility(8);
            }
            payModalOfferWidget.getTooltipBinding().z.setText(uVar.f79713a);
            payModalOfferWidget.getTooltipBinding().z.setTextStyleV2(uVar.f79715d);
            payModalOfferWidget.getTooltipBinding().f10142e.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            try {
                Context context = payModalOfferWidget.getContext();
                context.getClass();
                Activity activityFindActivity = DoCkViewUtilsKt.findActivity(context);
                if (activityFindActivity != null && !activityFindActivity.isFinishing()) {
                    z = true;
                }
                if (z && !activityFindActivity.isDestroyed()) {
                    PopupWindow tooltipPopup = payModalOfferWidget.getTooltipPopup();
                    RecyclerView recyclerView = t1Var.z;
                    recyclerView.getClass();
                    o.N(tooltipPopup, recyclerView, payModalOfferWidget.getXOffsetForTooltip(), payModalOfferWidget.getYOffsetForTooltip());
                    payModalOfferWidget.getTooltipBinding().f10142e.post(new androidx.camera.camera2.internal.m(payModalOfferWidget, iK, 11));
                }
            } catch (Exception e2) {
                FirebaseCrashlytics.getInstance().recordException(e2);
            }
            payModalOfferWidget.postDelayed(new b(payModalOfferWidget, 1), numberValueOf != null ? numberValueOf.longValue() : 4000L);
        }
    }

    private final void setModel(in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.b bVar) {
        this.model = bVar;
        if (bVar != null) {
            t1 t1Var = this.b;
            MaterialCardView materialCardView = t1Var.A;
            DlsTextView dlsTextView = t1Var.x;
            materialCardView.setElevation(getResources().getDimensionPixelSize(e.dls_ck_dimen_0dp));
            if (Build.VERSION.SDK_INT >= 28) {
                materialCardView.setOutlineSpotShadowColor(getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_transparent));
                materialCardView.setOutlineAmbientShadowColor(getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_transparent));
            }
            RecyclerView recyclerView = t1Var.z;
            recyclerView.setLayoutManager(new PayModalOfferWidget$updateUI$1$1(recyclerView.getContext(), 0, false));
            t1Var.A.post(new a(0, recyclerView, bVar, this));
            recyclerView.h(new in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.f(a0.j(recyclerView.getContext().getDrawable(in.swiggy.dls.componentkit.f.dls_ck_vertical_line), recyclerView.getContext().getDrawable(in.swiggy.dls.componentkit.f.dls_ck_ic_plus))));
            DoTextInfoV2 doTextInfoV2 = bVar.b;
            dlsTextView.setText(doTextInfoV2.f79601a);
            TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
            if (textStyleV2 != null) {
                dlsTextView.setTextStyleV2(textStyleV2);
            }
            dlsTextView.setTextColor(doTextInfoV2.b);
            if (bVar.f80266a.isEmpty()) {
                ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
                layoutParams.getClass();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = 0;
                dlsTextView.setLayoutParams(marginLayoutParams);
                t1Var.w.setVisibility(8);
            }
            new Handler(Looper.getMainLooper()).postDelayed(new b(this, 0), 200L);
        }
    }

    private final void setupToolTip(u tooltip) {
        String str = tooltip.f79713a;
        if (str == null || str.length() == 0) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new in.swiggy.android.splashrevamped.helper.e(20, this, tooltip), 100L);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.b m361getDataModel() {
        return this.model;
    }

    public void setDataModel(in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.b model) {
        setModel(model);
    }
}
