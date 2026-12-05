package in.swiggy.dls.componentkit.restaurantcard;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.restaurantcard.datamodel.j;
import in.swiggy.dls.componentkit.restaurantcard.datamodel.l;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81760a;
    public final /* synthetic */ RestaurantCardItem b;

    public /* synthetic */ b(RestaurantCardItem restaurantCardItem, int i2) {
        this.f81760a = i2;
        this.b = restaurantCardItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j jVar;
        int i2 = this.f81760a;
        RestaurantCardItem restaurantCardItem = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.grid.meals.view.di.a.C((DlsTextView) restaurantCardItem.b.n.f32421d, Haptic.Weak);
                l lVar = restaurantCardItem.f81747a;
                com.payu.crashlogger.e eVar = lVar != null ? lVar.f81788h : null;
                jVar = eVar instanceof j ? (j) eVar : null;
                if (jVar != null) {
                    jVar.b.invoke();
                }
                break;
            case 1:
                in.swiggy.android.widget.grid.meals.view.di.a.C((AppCompatImageView) restaurantCardItem.b.n.f32422e, Haptic.Weak);
                l lVar2 = restaurantCardItem.f81747a;
                com.payu.crashlogger.e eVar2 = lVar2 != null ? lVar2.f81788h : null;
                jVar = eVar2 instanceof j ? (j) eVar2 : null;
                if (jVar != null) {
                    jVar.b.invoke();
                }
                break;
            default:
                RestaurantCardItem.b(restaurantCardItem);
                break;
        }
    }
}
