package in.swiggy.android.dash.tracking;

import androidx.fragment.app.FragmentActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41292a;
    public final /* synthetic */ n b;

    public /* synthetic */ k(n nVar, int i2) {
        this.f41292a = i2;
        this.b = nVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f41292a;
        n nVar = this.b;
        switch (i2) {
            case 0:
                nVar.r();
                in.swiggy.android.analytics.interfaces.a aVar = nVar.E0;
                aVar.d(aVar.t("track", "view-details", nVar.n, 9999));
                break;
            case 1:
                nVar.F0 = false;
                break;
            case 2:
                FragmentActivity activity = nVar.H.f41206a.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                break;
            case 3:
                nVar.s();
                break;
            case 4:
                FragmentActivity activity2 = nVar.K.f41340a.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
                break;
            case 5:
                nVar.r();
                break;
            default:
                nVar.T.f(8);
                break;
        }
        return Unit.f87273a;
    }
}
