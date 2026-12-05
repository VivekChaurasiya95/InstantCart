package in.swiggy.android.feature.bottombar;

import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mndutils.interfaces.v;
import in.swiggy.android.mvvm.home.services.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47764a;
    public final /* synthetic */ f b;

    public /* synthetic */ b(f fVar, int i2) {
        this.f47764a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f47764a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                LifecycleOwner lifecycleOwnerV = ((o) ((t) fVar.f47772d.get())).v();
                v vVar = lifecycleOwnerV instanceof v ? (v) lifecycleOwnerV : null;
                if (vVar != null) {
                    vVar.n0(null);
                }
                break;
            default:
                LifecycleOwner lifecycleOwnerV2 = ((o) ((t) fVar.f47772d.get())).v();
                v vVar2 = lifecycleOwnerV2 instanceof v ? (v) lifecycleOwnerV2 : null;
                if (vVar2 != null) {
                    vVar2.n0(null);
                }
                break;
        }
        return Unit.f87273a;
    }
}
