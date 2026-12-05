package in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.core.view.x0;
import androidx.databinding.h;
import com.google.android.material.imageview.ShapeableImageView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.widget_item_dinersone_restaurant.databinding.j;
import in.swiggy.android.widget_item_dinersone_restaurant.x;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/ui/NearbyRxCardSingleItem;", "Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/ui/NearbyRxCardParentItem;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/dls/imageloading/e;", "imageData", "", "setRXImage", "(Lin/swiggy/android/dls/imageloading/e;)V", "Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/model/a;", "model", "setAccessibility", "(Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/model/a;)V", "widget-item-dinersone-restaurant"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NearbyRxCardSingleItem extends NearbyRxCardParentItem {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f79326d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f79327c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyRxCardSingleItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f79327c = (j) h.d(LayoutInflater.from(context), x.list_item_nearby_rx_card_single, this, true, null);
    }

    private final void setAccessibility(in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a model) {
        setContentDescription(model.o.f43904a);
        x0.o(this.f79327c.f10142e, new b(model, 1));
    }

    private final void setRXImage(e imageData) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(g.dimen_112dp);
        String strB = imageData.b.b(dimensionPixelSize, dimensionPixelSize, imageData.f45173a);
        in.swiggy.android.dls.imageloading.g gVar = imageData.f45174c;
        ShapeableImageView shapeableImageView = this.f79327c.C;
        shapeableImageView.getClass();
        gVar.a(strB, shapeableImageView, new in.swiggy.android.mxn_common.helpers.b(25));
    }

    @Override // in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.ui.NearbyRxCardParentItem
    public final void n(in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a aVar) {
        getLayoutParams().width = (int) (((double) getResources().getDisplayMetrics().widthPixels) * 0.8366d);
        setAccessibility(aVar);
        setRXImage(aVar.f79321l);
        CTA cta = aVar.f79322m;
        j jVar = this.f79327c;
        jVar.C.setOnClickListener(new a(cta, 1));
        jVar.D.setText(aVar.f79311a);
        DlsTextView dlsTextView = jVar.z;
        dlsTextView.setText(aVar.f79318i);
        dlsTextView.setAllCaps(false);
        jVar.B.setText(aVar.f79313d);
        jVar.y.setText(aVar.b);
        RestaurantRatingComponent restaurantRatingComponent = jVar.x;
        restaurantRatingComponent.getClass();
        NearbyRxCardParentItem.m(aVar, restaurantRatingComponent);
        CTA cta2 = aVar.n;
        NormalButton normalButton = jVar.A;
        normalButton.getClass();
        NearbyRxCardParentItem.l(cta2, normalButton);
    }
}
