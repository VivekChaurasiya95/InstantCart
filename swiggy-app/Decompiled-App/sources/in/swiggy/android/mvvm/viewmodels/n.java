package in.swiggy.android.mvvm.viewmodels;

import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58141a;
    public final /* synthetic */ o b;

    public /* synthetic */ n(o oVar, int i2) {
        this.f58141a = i2;
        this.b = oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f58141a;
        o oVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.commons.utils.a aVar = oVar.x;
                if (aVar != null) {
                    return ((in.swiggy.android.dependencyconfig.d) aVar).a();
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            case 1:
                return Float.valueOf(com.facebook.appevents.j.R(1.0f, ((IFeatureFlags) oVar.f58181f.get()).getValue("splash_animation_duration_multiplier")));
            case 2:
                oVar.D.f(0);
                in.swiggy.android.splashcommon.models.a aVar2 = oVar.y;
                if (aVar2 == null) {
                    Intrinsics.l("splashAppAssetReference");
                    throw null;
                }
                oVar.C.f(aVar2.f64522g.intValue());
                return Unit.f87273a;
            case 3:
                oVar.S = true;
                if (oVar.T) {
                    oVar.B.f(true);
                }
                return Unit.f87273a;
            default:
                MutableLiveData mutableLiveData = oVar.Q;
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                    if (mutableLiveData != null) {
                        mutableLiveData.setValue(bool);
                    }
                } else if (mutableLiveData != null) {
                    mutableLiveData.postValue(bool);
                }
                return Unit.f87273a;
        }
    }
}
