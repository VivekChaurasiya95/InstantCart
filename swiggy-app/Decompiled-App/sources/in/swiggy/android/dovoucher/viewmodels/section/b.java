package in.swiggy.android.dovoucher.viewmodels.section;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridSkuCollectionsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dagger.b f47560a;
    public dagger.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f47561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f47563e;

    public b(GridSkuCollectionsSection gridSkuCollectionsSection, GridLayout gridLayout, BusinessLine businessLine, String str, e eVar) {
        gridSkuCollectionsSection.getClass();
        gridLayout.getClass();
        businessLine.getClass();
        str.getClass();
        this.f47561c = new ArrayList();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.f47562d;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.f47563e;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.f47561c;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return 0;
    }
}
