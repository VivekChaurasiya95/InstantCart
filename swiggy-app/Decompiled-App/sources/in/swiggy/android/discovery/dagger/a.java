package in.swiggy.android.discovery.dagger;

import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.widget.stackedDiscovery.viewmodels.l;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41782a;
    public final /* synthetic */ WeakReference b;

    public /* synthetic */ a(WeakReference weakReference, int i2) {
        this.f41782a = i2;
        this.b = weakReference;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        y yVar;
        y yVar2;
        ObservableField observableField;
        ThemeCategories themeCategories;
        int i2 = this.f41782a;
        WeakReference weakReference = this.b;
        switch (i2) {
            case 0:
                FoodDiscoveryFragment foodDiscoveryFragment = (FoodDiscoveryFragment) weakReference.get();
                if (foodDiscoveryFragment == null || (yVar = (y) foodDiscoveryFragment.u1()) == null) {
                    return null;
                }
                return yVar.i5();
            case 1:
                FoodDiscoveryFragment foodDiscoveryFragment2 = (FoodDiscoveryFragment) weakReference.get();
                return (foodDiscoveryFragment2 == null || (yVar2 = (y) foodDiscoveryFragment2.u1()) == null || (observableField = yVar2.V5) == null || (themeCategories = (ThemeCategories) observableField.b) == null) ? ThemeCategories.THEME_DEFAULT : themeCategories;
            default:
                l lVar = (l) weakReference.get();
                if (lVar != null) {
                    lVar.k1();
                }
                return Unit.f87273a;
        }
    }
}
