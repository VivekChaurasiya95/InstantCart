package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.dls.im.componentkit.items.selectButton.SelectableButton;
import in.swiggy.dls.im.componentkit.items.selectButton.SelectableButtonState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/ItemPassComponent;", "Lin/swiggy/android/widget/instamart/item/component/BaseItemV4Component;", "Lin/swiggy/android/widget_instamart_item/databinding/k;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/dls/im/componentkit/items/n0;", "model", "", "setUpdatedDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "", "selected", "setPassSelected", "(Z)V", "enabled", "setPassSelectionEnabled", "Lin/swiggy/dls/im/componentkit/items/w;", "getPassDataModel", "()Lin/swiggy/dls/im/componentkit/items/w;", "passDataModel", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemPassComponent extends BaseItemV4Component<in.swiggy.android.widget_instamart_item.databinding.k> {
    public static final /* synthetic */ int x = 0;
    public boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemPassComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
    }

    private final in.swiggy.dls.im.componentkit.items.w getPassDataModel() {
        in.swiggy.dls.im.componentkit.items.n0 n0VarM315getDataModel = m315getDataModel();
        if (n0VarM315getDataModel != null) {
            return n0VarM315getDataModel.j0;
        }
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void G(in.swiggy.dls.im.componentkit.items.n0 n0Var, boolean z) {
        Function1 function1;
        this.w = false;
        in.swiggy.android.widget_instamart_item.databinding.k binding = getBinding();
        binding.f79136d.o();
        binding.f79135c.l();
        binding.b.setVisibility(8);
        getToolTipTargets().clear();
        getBinding().f79136d.setDataModel(n0Var);
        getBinding().f79135c.setDataModel(n0Var);
        in.swiggy.dls.im.componentkit.items.w wVar = n0Var.j0;
        if (wVar == null) {
            return;
        }
        this.w = wVar.b;
        if (n0Var.f83923m) {
            getBinding().b.setVisibility(0);
            getBinding().b.setDataModel(H(wVar));
        }
        getToolTipTargets().addAll(getBinding().f79135c.getTooltipTargets());
        in.swiggy.dls.im.componentkit.items.n0 n0VarM315getDataModel = m315getDataModel();
        if (n0VarM315getDataModel == null || (function1 = n0VarM315getDataModel.u) == null) {
            return;
        }
        function1.invoke(getToolTipTargets());
    }

    public final in.swiggy.dls.im.componentkit.items.selectButton.c H(in.swiggy.dls.im.componentkit.items.w wVar) {
        SelectableButtonState selectableButtonState;
        if (wVar.f84183c.b && !this.w) {
            selectableButtonState = SelectableButtonState.TEXT_DISABLED;
        } else {
            selectableButtonState = this.w ? SelectableButtonState.ICON_ENABLED : SelectableButtonState.TEXT_ENABLED;
        }
        String string = getResources().getString(in.swiggy.android.widget_instamart_item.g.im_ck_select_pass_text);
        string.getClass();
        return new in.swiggy.dls.im.componentkit.items.selectButton.c(selectableButtonState, string, new in.swiggy.android.widget.cart.crouton.compose.p(21, wVar, this), new a(wVar, 1));
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final androidx.viewbinding.a r() {
        View.inflate(getContext(), in.swiggy.android.widget_instamart_item.f.im_ck_item_pass, this);
        int i2 = in.swiggy.android.widget_instamart_item.e.btn_select_pass;
        SelectableButton selectableButton = (SelectableButton) com.facebook.appevents.c.u(this, i2);
        if (selectableButton != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.description_item_container;
            DescriptionContainerV4View descriptionContainerV4View = (DescriptionContainerV4View) com.facebook.appevents.c.u(this, i2);
            if (descriptionContainerV4View != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.top_item_container;
                ImageContainerV4View imageContainerV4View = (ImageContainerV4View) com.facebook.appevents.c.u(this, i2);
                if (imageContainerV4View != null) {
                    return new in.swiggy.android.widget_instamart_item.databinding.k(this, selectableButton, descriptionContainerV4View, imageContainerV4View);
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        return null;
    }

    public final void setPassSelected(boolean selected) {
        this.w = selected;
        in.swiggy.dls.im.componentkit.items.w passDataModel = getPassDataModel();
        if (passDataModel == null) {
            return;
        }
        getBinding().b.setDataModel(H(passDataModel));
    }

    public final void setPassSelectionEnabled(boolean enabled) {
        in.swiggy.dls.im.componentkit.items.w passDataModel = getPassDataModel();
        if (passDataModel == null) {
            return;
        }
        getBinding().b.setDataModel(H(passDataModel));
    }

    public final void setUpdatedDataModel(in.swiggy.dls.im.componentkit.items.n0 model) {
        if (model != null) {
            setDataModel(model);
        }
    }
}
