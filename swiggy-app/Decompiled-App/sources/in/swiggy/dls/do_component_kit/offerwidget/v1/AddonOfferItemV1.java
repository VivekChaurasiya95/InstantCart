package in.swiggy.dls.do_component_kit.offerwidget.v1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.nux.databinding.a0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.do_component_kit.databinding.m0;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v1/AddonOfferItemV1;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/d;", "Landroid/view/View$OnClickListener;", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/d;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/d;)V", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"ViewConstructor"})
public final class AddonOfferItemV1 extends ConstraintLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f83036a;
    public in.swiggy.dls.do_component_kit.offerwidget.model.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f83037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f83038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f83039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a0 f83040f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddonOfferItemV1(Context context, a aVar) {
        super(context);
        context.getClass();
        this.f83036a = aVar;
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, AddonOfferItemV1$binding$1.b);
        aVarO.getClass();
        m0 m0Var = (m0) aVarO;
        this.f83037c = m0Var.f82654c;
        this.f83038d = m0Var.f82655d;
        this.f83039e = m0Var.b;
        this.f83040f = new a0(this, 15);
        setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        in.swiggy.dls.do_component_kit.offerwidget.model.d dVar = this.b;
        if (dVar == null || (str = dVar.f82961a) == null) {
            return;
        }
        this.f83036a.invoke(str);
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.offerwidget.model.d model) {
        model.getClass();
        this.b = model;
        DoTextInfoV2 doTextInfoV2 = model.b;
        in.swiggy.android.dls.imageloading.e eVar = model.f82965f;
        String str = doTextInfoV2.f79601a;
        DlsTextView dlsTextView = this.f83038d;
        dlsTextView.setText(str);
        dlsTextView.setTextColor(doTextInfoV2.b);
        dlsTextView.setTextStyleV2(TextStyleV2.BODY1_NEUTRAL_MEDIUM);
        TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
        String str2 = model.f82963d;
        DlsTextView dlsTextView2 = this.f83039e;
        dlsTextView2.setText(str2);
        Context context = getContext();
        context.getClass();
        if (m.s0(context) == ThemeColorMode.Dark) {
            dlsTextView2.setTextColor(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_panel_addon_offer_image_size);
        eVar.f45174c.a(eVar.b.b(dimensionPixelSize, dimensionPixelSize, eVar.f45173a), this.f83037c, this.f83040f);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.offerwidget.model.d m443getDataModel() {
        return this.b;
    }
}
