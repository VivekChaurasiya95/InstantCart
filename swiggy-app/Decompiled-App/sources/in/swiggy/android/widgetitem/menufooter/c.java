package in.swiggy.android.widgetitem.menufooter;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.facebook.appevents.j;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.mvvm.services.k;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends in.swiggy.android.listingkit.widgets.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.restlicense.model.a f79522a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f79523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h1 f79524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.menu.impl.a f79525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f79526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f79527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ObservableBoolean f79528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f79529i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableArrayList f79530j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.menucommons.viewmodel.e f79531k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f79532l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f79533m;
    public final ObservableField n;
    public final Lazy o;
    public final Lazy p;

    public c(in.swiggy.android.tejas.feature.menu.restlicense.model.a aVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, h1 h1Var, in.swiggy.android.menu.impl.a aVar2, in.swiggy.android.differentialapps.b bVar, HashMap map) {
        aVar.getClass();
        kVar.getClass();
        cVar.getClass();
        h1Var.getClass();
        bVar.getClass();
        map.getClass();
        this.f79522a = aVar;
        this.b = kVar;
        this.f79523c = cVar;
        this.f79524d = h1Var;
        this.f79525e = aVar2;
        this.f79526f = bVar;
        this.f79527g = map;
        final int i2 = 0;
        this.f79529i = new ObservableBoolean(false);
        this.f79530j = new ObservableArrayList();
        List listC = aVar.c();
        this.f79531k = new in.swiggy.android.menucommons.viewmodel.e(listC != null ? (String) listC.get(0) : null, 14);
        this.f79532l = new ObservableField("");
        this.f79533m = new ObservableBoolean(false);
        this.n = new ObservableField("");
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widgetitem.menufooter.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                c cVar2 = this.b;
                switch (i3) {
                    case 0:
                        return new ObservableInt(cVar2.b.a(in.swiggy.android.dls.g.slate05));
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = cVar2.f79523c;
                        k kVar2 = cVar2.b;
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar3, kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_26dp), kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_52dp), cVar2.f79522a.b(), null, 56);
                }
            }
        });
        final int i3 = 1;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widgetitem.menufooter.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                c cVar2 = this.b;
                switch (i4) {
                    case 0:
                        return new ObservableInt(cVar2.b.a(in.swiggy.android.dls.g.slate05));
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = cVar2.f79523c;
                        k kVar2 = cVar2.b;
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar3, kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_26dp), kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_52dp), cVar2.f79522a.b(), null, 56);
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:55:0x012a  */
    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        ObservableBoolean observableBoolean;
        String name;
        boolean z;
        in.swiggy.android.differentialapps.b bVar = this.f79526f;
        in.swiggy.android.menu.impl.a aVar = this.f79525e;
        if (aVar == null || (observableBoolean = aVar.f56023c) == null) {
            observableBoolean = new ObservableBoolean(false);
        }
        this.f79528h = observableBoolean;
        ObservableArrayList observableArrayList = this.f79530j;
        observableArrayList.clear();
        int i2 = f.menu_price_disclaimer;
        k kVar = this.b;
        observableArrayList.add(new in.swiggy.android.menucommons.viewmodel.e(kVar.getString(i2), 14));
        observableArrayList.add(new in.swiggy.android.menucommons.viewmodel.e(kVar.getString(f.menu_nutrition_disclaimer), 14));
        observableArrayList.add(new in.swiggy.android.menucommons.viewmodel.e(kVar.getString(f.menu_energy_disclaimer), 14));
        observableArrayList.add(new in.swiggy.android.menucommons.viewmodel.e(kVar.getString(f.menu_ai_crafted_disclaimer), 14));
        try {
            in.swiggy.android.widgetitem.menufooter.model.a aVar2 = (in.swiggy.android.widgetitem.menufooter.model.a) m.t().a("{\"webViewURL\":\"https://webviews.swiggy.com/feedback/menu.html\", \"showReportIssue\":true,\"reportIssueText\":\"Report an issue with the menu\"}", in.swiggy.android.widgetitem.menufooter.model.a.class);
            boolean zE = aVar2 != null ? Intrinsics.e(aVar2.getShowReportIssue(), Boolean.TRUE) : false;
            ObservableField observableField = this.f79532l;
            ObservableBoolean observableBoolean2 = this.f79533m;
            if (zE) {
                bVar.getClass();
                observableBoolean2.f(true);
                observableField.f(aVar2.getReportIssueText());
                String webViewURL = aVar2.getWebViewURL();
                boolean z2 = webViewURL == null || StringsKt.T(webViewURL);
                ObservableField observableField2 = this.n;
                if (z2) {
                    observableField2.f("");
                } else {
                    observableField2.f(aVar2.getWebViewURL());
                }
            } else {
                observableBoolean2.f(false);
                observableField.f("");
            }
        } catch (Exception e2) {
            if (c.class.isAnonymousClass()) {
                name = c.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = c.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, e2.toString());
        }
        ((ObservableInt) this.o.getF87262a()).f(((in.swiggy.android.differentialapps.c) bVar).f41486a.a(in.swiggy.android.dls.g.slate05));
        bVar.getClass();
        in.swiggy.android.tejas.feature.menu.restlicense.model.a aVar3 = this.f79522a;
        String strA = aVar3.a();
        if (!j.C(Boolean.valueOf(strA == null || strA.length() == 0))) {
            List listC = aVar3.c();
            z = (listC != null ? listC.size() : 0) > 0;
        }
        this.f79529i.f(z);
    }
}
