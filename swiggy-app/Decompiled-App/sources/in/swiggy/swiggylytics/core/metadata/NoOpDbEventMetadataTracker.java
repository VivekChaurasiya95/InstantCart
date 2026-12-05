package in.swiggy.swiggylytics.core.metadata;

import in.swiggy.swiggylytics.core.models.Event;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/NoOpDbEventMetadataTracker;", "Lin/swiggy/swiggylytics/core/metadata/DbEventMetadataTracker;", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NoOpDbEventMetadataTracker implements DbEventMetadataTracker {
    public static final NoOpDbEventMetadataTracker b = new NoOpDbEventMetadataTracker();

    @Override // in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker
    public final void a(MetaStore metaStore, ArrayList arrayList) {
        metaStore.getClass();
    }

    @Override // in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker
    public final void b(Event event, DbEntryReason dbEntryReason) {
        dbEntryReason.getClass();
    }

    @Override // in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker
    public final void c(MetaStore metaStore, List list) {
        metaStore.getClass();
        list.getClass();
    }

    @Override // in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker
    public final void d(MetaStore metaStore, List list) {
        metaStore.getClass();
        list.getClass();
    }

    @Override // in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker
    public final void e(MetaStore metaStore, List list, boolean z, int i2) {
        metaStore.getClass();
        list.getClass();
    }

    @Override // in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker
    public final void f(Collection collection, DbEntryReason dbEntryReason) {
        dbEntryReason.getClass();
    }

    @Override // in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker
    public final boolean isEnabled() {
        return false;
    }
}
