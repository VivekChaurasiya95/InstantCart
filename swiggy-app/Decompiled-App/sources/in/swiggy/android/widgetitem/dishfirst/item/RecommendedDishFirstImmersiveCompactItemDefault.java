package in.swiggy.android.widgetitem.dishfirst.item;

import android.content.Context;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.j0;
import in.swiggy.dls.componentkit.menuitem.c0;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/widgetitem/dishfirst/item/RecommendedDishFirstImmersiveCompactItemDefault;", "Lin/swiggy/android/widgetitem/dishfirst/item/c;", "", "Lin/swiggy/dls/componentkit/menuitem/c0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/widgetitem/dishfirst/item/b;", "getBaseBinding", "()Lin/swiggy/android/widgetitem/dishfirst/item/b;", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/c0;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/c0;)V", "Landroid/text/Spanned;", "price", "setPrice", "(Landroid/text/Spanned;)V", "", "setStruckThroughPrice", "(Ljava/lang/String;)V", "Lin/swiggy/android/dls/textview/DlsTextView;", "getActualPriceText", "()Lin/swiggy/android/dls/textview/DlsTextView;", "actualPriceText", "widget-item-dishfirst"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RecommendedDishFirstImmersiveCompactItemDefault extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j0 f79468e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendedDishFirstImmersiveCompactItemDefault(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, RecommendedDishFirstImmersiveCompactItemDefault$thisBinding$1.b);
        aVarO.getClass();
        this.f79468e = (j0) aVarO;
    }

    private final DlsTextView getActualPriceText() {
        return this.f79468e.b;
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.item.c
    @NotNull
    public b getBaseBinding() {
        j0 j0Var = this.f79468e;
        View view = j0Var.f80524a;
        view.getClass();
        return new b(view, j0Var.f80533k, j0Var.f80529g, j0Var.f80527e, j0Var.f80528f, j0Var.f80532j, j0Var.f80526d, j0Var.f80525c, j0Var.f80534l, j0Var.f80535m, j0Var.f80530h, j0Var.f80531i);
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.item.c
    public final void n(c0 c0Var) {
        c0Var.getClass();
        setPrice(c0Var.f81017a.b);
        setStruckThroughPrice(c0Var.f81025j);
    }

    public void setDataModel(@NotNull c0 model) {
        model.getClass();
        setInternalDataModel(model);
        m(model);
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.item.c
    public void setPrice(Spanned price) {
        super.setPrice(price);
        b0.r(getActualPriceText(), price);
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.item.c
    public void setStruckThroughPrice(String price) {
        super.setStruckThroughPrice(price);
        if (price == null || StringsKt.T(price)) {
            getActualPriceText().setVisibility(8);
            getStruckThroughPrice().setVisibility(8);
            getPriceText().setVisibility(0);
        } else {
            getPriceText().setVisibility(8);
            getActualPriceText().setVisibility(0);
            getStruckThroughPrice().setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: merged with bridge method [inline-methods] */
    public c0 m352getDataModel() {
        return getInternalDataModel();
    }
}
