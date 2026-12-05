package in.swiggy.android.feature.search;

import android.app.Activity;
import androidx.databinding.ObservableInt;
import in.swiggy.android.searchutils.SRPSourceScreen;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50181a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b0(Object obj, int i2) {
        this.f50181a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws CloneNotSupportedException {
        ObservableInt observableInt;
        ObservableInt observableInt2;
        int i2 = this.f50181a;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                ((e0) obj3).k0(str, str2, SRPSourceScreen.ENTER);
                return Unit.f87273a;
            case 1:
                String str3 = (String) obj;
                Boolean bool = (Boolean) obj2;
                bool.getClass();
                in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) ((e0) obj3).f50234a;
                lVar.getClass();
                str3.getClass();
                in.swiggy.android.commonapp.navigator.j jVarJ = lVar.J();
                if (jVarJ != null) {
                    in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) lVar.f12629a;
                    mVar.getClass();
                    in.swiggy.android.menupage.d dVar = jVarJ.f31367f;
                    if (dVar == null) {
                        Intrinsics.l("menuLaunchService");
                        throw null;
                    }
                    Activity activity = mVar.getActivity();
                    activity.getClass();
                    in.swiggy.android.menupage.d.e(dVar, activity, str3, bool, "explore", null, null, null, null, 0L, null, null, 3584);
                }
                return Unit.f87273a;
            default:
                v vVar = (v) obj3;
                int iIntValue = ((Integer) obj).intValue();
                ((Integer) obj2).getClass();
                m mVar2 = vVar.i3;
                if (mVar2 != null && (observableInt2 = mVar2.p) != null) {
                    observableInt2.f(350);
                }
                m mVar3 = vVar.i3;
                if (mVar3 != null && (observableInt = mVar3.p) != null) {
                    observableInt.b();
                }
                ObservableInt observableInt3 = vVar.L2;
                observableInt3.f(iIntValue);
                observableInt3.b();
                return Unit.f87273a;
        }
    }
}
