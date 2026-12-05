package in.swiggy.android.widget.grid.rxcards;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import in.swiggy.swiggy.mxn_kit.common.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.widget.commons.grid.a {
    public d A;
    public final List B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.grid.model.restaurants.a f72914a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GridLayout f72915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f72916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f72917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f72918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f72919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f72920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f72921i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f72922j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f72923k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f72924l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f72925m;
    public LayoutAlignment n;
    public in.swiggy.android.commons.utils.contextservice.c o;
    public k p;
    public in.swiggy.android.analytics.interfaces.a q;
    public in.swiggy.android.repositories.interfaces.b r;
    public SharedPreferences s;
    public in.swiggy.android.discovery.pageskeleton.datamanager.b t;
    public j u;
    public i v;
    public IFeatureFlags w;
    public Map x;
    public dagger.b y;
    public final ArrayList z;

    public a(in.swiggy.android.tejas.feature.home.grid.model.restaurants.a aVar, String str, GridLayout gridLayout, int i2, int i3, c cVar, String str2, String str3, String str4, String str5) {
        aVar.getClass();
        str.getClass();
        gridLayout.getClass();
        str2.getClass();
        str5.getClass();
        this.f72914a = aVar;
        this.b = str;
        this.f72915c = gridLayout;
        this.f72916d = i2;
        this.f72917e = i3;
        this.f72918f = cVar;
        this.f72919g = str2;
        this.f72920h = str3;
        this.f72921i = str4;
        this.f72922j = str5;
        this.z = new ArrayList();
        this.B = aVar.getInfo();
    }

    public final d a() {
        d dVar = this.A;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("dimensionHelper");
        throw null;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.f72923k;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.f72924l;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.z;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final GridLayoutOrientation m() {
        return this.f72917e == 1 ? GridLayoutOrientation.LINEAR : GridLayoutOrientation.DEFAULT;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.f72925m;
    }
}
