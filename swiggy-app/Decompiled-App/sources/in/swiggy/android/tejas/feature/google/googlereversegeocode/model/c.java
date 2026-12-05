package in.swiggy.android.tejas.feature.google.googlereversegeocode.model;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/c;", "", "", "longName", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setLongName", "(Ljava/lang/String;)V", "shortName", "b", "setShortName", "", "types", "Ljava/util/List;", "c", "()Ljava/util/List;", "setTypes", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("long_name")
    private String longName;

    @SerializedName("short_name")
    private String shortName;

    @SerializedName("types")
    private List<String> types;

    public c(String str, String str2, List list) {
        this.longName = str;
        this.shortName = str2;
        this.types = list;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLongName() {
        return this.longName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getShortName() {
        return this.shortName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getTypes() {
        return this.types;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.longName, cVar.longName) && Intrinsics.e(this.shortName, cVar.shortName) && Intrinsics.e(this.types, cVar.types);
    }

    public final int hashCode() {
        String str = this.longName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shortName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.types;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str = this.longName;
        String str2 = this.shortName;
        return a1.m(w.w("GooglePlaceAddress(longName=", str, ", shortName=", str2, ", types="), this.types, ")");
    }

    public c() {
        this(null, null, null);
    }
}
