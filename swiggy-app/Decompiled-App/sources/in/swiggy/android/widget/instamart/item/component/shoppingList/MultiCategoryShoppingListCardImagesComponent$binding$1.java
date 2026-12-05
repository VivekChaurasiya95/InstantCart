package in.swiggy.android.widget.instamart.item.component.shoppingList;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.dls.im.componentkit.databinding.m;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class MultiCategoryShoppingListCardImagesComponent$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, m> {
    public static final MultiCategoryShoppingListCardImagesComponent$binding$1 b = new MultiCategoryShoppingListCardImagesComponent$binding$1(2, m.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/im/componentkit/databinding/ImCkShoppingListCardImagesBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.dls.im.componentkit.e.im_ck_shopping_list_card_images, viewGroup);
        int i2 = in.swiggy.dls.im.componentkit.d.card_container;
        if (((LinearLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
            i2 = in.swiggy.dls.im.componentkit.d.image_center;
            ShapeableImageView shapeableImageView = (ShapeableImageView) com.facebook.appevents.c.u(viewGroup, i2);
            if (shapeableImageView != null) {
                i2 = in.swiggy.dls.im.componentkit.d.image_container_center;
                MaterialCardView materialCardView = (MaterialCardView) com.facebook.appevents.c.u(viewGroup, i2);
                if (materialCardView != null) {
                    i2 = in.swiggy.dls.im.componentkit.d.image_container_left;
                    MaterialCardView materialCardView2 = (MaterialCardView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (materialCardView2 != null) {
                        i2 = in.swiggy.dls.im.componentkit.d.image_container_right;
                        MaterialCardView materialCardView3 = (MaterialCardView) com.facebook.appevents.c.u(viewGroup, i2);
                        if (materialCardView3 != null) {
                            i2 = in.swiggy.dls.im.componentkit.d.image_left;
                            ShapeableImageView shapeableImageView2 = (ShapeableImageView) com.facebook.appevents.c.u(viewGroup, i2);
                            if (shapeableImageView2 != null) {
                                i2 = in.swiggy.dls.im.componentkit.d.image_right;
                                ShapeableImageView shapeableImageView3 = (ShapeableImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (shapeableImageView3 != null) {
                                    return new m(viewGroup, shapeableImageView, materialCardView, materialCardView2, materialCardView3, shapeableImageView2, shapeableImageView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
