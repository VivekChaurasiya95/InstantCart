package in.swiggy.android.dash.timeline;

import androidx.fragment.app.FragmentActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40961a;
    public final /* synthetic */ j b;

    public /* synthetic */ f(j jVar, int i2) {
        this.f40961a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f40961a;
        j jVar = this.b;
        switch (i2) {
            case 0:
                jVar.a0 = false;
                break;
            case 1:
                FragmentActivity activity = jVar.z.f40971a.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                break;
            case 2:
                jVar.t(false);
                break;
            default:
                jVar.t(false);
                break;
        }
        return Unit.f87273a;
    }
}
