package in.swiggy.dls.do_component_kit.vouchercard.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.Html;
import android.text.Layout;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.h;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonsui.swipeslider.SwipeSliderView;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.composer.common.m;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.dish.compose.factory.j;
import in.swiggy.android.widget_instamart_item.databinding.b0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.ExpiryTimerDataModel;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.BuyDealTncWidget;
import in.swiggy.dls.do_component_kit.databinding.o;
import in.swiggy.dls.do_component_kit.expirytimer.ui.ExpiryTimerView;
import in.swiggy.dls.do_component_kit.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u000fJ\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001b\u0010\u000fJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u001c\u0010\u000fR(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u000f¨\u0006!"}, d2 = {"Lin/swiggy/dls/do_component_kit/vouchercard/ui/DetailHalfCardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/vouchercard/datamodel/e;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/vouchercard/datamodel/e;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/vouchercard/datamodel/e;)V", "dataModel", "setupRightSideImage", "setupRedeemSwipeSlider", "setupHeroImage", "setupDietaryAndDishInfo", "setupPricing", "setupExpiryTimerOrBadge", "setupBadge", "setupTncList", "setupOutletInfo", "setupAddButton", "setupBottomButtonClickListeners", "setupExpandableTextSection", "value", "b", "Lin/swiggy/dls/do_component_kit/vouchercard/datamodel/e;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DetailHalfCardView extends ConstraintLayout {
    public static final /* synthetic */ int t = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f83324a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public in.swiggy.dls.do_component_kit.vouchercard.datamodel.e model;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f83325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f83326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f83327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f83328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f83329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f83330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f83331i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f83332j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public m f83333k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ObservableInt f83334l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ObservableField f83335m;
    public ObservableField n;
    public ObservableField o;
    public ObservableField p;
    public ObservableBoolean q;
    public ObservableBoolean r;
    public final in.swiggy.dls.componentkit.view.recycler.c s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailHalfCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        o oVar = (o) h.d(LayoutInflater.from(context), g.dls_ck_detail_half_card, this, true, null);
        ViewGroup.LayoutParams layoutParams = oVar.D.getLayoutParams();
        androidx.constraintlayout.widget.e eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
        if (eVar != null) {
            ((ViewGroup.MarginLayoutParams) eVar).width = 0;
            ((ViewGroup.MarginLayoutParams) eVar).height = -2;
            eVar.f9453i = 0;
            eVar.t = 0;
            eVar.v = 0;
            oVar.D.setLayoutParams(eVar);
        }
        this.f83324a = oVar;
        this.s = new in.swiggy.dls.componentkit.view.recycler.c(3);
    }

    public static void n(View view, String str) {
        ColorStateList colorStateListValueOf;
        if (in.swiggy.android.dlsutils.e.i(str)) {
            Context context = view.getContext();
            context.getClass();
            colorStateListValueOf = ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dlsutils.e.f(str, "button_background_primary")));
        } else {
            colorStateListValueOf = null;
        }
        view.setBackgroundTintList(colorStateListValueOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setModel(in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar) {
        this.model = eVar;
        if (eVar != null) {
            boolean z = eVar.N;
            ObservableInt observableInt = eVar.D;
            Object[] objArr = 0;
            this.f83325c = false;
            this.f83326d = false;
            int i2 = 1;
            o oVar = this.f83324a;
            if (z) {
                in.swiggy.android.dls.databinding.h hVar = oVar.J;
                DlsTextView dlsTextView = oVar.V;
                DlsTextView dlsTextView2 = oVar.M;
                ((ConstraintLayout) hVar.f44995d).setVisibility(8);
                dlsTextView.getClass();
                in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar2 = this.model;
                androidx.compose.ui.contentcapture.b.j(dlsTextView, eVar2 != null ? eVar2.f83315e : null);
                oVar.S.setVisibility(0);
                oVar.H.setVisibility(0);
                dlsTextView.setVisibility(0);
                dlsTextView2.setVisibility(0);
                dlsTextView2.setMaxLines(Integer.MAX_VALUE);
                in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar3 = this.model;
                androidx.compose.ui.contentcapture.b.j(dlsTextView2, eVar3 != null ? eVar3.t : null);
                oVar.W.setVisibility(8);
                oVar.O.setVisibility(8);
                oVar.w.setVisibility(8);
                oVar.T.setVisibility(8);
                oVar.N.f79027d.setVisibility(8);
                oVar.B.setVisibility(8);
            } else {
                oVar.S.setVisibility(8);
                oVar.H.setVisibility(8);
                oVar.V.setVisibility(8);
                oVar.Q.setVisibility(8);
                oVar.M.setVisibility(8);
                setupExpandableTextSection(this.model);
            }
            t();
            setupHeroImage(eVar);
            setupRightSideImage(eVar);
            setupDietaryAndDishInfo(eVar);
            setupPricing(eVar);
            setupExpiryTimerOrBadge(eVar);
            setupTncList(eVar);
            setupOutletInfo(eVar);
            setupAddButton(eVar);
            setupBottomButtonClickListeners(eVar);
            setupRedeemSwipeSlider(eVar);
            this.f83334l = observableInt;
            e eVar4 = new e(this, objArr == true ? 1 : 0);
            this.f83327e = eVar4;
            if (observableInt != null) {
                observableInt.z(eVar4);
            }
            ObservableField observableField = eVar.E;
            this.f83335m = observableField;
            e eVar5 = new e(this, 2);
            this.f83328f = eVar5;
            if (observableField != null) {
                observableField.z(eVar5);
            }
            ObservableField observableField2 = eVar.F;
            this.n = observableField2;
            e eVar6 = new e(this, 3);
            this.f83329g = eVar6;
            if (observableField2 != null) {
                observableField2.z(eVar6);
            }
            ObservableField observableField3 = eVar.G;
            this.o = observableField3;
            e eVar7 = new e(this, 4);
            this.f83330h = eVar7;
            if (observableField3 != null) {
                observableField3.z(eVar7);
            }
            ObservableField observableField4 = eVar.H;
            this.p = observableField4;
            e eVar8 = new e(this, 5);
            this.f83331i = eVar8;
            if (observableField4 != null) {
                observableField4.z(eVar8);
            }
            if (z) {
                ObservableBoolean observableBoolean = eVar.T;
                this.q = observableBoolean;
                e eVar9 = new e(this, i2);
                this.f83332j = eVar9;
                if (observableBoolean != null) {
                    observableBoolean.z(eVar9);
                }
                ObservableBoolean observableBoolean2 = eVar.U;
                this.r = observableBoolean2;
                m mVar = new m(24, this, eVar);
                this.f83333k = mVar;
                if (observableBoolean2 != null) {
                    observableBoolean2.z(mVar);
                }
            }
            if (eVar.f83312a.equals(Boolean.TRUE)) {
                p(eVar.C);
            } else if (!z) {
                u(observableInt != null ? observableInt.b : eVar.f83318h);
            }
            FrameLayout frameLayout = oVar.Q;
            frameLayout.getClass();
            m(frameLayout.getVisibility() == 0);
            oVar.Q.post(new c(this, i2));
        }
    }

    private final void setupAddButton(in.swiggy.dls.do_component_kit.vouchercard.datamodel.e dataModel) {
        ObservableInt observableInt = dataModel.D;
        this.f83324a.w.setDataModel(new in.swiggy.android.dls.addbutton.g(dataModel.f83321k, new a(dataModel, 0), new a(dataModel, 1), new in.swiggy.android.widget.stackedDiscovery.utils.b(16), null, observableInt != null ? observableInt.b : dataModel.f83318h, null, null, null, AddItemButtonV2Variant.DEFAULT, null, null, null, null, null, null, null, 261056));
    }

    private final void setupBadge(in.swiggy.dls.do_component_kit.vouchercard.datamodel.e dataModel) {
        o oVar = this.f83324a;
        LinearLayout linearLayout = oVar.y;
        linearLayout.getClass();
        linearLayout.setVisibility(0);
        in.swiggy.android.dls.imageloading.e eVar = dataModel.r;
        AppCompatImageView appCompatImageView = oVar.z;
        appCompatImageView.getClass();
        String str = eVar != null ? eVar.f45173a : null;
        if (str == null || !(!StringsKt.T(str))) {
            appCompatImageView.setVisibility(8);
        } else {
            eVar.f45174c.a(eVar.b.b(-1, -1, eVar.f45173a), appCompatImageView, this.s);
        }
        DlsTextView dlsTextView = oVar.A;
        dlsTextView.getClass();
        androidx.compose.ui.contentcapture.b.j(dlsTextView, dataModel.p);
        LinearLayout linearLayout2 = oVar.y;
        linearLayout2.getClass();
        n(linearLayout2, dataModel.q);
    }

    private final void setupBottomButtonClickListeners(in.swiggy.dls.do_component_kit.vouchercard.datamodel.e dataModel) {
        o oVar = this.f83324a;
        oVar.x.setOnClickListener(new b(dataModel, 1));
        oVar.C.setOnClickListener(new b(dataModel, 2));
    }

    private final void setupDietaryAndDishInfo(in.swiggy.dls.do_component_kit.vouchercard.datamodel.e dataModel) {
        Integer numValueOf;
        Boolean bool = dataModel.f83323m;
        Boolean bool2 = dataModel.n;
        Boolean bool3 = Boolean.TRUE;
        if (bool.equals(bool3)) {
            numValueOf = Integer.valueOf(i.dls_ic_veg_12dp);
        } else {
            numValueOf = bool2.equals(bool3) ? Integer.valueOf(i.dls_ic_non_veg_12dp) : null;
        }
        o oVar = this.f83324a;
        AppCompatImageView appCompatImageView = oVar.F;
        appCompatImageView.getClass();
        appCompatImageView.setVisibility(numValueOf != null ? 0 : 8);
        if (numValueOf != null) {
            AppCompatImageView appCompatImageView2 = oVar.F;
            appCompatImageView2.getClass();
            appCompatImageView2.setImageResource(numValueOf.intValue());
        }
        DlsTextView dlsTextView = oVar.I;
        dlsTextView.getClass();
        androidx.compose.ui.contentcapture.b.j(dlsTextView, dataModel.f83315e);
    }

    private final void setupExpandableTextSection(in.swiggy.dls.do_component_kit.vouchercard.datamodel.e dataModel) {
        in.swiggy.android.dls.databinding.h hVar = this.f83324a.J;
        hVar.getClass();
        ConstraintLayout constraintLayout = (ConstraintLayout) hVar.f44995d;
        Spanned spannedFromHtml = null;
        DoTextInfoV2 doTextInfoV2 = dataModel != null ? dataModel.t : null;
        String str = doTextInfoV2 != null ? doTextInfoV2.f79601a : null;
        if (str != null) {
            try {
                spannedFromHtml = Html.fromHtml(x.t(str, "<li>", "<li>&nbsp;", false), 0);
            } catch (Exception unused) {
            }
        }
        if (doTextInfoV2 == null || str == null || StringsKt.T(str) || spannedFromHtml == null || spannedFromHtml.length() == 0) {
            constraintLayout.setVisibility(8);
            return;
        }
        DlsTextView dlsTextView = (DlsTextView) hVar.f44994c;
        DlsTextView dlsTextView2 = (DlsTextView) hVar.b;
        constraintLayout.setVisibility(0);
        dlsTextView2.setTextColor(doTextInfoV2.b);
        TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
        if (textStyleV2 != null) {
            dlsTextView2.setTextStyleV2(textStyleV2);
        }
        dlsTextView2.setMaxLines(Integer.MAX_VALUE);
        dlsTextView2.setText(spannedFromHtml);
        ((View) hVar.f44996e).setVisibility(8);
        dlsTextView.setVisibility(8);
        dlsTextView.setOnClickListener(new q(this, 19));
        dlsTextView2.post(new in.swiggy.android.splashrevamped.helper.e(28, hVar, this));
    }

    private final void setupExpiryTimerOrBadge(in.swiggy.dls.do_component_kit.vouchercard.datamodel.e dataModel) {
        ExpiryTimerDataModel expiryTimerDataModel = dataModel.f83322l;
        boolean zE = Intrinsics.e(expiryTimerDataModel.f79608f, Boolean.TRUE);
        o oVar = this.f83324a;
        if (zE) {
            expiryTimerDataModel.f79609g = new in.swiggy.dls.componentkit.searchbar.hint.c(7, this, dataModel.C);
            ExpiryTimerView expiryTimerView = oVar.K;
            expiryTimerView.getClass();
            expiryTimerView.setVisibility(0);
            expiryTimerView.setExpiryTimerDataModel(expiryTimerDataModel);
            n(expiryTimerView, null);
            return;
        }
        String str = dataModel.p.f79601a;
        if (str != null && str.length() != 0) {
            setupBadge(dataModel);
            return;
        }
        LinearLayout linearLayout = oVar.y;
        linearLayout.getClass();
        linearLayout.setVisibility(8);
        ExpiryTimerView expiryTimerView2 = oVar.K;
        expiryTimerView2.getClass();
        expiryTimerView2.setVisibility(8);
    }

    private final void setupHeroImage(in.swiggy.dls.do_component_kit.vouchercard.datamodel.e dataModel) {
        ImageCard imageCard = this.f83324a.L;
        imageCard.setPlaceholder(com.bumptech.glide.e.q(imageCard.getContext(), dataModel.V ? in.swiggy.dls.do_component_kit.e.dls_ck_dinecash_detail_placeholder_dark : in.swiggy.android.commonsui.ui.h.red_placeholder));
        in.swiggy.android.dls.imageloading.e eVar = dataModel.f83317g;
        if (eVar != null) {
            String str = eVar.f45173a;
            in.swiggy.android.dls.imageloading.h hVar = eVar.b;
            in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
            o6.w(imageCard, gVar, hVar.b(j4.d(imageCard, gVar, hVar, str).height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release());
        }
        imageCard.setShouldGrayscale(dataModel.f83312a.equals(Boolean.TRUE));
    }

    private final void setupOutletInfo(in.swiggy.dls.do_component_kit.vouchercard.datamodel.e dataModel) {
        in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar = this.model;
        o oVar = this.f83324a;
        b0 b0Var = (eVar == null || !eVar.N) ? oVar.N : oVar.G;
        b0Var.getClass();
        ConstraintLayout constraintLayout = b0Var.f79027d;
        DlsTextView dlsTextView = (DlsTextView) b0Var.f79033j;
        DoTextInfoV2 doTextInfoV2 = dataModel.f83314d;
        DoTextInfoV2 doTextInfoV3 = dataModel.u;
        String str = dataModel.f83316f;
        androidx.compose.ui.contentcapture.b.j(dlsTextView, doTextInfoV2);
        int i2 = 0;
        boolean z = str == null || StringsKt.T(str);
        DlsTextView dlsTextView2 = (DlsTextView) b0Var.f79031h;
        ((AppCompatImageView) b0Var.f79028e).setVisibility(!z ? 0 : 8);
        dlsTextView2.setVisibility(!z ? 0 : 8);
        if (!z) {
            dlsTextView2.setText(str);
            dlsTextView2.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
            dlsTextView2.setTextStyleV2(TextStyleV2.OVERLINE_NEUTRAL_BOLD);
        }
        ImageCard imageCard = (ImageCard) b0Var.f79032i;
        in.swiggy.android.dls.imageloading.e eVar2 = dataModel.s;
        if (eVar2 != null) {
            String str2 = eVar2.f45173a;
            in.swiggy.android.dls.imageloading.h hVar = eVar2.b;
            in.swiggy.android.dls.imageloading.g gVar = eVar2.f45174c;
            o6.w(imageCard, gVar, hVar.b(j4.d(imageCard, gVar, hVar, str2).height, imageCard.getLayoutParams().width, str2), imageCard.getImageView$lib_release());
        }
        String str3 = doTextInfoV3.f79601a;
        boolean z2 = str3 == null || str3.length() == 0;
        DlsTextView dlsTextView3 = (DlsTextView) b0Var.f79029f;
        DlsTextView dlsTextView4 = b0Var.f79026c;
        if (z2) {
            dlsTextView3.setVisibility(8);
            dlsTextView4.setVisibility(8);
        } else {
            dlsTextView3.setVisibility(!z ? 0 : 8);
            dlsTextView4.setVisibility(0);
            androidx.compose.ui.contentcapture.b.j(dlsTextView4, doTextInfoV3);
        }
        ((LinearLayout) b0Var.f79030g).setVisibility((z && z2) ? 8 : 0);
        AppCompatImageView appCompatImageView = (AppCompatImageView) b0Var.b;
        String str4 = dataModel.A;
        if (str4 == null || str4.length() == 0) {
            in.swiggy.android.nux.fragments.b.P(appCompatImageView, false);
            constraintLayout.setOnClickListener(null);
            constraintLayout.setClickable(false);
        } else {
            in.swiggy.android.nux.fragments.b.n0(appCompatImageView, false);
            constraintLayout.setClickable(true);
            constraintLayout.setOnClickListener(new b(dataModel, i2));
        }
    }

    private final void setupPricing(in.swiggy.dls.do_component_kit.vouchercard.datamodel.e dataModel) {
        String strQ = s.q(dataModel.b / 100.0d);
        o oVar = this.f83324a;
        oVar.U.setText(strQ);
        double d2 = dataModel.f83313c;
        ((DlsTextView) oVar.P.f30564c).setText(kotlin.jvm.internal.m.Q(s.s(d2 / 100.0d)));
        double d3 = dataModel.b;
        DlsStrikethroughTextView dlsStrikethroughTextView = oVar.U;
        if (d3 == d2) {
            dlsStrikethroughTextView.getClass();
            in.swiggy.android.nux.fragments.b.P(dlsStrikethroughTextView, false);
        } else {
            dlsStrikethroughTextView.getClass();
            in.swiggy.android.nux.fragments.b.n0(dlsStrikethroughTextView, false);
        }
    }

    private final void setupRedeemSwipeSlider(in.swiggy.dls.do_component_kit.vouchercard.datamodel.e dataModel) {
        o oVar = this.f83324a;
        SwipeSliderView swipeSliderView = oVar.R;
        swipeSliderView.getClass();
        FrameLayout frameLayout = oVar.Q;
        frameLayout.getClass();
        boolean z = dataModel.S;
        in.swiggy.android.commonsui.swipeslider.c cVar = dataModel.P;
        if (!z || cVar == null || dataModel.f83312a.equals(Boolean.TRUE)) {
            swipeSliderView.setOnSlideCompleteListener(new in.swiggy.dls.componentkit.restaurantlist.usecase.a(4));
            swipeSliderView.setAnalyticsDelegate(null);
            frameLayout.setVisibility(8);
        } else {
            swipeSliderView.j();
            swipeSliderView.setAnalyticsDelegate(dataModel.Q);
            frameLayout.setVisibility(0);
            q(dataModel, cVar, new a(dataModel, 2));
            swipeSliderView.g();
        }
    }

    private final void setupRightSideImage(in.swiggy.dls.do_component_kit.vouchercard.datamodel.e dataModel) {
        ImageCard imageCard = this.f83324a.S;
        in.swiggy.android.dls.imageloading.e eVar = dataModel.O;
        if (eVar == null) {
            imageCard.setVisibility(8);
            return;
        }
        imageCard.setVisibility(0);
        String str = eVar.f45173a;
        in.swiggy.android.dls.imageloading.h hVar = eVar.b;
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        o6.w(imageCard, gVar, hVar.b(j4.d(imageCard, gVar, hVar, str).height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release());
    }

    private final void setupTncList(in.swiggy.dls.do_component_kit.vouchercard.datamodel.e dataModel) {
        o oVar = this.f83324a;
        oVar.X.removeAllViews();
        for (in.swiggy.dls.common_component_kit.model.f fVar : dataModel.z) {
            Context context = getContext();
            context.getClass();
            BuyDealTncWidget buyDealTncWidget = new BuyDealTncWidget(context, null);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = buyDealTncWidget.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp);
            Boolean bool = fVar.f79646m;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.e(bool, bool2)) {
                int dimensionPixelSize = buyDealTncWidget.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp);
                layoutParams.setMarginStart(dimensionPixelSize);
                layoutParams.setMarginEnd(dimensionPixelSize);
            }
            buyDealTncWidget.setLayoutParams(layoutParams);
            if (Intrinsics.e(fVar.f79646m, bool2)) {
                buyDealTncWidget.setBackgroundResource(in.swiggy.dls.do_component_kit.e.dls_ck_tnc_rounded_container);
            }
            buyDealTncWidget.setDataModel(in.swiggy.dls.common_component_kit.model.f.a(fVar, new j(23, fVar, this, buyDealTncWidget)));
            oVar.X.addView(buyDealTncWidget);
        }
    }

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
    public final void m(boolean z) {
        int iIntValue;
        o oVar = this.f83324a;
        NestedScrollView nestedScrollView = oVar.E;
        nestedScrollView.getClass();
        ViewGroup.LayoutParams layoutParams = nestedScrollView.getLayoutParams();
        androidx.constraintlayout.widget.e eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
        if (eVar == null) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp);
        if (z) {
            float f2 = getResources().getDisplayMetrics().density;
            Integer numValueOf = Integer.valueOf(oVar.Q.getHeight());
            Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
            iIntValue = (((int) (getResources().getDisplayMetrics().heightPixels * 0.85f)) - ((int) (72.0f * f2))) - (num != null ? num.intValue() : (int) (120.0f * f2));
            int i2 = (int) (f2 * 200.0f);
            if (iIntValue < i2) {
                iIntValue = i2;
            }
        } else {
            iIntValue = 0;
        }
        eVar.Q = iIntValue;
        nestedScrollView.setLayoutParams(eVar);
        int paddingLeft = nestedScrollView.getPaddingLeft();
        int paddingTop = nestedScrollView.getPaddingTop();
        int paddingRight = nestedScrollView.getPaddingRight();
        if (z) {
            dimensionPixelSize = 0;
        }
        nestedScrollView.setPadding(paddingLeft, paddingTop, paddingRight, dimensionPixelSize);
    }

    public final void o() {
        in.swiggy.android.dls.databinding.h hVar = this.f83324a.J;
        hVar.getClass();
        DlsTextView dlsTextView = (DlsTextView) hVar.b;
        DlsTextView dlsTextView2 = (DlsTextView) hVar.f44994c;
        View view = (View) hVar.f44996e;
        if (!this.f83326d) {
            dlsTextView.setMaxLines(Integer.MAX_VALUE);
            view.setVisibility(8);
            dlsTextView2.setVisibility(8);
        } else if (this.f83325c) {
            dlsTextView.setMaxLines(Integer.MAX_VALUE);
            view.setVisibility(8);
            dlsTextView2.setText(getContext().getString(in.swiggy.dls.do_component_kit.j.dls_ck_voucher_expandable_text_see_less));
        } else {
            dlsTextView.setMaxLines(5);
            view.setVisibility(0);
            dlsTextView2.setText(getContext().getString(in.swiggy.dls.do_component_kit.j.dls_ck_voucher_expandable_text_see_more));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t();
        SwipeSliderView swipeSliderView = this.f83324a.R;
        swipeSliderView.getClass();
        swipeSliderView.setOnSlideCompleteListener(new in.swiggy.dls.componentkit.restaurantlist.usecase.a(4));
        swipeSliderView.setAnalyticsDelegate(null);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0047  */
    public final void p(String str) {
        o oVar = this.f83324a;
        ExpiryTimerView expiryTimerView = oVar.K;
        AddItemButtonV2 addItemButtonV2 = oVar.w;
        UnavailableItemButton unavailableItemButton = oVar.T;
        expiryTimerView.getClass();
        expiryTimerView.setVisibility(8);
        oVar.L.setShouldGrayscale(true);
        in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar = this.model;
        if (eVar != null && eVar.N) {
            addItemButtonV2.getClass();
            addItemButtonV2.setVisibility(8);
            unavailableItemButton.getClass();
            unavailableItemButton.setVisibility(8);
            r();
            return;
        }
        addItemButtonV2.getClass();
        addItemButtonV2.setVisibility(8);
        unavailableItemButton.getClass();
        unavailableItemButton.setVisibility(0);
        if (str == null) {
            str = getContext().getString(in.swiggy.dls.do_component_kit.j.dls_ck_voucher_out_of_stock);
            str.getClass();
        } else {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                str = getContext().getString(in.swiggy.dls.do_component_kit.j.dls_ck_voucher_out_of_stock);
                str.getClass();
            }
        }
        unavailableItemButton.setLabel(str);
        r();
        oVar.Q.setVisibility(8);
    }

    public final void q(in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar, in.swiggy.android.commonsui.swipeslider.c cVar, Function0 function0) {
        String str;
        SwipeSliderView swipeSliderView = this.f83324a.R;
        swipeSliderView.getClass();
        if (cVar.f32386m) {
            swipeSliderView.setDataModel(cVar);
        } else {
            in.swiggy.android.commonsui.swipeslider.c cVar2 = eVar.P;
            if (cVar2 == null || !cVar2.f32381h) {
                swipeSliderView.setDataModel(cVar);
                swipeSliderView.setOnSlideCompleteListener(new in.swiggy.android.composer.feature.settings.ui.e(4, function0));
            } else {
                swipeSliderView.p = true;
                swipeSliderView.q = function0;
                swipeSliderView.b(cVar, false);
                ((FrameLayout) swipeSliderView.f32363a.f32434k).setOnClickListener(new com.google.android.exoplayer2.ui.b0(swipeSliderView, 7));
            }
        }
        List list = cVar.f32379f;
        if (list == null || (str = (String) CollectionsKt.firstOrNull(list)) == null) {
            return;
        }
        if (!in.swiggy.android.dlsutils.e.i(str)) {
            str = null;
        }
        if (str != null) {
            Context context = getContext();
            context.getClass();
            swipeSliderView.setBackgroundColor(in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dlsutils.e.f(str, "button_background_primary")));
        }
    }

    public final void r() {
        LinearLayout linearLayout = this.f83324a.B;
        linearLayout.getClass();
        if (linearLayout.getVisibility() == 0) {
            in.swiggy.android.nux.fragments.b.P(linearLayout, false);
            int i2 = in.swiggy.dls.do_component_kit.b.dls_ck_voucher_bottom_buttons_out;
            clearAnimation();
            startAnimation(AnimationUtils.loadAnimation(getContext(), i2));
        }
    }

    public final void s() {
        in.swiggy.android.dls.databinding.h hVar = this.f83324a.J;
        hVar.getClass();
        ConstraintLayout constraintLayout = (ConstraintLayout) hVar.f44995d;
        DlsTextView dlsTextView = (DlsTextView) hVar.f44994c;
        DlsTextView dlsTextView2 = (DlsTextView) hVar.b;
        if (constraintLayout.getVisibility() != 0) {
            return;
        }
        Layout layout = dlsTextView2.getLayout();
        boolean z = (layout != null ? layout.getLineCount() : 0) > 5;
        this.f83326d = z;
        if (z) {
            dlsTextView.setVisibility(0);
            o();
        } else {
            this.f83325c = false;
            dlsTextView2.setMaxLines(Integer.MAX_VALUE);
            ((View) hVar.f44996e).setVisibility(8);
            dlsTextView.setVisibility(8);
        }
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.vouchercard.datamodel.e model) {
        model.getClass();
        setModel(model);
    }

    public final void t() {
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableField observableField4;
        ObservableInt observableInt;
        e eVar = this.f83327e;
        if (eVar != null && (observableInt = this.f83334l) != null) {
            observableInt.y3(eVar);
        }
        e eVar2 = this.f83328f;
        if (eVar2 != null && (observableField4 = this.f83335m) != null) {
            observableField4.y3(eVar2);
        }
        e eVar3 = this.f83329g;
        if (eVar3 != null && (observableField3 = this.n) != null) {
            observableField3.y3(eVar3);
        }
        e eVar4 = this.f83330h;
        if (eVar4 != null && (observableField2 = this.o) != null) {
            observableField2.y3(eVar4);
        }
        e eVar5 = this.f83331i;
        if (eVar5 != null && (observableField = this.p) != null) {
            observableField.y3(eVar5);
        }
        e eVar6 = this.f83332j;
        if (eVar6 != null && (observableBoolean2 = this.q) != null) {
            observableBoolean2.y3(eVar6);
        }
        m mVar = this.f83333k;
        if (mVar != null && (observableBoolean = this.r) != null) {
            observableBoolean.y3(mVar);
        }
        this.f83327e = null;
        this.f83328f = null;
        this.f83329g = null;
        this.f83330h = null;
        this.f83331i = null;
        this.f83332j = null;
        this.f83333k = null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0031  */
    /* JADX WARN: Code duplicated, block: B:31:0x004f  */
    public final void u(int i2) {
        String string;
        in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar = this.model;
        if (eVar == null || eVar.N || eVar.f83312a.equals(Boolean.TRUE)) {
            return;
        }
        o oVar = this.f83324a;
        if (i2 > 0) {
            AddItemButtonV2 addItemButtonV2 = oVar.w;
            addItemButtonV2.getClass();
            in.swiggy.android.nux.fragments.b.n0(addItemButtonV2, false);
            r();
            return;
        }
        String string2 = eVar.y;
        if (string2 == null) {
            string2 = getContext().getString(in.swiggy.dls.do_component_kit.j.dls_ck_voucher_add_to_cart);
            string2.getClass();
        } else {
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 == null) {
                string2 = getContext().getString(in.swiggy.dls.do_component_kit.j.dls_ck_voucher_add_to_cart);
                string2.getClass();
            }
        }
        String str = string2;
        String str2 = eVar.x;
        if (str2 == null) {
            string = getContext().getString(in.swiggy.dls.do_component_kit.j.dls_ck_voucher_buy_now);
            string.getClass();
        } else {
            string = str2.length() > 0 ? str2 : null;
            if (string == null) {
                string = getContext().getString(in.swiggy.dls.do_component_kit.j.dls_ck_voucher_buy_now);
                string.getClass();
            }
        }
        String str3 = string;
        if (eVar.I) {
            boolean z = eVar.J;
            AddItemButtonV2 addItemButtonV3 = oVar.w;
            FullWidthButton fullWidthButton = oVar.x;
            FullWidthButton fullWidthButton2 = oVar.C;
            addItemButtonV3.setVisibility(8);
            LinearLayout linearLayout = oVar.B;
            linearLayout.getClass();
            if (linearLayout.getVisibility() != 0) {
                in.swiggy.android.nux.fragments.b.n0(linearLayout, false);
                int i3 = in.swiggy.dls.do_component_kit.b.dls_ck_voucher_bottom_buttons_in;
                clearAnimation();
                startAnimation(AnimationUtils.loadAnimation(getContext(), i3));
            }
            if (!z) {
                fullWidthButton2.getClass();
                in.swiggy.android.nux.fragments.b.n0(fullWidthButton2, false);
                fullWidthButton.getClass();
                in.swiggy.android.nux.fragments.b.P(fullWidthButton, false);
                fullWidthButton2.setDataModel(new in.swiggy.android.dls.button.c(ButtonType.Primary, str3, null, null, true, null, 224));
                return;
            }
            fullWidthButton2.getClass();
            in.swiggy.android.nux.fragments.b.n0(fullWidthButton2, false);
            fullWidthButton.getClass();
            in.swiggy.android.nux.fragments.b.n0(fullWidthButton, false);
            fullWidthButton.setDataModel(new in.swiggy.android.dls.button.c(ButtonType.Secondary, str, null, null, true, null, 224));
            fullWidthButton2.setDataModel(new in.swiggy.android.dls.button.c(ButtonType.Primary, str3, null, null, true, null, 224));
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.vouchercard.datamodel.e m468getDataModel() {
        return this.model;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DetailHalfCardView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ DetailHalfCardView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
