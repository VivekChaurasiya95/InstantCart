package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.listing.base.CroutonData;
import java.util.HashMap;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class l {

    @SerializedName("croutons")
    public HashMap<String, CroutonData> mCroutonsMap;

    @SerializedName("ribbons")
    public HashMap<String, RibbonData> mRibbonsMap;

    public final String toString() {
        return m.t().c(this);
    }
}
