package in.swiggy.android.tejas.commons.listing.grid.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.a;
import androidx.appcompat.widget.a1;
import defpackage.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "Landroid/os/Parcelable;", "topLeft", "", "topRight", "bottomLeft", "bottomRight", "<init>", "(FFFF)V", "getTopLeft", "()F", "getTopRight", "getBottomLeft", "getBottomRight", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CornerRadius implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CornerRadius> CREATOR = new Creator();
    private final float bottomLeft;
    private final float bottomRight;
    private final float topLeft;
    private final float topRight;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<CornerRadius> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CornerRadius createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CornerRadius(parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CornerRadius[] newArray(int i2) {
            return new CornerRadius[i2];
        }
    }

    public CornerRadius(float f2, float f3, float f4, float f5) {
        this.topLeft = f2;
        this.topRight = f3;
        this.bottomLeft = f4;
        this.bottomRight = f5;
    }

    public static /* synthetic */ CornerRadius copy$default(CornerRadius cornerRadius, float f2, float f3, float f4, float f5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = cornerRadius.topLeft;
        }
        if ((i2 & 2) != 0) {
            f3 = cornerRadius.topRight;
        }
        if ((i2 & 4) != 0) {
            f4 = cornerRadius.bottomLeft;
        }
        if ((i2 & 8) != 0) {
            f5 = cornerRadius.bottomRight;
        }
        return cornerRadius.copy(f2, f3, f4, f5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getTopLeft() {
        return this.topLeft;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTopRight() {
        return this.topRight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getBottomLeft() {
        return this.bottomLeft;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getBottomRight() {
        return this.bottomRight;
    }

    @NotNull
    public final CornerRadius copy(float topLeft, float topRight, float bottomLeft, float bottomRight) {
        return new CornerRadius(topLeft, topRight, bottomLeft, bottomRight);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CornerRadius)) {
            return false;
        }
        CornerRadius cornerRadius = (CornerRadius) other;
        return Float.compare(this.topLeft, cornerRadius.topLeft) == 0 && Float.compare(this.topRight, cornerRadius.topRight) == 0 && Float.compare(this.bottomLeft, cornerRadius.bottomLeft) == 0 && Float.compare(this.bottomRight, cornerRadius.bottomRight) == 0;
    }

    public final float getBottomLeft() {
        return this.bottomLeft;
    }

    public final float getBottomRight() {
        return this.bottomRight;
    }

    public final float getTopLeft() {
        return this.topLeft;
    }

    public final float getTopRight() {
        return this.topRight;
    }

    public int hashCode() {
        return Float.hashCode(this.bottomRight) + a1.c(this.bottomLeft, a1.c(this.topRight, Float.hashCode(this.topLeft) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        float f2 = this.topLeft;
        float f3 = this.topRight;
        return a.m(w.t("CornerRadius(topLeft=", f2, ", topRight=", f3, ", bottomLeft="), this.bottomLeft, ", bottomRight=", this.bottomRight, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeFloat(this.topLeft);
        dest.writeFloat(this.topRight);
        dest.writeFloat(this.bottomLeft);
        dest.writeFloat(this.bottomRight);
    }
}
