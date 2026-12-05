package in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dls.cardcontainer.d;
import in.swiggy.android.dls.cardcontainer.n;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.widget_item_dinersone_restaurant.databinding.k;
import in.swiggy.android.widget_item_dinersone_restaurant.t;
import in.swiggy.android.widget_item_dinersone_restaurant.x;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u000f¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/ui/NearbyRxCardViewAllItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/model/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/model/a;", "model", "", "setDataModel", "(Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/model/a;)V", "Lin/swiggy/android/widget_item_dinersone_restaurant/t;", "viewModel", "setViewModel", "(Lin/swiggy/android/widget_item_dinersone_restaurant/t;)V", "value", "a", "Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/model/a;", "setModel", "widget-item-dinersone-restaurant"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NearbyRxCardViewAllItem extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f79328c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a model;
    public final k b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyRxCardViewAllItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = (k) h.d(LayoutInflater.from(context), x.list_item_nearby_rx_card_view_all, this, true, null);
    }

    private final void setModel(in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a aVar) {
        this.model = aVar;
        if (aVar != null) {
            k kVar = this.b;
            kVar.w.setDataModel(new in.swiggy.android.dls.cardcontainer.a(n.b, new d(g.dimen_16dp), in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
            CTA cta = aVar.p;
            if (cta != null) {
                kVar.x.setText(cta.getText());
                kVar.w.setOnClickListener(new a(cta, 2));
            }
        }
    }

    public void setDataModel(@NotNull in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a model) {
        model.getClass();
        setModel(model);
    }

    public final void setViewModel(@NotNull t viewModel) {
        viewModel.getClass();
        this.b.Z(viewModel);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a m348getDataModel() {
        return this.model;
    }
}
