package in.swiggy.dls.componentkit.menuitem.dishtagitem;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.i0;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class DishTagItem$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, i0> {
    public static final DishTagItem$binding$1 b = new DishTagItem$binding$1(2, i0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkLayoutDishTagItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_layout_dish_tag_item, viewGroup);
        int i2 = g.tvMetaInfo;
        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (dlsTextView != null) {
            i2 = g.tvMetaInfo2;
            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
            if (dlsTextView2 != null) {
                return new i0(viewGroup, dlsTextView, dlsTextView2);
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
