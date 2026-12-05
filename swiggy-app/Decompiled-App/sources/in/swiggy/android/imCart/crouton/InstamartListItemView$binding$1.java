package in.swiggy.android.imCart.crouton;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButtonV2;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.imCart.m0;
import in.swiggy.android.imCart.n0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class InstamartListItemView$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.android.imCart.databinding.k> {
    public static final InstamartListItemView$binding$1 b = new InstamartListItemView$binding$1(2, in.swiggy.android.imCart.databinding.k.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/imCart/databinding/ViewImListItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(n0.view_im_list_item, viewGroup);
        int i2 = m0.addButton;
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(viewGroup, i2);
        if (addItemButtonV2 != null) {
            i2 = m0.add_to_cart;
            if (((FrameLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                i2 = m0.btnUnavailable;
                UnavailableItemButtonV2 unavailableItemButtonV2 = (UnavailableItemButtonV2) com.facebook.appevents.c.u(viewGroup, i2);
                if (unavailableItemButtonV2 != null) {
                    i2 = m0.endContainer;
                    if (((ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                        i2 = m0.imageCard;
                        ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                        if (imageCard != null) {
                            i2 = m0.imageCardContainer;
                            MaterialCardView materialCardView = (MaterialCardView) com.facebook.appevents.c.u(viewGroup, i2);
                            if (materialCardView != null) {
                                i2 = m0.sold_out_stamp;
                                AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (appCompatImageView != null) {
                                    i2 = m0.tvItemName;
                                    DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (dlsTextView != null) {
                                        i2 = m0.tvItemPrice;
                                        DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (dlsTextView2 != null) {
                                            i2 = m0.tvItemWeight;
                                            DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (dlsTextView3 != null) {
                                                i2 = m0.tvMrp;
                                                DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (dlsStrikethroughTextView != null) {
                                                    return new in.swiggy.android.imCart.databinding.k(viewGroup, addItemButtonV2, unavailableItemButtonV2, imageCard, materialCardView, appCompatImageView, dlsTextView, dlsTextView2, dlsTextView3, dlsStrikethroughTextView);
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
