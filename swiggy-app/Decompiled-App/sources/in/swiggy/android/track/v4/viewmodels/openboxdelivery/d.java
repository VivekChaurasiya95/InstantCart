package in.swiggy.android.track.v4.viewmodels.openboxdelivery;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.cardcontainer.g;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.n;
import in.swiggy.android.dls.compose.superbutton.r;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.listingkit.interfaces.q;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.feature.openboxdelivery.models.StylizedText;
import in.swiggy.dls.componentkit.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a implements q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.openboxdelivery.models.c f67589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f67591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f67592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f67593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f67594i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67595j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ThemeColorMode f67596k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f67597l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableArrayList f67598m;
    public final ObservableBoolean n;
    public final ObservableField o;
    public final ObservableField p;
    public final ObservableField q;
    public final ObservableField r;
    public final ObservableBoolean s;
    public final ObservableBoolean t;
    public final in.swiggy.android.dls.cardcontainer.a u;
    public final ObservableField v;

    public d(in.swiggy.android.tejas.feature.openboxdelivery.models.c cVar, in.swiggy.android.track.v4.navigation.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar2, k kVar, i iVar, j jVar, in.swiggy.android.analytics.interfaces.a aVar2, ThemeColorMode themeColorMode) {
        cVar.getClass();
        aVar.getClass();
        cVar2.getClass();
        kVar.getClass();
        iVar.getClass();
        jVar.getClass();
        aVar2.getClass();
        themeColorMode.getClass();
        this.f67589d = cVar;
        this.f67590e = aVar;
        this.f67591f = cVar2;
        this.f67592g = kVar;
        this.f67593h = iVar;
        this.f67594i = jVar;
        this.f67595j = aVar2;
        this.f67596k = themeColorMode;
        this.f67597l = "TrackOBDListingViewModel";
        this.f67598m = new ObservableArrayList();
        this.n = new ObservableBoolean(false);
        this.o = new ObservableField();
        this.p = new ObservableField();
        this.q = new ObservableField();
        this.r = new ObservableField();
        this.s = new ObservableBoolean(false);
        this.t = new ObservableBoolean(false);
        this.u = new in.swiggy.android.dls.cardcontainer.a(l.b, new in.swiggy.android.dls.cardcontainer.d(h.corner_radius_large), new g(e.dls_ck_dimen_2dp), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 24);
        this.v = new ObservableField();
    }

    public final void R3(in.swiggy.android.tejas.feature.openboxdelivery.models.c cVar) {
        in.swiggy.android.dls.span.e eVar;
        in.swiggy.android.dls.span.e eVar2;
        in.swiggy.android.dls.span.e eVar3;
        this.f67589d = cVar;
        StylizedText stylizedTextI = cVar.i();
        y yVar = null;
        if (stylizedTextI != null) {
            eVar = new in.swiggy.android.dls.span.e();
            in.swiggy.android.restaurantlistingpage.repeatitems.e.f(eVar, stylizedTextI);
        } else {
            eVar = null;
        }
        this.o.f(eVar);
        StylizedText stylizedTextG = cVar.g();
        if (stylizedTextG != null) {
            eVar2 = new in.swiggy.android.dls.span.e();
            in.swiggy.android.restaurantlistingpage.repeatitems.e.f(eVar2, stylizedTextG);
        } else {
            eVar2 = null;
        }
        this.p.f(eVar2);
        StylizedText stylizedTextH = cVar.h();
        if (stylizedTextH != null) {
            eVar3 = new in.swiggy.android.dls.span.e();
            in.swiggy.android.restaurantlistingpage.repeatitems.e.f(eVar3, stylizedTextH);
        } else {
            eVar3 = null;
        }
        this.q.f(eVar3);
        int iN = this.f67592g.n(in.swiggy.android.commonsui.ui.g.dimen_80dp);
        this.r.f(in.swiggy.android.commons.utils.contextservice.c.f(this.f67591f, iN, iN, cVar.d(), null, p0.e(new Pair("widgetId", cVar.a())), PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
        String strD = cVar.d();
        this.s.f(!(strD == null || strD.length() == 0));
        this.t.f(cVar.f());
        in.swiggy.android.tejas.feature.superbutton.model.a aVarE = cVar.e();
        if (aVarE != null) {
            String text = aVarE.b().getText();
            String str = text == null ? "" : text;
            String text2 = aVarE.b().getText();
            yVar = new y(n.f44511e, in.swiggy.android.mxn.utils.a.b(aVarE.f()), in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.mxn.utils.a.a(aVarE.e()), in.swiggy.android.mxn.utils.a.c(aVarE.d()), r.b, ButtonElevationConfig.OFF, str, text2 == null ? "" : text2, (in.swiggy.android.dls.compose.superbutton.i) null, new in.swiggy.android.payment.utility.placeorder.e(24, this, aVarE), 1536);
        }
        this.v.f(yVar);
        ArrayList arrayList = new ArrayList();
        List listB = cVar.b();
        if (listB != null) {
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(new c((in.swiggy.android.tejas.feature.openboxdelivery.models.b) it.next(), cVar.a(), this.f67591f, this.f67592g, this.f67593h, this.f67594i, this.f67590e, this.f67595j));
            }
        }
        S3();
        ObservableArrayList observableArrayList = this.f67598m;
        observableArrayList.clear();
        if (!arrayList.isEmpty()) {
            observableArrayList.addAll(arrayList);
        }
        this.n.f(!observableArrayList.isEmpty());
    }

    public final void S3() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f67598m) {
            if (obj instanceof c) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((c) it.next()).onCleared();
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        R3(this.f67589d);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        S3();
        super.onCleared();
    }

    @Override // in.swiggy.android.listingkit.interfaces.q
    public final void v2(Object obj) {
        if (obj instanceof in.swiggy.android.tejas.feature.openboxdelivery.models.c) {
            in.swiggy.android.tejas.feature.openboxdelivery.models.c cVar = (in.swiggy.android.tejas.feature.openboxdelivery.models.c) obj;
            if (cVar.equals(this.f67589d)) {
                return;
            }
            LogInstrumentation.d(this.f67597l, String.valueOf(cVar.a()));
            R3(cVar);
        }
    }
}
