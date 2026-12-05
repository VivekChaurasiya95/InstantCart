package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class AddonGroup implements Serializable {

    @SerializedName("availability_message")
    public String availabilityMessage;

    @SerializedName("choices")
    public List<Addon> mChoices;

    @SerializedName(FirebaseAnalytics.Param.GROUP_ID)
    public String mId;

    @SerializedName("maxAddons")
    public int mMaxAddons;

    @SerializedName("maxFreeAddons")
    public int mMaxFreeAddons;

    @SerializedName("minAddons")
    public int mMinAddons;

    @SerializedName("group_name")
    public String mName;

    public final String toString() {
        return m.t().c(this);
    }
}
