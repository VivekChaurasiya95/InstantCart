package in.swiggy.android.dash.timeline;

import in.swiggy.android.dash.view.GenericTooltipLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40960a;
    public final /* synthetic */ GenericTooltipLayout b;

    public /* synthetic */ e(GenericTooltipLayout genericTooltipLayout, int i2) {
        this.f40960a = i2;
        this.b = genericTooltipLayout;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f40960a) {
            case 0:
                this.b.setVisibility(8);
                break;
            default:
                this.b.setVisibility(8);
                break;
        }
        return Unit.f87273a;
    }
}
