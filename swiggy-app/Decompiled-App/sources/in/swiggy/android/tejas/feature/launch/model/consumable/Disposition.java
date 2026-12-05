package in.swiggy.android.tejas.feature.launch.model.consumable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/feature/launch/model/consumable/Disposition;", "Landroid/os/Parcelable;", "", "id", "I", "a", "()I", "", "value", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "", "possibleRatings", "[I", "b", "()[I", "CREATOR", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Disposition implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);
    private final int id;

    @NotNull
    private final int[] possibleRatings;

    @NotNull
    private final String value;

    public Disposition(int i2, String str, int[] iArr) {
        str.getClass();
        iArr.getClass();
        this.id = i2;
        this.value = str;
        this.possibleRatings = iArr;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int[] getPossibleRatings() {
        return this.possibleRatings;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Disposition.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        Disposition disposition = (Disposition) obj;
        return this.id == disposition.id && Intrinsics.e(this.value, disposition.value) && Arrays.equals(this.possibleRatings, disposition.possibleRatings);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.possibleRatings) + w.b(Integer.hashCode(this.id) * 31, 31, this.value);
    }

    public final String toString() {
        int i2 = this.id;
        String str = this.value;
        return l.v(androidx.compose.ui.unit.a.n(i2, "Disposition(id=", ", value=", str, ", possibleRatings="), Arrays.toString(this.possibleRatings), ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.id);
        parcel.writeString(this.value);
        parcel.writeIntArray(this.possibleRatings);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.launch.model.consumable.Disposition$a, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i2 = parcel.readInt();
            String strValueOf = String.valueOf(parcel.readString());
            int[] iArrCreateIntArray = parcel.createIntArray();
            if (iArrCreateIntArray == null) {
                iArrCreateIntArray = new int[0];
            }
            return new Disposition(i2, strValueOf, iArrCreateIntArray);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new Disposition[i2];
        }

        private Companion() {
        }
    }
}
