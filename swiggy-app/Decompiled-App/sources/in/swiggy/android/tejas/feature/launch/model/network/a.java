package in.swiggy.android.tejas.feature.launch.model.network;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/feature/launch/model/network/a;", "", "", "id", "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "", "value", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "", "possibleRatings", "[I", "b", "()[I", "setPossibleRatings", "([I)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("id")
    private Integer id;

    @SerializedName("possible_ratings")
    private int[] possibleRatings;

    @SerializedName("value")
    private String value;

    public a(Integer num, String str, int[] iArr) {
        this.id = num;
        this.value = str;
        this.possibleRatings = iArr;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int[] getPossibleRatings() {
        return this.possibleRatings;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.id, aVar.id) && Intrinsics.e(this.value, aVar.value) && Intrinsics.e(this.possibleRatings, aVar.possibleRatings);
    }

    public final int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.value;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        int[] iArr = this.possibleRatings;
        return iHashCode2 + (iArr != null ? Arrays.hashCode(iArr) : 0);
    }

    public final String toString() {
        Integer num = this.id;
        String str = this.value;
        String string = Arrays.toString(this.possibleRatings);
        StringBuilder sb = new StringBuilder("Disposition(id=");
        sb.append(num);
        sb.append(", value=");
        sb.append(str);
        sb.append(", possibleRatings=");
        return l.v(sb, string, ")");
    }

    public a() {
        this(null, null, null);
    }
}
