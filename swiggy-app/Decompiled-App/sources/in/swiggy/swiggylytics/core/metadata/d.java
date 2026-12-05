package in.swiggy.swiggylytics.core.metadata;

import android.content.Context;
import androidx.room.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85612a = 0;
    public final /* synthetic */ ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MetaStore f85613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoomDbEventMetadataTracker f85614d;

    public /* synthetic */ d(RoomDbEventMetadataTracker roomDbEventMetadataTracker, MetaStore metaStore, ArrayList arrayList) {
        this.f85614d = roomDbEventMetadataTracker;
        this.f85613c = metaStore;
        this.b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f85612a) {
            case 0:
                RoomDbEventMetadataTracker roomDbEventMetadataTracker = this.f85614d;
                long jLongValue = ((Number) roomDbEventMetadataTracker.f85589d.invoke()).longValue();
                Context context = roomDbEventMetadataTracker.b;
                MetaStore metaStore = this.f85613c;
                u uVarDatabase = metaStore.database(context);
                com.phonepe.intent.sdk.api.d dVar = new com.phonepe.intent.sdk.api.d(metaStore, roomDbEventMetadataTracker, this.b, jLongValue, 4);
                uVarDatabase.getClass();
                uVarDatabase.u(new androidx.compose.foundation.relocation.b(dVar, 16));
                break;
            default:
                Iterator it = CollectionsKt.M(this.b, 500).iterator();
                while (it.hasNext()) {
                    this.f85613c.metaDao(this.f85614d.b).e((List) it.next());
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d(ArrayList arrayList, MetaStore metaStore, RoomDbEventMetadataTracker roomDbEventMetadataTracker) {
        this.b = arrayList;
        this.f85613c = metaStore;
        this.f85614d = roomDbEventMetadataTracker;
    }
}
