package in.swiggy.android.track.editreceiverdetails.data;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState;", "", "<init>", "()V", "EditReceiverHalfCardOpen", "EditReceiverStateSuccess", "EditReceiverStateError", "Dismiss", "RedirectHelp", "HideHalfCard", "ShowPhonePermissionDialog", "Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState$Dismiss;", "Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState$EditReceiverHalfCardOpen;", "Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState$EditReceiverStateError;", "Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState$EditReceiverStateSuccess;", "Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState$HideHalfCard;", "Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState$RedirectHelp;", "Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState$ShowPhonePermissionDialog;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class EditReceiverState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState$Dismiss;", "Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Dismiss extends EditReceiverState {
        public static final int $stable = 0;

        @NotNull
        public static final Dismiss INSTANCE = new Dismiss();

        private Dismiss() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Dismiss);
        }

        public int hashCode() {
            return 195035016;
        }

        @NotNull
        public String toString() {
            return "Dismiss";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState$EditReceiverHalfCardOpen;", "Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class EditReceiverHalfCardOpen extends EditReceiverState {
        public static final int $stable = 0;

        @NotNull
        public static final EditReceiverHalfCardOpen INSTANCE = new EditReceiverHalfCardOpen();

        private EditReceiverHalfCardOpen() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof EditReceiverHalfCardOpen);
        }

        public int hashCode() {
            return -1676614072;
        }

        @NotNull
        public String toString() {
            return "EditReceiverHalfCardOpen";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState$EditReceiverStateSuccess;", "Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class EditReceiverStateSuccess extends EditReceiverState {
        public static final int $stable = 0;

        @NotNull
        public static final EditReceiverStateSuccess INSTANCE = new EditReceiverStateSuccess();

        private EditReceiverStateSuccess() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof EditReceiverStateSuccess);
        }

        public int hashCode() {
            return -2035509843;
        }

        @NotNull
        public String toString() {
            return "EditReceiverStateSuccess";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState$HideHalfCard;", "Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HideHalfCard extends EditReceiverState {
        public static final int $stable = 0;

        @NotNull
        public static final HideHalfCard INSTANCE = new HideHalfCard();

        private HideHalfCard() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof HideHalfCard);
        }

        public int hashCode() {
            return 1971609351;
        }

        @NotNull
        public String toString() {
            return "HideHalfCard";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState$RedirectHelp;", "Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState;", "orderId", "", "<init>", "(Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RedirectHelp extends EditReceiverState {
        public static final int $stable = 0;

        @NotNull
        private final String orderId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RedirectHelp(@NotNull String str) {
            super(null);
            str.getClass();
            this.orderId = str;
        }

        public static /* synthetic */ RedirectHelp copy$default(RedirectHelp redirectHelp, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = redirectHelp.orderId;
            }
            return redirectHelp.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        public final RedirectHelp copy(@NotNull String orderId) {
            orderId.getClass();
            return new RedirectHelp(orderId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RedirectHelp) && Intrinsics.e(this.orderId, ((RedirectHelp) other).orderId);
        }

        @NotNull
        public final String getOrderId() {
            return this.orderId;
        }

        public int hashCode() {
            return this.orderId.hashCode();
        }

        @NotNull
        public String toString() {
            return w.D("RedirectHelp(orderId=", this.orderId, ")");
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState$ShowPhonePermissionDialog;", "Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ShowPhonePermissionDialog extends EditReceiverState {
        public static final int $stable = 0;

        @NotNull
        public static final ShowPhonePermissionDialog INSTANCE = new ShowPhonePermissionDialog();

        private ShowPhonePermissionDialog() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ShowPhonePermissionDialog);
        }

        public int hashCode() {
            return -1508299770;
        }

        @NotNull
        public String toString() {
            return "ShowPhonePermissionDialog";
        }
    }

    public /* synthetic */ EditReceiverState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private EditReceiverState() {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState$EditReceiverStateError;", "Lin/swiggy/android/track/editreceiverdetails/data/EditReceiverState;", AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, "", "illus", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "getIllus", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class EditReceiverStateError extends EditReceiverState {
        public static final int $stable = 0;
        private final String illus;
        private final String reason;

        public /* synthetic */ EditReceiverStateError(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2);
        }

        public static /* synthetic */ EditReceiverStateError copy$default(EditReceiverStateError editReceiverStateError, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = editReceiverStateError.reason;
            }
            if ((i2 & 2) != 0) {
                str2 = editReceiverStateError.illus;
            }
            return editReceiverStateError.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIllus() {
            return this.illus;
        }

        @NotNull
        public final EditReceiverStateError copy(String reason, String illus) {
            return new EditReceiverStateError(reason, illus);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EditReceiverStateError)) {
                return false;
            }
            EditReceiverStateError editReceiverStateError = (EditReceiverStateError) other;
            return Intrinsics.e(this.reason, editReceiverStateError.reason) && Intrinsics.e(this.illus, editReceiverStateError.illus);
        }

        public final String getIllus() {
            return this.illus;
        }

        public final String getReason() {
            return this.reason;
        }

        public int hashCode() {
            String str = this.reason;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.illus;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return l.q("EditReceiverStateError(reason=", this.reason, ", illus=", this.illus, ")");
        }

        public EditReceiverStateError(String str, String str2) {
            super(null);
            this.reason = str;
            this.illus = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public EditReceiverStateError() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }
}
