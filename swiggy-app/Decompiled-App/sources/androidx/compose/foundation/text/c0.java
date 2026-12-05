package androidx.compose.foundation.text;

import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4577a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4578c;

    public /* synthetic */ c0(androidx.work.impl.model.e eVar, boolean z) {
        this.f4577a = 1;
        this.f4578c = eVar;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        kotlinx.coroutines.flow.b0 b0VarI;
        int i2 = this.f4577a;
        Object obj = this.f4578c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                androidx.compose.foundation.text.input.internal.b bVar = (androidx.compose.foundation.text.input.internal.b) obj;
                if (z && (b0VarI = bVar.i()) != null) {
                    ((kotlinx.coroutines.flow.j0) b0VarI).a(Unit.f87273a);
                }
                return Unit.f87273a;
            case 1:
                StringBuilder sb = new StringBuilder("Core_BatchHelper createAndSaveBatches() : shouldCreateBatchWithEmptyDataPoint = ");
                ((androidx.work.impl.model.e) obj).getClass();
                sb.append(z);
                return sb.toString();
            case 2:
                return "Core_ReportsHandler syncData() : triggerPoint: " + ((ReportSyncTriggerPoint) obj) + ", shouldAuthenticateRequest: " + z;
            case 3:
                return "Core_TaskHandlerImpl canAddJobToQueue() : Job with tag " + ((com.moengage.core.internal.executor.e) obj).f24085a + " can be added to queue? " + z;
            case 4:
                return "PushBase_9.5.0_PermissionHandler updatePermissionStateIfRequired():shouldTriggerSync: " + z + ", source: " + ((String) obj);
            default:
                return "PushBase_9.5.0_PermissionHandler updatePermissionStateIfRequired(): currentState: " + z + ", deviceAttribute: " + ((androidx.compose.foundation.text.input.internal.n) obj);
        }
    }

    public /* synthetic */ c0(Object obj, Object obj2, boolean z, int i2) {
        this.f4577a = i2;
        this.f4578c = obj2;
        this.b = z;
    }

    public /* synthetic */ c0(boolean z, Object obj, int i2) {
        this.f4577a = i2;
        this.b = z;
        this.f4578c = obj;
    }
}
