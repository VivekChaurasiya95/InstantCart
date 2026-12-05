package in.swiggy.android.apputils.swiggymoneywallet;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/apputils/swiggymoneywallet/c;", "", "", "Lin/swiggy/android/apputils/swiggymoneywallet/a;", "a", "Ljava/util/List;", "()Ljava/util/List;", "mappings", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mappings")
    private final List<a> mappings;

    public c(int i2) {
        this.mappings = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getMappings() {
        return this.mappings;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.mappings, ((c) obj).mappings);
    }

    public final int hashCode() {
        List<a> list = this.mappings;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("SwiggyMoneyMappings(mappings=", ")", this.mappings);
    }

    public c() {
        this(0);
    }
}
