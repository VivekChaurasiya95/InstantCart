package in.swiggy.android.widget.instamart.grid.viewModel.section;

import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import in.swiggy.android.widget.instamart.item.grid.viewModel.f0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.instamart.grid.models.a f73679a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GridLayout f73680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f73681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f73682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f73683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mvvm.h f73684g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BusinessLine f73685h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f73686i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.dependencies.a f73687j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f0 f73688k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f73689l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f73690m;
    public int n;
    public boolean o;
    public float p;
    public boolean q;
    public final ObservableInt r;

    public h(in.swiggy.android.tejas.commons.instamart.grid.models.a aVar, Map map, int i2, int i3, GridLayout gridLayout, kotlin.jvm.functions.d dVar, Function1 function1, String str, int i4, String str2, String str3, in.swiggy.android.mvvm.h hVar, BusinessLine businessLine, in.swiggy.android.imCart.listeners.k kVar, Function0 function0, HashMap map2, in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar2, ThemeType themeType, float f2) {
        aVar.getClass();
        gridLayout.getClass();
        str.getClass();
        str2.getClass();
        businessLine.getClass();
        aVar2.getClass();
        themeType.getClass();
        this.f73679a = aVar;
        this.b = i3;
        this.f73680c = gridLayout;
        this.f73681d = function1;
        this.f73682e = str;
        this.f73683f = str2;
        this.f73684g = hVar;
        this.f73685h = businessLine;
        this.f73686i = function0;
        this.f73687j = aVar2;
        this.f73689l = new ArrayList();
        this.p = 1.0f;
        this.r = new ObservableInt();
    }

    public final void a(String str) {
        this.q = true;
        in.swiggy.android.analytics.newrelic.b bVar = this.f73687j.b.z;
        if (bVar != null) {
            bVar.a("mxn_render_error", p0.g(new Pair("aggr_type", str), new Pair("screen_name", this.f73682e), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, this.f73683f)));
        }
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.f73690m;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.n;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.f73689l;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final GridLayoutOrientation m() {
        if (this.f73679a.k() == ItemWidgetType.VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION) {
            return GridLayoutOrientation.HORIZONTAL_VERTICAL;
        }
        return this.b == 1 ? GridLayoutOrientation.LINEAR : GridLayoutOrientation.DEFAULT;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return 0;
    }
}
