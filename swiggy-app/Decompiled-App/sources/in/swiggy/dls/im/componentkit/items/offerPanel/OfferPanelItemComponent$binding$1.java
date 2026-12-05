package in.swiggy.dls.im.componentkit.items.offerPanel;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.appevents.c;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.view.stackedimageview.StackedImagesView;
import in.swiggy.dls.im.componentkit.d;
import in.swiggy.dls.im.componentkit.databinding.h;
import in.swiggy.dls.im.componentkit.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class OfferPanelItemComponent$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, h> {
    public static final OfferPanelItemComponent$binding$1 b = new OfferPanelItemComponent$binding$1(2, h.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/im/componentkit/databinding/ImCkOfferPanelItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(e.im_ck_offer_panel_item, viewGroup);
        int i2 = d.additional_info_container;
        MaterialCardView materialCardView = (MaterialCardView) c.u(viewGroup, i2);
        if (materialCardView != null) {
            i2 = d.additional_info_text;
            DlsTextView dlsTextView = (DlsTextView) c.u(viewGroup, i2);
            if (dlsTextView != null) {
                i2 = d.cardLayout;
                ConstraintLayout constraintLayout = (ConstraintLayout) c.u(viewGroup, i2);
                if (constraintLayout != null) {
                    i2 = d.cashBackLayout;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) c.u(viewGroup, i2);
                    if (constraintLayout2 != null) {
                        i2 = d.container;
                        ConstraintLayout constraintLayout3 = (ConstraintLayout) c.u(viewGroup, i2);
                        if (constraintLayout3 != null) {
                            i2 = d.description_text;
                            DlsTextView dlsTextView2 = (DlsTextView) c.u(viewGroup, i2);
                            if (dlsTextView2 != null) {
                                i2 = d.details_container;
                                MaterialCardView materialCardView2 = (MaterialCardView) c.u(viewGroup, i2);
                                if (materialCardView2 != null) {
                                    i2 = d.stacked_images;
                                    StackedImagesView stackedImagesView = (StackedImagesView) c.u(viewGroup, i2);
                                    if (stackedImagesView != null) {
                                        i2 = d.title_text;
                                        DlsTextView dlsTextView3 = (DlsTextView) c.u(viewGroup, i2);
                                        if (dlsTextView3 != null) {
                                            return new h(viewGroup, materialCardView, dlsTextView, constraintLayout, constraintLayout2, constraintLayout3, dlsTextView2, materialCardView2, stackedImagesView, dlsTextView3);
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
