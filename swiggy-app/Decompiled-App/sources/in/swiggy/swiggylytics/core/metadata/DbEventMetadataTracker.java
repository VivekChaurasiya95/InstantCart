package in.swiggy.swiggylytics.core.metadata;

import in.swiggy.swiggylytics.core.models.Event;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/DbEventMetadataTracker;", "", "Companion", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface DbEventMetadataTracker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f85577a = Companion.f85578a;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/DbEventMetadataTracker$Companion;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ Companion f85578a = new Companion();
        public static volatile DbEventMetadataTracker b = NoOpDbEventMetadataTracker.b;
    }

    static DbEventMetadataTracker get() {
        f85577a.getClass();
        return Companion.b;
    }

    void a(MetaStore metaStore, ArrayList arrayList);

    void b(Event event, DbEntryReason dbEntryReason);

    void c(MetaStore metaStore, List list);

    void d(MetaStore metaStore, List list);

    void e(MetaStore metaStore, List list, boolean z, int i2);

    void f(Collection collection, DbEntryReason dbEntryReason);

    boolean isEnabled();
}
