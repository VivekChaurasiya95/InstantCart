package in.swiggy.android.tejas.oldapi.models.listing.cards;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.listing.base.BaseCard;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class CollectionCard extends BaseCard {

    @SerializedName("data")
    private a mData;

    @Override // in.swiggy.android.tejas.commons.feature.listing.base.BaseCard
    public final String toString() {
        return m.t().c(this);
    }
}
