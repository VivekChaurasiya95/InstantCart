package in.swiggy.android.dish.pdp.viewmodels;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuComboPdpFragmentViewModel$initAipRxRowAndFooter$viewModel$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        a aVar = (a) this.receiver;
        AnalyticsData analyticsData = aVar.s;
        if (analyticsData != null) {
            in.swiggy.android.analytics.interfaces.a aVar2 = aVar.o;
            if (aVar2 == null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            if (aVar2 == null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            String screenName = analyticsData.getScreenName();
            String value = analyticsData.getValue();
            if (value == null) {
                value = "";
            }
            Integer position = analyticsData.getPosition();
            int iIntValue = position != null ? position.intValue() : 9999;
            String context = analyticsData.getContext();
            if (context == null) {
                context = "";
            }
            Map<String, String> extraData = analyticsData.getExtraData();
            if (extraData == null) {
                extraData = p0.c();
            }
            aVar2.d(aVar2.s(screenName, str, value, iIntValue, context, extraData));
        }
        return Unit.f87273a;
    }
}
