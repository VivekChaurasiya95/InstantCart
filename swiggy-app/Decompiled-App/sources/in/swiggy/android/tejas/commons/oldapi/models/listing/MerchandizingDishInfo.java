package in.swiggy.android.tejas.commons.oldapi.models.listing;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class MerchandizingDishInfo implements Serializable {

    @SerializedName("id")
    private String mId;

    @SerializedName("imageId")
    private String mImageId;

    @SerializedName("name")
    private String mName;

    @SerializedName("price")
    private double mPrice;

    public final String toString() {
        return m.t().c(this);
    }
}
