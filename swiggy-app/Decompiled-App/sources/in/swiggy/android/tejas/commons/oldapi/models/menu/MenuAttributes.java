package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class MenuAttributes implements Serializable {

    @SerializedName("accompaniments")
    public String accompaniments;

    @SerializedName("allergenInfo")
    public String allergenInfo;

    @SerializedName("portionSize")
    public String portionSize;

    @SerializedName("spiceLevel")
    public String spiceLevel;

    @SerializedName("vegClassifier")
    public String vegClassifier;
}
