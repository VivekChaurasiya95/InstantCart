package in.swiggy.android.mxn.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import app.rive.runtime.kotlin.RiveAnimationView;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.widget_item_dinersone_restaurant.view.DineoutRestaurantListingItemV2;

/* JADX INFO: loaded from: classes6.dex */
public abstract class m0 extends androidx.databinding.z {
    public final View w;
    public final View x;
    public in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b y;

    public m0(androidx.databinding.g gVar, View view, RiveAnimationView riveAnimationView, AppCompatImageView appCompatImageView) {
        super(6, view, gVar);
        this.w = riveAnimationView;
        this.x = appCompatImageView;
    }

    public m0(androidx.databinding.g gVar, View view, DineoutRestaurantListingItemV2 dineoutRestaurantListingItemV2, MaterialCardView materialCardView) {
        super(7, view, gVar);
        this.w = dineoutRestaurantListingItemV2;
        this.x = materialCardView;
    }
}
