package in.swiggy.android.tejas.commons.oldapi.models.menu;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class VariantsV2 implements Serializable {

    @SerializedName("pricing_models")
    public List<CombinationalPricingModel> mPricingList;
    HashMap<String, CombinationalPricingModel> mPricingMap;

    @SerializedName("variant_groups")
    public List<VariantGroup> mVariantGroups = new ArrayList(1);

    public final HashMap a() {
        if (this.mPricingMap == null) {
            this.mPricingMap = new HashMap<>();
            for (CombinationalPricingModel combinationalPricingModel : this.mPricingList) {
                String string = "";
                for (VariationIdentifier variationIdentifier : combinationalPricingModel.mVariationList) {
                    StringBuilder sbY = l.y(string);
                    sbY.append(variationIdentifier.b());
                    sbY.append("-");
                    string = sbY.toString();
                }
                this.mPricingMap.put(w.f(1, 0, string), combinationalPricingModel);
            }
        }
        return this.mPricingMap;
    }

    public final List b() {
        return this.mVariantGroups;
    }

    public final boolean c() {
        List<VariantGroup> list = this.mVariantGroups;
        return list != null && list.size() > 0;
    }
}
