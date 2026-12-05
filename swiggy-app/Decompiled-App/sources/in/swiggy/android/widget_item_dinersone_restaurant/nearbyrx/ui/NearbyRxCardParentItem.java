package in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0011\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tR(\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\t¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/ui/NearbyRxCardParentItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/model/a;", "getDataModel", "()Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/model/a;", "model", "", "setDataModel", "(Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/model/a;)V", "value", "a", "Lin/swiggy/android/widget_item_dinersone_restaurant/nearbyrx/model/a;", "setModel", "widget-item-dinersone-restaurant"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class NearbyRxCardParentItem extends ConstraintLayout {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a model;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyRxCardParentItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }

    public static void l(CTA cta, TextView textView) {
        textView.getClass();
        String text = cta != null ? cta.getText() : null;
        if (text != null && text.length() != 0) {
            String link = cta != null ? cta.getLink() : null;
            if (link != null && link.length() != 0) {
                androidx.work.impl.utils.a.q(textView, false);
                textView.setText(cta != null ? cta.getText() : null);
                textView.setOnClickListener(new a(cta, 0));
                return;
            }
        }
        androidx.work.impl.utils.a.f(textView, false);
    }

    public static void m(in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a aVar, RestaurantRatingComponent restaurantRatingComponent) {
        restaurantRatingComponent.getClass();
        restaurantRatingComponent.setDataModel(new in.swiggy.dls.componentkit.rating.b(aVar.f79312c, RatingAssetBracket.EXPERIMENT_OFF, ConfigurableRatingType.FILLED, null, g.dimen_12dp));
    }

    private final void setModel(in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a aVar) {
        this.model = aVar;
        if (aVar != null) {
            n(aVar);
        }
    }

    public abstract void n(in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a aVar);

    public void setDataModel(@NotNull in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a model) {
        model.getClass();
        setModel(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a m347getDataModel() {
        return this.model;
    }
}
