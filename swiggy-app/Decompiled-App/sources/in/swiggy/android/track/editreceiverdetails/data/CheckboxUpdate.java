package in.swiggy.android.track.editreceiverdetails.data;

import com.airbnb.lottie.compose.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/CheckboxUpdate;", "", "<init>", "()V", "PermanentUpdate", "Lin/swiggy/android/track/editreceiverdetails/data/CheckboxUpdate$PermanentUpdate;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class CheckboxUpdate {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/CheckboxUpdate$PermanentUpdate;", "Lin/swiggy/android/track/editreceiverdetails/data/CheckboxUpdate;", "isChecked", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PermanentUpdate extends CheckboxUpdate {
        public static final int $stable = 0;
        private final boolean isChecked;

        public PermanentUpdate(boolean z) {
            super(null);
            this.isChecked = z;
        }

        public static /* synthetic */ PermanentUpdate copy$default(PermanentUpdate permanentUpdate, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = permanentUpdate.isChecked;
            }
            return permanentUpdate.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsChecked() {
            return this.isChecked;
        }

        @NotNull
        public final PermanentUpdate copy(boolean isChecked) {
            return new PermanentUpdate(isChecked);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PermanentUpdate) && this.isChecked == ((PermanentUpdate) other).isChecked;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isChecked);
        }

        public final boolean isChecked() {
            return this.isChecked;
        }

        @NotNull
        public String toString() {
            return a.o("PermanentUpdate(isChecked=", ")", this.isChecked);
        }
    }

    public /* synthetic */ CheckboxUpdate(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CheckboxUpdate() {
    }
}
