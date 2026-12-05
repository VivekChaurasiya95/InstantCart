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
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 62\u00020\u00012\u00020\u0002:\u000276B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\n\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0010\u0010#\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b#\u0010\u001aJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b$\u0010!J\u0012\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b%\u0010!JF\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b(\u0010!J\u0010\u0010)\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b)\u0010\u001aJ\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b0\u0010!R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b1\u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b3\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b4\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b5\u0010!¨\u00068"}, d2 = {"Lin/swiggy/android/instamart_base/product/StealDealComm;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "iconId", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "progressBarValue", "textColor", "preselectText", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/StealDealComm;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lin/swiggy/android/instamart_base/product/StealDealComm;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIconId", "getText", "I", "getProgressBarValue", "getTextColor", "getPreselectText", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class StealDealComm implements Serializable, Parcelable {

    @NotNull
    private final String iconId;
    private final String preselectText;
    private final int progressBarValue;

    @NotNull
    private final String text;
    private final String textColor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<StealDealComm> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/StealDealComm$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/StealDealComm;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return StealDealComm$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<StealDealComm> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StealDealComm createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new StealDealComm(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StealDealComm[] newArray(int i2) {
            return new StealDealComm[i2];
        }
    }

    public /* synthetic */ StealDealComm(int i2, String str, String str2, int i3, String str3, String str4, u1 u1Var) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, StealDealComm$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.iconId = str;
        this.text = str2;
        if ((i2 & 4) == 0) {
            this.progressBarValue = 0;
        } else {
            this.progressBarValue = i3;
        }
        if ((i2 & 8) == 0) {
            this.textColor = null;
        } else {
            this.textColor = str3;
        }
        if ((i2 & 16) == 0) {
            this.preselectText = null;
        } else {
            this.preselectText = str4;
        }
    }

    public static /* synthetic */ StealDealComm copy$default(StealDealComm stealDealComm, String str, String str2, int i2, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = stealDealComm.iconId;
        }
        if ((i3 & 2) != 0) {
            str2 = stealDealComm.text;
        }
        if ((i3 & 4) != 0) {
            i2 = stealDealComm.progressBarValue;
        }
        if ((i3 & 8) != 0) {
            str3 = stealDealComm.textColor;
        }
        if ((i3 & 16) != 0) {
            str4 = stealDealComm.preselectText;
        }
        String str5 = str4;
        int i4 = i2;
        return stealDealComm.copy(str, str2, i4, str3, str5);
    }

    public static final /* synthetic */ void write$Self$instamart_base(StealDealComm self, b output, SerialDescriptor serialDesc) {
        output.z(serialDesc, 0, self.iconId);
        output.z(serialDesc, 1, self.text);
        if (output.o(serialDesc) || self.progressBarValue != 0) {
            output.u(2, self.progressBarValue, serialDesc);
        }
        if (output.o(serialDesc) || self.textColor != null) {
            output.i(serialDesc, 3, z1.f88597a, self.textColor);
        }
        if (!output.o(serialDesc) && self.preselectText == null) {
            return;
        }
        output.i(serialDesc, 4, z1.f88597a, self.preselectText);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIconId() {
        return this.iconId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getProgressBarValue() {
        return this.progressBarValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPreselectText() {
        return this.preselectText;
    }

    @NotNull
    public final StealDealComm copy(@NotNull String iconId, @NotNull String text, int progressBarValue, String textColor, String preselectText) {
        iconId.getClass();
        text.getClass();
        return new StealDealComm(iconId, text, progressBarValue, textColor, preselectText);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StealDealComm)) {
            return false;
        }
        StealDealComm stealDealComm = (StealDealComm) other;
        return Intrinsics.e(this.iconId, stealDealComm.iconId) && Intrinsics.e(this.text, stealDealComm.text) && this.progressBarValue == stealDealComm.progressBarValue && Intrinsics.e(this.textColor, stealDealComm.textColor) && Intrinsics.e(this.preselectText, stealDealComm.preselectText);
    }

    @NotNull
    public final String getIconId() {
        return this.iconId;
    }

    public final String getPreselectText() {
        return this.preselectText;
    }

    public final int getProgressBarValue() {
        return this.progressBarValue;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        int iB = l.b(this.progressBarValue, w.b(this.iconId.hashCode() * 31, 31, this.text), 31);
        String str = this.textColor;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.preselectText;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.iconId;
        String str2 = this.text;
        int i2 = this.progressBarValue;
        String str3 = this.textColor;
        String str4 = this.preselectText;
        StringBuilder sbW = w.w("StealDealComm(iconId=", str, ", text=", str2, ", progressBarValue=");
        androidx.compose.ui.unit.a.x(sbW, i2, ", textColor=", str3, ", preselectText=");
        return l.v(sbW, str4, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.iconId);
        dest.writeString(this.text);
        dest.writeInt(this.progressBarValue);
        dest.writeString(this.textColor);
        dest.writeString(this.preselectText);
    }

    public StealDealComm(@NotNull String str, @NotNull String str2, int i2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.iconId = str;
        this.text = str2;
        this.progressBarValue = i2;
        this.textColor = str3;
        this.preselectText = str4;
    }

    public /* synthetic */ StealDealComm(String str, String str2, int i2, String str3, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? null : str4);
    }
}
