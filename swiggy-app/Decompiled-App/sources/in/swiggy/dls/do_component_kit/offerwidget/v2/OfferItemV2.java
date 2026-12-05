package in.swiggy.dls.do_component_kit.offerwidget.v2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.do_component_kit.databinding.t0;
import in.swiggy.dls.do_component_kit.j;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v2/OfferItemV2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/d;", "Landroid/view/View$OnClickListener;", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/d;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/d;)V", "Landroid/graphics/drawable/Drawable;", "i", "Lkotlin/Lazy;", "getChevronDrawable", "()Landroid/graphics/drawable/Drawable;", "chevronDrawable", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"ViewConstructor"})
public final class OfferItemV2 extends ConstraintLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f83078j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f83079a;
    public in.swiggy.dls.do_component_kit.offerwidget.model.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t0 f83080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f83081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f83082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DlsTextView f83083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DlsTextView f83084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dls.titleBar.delegate.f f83085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final Lazy chevronDrawable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferItemV2(Context context, Function1 function1) {
        super(context);
        context.getClass();
        this.f83079a = function1;
        t0 t0Var = (t0) h.d(LayoutInflater.from(context), in.swiggy.dls.do_component_kit.g.dls_ck_layout_offer_item_v2, this, true, null);
        this.f83080c = t0Var;
        ImageView imageView = t0Var.x;
        imageView.getClass();
        this.f83081d = imageView;
        DlsTextView dlsTextView = t0Var.z;
        dlsTextView.getClass();
        this.f83082e = dlsTextView;
        DlsTextView dlsTextView2 = t0Var.w;
        dlsTextView2.getClass();
        this.f83083f = dlsTextView2;
        DlsTextView dlsTextView3 = t0Var.y;
        dlsTextView3.getClass();
        this.f83084g = dlsTextView3;
        this.f83085h = new in.swiggy.android.dls.titleBar.delegate.f(this, 28);
        this.chevronDrawable = LazyKt.lazy(new b(0, this));
        setOnClickListener(this);
    }

    private final Drawable getChevronDrawable() {
        return (Drawable) this.chevronDrawable.getF87262a();
    }

    public static in.swiggy.android.dls.span.e l(in.swiggy.android.dls.span.e eVar, List list, TextColor textColor, String str) {
        Iterator it = list.iterator();
        while (true) {
            in.swiggy.android.dls.span.e eVarL = eVar;
            while (it.hasNext()) {
                in.swiggy.dls.common_component_kit.util.htmlparser.c cVar = (in.swiggy.dls.common_component_kit.util.htmlparser.c) it.next();
                if (cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.a) {
                    in.swiggy.dls.common_component_kit.util.htmlparser.a aVar = (in.swiggy.dls.common_component_kit.util.htmlparser.a) cVar;
                    eVarL = l(eVar, aVar.b, textColor, aVar.f79773a);
                } else if (cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.b) {
                    if (Intrinsics.e(str, "del")) {
                        eVar.i(((in.swiggy.dls.common_component_kit.util.htmlparser.b) cVar).f79774a);
                        eVar.b(textColor);
                        eVar.f();
                    } else {
                        eVar.i(((in.swiggy.dls.common_component_kit.util.htmlparser.b) cVar).f79774a);
                        eVar.b(textColor);
                    }
                }
            }
            return eVarL;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        in.swiggy.dls.do_component_kit.offerwidget.model.d dVar = this.b;
        if (dVar == null || (str = dVar.f82961a) == null) {
            return;
        }
        this.f83079a.invoke(str);
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.offerwidget.model.d model) {
        SpannableStringBuilder spannableStringBuilderA;
        model.getClass();
        this.b = model;
        View view = this.f83080c.f10142e;
        Resources resources = getResources();
        int i2 = j.do_ck_rdp_prebook_offer_content_desc;
        DoTextInfoV2 doTextInfoV2 = model.b;
        in.swiggy.android.dls.imageloading.e eVar = model.f82965f;
        String str = model.f82964e;
        String str2 = model.f82963d;
        String str3 = model.f82962c;
        view.setContentDescription(resources.getString(i2, doTextInfoV2.f79601a));
        String str4 = doTextInfoV2.f79601a;
        TextColor textColor = doTextInfoV2.b;
        in.swiggy.android.dls.span.e eVar2 = new in.swiggy.android.dls.span.e();
        eVar2.i(str4);
        Drawable chevronDrawable = getChevronDrawable();
        if (chevronDrawable != null) {
            eVar2.i(" ");
            com.payu.otpparser.d.O(eVar2, new ImageSpan(chevronDrawable, 2), textColor, 4);
            Context context = getContext();
            context.getClass();
            spannableStringBuilderA = eVar2.a(context);
        } else {
            Context context2 = getContext();
            context2.getClass();
            spannableStringBuilderA = eVar2.a(context2);
        }
        DlsTextView dlsTextView = this.f83082e;
        dlsTextView.setText(spannableStringBuilderA);
        dlsTextView.setTextColor(textColor);
        dlsTextView.setTextStyleV2(TextStyleV2.BODY1_NEUTRAL_BOLD);
        TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
        boolean z = model.f82967h;
        DlsTextView dlsTextView2 = this.f83083f;
        if (z) {
            dlsTextView.setTextStyleV2(TextStyleV2.SUBHEADING1_NEUTRAL_BOLD);
            dlsTextView2.setTextStyleV2(TextStyleV2.BODY2_NEUTRAL_MEDIUM);
        }
        DlsTextView dlsTextView3 = this.f83084g;
        dlsTextView3.setText(str3);
        in.swiggy.android.dls.span.e eVar3 = new in.swiggy.android.dls.span.e();
        if (!StringsKt.T(str)) {
            eVar3 = l(eVar3, new androidx.compose.foundation.lazy.staggeredgrid.j(str, 14).B(), TextColor.COLOR_PRIMARY, null);
            eVar3.i(" ");
        }
        if (!StringsKt.T(str2)) {
            eVar3 = l(eVar3, new androidx.compose.foundation.lazy.staggeredgrid.j(str2, 14).B(), TextColor.TEXT_COLOR_MED_EMPHASIS, null);
        }
        Context context3 = getContext();
        context3.getClass();
        dlsTextView2.setText(eVar3.a(context3));
        int i3 = 0;
        dlsTextView3.setVisibility(StringsKt.T(str3) ? 8 : 0);
        if (StringsKt.T(str2) && StringsKt.T(str)) {
            i3 = 8;
        }
        dlsTextView2.setVisibility(i3);
        eVar.f45174c.a(eVar.b.b((int) androidx.compose.ui.contentcapture.b.c(65.0f, getContext()), -1, eVar.f45173a), this.f83081d, this.f83085h);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.offerwidget.model.d m449getDataModel() {
        return this.b;
    }
}
