package in.swiggy.android.dls.onelabel;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.q;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.databinding.l;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/dls/onelabel/OneLabel;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/dls/onelabel/f;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/dls/onelabel/f;", "model", "", "setDataModel", "(Lin/swiggy/android/dls/onelabel/f;)V", "Lin/swiggy/android/dls/textview/DlsTextView;", "getTextTitle", "()Lin/swiggy/android/dls/textview/DlsTextView;", "textTitle", "getTextDescription", "textDescription", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OneLabel extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f45177a;
    public f b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneLabel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        OneLabel$binding$1 oneLabel$binding$1 = OneLabel$binding$1.b;
        int i2 = in.swiggy.android.dls.f.themeComponentOneLabel;
        Context context2 = getContext();
        context2.getClass();
        Resources.Theme theme = context2.getTheme();
        theme.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(new androidx.appcompat.view.d(context2, m.O(theme, i2)));
        layoutInflaterFrom.getClass();
        androidx.viewbinding.a aVar = (androidx.viewbinding.a) oneLabel$binding$1.invoke(layoutInflaterFrom, this);
        aVar.getClass();
        this.f45177a = (l) aVar;
        setOutlineProvider(null);
        setImportantForAccessibility(4);
        getTextDescription().setAllCaps(false);
    }

    private final DlsTextView getTextDescription() {
        return this.f45177a.b;
    }

    private final DlsTextView getTextTitle() {
        return this.f45177a.f45008d;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(h.one_label_component_max_width), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(h.one_label_component_height), 1073741824));
    }

    public void setDataModel(@NotNull f model) {
        model.getClass();
        this.b = model;
        DlsTextView textDescription = getTextDescription();
        String str = model.b;
        String str2 = model.f45182a;
        textDescription.setVisibility((str == null || StringsKt.T(str)) ? 8 : 0);
        boolean z = str2.length() > 15 && model.f45186f;
        ImageView imageView = this.f45177a.f45007c;
        imageView.setImageResource(model.f45183c);
        setBackgroundResource(model.f45185e);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        androidx.constraintlayout.widget.e eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
        if (eVar != null) {
            ((ViewGroup.MarginLayoutParams) eVar).height = model.f45184d;
        }
        imageView.setLayoutParams(eVar);
        int visibility = getTextDescription().getVisibility();
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (visibility == 0) {
            DlsTextView textTitle = getTextTitle();
            ViewGroup.LayoutParams layoutParams2 = textTitle.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.setMargins(getResources().getDimensionPixelSize(h.spacing_xx_small), getResources().getDimensionPixelSize(h.spacing_xxx_small), getResources().getDimensionPixelSize(h.spacing_6), 0);
            textTitle.setLayoutParams(marginLayoutParams);
            float dimension = getResources().getDimension(h.one_label_title_translation_y);
            if (!z) {
                f2 = dimension;
            }
            getTextTitle().setTranslationY(f2);
            float dimension2 = getResources().getDimension(h.one_label_description_translation_y_with_s1_title);
            float dimension3 = getResources().getDimension(h.one_label_description_translation_y_with_s2_title);
            if (z) {
                dimension2 = dimension3;
            }
            getTextDescription().setTranslationY(dimension2);
            q qVar = new q();
            qVar.g(this);
            qVar.e(getTextTitle().getId(), 4);
            qVar.b(this);
        } else {
            DlsTextView textTitle2 = getTextTitle();
            ViewGroup.LayoutParams layoutParams3 = textTitle2.getLayoutParams();
            if (layoutParams3 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams2.setMargins(getResources().getDimensionPixelSize(h.spacing_xx_small), 0, getResources().getDimensionPixelSize(h.spacing_6), 0);
            textTitle2.setLayoutParams(marginLayoutParams2);
            getTextTitle().setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            q qVar2 = new q();
            qVar2.g(this);
            qVar2.h(getTextTitle().getId(), 4, 0, 4);
            qVar2.b(this);
        }
        getTextTitle().setText(str2);
        getTextTitle().setTextStyle(z ? TextStyle.DISCOUNT_SUBHEADER2 : TextStyle.DISCOUNT_SUBHEADER1);
        getTextTitle().setAllCaps(false);
        DlsTextView textDescription2 = getTextDescription();
        if (str == null) {
            str = "";
        }
        textDescription2.setText(str);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public f m293getDataModel() {
        return this.b;
    }
}
