package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.util.Constants;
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
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0087\b\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0002HGBs\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010Bu\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010\u001fJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b#\u0010\u001fJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b$\u0010\u001fJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b%\u0010\u001fJ\u0012\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b(\u0010)J|\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b,\u0010\u001fJ\u0010\u0010-\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b-\u0010\u0017J\u001a\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b1\u00102J'\u0010:\u001a\u00020\u001b2\u0006\u00103\u001a\u00020\u00002\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206H\u0001¢\u0006\u0004\b8\u00109R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010;\u001a\u0004\b<\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010;\u001a\u0004\b=\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010;\u001a\u0004\b>\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010;\u001a\u0004\b?\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010;\u001a\u0004\b@\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010;\u001a\u0004\bA\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010;\u001a\u0004\bB\u0010\u001fR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010C\u001a\u0004\bD\u0010'R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010E\u001a\u0004\bF\u0010)¨\u0006I"}, d2 = {"Lin/swiggy/android/instamart_base/product/StylizedText;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", Constants.SessionReplay.OFFLINE_KEY_BODY, "highlightPreString", "highlightPostString", "highlightedTextColour", "normalTextColour", "startImageId", "endImageId", "Lin/swiggy/android/instamart_base/product/Cta;", "cta", "Lin/swiggy/android/instamart_base/product/Analytics;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/Cta;Lin/swiggy/android/instamart_base/product/Analytics;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/Cta;Lin/swiggy/android/instamart_base/product/Analytics;Lkotlinx/serialization/internal/u1;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Lin/swiggy/android/instamart_base/product/Cta;", "component9", "()Lin/swiggy/android/instamart_base/product/Analytics;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/Cta;Lin/swiggy/android/instamart_base/product/Analytics;)Lin/swiggy/android/instamart_base/product/StylizedText;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/StylizedText;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getBody", "getHighlightPreString", "getHighlightPostString", "getHighlightedTextColour", "getNormalTextColour", "getStartImageId", "getEndImageId", "Lin/swiggy/android/instamart_base/product/Cta;", "getCta", "Lin/swiggy/android/instamart_base/product/Analytics;", "getAnalytics", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class StylizedText implements Serializable, Parcelable {
    private final Analytics analytics;
    private final String body;
    private final Cta cta;
    private final String endImageId;
    private final String highlightPostString;
    private final String highlightPreString;
    private final String highlightedTextColour;
    private final String normalTextColour;
    private final String startImageId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<StylizedText> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/StylizedText$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/StylizedText;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return StylizedText$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<StylizedText> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StylizedText createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new StylizedText(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Cta.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Analytics.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StylizedText[] newArray(int i2) {
            return new StylizedText[i2];
        }
    }

    public /* synthetic */ StylizedText(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, Cta cta, Analytics analytics, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.body = null;
        } else {
            this.body = str;
        }
        if ((i2 & 2) == 0) {
            this.highlightPreString = null;
        } else {
            this.highlightPreString = str2;
        }
        if ((i2 & 4) == 0) {
            this.highlightPostString = null;
        } else {
            this.highlightPostString = str3;
        }
        if ((i2 & 8) == 0) {
            this.highlightedTextColour = null;
        } else {
            this.highlightedTextColour = str4;
        }
        if ((i2 & 16) == 0) {
            this.normalTextColour = null;
        } else {
            this.normalTextColour = str5;
        }
        if ((i2 & 32) == 0) {
            this.startImageId = null;
        } else {
            this.startImageId = str6;
        }
        if ((i2 & 64) == 0) {
            this.endImageId = null;
        } else {
            this.endImageId = str7;
        }
        if ((i2 & 128) == 0) {
            this.cta = null;
        } else {
            this.cta = cta;
        }
        if ((i2 & 256) == 0) {
            this.analytics = null;
        } else {
            this.analytics = analytics;
        }
    }

    public static /* synthetic */ StylizedText copy$default(StylizedText stylizedText, String str, String str2, String str3, String str4, String str5, String str6, String str7, Cta cta, Analytics analytics, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stylizedText.body;
        }
        if ((i2 & 2) != 0) {
            str2 = stylizedText.highlightPreString;
        }
        if ((i2 & 4) != 0) {
            str3 = stylizedText.highlightPostString;
        }
        if ((i2 & 8) != 0) {
            str4 = stylizedText.highlightedTextColour;
        }
        if ((i2 & 16) != 0) {
            str5 = stylizedText.normalTextColour;
        }
        if ((i2 & 32) != 0) {
            str6 = stylizedText.startImageId;
        }
        if ((i2 & 64) != 0) {
            str7 = stylizedText.endImageId;
        }
        if ((i2 & 128) != 0) {
            cta = stylizedText.cta;
        }
        if ((i2 & 256) != 0) {
            analytics = stylizedText.analytics;
        }
        Cta cta2 = cta;
        Analytics analytics2 = analytics;
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return stylizedText.copy(str, str2, str11, str4, str10, str8, str9, cta2, analytics2);
    }

    public static final /* synthetic */ void write$Self$instamart_base(StylizedText self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.body != null) {
            output.i(serialDesc, 0, z1.f88597a, self.body);
        }
        if (output.o(serialDesc) || self.highlightPreString != null) {
            output.i(serialDesc, 1, z1.f88597a, self.highlightPreString);
        }
        if (output.o(serialDesc) || self.highlightPostString != null) {
            output.i(serialDesc, 2, z1.f88597a, self.highlightPostString);
        }
        if (output.o(serialDesc) || self.highlightedTextColour != null) {
            output.i(serialDesc, 3, z1.f88597a, self.highlightedTextColour);
        }
        if (output.o(serialDesc) || self.normalTextColour != null) {
            output.i(serialDesc, 4, z1.f88597a, self.normalTextColour);
        }
        if (output.o(serialDesc) || self.startImageId != null) {
            output.i(serialDesc, 5, z1.f88597a, self.startImageId);
        }
        if (output.o(serialDesc) || self.endImageId != null) {
            output.i(serialDesc, 6, z1.f88597a, self.endImageId);
        }
        if (output.o(serialDesc) || self.cta != null) {
            output.i(serialDesc, 7, Cta$$serializer.INSTANCE, self.cta);
        }
        if (!output.o(serialDesc) && self.analytics == null) {
            return;
        }
        output.i(serialDesc, 8, Analytics$$serializer.INSTANCE, self.analytics);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHighlightPreString() {
        return this.highlightPreString;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHighlightPostString() {
        return this.highlightPostString;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHighlightedTextColour() {
        return this.highlightedTextColour;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNormalTextColour() {
        return this.normalTextColour;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStartImageId() {
        return this.startImageId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEndImageId() {
        return this.endImageId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Cta getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final StylizedText copy(String body, String highlightPreString, String highlightPostString, String highlightedTextColour, String normalTextColour, String startImageId, String endImageId, Cta cta, Analytics analytics) {
        return new StylizedText(body, highlightPreString, highlightPostString, highlightedTextColour, normalTextColour, startImageId, endImageId, cta, analytics);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StylizedText)) {
            return false;
        }
        StylizedText stylizedText = (StylizedText) other;
        return Intrinsics.e(this.body, stylizedText.body) && Intrinsics.e(this.highlightPreString, stylizedText.highlightPreString) && Intrinsics.e(this.highlightPostString, stylizedText.highlightPostString) && Intrinsics.e(this.highlightedTextColour, stylizedText.highlightedTextColour) && Intrinsics.e(this.normalTextColour, stylizedText.normalTextColour) && Intrinsics.e(this.startImageId, stylizedText.startImageId) && Intrinsics.e(this.endImageId, stylizedText.endImageId) && Intrinsics.e(this.cta, stylizedText.cta) && Intrinsics.e(this.analytics, stylizedText.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final String getBody() {
        return this.body;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final String getEndImageId() {
        return this.endImageId;
    }

    public final String getHighlightPostString() {
        return this.highlightPostString;
    }

    public final String getHighlightPreString() {
        return this.highlightPreString;
    }

    public final String getHighlightedTextColour() {
        return this.highlightedTextColour;
    }

    public final String getNormalTextColour() {
        return this.normalTextColour;
    }

    public final String getStartImageId() {
        return this.startImageId;
    }

    public int hashCode() {
        String str = this.body;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.highlightPreString;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.highlightPostString;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.highlightedTextColour;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.normalTextColour;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.startImageId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.endImageId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Cta cta = this.cta;
        int iHashCode8 = (iHashCode7 + (cta == null ? 0 : cta.hashCode())) * 31;
        Analytics analytics = this.analytics;
        return iHashCode8 + (analytics != null ? analytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.body;
        String str2 = this.highlightPreString;
        String str3 = this.highlightPostString;
        String str4 = this.highlightedTextColour;
        String str5 = this.normalTextColour;
        String str6 = this.startImageId;
        String str7 = this.endImageId;
        Cta cta = this.cta;
        Analytics analytics = this.analytics;
        StringBuilder sbW = w.w("StylizedText(body=", str, ", highlightPreString=", str2, ", highlightPostString=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", highlightedTextColour=", str4, ", normalTextColour=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", startImageId=", str6, ", endImageId=");
        sbW.append(str7);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", analytics=");
        sbW.append(analytics);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.body);
        dest.writeString(this.highlightPreString);
        dest.writeString(this.highlightPostString);
        dest.writeString(this.highlightedTextColour);
        dest.writeString(this.normalTextColour);
        dest.writeString(this.startImageId);
        dest.writeString(this.endImageId);
        Cta cta = this.cta;
        if (cta == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cta.writeToParcel(dest, flags);
        }
        Analytics analytics = this.analytics;
        if (analytics == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            analytics.writeToParcel(dest, flags);
        }
    }

    public StylizedText() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Cta) null, (Analytics) null, 511, (DefaultConstructorMarker) null);
    }

    public StylizedText(String str, String str2, String str3, String str4, String str5, String str6, String str7, Cta cta, Analytics analytics) {
        this.body = str;
        this.highlightPreString = str2;
        this.highlightPostString = str3;
        this.highlightedTextColour = str4;
        this.normalTextColour = str5;
        this.startImageId = str6;
        this.endImageId = str7;
        this.cta = cta;
        this.analytics = analytics;
    }

    public /* synthetic */ StylizedText(String str, String str2, String str3, String str4, String str5, String str6, String str7, Cta cta, Analytics analytics, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, (i2 & 128) != 0 ? null : cta, (i2 & 256) != 0 ? null : analytics);
    }
}
