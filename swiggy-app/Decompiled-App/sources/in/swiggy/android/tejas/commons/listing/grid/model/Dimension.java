package in.swiggy.android.tejas.commons.listing.grid.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\""}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "Landroid/os/Parcelable;", "type", "Lin/swiggy/android/tejas/commons/listing/grid/model/DimensionType;", "value", "", "reference", "Lin/swiggy/android/tejas/commons/listing/grid/model/DimensionReference;", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/DimensionType;FLin/swiggy/android/tejas/commons/listing/grid/model/DimensionReference;)V", "getType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/DimensionType;", "getValue", "()F", "getReference", "()Lin/swiggy/android/tejas/commons/listing/grid/model/DimensionReference;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Dimension implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Dimension> CREATOR = new Creator();

    @NotNull
    private final DimensionReference reference;

    @NotNull
    private final DimensionType type;
    private final float value;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<Dimension> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Dimension createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Dimension(DimensionType.valueOf(parcel.readString()), parcel.readFloat(), DimensionReference.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Dimension[] newArray(int i2) {
            return new Dimension[i2];
        }
    }

    public Dimension(@NotNull DimensionType dimensionType, float f2, @NotNull DimensionReference dimensionReference) {
        dimensionType.getClass();
        dimensionReference.getClass();
        this.type = dimensionType;
        this.value = f2;
        this.reference = dimensionReference;
    }

    public static /* synthetic */ Dimension copy$default(Dimension dimension, DimensionType dimensionType, float f2, DimensionReference dimensionReference, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dimensionType = dimension.type;
        }
        if ((i2 & 2) != 0) {
            f2 = dimension.value;
        }
        if ((i2 & 4) != 0) {
            dimensionReference = dimension.reference;
        }
        return dimension.copy(dimensionType, f2, dimensionReference);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DimensionType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getValue() {
        return this.value;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DimensionReference getReference() {
        return this.reference;
    }

    @NotNull
    public final Dimension copy(@NotNull DimensionType type, float value, @NotNull DimensionReference reference) {
        type.getClass();
        reference.getClass();
        return new Dimension(type, value, reference);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Dimension)) {
            return false;
        }
        Dimension dimension = (Dimension) other;
        return this.type == dimension.type && Float.compare(this.value, dimension.value) == 0 && this.reference == dimension.reference;
    }

    @NotNull
    public final DimensionReference getReference() {
        return this.reference;
    }

    @NotNull
    public final DimensionType getType() {
        return this.type;
    }

    public final float getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.reference.hashCode() + a1.c(this.value, this.type.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        return "Dimension(type=" + this.type + ", value=" + this.value + ", reference=" + this.reference + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.type.name());
        dest.writeFloat(this.value);
        dest.writeString(this.reference.name());
    }
}
