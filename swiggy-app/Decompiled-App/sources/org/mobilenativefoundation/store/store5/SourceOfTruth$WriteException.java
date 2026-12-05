package org.mobilenativefoundation.store.store5;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"org/mobilenativefoundation/store/store5/SourceOfTruth$WriteException", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "store_release"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SourceOfTruth$WriteException extends RuntimeException {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SourceOfTruth$WriteException.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.e(null, null) && Intrinsics.e(null, null) && Intrinsics.e(getCause(), ((SourceOfTruth$WriteException) obj).getCause());
    }

    public final int hashCode() {
        return (0 * 31) + 0;
    }
}
