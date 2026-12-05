package in.swiggy.android.tejas.feature.progressiveprofiling.signal;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0007\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/progressiveprofiling/signal/ProgressiveProfilingSignal;", "Landroid/os/Parcelable;", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", MenuItem.VEG, "NON_VEG", "Lin/swiggy/android/tejas/feature/progressiveprofiling/signal/ProgressiveProfilingSignal$NON_VEG;", "Lin/swiggy/android/tejas/feature/progressiveprofiling/signal/ProgressiveProfilingSignal$VEG;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ProgressiveProfilingSignal implements Parcelable {

    @NotNull
    private final String id;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/tejas/feature/progressiveprofiling/signal/ProgressiveProfilingSignal$NON_VEG;", "Lin/swiggy/android/tejas/feature/progressiveprofiling/signal/ProgressiveProfilingSignal;", "<init>", "()V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class NON_VEG extends ProgressiveProfilingSignal {

        @NotNull
        public static final NON_VEG INSTANCE = new NON_VEG();

        @NotNull
        public static final Parcelable.Creator<NON_VEG> CREATOR = new a();

        public static final class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return NON_VEG.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i2) {
                return new NON_VEG[i2];
            }
        }

        private NON_VEG() {
            super(MenuItem.NON_VEG);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/tejas/feature/progressiveprofiling/signal/ProgressiveProfilingSignal$VEG;", "Lin/swiggy/android/tejas/feature/progressiveprofiling/signal/ProgressiveProfilingSignal;", "<init>", "()V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class VEG extends ProgressiveProfilingSignal {

        @NotNull
        public static final VEG INSTANCE = new VEG();

        @NotNull
        public static final Parcelable.Creator<VEG> CREATOR = new a();

        public static final class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return VEG.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i2) {
                return new VEG[i2];
            }
        }

        private VEG() {
            super(MenuItem.VEG);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    public ProgressiveProfilingSignal(String str) {
        this.id = str;
    }
}
