package in.swiggy.matchhours.ui;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements in.swiggy.matchhours.ui.animation.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85220a;
    public final /* synthetic */ MatchHourFloatyView b;

    public /* synthetic */ c(MatchHourFloatyView matchHourFloatyView, int i2) {
        this.f85220a = i2;
        this.b = matchHourFloatyView;
    }

    @Override // in.swiggy.matchhours.ui.animation.d
    public final void onComplete() {
        int i2 = this.f85220a;
        MatchHourFloatyView matchHourFloatyView = this.b;
        switch (i2) {
            case 0:
                if (matchHourFloatyView.f85151d instanceof in.swiggy.matchhours_kit.state.e) {
                    matchHourFloatyView.t(new c(matchHourFloatyView, 1));
                }
                break;
            default:
                in.swiggy.matchhours.ui.interaction.a aVar = matchHourFloatyView.f85150c;
                if (aVar != null) {
                    ((in.swiggy.matchhours.viewmodel.b) aVar).l();
                }
                break;
        }
    }
}
