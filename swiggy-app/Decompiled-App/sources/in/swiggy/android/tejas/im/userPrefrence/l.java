package in.swiggy.android.tejas.im.userPrefrence;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/im/userPrefrence/l;", "", "", "Lin/swiggy/android/tejas/im/userPrefrence/UserPreferenceEntity;", "entities", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lin/swiggy/android/tejas/im/userPrefrence/d;", "locationContext", "Lin/swiggy/android/tejas/im/userPrefrence/d;", "getLocationContext", "()Lin/swiggy/android/tejas/im/userPrefrence/d;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class l {

    @SerializedName("entities")
    @NotNull
    private final List<UserPreferenceEntity> entities;

    @SerializedName("location_context")
    private final d locationContext;

    public l(List list, d dVar) {
        list.getClass();
        this.entities = list;
        this.locationContext = dVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getEntities() {
        return this.entities;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.entities, lVar.entities) && Intrinsics.e(this.locationContext, lVar.locationContext);
    }

    public final int hashCode() {
        int iHashCode = this.entities.hashCode() * 31;
        d dVar = this.locationContext;
        return iHashCode + (dVar == null ? 0 : dVar.hashCode());
    }

    public final String toString() {
        return "UserPreferenceRequest(entities=" + this.entities + ", locationContext=" + this.locationContext + ")";
    }
}
