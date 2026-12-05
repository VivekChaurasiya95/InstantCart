package in.swiggy.android.tejas.oldapi.models.feedback;

import com.google.gson.annotations.SerializedName;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    public boolean mIsSelected;

    @SerializedName(PayU3DS2Constants.KEY)
    public String mKey;

    @SerializedName("value")
    public String mValue;

    public final String toString() {
        return m.t().c(this);
    }
}
