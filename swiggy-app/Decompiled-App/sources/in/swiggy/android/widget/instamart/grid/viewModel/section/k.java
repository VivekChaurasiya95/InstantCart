package in.swiggy.android.widget.instamart.grid.viewModel.section;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.widget.instamart.item.grid.viewModel.a2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.im.prebook.b f73704a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f73705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f73706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.imCart.listeners.k f73707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f73708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.dependencies.a f73709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f73710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f73711i;

    public k(in.swiggy.android.tejas.im.prebook.b bVar, GridLayout gridLayout, String str, in.swiggy.android.mvvm.h hVar, int i2, int i3, in.swiggy.android.imCart.listeners.k kVar, Function0 function0, in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar) {
        bVar.getClass();
        gridLayout.getClass();
        str.getClass();
        aVar.getClass();
        this.f73704a = bVar;
        this.b = str;
        this.f73705c = i2;
        this.f73706d = i3;
        this.f73707e = kVar;
        this.f73708f = function0;
        this.f73709g = aVar;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.f73710h;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.f73711i;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        in.swiggy.android.tejas.im.prebook.b bVar = this.f73704a;
        List items = bVar.getItems();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : items) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj;
            in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.f73709g.b;
            arrayList.add(new a2(i2, iMProductWithAnalytics, this.f73705c, this.f73706d, bVar.a(), iMProductWithAnalytics.getAnalyticsData(), aVar.r, this.f73708f, this.b, aVar.f74130h, aVar.f74129g, aVar.f74128f, aVar.p, this.f73707e));
            i2 = i3;
        }
        return arrayList;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return 0;
    }
}
