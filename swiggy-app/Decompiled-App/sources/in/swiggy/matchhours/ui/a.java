package in.swiggy.matchhours.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85159a;
    public final /* synthetic */ MatchHourFloatyView b;

    public /* synthetic */ a(MatchHourFloatyView matchHourFloatyView, int i2) {
        this.f85159a = i2;
        this.b = matchHourFloatyView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f85159a;
        MatchHourFloatyView matchHourFloatyView = this.b;
        switch (i2) {
            case 0:
                in.swiggy.matchhours.ui.interaction.a aVar = matchHourFloatyView.f85150c;
                if (aVar != null) {
                    ((in.swiggy.matchhours.viewmodel.b) aVar).j();
                }
                return Unit.f87273a;
            default:
                int i3 = MatchHourFloatyView.f85148l;
                return new c(matchHourFloatyView, 0);
        }
    }
}
