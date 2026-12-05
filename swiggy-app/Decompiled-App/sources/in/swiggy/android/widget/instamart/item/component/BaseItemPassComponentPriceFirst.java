package in.swiggy.android.widget.instamart.item.component;

import androidx.viewbinding.a;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.dls.im.componentkit.items.selectButton.SelectableButton;
import in.swiggy.dls.im.componentkit.items.selectButton.SelectableButtonState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u0004\u0018\u00010\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8$X¤\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/BaseItemPassComponentPriceFirst;", "Landroidx/viewbinding/a;", "VB", "Lin/swiggy/android/widget/instamart/item/component/BaseItemV4Component;", "Lin/swiggy/dls/im/componentkit/items/n0;", "model", "", "setUpdatedDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "", "selected", "setPassSelected", "(Z)V", "enabled", "setPassSelectionEnabled", "Lin/swiggy/android/widget/instamart/item/component/m0;", "w", "Lin/swiggy/android/widget/instamart/item/component/m0;", "getImageBinder$widget_instamart_item", "()Lin/swiggy/android/widget/instamart/item/component/m0;", "setImageBinder$widget_instamart_item", "(Lin/swiggy/android/widget/instamart/item/component/m0;)V", "imageBinder", "Lin/swiggy/android/widget/instamart/item/component/k0;", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "Lin/swiggy/android/widget/instamart/item/component/k0;", "getDescriptionBinder$widget_instamart_item", "()Lin/swiggy/android/widget/instamart/item/component/k0;", "setDescriptionBinder$widget_instamart_item", "(Lin/swiggy/android/widget/instamart/item/component/k0;)V", "descriptionBinder", "Lin/swiggy/dls/im/componentkit/items/w;", "getPassDataModel", "()Lin/swiggy/dls/im/componentkit/items/w;", "passDataModel", "Lin/swiggy/dls/im/componentkit/items/selectButton/SelectableButton;", "getSelectPassButton", "()Lin/swiggy/dls/im/componentkit/items/selectButton/SelectableButton;", "selectPassButton", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BaseItemPassComponentPriceFirst<VB extends androidx.viewbinding.a> extends BaseItemV4Component<VB> {
    public static final /* synthetic */ int z = 0;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public m0 imageBinder;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public k0 descriptionBinder;
    public boolean y;

    private final in.swiggy.dls.im.componentkit.items.w getPassDataModel() {
        in.swiggy.dls.im.componentkit.items.n0 dataModel = m315getDataModel();
        if (dataModel != null) {
            return dataModel.j0;
        }
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void G(in.swiggy.dls.im.componentkit.items.n0 n0Var, boolean z2) {
        Function1 function1;
        List listA;
        List listA2;
        this.y = false;
        m0 m0Var = this.imageBinder;
        if (m0Var != null) {
            m0Var.reset();
        }
        k0 k0Var = this.descriptionBinder;
        if (k0Var != null) {
            k0Var.reset();
        }
        getSelectPassButton().setVisibility(8);
        getToolTipTargets().clear();
        m0 m0Var2 = this.imageBinder;
        if (m0Var2 != null) {
            m0Var2.c(n0Var);
        }
        k0 k0Var2 = this.descriptionBinder;
        if (k0Var2 != null) {
            k0Var2.c(n0Var);
        }
        in.swiggy.dls.im.componentkit.items.w wVar = n0Var.j0;
        if (wVar == null) {
            return;
        }
        this.y = wVar.b;
        if (n0Var.f83923m) {
            getSelectPassButton().setVisibility(0);
            getSelectPassButton().setDataModel(H(wVar));
        }
        m0 m0Var3 = this.imageBinder;
        if (m0Var3 != null && (listA2 = m0Var3.a()) != null) {
            getToolTipTargets().addAll(listA2);
        }
        k0 k0Var3 = this.descriptionBinder;
        if (k0Var3 != null && (listA = k0Var3.a()) != null) {
            getToolTipTargets().addAll(listA);
        }
        in.swiggy.dls.im.componentkit.items.n0 dataModel = m315getDataModel();
        if (dataModel == null || (function1 = dataModel.u) == null) {
            return;
        }
        function1.invoke(getToolTipTargets());
    }

    public final in.swiggy.dls.im.componentkit.items.selectButton.c H(in.swiggy.dls.im.componentkit.items.w wVar) {
        SelectableButtonState selectableButtonState;
        if (wVar.f84183c.b && !this.y) {
            selectableButtonState = SelectableButtonState.TEXT_DISABLED;
        } else {
            selectableButtonState = this.y ? SelectableButtonState.ICON_ENABLED : SelectableButtonState.TEXT_ENABLED;
        }
        String string = getResources().getString(in.swiggy.android.widget_instamart_item.g.im_ck_select_pass_text);
        string.getClass();
        return new in.swiggy.dls.im.componentkit.items.selectButton.c(selectableButtonState, string, new in.swiggy.android.widget.cart.crouton.compose.p(18, wVar, this), new a(wVar, 0));
    }

    /* JADX INFO: renamed from: getDescriptionBinder$widget_instamart_item, reason: from getter */
    public final k0 getDescriptionBinder() {
        return this.descriptionBinder;
    }

    /* JADX INFO: renamed from: getImageBinder$widget_instamart_item, reason: from getter */
    public final m0 getImageBinder() {
        return this.imageBinder;
    }

    @NotNull
    public abstract SelectableButton getSelectPassButton();

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m0 m0Var = this.imageBinder;
        if (m0Var != null) {
            m0Var.d();
        }
    }

    public final void setDescriptionBinder$widget_instamart_item(k0 k0Var) {
        this.descriptionBinder = k0Var;
    }

    public final void setImageBinder$widget_instamart_item(m0 m0Var) {
        this.imageBinder = m0Var;
    }

    public final void setPassSelected(boolean selected) {
        this.y = selected;
        in.swiggy.dls.im.componentkit.items.w passDataModel = getPassDataModel();
        if (passDataModel == null) {
            return;
        }
        getSelectPassButton().setDataModel(H(passDataModel));
    }

    public final void setPassSelectionEnabled(boolean enabled) {
        in.swiggy.dls.im.componentkit.items.w passDataModel = getPassDataModel();
        if (passDataModel == null) {
            return;
        }
        getSelectPassButton().setDataModel(H(passDataModel));
    }

    public final void setUpdatedDataModel(in.swiggy.dls.im.componentkit.items.n0 model) {
        if (model != null) {
            setDataModel(model);
        }
    }
}
