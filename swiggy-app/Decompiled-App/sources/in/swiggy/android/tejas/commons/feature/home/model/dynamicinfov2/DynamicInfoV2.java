package in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2;

import android.os.Parcel;
import android.os.Parcelable;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicInfoV2;", "Landroid/os/Parcelable;", PayU3DS2Constants.KEY, "", "dynamicValue", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicValue;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicValue;)V", "getKey", "()Ljava/lang/String;", "getDynamicValue", "()Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicValue;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DynamicInfoV2 implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DynamicInfoV2> CREATOR = new Creator();

    @NotNull
    private final DynamicValue dynamicValue;

    @NotNull
    private final String key;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<DynamicInfoV2> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DynamicInfoV2 createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DynamicInfoV2(parcel.readString(), (DynamicValue) parcel.readParcelable(DynamicInfoV2.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DynamicInfoV2[] newArray(int i2) {
            return new DynamicInfoV2[i2];
        }
    }

    public DynamicInfoV2(@NotNull String str, @NotNull DynamicValue dynamicValue) {
        str.getClass();
        dynamicValue.getClass();
        this.key = str;
        this.dynamicValue = dynamicValue;
    }

    public static /* synthetic */ DynamicInfoV2 copy$default(DynamicInfoV2 dynamicInfoV2, String str, DynamicValue dynamicValue, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dynamicInfoV2.key;
        }
        if ((i2 & 2) != 0) {
            dynamicValue = dynamicInfoV2.dynamicValue;
        }
        return dynamicInfoV2.copy(str, dynamicValue);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DynamicValue getDynamicValue() {
        return this.dynamicValue;
    }

    @NotNull
    public final DynamicInfoV2 copy(@NotNull String key, @NotNull DynamicValue dynamicValue) {
        key.getClass();
        dynamicValue.getClass();
        return new DynamicInfoV2(key, dynamicValue);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicInfoV2)) {
            return false;
        }
        DynamicInfoV2 dynamicInfoV2 = (DynamicInfoV2) other;
        return Intrinsics.e(this.key, dynamicInfoV2.key) && Intrinsics.e(this.dynamicValue, dynamicInfoV2.dynamicValue);
    }

    @NotNull
    public final DynamicValue getDynamicValue() {
        return this.dynamicValue;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public int hashCode() {
        return this.dynamicValue.hashCode() + (this.key.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "DynamicInfoV2(key=" + this.key + ", dynamicValue=" + this.dynamicValue + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.key);
        dest.writeParcelable(this.dynamicValue, flags);
    }
}
