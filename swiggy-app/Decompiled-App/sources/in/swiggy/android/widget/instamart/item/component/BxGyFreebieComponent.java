package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonapp.databinding.y5;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.items.selectButton.SelectableButton;
import in.swiggy.dls.im.componentkit.items.selectButton.SelectableButtonState;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/BxGyFreebieComponent;", "Lin/swiggy/android/widget/instamart/item/component/BaseItemV4Component;", "Lin/swiggy/android/widget_instamart_item/databinding/d;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/dls/im/componentkit/items/n0;", "model", "", "setUpdatedDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "", "favorite", "setFavorite", "(Z)V", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BxGyFreebieComponent extends BaseItemV4Component<in.swiggy.android.widget_instamart_item.databinding.d> {
    public static final /* synthetic */ int y = 0;
    public i0 w;
    public boolean x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BxGyFreebieComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void B() {
        i0 i0Var = this.w;
        if (i0Var != null) {
            i0Var.e();
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void G(in.swiggy.dls.im.componentkit.items.n0 n0Var, boolean z) {
        ArrayList arrayList;
        SelectableButtonState selectableButtonState;
        boolean z2 = false;
        this.x = false;
        D(null);
        i0 i0Var = this.w;
        if (i0Var != null) {
            i0Var.reset();
        }
        in.swiggy.android.dls.databinding.h hVar = getBinding().f79044c.f73819a;
        SwiggyFlowView swiggyFlowView = (SwiggyFlowView) hVar.f44994c;
        DlsTextView dlsTextView = (DlsTextView) hVar.b;
        in.swiggy.android.clusterwidget.databinding.g gVar = (in.swiggy.android.clusterwidget.databinding.g) hVar.f44996e;
        swiggyFlowView.setDataModel(null);
        ((SwiggyFlowView) hVar.f44994c).setVisibility(8);
        ((LinearLayout) gVar.b).setVisibility(8);
        ((DlsStrikethroughTextView) gVar.f31142d).setText((CharSequence) null);
        dlsTextView.setText((CharSequence) null);
        dlsTextView.setVisibility(8);
        getBinding().b.setVisibility(8);
        getBinding().f79045d.setVisibility(8);
        getBinding().f79045d.setOnClickListener(null);
        getToolTipTargets().clear();
        i0 i0Var2 = this.w;
        if (i0Var2 != null) {
            i0Var2.c(n0Var);
        }
        getBinding().f79044c.setDataModel(n0Var);
        D(n0Var.n0);
        in.swiggy.dls.im.componentkit.items.b bVar = n0Var.k0;
        boolean z3 = n0Var.f83923m;
        if (bVar != null) {
            boolean z4 = bVar.f83763d;
            this.x = bVar.f83761a;
            boolean z5 = (z3 && z4) ? false : true;
            getBinding().f79045d.setVisibility(z5 ? 0 : 8);
            if (z5) {
                getBinding().f79045d.setOnClickListener(new e(n0Var, 0));
            } else if (z3 && z4) {
                getBinding().b.setVisibility(0);
                SelectableButton selectableButton = getBinding().b;
                if (bVar.b.b && !this.x) {
                    z2 = true;
                }
                if (z2) {
                    selectableButtonState = SelectableButtonState.TEXT_DISABLED;
                } else {
                    selectableButtonState = this.x ? SelectableButtonState.ICON_ENABLED : SelectableButtonState.TEXT_ENABLED;
                }
                String string = getResources().getString(in.swiggy.android.widget_instamart_item.g.im_ck_select_pass_text);
                string.getClass();
                selectableButton.setDataModel(new in.swiggy.dls.im.componentkit.items.selectButton.c(selectableButtonState, string, new in.swiggy.android.widget.cart.crouton.compose.p(20, bVar, this), new in.swiggy.android.view.filtergroup.s(bVar, 23)));
            }
        }
        i0 i0Var3 = this.w;
        if (i0Var3 != null && (arrayList = i0Var3.f73962d) != null) {
            getToolTipTargets().addAll(arrayList);
        }
        BaseItemV4Component.y(this);
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i0 i0Var = this.w;
        if (i0Var != null) {
            i0Var.d();
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void q() {
        i0 i0Var = this.w;
        if (i0Var != null) {
            i0Var.i();
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final androidx.viewbinding.a r() {
        View.inflate(getContext(), in.swiggy.android.widget_instamart_item.f.im_ck_bxgy_freebie, this);
        int i2 = in.swiggy.android.widget_instamart_item.e.btn_select;
        SelectableButton selectableButton = (SelectableButton) com.facebook.appevents.c.u(this, i2);
        if (selectableButton != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.description_item_container;
            OfferFreebieDescriptionView offerFreebieDescriptionView = (OfferFreebieDescriptionView) com.facebook.appevents.c.u(this, i2);
            if (offerFreebieDescriptionView != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.lock_button_container;
                FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(this, i2);
                if (frameLayout != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.lock_icon;
                    DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(this, i2);
                    if (dlsIcon != null) {
                        return new in.swiggy.android.widget_instamart_item.databinding.d(this, selectableButton, offerFreebieDescriptionView, frameLayout, dlsIcon);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        return null;
    }

    public final void setFavorite(boolean favorite) {
        i0 i0Var = this.w;
        if (i0Var != null) {
            i0Var.h(favorite);
        }
    }

    public final void setUpdatedDataModel(in.swiggy.dls.im.componentkit.items.n0 model) {
        if (model != null) {
            n(model);
            G(model, true);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void t(androidx.viewbinding.a aVar) {
        in.swiggy.android.widget_instamart_item.databinding.d dVar = (in.swiggy.android.widget_instamart_item.databinding.d) aVar;
        dVar.getClass();
        setClipChildren(false);
        dVar.f79046e.setImageTintList(ColorStateList.valueOf(getContext().getColor(in.swiggy.android.widget_instamart_item.b.im_ck_bxgy_lock_border)));
        Context context = getContext();
        context.getClass();
        i0 i0Var = new i0(context, y5.b(this));
        i0Var.f73970l = new in.swiggy.android.view.filtergroup.s(this, 22);
        this.w = i0Var;
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void v() {
        i0 i0Var = this.w;
        if (i0Var != null) {
            i0Var.b();
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final boolean x(String str, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        i0 i0Var;
        str.getClass();
        return s() && (i0Var = this.w) != null && i0Var.f(str, function0, function1, new in.swiggy.android.widget.dish.compose.kit.q(29), new l0(0));
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void z() {
        i0 i0Var = this.w;
        if (i0Var != null) {
            i0Var.g();
        }
    }
}
