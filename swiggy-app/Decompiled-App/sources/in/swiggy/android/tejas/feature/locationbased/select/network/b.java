package in.swiggy.android.tejas.feature.locationbased.select.network;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR6\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\n\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/feature/locationbased/select/network/b;", "", "", "collectionIcon", "Ljava/lang/String;", "getCollectionIcon", "()Ljava/lang/String;", "setCollectionIcon", "(Ljava/lang/String;)V", "collectionName", "getCollectionName", "setCollectionName", "buttonText", "getButtonText", "setButtonText", "searchScreenText", "getSearchScreenText", "setSearchScreenText", "searchScreenIcon", "getSearchScreenIcon", "setSearchScreenIcon", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/feature/locationbased/select/network/a;", "Lkotlin/collections/ArrayList;", "features", "Ljava/util/ArrayList;", "getFeatures", "()Ljava/util/ArrayList;", "setFeatures", "(Ljava/util/ArrayList;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("collectionIconV2")
    private String collectionIcon = null;

    @SerializedName("collectionName")
    private String collectionName = null;

    @SerializedName("buttonText")
    private String buttonText = null;

    @SerializedName("searchScreenText")
    private String searchScreenText = null;

    @SerializedName("searchScreenIcon")
    private String searchScreenIcon = null;

    @SerializedName("features")
    private ArrayList<a> features = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.collectionIcon, bVar.collectionIcon) && Intrinsics.e(this.collectionName, bVar.collectionName) && Intrinsics.e(this.buttonText, bVar.buttonText) && Intrinsics.e(this.searchScreenText, bVar.searchScreenText) && Intrinsics.e(this.searchScreenIcon, bVar.searchScreenIcon) && Intrinsics.e(this.features, bVar.features);
    }

    public final int hashCode() {
        String str = this.collectionIcon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.collectionName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.buttonText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.searchScreenText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.searchScreenIcon;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ArrayList<a> arrayList = this.features;
        return iHashCode5 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        String str = this.collectionIcon;
        String str2 = this.collectionName;
        String str3 = this.buttonText;
        String str4 = this.searchScreenText;
        String str5 = this.searchScreenIcon;
        ArrayList<a> arrayList = this.features;
        StringBuilder sbW = w.w("CollectionHelpText(collectionIcon=", str, ", collectionName=", str2, ", buttonText=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", searchScreenText=", str4, ", searchScreenIcon=");
        sbW.append(str5);
        sbW.append(", features=");
        sbW.append(arrayList);
        sbW.append(")");
        return sbW.toString();
    }
}
