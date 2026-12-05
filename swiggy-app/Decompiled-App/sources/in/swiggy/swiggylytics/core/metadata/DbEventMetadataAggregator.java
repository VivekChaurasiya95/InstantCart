package in.swiggy.swiggylytics.core.metadata;

import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/DbEventMetadataAggregator;", "", "Companion", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DbEventMetadataAggregator {
    public static final int[] b = {1, 5, 10};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f85573a = new LinkedHashMap();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/DbEventMetadataAggregator$Companion;", "", "", "ATTR_TOTAL", "Ljava/lang/String;", "ATTR_WITHOUT_METADATA", "COUNTER_DB_READ", "COUNTER_NETWORK_ATTEMPT", "COUNTER_NETWORK_FAILURE", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
    }

    public final void a(MetaStore metaStore, MetaSnapshotRow metaSnapshotRow) {
        String key = metaStore.getKey();
        c("total_events_in_db");
        c(key + "_events_count");
        if (!metaSnapshotRow.f85583a) {
            c("events_without_metadata_count");
            String lowerCase = "UNKNOWN".toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            c("reason_" + lowerCase + "_" + key + "_count");
            return;
        }
        String str = metaSnapshotRow.b;
        String lowerCase2 = (str != null ? str : "UNKNOWN").toLowerCase(Locale.ROOT);
        lowerCase2.getClass();
        c("reason_" + lowerCase2 + "_" + key + "_count");
        b(metaSnapshotRow.f85584c, "db_read", key);
        b(metaSnapshotRow.f85585d, "network_attempt", key);
        b(metaSnapshotRow.f85586e, "network_failure", key);
    }

    public final void b(int i2, String str, String str2) {
        for (int i3 = 0; i3 < 3; i3++) {
            int i4 = b[i3];
            if (i2 > i4) {
                c(str + "_gt" + i4 + "_" + str2 + "_count");
            }
        }
    }

    public final void c(String str) {
        LinkedHashMap linkedHashMap = this.f85573a;
        Long l2 = (Long) linkedHashMap.get(str);
        linkedHashMap.put(str, Long.valueOf((l2 != null ? l2.longValue() : 0L) + 1));
    }
}
