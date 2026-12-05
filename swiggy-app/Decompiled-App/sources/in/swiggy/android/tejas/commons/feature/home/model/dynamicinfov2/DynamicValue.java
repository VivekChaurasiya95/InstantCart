package in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.ui.unit.a;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicValue;", "Landroid/os/Parcelable;", "<init>", "()V", "Value", "Timer", "Progress", "ImageInfo", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicValue$ImageInfo;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicValue$Progress;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicValue$Timer;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicValue$Value;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class DynamicValue implements Parcelable {

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0005J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicValue$ImageInfo;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicValue;", "imageId", "", "cornerRadius", "", "<init>", "(Ljava/lang/String;I)V", "getImageId", "()Ljava/lang/String;", "getCornerRadius", "()I", "component1", "component2", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ImageInfo extends DynamicValue {

        @NotNull
        public static final Parcelable.Creator<ImageInfo> CREATOR = new Creator();
        private final int cornerRadius;

        @NotNull
        private final String imageId;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Creator implements Parcelable.Creator<ImageInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ImageInfo createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new ImageInfo(parcel.readString(), parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ImageInfo[] newArray(int i2) {
                return new ImageInfo[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageInfo(@NotNull String str, int i2) {
            super(null);
            str.getClass();
            this.imageId = str;
            this.cornerRadius = i2;
        }

        public static /* synthetic */ ImageInfo copy$default(ImageInfo imageInfo, String str, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = imageInfo.imageId;
            }
            if ((i3 & 2) != 0) {
                i2 = imageInfo.cornerRadius;
            }
            return imageInfo.copy(str, i2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getImageId() {
            return this.imageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCornerRadius() {
            return this.cornerRadius;
        }

        @NotNull
        public final ImageInfo copy(@NotNull String imageId, int cornerRadius) {
            imageId.getClass();
            return new ImageInfo(imageId, cornerRadius);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageInfo)) {
                return false;
            }
            ImageInfo imageInfo = (ImageInfo) other;
            return Intrinsics.e(this.imageId, imageInfo.imageId) && this.cornerRadius == imageInfo.cornerRadius;
        }

        public final int getCornerRadius() {
            return this.cornerRadius;
        }

        @NotNull
        public final String getImageId() {
            return this.imageId;
        }

        public int hashCode() {
            return Integer.hashCode(this.cornerRadius) + (this.imageId.hashCode() * 31);
        }

        @NotNull
        public String toString() {
            return a.j(this.cornerRadius, "ImageInfo(imageId=", this.imageId, ", cornerRadius=", ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            dest.getClass();
            dest.writeString(this.imageId);
            dest.writeInt(this.cornerRadius);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicValue$Progress;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicValue;", "progressBar", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/ProgressBar;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/ProgressBar;)V", "getProgressBar", "()Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/ProgressBar;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Progress extends DynamicValue {

        @NotNull
        public static final Parcelable.Creator<Progress> CREATOR = new Creator();

        @NotNull
        private final ProgressBar progressBar;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Creator implements Parcelable.Creator<Progress> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Progress createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Progress(ProgressBar.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Progress[] newArray(int i2) {
                return new Progress[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Progress(@NotNull ProgressBar progressBar) {
            super(null);
            progressBar.getClass();
            this.progressBar = progressBar;
        }

        public static /* synthetic */ Progress copy$default(Progress progress, ProgressBar progressBar, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                progressBar = progress.progressBar;
            }
            return progress.copy(progressBar);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProgressBar getProgressBar() {
            return this.progressBar;
        }

        @NotNull
        public final Progress copy(@NotNull ProgressBar progressBar) {
            progressBar.getClass();
            return new Progress(progressBar);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Progress) && Intrinsics.e(this.progressBar, ((Progress) other).progressBar);
        }

        @NotNull
        public final ProgressBar getProgressBar() {
            return this.progressBar;
        }

        public int hashCode() {
            return this.progressBar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Progress(progressBar=" + this.progressBar + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            dest.getClass();
            this.progressBar.writeToParcel(dest, flags);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicValue$Timer;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicValue;", "timerInfo", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/TimerInfo;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/TimerInfo;)V", "getTimerInfo", "()Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/TimerInfo;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Timer extends DynamicValue {

        @NotNull
        public static final Parcelable.Creator<Timer> CREATOR = new Creator();

        @NotNull
        private final TimerInfo timerInfo;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Creator implements Parcelable.Creator<Timer> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Timer createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Timer(TimerInfo.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Timer[] newArray(int i2) {
                return new Timer[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Timer(@NotNull TimerInfo timerInfo) {
            super(null);
            timerInfo.getClass();
            this.timerInfo = timerInfo;
        }

        public static /* synthetic */ Timer copy$default(Timer timer, TimerInfo timerInfo, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                timerInfo = timer.timerInfo;
            }
            return timer.copy(timerInfo);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TimerInfo getTimerInfo() {
            return this.timerInfo;
        }

        @NotNull
        public final Timer copy(@NotNull TimerInfo timerInfo) {
            timerInfo.getClass();
            return new Timer(timerInfo);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Timer) && Intrinsics.e(this.timerInfo, ((Timer) other).timerInfo);
        }

        @NotNull
        public final TimerInfo getTimerInfo() {
            return this.timerInfo;
        }

        public int hashCode() {
            return this.timerInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Timer(timerInfo=" + this.timerInfo + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            dest.getClass();
            this.timerInfo.writeToParcel(dest, flags);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicValue$Value;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicValue;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Value extends DynamicValue {

        @NotNull
        public static final Parcelable.Creator<Value> CREATOR = new Creator();

        @NotNull
        private final String value;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Creator implements Parcelable.Creator<Value> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Value createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Value(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Value[] newArray(int i2) {
                return new Value[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Value(@NotNull String str) {
            super(null);
            str.getClass();
            this.value = str;
        }

        public static /* synthetic */ Value copy$default(Value value, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = value.value;
            }
            return value.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final Value copy(@NotNull String value) {
            value.getClass();
            return new Value(value);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Value) && Intrinsics.e(this.value, ((Value) other).value);
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return w.D("Value(value=", this.value, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            dest.getClass();
            dest.writeString(this.value);
        }
    }

    public /* synthetic */ DynamicValue(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DynamicValue() {
    }
}
