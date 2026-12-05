package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.o;
import androidx.work.g;
import com.bumptech.glide.e;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/work/multiprocess/parcelable/ParcelableData;", "Landroid/os/Parcelable;", "work-multiprocess_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"BanParcelableUsage"})
public final class ParcelableData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ParcelableData> CREATOR = new o(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f12873a;

    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    /* JADX WARN: Illegal instructions before constructor call */
    public ParcelableData(Parcel parcel) {
        g gVarJ;
        parcel.getClass();
        byte[] bArrCreateByteArray = parcel.createByteArray();
        if (bArrCreateByteArray != null) {
            g gVar = g.b;
            gVarJ = e.j(bArrCreateByteArray);
            gVarJ = gVarJ == null ? g.b : gVarJ;
        }
        this(gVarJ);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        g gVar = this.f12873a;
        gVar.getClass();
        g gVar2 = g.b;
        parcel.writeByteArray(e.V(gVar));
    }

    public ParcelableData(g gVar) {
        gVar.getClass();
        this.f12873a = gVar;
    }
}
