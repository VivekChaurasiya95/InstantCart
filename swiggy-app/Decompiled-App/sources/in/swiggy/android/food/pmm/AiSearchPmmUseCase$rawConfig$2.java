package in.swiggy.android.food.pmm;

import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AiSearchPmmUseCase$rawConfig$2 extends FunctionReferenceImpl implements Function0<k> {
    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final k invoke() {
        l lVar = (l) this.receiver;
        lVar.getClass();
        try {
            k kVar = (k) kotlin.jvm.internal.m.t().a((String) lVar.f51060h.getF87262a(), k.class);
            return kVar == null ? new k(0) : kVar;
        } catch (Exception e2) {
            w.l("AiSearchPmmUseCase", e2);
            k kVar2 = (k) kotlin.jvm.internal.m.t().a("{\"frequencyCap\":2,\"perDayFrequencyCap\":1,\"autoDismissDurationMs\":6000,\"flipIntervalMs\":1200,\"title\":\"Search made\\nsmarter for your cravings\",\"ctaText\":\"Search with AI\",\"queries\":[\"I want something sweet\",\"Pizza under ₹400\",\"Healthy food options\"]}", k.class);
            return kVar2 == null ? new k(0) : kVar2;
        }
    }
}
