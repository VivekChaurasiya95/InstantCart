package in.swiggy.android.track.v4.viewmodels.immersiveads;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.exoplayer2.util.r;
import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import in.swiggy.android.dynamicwidget.common.DynamicWidgetAnalyticsData;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67534a;
    public final /* synthetic */ e b;

    public /* synthetic */ b(e eVar, int i2) {
        this.f67534a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f67534a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                c cVar = (c) eVar;
                in.swiggy.android.dynamicwidget.common.theme.d dVar = new in.swiggy.android.dynamicwidget.common.theme.d(cVar.r, cVar.w);
                in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a aVar = cVar.o;
                in.swiggy.android.dynamicwidget.common.theme.b bVarB = dVar.b(aVar.g() == ThemeType.THEME_TYPE_DARK ? in.swiggy.android.dls.theme.ThemeType.DARK : in.swiggy.android.dls.theme.ThemeType.LIGHT);
                r rVar = bVarB.f47581a;
                SystemTheme systemTheme = bVarB.b;
                DynamicWidgetConfig dynamicWidgetConfigE = aVar.e();
                in.swiggy.android.commonsui.utils.dls.i iVar = cVar.u;
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.PASSIVE;
                iVar.getClass();
                bucketKey$BucketKeyValue.getClass();
                io.ktor.client.plugins.api.c cVar2 = new io.ktor.client.plugins.api.c(iVar, bucketKey$BucketKeyValue);
                in.swiggy.android.dynamicwidget.common.d dVar2 = cVar.y;
                in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar = cVar.z;
                TrackDynamicWidgetAdsViewModel$dynamicWidgetViewModel$2$vm$1 trackDynamicWidgetAdsViewModel$dynamicWidgetViewModel$2$vm$1 = new TrackDynamicWidgetAdsViewModel$dynamicWidgetViewModel$2$vm$1(1, cVar, c.class, "handleDWClick", "handleDWClick(Ljava/lang/String;)V", 0);
                in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar2 = cVar.B;
                in.swiggy.android.analytics.newrelic.b bVar2 = cVar.w;
                in.swiggy.android.mxn.feature.dynamicwidget.i iVar2 = new in.swiggy.android.mxn.feature.dynamicwidget.i(dynamicWidgetConfigE, cVar2, dVar2, cVar.A, bVar, cVar.D, cVar.E, cVar.C, cVar.G, new DynamicWidgetAnalyticsData(cVar.s, 128, cVar.p, cVar.b(), cVar.t, null, cVar.b()), cVar.v, trackDynamicWidgetAdsViewModel$dynamicWidgetViewModel$2$vm$1, aVar2, bVar2, cVar.x, null, rVar, systemTheme);
                iVar2.init();
                return iVar2;
            default:
                k kVar = (k) eVar;
                in.swiggy.android.widget.multisizemxn.item.d dVar3 = new in.swiggy.android.widget.multisizemxn.item.d(null, kVar.t, kVar.r, kVar.o.e(), null, null, null, 225);
                dVar3.c();
                return dVar3;
        }
    }
}
