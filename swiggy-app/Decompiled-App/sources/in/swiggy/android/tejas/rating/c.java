package in.swiggy.android.tejas.rating;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/rating/c;", "", "", "moduleType", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "heading", "b", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "getDescription", "", "Lin/swiggy/android/tejas/rating/a;", "entities", "Ljava/util/List;", "a", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    @NotNull
    private final String description;

    @SerializedName("entities")
    @NotNull
    private final List<a> entities;

    @SerializedName("heading")
    @NotNull
    private final String heading;

    @SerializedName("moduleType")
    @NotNull
    private final String moduleType;

    public c(String str, String str2, String str3, ArrayList arrayList) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.moduleType = str;
        this.heading = str2;
        this.description = str3;
        this.entities = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getEntities() {
        return this.entities;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getModuleType() {
        return this.moduleType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.moduleType, cVar.moduleType) && Intrinsics.e(this.heading, cVar.heading) && Intrinsics.e(this.description, cVar.description) && Intrinsics.e(this.entities, cVar.entities);
    }

    public final int hashCode() {
        return this.entities.hashCode() + w.b(w.b(this.moduleType.hashCode() * 31, 31, this.heading), 31, this.description);
    }

    public final String toString() {
        String str = this.moduleType;
        String str2 = this.heading;
        return h.q(w.w("ModuleData(moduleType=", str, ", heading=", str2, ", description="), this.description, ", entities=", this.entities, ")");
    }
}
