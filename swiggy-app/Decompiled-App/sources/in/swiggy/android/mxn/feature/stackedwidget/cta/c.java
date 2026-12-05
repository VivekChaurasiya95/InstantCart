package in.swiggy.android.mxn.feature.stackedwidget.cta;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.feature.stackedwidget.d;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends a {
    public final String L;
    public final int M;
    public final int N;
    public final HashMap O;
    public final Lazy P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(in.swiggy.android.tejas.feature.home.model.stackedwidget.a aVar, String str, in.swiggy.android.widget.commons.grid.a aVar2, String str2, String str3, String str4, String str5, final in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, in.swiggy.android.analytics.interfaces.a aVar3, d dVar, String str6, Map map, in.swiggy.android.analytics.gtm.c cVar2, final BusinessLine businessLine, in.swiggy.android.differentialapps.b bVar, boolean z, final boolean z2, final boolean z3) {
        super(aVar, str2, str3, str4, str5, cVar, kVar, aVar3, dVar, str6, map, false, false, cVar2, businessLine, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, bVar, z, false, false, ThemeType.LIGHT, z2, z3);
        aVar.getClass();
        str2.getClass();
        str3.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar3.getClass();
        str6.getClass();
        businessLine.getClass();
        bVar.getClass();
        this.L = str;
        this.M = aVar2.g();
        this.N = aVar2.h();
        this.O = p0.e(new Pair("widgetId", str3), new Pair("collectionId", str4));
        this.P = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.mxn.feature.stackedwidget.cta.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                c cVar3 = this;
                int i2 = cVar3.N;
                int i3 = cVar3.M;
                String str7 = cVar3.L;
                HashMap map2 = cVar3.O;
                boolean z4 = z2;
                return ((in.swiggy.android.commons.utils.contextservice.b) cVar).w(i2, i3, businessLine, str7, map2, z4, z4 && z3);
            }
        });
    }
}
