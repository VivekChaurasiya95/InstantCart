package in.swiggy.android.discovery.permissions.pushnotification;

import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PNPermissionHelper$launchPNPermissionDialog$1$1 extends FunctionReferenceImpl implements Function2<CappingMode, in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a, Unit> {
    public PNPermissionHelper$launchPNPermissionDialog$1$1(c cVar) {
        super(2, cVar, c.class, "trackFrequencyCapping", "trackFrequencyCapping(Lin/swiggy/android/tejas/commons/feature/home/model/CappingMode;Lin/swiggy/android/tejas/feature/home/model/pageconfig/multictapopup/MultiCTAPopUpWidget;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String entityId;
        String entityType;
        CappingMode cappingMode = (CappingMode) obj;
        in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a aVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a) obj2;
        cappingMode.getClass();
        aVar.getClass();
        c cVar = (c) this.receiver;
        cVar.getClass();
        FrequencyCappingInfo frequencyCappingInfoD = aVar.d();
        if ((frequencyCappingInfoD != null ? frequencyCappingInfoD.getEntityId() : null) != null) {
            in.swiggy.android.cappingsdk.b bVar = cVar.f42291e;
            if (bVar == null) {
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            }
            FrequencyCappingInfo frequencyCappingInfoD2 = aVar.d();
            String str = "";
            if (frequencyCappingInfoD2 == null || (entityId = frequencyCappingInfoD2.getEntityId()) == null) {
                entityId = "";
            }
            FrequencyCappingInfo frequencyCappingInfoD3 = aVar.d();
            if (frequencyCappingInfoD3 != null && (entityType = frequencyCappingInfoD3.getEntityType()) != null) {
                str = entityType;
            }
            FrequencyCappingInfo frequencyCappingInfoD4 = aVar.d();
            bVar.c(cappingMode, new in.swiggy.android.cappingsdk.a(entityId, str, frequencyCappingInfoD4 != null ? frequencyCappingInfoD4.getFrequencyCapping() : null, true));
        }
        return Unit.f87273a;
    }
}
