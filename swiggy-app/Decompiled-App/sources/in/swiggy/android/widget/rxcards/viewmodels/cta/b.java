package in.swiggy.android.widget.rxcards.viewmodels.cta;

import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.feature.listing.rig.model.ExploreEntity;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public class b extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ExploreEntity f77953k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f77954l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f77955m;
    public final Integer n;
    public final String o;
    public final String p;
    public final j q;
    public final k r;
    public final in.swiggy.android.commons.utils.contextservice.c s;
    public Map t;
    public final Lazy u;
    public final Lazy v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ExploreEntity exploreEntity, Function0 function0, Integer num, Integer num2, in.swiggy.android.analytics.interfaces.a aVar, String str, String str2, String str3, String str4, String str5, String str6, int i2, String str7, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2) {
        super(aVar, str, str2, str3, str4, str5, str6, i2);
        aVar.getClass();
        str7.getClass();
        aVar2.getClass();
        this.f77953k = exploreEntity;
        this.f77954l = function0;
        this.f77955m = num;
        this.n = num2;
        this.o = str7;
        String str8 = (String) CollectionsKt.firstOrNull(exploreEntity.getImageIds());
        this.p = str8 == null ? "" : str8;
        this.q = aVar2.f72928c;
        this.r = aVar2.f72927a;
        this.s = aVar2.b;
        final int i3 = 0;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.cta.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        j jVar = bVar.q;
                        k kVar = bVar.r;
                        return j.b(jVar, false, Integer.valueOf((int) kVar.s(g.dimen_76dp)), Integer.valueOf((int) kVar.s(g.dimen_86dp)), true, true, 481);
                    default:
                        return new ObservableField(in.swiggy.android.commons.utils.contextservice.c.k(bVar.s, bVar.p, false));
                }
            }
        });
        final int i4 = 1;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.cta.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                b bVar = this.b;
                switch (i5) {
                    case 0:
                        j jVar = bVar.q;
                        k kVar = bVar.r;
                        return j.b(jVar, false, Integer.valueOf((int) kVar.s(g.dimen_76dp)), Integer.valueOf((int) kVar.s(g.dimen_86dp)), true, true, 481);
                    default:
                        return new ObservableField(in.swiggy.android.commons.utils.contextservice.c.k(bVar.s, bVar.p, false));
                }
            }
        });
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    public h M0() {
        return (h) this.u.getF87262a();
    }

    public final void P0() {
        this.f77954l.invoke();
        Map map = this.t;
        if (map != null) {
            this.f69570a.d(this.f69570a.s(this.o, this.f69573e, this.f69574f, this.f69576h + 1, this.f69575g, map));
        }
    }

    public final void Q0(Map map) {
        this.t = map;
        I0(map);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return null;
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.o;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return null;
    }
}
