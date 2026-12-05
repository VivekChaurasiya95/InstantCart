package in.swiggy.android.mxn.feature.dineout.viewModels.genericsection;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.swiggy.mxn_kit.common.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.grid.a f58661a;
    public final GridLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f58662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f58663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f58664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.b f58665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f58666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f58667h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f58668i;

    public c(in.swiggy.android.tejas.feature.listing.grid.a aVar, GridLayout gridLayout, BusinessLine businessLine, String str, e eVar) {
        gridLayout.getClass();
        businessLine.getClass();
        str.getClass();
        eVar.getClass();
        this.f58661a = aVar;
        this.b = gridLayout;
        this.f58662c = businessLine;
        this.f58663d = str;
        this.f58664e = eVar;
        this.f58666g = new ArrayList();
    }

    public final void a() {
        in.swiggy.android.tejas.feature.listing.grid.a aVar = this.f58661a;
        d dVar = new d(this.b, aVar.getStyle().getWidth(), aVar.getStyle().getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
        this.f58664e.g(dVar);
        this.f58667h = dVar.e();
        this.f58668i = dVar.d();
        int i2 = 0;
        for (Object obj : aVar.a()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            f fVar = new f((in.swiggy.android.tejas.feature.search.suggestions.model.f) obj, this.f58667h, 0, i2, this.f58662c, this.f58663d);
            dagger.b bVar = this.f58665f;
            if (bVar == null) {
                Intrinsics.l("searchSuggestionsViewModelDineoutMembersInjector");
                throw null;
            }
            bVar.injectMembers(fVar);
            this.f58666g.add(fVar);
            i2 = i3;
        }
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.f58667h;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.f58668i;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.f58666g;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return 0;
    }
}
