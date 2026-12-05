package in.swiggy.android.feature.scenes.viewmodel;

import in.swiggy.android.mvvm.recyclerview.adapter.d;
import in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n;
import in.swiggy.android.mxn.feature.dynamicwidget.e;
import in.swiggy.android.mxn.grid.viewmodels.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.item.meals.c;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50047a;

    public /* synthetic */ a(int i2) {
        this.f50047a = i2;
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.d
    public final void a(int i2, Object obj) {
        switch (this.f50047a) {
            case 0:
                in.swiggy.android.widget.commons.d dVar = (in.swiggy.android.widget.commons.d) obj;
                if (dVar instanceof n) {
                    ((n) dVar).d1();
                }
                break;
            case 1:
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
                if (aVar instanceof c) {
                    ((c) aVar).F0();
                } else if (aVar instanceof e) {
                    ((e) aVar).R0();
                }
                break;
            case 2:
                in.swiggy.android.widget.commons.d dVar2 = (in.swiggy.android.widget.commons.d) obj;
                if (dVar2 instanceof e) {
                    ((e) dVar2).R0();
                } else if (dVar2 instanceof k) {
                    ((k) dVar2).M0();
                }
                break;
            case 3:
                in.swiggy.android.widget.commons.d dVar3 = (in.swiggy.android.widget.commons.d) obj;
                if (dVar3 instanceof in.swiggy.android.mxn.feature.home.offer.d) {
                    ((in.swiggy.android.mxn.feature.home.offer.d) dVar3).M0(new AnalyticsData("menu", null, null, null, null, null, null, null, 254, null));
                }
                break;
            case 4:
                in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) obj;
                if (aVar2 instanceof e) {
                    ((e) aVar2).R0();
                }
                break;
            default:
                in.swiggy.android.widget.multisizemxn.view.b bVar = (in.swiggy.android.widget.multisizemxn.view.b) obj;
                if (bVar instanceof in.swiggy.android.listingkit.interfaces.d) {
                    ((in.swiggy.android.listingkit.interfaces.d) bVar).onClick();
                }
                break;
        }
    }
}
