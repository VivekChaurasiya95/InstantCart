package in.swiggy.android.searchresults;

import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f64084a;
    public in.swiggy.android.searchkit.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f64085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f64086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function2 f64087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function0 f64088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f64089g;

    public o(Function1 function1) {
        this.f64084a = function1;
    }

    public final void a() {
        this.f64086d = false;
        this.f64085c = null;
        this.b = null;
        this.f64089g = false;
    }

    public final void b() throws Throwable {
        Function0 function0;
        String str;
        in.swiggy.android.searchkit.h hVar;
        RequestContextMetadata contextMetadata;
        boolean z = this.f64089g;
        if (z || this.f64086d || (str = this.f64085c) == null || (hVar = this.b) == null) {
            if (z || this.f64086d || (function0 = this.f64088f) == null) {
                return;
            }
            ((SearchResultVMProvider$2) function0).invoke();
            return;
        }
        Function2 function2 = this.f64087e;
        if (function2 != null) {
            ((SearchResultVMProvider$1) function2).invoke(str, hVar);
        }
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = hVar.b;
        this.f64084a.invoke(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(aVar, (bVar == null || (contextMetadata = bVar.getContextMetadata()) == null) ? null : contextMetadata.getRequestId(), null, 2));
        a();
    }

    public final void c(String str, in.swiggy.android.searchkit.h hVar) throws Throwable {
        hVar.getClass();
        this.f64089g = false;
        this.f64085c = str;
        this.b = hVar;
        b();
    }
}
