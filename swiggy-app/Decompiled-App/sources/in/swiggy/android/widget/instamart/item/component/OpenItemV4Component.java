package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.items.e1;
import in.swiggy.dls.im.componentkit.items.g1;
import in.swiggy.dls.im.componentkit.items.j1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0012J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/OpenItemV4Component;", "Lin/swiggy/android/widget/instamart/item/component/BaseItemV4Component;", "Lin/swiggy/android/widget_instamart_item/databinding/q;", "Lin/swiggy/dls/im/componentkit/items/b0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/dls/addbutton/g;", "addButtonDataModel", "", "setAddButton", "(Lin/swiggy/android/dls/addbutton/g;)V", "", "accessibilityEnabled", "setAccessibilityGoToCartView", "(Z)V", "Lin/swiggy/dls/im/componentkit/items/n0;", "model", "setUpdatedDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "favorite", "setFavorite", "", "quantity", "setQuantity", "(I)V", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OpenItemV4Component extends BaseItemV4Component<in.swiggy.android.widget_instamart_item.databinding.q> implements in.swiggy.dls.im.componentkit.items.b0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenItemV4Component(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
    }

    private final void setAccessibilityGoToCartView(boolean accessibilityEnabled) {
        if (accessibilityEnabled) {
            AddItemButtonV2 addItemButtonV2 = getBinding().b;
            in.swiggy.android.widget.instamart.item.kit.marker.c.B(addItemButtonV2, addItemButtonV2.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_goto_cart_cta_text), addItemButtonV2.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_button), addItemButtonV2.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_cart), 92);
        }
    }

    private final void setAddButton(in.swiggy.android.dls.addbutton.g addButtonDataModel) {
        in.swiggy.dls.im.componentkit.items.n0 n0VarM315getDataModel = m315getDataModel();
        if (n0VarM315getDataModel == null || !n0VarM315getDataModel.f83923m) {
            getBinding().b.setVisibility(8);
            return;
        }
        AddItemButtonV2 addItemButtonV2 = getBinding().b;
        addItemButtonV2.setVisibility(0);
        addItemButtonV2.setDataModel(addButtonDataModel);
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void B() {
        ImageContainerV4View imageContainerV4View = getBinding().f79188d;
        if (imageContainerV4View.f73803h) {
            imageContainerV4View.f73803h = false;
            j1 j1Var = imageContainerV4View.f73802g;
            if (j1Var != null) {
                j1Var.g();
            }
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void E(in.swiggy.dls.im.componentkit.items.a1 a1Var, float f2) {
        List list;
        DescriptionContainerV4View descriptionContainerV4View = getBinding().f79187c;
        in.swiggy.android.widget_instamart_item.databinding.r rVar = descriptionContainerV4View.f73767c;
        if (rVar.f79197j.getVisibility() == 0) {
            in.swiggy.dls.im.componentkit.items.n0 n0Var = descriptionContainerV4View.b;
            boolean z = false;
            boolean z2 = n0Var != null && n0Var.m0;
            in.swiggy.dls.im.componentkit.items.a aVar = n0Var != null ? n0Var.L : null;
            if (z2 && aVar != null && (list = aVar.f83743a) != null && (!list.isEmpty())) {
                z = true;
            }
            s0.b(rVar.f79197j, z, f2, rVar.f79196i);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void F(in.swiggy.dls.im.componentkit.items.a1 a1Var, float f2) {
        DescriptionContainerV4View descriptionContainerV4View = getBinding().f79187c;
        DlsTextView dlsTextView = descriptionContainerV4View.f73767c.t;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = descriptionContainerV4View.b;
        boolean z = false;
        if (n0Var != null && s0.l(n0Var)) {
            z = true;
        }
        s0.f(dlsTextView, z, a1Var, f2);
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void G(in.swiggy.dls.im.componentkit.items.n0 n0Var, boolean z) {
        D(null);
        in.swiggy.android.widget_instamart_item.databinding.q binding = getBinding();
        binding.f79188d.o();
        binding.f79187c.l();
        getToolTipTargets().clear();
        getBinding().f79188d.setDataModel(n0Var);
        getBinding().f79187c.setDataModel(n0Var);
        D(n0Var.n0);
        if (!z) {
            setAddButton(n0Var.r);
        }
        getToolTipTargets().addAll(getBinding().f79188d.getTooltipTargets());
        getToolTipTargets().addAll(getBinding().f79187c.getTooltipTargets());
        BaseItemV4Component.y(this);
        setAccessibilityGoToCartView(n0Var.R);
    }

    @Override // in.swiggy.dls.im.componentkit.items.b0
    public final void b(boolean z) {
        getBinding().f79187c.b(z);
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u0 u0Var = getBinding().f79188d.f73805j;
        if (u0Var != null) {
            u0Var.d();
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void q() {
        ImageContainerV4View imageContainerV4View = getBinding().f79188d;
        imageContainerV4View.f73803h = false;
        j1 j1Var = imageContainerV4View.f73802g;
        if (j1Var == null || !Intrinsics.e(j1Var.f83861i, g1.f83840a)) {
            return;
        }
        j1Var.f83861i = e1.f83824a;
        j1Var.f83862j = false;
        j1Var.f83865m = false;
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final androidx.viewbinding.a r() {
        View.inflate(getContext(), in.swiggy.android.widget_instamart_item.f.im_ck_open_item_v4, this);
        int i2 = in.swiggy.android.widget_instamart_item.e.add_to_cart;
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(this, i2);
        if (addItemButtonV2 != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.description_item_container;
            DescriptionContainerV4View descriptionContainerV4View = (DescriptionContainerV4View) com.facebook.appevents.c.u(this, i2);
            if (descriptionContainerV4View != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.top_item_container;
                ImageContainerV4View imageContainerV4View = (ImageContainerV4View) com.facebook.appevents.c.u(this, i2);
                if (imageContainerV4View != null) {
                    return new in.swiggy.android.widget_instamart_item.databinding.q(this, addItemButtonV2, descriptionContainerV4View, imageContainerV4View);
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        return null;
    }

    public final void setFavorite(boolean favorite) {
        in.swiggy.dls.im.componentkit.models.k kVar;
        ImageContainerV4View imageContainerV4View = getBinding().f79188d;
        in.swiggy.dls.im.componentkit.utils.c cVar = imageContainerV4View.b;
        if (cVar != null) {
            in.swiggy.dls.im.componentkit.items.n0 n0Var = imageContainerV4View.f73799d;
            cVar.d((n0Var == null || (kVar = n0Var.U) == null) ? null : kVar.f84234a, favorite);
        }
    }

    public final void setQuantity(int quantity) {
        getBinding().b.B(quantity);
    }

    public final void setUpdatedDataModel(in.swiggy.dls.im.componentkit.items.n0 model) {
        if (model != null) {
            n(model);
            G(model, true);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void v() {
        ImageContainerV4View imageContainerV4View = getBinding().f79188d;
        if (imageContainerV4View.f73803h) {
            return;
        }
        imageContainerV4View.f73803h = true;
        j1 j1Var = imageContainerV4View.f73802g;
        if (j1Var != null) {
            j1Var.c();
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final boolean x(String str, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        str.getClass();
        if (s()) {
            return getBinding().f79188d.n(str, function0, function1, function2, function3);
        }
        return false;
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void z() {
        u0 u0Var = getBinding().f79188d.f73805j;
        if (u0Var != null) {
            u0Var.d();
        }
    }
}
