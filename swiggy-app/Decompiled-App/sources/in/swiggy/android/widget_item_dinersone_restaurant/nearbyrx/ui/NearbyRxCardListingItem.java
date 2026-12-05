package in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import androidx.databinding.h;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.widget_item_dinersone_restaurant.databinding.i;
import in.swiggy.android.widget_item_dinersone_restaurant.t;
import in.swiggy.android.widget_item_dinersone_restaurant.x;
import in.swiggy.dls.componentkit.l;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.PromotedPosition;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.c;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.e;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/ui/NearbyRxCardListingItem;", "Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/ui/NearbyRxCardParentItem;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/model/a;", "model", "", "setChicletDataModel", "(Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/model/a;)V", "", "favorite", "setFavorite", "(Z)V", "Lin/swiggy/android/widget_item_dinersone_restaurant/t;", "viewModel", "setViewModel", "(Lin/swiggy/android/widget_item_dinersone_restaurant/t;)V", "widget-item-dinersone-restaurant"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NearbyRxCardListingItem extends NearbyRxCardParentItem {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f79323d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f79324c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyRxCardListingItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f79324c = (i) h.d(LayoutInflater.from(context), x.list_item_nearby_rx_card_multiple, this, true, null);
    }

    private final void setChicletDataModel(in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a model) {
        in.swiggy.dls.componentkit.nuggets.a aVar = new in.swiggy.dls.componentkit.nuggets.a(model.f79321l);
        String str = model.f79318i;
        if (str == null) {
            str = "";
        }
        e eVar = new e(aVar, null, new c(str, null, "", TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 16), Boolean.FALSE, null, Boolean.valueOf(model.f79320k), in.swiggy.dls.componentkit.nuggets.imagechicletcard.b.f81211e, model.f79319j, false, model.q, false, PromotedPosition.TOP, null, 23040);
        i iVar = this.f79324c;
        iVar.A.setDataModel(eVar);
        iVar.A.setOnClickListener(new in.swiggy.android.track.v4.fragment.a(model, 21));
    }

    @Override // in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.ui.NearbyRxCardParentItem
    public final void n(in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a aVar) {
        setChicletDataModel(aVar);
        i iVar = this.f79324c;
        View view = iVar.f10142e;
        ConstraintLayout constraintLayout = iVar.B;
        view.getClass();
        setContentDescription(aVar.o.f43904a);
        x0.o(view, new b(aVar, 0));
        iVar.E.setText(aVar.f79311a);
        iVar.C.setText(aVar.f79313d);
        iVar.y.setText(aVar.b);
        iVar.D.setText(aVar.f79314e);
        ArrayList arrayList = aVar.f79317h;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.b) it.next()).b);
        }
        constraintLayout.setContentDescription(getResources().getString(l.dls_ck_restaurant_list_item_content_desc, aVar.f79311a, aVar.f79315f, aVar.f79314e, aVar.b, aVar.f79313d, aVar.f79316g, CollectionsKt.b0(arrayList2, ",", null, null, null, 62)));
        x0.o(constraintLayout, new androidx.viewpager.widget.e(this, 12));
        RestaurantRatingComponent restaurantRatingComponent = iVar.x;
        restaurantRatingComponent.getClass();
        NearbyRxCardParentItem.m(aVar, restaurantRatingComponent);
        CTA cta = aVar.n;
        NormalButton normalButton = iVar.z;
        normalButton.getClass();
        NearbyRxCardParentItem.l(cta, normalButton);
    }

    public final void setFavorite(boolean favorite) {
        this.f79324c.A.setFavorite(favorite);
    }

    public final void setViewModel(@NotNull t viewModel) {
        viewModel.getClass();
        this.f79324c.Z(viewModel);
    }
}
