package in.swiggy.dls.im.componentkit.items.shoppingList;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.databinding.o;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class ShoppingListItemSelectButton$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, o> {
    public static final ShoppingListItemSelectButton$binding$1 b = new ShoppingListItemSelectButton$binding$1(2, o.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/im/componentkit/databinding/ImCkShoppingListSelectButtonBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.dls.im.componentkit.e.im_ck_shopping_list_select_button, viewGroup);
        int i2 = in.swiggy.dls.im.componentkit.d.select_button;
        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (dlsTextView != null) {
            i2 = in.swiggy.dls.im.componentkit.d.selected_button;
            LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
            if (linearLayout != null) {
                i2 = in.swiggy.dls.im.componentkit.d.selected_text;
                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView2 != null) {
                    return new o(viewGroup, dlsTextView, linearLayout, dlsTextView2);
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
