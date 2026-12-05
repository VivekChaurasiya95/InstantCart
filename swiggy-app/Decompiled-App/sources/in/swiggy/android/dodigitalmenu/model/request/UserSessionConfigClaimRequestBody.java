package in.swiggy.android.dodigitalmenu.model.request;

import androidx.activity.a;
import in.juspay.hyper.constants.Labels;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/dodigitalmenu/model/request/UserSessionConfigClaimRequestBody;", "", Labels.Device.IDENTIFIERS, "", "", "<init>", "(Ljava/util/List;)V", "getIdentifiers$annotations", "()V", "getIdentifiers", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class UserSessionConfigClaimRequestBody {
    public static final int $stable = 8;

    @NotNull
    private final List<String> identifiers;

    public UserSessionConfigClaimRequestBody(@NotNull List<String> list) {
        list.getClass();
        this.identifiers = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserSessionConfigClaimRequestBody copy$default(UserSessionConfigClaimRequestBody userSessionConfigClaimRequestBody, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = userSessionConfigClaimRequestBody.identifiers;
        }
        return userSessionConfigClaimRequestBody.copy(list);
    }

    public static /* synthetic */ void getIdentifiers$annotations() {
    }

    @NotNull
    public final List<String> component1() {
        return this.identifiers;
    }

    @NotNull
    public final UserSessionConfigClaimRequestBody copy(@NotNull List<String> identifiers) {
        identifiers.getClass();
        return new UserSessionConfigClaimRequestBody(identifiers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UserSessionConfigClaimRequestBody) && Intrinsics.e(this.identifiers, ((UserSessionConfigClaimRequestBody) other).identifiers);
    }

    @NotNull
    public final List<String> getIdentifiers() {
        return this.identifiers;
    }

    public int hashCode() {
        return this.identifiers.hashCode();
    }

    @NotNull
    public String toString() {
        return a.k("UserSessionConfigClaimRequestBody(identifiers=", ")", this.identifiers);
    }
}
