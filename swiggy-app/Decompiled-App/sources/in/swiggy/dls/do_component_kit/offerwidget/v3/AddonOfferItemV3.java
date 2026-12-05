package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.q;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.nux.databinding.a0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.do_component_kit.databinding.o0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v3/AddonOfferItemV3;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/d;", "Landroid/view/View$OnClickListener;", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/d;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/d;)V", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"ViewConstructor"})
public final class AddonOfferItemV3 extends ConstraintLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f83111a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.offerwidget.model.d f83112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o0 f83113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f83114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DlsTextView f83115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DlsTextView f83116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayout f83117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a0 f83118i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddonOfferItemV3(Context context, boolean z, Function1 function1) {
        super(context);
        context.getClass();
        this.f83111a = z;
        this.b = function1;
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, AddonOfferItemV3$binding$1.b);
        aVarO.getClass();
        o0 o0Var = (o0) aVarO;
        this.f83113d = o0Var;
        this.f83114e = o0Var.f82660c;
        this.f83115f = o0Var.f82662e;
        this.f83116g = o0Var.b;
        this.f83117h = o0Var.f82661d;
        this.f83118i = new a0(this, 16);
        setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDataModel$lambda$1(AddonOfferItemV3 addonOfferItemV3) {
        addonOfferItemV3.f83116g.requestLayout();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        in.swiggy.dls.do_component_kit.offerwidget.model.d dVar = this.f83112c;
        if (dVar == null || (str = dVar.f82961a) == null) {
            return;
        }
        this.b.invoke(str);
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.offerwidget.model.d model) {
        model.getClass();
        this.f83112c = model;
        View view = this.f83113d.f82659a;
        Resources resources = getResources();
        int i2 = in.swiggy.dls.do_component_kit.j.do_ck_rdp_addon_offer_content_desc;
        DoTextInfoV2 doTextInfoV2 = model.b;
        in.swiggy.android.dls.imageloading.e eVar = model.f82965f;
        view.setContentDescription(resources.getString(i2, doTextInfoV2.f79601a));
        String str = doTextInfoV2.f79601a;
        DlsTextView dlsTextView = this.f83115f;
        dlsTextView.setText(str);
        dlsTextView.setTextColor(doTextInfoV2.b);
        TextStyleV2 textStyleV2 = model.f82972m;
        if (textStyleV2 == null && (textStyleV2 = doTextInfoV2.f79602c) == null) {
            textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
        }
        dlsTextView.setTextStyleV2(textStyleV2);
        String str2 = model.f82963d;
        DlsTextView dlsTextView2 = this.f83116g;
        dlsTextView2.setText(str2);
        TextStyleV2 textStyleV3 = model.n;
        if (textStyleV3 == null) {
            textStyleV3 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
        }
        dlsTextView2.setTextStyleV2(textStyleV3);
        dlsTextView2.post(new a(0, this));
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_widget_dineCashInfo_icon);
        String strB = eVar.b.b(dimensionPixelSize, dimensionPixelSize, eVar.f45173a);
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        a0 a0Var = this.f83118i;
        ImageView imageView = this.f83114e;
        gVar.a(strB, imageView, a0Var);
        q qVar = new q();
        qVar.g(this);
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_8dp);
        int dimensionPixelSize3 = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp);
        int dimensionPixelSize4 = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_4dp);
        int dimensionPixelSize5 = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_12dp);
        boolean z = this.f83111a;
        LinearLayout linearLayout = this.f83117h;
        if (z) {
            qVar.w(linearLayout.getId(), 3, 0);
            qVar.h(linearLayout.getId(), 3, 0, 3);
            qVar.h(linearLayout.getId(), 4, 0, 4);
            qVar.h(imageView.getId(), 6, 0, 6);
            qVar.h(linearLayout.getId(), 7, 0, 7);
            qVar.h(imageView.getId(), 7, linearLayout.getId(), 6);
            qVar.i(linearLayout.getId(), 6, imageView.getId(), 7, dimensionPixelSize4);
            qVar.n(imageView.getId()).f9491e.W = 2;
            qVar.n(imageView.getId()).f9491e.x = 0.5f;
            qVar.w(imageView.getId(), 6, dimensionPixelSize3);
        } else {
            qVar.w(linearLayout.getId(), 3, dimensionPixelSize5);
            qVar.h(linearLayout.getId(), 3, 0, 3);
            qVar.e(linearLayout.getId(), 4);
            qVar.n(imageView.getId()).f9491e.W = 0;
            qVar.e(imageView.getId(), 7);
            qVar.h(imageView.getId(), 6, 0, 6);
            qVar.i(linearLayout.getId(), 6, imageView.getId(), 7, dimensionPixelSize4);
            qVar.h(linearLayout.getId(), 7, 0, 7);
            qVar.w(imageView.getId(), 6, dimensionPixelSize2);
        }
        qVar.b(this);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.offerwidget.model.d m453getDataModel() {
        return this.f83112c;
    }
}
