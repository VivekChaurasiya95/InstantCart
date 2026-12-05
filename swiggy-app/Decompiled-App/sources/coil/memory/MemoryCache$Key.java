package coil.memory;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"coil/memory/MemoryCache$Key", "Landroid/os/Parcelable;", "coil-base_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MemoryCache$Key implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MemoryCache$Key> CREATOR = new r(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13291a;
    public final Map b;

    public MemoryCache$Key(String str, Map map) {
        this.f13291a = str;
        this.b = map;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemoryCache$Key)) {
            return false;
        }
        MemoryCache$Key memoryCache$Key = (MemoryCache$Key) obj;
        return Intrinsics.e(this.f13291a, memoryCache$Key.f13291a) && Intrinsics.e(this.b, memoryCache$Key.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f13291a.hashCode() * 31);
    }

    public final String toString() {
        return "Key(key=" + this.f13291a + ", extras=" + this.b + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f13291a);
        Map map = this.b;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            parcel.writeString((String) entry.getKey());
            parcel.writeString((String) entry.getValue());
        }
    }

    public /* synthetic */ MemoryCache$Key(String str) {
        this(str, p0.c());
    }
}
