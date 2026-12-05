package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 82\u00020\u00012\u00020\u0002:\u000298B7\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBC\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b&\u0010'J@\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b*\u0010\"J\u0010\u0010+\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b+\u0010\u001bJ\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b/\u00100R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b2\u0010\"R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b3\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00104\u001a\u0004\b5\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b7\u0010'¨\u0006:"}, d2 = {"Lin/swiggy/android/instamart_base/product/OBDCalloutInfo;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "endImageId", "backgroundColor", "Lin/swiggy/android/instamart_base/product/StylizedText;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/instamart_base/product/Analytics;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/StylizedText;Lin/swiggy/android/instamart_base/product/Analytics;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/StylizedText;Lin/swiggy/android/instamart_base/product/Analytics;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/OBDCalloutInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lin/swiggy/android/instamart_base/product/StylizedText;", "component4", "()Lin/swiggy/android/instamart_base/product/Analytics;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/StylizedText;Lin/swiggy/android/instamart_base/product/Analytics;)Lin/swiggy/android/instamart_base/product/OBDCalloutInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEndImageId", "getBackgroundColor", "Lin/swiggy/android/instamart_base/product/StylizedText;", "getText", "Lin/swiggy/android/instamart_base/product/Analytics;", "getAnalytics", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class OBDCalloutInfo implements Serializable, Parcelable {
    private final Analytics analytics;
    private final String backgroundColor;
    private final String endImageId;
    private final StylizedText text;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<OBDCalloutInfo> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/OBDCalloutInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/OBDCalloutInfo;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return OBDCalloutInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<OBDCalloutInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OBDCalloutInfo createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OBDCalloutInfo(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : StylizedText.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Analytics.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OBDCalloutInfo[] newArray(int i2) {
            return new OBDCalloutInfo[i2];
        }
    }

    public /* synthetic */ OBDCalloutInfo(int i2, String str, String str2, StylizedText stylizedText, Analytics analytics, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.endImageId = null;
        } else {
            this.endImageId = str;
        }
        if ((i2 & 2) == 0) {
            this.backgroundColor = null;
        } else {
            this.backgroundColor = str2;
        }
        if ((i2 & 4) == 0) {
            this.text = null;
        } else {
            this.text = stylizedText;
        }
        if ((i2 & 8) == 0) {
            this.analytics = null;
        } else {
            this.analytics = analytics;
        }
    }

    public static /* synthetic */ OBDCalloutInfo copy$default(OBDCalloutInfo oBDCalloutInfo, String str, String str2, StylizedText stylizedText, Analytics analytics, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = oBDCalloutInfo.endImageId;
        }
        if ((i2 & 2) != 0) {
            str2 = oBDCalloutInfo.backgroundColor;
        }
        if ((i2 & 4) != 0) {
            stylizedText = oBDCalloutInfo.text;
        }
        if ((i2 & 8) != 0) {
            analytics = oBDCalloutInfo.analytics;
        }
        return oBDCalloutInfo.copy(str, str2, stylizedText, analytics);
    }

    public static final /* synthetic */ void write$Self$instamart_base(OBDCalloutInfo self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.endImageId != null) {
            output.i(serialDesc, 0, z1.f88597a, self.endImageId);
        }
        if (output.o(serialDesc) || self.backgroundColor != null) {
            output.i(serialDesc, 1, z1.f88597a, self.backgroundColor);
        }
        if (output.o(serialDesc) || self.text != null) {
            output.i(serialDesc, 2, StylizedText$$serializer.INSTANCE, self.text);
        }
        if (!output.o(serialDesc) && self.analytics == null) {
            return;
        }
        output.i(serialDesc, 3, Analytics$$serializer.INSTANCE, self.analytics);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEndImageId() {
        return this.endImageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StylizedText getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final OBDCalloutInfo copy(String endImageId, String backgroundColor, StylizedText text, Analytics analytics) {
        return new OBDCalloutInfo(endImageId, backgroundColor, text, analytics);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OBDCalloutInfo)) {
            return false;
        }
        OBDCalloutInfo oBDCalloutInfo = (OBDCalloutInfo) other;
        return Intrinsics.e(this.endImageId, oBDCalloutInfo.endImageId) && Intrinsics.e(this.backgroundColor, oBDCalloutInfo.backgroundColor) && Intrinsics.e(this.text, oBDCalloutInfo.text) && Intrinsics.e(this.analytics, oBDCalloutInfo.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getEndImageId() {
        return this.endImageId;
    }

    public final StylizedText getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.endImageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backgroundColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        StylizedText stylizedText = this.text;
        int iHashCode3 = (iHashCode2 + (stylizedText == null ? 0 : stylizedText.hashCode())) * 31;
        Analytics analytics = this.analytics;
        return iHashCode3 + (analytics != null ? analytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.endImageId;
        String str2 = this.backgroundColor;
        StylizedText stylizedText = this.text;
        Analytics analytics = this.analytics;
        StringBuilder sbW = w.w("OBDCalloutInfo(endImageId=", str, ", backgroundColor=", str2, ", text=");
        sbW.append(stylizedText);
        sbW.append(", analytics=");
        sbW.append(analytics);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.endImageId);
        dest.writeString(this.backgroundColor);
        StylizedText stylizedText = this.text;
        if (stylizedText == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stylizedText.writeToParcel(dest, flags);
        }
        Analytics analytics = this.analytics;
        if (analytics == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            analytics.writeToParcel(dest, flags);
        }
    }

    public OBDCalloutInfo() {
        this((String) null, (String) null, (StylizedText) null, (Analytics) null, 15, (DefaultConstructorMarker) null);
    }

    public OBDCalloutInfo(String str, String str2, StylizedText stylizedText, Analytics analytics) {
        this.endImageId = str;
        this.backgroundColor = str2;
        this.text = stylizedText;
        this.analytics = analytics;
    }

    public /* synthetic */ OBDCalloutInfo(String str, String str2, StylizedText stylizedText, Analytics analytics, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : stylizedText, (i2 & 8) != 0 ? null : analytics);
    }
}
