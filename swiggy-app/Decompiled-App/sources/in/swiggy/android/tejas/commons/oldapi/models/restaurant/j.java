package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class j {
    public static final String LABEL_TYPE_ADDRESS = "Address";
    public static final String LABEL_TYPE_CUISINES = "Cuisines";
    public static final String LABEL_TYPE_TIMINGS = "Timings";

    @SerializedName("message")
    public String message;

    @SerializedName(EntityTileTextContainer.TITLE)
    public String title;

    public final String toString() {
        return m.t().c(this);
    }
}
