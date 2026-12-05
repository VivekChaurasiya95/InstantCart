package in.swiggy.android.pageconfigs;

import android.os.Handler;
import androidx.compose.foundation.lazy.layout.r1;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.componentkit.vegmode.VegModeToggleState;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61585a;
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar, int i2) {
        this.f61585a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f61585a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                VegModeToggleState vegModeToggleState = (VegModeToggleState) obj;
                vegModeToggleState.getClass();
                dVar.c(vegModeToggleState);
                break;
            case 1:
                Handler handler = dVar.q;
                if (((Boolean) obj).booleanValue()) {
                    AnalyticsData analyticsDataA = dVar.a();
                    r1 r1Var = dVar.f61590e;
                    if (r1Var != null) {
                        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) r1Var.f4069c;
                        String screenName = analyticsDataA.getScreenName();
                        String impressionObjectName = analyticsDataA.getImpressionObjectName();
                        if (impressionObjectName == null) {
                            impressionObjectName = "-";
                        }
                        String value = analyticsDataA.getValue();
                        if (value == null) {
                            value = "-";
                        }
                        Integer position = analyticsDataA.getPosition();
                        int iIntValue = position != null ? position.intValue() : 9999;
                        String context = analyticsDataA.getContext();
                        if (context == null) {
                            context = "-";
                        }
                        Map<String, String> extraData = analyticsDataA.getExtraData();
                        if (extraData == null) {
                            extraData = p0.c();
                        }
                        ((in.swiggy.android.analytics.interfaces.a) r1Var.f4069c).a(aVar.s(screenName, impressionObjectName, value, iIntValue, context, extraData));
                    }
                    if (dVar.f61587a) {
                        handler.postDelayed(new in.swiggy.android.imOverlay.ui.b(dVar, 19), 500L);
                    }
                } else {
                    handler.removeCallbacksAndMessages(null);
                }
                break;
            default:
                VegModeToggleState vegModeToggleState2 = (VegModeToggleState) obj;
                vegModeToggleState2.getClass();
                dVar.c(vegModeToggleState2);
                break;
        }
        return Unit.f87273a;
    }
}
