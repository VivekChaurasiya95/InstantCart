package in.swiggy.android.widget.clustercard.itemwidget;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.SemiSmallAddButtonV2;
import in.swiggy.dls.im.componentkit.items.selectButton.SelectableButton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class ItemWidgetListItemComponent$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.android.widget.clustercard.databinding.b> {
    public static final ItemWidgetListItemComponent$binding$1 b = new ItemWidgetListItemComponent$binding$1(2, in.swiggy.android.widget.clustercard.databinding.b.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/widget/clustercard/databinding/ItemWidgetListItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.android.widget.clustercard.y.item_widget_list_item, viewGroup);
        int i2 = in.swiggy.android.widget.clustercard.x.action_container;
        FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
        if (frameLayout != null) {
            i2 = in.swiggy.android.widget.clustercard.x.add_button;
            SemiSmallAddButtonV2 semiSmallAddButtonV2 = (SemiSmallAddButtonV2) com.facebook.appevents.c.u(viewGroup, i2);
            if (semiSmallAddButtonV2 != null) {
                i2 = in.swiggy.android.widget.clustercard.x.container;
                ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
                if (constraintLayout != null) {
                    i2 = in.swiggy.android.widget.clustercard.x.details_container;
                    LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                    if (linearLayout != null) {
                        i2 = in.swiggy.android.widget.clustercard.x.imageCard;
                        ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                        if (imageCard != null) {
                            i2 = in.swiggy.android.widget.clustercard.x.price_container;
                            LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                            if (linearLayout2 != null) {
                                i2 = in.swiggy.android.widget.clustercard.x.select_button;
                                SelectableButton selectableButton = (SelectableButton) com.facebook.appevents.c.u(viewGroup, i2);
                                if (selectableButton != null) {
                                    i2 = in.swiggy.android.widget.clustercard.x.sold_out_btn_text;
                                    DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (dlsTextView != null) {
                                        i2 = in.swiggy.android.widget.clustercard.x.sold_out_button;
                                        FrameLayout frameLayout2 = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (frameLayout2 != null) {
                                            i2 = in.swiggy.android.widget.clustercard.x.soldOutStamp;
                                            AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (appCompatImageView != null) {
                                                i2 = in.swiggy.android.widget.clustercard.x.tvItemName;
                                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (dlsTextView2 != null) {
                                                    i2 = in.swiggy.android.widget.clustercard.x.tvItemPrice;
                                                    DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (dlsTextView3 != null) {
                                                        i2 = in.swiggy.android.widget.clustercard.x.tvItemWeight;
                                                        DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (dlsTextView4 != null) {
                                                            i2 = in.swiggy.android.widget.clustercard.x.tvMrp;
                                                            DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                            if (dlsStrikethroughTextView != null) {
                                                                return new in.swiggy.android.widget.clustercard.databinding.b(viewGroup, frameLayout, semiSmallAddButtonV2, constraintLayout, linearLayout, imageCard, linearLayout2, selectableButton, dlsTextView, frameLayout2, appCompatImageView, dlsTextView2, dlsTextView3, dlsTextView4, dlsStrikethroughTextView);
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
