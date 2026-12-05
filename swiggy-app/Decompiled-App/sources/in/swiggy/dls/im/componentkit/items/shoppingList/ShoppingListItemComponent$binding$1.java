package in.swiggy.dls.im.componentkit.items.shoppingList;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.cardview.widget.CardView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.databinding.n;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class ShoppingListItemComponent$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, n> {
    public static final ShoppingListItemComponent$binding$1 b = new ShoppingListItemComponent$binding$1(2, n.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/im/componentkit/databinding/ImCkShoppingListItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.dls.im.componentkit.e.im_ck_shopping_list_item, viewGroup);
        int i2 = in.swiggy.dls.im.componentkit.d.action_container;
        FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
        if (frameLayout != null) {
            i2 = in.swiggy.dls.im.componentkit.d.add_button;
            AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(viewGroup, i2);
            if (addItemButtonV2 != null) {
                i2 = in.swiggy.dls.im.componentkit.d.btnUnavailable;
                CardView cardView = (CardView) com.facebook.appevents.c.u(viewGroup, i2);
                if (cardView != null) {
                    i2 = in.swiggy.dls.im.componentkit.d.container;
                    if (((LinearLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                        i2 = in.swiggy.dls.im.componentkit.d.details_container;
                        LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                        if (linearLayout != null) {
                            i2 = in.swiggy.dls.im.componentkit.d.flashSaleView;
                            LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                            if (linearLayout2 != null) {
                                i2 = in.swiggy.dls.im.componentkit.d.imageCard;
                                ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                                if (imageCard != null) {
                                    i2 = in.swiggy.dls.im.componentkit.d.price_container;
                                    LinearLayout linearLayout3 = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (linearLayout3 != null) {
                                        i2 = in.swiggy.dls.im.componentkit.d.quantity_container;
                                        LinearLayout linearLayout4 = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (linearLayout4 != null) {
                                            i2 = in.swiggy.dls.im.componentkit.d.quantity_icon;
                                            ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (imageView != null) {
                                                i2 = in.swiggy.dls.im.componentkit.d.select_button;
                                                ShoppingListItemSelectButton shoppingListItemSelectButton = (ShoppingListItemSelectButton) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (shoppingListItemSelectButton != null) {
                                                    i2 = in.swiggy.dls.im.componentkit.d.selectedCheckBox;
                                                    AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (appCompatCheckBox != null) {
                                                        i2 = in.swiggy.dls.im.componentkit.d.tvItemName;
                                                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (dlsTextView != null) {
                                                            i2 = in.swiggy.dls.im.componentkit.d.tvItemPrice;
                                                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                            if (dlsTextView2 != null) {
                                                                i2 = in.swiggy.dls.im.componentkit.d.tvItemPrice_flashSale;
                                                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                if (dlsTextView3 != null) {
                                                                    i2 = in.swiggy.dls.im.componentkit.d.tvItemPrice_maxSaver;
                                                                    DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                    if (dlsTextView4 != null) {
                                                                        i2 = in.swiggy.dls.im.componentkit.d.tvItemWeight;
                                                                        DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                        if (dlsTextView5 != null) {
                                                                            i2 = in.swiggy.dls.im.componentkit.d.tvMrp;
                                                                            DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                            if (dlsStrikethroughTextView != null) {
                                                                                i2 = in.swiggy.dls.im.componentkit.d.unavailable_text;
                                                                                DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                if (dlsTextView6 != null) {
                                                                                    return new n(viewGroup, frameLayout, addItemButtonV2, cardView, linearLayout, linearLayout2, imageCard, linearLayout3, linearLayout4, imageView, shoppingListItemSelectButton, appCompatCheckBox, dlsTextView, dlsTextView2, dlsTextView3, dlsTextView4, dlsTextView5, dlsStrikethroughTextView, dlsTextView6);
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
