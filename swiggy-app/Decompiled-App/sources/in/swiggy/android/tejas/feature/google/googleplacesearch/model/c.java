package in.swiggy.android.tejas.feature.google.googleplacesearch.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/google/googleplacesearch/model/c;", "", "", "mainText", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "secondaryText", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("main_text")
    private final String mainText = null;

    @SerializedName("secondary_text")
    private final String secondaryText = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMainText() {
        return this.mainText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSecondaryText() {
        return this.secondaryText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.mainText, cVar.mainText) && Intrinsics.e(this.secondaryText, cVar.secondaryText);
    }

    public final int hashCode() {
        String str = this.mainText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secondaryText;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("GooglePlaceStructuredFormatting(mainText=", this.mainText, ", secondaryText=", this.secondaryText, ")");
    }
}
