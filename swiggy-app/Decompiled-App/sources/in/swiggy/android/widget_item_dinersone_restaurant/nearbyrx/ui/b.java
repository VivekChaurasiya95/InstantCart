package in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.ui;

import android.view.View;
import androidx.core.view.accessibility.e;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends androidx.core.view.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79331a;
    public final /* synthetic */ in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a b;

    public /* synthetic */ b(in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a aVar, int i2) {
        this.f79331a = i2;
        this.b = aVar;
    }

    @Override // androidx.core.view.b
    public final void onInitializeAccessibilityNodeInfo(View view, e eVar) {
        int i2 = this.f79331a;
        in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a aVar = this.b;
        view.getClass();
        switch (i2) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                String str = aVar.o.b;
                if (str != null) {
                    eVar.b(new androidx.core.view.accessibility.b(16, str));
                }
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                String str2 = aVar.o.b;
                if (str2 != null) {
                    eVar.b(new androidx.core.view.accessibility.b(16, str2));
                }
                break;
        }
    }
}
