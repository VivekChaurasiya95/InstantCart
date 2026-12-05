package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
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
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0087\b\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0002KJB\u007f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011B\u007f\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b$\u0010 J\u0012\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b%\u0010 J\u0012\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b(\u0010 J\u0012\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b)\u0010 J\u0012\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b*\u0010 J\u0012\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b+\u0010 J\u0088\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b.\u0010 J\u0010\u0010/\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b/\u0010\u0018J\u001a\u00103\u001a\u0002022\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b3\u00104J'\u0010<\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u00002\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0001¢\u0006\u0004\b:\u0010;R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010=\u001a\u0004\b>\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010=\u001a\u0004\b?\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010@\u001a\u0004\bA\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010=\u001a\u0004\bB\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010=\u001a\u0004\bC\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010D\u001a\u0004\bE\u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010=\u001a\u0004\bF\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\bG\u0010 R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010=\u001a\u0004\bH\u0010 R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010=\u001a\u0004\bI\u0010 ¨\u0006L"}, d2 = {"Lin/swiggy/android/instamart_base/product/Cta;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "link", "creativeId", "Lin/swiggy/android/instamart_base/product/Analytics;", "analytics", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "type", "Lin/swiggy/android/instamart_base/product/CtaMetaInfo;", "metaInfo", "subtext", "disabledText", "strikethroughText", "dlsType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/Analytics;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/CtaMetaInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/Analytics;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/CtaMetaInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lin/swiggy/android/instamart_base/product/Analytics;", "component4", "component5", "component6", "()Lin/swiggy/android/instamart_base/product/CtaMetaInfo;", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/Analytics;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/CtaMetaInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/instamart_base/product/Cta;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/Cta;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getLink", "getCreativeId", "Lin/swiggy/android/instamart_base/product/Analytics;", "getAnalytics", "getText", "getType", "Lin/swiggy/android/instamart_base/product/CtaMetaInfo;", "getMetaInfo", "getSubtext", "getDisabledText", "getStrikethroughText", "getDlsType", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class Cta implements Serializable, Parcelable {
    private final Analytics analytics;
    private final String creativeId;
    private final String disabledText;
    private final String dlsType;
    private final String link;
    private final CtaMetaInfo metaInfo;
    private final String strikethroughText;
    private final String subtext;
    private final String text;
    private final String type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<Cta> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/Cta$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/Cta;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return Cta$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<Cta> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Cta createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Cta(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Analytics.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? CtaMetaInfo.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Cta[] newArray(int i2) {
            return new Cta[i2];
        }
    }

    public /* synthetic */ Cta(int i2, String str, String str2, Analytics analytics, String str3, String str4, CtaMetaInfo ctaMetaInfo, String str5, String str6, String str7, String str8, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.link = null;
        } else {
            this.link = str;
        }
        if ((i2 & 2) == 0) {
            this.creativeId = null;
        } else {
            this.creativeId = str2;
        }
        if ((i2 & 4) == 0) {
            this.analytics = null;
        } else {
            this.analytics = analytics;
        }
        if ((i2 & 8) == 0) {
            this.text = null;
        } else {
            this.text = str3;
        }
        if ((i2 & 16) == 0) {
            this.type = null;
        } else {
            this.type = str4;
        }
        if ((i2 & 32) == 0) {
            this.metaInfo = null;
        } else {
            this.metaInfo = ctaMetaInfo;
        }
        if ((i2 & 64) == 0) {
            this.subtext = null;
        } else {
            this.subtext = str5;
        }
        if ((i2 & 128) == 0) {
            this.disabledText = null;
        } else {
            this.disabledText = str6;
        }
        if ((i2 & 256) == 0) {
            this.strikethroughText = null;
        } else {
            this.strikethroughText = str7;
        }
        if ((i2 & 512) == 0) {
            this.dlsType = null;
        } else {
            this.dlsType = str8;
        }
    }

    public static /* synthetic */ Cta copy$default(Cta cta, String str, String str2, Analytics analytics, String str3, String str4, CtaMetaInfo ctaMetaInfo, String str5, String str6, String str7, String str8, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cta.link;
        }
        if ((i2 & 2) != 0) {
            str2 = cta.creativeId;
        }
        if ((i2 & 4) != 0) {
            analytics = cta.analytics;
        }
        if ((i2 & 8) != 0) {
            str3 = cta.text;
        }
        if ((i2 & 16) != 0) {
            str4 = cta.type;
        }
        if ((i2 & 32) != 0) {
            ctaMetaInfo = cta.metaInfo;
        }
        if ((i2 & 64) != 0) {
            str5 = cta.subtext;
        }
        if ((i2 & 128) != 0) {
            str6 = cta.disabledText;
        }
        if ((i2 & 256) != 0) {
            str7 = cta.strikethroughText;
        }
        if ((i2 & 512) != 0) {
            str8 = cta.dlsType;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        String str13 = str4;
        CtaMetaInfo ctaMetaInfo2 = ctaMetaInfo;
        return cta.copy(str, str2, analytics, str3, str13, ctaMetaInfo2, str11, str12, str9, str10);
    }

    public static final /* synthetic */ void write$Self$instamart_base(Cta self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.link != null) {
            output.i(serialDesc, 0, z1.f88597a, self.link);
        }
        if (output.o(serialDesc) || self.creativeId != null) {
            output.i(serialDesc, 1, z1.f88597a, self.creativeId);
        }
        if (output.o(serialDesc) || self.analytics != null) {
            output.i(serialDesc, 2, Analytics$$serializer.INSTANCE, self.analytics);
        }
        if (output.o(serialDesc) || self.text != null) {
            output.i(serialDesc, 3, z1.f88597a, self.text);
        }
        if (output.o(serialDesc) || self.type != null) {
            output.i(serialDesc, 4, z1.f88597a, self.type);
        }
        if (output.o(serialDesc) || self.metaInfo != null) {
            output.i(serialDesc, 5, CtaMetaInfo$$serializer.INSTANCE, self.metaInfo);
        }
        if (output.o(serialDesc) || self.subtext != null) {
            output.i(serialDesc, 6, z1.f88597a, self.subtext);
        }
        if (output.o(serialDesc) || self.disabledText != null) {
            output.i(serialDesc, 7, z1.f88597a, self.disabledText);
        }
        if (output.o(serialDesc) || self.strikethroughText != null) {
            output.i(serialDesc, 8, z1.f88597a, self.strikethroughText);
        }
        if (!output.o(serialDesc) && self.dlsType == null) {
            return;
        }
        output.i(serialDesc, 9, z1.f88597a, self.dlsType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDlsType() {
        return this.dlsType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCreativeId() {
        return this.creativeId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CtaMetaInfo getMetaInfo() {
        return this.metaInfo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSubtext() {
        return this.subtext;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDisabledText() {
        return this.disabledText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStrikethroughText() {
        return this.strikethroughText;
    }

    @NotNull
    public final Cta copy(String link, String creativeId, Analytics analytics, String text, String type, CtaMetaInfo metaInfo, String subtext, String disabledText, String strikethroughText, String dlsType) {
        return new Cta(link, creativeId, analytics, text, type, metaInfo, subtext, disabledText, strikethroughText, dlsType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Cta)) {
            return false;
        }
        Cta cta = (Cta) other;
        return Intrinsics.e(this.link, cta.link) && Intrinsics.e(this.creativeId, cta.creativeId) && Intrinsics.e(this.analytics, cta.analytics) && Intrinsics.e(this.text, cta.text) && Intrinsics.e(this.type, cta.type) && Intrinsics.e(this.metaInfo, cta.metaInfo) && Intrinsics.e(this.subtext, cta.subtext) && Intrinsics.e(this.disabledText, cta.disabledText) && Intrinsics.e(this.strikethroughText, cta.strikethroughText) && Intrinsics.e(this.dlsType, cta.dlsType);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final String getDisabledText() {
        return this.disabledText;
    }

    public final String getDlsType() {
        return this.dlsType;
    }

    public final String getLink() {
        return this.link;
    }

    public final CtaMetaInfo getMetaInfo() {
        return this.metaInfo;
    }

    public final String getStrikethroughText() {
        return this.strikethroughText;
    }

    public final String getSubtext() {
        return this.subtext;
    }

    public final String getText() {
        return this.text;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.link;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.creativeId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Analytics analytics = this.analytics;
        int iHashCode3 = (iHashCode2 + (analytics == null ? 0 : analytics.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.type;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CtaMetaInfo ctaMetaInfo = this.metaInfo;
        int iHashCode6 = (iHashCode5 + (ctaMetaInfo == null ? 0 : ctaMetaInfo.hashCode())) * 31;
        String str5 = this.subtext;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.disabledText;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.strikethroughText;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.dlsType;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.link;
        String str2 = this.creativeId;
        Analytics analytics = this.analytics;
        String str3 = this.text;
        String str4 = this.type;
        CtaMetaInfo ctaMetaInfo = this.metaInfo;
        String str5 = this.subtext;
        String str6 = this.disabledText;
        String str7 = this.strikethroughText;
        String str8 = this.dlsType;
        StringBuilder sbW = w.w("Cta(link=", str, ", creativeId=", str2, ", analytics=");
        sbW.append(analytics);
        sbW.append(", text=");
        sbW.append(str3);
        sbW.append(", type=");
        sbW.append(str4);
        sbW.append(", metaInfo=");
        sbW.append(ctaMetaInfo);
        sbW.append(", subtext=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", disabledText=", str6, ", strikethroughText=");
        return l.w(sbW, str7, ", dlsType=", str8, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.link);
        dest.writeString(this.creativeId);
        Analytics analytics = this.analytics;
        if (analytics == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            analytics.writeToParcel(dest, flags);
        }
        dest.writeString(this.text);
        dest.writeString(this.type);
        CtaMetaInfo ctaMetaInfo = this.metaInfo;
        if (ctaMetaInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            ctaMetaInfo.writeToParcel(dest, flags);
        }
        dest.writeString(this.subtext);
        dest.writeString(this.disabledText);
        dest.writeString(this.strikethroughText);
        dest.writeString(this.dlsType);
    }

    public Cta() {
        this((String) null, (String) null, (Analytics) null, (String) null, (String) null, (CtaMetaInfo) null, (String) null, (String) null, (String) null, (String) null, 1023, (DefaultConstructorMarker) null);
    }

    public Cta(String str, String str2, Analytics analytics, String str3, String str4, CtaMetaInfo ctaMetaInfo, String str5, String str6, String str7, String str8) {
        this.link = str;
        this.creativeId = str2;
        this.analytics = analytics;
        this.text = str3;
        this.type = str4;
        this.metaInfo = ctaMetaInfo;
        this.subtext = str5;
        this.disabledText = str6;
        this.strikethroughText = str7;
        this.dlsType = str8;
    }

    public /* synthetic */ Cta(String str, String str2, Analytics analytics, String str3, String str4, CtaMetaInfo ctaMetaInfo, String str5, String str6, String str7, String str8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : analytics, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : ctaMetaInfo, (i2 & 64) != 0 ? null : str5, (i2 & 128) != 0 ? null : str6, (i2 & 256) != 0 ? null : str7, (i2 & 512) != 0 ? null : str8);
    }
}
