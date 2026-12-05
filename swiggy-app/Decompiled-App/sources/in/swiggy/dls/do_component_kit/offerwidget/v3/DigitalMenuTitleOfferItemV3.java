package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.do_component_kit.databinding.r0;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v3/DigitalMenuTitleOfferItemV3;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/d;", "Landroid/view/View$OnClickListener;", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/d;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/d;)V", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"ViewConstructor"})
public final class DigitalMenuTitleOfferItemV3 extends ConstraintLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f83137a;
    public in.swiggy.dls.do_component_kit.offerwidget.model.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r0 f83138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f83139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f83140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f83141f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigitalMenuTitleOfferItemV3(Context context, b bVar) {
        super(context);
        context.getClass();
        this.f83137a = bVar;
        r0 r0Var = (r0) androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.dls.do_component_kit.g.dls_ck_layout_digital_menu_title_offer_item_v3, this, true, null);
        this.f83138c = r0Var;
        ImageView imageView = r0Var.w;
        imageView.getClass();
        this.f83139d = imageView;
        DlsTextView dlsTextView = r0Var.x;
        dlsTextView.getClass();
        this.f83140e = dlsTextView;
        this.f83141f = new d(this, 0);
        setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        in.swiggy.dls.do_component_kit.offerwidget.model.d dVar = this.b;
        if (dVar == null || (str = dVar.f82961a) == null) {
            return;
        }
        this.f83137a.invoke(str);
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.offerwidget.model.d model) {
        model.getClass();
        this.b = model;
        View view = this.f83138c.f10142e;
        Context context = getContext();
        context.getClass();
        DoTextInfoV2 doTextInfoV2 = model.b;
        String str = doTextInfoV2.f79601a;
        str.getClass();
        String string = context.getString(in.swiggy.dls.do_component_kit.j.do_ck_rdp_prebook_offer_content_desc, str);
        string.getClass();
        view.setContentDescription(string);
        Context context2 = getContext();
        context2.getClass();
        SpannableStringBuilder spannableStringBuilderB = e.b(context2, doTextInfoV2, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
        DlsTextView dlsTextView = this.f83140e;
        dlsTextView.setText(spannableStringBuilderB);
        TextStyleV2 textStyleV2 = model.f82972m;
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
        in.swiggy.android.dls.imageloading.e eVar = model.f82965f;
        String str2 = eVar.f45173a;
        boolean zT = StringsKt.T(str2);
        ImageView imageView = this.f83139d;
        if (zT) {
            imageView.setVisibility(8);
            imageView.setImageDrawable(null);
        } else {
            imageView.setVisibility(0);
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_20dp);
            eVar.f45174c.a(eVar.b.b(dimensionPixelSize, dimensionPixelSize, str2), imageView, this.f83141f);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.offerwidget.model.d m456getDataModel() {
        return this.b;
    }
}
