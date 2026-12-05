package in.swiggy.android.dogallery.viewmodel;

import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dlsutils.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.perfmetrics.f;
import in.swiggy.android.perfmetrics.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dobookinglist.usecases.a f47156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ThemeType f47157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BusinessLine f47158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f47159g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f47160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f47161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f47162j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f47163k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f47164l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j f47165m;
    public u1 n;
    public i o;
    public in.swiggy.android.analytics.interfaces.a p;
    public dagger.a q;
    public k r;
    public final ObservableField s;
    public String t;
    public String u;
    public final MutableLiveData v;
    public final ObservableField w;
    public final in.swiggy.dls.common_component_kit.util.a x;
    public boolean y;

    public d(in.swiggy.android.dobookinglist.usecases.a aVar) {
        this.f47156d = aVar;
        Boolean bool = Boolean.FALSE;
        this.s = new ObservableField(bool);
        this.t = "";
        this.u = "";
        this.v = new MutableLiveData(bool);
        this.w = new ObservableField();
        this.x = new in.swiggy.dls.common_component_kit.util.a(50, 12);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        in.swiggy.android.analytics.gtm.b.d("DO-Menu");
        in.swiggy.android.analytics.interfaces.a aVar = this.p;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        aVar.h("DO-Menu");
        if (this.y) {
            return;
        }
        HashMap mapE = p0.e(new Pair("status", "success"));
        in.swiggy.android.perfmetrics.b bVar = h.f62120a;
        h.b(new f("DO-Menu", (Map) mapE, false));
        this.y = true;
    }

    public final int R3() {
        int i2;
        k kVar = this.r;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        int i3 = in.swiggy.android.dls.f.colorBackgroundPrimary;
        ThemeType themeType = this.f47157e;
        if (themeType == null) {
            themeType = ThemeType.DINEOUT_LIGHT;
        }
        int i4 = themeType == null ? -1 : g.b[themeType.ordinal()];
        if (i4 == 1) {
            i2 = q.Theme_Swiggy_Storefront_Dark;
        } else if (i4 != 2) {
            i2 = i4 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = q.Theme_Swiggy_Dineout_Light;
        }
        return kVar.t(i3, i2);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.perfmetrics.b bVar = h.f62120a;
        com.swiggy.gandalf.widgets.v2.h.A("-", "DO-Menu");
    }
}
