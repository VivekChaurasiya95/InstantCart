package in.swiggy.android.tejas.commons.oldapi.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class FeeDetail implements Serializable {
    public static final String FEE_TYPE_LONG_DISTANCE = "distance";
    public static final String FEE_TYPE_SURGE = "SPECIAL";

    @SerializedName("fee")
    public double mFeeCost;

    @SerializedName("name")
    public String mType;

    public final String toString() {
        return m.t().c(this);
    }
}
