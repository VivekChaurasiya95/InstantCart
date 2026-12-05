package in.swiggy.android.dodigitalmenu.viewmodel;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DmContextTriggerViewModel$asDataModel$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        i iVar = (i) this.receiver;
        iVar.getClass();
        String str = iVar.f46424m;
        try {
            AnalyticsData analyticsData = iVar.f46423l;
            if (analyticsData == null) {
                analyticsData = iVar.f46422k;
            }
            if (analyticsData != null) {
                in.swiggy.android.analytics.interfaces.a aVar = iVar.f46416e;
                String screenName = analyticsData.getScreenName();
                if (screenName.length() == 0) {
                    screenName = iVar.f46417f;
                }
                iVar.f46416e.d(aVar.s(screenName, analyticsData.getClickObjectName(), analyticsData.getValue(), 1, iVar.S3(analyticsData.getContext()), analyticsData.getExtraData()));
            }
        } catch (Exception unused) {
        }
        if (str != null && str.length() != 0) {
            in.swiggy.android.mndutils.interfaces.p.d(iVar.f46420i, str, null, 6);
        }
        return Unit.f87273a;
    }
}
