package in.swiggy.android.dash.tracking;

import androidx.fragment.app.FragmentActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41271a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i2) {
        this.f41271a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f41271a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((TrackingFragment) obj).y1().s();
                break;
            case 1:
                ((TrackingFragment) obj).y1().p0.invoke();
                break;
            case 2:
                FragmentActivity activity = ((TrackingFragment) obj).getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                break;
            default:
                ((c) obj).invoke();
                break;
        }
        return Unit.f87273a;
    }
}
