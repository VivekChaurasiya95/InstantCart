package in.swiggy.android.feature.fraudDetection;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swiggy.tns.duplix.v1.CloningSignals;
import com.swiggy.tns.duplix.v1.WhitelistClonedUserRequest;
import in.swiggy.android.composer.feature.appBlocking.data.ClonedAppScreenState;
import in.swiggy.android.repositories.saveablecontexts.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.appBlocking.d f48845a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f48846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData f48847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData f48848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f48849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CloningSignals f48850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u1 f48851h;

    public e(in.swiggy.android.tejas.feature.appBlocking.d dVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.analytics.interfaces.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
        this.f48845a = dVar;
        this.b = aVar;
        this.f48846c = aVar2;
        MutableLiveData mutableLiveData = new MutableLiveData(ClonedAppScreenState.SCREEN_LANDING);
        this.f48847d = mutableLiveData;
        this.f48848e = mutableLiveData;
        this.f48849f = "";
    }

    public final void J3(int i2, Double d2, Double d3) {
        ClonedAppScreenState clonedAppScreenState;
        if (i2 != 11) {
            clonedAppScreenState = i2 != 12 ? ClonedAppScreenState.SCREEN_LANDING : ClonedAppScreenState.SCREEN_RESPONSE_REJECTED;
        } else {
            clonedAppScreenState = ClonedAppScreenState.SCREEN_RESPONSE_SUBMITTED;
        }
        this.f48847d.setValue(clonedAppScreenState);
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double dDoubleValue2 = d2 != null ? d2.doubleValue() : 0.0d;
        if (d3 != null) {
            dDoubleValue = d3.doubleValue();
        }
        String strT = x.t("AnalyticsData(state=" + i2 + ", latitude=" + dDoubleValue2 + ", longitude=" + dDoubleValue + ")", " ", "", false);
        in.swiggy.android.analytics.interfaces.a aVar = this.f48846c;
        aVar.a(aVar.f(9999, "cloned_app_screen", "cloned_app", strT, "-"));
    }

    public final void K3(CloningSignals cloningSignals, String str) {
        String string;
        String string2;
        u1 u1Var;
        cloningSignals.getClass();
        str.getClass();
        if (Intrinsics.e(this.f48849f, str) && cloningSignals.equals(this.f48850g) && (u1Var = this.f48851h) != null && u1Var.a()) {
            return;
        }
        this.f48849f = str;
        this.f48850g = cloningSignals;
        f fVar = (f) this.b;
        String strK = fVar.K();
        String str2 = (strK == null || (string2 = StringsKt.u0(strK).toString()) == null) ? "" : string2;
        String strU = fVar.u();
        this.f48851h = i.o(new q(this.f48845a.b(new WhitelistClonedUserRequest(cloningSignals, str2, (strU == null || (string = StringsKt.u0(strU).toString()) == null) ? "" : string, str, null, null, 48, null)), new ClonedAppViewModel$submitRequest$1(this, null), 3), ViewModelKt.getViewModelScope(this));
    }
}
