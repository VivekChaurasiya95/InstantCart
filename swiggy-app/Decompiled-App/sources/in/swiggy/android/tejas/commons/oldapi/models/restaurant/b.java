package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    @SerializedName("halal")
    public boolean halalEnable;

    @SerializedName("cuisines")
    public List<String> mCuisines;

    @SerializedName("offers")
    public boolean offersEnable;

    @SerializedName("pure_veg")
    public boolean pureVegEnable;

    @SerializedName("swiggy_select")
    public boolean swiggySelectEnable;

    public final String toString() {
        return m.t().c(this);
    }
}
