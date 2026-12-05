package in.swiggy.dls.im.componentkit.items;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class ShoppingListThreeColumnCardItemComponent$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.dls.im.componentkit.databinding.l> {
    public static final ShoppingListThreeColumnCardItemComponent$binding$1 b = new ShoppingListThreeColumnCardItemComponent$binding$1(2, in.swiggy.dls.im.componentkit.databinding.l.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/im/componentkit/databinding/ImCkShoppingListBasicItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.dls.im.componentkit.e.im_ck_shopping_list_basic_item, viewGroup);
        int i2 = in.swiggy.dls.im.componentkit.d.description;
        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (dlsTextView != null) {
            i2 = in.swiggy.dls.im.componentkit.d.image_card;
            ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
            if (imageCard != null) {
                i2 = in.swiggy.dls.im.componentkit.d.image_container;
                CardView cardView = (CardView) com.facebook.appevents.c.u(viewGroup, i2);
                if (cardView != null) {
                    i2 = in.swiggy.dls.im.componentkit.d.title;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView2 != null) {
                        return new in.swiggy.dls.im.componentkit.databinding.l(viewGroup, dlsTextView, imageCard, cardView, dlsTextView2);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
