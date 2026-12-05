package in.swiggy.android.mxn.grid.viewmodels.remotelottie;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.w;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends in.swiggy.swiggy.mxn_kit.common.a implements in.swiggy.android.widget.commons.grid.a {
    public dagger.b A;
    public in.swiggy.android.mxn.utils.h B;
    public w C;
    public int D;
    public int E;
    public IFeatureFlags F;
    public final ArrayList G;
    public final in.swiggy.swiggy.mxn_kit.common.d H;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a f59697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final GridLayout f59698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f59699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f59700h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mvvm.e f59701i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f59702j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f59703k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f59704l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f59705m;
    public final String n;
    public final BusinessLine o;
    public final Map p;
    public final Function0 q;
    public final in.swiggy.address.formV2.ui.buildingPhoto.e r;
    public final AnalyticsData s;
    public final ThemeInfo t;
    public in.swiggy.android.analytics.interfaces.a u;
    public k v;
    public in.swiggy.android.analytics.newrelic.b w;
    public SharedPreferences x;
    public in.swiggy.android.repositories.interfaces.b y;
    public dagger.b z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar, GridLayout gridLayout, in.swiggy.android.mxn.grid.basevm.c cVar, String str, String str2, in.swiggy.android.mvvm.e eVar, String str3, int i2, int i3, in.swiggy.android.commons.utils.contextservice.c cVar2, String str4, int i4, BusinessLine businessLine, Map map, Function0 function0, in.swiggy.address.formV2.ui.buildingPhoto.e eVar2, AnalyticsData analyticsData, ThemeInfo themeInfo) {
        super(gridLayout, i2, i3, cVar2);
        gridLayout.getClass();
        str.getClass();
        str2.getClass();
        eVar.getClass();
        cVar2.getClass();
        businessLine.getClass();
        this.f59697e = aVar;
        this.f59698f = gridLayout;
        this.f59699g = str;
        this.f59700h = str2;
        this.f59701i = eVar;
        this.f59702j = str3;
        this.f59703k = i2;
        this.f59704l = i3;
        this.f59705m = cVar2;
        this.n = str4;
        this.o = businessLine;
        this.p = map;
        this.q = function0;
        this.r = eVar2;
        this.s = analyticsData;
        this.t = themeInfo;
        this.G = new ArrayList();
        this.H = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, aVar.getItemStyle().getWidth(), aVar.getItemStyle().getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.H.e();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.H.d();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.G;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.f59698f.getRows() * this.H.d();
    }
}
