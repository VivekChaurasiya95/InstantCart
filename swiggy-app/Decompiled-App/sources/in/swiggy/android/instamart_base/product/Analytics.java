package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.instamart.config.s;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0087\b\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0002KJBo\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fBw\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000e\u0010\u0013J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b \u0010\u001dJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\u001dJ\u0012\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b$\u0010\u001dJ\u001e\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b%\u0010&Jz\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b)\u0010\u001dJ\u0010\u0010*\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b*\u0010\u0015J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b.\u0010/J'\u00107\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u00002\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0001¢\u0006\u0004\b5\u00106R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00108\u001a\u0004\b9\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u00108\u001a\u0004\b:\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u00108\u001a\u0004\b;\u0010\u001d\"\u0004\b<\u0010=R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b>\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\b\u00108\u001a\u0004\b?\u0010\u001dR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010@\u001a\u0004\bA\u0010#\"\u0004\bB\u0010CR$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00108\u001a\u0004\bD\u0010\u001d\"\u0004\bE\u0010=R0\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010F\u001a\u0004\bG\u0010&\"\u0004\bH\u0010I¨\u0006L"}, d2 = {"Lin/swiggy/android/instamart_base/product/Analytics;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "screenName", "value", LogCategory.CONTEXT, "impressionObjectName", "clickObjectName", "", "position", "attributionContext", "", "extraData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;Lkotlinx/serialization/internal/u1;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/lang/Integer;", "component7", "component8", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;)Lin/swiggy/android/instamart_base/product/Analytics;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/Analytics;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getScreenName", "getValue", "getContext", "setContext", "(Ljava/lang/String;)V", "getImpressionObjectName", "getClickObjectName", "Ljava/lang/Integer;", "getPosition", "setPosition", "(Ljava/lang/Integer;)V", "getAttributionContext", "setAttributionContext", "Ljava/util/Map;", "getExtraData", "setExtraData", "(Ljava/util/Map;)V", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class Analytics implements Serializable, Parcelable {
    private String attributionContext;
    private final String clickObjectName;
    private String context;
    private Map<String, String> extraData;
    private final String impressionObjectName;
    private Integer position;

    @NotNull
    private final String screenName;
    private final String value;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<Analytics> CREATOR = new Creator();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(9))};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/Analytics$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/Analytics;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return Analytics$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<Analytics> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Analytics createFromParcel(Parcel parcel) {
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
            return new Analytics(string, string2, string3, string4, string5, numValueOf, string6, linkedHashMap);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Analytics[] newArray(int i2) {
            return new Analytics[i2];
        }
    }

    public /* synthetic */ Analytics(int i2, String str, String str2, String str3, String str4, String str5, Integer num, String str6, Map map, u1 u1Var) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, Analytics$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.screenName = str;
        if ((i2 & 2) == 0) {
            this.value = null;
        } else {
            this.value = str2;
        }
        if ((i2 & 4) == 0) {
            this.context = null;
        } else {
            this.context = str3;
        }
        if ((i2 & 8) == 0) {
            this.impressionObjectName = null;
        } else {
            this.impressionObjectName = str4;
        }
        if ((i2 & 16) == 0) {
            this.clickObjectName = null;
        } else {
            this.clickObjectName = str5;
        }
        if ((i2 & 32) == 0) {
            this.position = null;
        } else {
            this.position = num;
        }
        if ((i2 & 64) == 0) {
            this.attributionContext = null;
        } else {
            this.attributionContext = str6;
        }
        if ((i2 & 128) == 0) {
            this.extraData = null;
        } else {
            this.extraData = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        z1 z1Var = z1.f88597a;
        return new r0(z1Var, z1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Analytics copy$default(Analytics analytics, String str, String str2, String str3, String str4, String str5, Integer num, String str6, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = analytics.screenName;
        }
        if ((i2 & 2) != 0) {
            str2 = analytics.value;
        }
        if ((i2 & 4) != 0) {
            str3 = analytics.context;
        }
        if ((i2 & 8) != 0) {
            str4 = analytics.impressionObjectName;
        }
        if ((i2 & 16) != 0) {
            str5 = analytics.clickObjectName;
        }
        if ((i2 & 32) != 0) {
            num = analytics.position;
        }
        if ((i2 & 64) != 0) {
            str6 = analytics.attributionContext;
        }
        if ((i2 & 128) != 0) {
            map = analytics.extraData;
        }
        String str7 = str6;
        Map map2 = map;
        String str8 = str5;
        Integer num2 = num;
        return analytics.copy(str, str2, str3, str4, str8, num2, str7, map2);
    }

    public static final /* synthetic */ void write$Self$instamart_base(Analytics self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.screenName);
        if (output.o(serialDesc) || self.value != null) {
            output.i(serialDesc, 1, z1.f88597a, self.value);
        }
        if (output.o(serialDesc) || self.context != null) {
            output.i(serialDesc, 2, z1.f88597a, self.context);
        }
        if (output.o(serialDesc) || self.impressionObjectName != null) {
            output.i(serialDesc, 3, z1.f88597a, self.impressionObjectName);
        }
        if (output.o(serialDesc) || self.clickObjectName != null) {
            output.i(serialDesc, 4, z1.f88597a, self.clickObjectName);
        }
        if (output.o(serialDesc) || self.position != null) {
            output.i(serialDesc, 5, o0.f88561a, self.position);
        }
        if (output.o(serialDesc) || self.attributionContext != null) {
            output.i(serialDesc, 6, z1.f88597a, self.attributionContext);
        }
        if (!output.o(serialDesc) && self.extraData == null) {
            return;
        }
        output.i(serialDesc, 7, lazyArr[7].getF87262a(), self.extraData);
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
    public final Analytics copy(@NotNull String screenName, String value, String context, String impressionObjectName, String clickObjectName, Integer position, String attributionContext, Map<String, String> extraData) {
        screenName.getClass();
        return new Analytics(screenName, value, context, impressionObjectName, clickObjectName, position, attributionContext, extraData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Analytics)) {
            return false;
        }
        Analytics analytics = (Analytics) other;
        return Intrinsics.e(this.screenName, analytics.screenName) && Intrinsics.e(this.value, analytics.value) && Intrinsics.e(this.context, analytics.context) && Intrinsics.e(this.impressionObjectName, analytics.impressionObjectName) && Intrinsics.e(this.clickObjectName, analytics.clickObjectName) && Intrinsics.e(this.position, analytics.position) && Intrinsics.e(this.attributionContext, analytics.attributionContext) && Intrinsics.e(this.extraData, analytics.extraData);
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
        StringBuilder sbW = w.w("Analytics(screenName=", str, ", value=", str2, ", context=");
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

    public Analytics(@NotNull String str, String str2, String str3, String str4, String str5, Integer num, String str6, Map<String, String> map) {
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

    public /* synthetic */ Analytics(String str, String str2, String str3, String str4, String str5, Integer num, String str6, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : map);
    }
}
