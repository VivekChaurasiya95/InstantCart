package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class CombinationalPricingModel implements Serializable {

    @SerializedName("addon_combinations")
    public List<AddOnIdentifier> mAddOnList;

    @SerializedName("finalPrice")
    public double mFinalPrice;

    @SerializedName("price")
    public double mPrice;

    @SerializedName("variations")
    public List<VariationIdentifier> mVariationList;
    List<AddOnIdentifier> selectedAddOns;

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        List<AddOnIdentifier> list = this.mAddOnList;
        if (list != null) {
            Iterator<AddOnIdentifier> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().a());
            }
        }
        return arrayList;
    }

    public final double b() {
        double d2 = this.mFinalPrice;
        return d2 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? d2 : this.mPrice;
    }

    public final double c() {
        double d2 = this.mFinalPrice;
        return d2 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? d2 / 100.0d : this.mPrice / 100.0d;
    }

    public final double d() {
        return this.mPrice / 100.0d;
    }
}
