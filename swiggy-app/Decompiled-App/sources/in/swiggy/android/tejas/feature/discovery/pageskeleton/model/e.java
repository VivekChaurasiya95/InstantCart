package in.swiggy.android.tejas.feature.discovery.pageskeleton.model;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/e;", "", "", "type", "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", "", "Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/h;", "options", "Ljava/util/List;", "b", "()Ljava/util/List;", ComposeSessionReplayConstants.CSS.PLACEHOLDER, "c", "category", "a", "Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/g;", "cta", "Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/g;", "getCta", "()Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/g;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("category")
    private final String category;

    @SerializedName("cta")
    private final g cta;

    @SerializedName("options")
    private final List<h> options;

    @SerializedName(ComposeSessionReplayConstants.CSS.PLACEHOLDER)
    private final String placeholder;

    @SerializedName("type")
    @NotNull
    private final String type;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getOptions() {
        return this.options;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.type, eVar.type) && Intrinsics.e(this.options, eVar.options) && Intrinsics.e(this.placeholder, eVar.placeholder) && Intrinsics.e(this.category, eVar.category) && Intrinsics.e(this.cta, eVar.cta);
    }

    public final int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        List<h> list = this.options;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.placeholder;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.category;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        g gVar = this.cta;
        return iHashCode4 + (gVar != null ? gVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.type;
        List<h> list = this.options;
        String str2 = this.placeholder;
        String str3 = this.category;
        g gVar = this.cta;
        StringBuilder sbQ = a1.q("CardData(type=", str, ", options=", list, ", placeholder=");
        androidx.compose.ui.unit.a.z(sbQ, str2, ", category=", str3, ", cta=");
        sbQ.append(gVar);
        sbQ.append(")");
        return sbQ.toString();
    }
}
