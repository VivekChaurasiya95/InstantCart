package in.swiggy.android.mxn.feature.home.fliptext;

import in.swiggy.android.commonsui.utils.p;
import in.swiggy.android.commonsui.utils.w;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridLayout f58965a;
    public final in.swiggy.android.mxn.grid.basevm.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f58966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f58967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f58968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f58969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f58970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f58971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commonsui.view.fonts.d f58972i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f58973j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public w f58974k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p f58975l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f58976m;
    public final ArrayList n;
    public final in.swiggy.swiggy.mxn_kit.common.d o;

    public d(in.swiggy.android.tejas.feature.home.grid.model.fliptext.c cVar, GridLayout gridLayout, in.swiggy.android.mxn.grid.basevm.c cVar2, String str, String str2, e eVar, String str3, int i2) {
        gridLayout.getClass();
        str.getClass();
        str2.getClass();
        eVar.getClass();
        this.f58965a = gridLayout;
        this.b = cVar2;
        this.f58966c = str;
        this.f58967d = str2;
        this.f58968e = str3;
        this.f58969f = i2;
        this.n = new ArrayList();
        this.o = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, cVar.getItemStyle().getWidth(), cVar.getItemStyle().getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.o.e();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.o.d();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.n;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.f58965a.getRows() * this.o.d();
    }
}
