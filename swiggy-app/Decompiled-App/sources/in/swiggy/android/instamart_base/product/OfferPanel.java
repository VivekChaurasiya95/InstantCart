package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.instamart.config.s;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0087\b\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0002KJBw\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011B{\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b'\u0010&J\u0012\u0010(\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b(\u0010&J\u0012\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b)\u0010&J\u0012\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b*\u0010&J\u0012\u0010+\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b+\u0010&J\u0080\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b.\u0010&J\u0010\u0010/\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b/\u0010\u0018J\u001a\u00103\u001a\u0002022\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b3\u00104J'\u0010<\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u00002\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0001¢\u0006\u0004\b:\u0010;R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010=\u001a\u0004\b>\u0010 R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010?\u001a\u0004\b@\u0010\"R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010A\u001a\u0004\bB\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010C\u001a\u0004\bD\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010C\u001a\u0004\bE\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\f\u0010C\u001a\u0004\bF\u0010&R\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\r\u0010C\u001a\u0004\bG\u0010&R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010C\u001a\u0004\bH\u0010&R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010C\u001a\u0004\bI\u0010&¨\u0006L"}, d2 = {"Lin/swiggy/android/instamart_base/product/OfferPanel;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "Lin/swiggy/android/instamart_base/product/AdditionalInfo;", "additionalInfo", "Lin/swiggy/android/instamart_base/product/Cta;", "cta", "", "", "icons", "subText", "subTextColor", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "textColor", "offerValue", "offerType", "<init>", "(Lin/swiggy/android/instamart_base/product/AdditionalInfo;Lin/swiggy/android/instamart_base/product/Cta;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/instamart_base/product/AdditionalInfo;Lin/swiggy/android/instamart_base/product/Cta;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lin/swiggy/android/instamart_base/product/AdditionalInfo;", "component2", "()Lin/swiggy/android/instamart_base/product/Cta;", "component3", "()Ljava/util/List;", "component4", "()Ljava/lang/String;", "component5", "component6", "component7", "component8", "component9", "copy", "(Lin/swiggy/android/instamart_base/product/AdditionalInfo;Lin/swiggy/android/instamart_base/product/Cta;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/instamart_base/product/OfferPanel;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/OfferPanel;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Lin/swiggy/android/instamart_base/product/AdditionalInfo;", "getAdditionalInfo", "Lin/swiggy/android/instamart_base/product/Cta;", "getCta", "Ljava/util/List;", "getIcons", "Ljava/lang/String;", "getSubText", "getSubTextColor", "getText", "getTextColor", "getOfferValue", "getOfferType", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class OfferPanel implements Serializable, Parcelable {
    private final AdditionalInfo additionalInfo;
    private final Cta cta;

    @NotNull
    private final List<String> icons;
    private final String offerType;
    private final String offerValue;
    private final String subText;
    private final String subTextColor;
    private final String text;
    private final String textColor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<OfferPanel> CREATOR = new Creator();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(29)), null, null, null, null, null, null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/OfferPanel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/OfferPanel;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return OfferPanel$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<OfferPanel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfferPanel createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OfferPanel(parcel.readInt() == 0 ? null : AdditionalInfo.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Cta.CREATOR.createFromParcel(parcel) : null, parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfferPanel[] newArray(int i2) {
            return new OfferPanel[i2];
        }
    }

    public OfferPanel(int i2, AdditionalInfo additionalInfo, Cta cta, List list, String str, String str2, String str3, String str4, String str5, String str6, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.additionalInfo = null;
        } else {
            this.additionalInfo = additionalInfo;
        }
        if ((i2 & 2) == 0) {
            this.cta = null;
        } else {
            this.cta = cta;
        }
        if ((i2 & 4) == 0) {
            this.icons = EmptyList.f87280a;
        } else {
            this.icons = list;
        }
        if ((i2 & 8) == 0) {
            this.subText = null;
        } else {
            this.subText = str;
        }
        if ((i2 & 16) == 0) {
            this.subTextColor = null;
        } else {
            this.subTextColor = str2;
        }
        if ((i2 & 32) == 0) {
            this.text = null;
        } else {
            this.text = str3;
        }
        if ((i2 & 64) == 0) {
            this.textColor = null;
        } else {
            this.textColor = str4;
        }
        if ((i2 & 128) == 0) {
            this.offerValue = null;
        } else {
            this.offerValue = str5;
        }
        if ((i2 & 256) == 0) {
            this.offerType = null;
        } else {
            this.offerType = str6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(z1.f88597a, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OfferPanel copy$default(OfferPanel offerPanel, AdditionalInfo additionalInfo, Cta cta, List list, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            additionalInfo = offerPanel.additionalInfo;
        }
        if ((i2 & 2) != 0) {
            cta = offerPanel.cta;
        }
        if ((i2 & 4) != 0) {
            list = offerPanel.icons;
        }
        if ((i2 & 8) != 0) {
            str = offerPanel.subText;
        }
        if ((i2 & 16) != 0) {
            str2 = offerPanel.subTextColor;
        }
        if ((i2 & 32) != 0) {
            str3 = offerPanel.text;
        }
        if ((i2 & 64) != 0) {
            str4 = offerPanel.textColor;
        }
        if ((i2 & 128) != 0) {
            str5 = offerPanel.offerValue;
        }
        if ((i2 & 256) != 0) {
            str6 = offerPanel.offerType;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        String str11 = str2;
        List list2 = list;
        return offerPanel.copy(additionalInfo, cta, list2, str, str11, str9, str10, str7, str8);
    }

    public static final void write$Self$instamart_base(OfferPanel self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (output.o(serialDesc) || self.additionalInfo != null) {
            output.i(serialDesc, 0, AdditionalInfo$$serializer.INSTANCE, self.additionalInfo);
        }
        if (output.o(serialDesc) || self.cta != null) {
            output.i(serialDesc, 1, Cta$$serializer.INSTANCE, self.cta);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.icons, EmptyList.f87280a)) {
            output.C(serialDesc, 2, lazyArr[2].getF87262a(), self.icons);
        }
        if (output.o(serialDesc) || self.subText != null) {
            output.i(serialDesc, 3, z1.f88597a, self.subText);
        }
        if (output.o(serialDesc) || self.subTextColor != null) {
            output.i(serialDesc, 4, z1.f88597a, self.subTextColor);
        }
        if (output.o(serialDesc) || self.text != null) {
            output.i(serialDesc, 5, z1.f88597a, self.text);
        }
        if (output.o(serialDesc) || self.textColor != null) {
            output.i(serialDesc, 6, z1.f88597a, self.textColor);
        }
        if (output.o(serialDesc) || self.offerValue != null) {
            output.i(serialDesc, 7, z1.f88597a, self.offerValue);
        }
        if (!output.o(serialDesc) && self.offerType == null) {
            return;
        }
        output.i(serialDesc, 8, z1.f88597a, self.offerType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AdditionalInfo getAdditionalInfo() {
        return this.additionalInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<String> component3() {
        return this.icons;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubText() {
        return this.subText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubTextColor() {
        return this.subTextColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOfferValue() {
        return this.offerValue;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOfferType() {
        return this.offerType;
    }

    @NotNull
    public final OfferPanel copy(AdditionalInfo additionalInfo, Cta cta, @NotNull List<String> icons, String subText, String subTextColor, String text, String textColor, String offerValue, String offerType) {
        icons.getClass();
        return new OfferPanel(additionalInfo, cta, icons, subText, subTextColor, text, textColor, offerValue, offerType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferPanel)) {
            return false;
        }
        OfferPanel offerPanel = (OfferPanel) other;
        return Intrinsics.e(this.additionalInfo, offerPanel.additionalInfo) && Intrinsics.e(this.cta, offerPanel.cta) && Intrinsics.e(this.icons, offerPanel.icons) && Intrinsics.e(this.subText, offerPanel.subText) && Intrinsics.e(this.subTextColor, offerPanel.subTextColor) && Intrinsics.e(this.text, offerPanel.text) && Intrinsics.e(this.textColor, offerPanel.textColor) && Intrinsics.e(this.offerValue, offerPanel.offerValue) && Intrinsics.e(this.offerType, offerPanel.offerType);
    }

    public final AdditionalInfo getAdditionalInfo() {
        return this.additionalInfo;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<String> getIcons() {
        return this.icons;
    }

    public final String getOfferType() {
        return this.offerType;
    }

    public final String getOfferValue() {
        return this.offerValue;
    }

    public final String getSubText() {
        return this.subText;
    }

    public final String getSubTextColor() {
        return this.subTextColor;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        AdditionalInfo additionalInfo = this.additionalInfo;
        int iHashCode = (additionalInfo == null ? 0 : additionalInfo.hashCode()) * 31;
        Cta cta = this.cta;
        int iD = l.d((iHashCode + (cta == null ? 0 : cta.hashCode())) * 31, 31, this.icons);
        String str = this.subText;
        int iHashCode2 = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTextColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textColor;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.offerValue;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.offerType;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        AdditionalInfo additionalInfo = this.additionalInfo;
        Cta cta = this.cta;
        List<String> list = this.icons;
        String str = this.subText;
        String str2 = this.subTextColor;
        String str3 = this.text;
        String str4 = this.textColor;
        String str5 = this.offerValue;
        String str6 = this.offerType;
        StringBuilder sb = new StringBuilder("OfferPanel(additionalInfo=");
        sb.append(additionalInfo);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", icons=");
        androidx.activity.a.B(sb, list, ", subText=", str, ", subTextColor=");
        androidx.compose.ui.unit.a.z(sb, str2, ", text=", str3, ", textColor=");
        androidx.compose.ui.unit.a.z(sb, str4, ", offerValue=", str5, ", offerType=");
        return l.v(sb, str6, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        AdditionalInfo additionalInfo = this.additionalInfo;
        if (additionalInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            additionalInfo.writeToParcel(dest, flags);
        }
        Cta cta = this.cta;
        if (cta == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cta.writeToParcel(dest, flags);
        }
        dest.writeStringList(this.icons);
        dest.writeString(this.subText);
        dest.writeString(this.subTextColor);
        dest.writeString(this.text);
        dest.writeString(this.textColor);
        dest.writeString(this.offerValue);
        dest.writeString(this.offerType);
    }

    public OfferPanel(AdditionalInfo additionalInfo, Cta cta, List list, String str, String str2, String str3, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : additionalInfo, (i2 & 2) != 0 ? null : cta, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : str6);
    }

    public OfferPanel() {
        this((AdditionalInfo) null, (Cta) null, (List) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 511, (DefaultConstructorMarker) null);
    }

    public OfferPanel(AdditionalInfo additionalInfo, Cta cta, @NotNull List<String> list, String str, String str2, String str3, String str4, String str5, String str6) {
        list.getClass();
        this.additionalInfo = additionalInfo;
        this.cta = cta;
        this.icons = list;
        this.subText = str;
        this.subTextColor = str2;
        this.text = str3;
        this.textColor = str4;
        this.offerValue = str5;
        this.offerType = str6;
    }
}
