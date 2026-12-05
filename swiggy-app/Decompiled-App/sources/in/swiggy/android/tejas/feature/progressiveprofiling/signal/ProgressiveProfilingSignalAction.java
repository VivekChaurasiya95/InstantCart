package in.swiggy.android.tejas.feature.progressiveprofiling.signal;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0007\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/progressiveprofiling/signal/ProgressiveProfilingSignalAction;", "Landroid/os/Parcelable;", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "SET", "RESET", "Lin/swiggy/android/tejas/feature/progressiveprofiling/signal/ProgressiveProfilingSignalAction$RESET;", "Lin/swiggy/android/tejas/feature/progressiveprofiling/signal/ProgressiveProfilingSignalAction$SET;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ProgressiveProfilingSignalAction implements Parcelable {

    @NotNull
    private final String id;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/tejas/feature/progressiveprofiling/signal/ProgressiveProfilingSignalAction$RESET;", "Lin/swiggy/android/tejas/feature/progressiveprofiling/signal/ProgressiveProfilingSignalAction;", "<init>", "()V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class RESET extends ProgressiveProfilingSignalAction {

        @NotNull
        public static final RESET INSTANCE = new RESET();

        @NotNull
        public static final Parcelable.Creator<RESET> CREATOR = new a();

        public static final class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return RESET.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i2) {
                return new RESET[i2];
            }
        }

        private RESET() {
            super("UNSET");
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/tejas/feature/progressiveprofiling/signal/ProgressiveProfilingSignalAction$SET;", "Lin/swiggy/android/tejas/feature/progressiveprofiling/signal/ProgressiveProfilingSignalAction;", "<init>", "()V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class SET extends ProgressiveProfilingSignalAction {

        @NotNull
        public static final SET INSTANCE = new SET();

        @NotNull
        public static final Parcelable.Creator<SET> CREATOR = new a();

        public static final class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return SET.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i2) {
                return new SET[i2];
            }
        }

        private SET() {
            super("SET");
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

    public ProgressiveProfilingSignalAction(String str) {
        this.id = str;
    }
}
