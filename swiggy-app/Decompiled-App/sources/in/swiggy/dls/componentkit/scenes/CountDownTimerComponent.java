package in.swiggy.dls.componentkit.scenes;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ViewSwitcher;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.databinding.h;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.food.databinding.t;
import in.swiggy.android.foodcartcommons.services.c;
import in.swiggy.android.menupage.fragment.g;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.scenes.datamodel.TitleRenderPosition;
import in.swiggy.dls.componentkit.scenes.datamodel.d;
import in.swiggy.dls.componentkit.scenes.datamodel.e;
import in.swiggy.dls.componentkit.scenes.datamodel.f;
import in.swiggy.dls.componentkit.scenes.datamodel.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, d2 = {"Lin/swiggy/dls/componentkit/scenes/CountDownTimerComponent;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/dls/componentkit/scenes/datamodel/f;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/scenes/datamodel/f;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/scenes/datamodel/f;)V", "", "width1", "setImageWidth", "(I)V", "setTimerToZero", "setCountdownTimer", "Lin/swiggy/dls/common_component_kit/model/DoTextInfoV2;", EntityTileTextContainer.TITLE, "setTitle", "(Lin/swiggy/dls/common_component_kit/model/DoTextInfoV2;)V", "subtitle", "setSubtitle", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"PrivateResource"})
public final class CountDownTimerComponent extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f81938a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CountDownTimer f81939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f81940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ThemeType f81941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f81942f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f81940d = 500L;
        this.f81941e = ThemeType.DARK;
    }

    public static int[] b(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(c.N((String) it.next(), -16777216)));
        }
        return CollectionsKt.D0(arrayList);
    }

    public static void c(DlsTextView dlsTextView, DoTextInfoV2 doTextInfoV2) {
        TextStyleV2 textStyleV2;
        TextColor textColor;
        String str;
        if (dlsTextView != null) {
            if (doTextInfoV2 == null || (str = doTextInfoV2.f79601a) == null) {
                str = "";
            }
            dlsTextView.setText(str);
        }
        if (dlsTextView != null) {
            if (doTextInfoV2 == null || (textColor = doTextInfoV2.b) == null) {
                textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            }
            dlsTextView.setTextColor(textColor);
        }
        if (dlsTextView != null) {
            if (doTextInfoV2 == null || (textStyleV2 = doTextInfoV2.f79602c) == null) {
                textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
            }
            dlsTextView.setTextStyleV2(textStyleV2);
        }
    }

    public static void d(final DLSTextSwitcher dLSTextSwitcher, int i2, final DoTextInfoV2 doTextInfoV2) {
        if (dLSTextSwitcher != null && dLSTextSwitcher.getCurrentView() == null) {
            dLSTextSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: in.swiggy.dls.componentkit.scenes.a
                @Override // android.widget.ViewSwitcher.ViewFactory
                public final View makeView() {
                    TextStyleV2 textStyleV2;
                    TextColor textColor;
                    int i3 = DLSTextSwitcher.f81943d;
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 48;
                    DLSTextSwitcher dLSTextSwitcher2 = dLSTextSwitcher;
                    layoutParams.setMargins(0, (int) g.j(5.0f, dLSTextSwitcher2.getContext()), 0, 0);
                    DlsTextView dlsTextView = new DlsTextView(new ContextThemeWrapper(dLSTextSwitcher2.getContext(), q.Theme_Swiggy_Storefront_Dark), null, 2, null);
                    dlsTextView.setMaxLines(1);
                    DoTextInfoV2 doTextInfoV3 = doTextInfoV2;
                    if (doTextInfoV3 == null || (textStyleV2 = doTextInfoV3.f79602c) == null) {
                        textStyleV2 = TextStyleV2.HEADER_H3_BIGGER;
                    }
                    dlsTextView.setTextStyleV2(textStyleV2);
                    if (doTextInfoV3 == null || (textColor = doTextInfoV3.b) == null) {
                        textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                    }
                    dlsTextView.setTextColor(textColor);
                    dLSTextSwitcher2.b = dlsTextView;
                    ThemeType themeType = dLSTextSwitcher2.f81944a;
                    if (themeType != null) {
                        dlsTextView.C(themeType);
                    }
                    DlsTextView dlsTextView2 = dLSTextSwitcher2.b;
                    if (dlsTextView2 != null) {
                        dlsTextView2.setTranslationZ(g.j(-4.0f, dLSTextSwitcher2.getContext()));
                    }
                    DlsTextView dlsTextView3 = dLSTextSwitcher2.b;
                    if (dlsTextView3 != null) {
                        dlsTextView3.setLayoutParams(layoutParams);
                    }
                    return dLSTextSwitcher2.b;
                }
            });
            dLSTextSwitcher.setCurrentText("0");
            AnimationSet animationSet = new AnimationSet(true);
            animationSet.addAnimation(AnimationUtils.loadAnimation(dLSTextSwitcher.getContext(), in.swiggy.dls.componentkit.c.slide_in_top));
            AlphaAnimation alphaAnimation = new AlphaAnimation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            alphaAnimation.setDuration(200L);
            alphaAnimation.setFillAfter(true);
            animationSet.addAnimation(alphaAnimation);
            animationSet.setDuration(200L);
            AnimationSet animationSet2 = new AnimationSet(true);
            animationSet2.addAnimation(AnimationUtils.loadAnimation(dLSTextSwitcher.getContext(), in.swiggy.dls.componentkit.c.slide_out_bottom));
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            alphaAnimation2.setDuration(200L);
            alphaAnimation2.setFillAfter(true);
            animationSet2.addAnimation(alphaAnimation2);
            animationSet2.setDuration(200L);
            dLSTextSwitcher.setInAnimation(animationSet);
            dLSTextSwitcher.setOutAnimation(animationSet2);
        }
        if (dLSTextSwitcher != null) {
            dLSTextSwitcher.setTextInternal(i2);
        }
    }

    private final void setCountdownTimer(f model) {
        d dVar;
        d dVar2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        in.swiggy.dls.componentkit.scenes.datamodel.c cVar = model.f81966d;
        t tVar = this.f81938a;
        if (cVar == null) {
            if (tVar != null) {
                androidx.work.impl.utils.a.f((LinearLayout) tVar.f50792i, false);
                return;
            }
            return;
        }
        if (tVar != null) {
            androidx.work.impl.utils.a.q((LinearLayout) tVar.f50792i, false);
        }
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (cVar != null) {
            t tVar2 = this.f81938a;
            DlsTextView dlsTextView = tVar2 != null ? (DlsTextView) ((h) tVar2.f50788e).b : null;
            e eVar = cVar.b;
            in.swiggy.dls.componentkit.scenes.datamodel.b bVar = eVar.f81961a;
            in.swiggy.dls.componentkit.scenes.datamodel.b bVar2 = eVar.f81963d;
            in.swiggy.dls.componentkit.scenes.datamodel.b bVar3 = eVar.f81962c;
            in.swiggy.dls.componentkit.scenes.datamodel.b bVar4 = eVar.b;
            c(dlsTextView, eVar.f81961a.b);
            t tVar3 = this.f81938a;
            c(tVar3 != null ? (DlsTextView) ((h) tVar3.f50789f).b : null, bVar4.b);
            t tVar4 = this.f81938a;
            c(tVar4 != null ? (DlsTextView) ((h) tVar4.f50790g).b : null, bVar3.b);
            t tVar5 = this.f81938a;
            c(tVar5 != null ? (DlsTextView) ((h) tVar5.f50791h).b : null, bVar2.b);
            Float f2 = bVar.f81953d.b.f79599c;
            float fFloatValue = (f2 != null ? f2.floatValue() : 0.0f) - 2.0f;
            Float f3 = bVar2.f81953d.b.f79600d;
            float fFloatValue2 = (f3 != null ? f3.floatValue() : 0.0f) - 2.0f;
            t tVar6 = this.f81938a;
            if (tVar6 != null) {
                DlsTextView dlsTextView2 = (DlsTextView) ((h) tVar6.f50788e).b;
                Float f4 = bVar.f81953d.b.f79600d;
                in.swiggy.android.listingkit.e.L(dlsTextView2, new CornerRadius(fValueOf, fValueOf, Float.valueOf(fFloatValue), Float.valueOf(f4 != null ? f4.floatValue() : 0.0f)), c.N(bVar.f81953d.f81948c, 0));
            }
            t tVar7 = this.f81938a;
            if (tVar7 != null) {
                DlsTextView dlsTextView3 = (DlsTextView) ((h) tVar7.f50789f).b;
                Float f5 = bVar4.f81953d.b.f79599c;
                float fFloatValue3 = f5 != null ? f5.floatValue() : 0.0f;
                Float f6 = bVar4.f81953d.b.f79600d;
                in.swiggy.android.listingkit.e.L(dlsTextView3, new CornerRadius(fValueOf, fValueOf, Float.valueOf(fFloatValue3), Float.valueOf(f6 != null ? f6.floatValue() : 0.0f)), c.N(bVar4.f81953d.f81948c, 0));
            }
            t tVar8 = this.f81938a;
            if (tVar8 != null) {
                DlsTextView dlsTextView4 = (DlsTextView) ((h) tVar8.f50790g).b;
                Float f7 = bVar3.f81953d.b.f79599c;
                float fFloatValue4 = f7 != null ? f7.floatValue() : 0.0f;
                Float f8 = bVar3.f81953d.b.f79600d;
                in.swiggy.android.listingkit.e.L(dlsTextView4, new CornerRadius(fValueOf, fValueOf, Float.valueOf(fFloatValue4), Float.valueOf(f8 != null ? f8.floatValue() : 0.0f)), c.N(bVar3.f81953d.f81948c, 0));
            }
            t tVar9 = this.f81938a;
            if (tVar9 != null) {
                DlsTextView dlsTextView5 = (DlsTextView) ((h) tVar9.f50791h).b;
                Float f9 = bVar2.f81953d.b.f79599c;
                in.swiggy.android.listingkit.e.L(dlsTextView5, new CornerRadius(fValueOf, fValueOf, Float.valueOf(f9 != null ? f9.floatValue() : 0.0f), Float.valueOf(fFloatValue2)), c.N(bVar2.f81953d.f81948c, 0));
            }
        }
        if (cVar == null) {
            return;
        }
        e eVar2 = cVar.b;
        k kVar = eVar2.f81961a.f81954e;
        int iN = (kVar == null || (str16 = kVar.f81972a.f81971a) == null) ? 0 : c.N(str16, 0);
        in.swiggy.dls.componentkit.scenes.datamodel.a aVar = cVar.f81957d;
        CornerRadius cornerRadius = aVar.b;
        in.swiggy.dls.componentkit.scenes.datamodel.b bVar5 = eVar2.f81961a;
        in.swiggy.dls.componentkit.scenes.datamodel.b bVar6 = eVar2.f81962c;
        in.swiggy.dls.componentkit.scenes.datamodel.b bVar7 = eVar2.f81963d;
        in.swiggy.dls.componentkit.scenes.datamodel.b bVar8 = eVar2.b;
        k kVar2 = eVar2.f81961a.f81954e;
        int iN2 = (kVar2 == null || (str15 = kVar2.b.f81971a) == null) ? 0 : c.N(str15, 0);
        k kVar3 = bVar5.f81954e;
        int iN3 = (kVar3 == null || (str14 = kVar3.f81973c.f81971a) == null) ? 0 : c.N(str14, 0);
        k kVar4 = bVar5.f81954e;
        d dVar3 = new d(iN, iN2, iN3, (kVar4 == null || (str13 = kVar4.f81974d.f81971a) == null) ? 0 : c.N(str13, 0));
        k kVar5 = bVar8.f81954e;
        int iN4 = (kVar5 == null || (str12 = kVar5.f81972a.f81971a) == null) ? 0 : c.N(str12, 0);
        k kVar6 = bVar8.f81954e;
        int iN5 = (kVar6 == null || (str11 = kVar6.b.f81971a) == null) ? 0 : c.N(str11, 0);
        k kVar7 = bVar8.f81954e;
        int iN6 = (kVar7 == null || (str10 = kVar7.f81973c.f81971a) == null) ? 0 : c.N(str10, 0);
        k kVar8 = bVar8.f81954e;
        d dVar4 = new d(iN4, iN5, iN6, (kVar8 == null || (str9 = kVar8.f81974d.f81971a) == null) ? 0 : c.N(str9, 0));
        k kVar9 = bVar6.f81954e;
        int iN7 = (kVar9 == null || (str8 = kVar9.f81972a.f81971a) == null) ? 0 : c.N(str8, 0);
        k kVar10 = bVar6.f81954e;
        int iN8 = (kVar10 == null || (str7 = kVar10.b.f81971a) == null) ? 0 : c.N(str7, 0);
        k kVar11 = bVar6.f81954e;
        int iN9 = (kVar11 == null || (str6 = kVar11.f81973c.f81971a) == null) ? 0 : c.N(str6, 0);
        k kVar12 = bVar6.f81954e;
        d dVar5 = new d(iN7, iN8, iN9, (kVar12 == null || (str5 = kVar12.f81974d.f81971a) == null) ? 0 : c.N(str5, 0));
        k kVar13 = bVar7.f81954e;
        int iN10 = (kVar13 == null || (str4 = kVar13.b.f81971a) == null) ? 0 : c.N(str4, 0);
        k kVar14 = bVar7.f81954e;
        int iN11 = (kVar14 == null || (str3 = kVar14.f81972a.f81971a) == null) ? 0 : c.N(str3, 0);
        k kVar15 = bVar7.f81954e;
        int iN12 = (kVar15 == null || (str2 = kVar15.f81973c.f81971a) == null) ? 0 : c.N(str2, 0);
        k kVar16 = bVar7.f81954e;
        d dVar6 = new d(iN10, iN11, iN12, (kVar16 == null || (str = kVar16.f81974d.f81971a) == null) ? 0 : c.N(str, 0));
        List list = bVar5.f81953d.f81950e.f81969a;
        if (list == null) {
            list = EmptyList.f87280a;
        }
        int[] iArrB = b(list);
        List list2 = bVar8.f81953d.f81950e.f81969a;
        if (list2 == null) {
            list2 = EmptyList.f87280a;
        }
        int[] iArrB2 = b(list2);
        List list3 = bVar6.f81953d.f81950e.f81969a;
        if (list3 == null) {
            list3 = EmptyList.f87280a;
        }
        int[] iArrB3 = b(list3);
        List list4 = bVar7.f81953d.f81950e.f81969a;
        if (list4 == null) {
            list4 = EmptyList.f87280a;
        }
        int[] iArrB4 = b(list4);
        t tVar10 = this.f81938a;
        if (tVar10 != null) {
            LinearLayout linearLayout = (LinearLayout) ((h) tVar10.f50788e).f44995d;
            Float f10 = bVar5.f81953d.b.f79598a;
            float fFloatValue5 = f10 != null ? f10.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float f11 = bVar5.f81953d.b.f79599c;
            float fFloatValue6 = f11 != null ? f11.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float f12 = bVar5.f81953d.b.b;
            float fFloatValue7 = f12 != null ? f12.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float f13 = bVar5.f81953d.b.f79600d;
            CornerRadius cornerRadius2 = new CornerRadius(Float.valueOf(fFloatValue5), Float.valueOf(fFloatValue7), Float.valueOf(fFloatValue6), Float.valueOf(f13 != null ? f13.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
            k kVar17 = bVar5.f81954e;
            dVar = dVar6;
            in.swiggy.android.listingkit.e.k(linearLayout, cornerRadius2, dVar3, GradientDrawable.Orientation.BR_TL, kVar17 != null ? kVar17.f81972a.b : 1.0f, iArrB);
        } else {
            dVar = dVar6;
        }
        t tVar11 = this.f81938a;
        if (tVar11 != null) {
            LinearLayout linearLayout2 = (LinearLayout) ((h) tVar11.f50789f).f44995d;
            Float f14 = bVar8.f81953d.b.f79598a;
            float fFloatValue8 = f14 != null ? f14.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float f15 = bVar8.f81953d.b.f79599c;
            float fFloatValue9 = f15 != null ? f15.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float f16 = bVar8.f81953d.b.b;
            float fFloatValue10 = f16 != null ? f16.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float f17 = bVar8.f81953d.b.f79600d;
            CornerRadius cornerRadius3 = new CornerRadius(Float.valueOf(fFloatValue8), Float.valueOf(fFloatValue10), Float.valueOf(fFloatValue9), Float.valueOf(f17 != null ? f17.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
            k kVar18 = bVar8.f81954e;
            dVar2 = dVar5;
            in.swiggy.android.listingkit.e.k(linearLayout2, cornerRadius3, dVar4, GradientDrawable.Orientation.BOTTOM_TOP, kVar18 != null ? kVar18.f81972a.b : 1.0f, iArrB2);
        } else {
            dVar2 = dVar5;
        }
        t tVar12 = this.f81938a;
        if (tVar12 != null) {
            LinearLayout linearLayout3 = (LinearLayout) ((h) tVar12.f50790g).f44995d;
            k kVar19 = bVar6.f81954e;
            float f18 = kVar19 != null ? kVar19.f81972a.b : 1.0f;
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.BOTTOM_TOP;
            Float f19 = bVar6.f81953d.b.f79598a;
            float fFloatValue11 = f19 != null ? f19.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float f20 = bVar6.f81953d.b.f79599c;
            float fFloatValue12 = f20 != null ? f20.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float f21 = bVar6.f81953d.b.b;
            float fFloatValue13 = f21 != null ? f21.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float f22 = bVar6.f81953d.b.f79600d;
            in.swiggy.android.listingkit.e.k(linearLayout3, new CornerRadius(Float.valueOf(fFloatValue11), Float.valueOf(fFloatValue13), Float.valueOf(fFloatValue12), Float.valueOf(f22 != null ? f22.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)), dVar2, orientation, f18, iArrB3);
        }
        t tVar13 = this.f81938a;
        if (tVar13 != null) {
            LinearLayout linearLayout4 = (LinearLayout) ((h) tVar13.f50791h).f44995d;
            Float f23 = bVar7.f81953d.b.f79598a;
            float fFloatValue14 = f23 != null ? f23.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float f24 = bVar7.f81953d.b.f79599c;
            float fFloatValue15 = f24 != null ? f24.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float f25 = bVar7.f81953d.b.b;
            float fFloatValue16 = f25 != null ? f25.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float f26 = bVar7.f81953d.b.f79600d;
            CornerRadius cornerRadius4 = new CornerRadius(Float.valueOf(fFloatValue14), Float.valueOf(fFloatValue16), Float.valueOf(fFloatValue15), Float.valueOf(f26 != null ? f26.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
            k kVar20 = bVar7.f81954e;
            in.swiggy.android.listingkit.e.k(linearLayout4, cornerRadius4, dVar, GradientDrawable.Orientation.TR_BL, kVar20 != null ? kVar20.f81972a.b : 1.0f, iArrB4);
        }
        ArrayList arrayList = new ArrayList();
        List list5 = aVar.f81950e.f81969a;
        if (list5 != null) {
            Iterator it = list5.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(c.N((String) it.next(), 0)));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            arrayList.add(arrayList.get(0));
        }
        t tVar14 = this.f81938a;
        if (tVar14 != null) {
            LinearLayout linearLayout5 = (LinearLayout) tVar14.f50792i;
            Float f27 = cornerRadius.f79598a;
            float fFloatValue17 = f27 != null ? f27.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float f28 = cornerRadius.f79599c;
            float fFloatValue18 = f28 != null ? f28.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float f29 = cornerRadius.b;
            float fFloatValue19 = f29 != null ? f29.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float f30 = cornerRadius.f79600d;
            in.swiggy.android.listingkit.e.j(linearLayout5, new CornerRadius(Float.valueOf(fFloatValue17), Float.valueOf(fFloatValue19), Float.valueOf(fFloatValue18), Float.valueOf(f30 != null ? f30.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)), CollectionsKt.D0(arrayList));
        }
    }

    private final void setSubtitle(DoTextInfoV2 subtitle) {
        t tVar;
        t tVar2 = this.f81938a;
        if (tVar2 != null) {
            DlsTextView dlsTextView = tVar2.b;
            TextStyleV2 textStyleV2 = subtitle.f79602c;
            if (textStyleV2 == null) {
                textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            }
            dlsTextView.setTextStyleV2(textStyleV2);
        }
        t tVar3 = this.f81938a;
        if (tVar3 != null) {
            tVar3.b.setTextColor(subtitle.b);
        }
        t tVar4 = this.f81938a;
        if (tVar4 != null) {
            tVar4.b.setText(subtitle.f79601a);
        }
        ThemeType themeType = this.f81941e;
        if (themeType == null || (tVar = this.f81938a) == null) {
            return;
        }
        tVar.b.C(themeType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTimerToZero$lambda$0(CountDownTimerComponent countDownTimerComponent) {
        countDownTimerComponent.getClass();
        if (countDownTimerComponent.getVisibility() != 0) {
            return;
        }
        countDownTimerComponent.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(countDownTimerComponent.getResources().getDisplayMetrics().density * 50.0f).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(countDownTimerComponent, 22)).start();
    }

    private final void setTitle(DoTextInfoV2 title) {
        t tVar;
        t tVar2 = this.f81938a;
        if (tVar2 != null) {
            DlsTextView dlsTextView = tVar2.f50786c;
            TextStyleV2 textStyleV2 = title.f79602c;
            if (textStyleV2 == null) {
                textStyleV2 = TextStyleV2.HEADER_H2_BIGGER;
            }
            dlsTextView.setTextStyleV2(textStyleV2);
        }
        t tVar3 = this.f81938a;
        if (tVar3 != null) {
            tVar3.f50786c.setTextColor(title.b);
        }
        t tVar4 = this.f81938a;
        if (tVar4 != null) {
            tVar4.f50786c.setText(title.f79601a);
        }
        ThemeType themeType = this.f81941e;
        if (themeType == null || (tVar = this.f81938a) == null) {
            return;
        }
        tVar.f50786c.C(themeType);
    }

    public final void e() {
        ThemeType themeType = this.f81941e;
        if (themeType != null) {
            t tVar = this.f81938a;
            if (tVar != null) {
                tVar.f50786c.C(themeType);
            }
            t tVar2 = this.f81938a;
            if (tVar2 != null) {
                tVar2.b.C(themeType);
            }
            t tVar3 = this.f81938a;
            if (tVar3 != null) {
                ((DLSTextSwitcher) ((h) tVar3.f50788e).f44996e).a(this.f81941e);
            }
            t tVar4 = this.f81938a;
            if (tVar4 != null) {
                ((DLSTextSwitcher) ((h) tVar4.f50788e).f44994c).a(this.f81941e);
            }
            t tVar5 = this.f81938a;
            if (tVar5 != null) {
                ((DLSTextSwitcher) ((h) tVar5.f50789f).f44996e).a(this.f81941e);
            }
            t tVar6 = this.f81938a;
            if (tVar6 != null) {
                ((DLSTextSwitcher) ((h) tVar6.f50789f).f44994c).a(this.f81941e);
            }
            t tVar7 = this.f81938a;
            if (tVar7 != null) {
                ((DLSTextSwitcher) ((h) tVar7.f50790g).f44996e).a(this.f81941e);
            }
            t tVar8 = this.f81938a;
            if (tVar8 != null) {
                ((DLSTextSwitcher) ((h) tVar8.f50790g).f44994c).a(this.f81941e);
            }
            t tVar9 = this.f81938a;
            if (tVar9 != null) {
                ((DLSTextSwitcher) ((h) tVar9.f50791h).f44994c).a(this.f81941e);
            }
            t tVar10 = this.f81938a;
            if (tVar10 != null) {
                ((DLSTextSwitcher) ((h) tVar10.f50791h).f44996e).a(this.f81941e);
            }
            t tVar11 = this.f81938a;
            if (tVar11 != null) {
                ((DlsTextView) ((h) tVar11.f50788e).b).C(themeType);
            }
            t tVar12 = this.f81938a;
            if (tVar12 != null) {
                ((DlsTextView) ((h) tVar12.f50789f).b).C(themeType);
            }
            t tVar13 = this.f81938a;
            if (tVar13 != null) {
                ((DlsTextView) ((h) tVar13.f50790g).b).C(themeType);
            }
            t tVar14 = this.f81938a;
            if (tVar14 != null) {
                ((DlsTextView) ((h) tVar14.f50791h).b).C(themeType);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f81942f || m406getDataModel() == null) {
            return;
        }
        setDataModel(m406getDataModel());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CountDownTimer countDownTimer = this.f81939c;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f81942f = false;
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        alphaAnimation.setDuration(500L);
        alphaAnimation.setFillAfter(true);
        t tVar = this.f81938a;
        if (tVar != null) {
            ((LinearLayout) tVar.f50792i).startAnimation(alphaAnimation);
        }
        t tVar2 = this.f81938a;
        if (tVar2 != null) {
            tVar2.f50786c.startAnimation(alphaAnimation);
        }
        t tVar3 = this.f81938a;
        if (tVar3 != null) {
            tVar3.b.startAnimation(alphaAnimation);
        }
    }

    public void setDataModel(f model) {
        CountDownTimerComponent countDownTimerComponent;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        List list;
        this.b = model;
        t tVar = this.f81938a;
        if (model != null) {
            in.swiggy.dls.componentkit.scenes.datamodel.c cVar = model.f81966d;
            if (tVar == null) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(i.dls_ck_dynamic_countdown_timer, (ViewGroup) this, false);
                addView(viewInflate);
                LinearLayout linearLayout3 = (LinearLayout) viewInflate;
                int i2 = in.swiggy.dls.componentkit.g.days_block;
                View viewU = com.facebook.appevents.c.u(viewInflate, i2);
                if (viewU != null) {
                    h hVarA = h.a(viewU);
                    i2 = in.swiggy.dls.componentkit.g.hours_block;
                    View viewU2 = com.facebook.appevents.c.u(viewInflate, i2);
                    if (viewU2 != null) {
                        h hVarA2 = h.a(viewU2);
                        i2 = in.swiggy.dls.componentkit.g.mins_block;
                        View viewU3 = com.facebook.appevents.c.u(viewInflate, i2);
                        if (viewU3 != null) {
                            h hVarA3 = h.a(viewU3);
                            i2 = in.swiggy.dls.componentkit.g.sec_block;
                            View viewU4 = com.facebook.appevents.c.u(viewInflate, i2);
                            if (viewU4 != null) {
                                h hVarA4 = h.a(viewU4);
                                i2 = in.swiggy.dls.componentkit.g.subtitle;
                                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i2);
                                if (dlsTextView != null) {
                                    i2 = in.swiggy.dls.componentkit.g.timer_layout;
                                    LinearLayout linearLayout4 = (LinearLayout) com.facebook.appevents.c.u(viewInflate, i2);
                                    if (linearLayout4 != null) {
                                        i2 = in.swiggy.dls.componentkit.g.title;
                                        DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i2);
                                        if (dlsTextView2 != null) {
                                            this.f81938a = new t(linearLayout3, hVarA, hVarA2, hVarA3, hVarA4, dlsTextView, linearLayout4, dlsTextView2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
                return;
            }
            e();
            Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            ArrayList arrayList = new ArrayList();
            f fVar = this.b;
            if (fVar != null && (list = fVar.f81967e.f81969a) != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(c.N((String) it.next(), 0)));
                }
            }
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    arrayList.add(arrayList.get(0));
                }
                t tVar2 = this.f81938a;
                if (tVar2 != null && (linearLayout2 = (LinearLayout) tVar2.f50787d) != null) {
                    in.swiggy.android.listingkit.e.j(linearLayout2, new CornerRadius(fValueOf, fValueOf, fValueOf, fValueOf), CollectionsKt.D0(arrayList));
                }
            }
            setCountdownTimer(model);
            TitleRenderPosition titleRenderPosition = model.f81968f;
            DoTextInfoV2 doTextInfoV2 = model.b;
            DoTextInfoV2 doTextInfoV3 = model.f81964a;
            if (titleRenderPosition == TitleRenderPosition.OVERLAY || titleRenderPosition == TitleRenderPosition.INVALID) {
                setTitle(doTextInfoV3);
                setSubtitle(doTextInfoV2);
                int length = doTextInfoV3.f79601a.length();
                t tVar3 = this.f81938a;
                if (length == 0) {
                    if (tVar3 != null) {
                        tVar3.f50786c.setVisibility(8);
                    }
                } else if (tVar3 != null) {
                    tVar3.f50786c.setVisibility(0);
                }
                int length2 = doTextInfoV2.f79601a.length();
                t tVar4 = this.f81938a;
                if (length2 == 0) {
                    if (tVar4 != null) {
                        tVar4.b.setVisibility(8);
                    }
                } else if (tVar4 != null) {
                    tVar4.b.setVisibility(0);
                }
            } else {
                t tVar5 = this.f81938a;
                if (tVar5 != null) {
                    tVar5.f50786c.setVisibility(8);
                }
                t tVar6 = this.f81938a;
                if (tVar6 != null) {
                    tVar6.b.setVisibility(8);
                }
            }
            CountDownTimer countDownTimer = this.f81939c;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.f81942f = false;
            if (cVar == null) {
                countDownTimerComponent = this;
            } else {
                long jCurrentTimeMillis = cVar.f81955a - (System.currentTimeMillis() / 1000);
                if (jCurrentTimeMillis <= 0) {
                    t tVar7 = this.f81938a;
                    if (tVar7 != null) {
                        androidx.work.impl.utils.a.f((LinearLayout) tVar7.f50792i, false);
                    }
                    countDownTimerComponent = this;
                } else {
                    this.f81942f = true;
                    countDownTimerComponent = this;
                    countDownTimerComponent.f81939c = new com.wibmo.threeds2.sdk.ui.k(jCurrentTimeMillis * 1000, countDownTimerComponent, model, 2).start();
                }
            }
        } else {
            countDownTimerComponent = this;
            if (tVar != null && (linearLayout = (LinearLayout) tVar.f50787d) != null) {
                androidx.work.impl.utils.a.f(linearLayout, false);
            }
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        alphaAnimation.setDuration(countDownTimerComponent.f81940d);
        alphaAnimation.setFillAfter(true);
        t tVar8 = countDownTimerComponent.f81938a;
        if (tVar8 != null) {
            ((LinearLayout) tVar8.f50792i).startAnimation(alphaAnimation);
        }
        t tVar9 = countDownTimerComponent.f81938a;
        if (tVar9 != null) {
            tVar9.f50786c.startAnimation(alphaAnimation);
        }
        t tVar10 = countDownTimerComponent.f81938a;
        if (tVar10 != null) {
            tVar10.b.startAnimation(alphaAnimation);
        }
    }

    public final void setImageWidth(int width1) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        } else {
            layoutParams.width = width1;
            setLayoutParams(layoutParams);
        }
    }

    public final void setTimerToZero(@NotNull f model) {
        LinearLayout linearLayout;
        model.getClass();
        in.swiggy.dls.componentkit.scenes.datamodel.c cVar = model.f81966d;
        if (cVar == null) {
            return;
        }
        e eVar = cVar.b;
        in.swiggy.dls.componentkit.scenes.datamodel.b bVar = eVar.f81963d;
        in.swiggy.dls.componentkit.scenes.datamodel.b bVar2 = eVar.f81962c;
        in.swiggy.dls.componentkit.scenes.datamodel.b bVar3 = eVar.b;
        in.swiggy.dls.componentkit.scenes.datamodel.b bVar4 = eVar.f81961a;
        t tVar = this.f81938a;
        d(tVar != null ? (DLSTextSwitcher) ((h) tVar.f50788e).f44996e : null, 0, bVar4.f81951a);
        t tVar2 = this.f81938a;
        d(tVar2 != null ? (DLSTextSwitcher) ((h) tVar2.f50788e).f44994c : null, 0, bVar4.f81951a);
        t tVar3 = this.f81938a;
        d(tVar3 != null ? (DLSTextSwitcher) ((h) tVar3.f50789f).f44996e : null, 0, bVar3.f81951a);
        t tVar4 = this.f81938a;
        d(tVar4 != null ? (DLSTextSwitcher) ((h) tVar4.f50789f).f44994c : null, 0, bVar3.f81951a);
        t tVar5 = this.f81938a;
        d(tVar5 != null ? (DLSTextSwitcher) ((h) tVar5.f50790g).f44996e : null, 0, bVar2.f81951a);
        t tVar6 = this.f81938a;
        d(tVar6 != null ? (DLSTextSwitcher) ((h) tVar6.f50790g).f44994c : null, 0, bVar2.f81951a);
        t tVar7 = this.f81938a;
        d(tVar7 != null ? (DLSTextSwitcher) ((h) tVar7.f50791h).f44996e : null, 0, bVar.f81951a);
        t tVar8 = this.f81938a;
        d(tVar8 != null ? (DLSTextSwitcher) ((h) tVar8.f50791h).f44994c : null, 0, bVar.f81951a);
        t tVar9 = this.f81938a;
        if (tVar9 == null || (linearLayout = (LinearLayout) tVar9.f50787d) == null) {
            return;
        }
        linearLayout.postDelayed(new in.swiggy.android.widget.multisizemxn.item.e(this, 13), 4000L);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public f m406getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CountDownTimerComponent(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ CountDownTimerComponent(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
