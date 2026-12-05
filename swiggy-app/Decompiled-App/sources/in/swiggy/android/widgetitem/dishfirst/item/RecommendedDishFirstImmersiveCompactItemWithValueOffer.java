package in.swiggy.android.widgetitem.dishfirst.item;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.g;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.componentkit.databinding.k0;
import in.swiggy.dls.componentkit.databinding.t2;
import in.swiggy.dls.componentkit.menuitem.c0;
import in.swiggy.dls.componentkit.srp.d;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import in.swiggy.dls.im.componentkit.items.tooltip.e;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/widgetitem/dishfirst/item/RecommendedDishFirstImmersiveCompactItemWithValueOffer;", "Lin/swiggy/android/widgetitem/dishfirst/item/c;", "", "Lin/swiggy/dls/componentkit/menuitem/c0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/widgetitem/dishfirst/item/b;", "getBaseBinding", "()Lin/swiggy/android/widgetitem/dishfirst/item/b;", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/c0;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/c0;)V", "", "isUnLocked", "setOfferUnLockedState", "(Z)V", "widget-item-dishfirst"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RecommendedDishFirstImmersiveCompactItemWithValueOffer extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k0 f79469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f79470f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendedDishFirstImmersiveCompactItemWithValueOffer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, RecommendedDishFirstImmersiveCompactItemWithValueOffer$thisBinding$1.b);
        aVarO.getClass();
        this.f79469e = (k0) aVarO;
        this.f79470f = new ArrayList();
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.item.c
    @NotNull
    public b getBaseBinding() {
        k0 k0Var = this.f79469e;
        View view = k0Var.f80550a;
        view.getClass();
        return new b(view, k0Var.f80559k, k0Var.f80555g, k0Var.f80553e, k0Var.f80554f, k0Var.f80558j, k0Var.f80551c, k0Var.b, k0Var.f80560l, k0Var.f80561m, k0Var.f80556h, k0Var.f80557i);
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.item.c
    public final void n(c0 c0Var) {
        c0Var.getClass();
        setPrice(c0Var.f81017a.b);
        setStruckThroughPrice(c0Var.f81025j);
        d dVar = c0Var.F;
        if (dVar != null) {
            o(dVar.f82105h);
        }
        Function1 function1 = c0Var.G;
        if (function1 != null) {
            function1.invoke(this.f79470f);
        }
    }

    public final void o(boolean z) {
        d dVar;
        int paintFlags;
        c0 internalDataModel = getInternalDataModel();
        k0 k0Var = this.f79469e;
        if (internalDataModel == null || (dVar = internalDataModel.F) == null) {
            k0Var.n.f80721a.setVisibility(8);
            return;
        }
        t2 t2Var = k0Var.n;
        AppCompatImageView appCompatImageView = t2Var.f80722c;
        DlsTextView dlsTextView = k0Var.f80556h;
        boolean z2 = dVar.f82105h;
        TextColor textColor = dVar.f82099a;
        if (!z2) {
            this.f79470f.add(new e(CKToolTipType.VALUESAVER, new in.swiggy.android.widget_item_textbanner.c(this, 3)));
        }
        DlsTextView dlsTextView2 = t2Var.f80723d;
        DlsTextView dlsTextView3 = t2Var.f80724e;
        appCompatImageView.setVisibility(z ? 8 : 0);
        dlsTextView3.setTextColor(textColor);
        dlsTextView3.setText(dVar.f82102e);
        int i2 = z ? in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp : in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp;
        ViewGroup.LayoutParams layoutParams = dlsTextView3.getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(getResources().getDimensionPixelSize(i2), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        t2Var.b.setBackgroundColor(getResources().getColor(g.chalkAlpha15));
        Context context = getContext();
        context.getClass();
        appCompatImageView.setImageTintList(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context, dVar.b)));
        dlsTextView2.setTextColor(textColor);
        dlsTextView2.setText(z ? dVar.f82104g : dVar.f82103f);
        if (z) {
            dlsTextView.setTextColor(TextColor.TEXT_COLOR_MED_EMPHASIS);
            paintFlags = dlsTextView.getPaintFlags() | 16;
        } else {
            dlsTextView.setTextColor(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            paintFlags = dlsTextView.getPaintFlags() & (-17);
        }
        dlsTextView.setPaintFlags(paintFlags);
        k0Var.n.f80721a.setVisibility(0);
    }

    public void setDataModel(@NotNull c0 model) {
        model.getClass();
        this.f79470f.clear();
        setInternalDataModel(model);
        m(model);
    }

    public final void setOfferUnLockedState(boolean isUnLocked) {
        o(isUnLocked);
    }

    /* JADX INFO: renamed from: getDataModel, reason: merged with bridge method [inline-methods] */
    public c0 m353getDataModel() {
        return getInternalDataModel();
    }
}
