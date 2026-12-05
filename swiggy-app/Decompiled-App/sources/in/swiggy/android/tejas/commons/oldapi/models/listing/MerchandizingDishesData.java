package in.swiggy.android.tejas.commons.oldapi.models.listing;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class MerchandizingDishesData implements Serializable {

    @SerializedName("elements")
    List<MerchandizingDishInfo> mDishesList;

    @SerializedName(EntityTileTextContainer.TITLE)
    String mTitle;

    public final String toString() {
        return m.t().c(this);
    }
}
