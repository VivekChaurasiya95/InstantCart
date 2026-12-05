package in.swiggy.android.track.editreceiverdetails.data;

import com.airbnb.lottie.compose.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/TextFieldFocusState;", "", "isFocused", "", "<init>", "(Z)V", "()Z", "ReceiverName", "ReceiverPhone", "Lin/swiggy/android/track/editreceiverdetails/data/TextFieldFocusState$ReceiverName;", "Lin/swiggy/android/track/editreceiverdetails/data/TextFieldFocusState$ReceiverPhone;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class TextFieldFocusState {
    public static final int $stable = 0;
    private final boolean isFocused;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/TextFieldFocusState$ReceiverName;", "Lin/swiggy/android/track/editreceiverdetails/data/TextFieldFocusState;", "isFocused", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ReceiverName extends TextFieldFocusState {
        public static final int $stable = 0;
        private final boolean isFocused;

        public ReceiverName(boolean z) {
            super(z, null);
            this.isFocused = z;
        }

        public static /* synthetic */ ReceiverName copy$default(ReceiverName receiverName, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = receiverName.isFocused;
            }
            return receiverName.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsFocused() {
            return this.isFocused;
        }

        @NotNull
        public final ReceiverName copy(boolean isFocused) {
            return new ReceiverName(isFocused);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReceiverName) && this.isFocused == ((ReceiverName) other).isFocused;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isFocused);
        }

        @Override // in.swiggy.android.track.editreceiverdetails.data.TextFieldFocusState
        /* JADX INFO: renamed from: isFocused */
        public boolean getIsFocused() {
            return this.isFocused;
        }

        @NotNull
        public String toString() {
            return a.o("ReceiverName(isFocused=", ")", this.isFocused);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/TextFieldFocusState$ReceiverPhone;", "Lin/swiggy/android/track/editreceiverdetails/data/TextFieldFocusState;", "isFocused", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ReceiverPhone extends TextFieldFocusState {
        public static final int $stable = 0;
        private final boolean isFocused;

        public ReceiverPhone(boolean z) {
            super(z, null);
            this.isFocused = z;
        }

        public static /* synthetic */ ReceiverPhone copy$default(ReceiverPhone receiverPhone, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = receiverPhone.isFocused;
            }
            return receiverPhone.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsFocused() {
            return this.isFocused;
        }

        @NotNull
        public final ReceiverPhone copy(boolean isFocused) {
            return new ReceiverPhone(isFocused);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReceiverPhone) && this.isFocused == ((ReceiverPhone) other).isFocused;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isFocused);
        }

        @Override // in.swiggy.android.track.editreceiverdetails.data.TextFieldFocusState
        /* JADX INFO: renamed from: isFocused */
        public boolean getIsFocused() {
            return this.isFocused;
        }

        @NotNull
        public String toString() {
            return a.o("ReceiverPhone(isFocused=", ")", this.isFocused);
        }
    }

    private TextFieldFocusState(boolean z) {
        this.isFocused = z;
    }

    /* JADX INFO: renamed from: isFocused, reason: from getter */
    public boolean getIsFocused() {
        return this.isFocused;
    }

    public /* synthetic */ TextFieldFocusState(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(z);
    }
}
