package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/TextDetailInfo;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/feature/timeline/model/InstructionData;", "viewText", "Lin/swiggy/android/tejas/feature/timeline/model/InstructionData;", "b", "()Lin/swiggy/android/tejas/feature/timeline/model/InstructionData;", "setViewText", "(Lin/swiggy/android/tejas/feature/timeline/model/InstructionData;)V", "Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;", "viewAction", "Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;", "a", "()Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;", "setViewAction", "(Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TextDetailInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TextDetailInfo> CREATOR = new a();

    @SerializedName("view_action")
    private TextSpan viewAction;

    @SerializedName("view_text")
    private InstructionData viewText;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TextDetailInfo(parcel.readInt() == 0 ? null : InstructionData.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? TextSpan.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new TextDetailInfo[i2];
        }
    }

    public TextDetailInfo(InstructionData instructionData, TextSpan textSpan) {
        this.viewText = instructionData;
        this.viewAction = textSpan;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextSpan getViewAction() {
        return this.viewAction;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final InstructionData getViewText() {
        return this.viewText;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextDetailInfo)) {
            return false;
        }
        TextDetailInfo textDetailInfo = (TextDetailInfo) obj;
        return Intrinsics.e(this.viewText, textDetailInfo.viewText) && Intrinsics.e(this.viewAction, textDetailInfo.viewAction);
    }

    public final int hashCode() {
        InstructionData instructionData = this.viewText;
        int iHashCode = (instructionData == null ? 0 : instructionData.hashCode()) * 31;
        TextSpan textSpan = this.viewAction;
        return iHashCode + (textSpan != null ? textSpan.hashCode() : 0);
    }

    public final String toString() {
        return "TextDetailInfo(viewText=" + this.viewText + ", viewAction=" + this.viewAction + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        InstructionData instructionData = this.viewText;
        if (instructionData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            instructionData.writeToParcel(parcel, i2);
        }
        TextSpan textSpan = this.viewAction;
        if (textSpan == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            textSpan.writeToParcel(parcel, i2);
        }
    }

    public TextDetailInfo() {
        this(null, null);
    }
}
