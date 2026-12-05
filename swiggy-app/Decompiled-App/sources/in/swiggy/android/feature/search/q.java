package in.swiggy.android.feature.search;

import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50485a;
    public final /* synthetic */ v b;

    public /* synthetic */ q(v vVar, int i2) {
        this.f50485a = i2;
        this.b = vVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f50485a;
        v vVar = this.b;
        switch (i2) {
            case 0:
                return Integer.valueOf(vVar.c5().R2.k2.b ? in.swiggy.android.commonsui.ui.g.dimen_76dp : in.swiggy.android.commonsui.ui.g.dimen_0dp);
            case 1:
                Object obj = vVar.G4().get();
                obj.getClass();
                return in.swiggy.android.widget.list.expandable.cta.di.a.E((IFeatureFlags) obj, vVar.E4());
            case 2:
                SharedPreferences sharedPreferencesA4 = vVar.a4();
                dagger.a aVar = vVar.y1;
                if (aVar == null) {
                    Intrinsics.l("saveRestaurantService");
                    throw null;
                }
                Object obj2 = aVar.get();
                obj2.getClass();
                in.swiggy.android.widget.restaurant.commons.services.i iVar = (in.swiggy.android.widget.restaurant.commons.services.i) obj2;
                ObservableArrayList observableArrayList = vVar.P2;
                Object obj3 = vVar.w4().get();
                obj3.getClass();
                in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) obj3;
                Object obj4 = vVar.I.get();
                obj4.getClass();
                in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) obj4;
                Object obj5 = vVar.H.get();
                obj5.getClass();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj5;
                Object obj6 = vVar.J.get();
                obj6.getClass();
                return new in.swiggy.android.feature.explicitSignals.helpers.d(sharedPreferencesA4, iVar, observableArrayList, kVar, "explore", kVar2, cVar, (in.swiggy.android.analytics.interfaces.a) obj6, ViewModelKt.getViewModelScope(vVar), vVar.D, null, vVar.d4());
            case 3:
                return new ObservableField((!vVar.p5() || vVar.o5()) ? new ColorDrawable(vVar.q4(in.swiggy.android.dls.f.colorBackgroundPrimary)) : ((in.swiggy.android.mvvm.services.k) vVar.I.get()).f(in.swiggy.android.commonapp.g.bg_search_presearch_removal_app_bar));
            default:
                return new ObservableInt(vVar.q4(in.swiggy.android.dls.f.colorBackgroundPrimary));
        }
    }
}
