package in.swiggy.android.widget.grid.rxcards.favourite;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.widget.commons.grid.a {
    public Integer A;
    public Integer B;
    public LayoutAlignment C;
    public final WidgetType D;
    public final ArrayList E;
    public in.swiggy.swiggy.mxn_kit.common.d F;
    public final boolean G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.grid.model.favourite.b f72971a;
    public final GridLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f72973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f72974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f72975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f72976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f72977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f72978i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SharedPreferences f72979j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f72980k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j f72981l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f72982m;
    public final in.swiggy.android.repositories.interfaces.b n;
    public final String o;
    public final String p;
    public final Map q;
    public final kotlin.jvm.functions.c r;
    public in.swiggy.android.listingkit.interfaces.k s;
    public in.swiggy.android.widget.grid.rxcards.dependencies.a t;
    public dagger.b u;
    public Map v;
    public boolean w;
    public IFeatureFlags x;
    public int y;
    public int z;

    public d(in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar, GridLayout gridLayout, String str, String str2, String str3, int i2, int i3, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2, j jVar, i iVar, in.swiggy.android.repositories.interfaces.b bVar3, String str4, String str5, Map map, kotlin.jvm.functions.c cVar2) {
        bVar.getClass();
        gridLayout.getClass();
        str.getClass();
        str2.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        sharedPreferences.getClass();
        bVar2.getClass();
        jVar.getClass();
        iVar.getClass();
        bVar3.getClass();
        this.f72971a = bVar;
        this.b = gridLayout;
        this.f72972c = str;
        this.f72973d = str2;
        this.f72974e = i2;
        this.f72975f = i3;
        this.f72976g = cVar;
        this.f72977h = kVar;
        this.f72978i = aVar;
        this.f72979j = sharedPreferences;
        this.f72980k = bVar2;
        this.f72981l = jVar;
        this.f72982m = iVar;
        this.n = bVar3;
        this.o = str4;
        this.p = str5;
        this.q = map;
        this.r = cVar2;
        this.z = -1;
        this.D = bVar.getWidgetType();
        this.E = new ArrayList();
        this.G = gridLayout.getItemOrdering() == GridItemOrdering.ROW_WISE;
    }

    public final in.swiggy.swiggy.mxn_kit.common.d a() {
        in.swiggy.swiggy.mxn_kit.common.d dVar = this.F;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("dimensionHelper");
        throw null;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.E;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.y;
    }
}
