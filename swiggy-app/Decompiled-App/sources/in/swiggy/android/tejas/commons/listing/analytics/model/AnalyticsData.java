package in.swiggy.android.tejas.commons.listing.analytics.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b \n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010#\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0004J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010'\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004J\u0016\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004J\u001c\u0010(\u001a\u00020\u00002\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\rJ4\u0010+\u001a\u00020\u00002\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004J7\u0010-\u001a\u00020.2*\u0010/\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040100\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000401¢\u0006\u0002\u00102J\t\u00103\u001a\u00020\u0004HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u00109\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0017\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\rHÆ\u0003Jx\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010<J\u0006\u0010=\u001a\u00020\nJ\u0013\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010AHÖ\u0003J\t\u0010B\u001a\u00020\nHÖ\u0001J\t\u0010C\u001a\u00020\u0004HÖ\u0001J\u0016\u0010D\u001a\u00020.2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\nR\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0011\"\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\"\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0011\"\u0004\b\u001e\u0010\u0015R,\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006H"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "screenName", "", "value", LogCategory.CONTEXT, "impressionObjectName", "clickObjectName", "position", "", "attributionContext", "extraData", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;)V", "getScreenName", "()Ljava/lang/String;", "getValue", "getContext", "setContext", "(Ljava/lang/String;)V", "getImpressionObjectName", "getClickObjectName", "getPosition", "()Ljava/lang/Integer;", "setPosition", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getAttributionContext", "setAttributionContext", "getExtraData", "()Ljava/util/Map;", "setExtraData", "(Ljava/util/Map;)V", "copyWithModifiedScreenName", "copyWithModifiedValue", "copyWithModifiedContext", "copyWithModifiedImpressionObjectName", "copyWithModifiedClickObjectName", "copyWithExtraParams", "requestId", "widgetId", "getMapForExtraData", "collectionId", "addExtraParam", "", "pairs", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;)Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AnalyticsData implements Serializable, Parcelable {

    @NotNull
    public static final Parcelable.Creator<AnalyticsData> CREATOR = new Creator();

    @SerializedName("attributionContext")
    private String attributionContext;

    @SerializedName("clickObjectName")
    private final String clickObjectName;

    @SerializedName(LogCategory.CONTEXT)
    private String context;

    @SerializedName("extraData")
    private Map<String, String> extraData;

    @SerializedName("impressionObjectName")
    private final String impressionObjectName;

    @SerializedName("objectPosition")
    private Integer position;

    @SerializedName("screenName")
    @NotNull
    private final String screenName;

    @SerializedName("objectValue")
    private final String value;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<AnalyticsData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AnalyticsData createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            LinkedHashMap linkedHashMap = null;
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i2 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            return new AnalyticsData(string, string2, string3, string4, string5, numValueOf, string6, linkedHashMap);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AnalyticsData[] newArray(int i2) {
            return new AnalyticsData[i2];
        }
    }

    public /* synthetic */ AnalyticsData(String str, String str2, String str3, String str4, String str5, Integer num, String str6, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnalyticsData copy$default(AnalyticsData analyticsData, String str, String str2, String str3, String str4, String str5, Integer num, String str6, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = analyticsData.screenName;
        }
        if ((i2 & 2) != 0) {
            str2 = analyticsData.value;
        }
        if ((i2 & 4) != 0) {
            str3 = analyticsData.context;
        }
        if ((i2 & 8) != 0) {
            str4 = analyticsData.impressionObjectName;
        }
        if ((i2 & 16) != 0) {
            str5 = analyticsData.clickObjectName;
        }
        if ((i2 & 32) != 0) {
            num = analyticsData.position;
        }
        if ((i2 & 64) != 0) {
            str6 = analyticsData.attributionContext;
        }
        if ((i2 & 128) != 0) {
            map = analyticsData.extraData;
        }
        String str7 = str6;
        Map map2 = map;
        String str8 = str5;
        Integer num2 = num;
        return analyticsData.copy(str, str2, str3, str4, str8, num2, str7, map2);
    }

    public static /* synthetic */ AnalyticsData getMapForExtraData$default(AnalyticsData analyticsData, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "null";
        }
        if ((i2 & 2) != 0) {
            str2 = "null";
        }
        if ((i2 & 4) != 0) {
            str3 = "null";
        }
        return analyticsData.getMapForExtraData(str, str2, str3, str4);
    }

    public final void addExtraParam(@NotNull Pair<String, String>... pairs) {
        pairs.getClass();
        Map<String, String> map = this.extraData;
        LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
        p0.m(linkedHashMap, pairs);
        this.extraData = linkedHashMap;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImpressionObjectName() {
        return this.impressionObjectName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getClickObjectName() {
        return this.clickObjectName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAttributionContext() {
        return this.attributionContext;
    }

    public final Map<String, String> component8() {
        return this.extraData;
    }

    @NotNull
    public final AnalyticsData copy(@NotNull String screenName, String value, String context, String impressionObjectName, String clickObjectName, Integer position, String attributionContext, Map<String, String> extraData) {
        screenName.getClass();
        return new AnalyticsData(screenName, value, context, impressionObjectName, clickObjectName, position, attributionContext, extraData);
    }

    @NotNull
    public final AnalyticsData copyWithExtraParams(@NotNull String requestId, @NotNull String widgetId) {
        requestId.getClass();
        widgetId.getClass();
        String str = this.screenName;
        String str2 = this.value;
        String str3 = this.context;
        String str4 = this.impressionObjectName;
        String str5 = this.clickObjectName;
        Integer num = this.position;
        String str6 = this.attributionContext;
        a.INSTANCE.getClass();
        return new AnalyticsData(str, str2, str3, str4, str5, num, str6, a.c(requestId, widgetId));
    }

    @NotNull
    public final AnalyticsData copyWithModifiedClickObjectName(@NotNull String clickObjectName) {
        clickObjectName.getClass();
        return new AnalyticsData(this.screenName, this.value, this.context, this.impressionObjectName, clickObjectName, this.position, null, this.extraData, 64, null);
    }

    @NotNull
    public final AnalyticsData copyWithModifiedContext(@NotNull String context) {
        context.getClass();
        return new AnalyticsData(this.screenName, this.value, context, this.impressionObjectName, this.clickObjectName, this.position, null, this.extraData, 64, null);
    }

    @NotNull
    public final AnalyticsData copyWithModifiedImpressionObjectName(@NotNull String impressionObjectName) {
        impressionObjectName.getClass();
        return new AnalyticsData(this.screenName, this.value, this.context, impressionObjectName, this.clickObjectName, this.position, null, this.extraData, 64, null);
    }

    @NotNull
    public final AnalyticsData copyWithModifiedScreenName(@NotNull String screenName) {
        screenName.getClass();
        return new AnalyticsData(screenName, this.value, this.context, this.impressionObjectName, this.clickObjectName, this.position, null, this.extraData, 64, null);
    }

    @NotNull
    public final AnalyticsData copyWithModifiedValue(@NotNull String value) {
        value.getClass();
        return new AnalyticsData(this.screenName, value, this.context, this.impressionObjectName, this.clickObjectName, this.position, null, this.extraData, 64, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsData)) {
            return false;
        }
        AnalyticsData analyticsData = (AnalyticsData) other;
        return Intrinsics.e(this.screenName, analyticsData.screenName) && Intrinsics.e(this.value, analyticsData.value) && Intrinsics.e(this.context, analyticsData.context) && Intrinsics.e(this.impressionObjectName, analyticsData.impressionObjectName) && Intrinsics.e(this.clickObjectName, analyticsData.clickObjectName) && Intrinsics.e(this.position, analyticsData.position) && Intrinsics.e(this.attributionContext, analyticsData.attributionContext) && Intrinsics.e(this.extraData, analyticsData.extraData);
    }

    public final String getAttributionContext() {
        return this.attributionContext;
    }

    public final String getClickObjectName() {
        return this.clickObjectName;
    }

    public final String getContext() {
        return this.context;
    }

    public final Map<String, String> getExtraData() {
        return this.extraData;
    }

    public final String getImpressionObjectName() {
        return this.impressionObjectName;
    }

    @NotNull
    public final AnalyticsData getMapForExtraData(String requestId, String widgetId, String collectionId, String position) {
        String str = this.screenName;
        String str2 = this.value;
        String str3 = this.context;
        String str4 = this.impressionObjectName;
        String str5 = this.clickObjectName;
        Integer num = this.position;
        String str6 = this.attributionContext;
        a.INSTANCE.getClass();
        return new AnalyticsData(str, str2, str3, str4, str5, num, str6, a.d(requestId, widgetId, collectionId, position));
    }

    public final Integer getPosition() {
        return this.position;
    }

    @NotNull
    public final String getScreenName() {
        return this.screenName;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.screenName.hashCode() * 31;
        String str = this.value;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.context;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.impressionObjectName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.clickObjectName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.position;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.attributionContext;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Map<String, String> map = this.extraData;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public final void setAttributionContext(String str) {
        this.attributionContext = str;
    }

    public final void setContext(String str) {
        this.context = str;
    }

    public final void setExtraData(Map<String, String> map) {
        this.extraData = map;
    }

    public final void setPosition(Integer num) {
        this.position = num;
    }

    @NotNull
    public String toString() {
        String str = this.screenName;
        String str2 = this.value;
        String str3 = this.context;
        String str4 = this.impressionObjectName;
        String str5 = this.clickObjectName;
        Integer num = this.position;
        String str6 = this.attributionContext;
        Map<String, String> map = this.extraData;
        StringBuilder sbW = w.w("AnalyticsData(screenName=", str, ", value=", str2, ", context=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", impressionObjectName=", str4, ", clickObjectName=");
        androidx.activity.a.y(num, str5, ", position=", ", attributionContext=", sbW);
        sbW.append(str6);
        sbW.append(", extraData=");
        sbW.append(map);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.screenName);
        dest.writeString(this.value);
        dest.writeString(this.context);
        dest.writeString(this.impressionObjectName);
        dest.writeString(this.clickObjectName);
        Integer num = this.position;
        if (num == null) {
            dest.writeInt(0);
        } else {
            o6.s(dest, 1, num);
        }
        dest.writeString(this.attributionContext);
        Map<String, String> map = this.extraData;
        if (map == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }

    @NotNull
    public final AnalyticsData copyWithExtraParams(Map<String, String> extraData) {
        String str = this.screenName;
        String str2 = this.value;
        String str3 = this.context;
        String str4 = this.impressionObjectName;
        String str5 = this.clickObjectName;
        Integer num = this.position;
        String str6 = this.attributionContext;
        if (extraData == null) {
            extraData = p0.c();
        }
        return new AnalyticsData(str, str2, str3, str4, str5, num, str6, extraData);
    }

    public AnalyticsData(@NotNull String str, String str2, String str3, String str4, String str5, Integer num, String str6, Map<String, String> map) {
        str.getClass();
        this.screenName = str;
        this.value = str2;
        this.context = str3;
        this.impressionObjectName = str4;
        this.clickObjectName = str5;
        this.position = num;
        this.attributionContext = str6;
        this.extraData = map;
    }
}
