package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType;
import java.io.Serializable;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class Addon implements Serializable, Comparable<Addon> {

    @SerializedName(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES)
    public MenuAttributes itemAttributes;

    @SerializedName("id")
    public String mId;

    @SerializedName("isVeg")
    public boolean mIsVeg;

    @SerializedName("name")
    public String mName;

    @SerializedName("price")
    public double mPrice;

    @SerializedName("selected")
    public boolean mSelected;

    @SerializedName("social_marker_type")
    public SocialMarkerType socialMarkerType;

    @SerializedName("inStock")
    public boolean mIsInStock = true;

    @SerializedName("isEnabled")
    public boolean mIsEnabled = true;

    @SerializedName("isPreSelected")
    public boolean isPreSelected = false;

    @SerializedName("socialMarkerText")
    public String socialMarkerText = "";
    public boolean isAvailable = true;

    public final double a() {
        return this.mPrice / 100.0d;
    }

    public final String b() {
        return MenuItem.s(this.itemAttributes, this.mIsVeg);
    }

    public final boolean c() {
        return this.mPrice <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Addon addon) {
        return this.mName.compareTo(addon.mName);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Addon) {
            return this.mId.equals(((Addon) obj).mId);
        }
        return this == obj;
    }

    public final String toString() {
        return m.t().c(this);
    }
}
