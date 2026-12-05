package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonapp.databinding.y5;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/OpenItemV4ComponentPriceFirst;", "Lin/swiggy/android/widget/instamart/item/component/BaseOpenItemV4ComponentPriceFirst;", "Lin/swiggy/android/widget_instamart_item/databinding/u;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/dls/addbutton/AddItemButtonV2;", "getAddToCart", "()Lin/swiggy/android/dls/addbutton/AddItemButtonV2;", "addToCart", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OpenItemV4ComponentPriceFirst extends BaseOpenItemV4ComponentPriceFirst<in.swiggy.android.widget_instamart_item.databinding.u> {
    public static final /* synthetic */ int y = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenItemV4ComponentPriceFirst(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.widget.instamart.item.component.BaseOpenItemV4ComponentPriceFirst
    @NotNull
    public AddItemButtonV2 getAddToCart() {
        return ((in.swiggy.android.widget_instamart_item.databinding.u) getBinding()).b;
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final androidx.viewbinding.a r() {
        View.inflate(getContext(), in.swiggy.android.widget_instamart_item.f.im_ck_open_item_v4_price_first, this);
        int i2 = in.swiggy.android.widget_instamart_item.e.add_to_cart;
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(this, i2);
        if (addItemButtonV2 != null) {
            return new in.swiggy.android.widget_instamart_item.databinding.u(this, addItemButtonV2);
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void t(androidx.viewbinding.a aVar) {
        ((in.swiggy.android.widget_instamart_item.databinding.u) aVar).getClass();
        setClipChildren(false);
        Context context = getContext();
        context.getClass();
        setDescriptionBinder$widget_instamart_item(new e0(context, in.swiggy.android.widget_instamart_item.databinding.s.a(this)));
        Context context2 = getContext();
        context2.getClass();
        i0 i0Var = new i0(context2, y5.b(this));
        i0Var.f73970l = new in.swiggy.android.view.filtergroup.s(this, 26);
        setImageBinder$widget_instamart_item(i0Var);
    }
}
