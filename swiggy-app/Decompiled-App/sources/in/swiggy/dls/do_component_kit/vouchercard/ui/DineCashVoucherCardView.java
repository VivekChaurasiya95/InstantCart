package in.swiggy.dls.do_component_kit.vouchercard.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import androidx.work.impl.model.p;
import com.facebook.appevents.iap.t;
import com.google.android.material.imageview.ShapeableImageView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.ExpiryTimerDataModel;
import in.swiggy.dls.common_component_kit.view.SemiCircleBackgroundView;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import in.swiggy.dls.do_component_kit.databinding.s;
import in.swiggy.dls.do_component_kit.expirytimer.ui.ExpiryTimerView;
import in.swiggy.dls.do_component_kit.g;
import kotlin.Metadata;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/do_component_kit/vouchercard/ui/DineCashVoucherCardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/vouchercard/datamodel/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/vouchercard/datamodel/a;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/vouchercard/datamodel/a;)V", "value", "b", "Lin/swiggy/dls/do_component_kit/vouchercard/datamodel/a;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineCashVoucherCardView extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final in.swiggy.dls.componentkit.snackbar.helpers.c f83336c = new in.swiggy.dls.componentkit.snackbar.helpers.c(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f83337a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public in.swiggy.dls.do_component_kit.vouchercard.datamodel.a model;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineCashVoucherCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        s sVar = (s) h.d(LayoutInflater.from(context), g.dls_ck_dine_cash_voucher_card, this, true, null);
        this.f83337a = sVar;
        androidx.camera.view.f fVar = new androidx.camera.view.f(this, 7);
        sVar.I.addOnLayoutChangeListener(fVar);
        sVar.D.addOnLayoutChangeListener(fVar);
        sVar.A.addOnLayoutChangeListener(fVar);
    }

    public static void l(View view, String str) {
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

    public static void m(DlsTextView dlsTextView, DoTextInfoV2 doTextInfoV2) {
        if (doTextInfoV2 == null || !doTextInfoV2.f79603d) {
            in.swiggy.android.nux.fragments.b.P(dlsTextView, false);
        } else {
            in.swiggy.android.nux.fragments.b.n0(dlsTextView, false);
            androidx.compose.ui.contentcapture.b.j(dlsTextView, doTextInfoV2);
        }
    }

    public static void n(in.swiggy.android.dls.imageloading.e eVar, ImageView imageView) {
        String str = eVar != null ? eVar.f45173a : null;
        if (str == null || !(!StringsKt.T(str))) {
            return;
        }
        eVar.f45174c.a(eVar.b.b(-1, -1, str), imageView, f83336c);
    }

    private final void setModel(in.swiggy.dls.do_component_kit.vouchercard.datamodel.a aVar) {
        String str;
        int i2;
        String str2;
        boolean z;
        String str3;
        String str4;
        String str5;
        this.model = aVar;
        if (aVar != null) {
            s sVar = this.f83337a;
            SemiCircleBackgroundView semiCircleBackgroundView = sVar.A;
            LinearLayout linearLayout = sVar.N;
            LinearLayout linearLayout2 = sVar.w;
            FrameLayout frameLayout = sVar.C;
            semiCircleBackgroundView.setCircleRadius(getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_6dp));
            SemiCircleBackgroundView semiCircleBackgroundView2 = sVar.A;
            semiCircleBackgroundView2.setCornerRadius(getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp));
            semiCircleBackgroundView2.a(CardThemeColor.COLOR_BACKGROUND_PRIMARY, 2.0f);
            setOnClickListener(new q(this, 20));
            LinearLayout linearLayout3 = sVar.x;
            AppCompatImageView appCompatImageView = sVar.y;
            linearLayout3.getClass();
            linearLayout3.setVisibility(8);
            ExpiryTimerView expiryTimerView = sVar.H;
            expiryTimerView.getClass();
            expiryTimerView.setVisibility(8);
            ExpiryTimerDataModel expiryTimerDataModel = aVar.f83283d;
            boolean z2 = aVar.f83291l;
            in.swiggy.dls.common_component_kit.model.g gVar = aVar.b;
            int i3 = gVar.b;
            in.swiggy.android.dls.imageloading.e eVar = aVar.f83286g;
            DoTextInfoV2 doTextInfoV2 = aVar.f83284e;
            if (expiryTimerDataModel != null) {
                expiryTimerDataModel.f79609g = new in.swiggy.android.widget_item_textbanner.c(aVar, 13);
                expiryTimerView.setVisibility(0);
                expiryTimerView.setExpiryTimerDataModel(expiryTimerDataModel);
                l(expiryTimerView, null);
            } else if (doTextInfoV2 != null) {
                linearLayout3.setVisibility(0);
                if (eVar == null || (str = eVar.f45173a) == null || !(!StringsKt.T(str))) {
                    appCompatImageView.getClass();
                    in.swiggy.android.nux.fragments.b.P(appCompatImageView, false);
                } else {
                    appCompatImageView.getClass();
                    n(eVar, appCompatImageView);
                    in.swiggy.android.nux.fragments.b.n0(appCompatImageView, false);
                }
                DlsTextView dlsTextView = sVar.z;
                dlsTextView.getClass();
                androidx.compose.ui.contentcapture.b.j(dlsTextView, doTextInfoV2);
                l(linearLayout3, aVar.f83285f);
            }
            ShapeableImageView shapeableImageView = sVar.K;
            shapeableImageView.getClass();
            ViewGroup.LayoutParams layoutParams = shapeableImageView.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            layoutParams.height = i3;
            shapeableImageView.setLayoutParams(layoutParams);
            int i4 = aVar.r;
            if (i4 != 0) {
                shapeableImageView.setImageResource(i4);
            }
            in.swiggy.android.dls.imageloading.e eVar2 = aVar.f83281a;
            if (eVar2 != null) {
                eVar2.f45174c.a(eVar2.b.b(i3, gVar.f79647a, eVar2.f45173a), shapeableImageView, new in.swiggy.android.web.intentChooser.b(25, aVar, sVar));
            }
            t.P(shapeableImageView, z2);
            in.swiggy.android.dls.imageloading.e eVar3 = aVar.f83282c;
            if (eVar3 == null || (str5 = eVar3.f45173a) == null || !(!StringsKt.T(str5))) {
                frameLayout.getClass();
                i2 = 8;
                frameLayout.setVisibility(8);
            } else {
                ImageCard imageCard = sVar.B;
                frameLayout.getClass();
                frameLayout.setVisibility(0);
                imageCard.getClass();
                in.swiggy.android.dls.imageloading.h hVar = eVar3.b;
                in.swiggy.android.dls.imageloading.g gVar2 = eVar3.f45174c;
                hVar.getClass();
                gVar2.getClass();
                gVar2.a(hVar.b(imageCard.getLayoutParams().height, imageCard.getLayoutParams().width, str5), imageCard.getImageView$lib_release(), new com.google.android.gms.dynamic.d(imageCard, 22));
                imageCard.setShouldGrayscale(z2);
                i2 = 8;
            }
            DlsTextView dlsTextView2 = sVar.S;
            dlsTextView2.getClass();
            m(dlsTextView2, aVar.f83287h);
            DlsTextView dlsTextView3 = sVar.M;
            dlsTextView3.getClass();
            m(dlsTextView3, aVar.f83289j);
            DlsTextView dlsTextView4 = sVar.R;
            dlsTextView4.getClass();
            m(dlsTextView4, aVar.f83290k);
            boolean z3 = aVar.f83292m;
            View view = sVar.D;
            view.getClass();
            if (z3) {
                i2 = 0;
            }
            view.setVisibility(i2);
            o();
            in.swiggy.android.nux.loginlimit.h hVar2 = aVar.n;
            if (hVar2 instanceof in.swiggy.dls.do_component_kit.vouchercard.datamodel.b) {
                in.swiggy.dls.do_component_kit.vouchercard.datamodel.b bVar = (in.swiggy.dls.do_component_kit.vouchercard.datamodel.b) hVar2;
                LinearLayout linearLayout4 = sVar.E;
                DlsStrikethroughTextView dlsStrikethroughTextView = sVar.Q;
                DlsTextView dlsTextView5 = sVar.J;
                linearLayout2.getClass();
                in.swiggy.android.nux.fragments.b.n0(linearLayout2, false);
                linearLayout.getClass();
                in.swiggy.android.nux.fragments.b.P(linearLayout, false);
                String str6 = bVar.b;
                String str7 = bVar.f83297g;
                DoTextInfoV2 doTextInfoV3 = bVar.f83295e;
                if (str6 == null || StringsKt.T(str6)) {
                    dlsStrikethroughTextView.getClass();
                    in.swiggy.android.nux.fragments.b.P(dlsStrikethroughTextView, false);
                } else {
                    dlsStrikethroughTextView.getClass();
                    in.swiggy.android.nux.fragments.b.n0(dlsStrikethroughTextView, false);
                    dlsStrikethroughTextView.setText(str6);
                }
                DoTextInfoV2 doTextInfoV4 = bVar.f83293c;
                in.swiggy.android.dls.imageloading.e eVar4 = bVar.f83294d;
                boolean z4 = doTextInfoV3 != null && doTextInfoV3.f79603d;
                boolean z5 = (eVar4 == null || (str4 = eVar4.f45173a) == null || !(StringsKt.T(str4) ^ true)) ? false : true;
                boolean z6 = doTextInfoV4 != null && doTextInfoV4.f79603d;
                if (z5 || z4 || z6) {
                    z = false;
                    DlsTextView dlsTextView6 = sVar.L;
                    DlsTextView dlsTextView7 = sVar.G;
                    linearLayout4.getClass();
                    in.swiggy.android.nux.fragments.b.n0(linearLayout4, false);
                    AppCompatImageView appCompatImageView2 = sVar.F;
                    appCompatImageView2.getClass();
                    if (eVar4 == null || (str3 = eVar4.f45173a) == null || !(!StringsKt.T(str3))) {
                        in.swiggy.android.nux.fragments.b.P(appCompatImageView2, false);
                    } else {
                        in.swiggy.android.nux.fragments.b.n0(appCompatImageView2, false);
                        n(eVar4, appCompatImageView2);
                    }
                    if (z4) {
                        dlsTextView7.getClass();
                        in.swiggy.android.nux.fragments.b.P(dlsTextView7, false);
                        dlsTextView6.getClass();
                        m(dlsTextView6, doTextInfoV3);
                    } else {
                        dlsTextView6.getClass();
                        in.swiggy.android.nux.fragments.b.P(dlsTextView6, false);
                        dlsTextView7.getClass();
                        m(dlsTextView7, doTextInfoV4);
                    }
                } else {
                    linearLayout4.getClass();
                    z = false;
                    in.swiggy.android.nux.fragments.b.P(linearLayout4, false);
                }
                if (!bVar.f83296f || str7 == null || StringsKt.T(str7)) {
                    dlsTextView5.getClass();
                    in.swiggy.android.nux.fragments.b.P(dlsTextView5, z);
                } else {
                    dlsTextView5.getClass();
                    in.swiggy.android.nux.fragments.b.n0(dlsTextView5, z);
                    dlsTextView5.setText(str7);
                    dlsTextView5.setTextStyleV2(TextStyleV2.OVERLINE_NEUTRAL_BOLD);
                }
            } else {
                if (!(hVar2 instanceof in.swiggy.dls.do_component_kit.vouchercard.datamodel.c)) {
                    p.j();
                    return;
                }
                in.swiggy.dls.do_component_kit.vouchercard.datamodel.c cVar = (in.swiggy.dls.do_component_kit.vouchercard.datamodel.c) hVar2;
                AppCompatImageView appCompatImageView3 = sVar.O;
                DlsTextView dlsTextView8 = sVar.P;
                linearLayout2.getClass();
                in.swiggy.android.nux.fragments.b.P(linearLayout2, false);
                linearLayout.getClass();
                in.swiggy.android.nux.fragments.b.n0(linearLayout, false);
                String str8 = cVar.f83298c;
                if (str8 == null || StringsKt.T(str8)) {
                    dlsTextView8.getClass();
                    in.swiggy.android.nux.fragments.b.P(dlsTextView8, false);
                } else {
                    dlsTextView8.getClass();
                    in.swiggy.android.nux.fragments.b.n0(dlsTextView8, false);
                    dlsTextView8.setText(str8);
                    TextColor textColor = cVar.f83299d;
                    if (textColor != null) {
                        dlsTextView8.setTextColor(textColor);
                    }
                }
                in.swiggy.android.dls.imageloading.e eVar5 = cVar.b;
                if (eVar5 == null || (str2 = eVar5.f45173a) == null || !(!StringsKt.T(str2))) {
                    appCompatImageView3.getClass();
                    in.swiggy.android.nux.fragments.b.P(appCompatImageView3, false);
                } else {
                    appCompatImageView3.getClass();
                    in.swiggy.android.nux.fragments.b.n0(appCompatImageView3, false);
                    n(eVar5, appCompatImageView3);
                }
            }
            o();
        }
    }

    public final void o() {
        float top;
        s sVar = this.f83337a;
        SemiCircleBackgroundView semiCircleBackgroundView = sVar.A;
        semiCircleBackgroundView.getClass();
        ConstraintLayout constraintLayout = sVar.I;
        constraintLayout.getClass();
        if (semiCircleBackgroundView.getHeight() <= 0 || constraintLayout.getTop() <= 0) {
            return;
        }
        View view = sVar.D;
        view.getClass();
        if (view.getVisibility() != 0 || view.getHeight() <= 0) {
            top = (constraintLayout.getTop() - getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_4dp)) - semiCircleBackgroundView.getTop();
        } else {
            top = ((view.getHeight() / 2.0f) + view.getTop()) - semiCircleBackgroundView.getTop();
        }
        semiCircleBackgroundView.setPercentage(r.c(top / semiCircleBackgroundView.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.vouchercard.datamodel.a model) {
        model.getClass();
        setModel(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.vouchercard.datamodel.a m469getDataModel() {
        return this.model;
    }
}
