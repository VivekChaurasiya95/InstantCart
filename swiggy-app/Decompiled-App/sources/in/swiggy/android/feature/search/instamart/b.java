package in.swiggy.android.feature.search.instamart;

import androidx.databinding.ObservableField;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.base.h implements in.swiggy.android.searchresultskit.interfaces.c {
    public in.swiggy.android.analytics.interfaces.a A;
    public final ObservableField B;
    public final ObservableField C;
    public final Lazy D;
    public final a E;
    public final in.swiggy.android.tejas.feature.listing.instamartheader.model.b v;
    public String w;
    public String x;
    public final String y;
    public k z;

    /* JADX WARN: Type inference failed for: r2v8, types: [in.swiggy.android.feature.search.instamart.a] */
    public b(in.swiggy.android.tejas.feature.listing.instamartheader.model.b bVar) {
        bVar.getClass();
        this.v = bVar;
        RequestContextMetadata contextMetadata = bVar.getContextMetadata();
        this.y = contextMetadata != null ? contextMetadata.getRequestId() : null;
        this.B = new ObservableField();
        this.C = new ObservableField();
        final int i2 = 0;
        this.D = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.instamart.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b bVar2 = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        in.swiggy.android.tejas.feature.listing.instamartheader.model.b bVar3 = bVar2.v;
                        RequestContextMetadata contextMetadata2 = bVar3.getContextMetadata();
                        String requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                        String widgetId = bVar3.getWidgetId();
                        aVar.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    default:
                        return b.h4(bVar2);
                }
            }
        });
        final int i3 = 1;
        this.E = new Function0(this) { // from class: in.swiggy.android.feature.search.instamart.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar2 = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        in.swiggy.android.tejas.feature.listing.instamartheader.model.b bVar3 = bVar2.v;
                        RequestContextMetadata contextMetadata2 = bVar3.getContextMetadata();
                        String requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                        String widgetId = bVar3.getWidgetId();
                        aVar.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    default:
                        return b.h4(bVar2);
                }
            }
        };
    }

    public static Unit h4(b bVar) {
        in.swiggy.android.analytics.interfaces.a aVar = bVar.A;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        aVar.d(aVar.s("search-pl", "click-search-to-instamart", bVar.w, 9999, super.K2(), (Map) bVar.D.getF87262a()));
        CTA cta = bVar.v.a().getCta();
        if (cta != null) {
            k kVar = bVar.z;
            if (kVar == null) {
                Intrinsics.l("clickActionDelegate");
                throw null;
            }
            k.v(kVar, cta.getType(), cta.getLink(), null, 4);
        }
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final void C(String str) {
        this.x = str;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String H1() {
        return this.y;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String L0() {
        return null;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String Q() {
        return this.w;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String i2() {
        return this.x;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.tejas.feature.listing.instamartheader.model.a aVarA = this.v.a();
        in.swiggy.android.commons.utils.contextservice.c cVarV3 = V3();
        this.B.f(((in.swiggy.android.commons.utils.contextservice.b) cVarV3).A(((in.swiggy.android.commons.utils.contextservice.b) cVarV3).r(), aVarA.getImageId()));
        this.C.f(aVarA.getDescription());
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final void o1(String str) {
        this.w = str;
    }
}
