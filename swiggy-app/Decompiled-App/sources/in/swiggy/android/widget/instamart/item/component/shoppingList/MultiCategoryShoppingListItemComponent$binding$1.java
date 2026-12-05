package in.swiggy.android.widget.instamart.item.component.shoppingList;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget_instamart_item.databinding.x;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class MultiCategoryShoppingListItemComponent$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, x> {
    public static final MultiCategoryShoppingListItemComponent$binding$1 b = new MultiCategoryShoppingListItemComponent$binding$1(2, x.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/widget_instamart_item/databinding/ImCkShoppingListCollectionItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.android.widget_instamart_item.f.im_ck_shopping_list_collection_item, viewGroup);
        int i2 = in.swiggy.android.widget_instamart_item.e.action_cta;
        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (dlsTextView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.background_image;
            ShapeableImageView shapeableImageView = (ShapeableImageView) com.facebook.appevents.c.u(viewGroup, i2);
            if (shapeableImageView != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.card_container;
                ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
                if (constraintLayout != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.chevron_icon;
                    DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsIcon != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.cta_container;
                        if (((LinearLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.heading_wrap_guideline;
                            if (((Guideline) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.image_container;
                                MultiCategoryShoppingListCardImagesComponent multiCategoryShoppingListCardImagesComponent = (MultiCategoryShoppingListCardImagesComponent) com.facebook.appevents.c.u(viewGroup, i2);
                                if (multiCategoryShoppingListCardImagesComponent != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.outer_background_image;
                                    ShapeableImageView shapeableImageView2 = (ShapeableImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (shapeableImageView2 != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.subtitle;
                                        DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (dlsTextView2 != null) {
                                            i2 = in.swiggy.android.widget_instamart_item.e.title;
                                            DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (dlsTextView3 != null) {
                                                return new x(viewGroup, dlsTextView, shapeableImageView, constraintLayout, dlsIcon, multiCategoryShoppingListCardImagesComponent, shapeableImageView2, dlsTextView2, dlsTextView3);
                                            }
                                        }
                                    }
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
