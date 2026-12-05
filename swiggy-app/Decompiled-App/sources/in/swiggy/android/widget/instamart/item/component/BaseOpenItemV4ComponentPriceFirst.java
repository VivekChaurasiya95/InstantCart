package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.util.AttributeSet;
import androidx.viewbinding.a;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\tJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010'\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8$X¤\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/BaseOpenItemV4ComponentPriceFirst;", "Landroidx/viewbinding/a;", "VB", "Lin/swiggy/android/widget/instamart/item/component/BaseItemV4Component;", "Lin/swiggy/dls/im/componentkit/items/b0;", "", "accessibilityEnabled", "", "setAccessibilityGoToCartView", "(Z)V", "Lin/swiggy/dls/im/componentkit/items/n0;", "model", "setUpdatedDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "favorite", "setFavorite", "Lin/swiggy/android/dls/addbutton/g;", "addButtonDataModel", "setAddButton", "(Lin/swiggy/android/dls/addbutton/g;)V", "", "quantity", "setQuantity", "(I)V", "Lin/swiggy/android/widget/instamart/item/component/k0;", "w", "Lin/swiggy/android/widget/instamart/item/component/k0;", "getDescriptionBinder$widget_instamart_item", "()Lin/swiggy/android/widget/instamart/item/component/k0;", "setDescriptionBinder$widget_instamart_item", "(Lin/swiggy/android/widget/instamart/item/component/k0;)V", "descriptionBinder", "Lin/swiggy/android/widget/instamart/item/component/m0;", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "Lin/swiggy/android/widget/instamart/item/component/m0;", "getImageBinder$widget_instamart_item", "()Lin/swiggy/android/widget/instamart/item/component/m0;", "setImageBinder$widget_instamart_item", "(Lin/swiggy/android/widget/instamart/item/component/m0;)V", "imageBinder", "Lin/swiggy/android/dls/addbutton/AddItemButtonV2;", "getAddToCart", "()Lin/swiggy/android/dls/addbutton/AddItemButtonV2;", "addToCart", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BaseOpenItemV4ComponentPriceFirst<VB extends androidx.viewbinding.a> extends BaseItemV4Component<VB> implements in.swiggy.dls.im.componentkit.items.b0 {

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public k0 descriptionBinder;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public m0 imageBinder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseOpenItemV4ComponentPriceFirst(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
    }

    private final void setAccessibilityGoToCartView(boolean accessibilityEnabled) {
        if (accessibilityEnabled) {
            AddItemButtonV2 addToCart = getAddToCart();
            in.swiggy.android.widget.instamart.item.kit.marker.c.B(addToCart, addToCart.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_goto_cart_cta_text), addToCart.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_button), addToCart.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_cart), 92);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void B() {
        m0 m0Var = this.imageBinder;
        if (m0Var != null) {
            m0Var.e();
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void E(in.swiggy.dls.im.componentkit.items.a1 a1Var, float f2) {
        k0 k0Var = this.descriptionBinder;
        if (k0Var != null) {
            k0Var.e(f2);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void F(in.swiggy.dls.im.componentkit.items.a1 a1Var, float f2) {
        k0 k0Var = this.descriptionBinder;
        if (k0Var != null) {
            k0Var.l(a1Var, f2);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void G(in.swiggy.dls.im.componentkit.items.n0 n0Var, boolean z) {
        List listA;
        List listA2;
        D(null);
        m0 m0Var = this.imageBinder;
        if (m0Var != null) {
            m0Var.reset();
        }
        k0 k0Var = this.descriptionBinder;
        if (k0Var != null) {
            k0Var.reset();
        }
        getToolTipTargets().clear();
        m0 m0Var2 = this.imageBinder;
        if (m0Var2 != null) {
            m0Var2.c(n0Var);
        }
        k0 k0Var2 = this.descriptionBinder;
        if (k0Var2 != null) {
            k0Var2.c(n0Var);
        }
        D(n0Var.n0);
        if (!z) {
            setAddButton(n0Var.r);
        }
        m0 m0Var3 = this.imageBinder;
        if (m0Var3 != null && (listA2 = m0Var3.a()) != null) {
            getToolTipTargets().addAll(listA2);
        }
        k0 k0Var3 = this.descriptionBinder;
        if (k0Var3 != null && (listA = k0Var3.a()) != null) {
            getToolTipTargets().addAll(listA);
        }
        BaseItemV4Component.y(this);
        setAccessibilityGoToCartView(n0Var.R);
    }

    @Override // in.swiggy.dls.im.componentkit.items.b0
    public final void b(boolean z) {
        k0 k0Var = this.descriptionBinder;
        if (k0Var != null) {
            k0Var.b(z);
        }
    }

    @NotNull
    public abstract AddItemButtonV2 getAddToCart();

    /* JADX INFO: renamed from: getDescriptionBinder$widget_instamart_item, reason: from getter */
    public final k0 getDescriptionBinder() {
        return this.descriptionBinder;
    }

    /* JADX INFO: renamed from: getImageBinder$widget_instamart_item, reason: from getter */
    public final m0 getImageBinder() {
        return this.imageBinder;
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m0 m0Var = this.imageBinder;
        if (m0Var != null) {
            m0Var.d();
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void q() {
        m0 m0Var = this.imageBinder;
        if (m0Var != null) {
            m0Var.i();
        }
    }

    public void setAddButton(@NotNull in.swiggy.android.dls.addbutton.g addButtonDataModel) {
        addButtonDataModel.getClass();
        in.swiggy.dls.im.componentkit.items.n0 n0VarM315getDataModel = m315getDataModel();
        if (n0VarM315getDataModel == null || !n0VarM315getDataModel.f83923m) {
            getAddToCart().setVisibility(8);
            return;
        }
        AddItemButtonV2 addToCart = getAddToCart();
        addToCart.setVisibility(0);
        addToCart.setDataModel(addButtonDataModel);
    }

    public final void setDescriptionBinder$widget_instamart_item(k0 k0Var) {
        this.descriptionBinder = k0Var;
    }

    public final void setFavorite(boolean favorite) {
        m0 m0Var = this.imageBinder;
        if (m0Var != null) {
            m0Var.h(favorite);
        }
    }

    public final void setImageBinder$widget_instamart_item(m0 m0Var) {
        this.imageBinder = m0Var;
    }

    public final void setQuantity(int quantity) {
        getAddToCart().B(quantity);
    }

    public final void setUpdatedDataModel(in.swiggy.dls.im.componentkit.items.n0 model) {
        if (model == null || model == m315getDataModel()) {
            return;
        }
        n(model);
        G(model, true);
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void v() {
        m0 m0Var = this.imageBinder;
        if (m0Var != null) {
            m0Var.b();
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final boolean x(String str, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        m0 m0Var;
        str.getClass();
        return s() && (m0Var = this.imageBinder) != null && m0Var.f(str, function0, function1, function2, function3);
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void z() {
        m0 m0Var = this.imageBinder;
        if (m0Var != null) {
            m0Var.g();
        }
    }
}
