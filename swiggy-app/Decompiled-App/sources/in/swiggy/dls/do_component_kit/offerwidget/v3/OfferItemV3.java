package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.do_component_kit.databinding.u0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v3/OfferItemV3;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/d;", "Landroid/view/View$OnClickListener;", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/d;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/d;)V", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"ViewConstructor"})
public final class OfferItemV3 extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f83150a;
    public in.swiggy.dls.do_component_kit.offerwidget.model.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u0 f83151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f83152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f83153e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferItemV3(Context context, Function1 function1) {
        super(context);
        context.getClass();
        this.f83150a = function1;
        u0 u0Var = (u0) androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.dls.do_component_kit.g.dls_ck_layout_offer_item_v3, this, true, null);
        this.f83151c = u0Var;
        DlsTextView dlsTextView = u0Var.x;
        dlsTextView.getClass();
        this.f83152d = dlsTextView;
        DlsTextView dlsTextView2 = u0Var.w;
        dlsTextView2.getClass();
        this.f83153e = dlsTextView2;
        setOnClickListener(this);
        setOrientation(1);
        setGravity(17);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        in.swiggy.dls.do_component_kit.offerwidget.model.d dVar = this.b;
        if (dVar == null || (str = dVar.f82961a) == null) {
            return;
        }
        this.f83150a.invoke(str);
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.offerwidget.model.d model) {
        model.getClass();
        this.b = model;
        u0 u0Var = this.f83151c;
        View view = u0Var.f10142e;
        RecyclerView recyclerView = u0Var.y;
        Context context = getContext();
        context.getClass();
        DoTextInfoV2 doTextInfoV2 = model.b;
        ArrayList arrayList = model.f82969j;
        String str = doTextInfoV2.f79601a;
        str.getClass();
        String string = context.getString(in.swiggy.dls.do_component_kit.j.do_ck_rdp_prebook_offer_content_desc, str);
        string.getClass();
        view.setContentDescription(string);
        Context context2 = getContext();
        context2.getClass();
        SpannableStringBuilder spannableStringBuilderB = e.b(context2, doTextInfoV2, null);
        DlsTextView dlsTextView = this.f83152d;
        dlsTextView.setText(spannableStringBuilderB);
        TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
        if (textStyleV2 == null) {
            textStyleV2 = TextStyleV2.HEADER1_NEUTRAL_BOLD;
        }
        dlsTextView.setTextStyleV2(textStyleV2);
        Context context3 = getContext();
        context3.getClass();
        String str2 = model.f82963d;
        String str3 = model.f82964e;
        in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
        if (!StringsKt.T(str3)) {
            eVar = e.a(eVar, new androidx.compose.foundation.lazy.staggeredgrid.j(str3, 14).B(), TextColor.COLOR_PRIMARY, null);
            eVar.i(" ");
        }
        if (!StringsKt.T(str2)) {
            eVar = e.a(eVar, new androidx.compose.foundation.lazy.staggeredgrid.j(str2, 14).B(), TextColor.TEXT_COLOR_LOW_EMPHASIS, null);
        }
        SpannableStringBuilder spannableStringBuilderA = eVar.a(context3);
        boolean zT = StringsKt.T(str2);
        boolean z = true;
        boolean z2 = (zT && StringsKt.T(str3)) ? false : true;
        DlsTextView dlsTextView2 = this.f83153e;
        dlsTextView2.setText(spannableStringBuilderA);
        int i2 = 8;
        dlsTextView2.setVisibility(z2 ? 0 : 8);
        in.swiggy.android.fragments.outletTiming.a aVar = new in.swiggy.android.fragments.outletTiming.a(arrayList);
        recyclerView.setLayoutManager(new OfferItemV3$setDataModel$layoutManager$1(getContext(), 0, false));
        recyclerView.setAdapter(aVar);
        if (arrayList.isEmpty()) {
            z = false;
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((in.swiggy.dls.do_component_kit.offerwidget.model.c) it.next()).f82960e.f79684a) {
                }
            }
            z = false;
        }
        new Handler().postDelayed(new androidx.camera.camera2.interop.a(z, this, i2), 800L);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.offerwidget.model.d m458getDataModel() {
        return this.b;
    }
}
