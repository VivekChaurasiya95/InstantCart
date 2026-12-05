package in.swiggy.android.discovery.contextualtrigger.triggers.usecase;

import in.swiggy.android.commons.utils.l;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerState;
import in.swiggy.android.discovery.contextualtrigger.triggers.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41760a;
    public final /* synthetic */ c b;

    public /* synthetic */ b(c cVar, int i2) {
        this.f41760a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.contextualtriggerkit.models.a aVar;
        int i2 = this.f41760a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                ContextualTriggerState contextualTriggerState = (ContextualTriggerState) obj;
                contextualTriggerState.getClass();
                cVar.s = contextualTriggerState;
                f fVar = cVar.b;
                if (contextualTriggerState == ContextualTriggerState.Dismissed && (aVar = (in.swiggy.android.contextualtriggerkit.models.a) cVar.n.b) != null) {
                    String str = aVar.f39072l;
                    fVar.getClass();
                    str.getClass();
                    fVar.b.put(str, null);
                    fVar.f41738a.put(str, Boolean.TRUE);
                    in.swiggy.android.notificationkit.processors.b.s(cVar, false);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    cVar.f41769j.setValue(new l(new in.swiggy.android.contextualtriggerkit.models.b(false)));
                }
                break;
        }
        return Unit.f87273a;
    }
}
