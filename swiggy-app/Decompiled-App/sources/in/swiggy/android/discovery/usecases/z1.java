package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.MutableLiveData;
import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import in.swiggy.matchhours.ui.MatchHourFloatyView;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.commonapp.search.compose.result.g0 f43049a;

    public static void a(in.swiggy.android.discovery.contextualtrigger.triggers.l lVar, MatchHourFloatyView matchHourFloatyView, Set set, Function2 function2) {
        set.getClass();
        MutableLiveData mutableLiveData = lVar.f41757d;
        MutableLiveData mutableLiveData2 = lVar.f41756c;
        T value = mutableLiveData.getValue();
        Boolean bool = Boolean.TRUE;
        boolean zE = Intrinsics.e(value, bool);
        boolean z = matchHourFloatyView != null && matchHourFloatyView.getVisibility() == 0 && Intrinsics.e(matchHourFloatyView != null ? matchHourFloatyView.getFloatyType() : null, IplFloatyWidget.FloatyType.FLOATY_TYPE_TIMED_FREE_CASH.INSTANCE);
        Set set2 = (Set) mutableLiveData2.getValue();
        boolean z2 = (set2 != null ? set2.size() : 0) > set.size();
        if (!zE || !z || !z2) {
            if (!zE) {
                set = new HashSet();
            }
            function2.invoke(Boolean.FALSE, set);
        } else {
            Object hashSet = (Set) mutableLiveData2.getValue();
            if (hashSet == null) {
                hashSet = new HashSet();
            }
            function2.invoke(bool, hashSet);
        }
    }

    public static void b(MatchHourFloatyView matchHourFloatyView, Set set, in.swiggy.android.discovery.fragment.b bVar) {
        MutableLiveData mutableLiveData = in.swiggy.android.discovery.contextualtrigger.triggers.m.f41758a;
        set.getClass();
        MutableLiveData mutableLiveData2 = in.swiggy.android.discovery.contextualtrigger.triggers.m.b;
        Set set2 = (Set) mutableLiveData2.getValue();
        boolean z = (set2 == null || set2.isEmpty()) ? false : true;
        boolean z2 = matchHourFloatyView != null && matchHourFloatyView.getVisibility() == 0 && Intrinsics.e(matchHourFloatyView != null ? matchHourFloatyView.getFloatyType() : null, IplFloatyWidget.FloatyType.FLOATY_TYPE_TIMED_FREE_CASH.INSTANCE);
        Set set3 = (Set) mutableLiveData2.getValue();
        boolean z3 = (set3 != null ? set3.size() : 0) > set.size();
        if (!z || !z2 || !z3) {
            if (!z) {
                set = new HashSet();
            }
            bVar.invoke(Boolean.FALSE, set);
        } else {
            Object hashSet = (Set) mutableLiveData2.getValue();
            if (hashSet == null) {
                hashSet = new HashSet();
            }
            bVar.invoke(Boolean.TRUE, hashSet);
        }
    }

    public final void c(ObservableBoolean observableBoolean, Function0 function0, Function0 function1, Function0 function2) {
        observableBoolean.getClass();
        androidx.databinding.m mVar = this.f43049a;
        if (mVar != null) {
            observableBoolean.y3(mVar);
        }
        in.swiggy.android.commonapp.search.compose.result.g0 g0Var = new in.swiggy.android.commonapp.search.compose.result.g0(this, observableBoolean, function0, function1, function2);
        this.f43049a = g0Var;
        observableBoolean.z(g0Var);
    }
}
