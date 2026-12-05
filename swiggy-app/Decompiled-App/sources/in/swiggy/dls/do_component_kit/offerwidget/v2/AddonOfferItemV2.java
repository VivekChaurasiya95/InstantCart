package in.swiggy.dls.do_component_kit.offerwidget.v2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.do_component_kit.databinding.n0;
import in.swiggy.dls.do_component_kit.j;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v2/AddonOfferItemV2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/d;", "Landroid/view/View$OnClickListener;", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/d;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/d;)V", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"ViewConstructor"})
public final class AddonOfferItemV2 extends ConstraintLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.do_component_kit.offerwidget.v1.a f83072a;
    public in.swiggy.dls.do_component_kit.offerwidget.model.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n0 f83073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f83074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f83075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DlsTextView f83076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dineout.entityTile.ui.g f83077g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddonOfferItemV2(Context context, in.swiggy.dls.do_component_kit.offerwidget.v1.a aVar) {
        super(context);
        context.getClass();
        this.f83072a = aVar;
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, AddonOfferItemV2$binding$1.b);
        aVarO.getClass();
        n0 n0Var = (n0) aVarO;
        this.f83073c = n0Var;
        this.f83074d = n0Var.f82657c;
        this.f83075e = n0Var.f82658d;
        this.f83076f = n0Var.b;
        this.f83077g = new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(this, 17);
        setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDataModel$lambda$1(AddonOfferItemV2 addonOfferItemV2) {
        addonOfferItemV2.f83076f.requestLayout();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        in.swiggy.dls.do_component_kit.offerwidget.model.d dVar = this.b;
        if (dVar == null || (str = dVar.f82961a) == null) {
            return;
        }
        this.f83072a.invoke(str);
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.offerwidget.model.d model) {
        model.getClass();
        this.b = model;
        View view = this.f83073c.f82656a;
        Resources resources = getResources();
        int i2 = j.do_ck_rdp_addon_offer_content_desc;
        DoTextInfoV2 doTextInfoV2 = model.b;
        in.swiggy.android.dls.imageloading.e eVar = model.f82965f;
        view.setContentDescription(resources.getString(i2, doTextInfoV2.f79601a));
        String str = doTextInfoV2.f79601a;
        DlsTextView dlsTextView = this.f83075e;
        dlsTextView.setText(str);
        dlsTextView.setTextColor(doTextInfoV2.b);
        dlsTextView.setTextStyleV2(TextStyleV2.BODY2_NEUTRAL_BOLD);
        TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
        String str2 = model.f82963d;
        DlsTextView dlsTextView2 = this.f83076f;
        dlsTextView2.setText(str2);
        dlsTextView2.post(new a(0, this));
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_panel_add_on_view_page_top);
        eVar.f45174c.a(eVar.b.b(dimensionPixelSize, dimensionPixelSize, eVar.f45173a), this.f83074d, this.f83077g);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.offerwidget.model.d m448getDataModel() {
        return this.b;
    }
}
