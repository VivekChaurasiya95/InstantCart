package in.swiggy.android.tejas.feature.launch.model.network;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR0\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/feature/launch/model/network/b;", "", "", "typeId", "Ljava/lang/Integer;", "f", "()Ljava/lang/Integer;", "setTypeId", "(Ljava/lang/Integer;)V", "", "type", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", EntityTileTextContainer.TITLE, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setTitle", "actionTitle", "a", "setActionTitle", "", "dispositionTitles", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "setDispositionTitles", "(Ljava/util/Map;)V", "", "Lin/swiggy/android/tejas/feature/launch/model/network/a;", "dispositions", "Ljava/util/List;", "c", "()Ljava/util/List;", "setDispositions", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("empty_action_title")
    private String actionTitle;

    @SerializedName("disposition_title")
    private Map<String, String> dispositionTitles;

    @SerializedName("dispositions")
    private List<a> dispositions;

    @SerializedName(EntityTileTextContainer.TITLE)
    private String title;

    @SerializedName("type")
    private String type;

    @SerializedName("type_id")
    private Integer typeId;

    public b(Integer num, String str, String str2, String str3, Map map, ArrayList arrayList) {
        this.typeId = num;
        this.type = str;
        this.title = str2;
        this.actionTitle = str3;
        this.dispositionTitles = map;
        this.dispositions = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getActionTitle() {
        return this.actionTitle;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Map getDispositionTitles() {
        return this.dispositionTitles;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getDispositions() {
        return this.dispositions;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.typeId, bVar.typeId) && Intrinsics.e(this.type, bVar.type) && Intrinsics.e(this.title, bVar.title) && Intrinsics.e(this.actionTitle, bVar.actionTitle) && Intrinsics.e(this.dispositionTitles, bVar.dispositionTitles) && Intrinsics.e(this.dispositions, bVar.dispositions);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getTypeId() {
        return this.typeId;
    }

    public final int hashCode() {
        Integer num = this.typeId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.type;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.actionTitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.dispositionTitles;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        List<a> list = this.dispositions;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        Integer num = this.typeId;
        String str = this.type;
        String str2 = this.title;
        String str3 = this.actionTitle;
        Map<String, String> map = this.dispositionTitles;
        List<a> list = this.dispositions;
        StringBuilder sb = new StringBuilder("FeedbackItem(typeId=");
        sb.append(num);
        sb.append(", type=");
        sb.append(str);
        sb.append(", title=");
        androidx.compose.ui.unit.a.z(sb, str2, ", actionTitle=", str3, ", dispositionTitles=");
        sb.append(map);
        sb.append(", dispositions=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    public b() {
        this(null, null, null, null, null, null);
    }
}
