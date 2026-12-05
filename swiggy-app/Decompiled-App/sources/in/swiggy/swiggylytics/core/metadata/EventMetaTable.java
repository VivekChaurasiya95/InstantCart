package in.swiggy.swiggylytics.core.metadata;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/EventMetaTable;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class EventMetaTable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85582a;

    public EventMetaTable(String str) {
        str.getClass();
        this.f85582a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EventMetaTable) && Intrinsics.e(this.f85582a, ((EventMetaTable) obj).f85582a);
    }

    public final int hashCode() {
        return Long.hashCode(0L) + l.c(l.c(l.c(l.b(0, l.b(0, l.b(0, l.b(0, l.b(0, this.f85582a.hashCode() * 29791, 31), 31), 31), 31), 31), 31, 0L), 31, 0L), 31, 0L);
    }

    public final String toString() {
        return w.D("EventMetaTable(eventId=", this.f85582a, ", firstReason=null, lastReason=null, persistCount=0, dbReadCount=0, networkAttemptCount=0, networkFailureCount=0, httpAttemptCount=0, firstPersistedAt=0, lastPersistedAt=0, lastDbReadAt=0, lastNetworkAttemptAt=0)");
    }
}
