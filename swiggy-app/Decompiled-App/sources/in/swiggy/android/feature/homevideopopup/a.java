package in.swiggy.android.feature.homevideopopup;

import androidx.compose.ui.graphics.a0;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.s;
import in.swiggy.android.dls.compose.superbutton.t;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopupPosition;
import in.swiggy.android.tejas.feature.home.model.pageconfig.VideoPopupType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.h;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {
    public final ObservableField A;
    public CTA B;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f49119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f49120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f49121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f49122g;
    public boolean t;
    public final MutableLiveData w;
    public final MutableLiveData x;
    public final LinkedHashMap y;
    public final ObservableField z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f49123h = new ObservableBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f49124i = new ObservableBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f49125j = new ObservableBoolean(true);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f49126k = new ObservableBoolean(true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f49127l = new ObservableBoolean(true);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f49128m = new ObservableInt(0);
    public final ObservableInt n = new ObservableInt(0);
    public final ObservableInt o = new ObservableInt(0);
    public final ObservableBoolean p = new ObservableBoolean(false);
    public final ObservableBoolean q = new ObservableBoolean(true);
    public long r = System.currentTimeMillis();
    public long s = System.currentTimeMillis();
    public final ObservableField u = new ObservableField(PopupPosition.BOTTOM_LEFT);
    public final ObservableFloat v = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    public a() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.w = mutableLiveData;
        this.x = mutableLiveData;
        this.y = new LinkedHashMap();
        this.z = new ObservableField();
        this.A = new ObservableField();
    }

    public final ObservableBoolean R3() {
        return this.f49127l;
    }

    public final ObservableBoolean S3() {
        return this.f49126k;
    }

    public final ObservableBoolean T3() {
        return this.f49124i;
    }

    public final CTA U3() {
        return this.B;
    }

    public final List V3() {
        List list = this.f49121f;
        if (list != null) {
            return list;
        }
        Intrinsics.l("filteredVideos");
        throw null;
    }

    public final MutableLiveData W3() {
        return this.x;
    }

    public final ObservableBoolean X3() {
        return this.f49125j;
    }

    public final long Y3() {
        return this.r;
    }

    public final k Z3() {
        k kVar = this.f49120e;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final ObservableField a4() {
        return this.z;
    }

    public final h b4() {
        h hVar = this.f49122g;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.l("videoData");
        throw null;
    }

    public final c c4() {
        c cVar = this.f49119d;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("videoDataManager");
        throw null;
    }

    public final ObservableBoolean d4() {
        return this.f49123h;
    }

    public final ObservableFloat e4() {
        return this.v;
    }

    public final void f4(String str) {
        str.getClass();
        if (c4().c() < b4().b()) {
            c4().d(str, true);
        }
    }

    public final void g4(String str) {
        LinkedHashMap linkedHashMap = this.y;
        Boolean bool = (Boolean) linkedHashMap.get(str);
        if (bool != null ? bool.booleanValue() : false) {
            return;
        }
        c4().d(str, false);
        linkedHashMap.put(str, Boolean.TRUE);
        m4(CappingMode.VIEW, str);
    }

    public final void h4() {
        ObservableField observableField = this.A;
        if (observableField.b != null) {
            return;
        }
        long j2 = a0.f7009e;
        observableField.f(new in.swiggy.android.composer.dls.a(24, 5, j2, a0.c(0.3f, j2, 14)));
    }

    public final boolean i4() {
        return this.f49122g != null;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new FloatingVideoViewModel$init$1(this, null), 3);
        if (!this.t) {
            h4();
        }
        this.f49127l.f(this.t);
        this.f49128m.f((int) Z3().s(g.dimen_24dp));
        this.n.f((int) Z3().s(g.dimen_32dp));
        this.o.f((int) Z3().s(g.dimen_24dp));
    }

    public final void j4(h hVar) {
        hVar.getClass();
        hVar.getClass();
        this.f49122g = hVar;
        this.u.f(hVar.c());
        this.t = hVar.d() == VideoPopupType.VIDEO_POPUP_TYPE_AD;
        init();
    }

    public final void k4(long j2) {
        this.r = j2;
    }

    public final void l4(long j2) {
        this.s = j2;
    }

    public final void m4(CappingMode cappingMode, String str) {
        Object next;
        cappingMode.getClass();
        Iterator it = b4().e().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((in.swiggy.android.tejas.feature.home.model.pageconfig.g) next).e(), str));
        in.swiggy.android.tejas.feature.home.model.pageconfig.g gVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.g) next;
        if (gVar != null) {
            c4().b.c(cappingMode, new in.swiggy.android.cappingsdk.a(gVar.e(), gVar.c(), gVar.d(), true));
        }
    }

    public final void n4(String str, BusinessLine businessLine, Function0 function0) {
        Object next;
        String text;
        str.getClass();
        businessLine.getClass();
        Iterator it = V3().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((in.swiggy.android.tejas.feature.home.model.pageconfig.g) next).e(), str));
        in.swiggy.android.tejas.feature.home.model.pageconfig.g gVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.g) next;
        CTA ctaB = gVar != null ? gVar.b() : null;
        this.B = ctaB;
        this.z.f(new in.swiggy.android.composer.dls.superbutton.a((ctaB == null || (text = ctaB.getText()) == null) ? "" : text, "", new o(null), in.swiggy.android.dls.compose.superbutton.k.b, new s(new t(new in.swiggy.android.dls.icon.compose.b(i.dls_ic_forward_arrow_20dp), IconColor.COLOR_BACKGROUND_PRIMARY, "")), in.swiggy.android.apputils.c.h(businessLine, null, null, 30), function0, 256));
    }
}
