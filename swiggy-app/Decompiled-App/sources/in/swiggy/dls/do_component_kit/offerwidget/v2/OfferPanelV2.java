package in.swiggy.dls.do_component_kit.offerwidget.v2;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.camera2.internal.m;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import androidx.viewpager2.widget.ViewPager2;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonsui.bindingadapters.g0;
import in.swiggy.android.commonsui.bindingadapters.h0;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.u;
import in.swiggy.dls.do_component_kit.databinding.w0;
import in.swiggy.dls.do_component_kit.k;
import in.swiggy.dls.do_component_kit.offerwidget.model.i;
import in.swiggy.dls.do_component_kit.offerwidget.model.j;
import java.util.ArrayList;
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
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v2/OfferPanelV2;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/e;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/e;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/e;)V", "", "getXOffsetForTooltip", "()I", "getYOffsetForTooltip", "", "getVisibleHeightPercentage", "()D", "Lin/swiggy/dls/do_component_kit/offerwidget/model/g;", "segment", "setSegment", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/g;)V", "setupTabs", "setupPager", "setupAddonOffers", "Lin/swiggy/dls/do_component_kit/offerwidget/model/j;", "addonOffer", "setAddonAutoScroller", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/j;)V", "setAddonTextIndicatorVisibility", "Lin/swiggy/dls/do_component_kit/databinding/d;", "o", "Lkotlin/Lazy;", "getTooltipBinding", "()Lin/swiggy/dls/do_component_kit/databinding/d;", "tooltipBinding", "Landroid/widget/PopupWindow;", "p", "getTooltipPopup", "()Landroid/widget/PopupWindow;", "tooltipPopup", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferPanelV2 extends LinearLayout {
    public static final /* synthetic */ int q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.offerwidget.model.e f83087a;
    public final w0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewPager2 f83088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f83089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f83090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ViewPager2 f83091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConstraintLayout f83092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsTextView f83093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsTextView f83094i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public h0 f83095j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g0 f83096k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.utils.g f83097l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final DlsTextView f83098m;
    public final OfferTabLayoutV2 n;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy tooltipBinding;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy tooltipPopup;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferPanelV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        w0 w0Var = (w0) h.d(LayoutInflater.from(context), in.swiggy.dls.do_component_kit.g.dls_ck_layout_offer_panel_v2, this, true, null);
        this.b = w0Var;
        ViewPager2 viewPager2 = w0Var.B;
        viewPager2.getClass();
        this.f83088c = viewPager2;
        LinearLayout linearLayout = w0Var.A;
        linearLayout.getClass();
        this.f83089d = linearLayout;
        ViewPager2 viewPager3 = w0Var.x;
        viewPager3.getClass();
        this.f83091f = viewPager3;
        ConstraintLayout constraintLayout = w0Var.w;
        constraintLayout.getClass();
        this.f83092g = constraintLayout;
        DlsTextView dlsTextView = w0Var.z;
        dlsTextView.getClass();
        this.f83093h = dlsTextView;
        DlsTextView dlsTextView2 = w0Var.y;
        dlsTextView2.getClass();
        this.f83094i = dlsTextView2;
        DlsTextView dlsTextView3 = w0Var.C;
        dlsTextView3.getClass();
        this.f83098m = dlsTextView3;
        OfferTabLayoutV2 offerTabLayoutV2 = w0Var.F;
        offerTabLayoutV2.getClass();
        this.n = offerTabLayoutV2;
        this.tooltipBinding = LazyKt.lazy(new d(context, 0));
        this.tooltipPopup = LazyKt.lazy(new b(1, this));
        viewPager2.setUserInputEnabled(false);
    }

    public static void a(OfferPanelV2 offerPanelV2, u uVar) {
        Number numberValueOf;
        if (uVar != null) {
            Integer num = uVar.f79717f;
            if (offerPanelV2.getVisibility() == 0) {
                in.swiggy.dls.do_component_kit.offerwidget.model.e eVar = offerPanelV2.f83087a;
                if (eVar != null) {
                    eVar.f82980i = true;
                }
                offerPanelV2.getTooltipBinding().w.setDataModel(new in.swiggy.android.dls.cardcontainer.a(l.b, new in.swiggy.android.dls.cardcontainer.d(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp), in.swiggy.android.dls.cardcontainer.h.f44054a, uVar.f79714c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
                AppCompatImageView appCompatImageView = offerPanelV2.getTooltipBinding().x;
                Context context = offerPanelV2.getContext();
                context.getClass();
                appCompatImageView.setImageTintList(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context, uVar.f79714c.getColorAttr())));
                boolean z = false;
                if ((num != null ? num.intValue() : 0) <= 0) {
                    numberValueOf = 4000L;
                } else {
                    numberValueOf = num != null ? Integer.valueOf(num.intValue() * 1000) : null;
                }
                Number number = numberValueOf;
                int dimensionPixelSize = offerPanelV2.b.f10142e.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp);
                in.swiggy.android.dls.imageloading.e eVar2 = uVar.f79718g;
                if (eVar2 != null) {
                    String str = eVar2.f45173a;
                    if (!(str.length() == 0)) {
                        String strB = eVar2.b.b(-1, dimensionPixelSize, str);
                        in.swiggy.android.dls.imageloading.g gVar = eVar2.f45174c;
                        ImageView imageView = offerPanelV2.getTooltipBinding().y;
                        imageView.getClass();
                        gVar.a(strB, imageView, new in.swiggy.android.imshoppinglist.databinding.f(offerPanelV2, 26));
                    }
                } else {
                    ImageView imageView2 = offerPanelV2.getTooltipBinding().y;
                    imageView2.getClass();
                    in.swiggy.android.nux.fragments.b.P(imageView2, false);
                }
                offerPanelV2.getTooltipBinding().z.setText(uVar.f79713a);
                offerPanelV2.getTooltipBinding().z.setTextStyleV2(uVar.f79715d);
                offerPanelV2.getTooltipBinding().f10142e.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                try {
                    Context context2 = offerPanelV2.getContext();
                    context2.getClass();
                    Activity activityD = in.swiggy.android.nux.fragments.b.D(context2);
                    if (activityD != null && !activityD.isFinishing()) {
                        z = true;
                    }
                    if (z && !activityD.isDestroyed()) {
                        in.swiggy.android.nux.fragments.b.e0(offerPanelV2.getTooltipPopup(), offerPanelV2.f83089d, offerPanelV2.getXOffsetForTooltip(), offerPanelV2.getYOffsetForTooltip());
                    }
                } catch (Exception e2) {
                    FirebaseCrashlytics.getInstance().recordException(e2);
                }
                offerPanelV2.postDelayed(new a(1, offerPanelV2), number != null ? number.longValue() : 4000L);
            }
        }
    }

    public static void b(in.swiggy.dls.do_component_kit.offerwidget.model.e eVar, OfferPanelV2 offerPanelV2, in.swiggy.dls.do_component_kit.offerwidget.model.g gVar) {
        if (eVar.f82980i) {
            return;
        }
        double visibleHeightPercentage = offerPanelV2.getVisibleHeightPercentage();
        if (visibleHeightPercentage <= 60.0d || gVar == null) {
            return;
        }
        offerPanelV2.h(gVar, kotlin.math.c.a(visibleHeightPercentage));
    }

    public static PopupWindow c(OfferPanelV2 offerPanelV2) {
        PopupWindow popupWindow = new PopupWindow(offerPanelV2.getTooltipBinding().f10142e, -2, -2);
        popupWindow.setFocusable(true);
        popupWindow.setAnimationStyle(k.DlsCkFadeInFadeOutAnimation);
        return popupWindow;
    }

    public static void d(OfferPanelV2 offerPanelV2) {
        offerPanelV2.getTooltipPopup().dismiss();
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar = offerPanelV2.f83087a;
        if (eVar != null) {
            eVar.f82978g.invoke();
        }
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
        return -((getTooltipBinding().f10142e.getMeasuredHeight() + this.f83089d.getHeight()) - ((int) androidx.compose.ui.contentcapture.b.c(4.0f, getContext())));
    }

    private final void setAddonAutoScroller(j addonOffer) {
        in.swiggy.dls.do_component_kit.view.recyclerview.a aVar;
        in.swiggy.dls.do_component_kit.utils.g gVar = this.f83097l;
        if (gVar != null) {
            gVar.a();
        }
        Context context = getContext();
        context.getClass();
        if (in.swiggy.android.widget.instamart.grid.di.a.p(context) || (aVar = addonOffer.f83013g) == null) {
            return;
        }
        this.f83097l = new in.swiggy.dls.do_component_kit.utils.g(this.f83091f, aVar, false);
    }

    private final void setAddonTextIndicatorVisibility(j addonOffer) {
        int size = addonOffer.f83011e.size();
        DlsTextView dlsTextView = this.f83094i;
        if (size == 1) {
            dlsTextView.setVisibility(8);
        } else {
            dlsTextView.setVisibility(0);
        }
    }

    private final void setSegment(in.swiggy.dls.do_component_kit.offerwidget.model.g segment) {
        this.f83098m.setText(segment.b);
        setupPager(segment);
        setupTabs(segment);
        segment.f82992j.invoke(segment.f82984a);
    }

    private final void setupAddonOffers(in.swiggy.dls.do_component_kit.offerwidget.model.g segment) {
        h0 h0Var = this.f83095j;
        ViewPager2 viewPager2 = this.f83091f;
        if (h0Var != null) {
            viewPager2.k(h0Var);
        }
        g0 g0Var = this.f83096k;
        if (g0Var != null) {
            viewPager2.k(g0Var);
        }
        j jVar = segment.f82990h;
        ConstraintLayout constraintLayout = this.f83092g;
        byte b = 0;
        DlsTextView dlsTextView = this.f83093h;
        if (jVar != null) {
            ArrayList arrayList = jVar.f83011e;
            if (!arrayList.isEmpty()) {
                dlsTextView.setText(jVar.f83009c);
                setAddonTextIndicatorVisibility(jVar);
                viewPager2.setAdapter(new in.swiggy.android.dinersone.dineoutHalfCard.e(arrayList, new in.swiggy.dls.do_component_kit.offerwidget.v1.a(jVar, segment, 4), new c(b, b)));
                h0 h0Var2 = new h0(this.f83094i, viewPager2);
                this.f83095j = h0Var2;
                this.f83096k = new g0(2, new in.swiggy.dls.do_component_kit.offerwidget.v1.a(jVar, segment, 5));
                viewPager2.f(h0Var2);
                g0 g0Var2 = this.f83096k;
                if (g0Var2 != null) {
                    viewPager2.f(g0Var2);
                }
                setAddonAutoScroller(jVar);
                constraintLayout.setVisibility(0);
                if (this.f83090e) {
                    in.swiggy.android.nux.fragments.b.n0(dlsTextView, false);
                    return;
                }
                return;
            }
        }
        constraintLayout.setVisibility(8);
        in.swiggy.android.nux.fragments.b.P(dlsTextView, false);
    }

    private final void setupPager(in.swiggy.dls.do_component_kit.offerwidget.model.g segment) {
        g(segment);
        setupAddonOffers(segment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [in.swiggy.android.dls.imageloading.e] */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.jvm.functions.Function1] */
    private final void setupTabs(in.swiggy.dls.do_component_kit.offerwidget.model.g segment) {
        List list = segment.f82986d;
        CornerRadius cornerRadius = segment.f82989g;
        List list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            j jVar = (j) it.next();
            String str = jVar.b;
            String str2 = jVar.f83009c;
            in.swiggy.dls.do_component_kit.offerwidget.model.k kVar = segment.f82987e;
            in.swiggy.android.dls.imageloading.e eVar = kVar != null ? kVar.f83028j : null;
            in.swiggy.android.dls.imageloading.e eVar2 = kVar != null ? kVar.f83029k : null;
            if (kVar != null) {
                obj = kVar.f83027i;
            }
            arrayList.add(new in.swiggy.dls.do_component_kit.offerwidget.model.h(str, str2, (in.swiggy.dls.do_component_kit.offerwidget.model.k) null, eVar, eVar2, (in.swiggy.android.dls.imageloading.e) obj, 68));
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.k kVar2 = segment.f82987e;
        Float f2 = cornerRadius.f79598a;
        Float fValueOf = f2 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f2.floatValue(), getContext())) : null;
        Float f3 = cornerRadius.b;
        Float fValueOf2 = f3 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f3.floatValue(), getContext())) : null;
        Float f4 = cornerRadius.f79599c;
        Float fValueOf3 = f4 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f4.floatValue(), getContext())) : null;
        Float f5 = cornerRadius.f79600d;
        CornerRadius cornerRadius2 = new CornerRadius(fValueOf, fValueOf2, fValueOf3, f5 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f5.floatValue(), getContext())) : null);
        TextColor textColor = TextColor.COLOR_BACKGROUND_SECONDARY;
        q0 q0Var = new q0(13, this, segment);
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar3 = this.f83087a;
        this.n.setDataModel(new i(arrayList, kVar2, cornerRadius2, textColor, q0Var, eVar3 != null ? eVar3.f82979h : null, false, null, 192));
    }

    public final void f(View view, in.swiggy.dls.common_component_kit.model.l lVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins((int) androidx.compose.ui.contentcapture.b.m(lVar.f79671a, getResources()), (int) androidx.compose.ui.contentcapture.b.m(lVar.b, getResources()), (int) androidx.compose.ui.contentcapture.b.m(lVar.f79672c, getResources()), (int) androidx.compose.ui.contentcapture.b.m(lVar.f79673d, getResources()));
        view.setLayoutParams(marginLayoutParams);
    }

    public final boolean g(in.swiggy.dls.do_component_kit.offerwidget.model.g gVar) {
        List list = gVar.f82986d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((j) obj).f83011e.isEmpty()) {
                arrayList.add(obj);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        DlsTextView dlsTextView = this.f83093h;
        LinearLayout linearLayout = this.f83089d;
        int i2 = 8;
        int i3 = 1;
        if (zIsEmpty) {
            linearLayout.setVisibility(8);
            dlsTextView.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = this.f83091f.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = (int) androidx.compose.ui.contentcapture.b.c(18.0f, getContext());
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = (int) androidx.compose.ui.contentcapture.b.c(16.0f, getContext());
            }
        } else {
            in.swiggy.android.dinersone.dineoutHalfCard.e eVar = new in.swiggy.android.dinersone.dineoutHalfCard.e(arrayList, new in.swiggy.dls.do_component_kit.offerwidget.v1.b(i3), new in.swiggy.android.widget.grid.open.item.v4.compose.a(29));
            ViewPager2 viewPager2 = this.f83088c;
            viewPager2.setAdapter(eVar);
            Iterator it = gVar.f82986d.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                }
                j jVar = (j) it.next();
                in.swiggy.dls.do_component_kit.offerwidget.model.e eVar2 = this.f83087a;
                if (eVar2 != null && ((Boolean) eVar2.f82979h.invoke(jVar.b)).booleanValue()) {
                    break;
                }
                i4++;
            }
            viewPager2.post(new m(this, i4, 14));
            linearLayout.setVisibility(0);
            j jVar2 = gVar.f82990h;
            if (jVar2 != null && (!jVar2.f83011e.isEmpty())) {
                i2 = 0;
            }
            dlsTextView.setVisibility(i2);
            if (arrayList.size() == 1) {
                in.swiggy.android.nux.fragments.b.P(this.n, false);
                w0 w0Var = this.b;
                w0Var.D.setText(((j) CollectionsKt.U(arrayList)).f83009c);
                DlsTextView dlsTextView2 = w0Var.D;
                dlsTextView2.getClass();
                in.swiggy.android.nux.fragments.b.n0(dlsTextView2, false);
                View view = w0Var.E;
                view.getClass();
                in.swiggy.android.nux.fragments.b.n0(view, false);
            }
        }
        return !arrayList.isEmpty();
    }

    public final void h(in.swiggy.dls.do_component_kit.offerwidget.model.g gVar, int i2) {
        String str;
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar;
        u uVar = gVar.f82988f;
        if (uVar == null || (str = uVar.f79713a) == null || str.length() == 0 || (eVar = this.f83087a) == null || eVar.f82980i || i2 <= 60) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new in.swiggy.android.splashrevamped.helper.e(26, this, uVar), 100L);
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.offerwidget.model.e model) {
        String str;
        int color;
        String str2;
        GradientDrawable.Orientation orientation;
        TextColor textColor;
        TextStyle textStyle;
        in.swiggy.dls.do_component_kit.offerwidget.model.f fVar;
        in.swiggy.dls.do_component_kit.offerwidget.model.f fVar2;
        in.swiggy.dls.do_component_kit.offerwidget.model.f fVar3;
        in.swiggy.dls.common_component_kit.model.l lVar;
        in.swiggy.dls.common_component_kit.model.l lVar2;
        in.swiggy.dls.do_component_kit.offerwidget.model.g gVar;
        List list;
        List list2;
        List list3;
        model.getClass();
        this.f83087a = model;
        model.f82977f.z(new in.swiggy.android.composer.common.m(22, model, this));
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar = this.f83087a;
        int color2 = 0;
        if (eVar == null || (list3 = eVar.b.f83278a) == null || (str = (String) CollectionsKt.W(0, list3)) == null) {
            str = "#E6EFEF";
        }
        try {
            color = Color.parseColor(str);
        } catch (Exception unused) {
            color = 0;
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar2 = this.f83087a;
        int i2 = 1;
        if (eVar2 == null || (list2 = eVar2.b.f83278a) == null || (str2 = (String) CollectionsKt.W(1, list2)) == null) {
            str2 = "#F0FCF7";
        }
        try {
            color2 = Color.parseColor(str2);
        } catch (Exception unused2) {
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar3 = this.f83087a;
        int i3 = (((eVar3 != null ? eVar3.b.b : 270) % 360) + 360) % 360;
        if (i3 == 0) {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        } else if (i3 == 45) {
            orientation = GradientDrawable.Orientation.BL_TR;
        } else if (i3 == 90) {
            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
        } else if (i3 == 135) {
            orientation = GradientDrawable.Orientation.BR_TL;
        } else if (i3 == 180) {
            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
        } else if (i3 == 225) {
            orientation = GradientDrawable.Orientation.TR_BL;
        } else if (i3 != 270) {
            orientation = i3 != 315 ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.TL_BR;
        } else {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{color, color2});
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_panel_corner_radius);
        float[] fArr = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 40.0f, 40.0f, 40.0f, 40.0f};
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar4 = this.f83087a;
        if (eVar4 == null || (gVar = (in.swiggy.dls.do_component_kit.offerwidget.model.g) CollectionsKt.firstOrNull(eVar4.f82973a)) == null || (list = gVar.f82986d) == null || !list.isEmpty()) {
            gradientDrawable.setCornerRadii(fArr);
        } else {
            gradientDrawable.setCornerRadius(dimensionPixelSize);
        }
        this.f83092g.setBackground(gradientDrawable);
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar5 = this.f83087a;
        if (eVar5 != null && (lVar2 = eVar5.f82974c) != null) {
            f(this, lVar2);
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar6 = this.f83087a;
        DlsTextView dlsTextView = this.f83098m;
        if (eVar6 != null && (fVar3 = eVar6.f82975d) != null && (lVar = fVar3.f82982a) != null) {
            f(dlsTextView, lVar);
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar7 = this.f83087a;
        if (eVar7 == null || (fVar2 = eVar7.f82975d) == null || (textColor = fVar2.f82983c) == null) {
            textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        if (eVar7 == null || (fVar = eVar7.f82975d) == null || (textStyle = fVar.b) == null) {
            textStyle = TextStyle.BODY1_MEDIUM;
        }
        dlsTextView.setTextColor(textColor);
        dlsTextView.setTextStyle(textStyle);
        in.swiggy.dls.do_component_kit.offerwidget.model.g gVar2 = (in.swiggy.dls.do_component_kit.offerwidget.model.g) CollectionsKt.firstOrNull(model.f82973a);
        if (gVar2 != null) {
            setSegment(gVar2);
            this.f83090e = g(gVar2);
        }
        postDelayed(new in.swiggy.dls.componentkit.combinedinventory.paymodal.ui.a(i2, model, this, gVar2), 200L);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.offerwidget.model.e m450getDataModel() {
        return this.f83087a;
    }
}
