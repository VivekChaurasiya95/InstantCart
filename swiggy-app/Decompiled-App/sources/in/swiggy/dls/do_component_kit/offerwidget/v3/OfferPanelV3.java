package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.camera2.internal.m;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.q;
import androidx.viewpager2.widget.ViewPager2;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonsui.bindingadapters.g0;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.u;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.do_component_kit.databinding.x0;
import in.swiggy.dls.do_component_kit.nudgecallout.ui.NudgeCallOutView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001aR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v3/OfferPanelV3;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/e;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/e;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/e;)V", "", "getXOffsetForTooltip", "()I", "getYOffsetForTooltip", "", "getVisibleHeightPercentage", "()D", "Lin/swiggy/dls/do_component_kit/offerwidget/model/g;", "segment", "setSegment", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/g;)V", "setupPager", "setupAddonOffers", "setupTabs", "Lin/swiggy/dls/do_component_kit/databinding/d;", "c", "Lkotlin/Lazy;", "getTooltipBinding", "()Lin/swiggy/dls/do_component_kit/databinding/d;", "tooltipBinding", "Landroid/widget/PopupWindow;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getTooltipPopup", "()Landroid/widget/PopupWindow;", "tooltipPopup", "Lin/swiggy/dls/do_component_kit/offerwidget/v3/i;", "getAddonContentViewIds", "()Lin/swiggy/dls/do_component_kit/offerwidget/v3/i;", "addonContentViewIds", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferPanelV3 extends LinearLayout {
    public static final /* synthetic */ int n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.offerwidget.model.e f83154a;
    public final x0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final Lazy tooltipBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final Lazy tooltipPopup;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g0 f83157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.viewpager2.widget.j f83158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.utils.g f83159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ViewPager2 f83160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArcCardView f83161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsTextView f83162j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final OfferTabLayoutV3 f83163k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ViewPager2 f83164l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArcCardView f83165m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferPanelV3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        x0 x0Var = (x0) androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.dls.do_component_kit.g.dls_ck_layout_offer_panel_v3, this, true, null);
        this.b = x0Var;
        this.tooltipBinding = LazyKt.lazy(new g(context, 0));
        this.tooltipPopup = LazyKt.lazy(new f(this, 1));
        ViewPager2 viewPager2 = x0Var.K;
        viewPager2.getClass();
        this.f83160h = viewPager2;
        ArcCardView arcCardView = x0Var.J;
        arcCardView.getClass();
        this.f83161i = arcCardView;
        DlsTextView dlsTextView = x0Var.F;
        dlsTextView.getClass();
        this.f83162j = dlsTextView;
        OfferTabLayoutV3 offerTabLayoutV3 = x0Var.I;
        offerTabLayoutV3.getClass();
        this.f83163k = offerTabLayoutV3;
        ViewPager2 viewPager3 = x0Var.A;
        viewPager3.getClass();
        this.f83164l = viewPager3;
        ArcCardView arcCardView2 = x0Var.z;
        arcCardView2.getClass();
        this.f83165m = arcCardView2;
        setClipChildren(false);
        viewPager2.setUserInputEnabled(false);
    }

    public static PopupWindow a(OfferPanelV3 offerPanelV3) {
        PopupWindow popupWindow = new PopupWindow(offerPanelV3.getTooltipBinding().f10142e, -2, -2);
        popupWindow.setFocusable(true);
        popupWindow.setAnimationStyle(in.swiggy.dls.do_component_kit.k.DlsCkFadeInFadeOutAnimation);
        return popupWindow;
    }

    public static void b(OfferPanelV3 offerPanelV3) {
        offerPanelV3.getTooltipPopup().dismiss();
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar = offerPanelV3.f83154a;
        if (eVar != null) {
            eVar.f82978g.invoke();
        }
    }

    public static void c(OfferPanelV3 offerPanelV3, u uVar) {
        Number numberValueOf;
        if (uVar != null) {
            Integer num = uVar.f79717f;
            if (offerPanelV3.getVisibility() == 0) {
                in.swiggy.dls.do_component_kit.offerwidget.model.e eVar = offerPanelV3.f83154a;
                if (eVar != null) {
                    eVar.f82980i = true;
                }
                offerPanelV3.getTooltipBinding().w.setDataModel(new in.swiggy.android.dls.cardcontainer.a(l.b, new in.swiggy.android.dls.cardcontainer.d(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp), in.swiggy.android.dls.cardcontainer.h.f44054a, uVar.f79714c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
                AppCompatImageView appCompatImageView = offerPanelV3.getTooltipBinding().x;
                Context context = offerPanelV3.getContext();
                context.getClass();
                appCompatImageView.setImageTintList(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context, uVar.f79714c.getColorAttr())));
                boolean z = false;
                if ((num != null ? num.intValue() : 0) <= 0) {
                    numberValueOf = 4000L;
                } else {
                    numberValueOf = num != null ? Integer.valueOf(num.intValue() * 1000) : null;
                }
                Number number = numberValueOf;
                int dimensionPixelSize = offerPanelV3.b.f10142e.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp);
                in.swiggy.android.dls.imageloading.e eVar2 = uVar.f79718g;
                if (eVar2 != null) {
                    String str = eVar2.f45173a;
                    if (!(str.length() == 0)) {
                        String strB = eVar2.b.b(-1, dimensionPixelSize, str);
                        in.swiggy.android.dls.imageloading.g gVar = eVar2.f45174c;
                        ImageView imageView = offerPanelV3.getTooltipBinding().y;
                        imageView.getClass();
                        gVar.a(strB, imageView, new in.swiggy.android.imshoppinglist.databinding.f(offerPanelV3, 27));
                    }
                } else {
                    ImageView imageView2 = offerPanelV3.getTooltipBinding().y;
                    imageView2.getClass();
                    in.swiggy.android.nux.fragments.b.P(imageView2, false);
                }
                offerPanelV3.getTooltipBinding().z.setText(uVar.f79713a);
                offerPanelV3.getTooltipBinding().z.setTextStyleV2(uVar.f79715d);
                offerPanelV3.getTooltipBinding().f10142e.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                try {
                    Context context2 = offerPanelV3.getContext();
                    context2.getClass();
                    Activity activityD = in.swiggy.android.nux.fragments.b.D(context2);
                    if (activityD != null && !activityD.isFinishing()) {
                        z = true;
                    }
                    if (z && !activityD.isDestroyed()) {
                        in.swiggy.android.nux.fragments.b.e0(offerPanelV3.getTooltipPopup(), offerPanelV3.f83161i, offerPanelV3.getXOffsetForTooltip(), offerPanelV3.getYOffsetForTooltip());
                    }
                } catch (Exception e2) {
                    FirebaseCrashlytics.getInstance().recordException(e2);
                }
                offerPanelV3.postDelayed(new a(1, offerPanelV3), number != null ? number.longValue() : 4000L);
            }
        }
    }

    public static void d(in.swiggy.dls.do_component_kit.offerwidget.model.e eVar, OfferPanelV3 offerPanelV3, in.swiggy.dls.do_component_kit.offerwidget.model.g gVar) {
        if (eVar.f82980i) {
            return;
        }
        double visibleHeightPercentage = offerPanelV3.getVisibleHeightPercentage();
        if (visibleHeightPercentage <= 60.0d || gVar == null) {
            return;
        }
        offerPanelV3.k(gVar, kotlin.math.c.a(visibleHeightPercentage));
    }

    private final i getAddonContentViewIds() {
        x0 x0Var = this.b;
        return new i(x0Var.C.getId(), x0Var.B.getId(), x0Var.y.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final in.swiggy.dls.do_component_kit.databinding.d getTooltipBinding() {
        Object f87262a = this.tooltipBinding.getF87262a();
        f87262a.getClass();
        return (in.swiggy.dls.do_component_kit.databinding.d) f87262a;
    }

    private final PopupWindow getTooltipPopup() {
        return (PopupWindow) this.tooltipPopup.getF87262a();
    }

    private final double getVisibleHeightPercentage() {
        Rect rect = new Rect();
        return getLocalVisibleRect(rect) ? (((double) rect.height()) / ((double) getMeasuredHeight())) * 100.0d : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    private final int getXOffsetForTooltip() {
        return getResources().getDisplayMetrics().widthPixels - ((int) androidx.compose.ui.contentcapture.b.c(240.0f, getContext()));
    }

    private final int getYOffsetForTooltip() {
        return -((getTooltipBinding().f10142e.getMeasuredHeight() + this.f83161i.getHeight()) - ((int) androidx.compose.ui.contentcapture.b.c(4.0f, getContext())));
    }

    private final void setSegment(in.swiggy.dls.do_component_kit.offerwidget.model.g segment) {
        this.f83162j.setText(segment.b);
        setupPager(segment);
        setupTabs(segment);
        segment.f82992j.invoke(segment.f82984a);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0197  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    private final void setupAddonOffers(in.swiggy.dls.do_component_kit.offerwidget.model.g segment) {
        in.swiggy.dls.do_component_kit.offerwidget.model.g gVar;
        in.swiggy.dls.do_component_kit.view.recyclerview.a aVar;
        in.swiggy.dls.do_component_kit.view.recyclerview.a aVar2;
        androidx.viewpager2.widget.j jVar = this.f83158f;
        g0 g0Var = this.f83157e;
        ViewPager2 viewPager2 = this.f83164l;
        viewPager2.getClass();
        if (jVar != null) {
            viewPager2.k(jVar);
        }
        if (g0Var != null) {
            viewPager2.k(g0Var);
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar2 = segment.f82990h;
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar3 = segment.f82991i;
        boolean z = jVar2 != null && (jVar2.f83011e.isEmpty() ^ true);
        boolean z2 = jVar3 != null && (jVar3.f83011e.isEmpty() ^ true);
        x0 x0Var = this.b;
        ArcCardView arcCardView = x0Var.z;
        DotIndicator dotIndicator = x0Var.D;
        ViewPager2 viewPager3 = x0Var.A;
        ConstraintLayout constraintLayout = x0Var.y;
        DineCashOfferItem dineCashOfferItem = x0Var.C;
        ConstraintLayout constraintLayout2 = x0Var.x;
        arcCardView.getClass();
        arcCardView.setVisibility((z2 || z) ? 0 : 8);
        int i2 = 3;
        if (z2 && z) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_8dp);
            constraintLayout2.getClass();
            constraintLayout2.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            constraintLayout2.getClass();
            in.swiggy.android.notificationkit.processors.b.i(constraintLayout2, getAddonContentViewIds());
            f();
            constraintLayout.getClass();
            int id = viewPager3.getId();
            q qVar = new q();
            qVar.g(constraintLayout);
            qVar.h(id, 3, 0, 3);
            qVar.e(id, 4);
            qVar.b(constraintLayout);
            dineCashOfferItem.l(false);
            dotIndicator.getClass();
            Resources resources = getResources();
            resources.getClass();
            j jVarL = in.swiggy.android.notificationkit.processors.b.l(this.f83164l, jVar2, segment, false, dotIndicator, constraintLayout, resources);
            androidx.viewpager2.widget.j jVar4 = jVarL.f83186a;
            this.f83158f = jVar4;
            this.f83157e = jVarL.b;
            if (jVar4 != null) {
                viewPager2.f(jVar4);
            }
            g0 g0Var2 = this.f83157e;
            if (g0Var2 != null) {
                viewPager2.f(g0Var2);
            }
            in.swiggy.dls.do_component_kit.utils.g gVar2 = this.f83159g;
            Context context = getContext();
            context.getClass();
            if (gVar2 != null) {
                gVar2.a();
            }
            if (!in.swiggy.android.widget.instamart.grid.di.a.p(context) && (aVar2 = jVar2.f83013g) != null) {
                this.f83159g = new in.swiggy.dls.do_component_kit.utils.g(viewPager2, aVar2, true);
            }
        } else {
            if (!z2) {
                if (z) {
                    constraintLayout2.getClass();
                    constraintLayout2.setPadding(0, 0, 0, 0);
                    constraintLayout2.getClass();
                    in.swiggy.android.notificationkit.processors.b.h(constraintLayout2, getAddonContentViewIds());
                    f();
                    constraintLayout.getClass();
                    int id2 = viewPager3.getId();
                    q qVar2 = new q();
                    qVar2.g(constraintLayout);
                    qVar2.h(id2, 3, 0, 3);
                    qVar2.h(id2, 4, 0, 4);
                    qVar2.b(constraintLayout);
                    dotIndicator.getClass();
                    Resources resources2 = getResources();
                    resources2.getClass();
                    gVar = segment;
                    j jVarL2 = in.swiggy.android.notificationkit.processors.b.l(this.f83164l, jVar2, gVar, true, dotIndicator, constraintLayout, resources2);
                    androidx.viewpager2.widget.j jVar5 = jVarL2.f83186a;
                    this.f83158f = jVar5;
                    this.f83157e = jVarL2.b;
                    if (jVar5 != null) {
                        viewPager2.f(jVar5);
                    }
                    g0 g0Var3 = this.f83157e;
                    if (g0Var3 != null) {
                        viewPager2.f(g0Var3);
                    }
                    in.swiggy.dls.do_component_kit.utils.g gVar3 = this.f83159g;
                    Context context2 = getContext();
                    context2.getClass();
                    if (gVar3 != null) {
                        gVar3.a();
                    }
                    if (!in.swiggy.android.widget.instamart.grid.di.a.p(context2) && (aVar = jVar2.f83013g) != null) {
                        this.f83159g = new in.swiggy.dls.do_component_kit.utils.g(viewPager2, aVar, true);
                    }
                }
                if (z2) {
                    dineCashOfferItem.getClass();
                    jVar3.getClass();
                    dineCashOfferItem.post(new in.swiggy.dls.componentkit.combinedinventory.paymodal.ui.a(i2, dineCashOfferItem, jVar3, gVar));
                }
            }
            constraintLayout2.getClass();
            constraintLayout2.setPadding(0, 0, 0, 0);
            constraintLayout2.getClass();
            i addonContentViewIds = getAddonContentViewIds();
            addonContentViewIds.getClass();
            q qVar3 = new q();
            qVar3.g(constraintLayout2);
            int i3 = addonContentViewIds.f83184a;
            qVar3.x(i3, 0);
            qVar3.x(addonContentViewIds.b, 8);
            qVar3.x(addonContentViewIds.f83185c, 8);
            qVar3.h(i3, 6, 0, 6);
            qVar3.h(i3, 7, 0, 7);
            qVar3.b(constraintLayout2);
            f();
            dineCashOfferItem.l(true);
        }
        gVar = segment;
        if (z2) {
            dineCashOfferItem.getClass();
            jVar3.getClass();
            dineCashOfferItem.post(new in.swiggy.dls.componentkit.combinedinventory.paymodal.ui.a(i2, dineCashOfferItem, jVar3, gVar));
        }
    }

    private final void setupPager(in.swiggy.dls.do_component_kit.offerwidget.model.g segment) {
        j(segment);
        setupAddonOffers(segment);
    }

    private final void setupTabs(in.swiggy.dls.do_component_kit.offerwidget.model.g segment) {
        List list = segment.f82986d;
        CornerRadius cornerRadius = segment.f82989g;
        List<in.swiggy.dls.do_component_kit.offerwidget.model.j> list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        for (in.swiggy.dls.do_component_kit.offerwidget.model.j jVar : list2) {
            arrayList.add(new in.swiggy.dls.do_component_kit.offerwidget.model.h(jVar.b, jVar.f83009c, (in.swiggy.dls.do_component_kit.offerwidget.model.k) null, (in.swiggy.android.dls.imageloading.e) null, (in.swiggy.android.dls.imageloading.e) null, (in.swiggy.android.dls.imageloading.e) null, 124));
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.k kVar = segment.f82987e;
        Float f2 = cornerRadius.f79598a;
        Float fValueOf = f2 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f2.floatValue(), getContext())) : null;
        Float f3 = cornerRadius.b;
        Float fValueOf2 = f3 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f3.floatValue(), getContext())) : null;
        Float f4 = cornerRadius.f79599c;
        Float fValueOf3 = f4 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f4.floatValue(), getContext())) : null;
        Float f5 = cornerRadius.f79600d;
        CornerRadius cornerRadius2 = new CornerRadius(fValueOf, fValueOf2, fValueOf3, f5 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f5.floatValue(), getContext())) : null);
        TextColor textColor = TextColor.COLOR_BACKGROUND_SECONDARY;
        q0 q0Var = new q0(14, this, segment);
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar = this.f83154a;
        this.f83163k.setDataModel(new in.swiggy.dls.do_component_kit.offerwidget.model.i(arrayList, kVar, cornerRadius2, textColor, q0Var, eVar != null ? eVar.f82979h : null, false, null, 192));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    /* JADX WARN: Code duplicated, block: B:12:0x0044  */
    /* JADX WARN: Code duplicated, block: B:8:0x002e  */
    public final void f() {
        ArcCardView arcCardView;
        int i2;
        DineCashOfferItem dineCashOfferItem;
        int id;
        x0 x0Var = this.b;
        ConstraintLayout constraintLayout = x0Var.x;
        constraintLayout.getClass();
        q qVar = new q();
        qVar.g(constraintLayout);
        ArcCardView arcCardView2 = x0Var.z;
        arcCardView2.getClass();
        if (arcCardView2.getVisibility() == 0) {
            ConstraintLayout constraintLayout2 = x0Var.y;
            constraintLayout2.getClass();
            if (constraintLayout2.getVisibility() == 0) {
                id = x0Var.y.getId();
            } else {
                arcCardView = x0Var.z;
                arcCardView.getClass();
                if (arcCardView.getVisibility() == 0) {
                    dineCashOfferItem = x0Var.C;
                    dineCashOfferItem.getClass();
                    if (dineCashOfferItem.getVisibility() == 0) {
                        id = x0Var.C.getId();
                    }
                }
                i2 = 0;
            }
            i2 = id;
        } else {
            arcCardView = x0Var.z;
            arcCardView.getClass();
            if (arcCardView.getVisibility() == 0) {
                dineCashOfferItem = x0Var.C;
                dineCashOfferItem.getClass();
                if (dineCashOfferItem.getVisibility() == 0) {
                    id = x0Var.C.getId();
                    i2 = id;
                }
            }
            i2 = 0;
        }
        qVar.e(x0Var.E.getId(), 3);
        qVar.i(x0Var.E.getId(), 3, i2, 4, getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_4dp));
        qVar.h(x0Var.E.getId(), 6, x0Var.x.getId(), 6);
        qVar.h(x0Var.E.getId(), 7, x0Var.x.getId(), 7);
        qVar.k(x0Var.E.getId(), 0);
        qVar.b(constraintLayout);
    }

    public final int g() {
        Context context = getContext();
        context.getClass();
        return in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.colorBackgroundPrimary);
    }

    public final int h() {
        Context context = getContext();
        context.getClass();
        return in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.colorBorderPrimaryInverse);
    }

    public final void i(View view, in.swiggy.dls.common_component_kit.model.l lVar) {
        Resources resources = getResources();
        resources.getClass();
        view.getClass();
        lVar.getClass();
        resources.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins((int) androidx.compose.ui.contentcapture.b.m(lVar.f79671a, resources), (int) androidx.compose.ui.contentcapture.b.m(lVar.b, resources), (int) androidx.compose.ui.contentcapture.b.m(lVar.f79672c, resources), (int) androidx.compose.ui.contentcapture.b.m(lVar.f79673d, resources));
        view.setLayoutParams(marginLayoutParams);
    }

    public final void j(in.swiggy.dls.do_component_kit.offerwidget.model.g gVar) {
        List list = gVar.f82986d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((in.swiggy.dls.do_component_kit.offerwidget.model.j) obj).f83011e.isEmpty()) {
                arrayList.add(obj);
            }
        }
        ArcCardView arcCardView = this.f83165m;
        ViewGroup.LayoutParams layoutParams = arcCardView.getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        boolean zIsEmpty = arrayList.isEmpty();
        ArcCardView arcCardView2 = this.f83161i;
        if (zIsEmpty) {
            arcCardView2.setVisibility(8);
            marginLayoutParams.topMargin = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp);
        } else {
            arcCardView2.setVisibility(0);
            marginLayoutParams.topMargin = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_8dp);
            in.swiggy.android.dinersone.dineoutHalfCard.e eVar = new in.swiggy.android.dinersone.dineoutHalfCard.e(arrayList, new in.swiggy.dls.do_component_kit.offerwidget.v1.b(2), new in.swiggy.dls.do_component_kit.offerwidget.v2.c((byte) 0, 3));
            ViewPager2 viewPager2 = this.f83160h;
            viewPager2.setAdapter(eVar);
            Iterator it = gVar.f82986d.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                in.swiggy.dls.do_component_kit.offerwidget.model.j jVar = (in.swiggy.dls.do_component_kit.offerwidget.model.j) it.next();
                in.swiggy.dls.do_component_kit.offerwidget.model.e eVar2 = this.f83154a;
                if (eVar2 != null && ((Boolean) eVar2.f82979h.invoke(jVar.b)).booleanValue()) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                i2 = 0;
            }
            viewPager2.post(new m(this, i2, 15));
            int size = arrayList.size();
            x0 x0Var = this.b;
            if (size == 1) {
                in.swiggy.android.nux.fragments.b.P(this.f83163k, false);
                x0Var.H.setText(((in.swiggy.dls.do_component_kit.offerwidget.model.j) CollectionsKt.U(arrayList)).f83009c);
                DlsTextView dlsTextView = x0Var.H;
                dlsTextView.getClass();
                in.swiggy.android.nux.fragments.b.n0(dlsTextView, false);
            } else {
                DlsTextView dlsTextView2 = x0Var.H;
                dlsTextView2.getClass();
                in.swiggy.android.nux.fragments.b.P(dlsTextView2, false);
            }
        }
        arcCardView.setLayoutParams(marginLayoutParams);
        arrayList.isEmpty();
    }

    public final void k(in.swiggy.dls.do_component_kit.offerwidget.model.g gVar, int i2) {
        String str;
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar;
        u uVar = gVar.f82988f;
        if (uVar == null || (str = uVar.f79713a) == null || str.length() == 0 || (eVar = this.f83154a) == null || eVar.f82980i || i2 <= 60) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new in.swiggy.android.splashrevamped.helper.e(27, this, uVar), 100L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g0 g0Var = this.f83157e;
        ViewPager2 viewPager2 = this.f83164l;
        if (g0Var != null) {
            viewPager2.k(g0Var);
        }
        androidx.viewpager2.widget.j jVar = this.f83158f;
        if (jVar != null) {
            viewPager2.k(jVar);
        }
        in.swiggy.dls.do_component_kit.utils.g gVar = this.f83159g;
        if (gVar != null) {
            gVar.a();
        }
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.offerwidget.model.e model) {
        TextColor textColor;
        TextStyle textStyle;
        boolean z;
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar;
        in.swiggy.dls.common_component_kit.model.k kVar;
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar2;
        in.swiggy.dls.do_component_kit.offerwidget.model.f fVar;
        in.swiggy.dls.do_component_kit.offerwidget.model.f fVar2;
        in.swiggy.dls.do_component_kit.offerwidget.model.f fVar3;
        in.swiggy.dls.common_component_kit.model.l lVar;
        in.swiggy.dls.common_component_kit.model.l lVar2;
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar3;
        model.getClass();
        this.f83154a = model;
        x0 x0Var = this.b;
        DineCashOfferItem dineCashOfferItem = x0Var.C;
        ConstraintLayout constraintLayout = x0Var.G;
        NudgeCallOutView nudgeCallOutView = x0Var.E;
        ArrayList arrayList = model.f82973a;
        in.swiggy.dls.do_component_kit.offerwidget.model.g gVar = (in.swiggy.dls.do_component_kit.offerwidget.model.g) CollectionsKt.firstOrNull(arrayList);
        dineCashOfferItem.setDataModel((gVar == null || (jVar3 = gVar.f82991i) == null) ? null : (in.swiggy.dls.do_component_kit.offerwidget.model.d) CollectionsKt.firstOrNull(jVar3.f83011e));
        model.f82981j = new f(this, 0);
        model.f82977f.z(new in.swiggy.android.composer.common.m(23, model, this));
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar = this.f83154a;
        if (eVar != null && (lVar2 = eVar.f82974c) != null) {
            i(this, lVar2);
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar2 = this.f83154a;
        DlsTextView dlsTextView = this.f83162j;
        if (eVar2 != null && (fVar3 = eVar2.f82975d) != null && (lVar = fVar3.f82982a) != null) {
            i(dlsTextView, lVar);
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar3 = this.f83154a;
        if (eVar3 == null || (fVar2 = eVar3.f82975d) == null || (textColor = fVar2.f82983c) == null) {
            textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        if (eVar3 == null || (fVar = eVar3.f82975d) == null || (textStyle = fVar.b) == null) {
            textStyle = TextStyle.BODY1_MEDIUM;
        }
        dlsTextView.setTextColor(textColor);
        dlsTextView.setTextStyle(textStyle);
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar4 = this.f83154a;
        in.swiggy.dls.do_component_kit.offerwidget.model.g gVar2 = eVar4 != null ? (in.swiggy.dls.do_component_kit.offerwidget.model.g) CollectionsKt.firstOrNull(eVar4.f82973a) : null;
        ArrayList arrayList2 = (gVar2 == null || (jVar2 = gVar2.f82991i) == null) ? null : jVar2.f83011e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            nudgeCallOutView.setNudgeCallOutModel(null);
        } else {
            in.swiggy.dls.do_component_kit.offerwidget.model.j jVar4 = gVar2.f82991i;
            if ((jVar4 == null || (kVar = jVar4.f83019m) == null) && ((jVar = gVar2.f82990h) == null || (kVar = jVar.f83019m) == null)) {
                Iterator it = gVar2.f82986d.iterator();
                do {
                    if (!it.hasNext()) {
                        kVar = null;
                        break;
                    }
                    kVar = ((in.swiggy.dls.do_component_kit.offerwidget.model.j) it.next()).f83019m;
                } while (kVar == null);
            }
            if (kVar != null) {
                nudgeCallOutView.setDataModel(kVar);
                nudgeCallOutView.getClass();
                in.swiggy.android.nux.fragments.b.n0(nudgeCallOutView, false);
            } else {
                nudgeCallOutView.setNudgeCallOutModel(null);
                nudgeCallOutView.getClass();
                in.swiggy.android.nux.fragments.b.P(nudgeCallOutView, false);
            }
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.g gVar3 = (in.swiggy.dls.do_component_kit.offerwidget.model.g) CollectionsKt.firstOrNull(arrayList);
        if (gVar3 != null) {
            setSegment(gVar3);
            j(gVar3);
            List list = gVar3.f82986d;
            in.swiggy.dls.do_component_kit.offerwidget.model.j jVar5 = gVar3.f82991i;
            in.swiggy.dls.do_component_kit.offerwidget.model.j jVar6 = gVar3.f82990h;
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    } else if (!((in.swiggy.dls.do_component_kit.offerwidget.model.j) it2.next()).f83011e.isEmpty()) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            boolean z2 = (jVar6 != null && (jVar6.f83011e.isEmpty() ^ true)) || (jVar5 != null && (jVar5.f83011e.isEmpty() ^ true));
            boolean z3 = jVar6 != null && (jVar6.f83011e.isEmpty() ^ true);
            boolean z4 = jVar5 != null && (jVar5.f83011e.isEmpty() ^ true);
            ImageButton imageButton = x0Var.w;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (z) {
                marginLayoutParams.topMargin = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp);
            } else {
                marginLayoutParams.topMargin = 0;
            }
            constraintLayout.setLayoutParams(marginLayoutParams);
            float fC = androidx.compose.ui.contentcapture.b.c(20.0f, getContext());
            float fC2 = androidx.compose.ui.contentcapture.b.c(3.0f, getContext());
            ArcCardView arcCardView = this.f83161i;
            ArcCardView arcCardView2 = this.f83165m;
            if (z && z2) {
                if (z4 && !z3) {
                    int iH = h();
                    arcCardView2.setCornerRadius(fC);
                    arcCardView2.setBackgroundColor(g());
                    arcCardView2.setNotchPosition(0);
                    arcCardView2.setNotchRadiusX(androidx.compose.ui.contentcapture.b.d(arcCardView2.getContext(), 13));
                    arcCardView2.setNotchRadiusY(androidx.compose.ui.contentcapture.b.d(arcCardView2.getContext(), 10));
                    arcCardView2.setBorderWidth(androidx.compose.ui.contentcapture.b.d(arcCardView2.getContext(), 1));
                    arcCardView2.setBorderColor(iH);
                } else if (z4 || !z3) {
                    arcCardView2.setCornerRadius(fC);
                    arcCardView2.setBackgroundColor(g());
                    arcCardView2.setNotchPosition(0);
                    arcCardView2.setNotchRadiusX(androidx.compose.ui.contentcapture.b.d(arcCardView2.getContext(), 13));
                    arcCardView2.setNotchRadiusY(androidx.compose.ui.contentcapture.b.d(arcCardView2.getContext(), 10));
                    arcCardView2.setBorderWidth(fC2);
                    arcCardView2.setBorderColor(h());
                } else {
                    int iH2 = h();
                    arcCardView2.setCornerRadius(fC);
                    arcCardView2.setBackgroundColor(g());
                    arcCardView2.setNotchPosition(0);
                    arcCardView2.setNotchRadiusX(androidx.compose.ui.contentcapture.b.d(arcCardView2.getContext(), 13));
                    arcCardView2.setNotchRadiusY(androidx.compose.ui.contentcapture.b.d(arcCardView2.getContext(), 10));
                    arcCardView2.setBorderWidth(androidx.compose.ui.contentcapture.b.c(1.0f, arcCardView2.getContext()));
                    arcCardView2.setBorderColor(iH2);
                }
                arcCardView.setCornerRadius(fC);
                arcCardView.setBackgroundColor(g());
                arcCardView.setNotchPosition(1);
                arcCardView.setNotchRadiusX(androidx.compose.ui.contentcapture.b.d(arcCardView.getContext(), 13));
                arcCardView.setNotchRadiusY(androidx.compose.ui.contentcapture.b.d(arcCardView.getContext(), 10));
                arcCardView.setBorderWidth(fC2);
                arcCardView.setBorderColor(h());
            } else if (z && !z2) {
                arcCardView.setCornerRadius(fC);
                arcCardView.setBackgroundColor(g());
                arcCardView.setNotchRadiusX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                arcCardView.setNotchRadiusY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                arcCardView.setBorderWidth(fC2);
                arcCardView.setBorderColor(h());
                imageButton.getClass();
                imageButton.setVisibility(8);
            } else if (!z && z2) {
                if (z4 && !z3) {
                    int iH3 = h();
                    arcCardView2.setCornerRadius(fC);
                    arcCardView2.setBackgroundColor(g());
                    arcCardView2.setNotchRadiusX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    arcCardView2.setNotchRadiusY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    arcCardView2.setBorderWidth(androidx.compose.ui.contentcapture.b.d(arcCardView2.getContext(), 1));
                    arcCardView2.setBorderColor(iH3);
                } else if (z4 || !z3) {
                    arcCardView2.setCornerRadius(fC);
                    arcCardView2.setBackgroundColor(g());
                    arcCardView2.setNotchRadiusX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    arcCardView2.setNotchRadiusY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    arcCardView2.setBorderWidth(fC2);
                    arcCardView2.setBorderColor(h());
                } else {
                    int iH4 = h();
                    arcCardView2.setCornerRadius(fC);
                    arcCardView2.setBackgroundColor(g());
                    arcCardView2.setNotchRadiusX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    arcCardView2.setNotchRadiusY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    arcCardView2.setBorderWidth(androidx.compose.ui.contentcapture.b.c(1.0f, arcCardView2.getContext()));
                    arcCardView2.setBorderColor(iH4);
                }
                imageButton.getClass();
                imageButton.setVisibility(8);
            }
        }
        postDelayed(new in.swiggy.dls.componentkit.combinedinventory.paymodal.ui.a(2, model, this, gVar3), 200L);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.offerwidget.model.e m459getDataModel() {
        return this.f83154a;
    }
}
