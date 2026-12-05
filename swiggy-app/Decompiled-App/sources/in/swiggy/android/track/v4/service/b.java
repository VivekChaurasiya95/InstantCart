package in.swiggy.android.track.v4.service;

import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67136a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f67136a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f67136a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.track.viewmodels.b) ((d) obj).f67141a.D0()).W3();
                return Unit.f87273a;
            case 1:
                return Boolean.valueOf(com.facebook.appevents.iap.t.H(((l) obj).f67269e));
            default:
                FragmentActivity activity = ((LocationChangeFragment) obj).getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                return Unit.f87273a;
        }
    }
}
