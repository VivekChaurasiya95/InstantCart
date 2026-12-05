package in.swiggy.android.repositories.cart.services;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u000bHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroUpdateCartInput;", "", AuthorizationResponseParser.SCOPE, "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lin/swiggy/android/repositories/cart/services/MroCartEntry;", "isEmpty", "", "cartSource", "mroParentCartMetadata", "Lin/swiggy/android/repositories/cart/services/MroParentCartMetadata;", "<init>", "(Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Lin/swiggy/android/repositories/cart/services/MroParentCartMetadata;)V", "getScope", "()Ljava/lang/String;", "getEntries", "()Ljava/util/List;", "()Z", "getCartSource", "getMroParentCartMetadata", "()Lin/swiggy/android/repositories/cart/services/MroParentCartMetadata;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MroUpdateCartInput {
    private final String cartSource;

    @NotNull
    private final List<MroCartEntry> entries;
    private final boolean isEmpty;
    private final MroParentCartMetadata mroParentCartMetadata;

    @NotNull
    private final String scope;

    public MroUpdateCartInput(@NotNull String str, @NotNull List<MroCartEntry> list, boolean z, String str2, MroParentCartMetadata mroParentCartMetadata) {
        str.getClass();
        list.getClass();
        this.scope = str;
        this.entries = list;
        this.isEmpty = z;
        this.cartSource = str2;
        this.mroParentCartMetadata = mroParentCartMetadata;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MroUpdateCartInput copy$default(MroUpdateCartInput mroUpdateCartInput, String str, List list, boolean z, String str2, MroParentCartMetadata mroParentCartMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mroUpdateCartInput.scope;
        }
        if ((i2 & 2) != 0) {
            list = mroUpdateCartInput.entries;
        }
        if ((i2 & 4) != 0) {
            z = mroUpdateCartInput.isEmpty;
        }
        if ((i2 & 8) != 0) {
            str2 = mroUpdateCartInput.cartSource;
        }
        if ((i2 & 16) != 0) {
            mroParentCartMetadata = mroUpdateCartInput.mroParentCartMetadata;
        }
        MroParentCartMetadata mroParentCartMetadata2 = mroParentCartMetadata;
        boolean z2 = z;
        return mroUpdateCartInput.copy(str, list, z2, str2, mroParentCartMetadata2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    @NotNull
    public final List<MroCartEntry> component2() {
        return this.entries;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsEmpty() {
        return this.isEmpty;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCartSource() {
        return this.cartSource;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MroParentCartMetadata getMroParentCartMetadata() {
        return this.mroParentCartMetadata;
    }

    @NotNull
    public final MroUpdateCartInput copy(@NotNull String scope, @NotNull List<MroCartEntry> entries, boolean isEmpty, String cartSource, MroParentCartMetadata mroParentCartMetadata) {
        scope.getClass();
        entries.getClass();
        return new MroUpdateCartInput(scope, entries, isEmpty, cartSource, mroParentCartMetadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MroUpdateCartInput)) {
            return false;
        }
        MroUpdateCartInput mroUpdateCartInput = (MroUpdateCartInput) other;
        return Intrinsics.e(this.scope, mroUpdateCartInput.scope) && Intrinsics.e(this.entries, mroUpdateCartInput.entries) && this.isEmpty == mroUpdateCartInput.isEmpty && Intrinsics.e(this.cartSource, mroUpdateCartInput.cartSource) && Intrinsics.e(this.mroParentCartMetadata, mroUpdateCartInput.mroParentCartMetadata);
    }

    public final String getCartSource() {
        return this.cartSource;
    }

    @NotNull
    public final List<MroCartEntry> getEntries() {
        return this.entries;
    }

    public final MroParentCartMetadata getMroParentCartMetadata() {
        return this.mroParentCartMetadata;
    }

    @NotNull
    public final String getScope() {
        return this.scope;
    }

    public int hashCode() {
        int iC = w.c(l.d(this.scope.hashCode() * 31, 31, this.entries), 31, this.isEmpty);
        String str = this.cartSource;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        MroParentCartMetadata mroParentCartMetadata = this.mroParentCartMetadata;
        return iHashCode + (mroParentCartMetadata != null ? mroParentCartMetadata.hashCode() : 0);
    }

    public final boolean isEmpty() {
        return this.isEmpty;
    }

    @NotNull
    public String toString() {
        String str = this.scope;
        List<MroCartEntry> list = this.entries;
        boolean z = this.isEmpty;
        String str2 = this.cartSource;
        MroParentCartMetadata mroParentCartMetadata = this.mroParentCartMetadata;
        StringBuilder sbQ = a1.q("MroUpdateCartInput(scope=", str, ", entries=", list, ", isEmpty=");
        androidx.compose.ui.unit.a.B(sbQ, z, ", cartSource=", str2, ", mroParentCartMetadata=");
        sbQ.append(mroParentCartMetadata);
        sbQ.append(")");
        return sbQ.toString();
    }
}
