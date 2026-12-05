package in.swiggy.android.mxn.feature.instamart;

import com.facebook.appevents.internal.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59089a;
    public final /* synthetic */ TooltipHighlightFragment b;

    public /* synthetic */ b(TooltipHighlightFragment tooltipHighlightFragment, int i2) {
        this.f59089a = i2;
        this.b = tooltipHighlightFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f59089a;
        TooltipHighlightFragment tooltipHighlightFragment = this.b;
        Boolean bool = (Boolean) obj;
        switch (i2) {
            case 0:
                String str = TooltipHighlightFragment.C0;
                if (bool.booleanValue()) {
                    tooltipHighlightFragment.dismissAllowingStateLoss();
                }
                break;
            case 1:
                String str2 = TooltipHighlightFragment.C0;
                if (bool.booleanValue()) {
                    tooltipHighlightFragment.dismissAllowingStateLoss();
                }
                break;
            default:
                boolean zBooleanValue = bool.booleanValue();
                String str3 = TooltipHighlightFragment.C0;
                if (zBooleanValue) {
                    e.E(tooltipHighlightFragment.getF30397e(), tooltipHighlightFragment.getView());
                }
                break;
        }
        return Unit.f87273a;
    }
}
