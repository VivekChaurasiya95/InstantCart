package in.swiggy.android.widgetitem.menufooter;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.mvvm.services.k;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends in.swiggy.android.listingkit.widgets.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.menu.impl.a f79535a;
    public final in.swiggy.android.differentialapps.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f79536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f79537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f79538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f79539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f79540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f79541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.restaddress.model.a f79542i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f79543j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f79544k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f79545l;

    public h(in.swiggy.android.differentialapps.b bVar, in.swiggy.android.menu.impl.a aVar, k kVar, in.swiggy.android.tejas.feature.menu.restaddress.model.b bVar2) {
        bVar.getClass();
        kVar.getClass();
        this.f79535a = aVar;
        this.b = bVar;
        this.f79536c = kVar;
        this.f79538e = LazyKt.lazy(new in.swiggy.android.widget.stackedDiscovery.utils.b(8));
        this.f79539f = LazyKt.lazy(new in.swiggy.android.widget.stackedDiscovery.utils.b(9));
        final int i2 = 0;
        this.f79540g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widgetitem.menufooter.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                h hVar = this.b;
                switch (i3) {
                    case 0:
                        return new ObservableInt(hVar.f79536c.a(in.swiggy.android.dls.g.slate05));
                    case 1:
                        return new ObservableInt(hVar.f79536c.n(in.swiggy.android.commonsui.ui.g.dimen_150dp));
                    default:
                        return String.format(hVar.f79536c.getString(f.outlet_text_v4), Arrays.copyOf(new Object[]{hVar.f79542i.a()}, 1));
                }
            }
        });
        final int i3 = 1;
        this.f79541h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widgetitem.menufooter.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                h hVar = this.b;
                switch (i4) {
                    case 0:
                        return new ObservableInt(hVar.f79536c.a(in.swiggy.android.dls.g.slate05));
                    case 1:
                        return new ObservableInt(hVar.f79536c.n(in.swiggy.android.commonsui.ui.g.dimen_150dp));
                    default:
                        return String.format(hVar.f79536c.getString(f.outlet_text_v4), Arrays.copyOf(new Object[]{hVar.f79542i.a()}, 1));
                }
            }
        });
        in.swiggy.android.tejas.feature.menu.restaddress.model.a aVarA = bVar2.a();
        this.f79542i = aVarA;
        this.f79543j = aVarA.c();
        final int i4 = 2;
        this.f79544k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widgetitem.menufooter.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                h hVar = this.b;
                switch (i5) {
                    case 0:
                        return new ObservableInt(hVar.f79536c.a(in.swiggy.android.dls.g.slate05));
                    case 1:
                        return new ObservableInt(hVar.f79536c.n(in.swiggy.android.commonsui.ui.g.dimen_150dp));
                    default:
                        return String.format(hVar.f79536c.getString(f.outlet_text_v4), Arrays.copyOf(new Object[]{hVar.f79542i.a()}, 1));
                }
            }
        });
        this.f79545l = aVarA.b();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        ObservableBoolean observableBoolean;
        in.swiggy.android.menu.impl.a aVar = this.f79535a;
        if (aVar == null || (observableBoolean = aVar.f56023c) == null) {
            observableBoolean = new ObservableBoolean(false);
        }
        this.f79537d = observableBoolean;
        in.swiggy.android.differentialapps.b bVar = this.b;
        bVar.getClass();
        ((ObservableBoolean) this.f79538e.getF87262a()).f(true);
        ((ObservableBoolean) this.f79539f.getF87262a()).f(true);
        ObservableInt observableInt = (ObservableInt) this.f79540g.getF87262a();
        k kVar = ((in.swiggy.android.differentialapps.c) bVar).f41486a;
        observableInt.f(kVar.a(in.swiggy.android.dls.g.slate05));
        ((ObservableInt) this.f79541h.getF87262a()).f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_150dp));
    }
}
