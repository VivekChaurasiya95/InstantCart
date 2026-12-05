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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u000bHÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0015¨\u0006 "}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroCartScopeSnapshot;", "", AuthorizationResponseParser.SCOPE, "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lin/swiggy/android/repositories/cart/services/MroCartEntry;", "totalItemCount", "", "restaurantIds", "isEmpty", "", "<init>", "(Ljava/lang/String;Ljava/util/List;ILjava/util/List;Z)V", "getScope", "()Ljava/lang/String;", "getEntries", "()Ljava/util/List;", "getTotalItemCount", "()I", "getRestaurantIds", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MroCartScopeSnapshot {

    @NotNull
    private final List<MroCartEntry> entries;
    private final boolean isEmpty;

    @NotNull
    private final List<String> restaurantIds;

    @NotNull
    private final String scope;
    private final int totalItemCount;

    public MroCartScopeSnapshot(@NotNull String str, @NotNull List<MroCartEntry> list, int i2, @NotNull List<String> list2, boolean z) {
        str.getClass();
        list.getClass();
        list2.getClass();
        this.scope = str;
        this.entries = list;
        this.totalItemCount = i2;
        this.restaurantIds = list2;
        this.isEmpty = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MroCartScopeSnapshot copy$default(MroCartScopeSnapshot mroCartScopeSnapshot, String str, List list, int i2, List list2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mroCartScopeSnapshot.scope;
        }
        if ((i3 & 2) != 0) {
            list = mroCartScopeSnapshot.entries;
        }
        if ((i3 & 4) != 0) {
            i2 = mroCartScopeSnapshot.totalItemCount;
        }
        if ((i3 & 8) != 0) {
            list2 = mroCartScopeSnapshot.restaurantIds;
        }
        if ((i3 & 16) != 0) {
            z = mroCartScopeSnapshot.isEmpty;
        }
        boolean z2 = z;
        int i4 = i2;
        return mroCartScopeSnapshot.copy(str, list, i4, list2, z2);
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
    public final int getTotalItemCount() {
        return this.totalItemCount;
    }

    @NotNull
    public final List<String> component4() {
        return this.restaurantIds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsEmpty() {
        return this.isEmpty;
    }

    @NotNull
    public final MroCartScopeSnapshot copy(@NotNull String scope, @NotNull List<MroCartEntry> entries, int totalItemCount, @NotNull List<String> restaurantIds, boolean isEmpty) {
        scope.getClass();
        entries.getClass();
        restaurantIds.getClass();
        return new MroCartScopeSnapshot(scope, entries, totalItemCount, restaurantIds, isEmpty);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MroCartScopeSnapshot)) {
            return false;
        }
        MroCartScopeSnapshot mroCartScopeSnapshot = (MroCartScopeSnapshot) other;
        return Intrinsics.e(this.scope, mroCartScopeSnapshot.scope) && Intrinsics.e(this.entries, mroCartScopeSnapshot.entries) && this.totalItemCount == mroCartScopeSnapshot.totalItemCount && Intrinsics.e(this.restaurantIds, mroCartScopeSnapshot.restaurantIds) && this.isEmpty == mroCartScopeSnapshot.isEmpty;
    }

    @NotNull
    public final List<MroCartEntry> getEntries() {
        return this.entries;
    }

    @NotNull
    public final List<String> getRestaurantIds() {
        return this.restaurantIds;
    }

    @NotNull
    public final String getScope() {
        return this.scope;
    }

    public final int getTotalItemCount() {
        return this.totalItemCount;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isEmpty) + l.d(l.b(this.totalItemCount, l.d(this.scope.hashCode() * 31, 31, this.entries), 31), 31, this.restaurantIds);
    }

    public final boolean isEmpty() {
        return this.isEmpty;
    }

    @NotNull
    public String toString() {
        String str = this.scope;
        List<MroCartEntry> list = this.entries;
        int i2 = this.totalItemCount;
        List<String> list2 = this.restaurantIds;
        boolean z = this.isEmpty;
        StringBuilder sbQ = a1.q("MroCartScopeSnapshot(scope=", str, ", entries=", list, ", totalItemCount=");
        sbQ.append(i2);
        sbQ.append(", restaurantIds=");
        sbQ.append(list2);
        sbQ.append(", isEmpty=");
        return w.q(sbQ, z, ")");
    }
}
