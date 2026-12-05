package in.swiggy.android.blpathways.viewmodel;

import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BlPathwaysItemViewModel$buildDataModel$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        c cVar = (c) this.receiver;
        in.swiggy.android.cappingsdk.b bVar = cVar.f30750k;
        CappingMode cappingMode = CappingMode.VIEW;
        in.swiggy.android.tejas.feature.blpathways.model.c cVar2 = cVar.f30751l;
        bVar.c(cappingMode, new in.swiggy.android.cappingsdk.a(cVar2.a(), cVar2.d(), cVar2.e(), false));
        return Unit.f87273a;
    }
}
