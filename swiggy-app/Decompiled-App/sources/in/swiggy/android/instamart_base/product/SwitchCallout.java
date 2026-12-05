package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0002<;B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBC\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b(\u0010)J>\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b,\u0010#J\u0010\u0010-\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b-\u0010\u001cJ\u001a\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b1\u00102R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00103\u001a\u0004\b4\u0010#R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b6\u0010%R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b8\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b:\u0010)¨\u0006="}, d2 = {"Lin/swiggy/android/instamart_base/product/SwitchCallout;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/instamart_base/product/CalloutMedia;", "logo", "Lin/swiggy/android/instamart_base/product/ViewStyling;", "imageSize", "Lin/swiggy/android/instamart_base/product/BackgroundGradient;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "<init>", "(Ljava/lang/String;Lin/swiggy/android/instamart_base/product/CalloutMedia;Lin/swiggy/android/instamart_base/product/ViewStyling;Lin/swiggy/android/instamart_base/product/BackgroundGradient;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Lin/swiggy/android/instamart_base/product/CalloutMedia;Lin/swiggy/android/instamart_base/product/ViewStyling;Lin/swiggy/android/instamart_base/product/BackgroundGradient;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/SwitchCallout;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "()Lin/swiggy/android/instamart_base/product/CalloutMedia;", "component3", "()Lin/swiggy/android/instamart_base/product/ViewStyling;", "component4", "()Lin/swiggy/android/instamart_base/product/BackgroundGradient;", "copy", "(Ljava/lang/String;Lin/swiggy/android/instamart_base/product/CalloutMedia;Lin/swiggy/android/instamart_base/product/ViewStyling;Lin/swiggy/android/instamart_base/product/BackgroundGradient;)Lin/swiggy/android/instamart_base/product/SwitchCallout;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "Lin/swiggy/android/instamart_base/product/CalloutMedia;", "getLogo", "Lin/swiggy/android/instamart_base/product/ViewStyling;", "getImageSize", "Lin/swiggy/android/instamart_base/product/BackgroundGradient;", "getBackground", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class SwitchCallout implements Serializable, Parcelable {
    private final BackgroundGradient background;
    private final ViewStyling imageSize;
    private final CalloutMedia logo;

    @NotNull
    private final String text;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<SwitchCallout> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/SwitchCallout$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/SwitchCallout;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return SwitchCallout$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<SwitchCallout> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SwitchCallout createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SwitchCallout(parcel.readString(), parcel.readInt() == 0 ? null : CalloutMedia.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : ViewStyling.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? BackgroundGradient.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SwitchCallout[] newArray(int i2) {
            return new SwitchCallout[i2];
        }
    }

    public /* synthetic */ SwitchCallout(int i2, String str, CalloutMedia calloutMedia, ViewStyling viewStyling, BackgroundGradient backgroundGradient, u1 u1Var) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, SwitchCallout$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.text = str;
        if ((i2 & 2) == 0) {
            this.logo = null;
        } else {
            this.logo = calloutMedia;
        }
        if ((i2 & 4) == 0) {
            this.imageSize = null;
        } else {
            this.imageSize = viewStyling;
        }
        if ((i2 & 8) == 0) {
            this.background = null;
        } else {
            this.background = backgroundGradient;
        }
    }

    public static /* synthetic */ SwitchCallout copy$default(SwitchCallout switchCallout, String str, CalloutMedia calloutMedia, ViewStyling viewStyling, BackgroundGradient backgroundGradient, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = switchCallout.text;
        }
        if ((i2 & 2) != 0) {
            calloutMedia = switchCallout.logo;
        }
        if ((i2 & 4) != 0) {
            viewStyling = switchCallout.imageSize;
        }
        if ((i2 & 8) != 0) {
            backgroundGradient = switchCallout.background;
        }
        return switchCallout.copy(str, calloutMedia, viewStyling, backgroundGradient);
    }

    public static final /* synthetic */ void write$Self$instamart_base(SwitchCallout self, b output, SerialDescriptor serialDesc) {
        output.z(serialDesc, 0, self.text);
        if (output.o(serialDesc) || self.logo != null) {
            output.i(serialDesc, 1, CalloutMedia$$serializer.INSTANCE, self.logo);
        }
        if (output.o(serialDesc) || self.imageSize != null) {
            output.i(serialDesc, 2, ViewStyling$$serializer.INSTANCE, self.imageSize);
        }
        if (!output.o(serialDesc) && self.background == null) {
            return;
        }
        output.i(serialDesc, 3, BackgroundGradient$$serializer.INSTANCE, self.background);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CalloutMedia getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ViewStyling getImageSize() {
        return this.imageSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BackgroundGradient getBackground() {
        return this.background;
    }

    @NotNull
    public final SwitchCallout copy(@NotNull String text, CalloutMedia logo, ViewStyling imageSize, BackgroundGradient background) {
        text.getClass();
        return new SwitchCallout(text, logo, imageSize, background);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SwitchCallout)) {
            return false;
        }
        SwitchCallout switchCallout = (SwitchCallout) other;
        return Intrinsics.e(this.text, switchCallout.text) && Intrinsics.e(this.logo, switchCallout.logo) && Intrinsics.e(this.imageSize, switchCallout.imageSize) && Intrinsics.e(this.background, switchCallout.background);
    }

    public final BackgroundGradient getBackground() {
        return this.background;
    }

    public final ViewStyling getImageSize() {
        return this.imageSize;
    }

    public final CalloutMedia getLogo() {
        return this.logo;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        CalloutMedia calloutMedia = this.logo;
        int iHashCode2 = (iHashCode + (calloutMedia == null ? 0 : calloutMedia.hashCode())) * 31;
        ViewStyling viewStyling = this.imageSize;
        int iHashCode3 = (iHashCode2 + (viewStyling == null ? 0 : viewStyling.hashCode())) * 31;
        BackgroundGradient backgroundGradient = this.background;
        return iHashCode3 + (backgroundGradient != null ? backgroundGradient.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SwitchCallout(text=" + this.text + ", logo=" + this.logo + ", imageSize=" + this.imageSize + ", background=" + this.background + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.text);
        CalloutMedia calloutMedia = this.logo;
        if (calloutMedia == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            calloutMedia.writeToParcel(dest, flags);
        }
        ViewStyling viewStyling = this.imageSize;
        if (viewStyling == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            viewStyling.writeToParcel(dest, flags);
        }
        BackgroundGradient backgroundGradient = this.background;
        if (backgroundGradient == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            backgroundGradient.writeToParcel(dest, flags);
        }
    }

    public SwitchCallout(@NotNull String str, CalloutMedia calloutMedia, ViewStyling viewStyling, BackgroundGradient backgroundGradient) {
        str.getClass();
        this.text = str;
        this.logo = calloutMedia;
        this.imageSize = viewStyling;
        this.background = backgroundGradient;
    }

    public /* synthetic */ SwitchCallout(String str, CalloutMedia calloutMedia, ViewStyling viewStyling, BackgroundGradient backgroundGradient, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : calloutMedia, (i2 & 4) != 0 ? null : viewStyling, (i2 & 8) != 0 ? null : backgroundGradient);
    }
}
