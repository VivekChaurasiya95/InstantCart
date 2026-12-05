package in.swiggy.android.widget.grid.meals;

import in.swiggy.android.apputils.d0;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.widget.item.meals.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends in.swiggy.swiggy.mxn_kit.common.a implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GridMealsSection f72383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.gridsectionfactory.models.a f72384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f72385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d0 f72386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f72387i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.b f72388j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.cartkit.interfaces.a f72389k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f72390l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f72391m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(GridMealsSection gridMealsSection, in.swiggy.android.gridsectionfactory.models.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar) {
        super(aVar.b, aVar.f51710c, aVar.f51711d, cVar);
        cVar.getClass();
        this.f72383e = gridMealsSection;
        this.f72384f = aVar;
        this.f72385g = cVar;
        this.f72390l = new ArrayList();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.f72391m;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.n;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.f72390l;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        int i2 = this.n;
        int i3 = this.f72384f.f51710c;
        if (i3 < 1) {
            i3 = 1;
        }
        return i2 * i3;
    }
}
