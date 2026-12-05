package in.swiggy.android.dls.onelabel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.databinding.k;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/dls/onelabel/OneBanner;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/dls/onelabel/e;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/dls/onelabel/e;", "model", "", "setDataModel", "(Lin/swiggy/android/dls/onelabel/e;)V", "Lin/swiggy/android/dls/textview/DlsTextView;", "getTextView", "()Lin/swiggy/android/dls/textview/DlsTextView;", "textView", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OneBanner extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f45175a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f45176c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneBanner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, OneBanner$binding$1.b);
        aVarO.getClass();
        this.f45175a = (k) aVarO;
        this.b = getResources().getDimensionPixelSize(h.one_banner_multiline_text_vertical_translation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DlsTextView getTextView() {
        return this.f45175a.f45005c;
    }

    public final void m() {
        DlsTextView textView = getTextView();
        if (!textView.isLaidOut() || textView.isLayoutRequested()) {
            textView.addOnLayoutChangeListener(new com.google.android.material.bottomappbar.a(this, 6));
        } else {
            getTextView().setTranslationY(getTextView().getLineCount() > 1 ? this.b : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
    }

    public final void n(Drawable drawable, ImageView imageView, String str) {
        if (drawable != null) {
            float intrinsicWidth = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
            float dimension = getResources().getDimension(str.equals("BLACK") ? h.one_black_banner_logo_height : h.one_banner_logo_height);
            imageView.getLayoutParams().width = (int) (intrinsicWidth * dimension);
            imageView.getLayoutParams().height = (int) dimension;
            imageView.setImageDrawable(drawable);
            imageView.setVisibility(0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        e eVar = this.f45176c;
        if ((eVar instanceof b) || (eVar instanceof d)) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(h.one_banner_component_width), 1073741824), View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(h.one_banner_component_height), 1073741824));
        } else {
            if (!(eVar instanceof c)) {
                super.onMeasure(i2, i3);
                return;
            }
            if (!Intrinsics.e(((c) eVar).f45180a, "BLACK")) {
                i3 = View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(h.one_lite_banner_logo_20), 1073741824);
            }
            super.onMeasure(i2, i3);
        }
    }

    public void setDataModel(@NotNull e model) {
        int i2;
        int i3;
        model.getClass();
        this.f45176c = model;
        boolean z = model instanceof b;
        getTextView().setVisibility((z || (model instanceof d)) ? 0 : 8);
        k kVar = this.f45175a;
        if (z) {
            setBackgroundResource(i.one_banner_component_background);
            ImageView imageView = kVar.b;
            imageView.setPadding(imageView.getResources().getDimensionPixelSize(h.one_banner_start_margin), imageView.getResources().getDimensionPixelSize(h.one_banner_top_margin), imageView.getResources().getDimensionPixelSize(h.spacing_xx_small), imageView.getResources().getDimensionPixelSize(h.one_banner_top_margin));
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            ((ViewGroup.MarginLayoutParams) eVar).width = -2;
            ((ViewGroup.MarginLayoutParams) eVar).height = -2;
            eVar.v = -1;
            eVar.setMargins(0, 0, 0, 0);
            imageView.setLayoutParams(eVar);
            imageView.setImageResource(i.one_banner_component_logo);
            getTextView().setText(((b) model).f45179a);
            m();
            return;
        }
        if (model instanceof c) {
            ImageView imageView2 = kVar.b;
            ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
            ((ViewGroup.MarginLayoutParams) eVar2).width = -2;
            ((ViewGroup.MarginLayoutParams) eVar2).height = imageView2.getResources().getDimensionPixelSize(h.one_banner_logo_height);
            eVar2.v = getId();
            String str = ((c) model).f45180a;
            if (str.equals("BLACK")) {
                eVar2.setMargins(0, 0, 0, 0);
            } else {
                eVar2.setMargins(imageView2.getResources().getDimensionPixelSize(h.spacing_6), imageView2.getResources().getDimensionPixelSize(h.one_banner_top_margin), imageView2.getResources().getDimensionPixelSize(h.spacing_6), imageView2.getResources().getDimensionPixelSize(h.spacing_6));
            }
            imageView2.setLayoutParams(eVar2);
            Context context = imageView2.getContext();
            if (str.equals("LITE")) {
                i3 = i.one_lite_horizontal_logo;
            } else {
                i3 = str.equals("BLACK") ? i.swiggy_black_logo : i.one_banner_component_logo;
            }
            n(context.getDrawable(i3), imageView2, str);
            imageView2.setPadding(0, 0, 0, 0);
            if (str.equals("BLACK")) {
                setBackgroundResource(0);
                return;
            } else {
                setBackgroundResource(i.rounded_one_banner_20dp);
                return;
            }
        }
        if (!(model instanceof d)) {
            ImageView imageView3 = kVar.b;
            ViewGroup.LayoutParams layoutParams3 = imageView3.getLayoutParams();
            if (layoutParams3 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar3 = (androidx.constraintlayout.widget.e) layoutParams3;
            ((ViewGroup.MarginLayoutParams) eVar3).width = imageView3.getResources().getDimensionPixelSize(h.one_banner_logo_width);
            ((ViewGroup.MarginLayoutParams) eVar3).height = imageView3.getResources().getDimensionPixelSize(h.one_banner_logo_height);
            eVar3.v = getId();
            eVar3.setMargins(imageView3.getResources().getDimensionPixelSize(h.spacing_6), imageView3.getResources().getDimensionPixelSize(h.one_banner_top_margin), imageView3.getResources().getDimensionPixelSize(h.spacing_6), imageView3.getResources().getDimensionPixelSize(h.spacing_6));
            imageView3.setLayoutParams(eVar3);
            imageView3.setPadding(0, 0, 0, 0);
            imageView3.setImageResource(i.one_banner_component_logo);
            setBackgroundResource(i.one_icon_pill_background);
            return;
        }
        setBackgroundResource(i.one_banner_component_background);
        ImageView imageView4 = kVar.b;
        Context context2 = imageView4.getContext();
        d dVar = (d) model;
        String str2 = dVar.f45181a;
        String str3 = dVar.b;
        if (str3.equals("LITE")) {
            i2 = i.one_lite_horizontal_logo;
        } else {
            i2 = str3.equals("BLACK") ? i.swiggy_black_logo : i.one_banner_component_logo;
        }
        n(context2.getDrawable(i2), imageView4, str3);
        imageView4.setPadding(imageView4.getResources().getDimensionPixelSize(h.one_banner_start_margin), imageView4.getResources().getDimensionPixelSize(h.one_banner_top_margin), imageView4.getResources().getDimensionPixelSize(h.spacing_xx_small), imageView4.getResources().getDimensionPixelSize(h.one_banner_top_margin));
        ViewGroup.LayoutParams layoutParams4 = imageView4.getLayoutParams();
        if (layoutParams4 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar4 = (androidx.constraintlayout.widget.e) layoutParams4;
        ((ViewGroup.MarginLayoutParams) eVar4).width = -2;
        ((ViewGroup.MarginLayoutParams) eVar4).height = -2;
        eVar4.v = -1;
        eVar4.setMargins(0, 0, 0, 0);
        imageView4.setLayoutParams(eVar4);
        if (str2 == null || str2.length() <= 0) {
            getTextView().setVisibility(8);
        } else {
            getTextView().setText(str2);
            m();
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public e m292getDataModel() {
        return this.f45176c;
    }
}
