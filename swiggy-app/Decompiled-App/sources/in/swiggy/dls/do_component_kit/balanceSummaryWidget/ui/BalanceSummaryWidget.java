package in.swiggy.dls.do_component_kit.balanceSummaryWidget.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.k2;
import androidx.core.view.o0;
import androidx.core.view.p0;
import androidx.core.view.x0;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import com.facebook.appevents.c;
import com.google.android.exoplayer2.ui.m0;
import com.google.android.material.tabs.j;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.nux.databinding.a0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.databinding.g;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import in.swiggy.dls.do_component_kit.d;
import in.swiggy.dls.do_component_kit.f;
import in.swiggy.dls.do_component_kit.k;
import in.swiggy.dls.do_component_kit.view.DashedLineView;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00020\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u0014¨\u0006\u001a"}, d2 = {"Lin/swiggy/dls/do_component_kit/balanceSummaryWidget/ui/BalanceSummaryWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/balanceSummaryWidget/datamodel/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/balanceSummaryWidget/datamodel/a;", "Lkotlin/Function1;", "", "", "listener", "setOnHeightChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "model", "setDataModel", "(Lin/swiggy/dls/do_component_kit/balanceSummaryWidget/datamodel/a;)V", "getXOffsetForTooltip", "()I", "dataModel", "setupVideoGuideCta", "setupDineCashInfoCard", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BalanceSummaryWidget extends ConstraintLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f82367f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f82368a;
    public in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PopupWindow f82369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function1 f82370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f82371e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BalanceSummaryWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        View viewInflate = LayoutInflater.from(context).inflate(in.swiggy.dls.do_component_kit.g.dls_ck_balance_summary_widget, (ViewGroup) this, false);
        addView(viewInflate);
        int i2 = f.balance_amount;
        DlsTextView dlsTextView = (DlsTextView) c.u(viewInflate, i2);
        if (dlsTextView != null) {
            i2 = f.balance_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) c.u(viewInflate, i2);
            if (appCompatImageView != null) {
                i2 = f.collapse_chevron;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) c.u(viewInflate, i2);
                if (appCompatImageView2 != null) {
                    i2 = f.dine_cash_info_card;
                    CardContainer cardContainer = (CardContainer) c.u(viewInflate, i2);
                    if (cardContainer != null) {
                        i2 = f.dine_cash_info_card_content;
                        if (((ConstraintLayout) c.u(viewInflate, i2)) != null) {
                            i2 = f.dine_cash_info_title;
                            DlsTextView dlsTextView2 = (DlsTextView) c.u(viewInflate, i2);
                            if (dlsTextView2 != null) {
                                i2 = f.expandable_content;
                                LinearLayout linearLayout = (LinearLayout) c.u(viewInflate, i2);
                                if (linearLayout != null) {
                                    i2 = f.footer_text;
                                    DlsTextView dlsTextView3 = (DlsTextView) c.u(viewInflate, i2);
                                    if (dlsTextView3 != null) {
                                        i2 = f.header_text;
                                        DlsTextView dlsTextView4 = (DlsTextView) c.u(viewInflate, i2);
                                        if (dlsTextView4 != null) {
                                            i2 = f.info_banner;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) c.u(viewInflate, i2);
                                            if (constraintLayout != null) {
                                                i2 = f.info_card_header;
                                                LinearLayout linearLayout2 = (LinearLayout) c.u(viewInflate, i2);
                                                if (linearLayout2 != null) {
                                                    i2 = f.info_icon;
                                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) c.u(viewInflate, i2);
                                                    if (appCompatImageView3 != null) {
                                                        i2 = f.info_text;
                                                        DlsTextView dlsTextView5 = (DlsTextView) c.u(viewInflate, i2);
                                                        if (dlsTextView5 != null) {
                                                            i2 = f.steps_container;
                                                            LinearLayout linearLayout3 = (LinearLayout) c.u(viewInflate, i2);
                                                            if (linearLayout3 != null) {
                                                                i2 = f.video_guide_cta;
                                                                LinearLayout linearLayout4 = (LinearLayout) c.u(viewInflate, i2);
                                                                if (linearLayout4 != null) {
                                                                    i2 = f.video_guide_icon;
                                                                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) c.u(viewInflate, i2);
                                                                    if (appCompatImageView4 != null) {
                                                                        i2 = f.video_guide_text;
                                                                        DlsTextView dlsTextView6 = (DlsTextView) c.u(viewInflate, i2);
                                                                        if (dlsTextView6 != null) {
                                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) viewInflate;
                                                                            g gVar = new g(constraintLayout2, dlsTextView, appCompatImageView, appCompatImageView2, cardContainer, dlsTextView2, linearLayout, dlsTextView3, dlsTextView4, constraintLayout, linearLayout2, appCompatImageView3, dlsTextView5, linearLayout3, linearLayout4, appCompatImageView4, dlsTextView6);
                                                                            this.f82368a = gVar;
                                                                            this.f82371e = new a(this, gVar, new in.swiggy.dls.componentkit.orderitemcard.ui.c(this, 4));
                                                                            in.swiggy.android.widget_item_dinersone_restaurant_kit.c cVar = new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(this, 16);
                                                                            WeakHashMap weakHashMap = x0.f10008a;
                                                                            o0.m(constraintLayout2, cVar);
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
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        throw null;
    }

    private final int getXOffsetForTooltip() {
        return getResources().getDimensionPixelSize(d.dls_ck_dimen_16dp);
    }

    public static void l(final BalanceSummaryWidget balanceSummaryWidget, ImageView imageView, in.swiggy.dls.common_component_kit.model.tooltip.a aVar) {
        if (imageView.isAttachedToWindow()) {
            PopupWindow popupWindow = balanceSummaryWidget.f82369c;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(balanceSummaryWidget.getContext());
            int i2 = in.swiggy.dls.do_component_kit.databinding.b.A;
            DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
            in.swiggy.dls.do_component_kit.databinding.b bVar = (in.swiggy.dls.do_component_kit.databinding.b) z.s(layoutInflaterFrom, in.swiggy.dls.do_component_kit.g.dls_ck_balance_summary_step_tooltip, null, false, null);
            bVar.getClass();
            DlsTextView dlsTextView = bVar.y;
            View view = bVar.f10142e;
            AppCompatImageView appCompatImageView = bVar.z;
            dlsTextView.getClass();
            n(dlsTextView, aVar.f79709a);
            CardThemeColor cardThemeColor = CardThemeColor.COLOR_BACKGROUND_PRIMARY_INVERSE;
            bVar.w.setDataModel(new in.swiggy.android.dls.cardcontainer.a(l.b, new in.swiggy.android.dls.cardcontainer.d(d.dls_ck_dimen_16dp), in.swiggy.android.dls.cardcontainer.h.f44054a, cardThemeColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
            Context context = balanceSummaryWidget.getContext();
            context.getClass();
            appCompatImageView.setImageTintList(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context, cardThemeColor.getColorAttr())));
            final PopupWindow popupWindow2 = new PopupWindow(view, -2, -2);
            popupWindow2.setFocusable(true);
            popupWindow2.setOutsideTouchable(true);
            popupWindow2.setBackgroundDrawable(new ColorDrawable(0));
            popupWindow2.setElevation(balanceSummaryWidget.getResources().getDimension(d.dls_ck_dimen_4dp));
            popupWindow2.setAnimationStyle(k.DlsCkFadeInFadeOutAnimation);
            balanceSummaryWidget.f82369c = popupWindow2;
            popupWindow2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: in.swiggy.dls.do_component_kit.balanceSummaryWidget.ui.b
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    PopupWindow popupWindow3 = popupWindow2;
                    BalanceSummaryWidget balanceSummaryWidget2 = this.f82379a;
                    if (balanceSummaryWidget2.f82369c == popupWindow3) {
                        balanceSummaryWidget2.f82369c = null;
                    }
                }
            });
            bVar.x.setOnClickListener(new in.swiggy.android.dodigitalmenu.bindings.b(popupWindow2, 1));
            view.getClass();
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new j(7, (Object) imageView, (Object) bVar));
            } else {
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr);
                imageView.getLocationOnScreen(iArr2);
                float width = appCompatImageView.getWidth() / 2.0f;
                appCompatImageView.setTranslationX((r.c(((imageView.getWidth() / 2.0f) + iArr2[0]) - iArr[0], width, view.getWidth() - width) - appCompatImageView.getLeft()) - width);
            }
            try {
                Context context2 = balanceSummaryWidget.getContext();
                context2.getClass();
                Activity activityD = in.swiggy.android.nux.fragments.b.D(context2);
                if (activityD == null || activityD.isFinishing() || activityD.isDestroyed()) {
                    popupWindow2.dismiss();
                    return;
                }
                View rootView = imageView.getRootView();
                int xOffsetForTooltip = balanceSummaryWidget.getXOffsetForTooltip();
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                imageView.getLocationOnScreen(iArr3);
                imageView.getRootView().getLocationOnScreen(iArr4);
                popupWindow2.showAtLocation(rootView, 8388661, xOffsetForTooltip, imageView.getHeight() + (iArr3[1] - iArr4[1]));
            } catch (Exception e2) {
                popupWindow2.dismiss();
                FirebaseCrashlytics.getInstance().recordException(e2);
            }
        }
    }

    public static void n(DlsTextView dlsTextView, DoTextInfoV2 doTextInfoV2) {
        String str = doTextInfoV2 != null ? doTextInfoV2.f79601a : null;
        if (str == null || StringsKt.T(str)) {
            in.swiggy.android.nux.fragments.b.P(dlsTextView, false);
        } else {
            in.swiggy.android.nux.fragments.b.n0(dlsTextView, false);
            androidx.compose.ui.contentcapture.b.j(dlsTextView, doTextInfoV2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    private final void setupDineCashInfoCard(in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel.a dataModel) {
        String str;
        boolean z;
        String str2 = dataModel.f82356f.f79601a;
        if ((str2 == null || StringsKt.T(str2)) && dataModel.f82359i.isEmpty() && ((str = dataModel.f82361k.f79601a) == null || StringsKt.T(str))) {
            DoTextInfoV2 doTextInfoV2 = dataModel.f82357g;
            String str3 = doTextInfoV2 != null ? doTextInfoV2.f79601a : null;
            if (str3 == null || StringsKt.T(str3)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        ((CardContainer) this.f82368a.f80488m).setVisibility(z ? 0 : 8);
    }

    private final void setupVideoGuideCta(in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel.a dataModel) {
        DoTextInfoV2 doTextInfoV2 = dataModel.f82357g;
        String str = doTextInfoV2 != null ? doTextInfoV2.f79601a : null;
        g gVar = this.f82368a;
        if (str == null || StringsKt.T(str)) {
            ((LinearLayout) gVar.p).setVisibility(8);
            ((LinearLayout) gVar.p).setOnClickListener(null);
            return;
        }
        ViewGroup.LayoutParams layoutParams = ((DlsTextView) gVar.r).getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(dataModel.f82358h != null ? getResources().getDimensionPixelSize(d.dls_ck_dimen_4dp) : 0);
            ((DlsTextView) gVar.r).setLayoutParams(marginLayoutParams);
        }
        ((LinearLayout) gVar.p).setOnClickListener(new q(dataModel, 11));
    }

    public final void m() {
        int i2;
        androidx.core.graphics.c cVarG;
        androidx.core.graphics.c cVarG2;
        ConstraintLayout constraintLayout = this.f82368a.b;
        constraintLayout.getClass();
        int dimensionPixelSize = getResources().getDimensionPixelSize(d.dls_ck_dimen_16dp);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(d.dls_ck_dimen_16dp);
        getResources().getDimensionPixelSize(d.dls_ck_dimen_16dp);
        WeakHashMap weakHashMap = x0.f10008a;
        k2 k2VarA = p0.a(this);
        if (k2VarA == null || (cVarG2 = k2VarA.f9964a.g(1)) == null) {
            k2 k2VarA2 = p0.a(constraintLayout);
            i2 = (k2VarA2 == null || (cVarG = k2VarA2.f9964a.g(1)) == null) ? 0 : cVarG.b;
        } else {
            i2 = cVarG2.b;
        }
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(d.dls_ck_balance_summary_overlay_content_gap) + getResources().getDimensionPixelSize(d.dls_ck_balance_summary_overlay_back_button_size) + getResources().getDimensionPixelSize(d.dls_ck_balance_summary_overlay_back_button_top_margin) + i2;
        if (constraintLayout.getPaddingTop() != dimensionPixelSize3) {
            constraintLayout.setPaddingRelative(dimensionPixelSize, dimensionPixelSize3, dimensionPixelSize, dimensionPixelSize2);
        }
    }

    public final void o(e eVar, ImageView imageView) {
        int dimensionPixelSize;
        String str = eVar != null ? eVar.f45173a : null;
        if (str == null || StringsKt.T(str)) {
            in.swiggy.android.nux.fragments.b.P(imageView, false);
            return;
        }
        int id = imageView.getId();
        if (id == f.balance_icon) {
            dimensionPixelSize = getResources().getDimensionPixelSize(d.dls_ck_offer_widget_dimen_28dp);
        } else {
            dimensionPixelSize = id == f.video_guide_icon ? getResources().getDimensionPixelSize(d.dls_ck_dimen_12dp) : getResources().getDimensionPixelSize(d.dls_ck_dimen_16dp);
        }
        String strB = eVar.b.b(dimensionPixelSize, dimensionPixelSize, str);
        in.swiggy.android.nux.fragments.b.n0(imageView, false);
        eVar.f45174c.a(strB, imageView, new a0(imageView, 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
        a aVar = this.f82371e;
        if (aVar.f82375e != null) {
            aVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        a aVar = this.f82371e;
        aVar.f82374d.b();
        aVar.a();
        PopupWindow popupWindow = this.f82369c;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.f82369c = null;
        ((LinearLayout) this.f82368a.p).setOnClickListener(null);
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0154  */
    /* JADX WARN: Code duplicated, block: B:80:0x0235  */
    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel.a model) throws Exception {
        boolean z;
        m0 m0Var;
        Drawable drawableMutate;
        DoTextInfoV2 doTextInfoV2;
        String str;
        model.getClass();
        a aVar = this.f82371e;
        aVar.f82374d.b();
        aVar.a();
        PopupWindow popupWindow = this.f82369c;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.b = model;
        g gVar = this.f82368a;
        n(gVar.f80482g, model.f82352a);
        n(gVar.f80478c, model.b);
        n(gVar.f80481f, model.f82361k);
        DlsTextView dlsTextView = gVar.f80485j;
        DoTextInfoV2 doTextInfoV3 = model.f82354d;
        n(dlsTextView, doTextInfoV3);
        DlsTextView dlsTextView2 = gVar.f80479d;
        DoTextInfoV2 doTextInfoV4 = model.f82356f;
        n(dlsTextView2, doTextInfoV4);
        n((DlsTextView) gVar.r, model.f82357g);
        o(model.f82353c, (AppCompatImageView) gVar.f80486k);
        e eVar = model.f82355e;
        o(eVar, gVar.n);
        o(model.f82358h, (AppCompatImageView) gVar.q);
        String str2 = doTextInfoV3.f79601a;
        boolean z2 = false;
        gVar.f80483h.setVisibility((str2 != null && !StringsKt.T(str2)) || eVar != null ? 0 : 8);
        ((CardContainer) gVar.f80488m).setDataModel(new in.swiggy.android.dls.cardcontainer.a(l.b, in.swiggy.android.dls.cardcontainer.f.n, in.swiggy.android.dls.cardcontainer.h.f44054a, CardThemeColor.COLOR_BACKGROUND_PRIMARY, 1.0f, false, 32));
        List list = model.f82359i;
        LinearLayout linearLayout = (LinearLayout) gVar.o;
        linearLayout.removeAllViews();
        if (list.isEmpty()) {
            in.swiggy.android.nux.fragments.b.P(linearLayout, false);
        } else {
            in.swiggy.android.nux.fragments.b.n0(linearLayout, false);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel.b bVar = (in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel.b) next;
                View viewInflate = layoutInflaterFrom.inflate(in.swiggy.dls.do_component_kit.g.dls_ck_balance_summary_step_item, linearLayout, z2);
                DlsTextView dlsTextView3 = (DlsTextView) viewInflate.findViewById(f.step_text);
                DlsTextView dlsTextView4 = (DlsTextView) viewInflate.findViewById(f.step_subtext);
                View viewFindViewById = viewInflate.findViewById(f.step_dot);
                ImageView imageView = (ImageView) viewInflate.findViewById(f.tooltip_icon);
                List list2 = list;
                DashedLineView dashedLineView = (DashedLineView) viewInflate.findViewById(f.step_connector_top);
                LayoutInflater layoutInflater = layoutInflaterFrom;
                DashedLineView dashedLineView2 = (DashedLineView) viewInflate.findViewById(f.step_connector_bottom);
                dlsTextView3.getClass();
                Iterator it2 = it;
                DoTextInfoV2 doTextInfoV5 = bVar.f82364a;
                e eVar2 = bVar.f82366d;
                androidx.compose.ui.contentcapture.b.j(dlsTextView3, doTextInfoV5);
                dlsTextView4.getClass();
                n(dlsTextView4, bVar.b);
                imageView.getClass();
                o(eVar2, imageView);
                in.swiggy.dls.common_component_kit.model.tooltip.a aVar2 = bVar.f82365c;
                String str3 = (aVar2 == null || (doTextInfoV2 = aVar2.f79709a) == null) ? null : doTextInfoV2.f79601a;
                if (str3 == null || StringsKt.T(str3)) {
                    z = false;
                } else {
                    String str4 = eVar2 != null ? eVar2.f45173a : null;
                    if (str4 == null || StringsKt.T(str4)) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                imageView.setVisibility(z ? 0 : 8);
                DoTextInfoV2 doTextInfoV6 = doTextInfoV4;
                dlsTextView3.setPaddingRelative(dlsTextView3.getPaddingStart(), dlsTextView3.getPaddingTop(), z ? getResources().getDimensionPixelSize(d.dls_ck_dimen_20dp) : 0, dlsTextView3.getPaddingBottom());
                if (z != 0) {
                    Object parent = dlsTextView3.getParent();
                    View view = parent instanceof View ? (View) parent : null;
                    if (view != null) {
                        if (!view.isLaidOut() || view.isLayoutRequested()) {
                            view.addOnLayoutChangeListener(new androidx.viewpager2.adapter.a(5, dlsTextView3, this, imageView));
                        } else {
                            Layout layout = dlsTextView3.getLayout();
                            if (layout != null) {
                                int lineCount = layout.getLineCount();
                                Integer numValueOf = Integer.valueOf(lineCount);
                                if (lineCount <= 0) {
                                    numValueOf = null;
                                }
                                if (numValueOf != null) {
                                    int iIntValue = numValueOf.intValue() - 1;
                                    float lineRight = layout.getLineRight(iIntValue) + dlsTextView3.getCompoundPaddingLeft() + getResources().getDimensionPixelSize(d.dls_ck_dimen_4dp);
                                    int lineTop = layout.getLineTop(iIntValue) + dlsTextView3.getExtendedPaddingTop();
                                    float lineBottom = ((((layout.getLineBottom(iIntValue) + dlsTextView3.getExtendedPaddingTop()) - lineTop) - imageView.getHeight()) / 2.0f) + lineTop;
                                    imageView.setTranslationX(lineRight - (imageView.getLeft() - dlsTextView3.getLeft()));
                                    imageView.setTranslationY(lineBottom - (imageView.getTop() - dlsTextView3.getTop()));
                                }
                            }
                        }
                    }
                }
                if (aVar2 == null) {
                    m0Var = null;
                } else {
                    in.swiggy.dls.common_component_kit.model.tooltip.a aVar3 = z ? aVar2 : null;
                    if (aVar3 != null) {
                        m0Var = new m0(10, this, imageView, aVar3);
                    } else {
                        m0Var = null;
                    }
                }
                imageView.setOnClickListener(m0Var);
                viewFindViewById.getClass();
                Drawable background = viewFindViewById.getBackground();
                if (background != null && (drawableMutate = background.mutate()) != null) {
                    drawableMutate.setTint(Color.parseColor("#43957C"));
                    viewFindViewById.setBackground(drawableMutate);
                }
                dashedLineView.getClass();
                dashedLineView.setVisibility(i2 != 0 ? 0 : 8);
                dashedLineView2.getClass();
                dashedLineView2.setVisibility(i2 != list2.size() + (-1) ? 0 : 8);
                if (i2 == list2.size() - 1) {
                    ViewGroup.LayoutParams layoutParams = dlsTextView4.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.bottomMargin = 0;
                        dlsTextView4.setLayoutParams(marginLayoutParams);
                    }
                }
                linearLayout.addView(viewInflate);
                list = list2;
                layoutInflaterFrom = layoutInflater;
                it = it2;
                i2 = i3;
                doTextInfoV4 = doTextInfoV6;
                z2 = false;
            }
        }
        DoTextInfoV2 doTextInfoV7 = doTextInfoV4;
        setupVideoGuideCta(model);
        setupDineCashInfoCard(model);
        boolean z3 = aVar.f82376f && aVar.f82377g;
        aVar.f82374d.b();
        aVar.f82375e = model;
        boolean z4 = model.f82362l;
        boolean z5 = model.f82363m;
        boolean z6 = z4 && (str = doTextInfoV7.f79601a) != null && !StringsKt.T(str) && a.b(model);
        aVar.f82376f = z6;
        if (z6) {
            if (!Intrinsics.e(aVar.f82378h, Boolean.valueOf(z5))) {
                aVar.f82377g = z5;
            }
            aVar.f82378h = Boolean.valueOf(z5);
            aVar.a();
            aVar.c(true);
            aVar.d(z3);
        } else {
            aVar.f82377g = false;
            aVar.f82378h = null;
            aVar.a();
            aVar.c(false);
            aVar.d(z3);
        }
        m();
    }

    public final void setOnHeightChangeListener(Function1<? super Integer, Unit> listener) {
        this.f82370d = listener;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel.a m423getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BalanceSummaryWidget(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ BalanceSummaryWidget(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
