package in.swiggy.android.dodigitalmenu.model.request;

import com.google.gson.annotations.JsonAdapter;
import in.swiggy.android.tejas.feature.listing.splitcard.request.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/dodigitalmenu/model/request/UpdateUserConsentRequestBody;", "", "identifier", "", "consentValue", "", "<init>", "(Ljava/lang/String;Z)V", "getIdentifier$annotations", "()V", "getIdentifier", "()Ljava/lang/String;", "getConsentValue$annotations", "getConsentValue", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class UpdateUserConsentRequestBody {
    public static final int $stable = 0;

    @JsonAdapter(a.class)
    private final boolean consentValue;

    @NotNull
    private final String identifier;

    public UpdateUserConsentRequestBody(@NotNull String str, boolean z) {
        str.getClass();
        this.identifier = str;
        this.consentValue = z;
    }

    public static /* synthetic */ UpdateUserConsentRequestBody copy$default(UpdateUserConsentRequestBody updateUserConsentRequestBody, String str, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = updateUserConsentRequestBody.identifier;
        }
        if ((i2 & 2) != 0) {
            z = updateUserConsentRequestBody.consentValue;
        }
        return updateUserConsentRequestBody.copy(str, z);
    }

    public static /* synthetic */ void getConsentValue$annotations() {
    }

    public static /* synthetic */ void getIdentifier$annotations() {
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getConsentValue() {
        return this.consentValue;
    }

    @NotNull
    public final UpdateUserConsentRequestBody copy(@NotNull String identifier, boolean consentValue) {
        identifier.getClass();
        return new UpdateUserConsentRequestBody(identifier, consentValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateUserConsentRequestBody)) {
            return false;
        }
        UpdateUserConsentRequestBody updateUserConsentRequestBody = (UpdateUserConsentRequestBody) other;
        return Intrinsics.e(this.identifier, updateUserConsentRequestBody.identifier) && this.consentValue == updateUserConsentRequestBody.consentValue;
    }

    public final boolean getConsentValue() {
        return this.consentValue;
    }

    @NotNull
    public final String getIdentifier() {
        return this.identifier;
    }

    public int hashCode() {
        return Boolean.hashCode(this.consentValue) + (this.identifier.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return com.google.android.gms.internal.ads.a.g("UpdateUserConsentRequestBody(identifier=", this.identifier, ", consentValue=", this.consentValue, ")");
    }
}
