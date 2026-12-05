package in.swiggy.android.searchresults.didyoumean;

import androidx.camera.core.impl.utils.executor.i;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.facebook.appevents.j;
import com.swiggy.gandalf.widgets.v2.Cta;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.span.e;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.instamart_widgets.di.b;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.searchresults.m;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.didyoumean.model.d;
import in.swiggy.android.tejas.feature.listing.didyoumean.model.f;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnalyticsData f63998a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f63999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f64000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f64001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IFeatureFlags f64002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.listing.didyoumean.model.a f64003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f64004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f64005i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f64006j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f64007k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableInt f64008l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f64009m;
    public final ObservableField n;
    public final e o;
    public final e p;
    public final ObservableField q;
    public final ObservableField r;
    public boolean s;

    public a(AnalyticsData analyticsData, BusinessLine businessLine) {
        businessLine.getClass();
        this.f63998a = analyticsData;
        this.b = businessLine;
        this.f64006j = new ObservableField("");
        this.f64007k = new ObservableField("");
        this.f64008l = new ObservableInt(0);
        this.f64009m = new ObservableField();
        this.n = new ObservableField();
        this.o = new e();
        this.p = new e();
        this.q = new ObservableField();
        this.r = new ObservableField(0);
    }

    public static void a(f fVar, e eVar) {
        if (fVar instanceof in.swiggy.android.tejas.feature.listing.didyoumean.model.e) {
            eVar.i(fVar.a());
            eVar.j();
        } else {
            if (!(fVar instanceof d)) {
                eVar.i(fVar.a());
                return;
            }
            d dVar = (d) fVar;
            eVar.i(dVar.a());
            eVar.h(i.l0(b.b0(dVar.c(), null)));
            eVar.b(in.swiggy.android.dlsutils.e.c(dVar.b(), "text_color_high_emphasis"));
        }
    }

    public final void b(in.swiggy.android.tejas.feature.listing.didyoumean.model.a aVar) {
        e eVar;
        e eVar2;
        if ((aVar != null ? aVar.a() : null) != null) {
            this.f64003g = aVar;
            Iterator it = aVar.a().c().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                eVar = this.o;
                if (!zHasNext) {
                    break;
                }
                f fVar = (f) it.next();
                if (fVar instanceof d) {
                    this.f64009m.f(i.l0(b.b0(((d) fVar).c(), null)));
                } else {
                    eVar.g(TextStyle.HEADER5);
                    eVar.b(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                }
                a(fVar, eVar);
            }
            this.f64004h = eVar;
            boolean zIsEmpty = aVar.a().b().isEmpty();
            ObservableInt observableInt = this.f64008l;
            int iN = 0;
            if (zIsEmpty) {
                observableInt.f(8);
            } else {
                Iterator it2 = aVar.a().b().iterator();
                while (true) {
                    boolean zHasNext2 = it2.hasNext();
                    eVar2 = this.p;
                    if (!zHasNext2) {
                        break;
                    }
                    f fVar2 = (f) it2.next();
                    if (fVar2 instanceof d) {
                        this.n.f(i.l0(b.b0(((d) fVar2).c(), null)));
                    } else {
                        eVar2.g(TextStyle.BODY2_MEDIUM);
                        eVar2.b(TextColor.TEXT_COLOR_MED_EMPHASIS);
                    }
                    a(fVar2, eVar2);
                }
                this.f64005i = eVar2;
                observableInt.f(0);
            }
            e eVar3 = this.f64005i;
            k kVar = this.f64000d;
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            String str = eVar3 + kVar.getString(m.search_double_tap_a11y_string);
            this.f64006j.f(String.valueOf(this.f64004h));
            this.f64007k.f(str);
            BusinessLine businessLine = BusinessLine.Instamart;
            boolean z = this.s;
            ObservableField observableField = this.q;
            if (this.b == businessLine) {
                if (!z) {
                    k kVar2 = this.f64000d;
                    if (kVar2 == null) {
                        Intrinsics.l("resourcesService");
                        throw null;
                    }
                    iN = kVar2.n(h.spacing_medium);
                }
                observableField.f(Integer.valueOf(iN));
                k kVar3 = this.f64000d;
                if (kVar3 != null) {
                    com.google.android.gms.internal.mlkit_genai_prompt.a.n(kVar3, h.spacing_xx_small, this.r);
                    return;
                } else {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
            }
            if (z) {
                IFeatureFlags iFeatureFlags = this.f64002f;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                if (j.O(iFeatureFlags.getValue("enabled_padding_fix_did_you_mean"), j.O("true", true))) {
                    observableField.f(0);
                    return;
                }
            }
            k kVar4 = this.f64000d;
            if (kVar4 != null) {
                com.google.android.gms.internal.mlkit_genai_prompt.a.n(kVar4, h.spacing_large, observableField);
            } else {
                Intrinsics.l("resourcesService");
                throw null;
            }
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f63999c;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f63998a;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        in.swiggy.android.tejas.feature.listing.didyoumean.model.b bVarA;
        Cta ctaA;
        super.onClick();
        in.swiggy.android.tejas.feature.listing.didyoumean.model.a aVar = this.f64003g;
        if (aVar == null || (bVarA = aVar.a()) == null || (ctaA = bVarA.a()) == null) {
            return;
        }
        in.swiggy.android.listingkit.interfaces.k kVar = this.f64001e;
        if (kVar != null) {
            in.swiggy.android.listingkit.interfaces.k.v(kVar, ctaA.getType(), ctaA.getLink(), null, 4);
        } else {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
    }
}
