package in.swiggy.swiggylytics.core.eventHandler;

import android.content.Context;
import androidx.room.t;
import androidx.room.u;
import in.swiggy.swiggylytics.core.metadata.EventMetaDao;
import in.swiggy.swiggylytics.core.store.CommonEventsDao;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/swiggylytics/core/eventHandler/CommonEventsDatabase;", "Landroidx/room/u;", "<init>", "()V", "Companion", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class CommonEventsDatabase extends u {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static CommonEventsDatabase f85415l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final CommonEventsDatabase$Companion$MIGRATION_1_2$1 f85416m = new CommonEventsDatabase$Companion$MIGRATION_1_2$1(1, 2);
    public static final CommonEventsDatabase$Companion$MIGRATION_2_3$1 n = new CommonEventsDatabase$Companion$MIGRATION_2_3$1(2, 3);
    public static final CommonEventsDatabase$Companion$MIGRATION_3_4$1 o = new CommonEventsDatabase$Companion$MIGRATION_3_4$1(3, 4);

    @Metadata(d1 = {"\u0000\u0019\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0003\u0002\u0005\b\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/swiggylytics/core/eventHandler/CommonEventsDatabase$Companion;", "", "in/swiggy/swiggylytics/core/eventHandler/CommonEventsDatabase$Companion$MIGRATION_1_2$1", "MIGRATION_1_2", "Lin/swiggy/swiggylytics/core/eventHandler/CommonEventsDatabase$Companion$MIGRATION_1_2$1;", "in/swiggy/swiggylytics/core/eventHandler/CommonEventsDatabase$Companion$MIGRATION_2_3$1", "MIGRATION_2_3", "Lin/swiggy/swiggylytics/core/eventHandler/CommonEventsDatabase$Companion$MIGRATION_2_3$1;", "in/swiggy/swiggylytics/core/eventHandler/CommonEventsDatabase$Companion$MIGRATION_3_4$1", "MIGRATION_3_4", "Lin/swiggy/swiggylytics/core/eventHandler/CommonEventsDatabase$Companion$MIGRATION_3_4$1;", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static CommonEventsDatabase a(Context context) {
            context.getClass();
            if (CommonEventsDatabase.f85415l == null) {
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                t tVarD = androidx.room.b.d(applicationContext, CommonEventsDatabase.class, "common-swiggylytics-database");
                tVarD.a(CommonEventsDatabase.f85416m, CommonEventsDatabase.n, CommonEventsDatabase.o);
                CommonEventsDatabase.f85415l = (CommonEventsDatabase) tVarD.b();
            }
            CommonEventsDatabase commonEventsDatabase = CommonEventsDatabase.f85415l;
            commonEventsDatabase.getClass();
            return commonEventsDatabase;
        }
    }

    public abstract CommonEventsDao x();

    public abstract EventMetaDao y();
}
