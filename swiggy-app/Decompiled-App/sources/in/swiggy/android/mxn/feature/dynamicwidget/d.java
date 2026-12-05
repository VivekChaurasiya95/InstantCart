package in.swiggy.android.mxn.feature.dynamicwidget;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.e0;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.r;
import com.swiggy.android.dw.schema.model.v2.w0;
import com.swiggy.android.dw.schema.properties.f7;
import com.swiggy.android.dw.schema.properties.i7;
import com.swiggy.android.dw.schema.properties.j7;
import com.swiggy.android.dw.schema.properties.l5;
import com.swiggy.android.dw.schema.properties.r5;
import com.swiggy.android.dw.schema.properties.s5;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dynamicwidget.common.DynamicWidgetAnalyticsData;
import in.swiggy.android.listingkit.utils.InstamartAssetExtensionReporter$AssetType;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58775a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f58775a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f58775a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                e eVar = (e) obj;
                Map map = eVar.A;
                DynamicCreativeConfig dynamicCreativeConfig = eVar.f58776k;
                BusinessLine businessLine = eVar.x;
                if (businessLine == BusinessLine.Instamart && eVar.A0 != null) {
                    try {
                        k kVar = Result.b;
                        ListBuilder listBuilderB = z.b();
                        for (m1 m1Var : dynamicCreativeConfig.getDynamicWidgetConfig().getTemplatingConfig().values()) {
                            if (m1Var instanceof r) {
                                Iterator it = e.P0(((r) m1Var).f26094d).iterator();
                                while (it.hasNext()) {
                                    listBuilderB.add(new in.swiggy.android.listingkit.utils.g((String) it.next(), InstamartAssetExtensionReporter$AssetType.IMAGE, null, "dynamic_image"));
                                }
                            } else if (m1Var instanceof w0) {
                                s5 s5Var = ((w0) m1Var).f26122d;
                                listBuilderB.add(new in.swiggy.android.listingkit.utils.g(s5Var instanceof l5 ? ((l5) s5Var).b : s5Var instanceof r5 ? ((r5) s5Var).b : null, InstamartAssetExtensionReporter$AssetType.IMAGE, null, "dynamic_svg"));
                            } else if (m1Var instanceof e0) {
                                listBuilderB.add(new in.swiggy.android.listingkit.utils.g(((e0) m1Var).f26016d, InstamartAssetExtensionReporter$AssetType.LOTTIE, null, "dynamic_lottie"));
                            } else if (m1Var instanceof g1) {
                                j7 j7Var = ((g1) m1Var).f26027d;
                                listBuilderB.add(new in.swiggy.android.listingkit.utils.g(j7Var instanceof f7 ? ((f7) j7Var).b : j7Var instanceof i7 ? ((i7) j7Var).b : null, InstamartAssetExtensionReporter$AssetType.VIDEO, null, "dynamic_video"));
                                Iterator it2 = e.P0(((g1) m1Var).f26028e).iterator();
                                while (it2.hasNext()) {
                                    listBuilderB.add(new in.swiggy.android.listingkit.utils.g((String) it2.next(), InstamartAssetExtensionReporter$AssetType.IMAGE, null, "dynamic_video_thumbnail"));
                                }
                            }
                        }
                        ListBuilder listBuilderA = z.a(listBuilderB);
                        in.swiggy.android.listingkit.utils.h hVar = eVar.A0;
                        if (hVar == null) {
                            Intrinsics.l("instamartAssetExtensionReporter");
                            throw null;
                        }
                        String str = eVar.n;
                        if (Intrinsics.e(str, "null")) {
                            str = null;
                        }
                        if (str == null) {
                            str = map != null ? (String) map.get("widgetId") : null;
                            if (str == null) {
                                str = map != null ? (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID) : null;
                            }
                        }
                        DynamicWidgetConfig dynamicWidgetConfig = dynamicCreativeConfig.getDynamicWidgetConfig();
                        dynamicWidgetConfig.getClass();
                        m1 m1Var2 = dynamicWidgetConfig.getTemplatingConfig().get("bannerId");
                        a1 a1Var = m1Var2 instanceof a1 ? (a1) m1Var2 : null;
                        String strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var != null ? a1Var.f25993d : null);
                        if (strM == null) {
                            strM = "";
                        }
                        hVar.b(businessLine, str, listBuilderA, strM);
                        k kVar2 = Result.b;
                    } catch (Throwable th) {
                        k kVar3 = Result.b;
                        new Result.Failure(th);
                    }
                }
                DynamicWidgetConfig dynamicWidgetConfig2 = dynamicCreativeConfig.getDynamicWidgetConfig();
                in.swiggy.android.commonsui.utils.dls.i iVar = eVar.X;
                if (iVar == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.PASSIVE;
                bucketKey$BucketKeyValue.getClass();
                io.ktor.client.plugins.api.c cVar = new io.ktor.client.plugins.api.c(iVar, bucketKey$BucketKeyValue);
                dagger.a aVar = eVar.V;
                if (aVar == null) {
                    Intrinsics.l("dwImageUrlBuilder");
                    throw null;
                }
                Object obj2 = aVar.get();
                obj2.getClass();
                in.swiggy.android.dynamicwidget.common.d dVar = (in.swiggy.android.dynamicwidget.common.d) obj2;
                in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar = eVar.c1;
                if (bVar == null) {
                    Intrinsics.l("dwVideoUrlBuilder");
                    throw null;
                }
                businessLine.getClass();
                in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar2 = new in.swiggy.android.mxn.feature.dynamicwidget.utils.b(bVar.f58817a);
                bVar2.b = businessLine;
                DynamicCreativeViewModel$dynamicWidgetViewModel$2$vm$1 dynamicCreativeViewModel$dynamicWidgetViewModel$2$vm$1 = new DynamicCreativeViewModel$dynamicWidgetViewModel$2$vm$1(1, eVar, e.class, "handleDWClick", "handleDWClick(Ljava/lang/String;)V", 0);
                in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar2 = eVar.Z;
                if (aVar2 == null) {
                    Intrinsics.l("repository");
                    throw null;
                }
                in.swiggy.android.analytics.newrelic.b bVar3 = eVar.p0;
                if (bVar3 == null) {
                    Intrinsics.l("newRelic");
                    throw null;
                }
                h hVar2 = eVar.C0;
                if (hVar2 == null) {
                    Intrinsics.l("dwVideoRequirementsProvider");
                    throw null;
                }
                q0 q0Var = eVar.R;
                String str2 = eVar.O;
                String str3 = eVar.n;
                String str4 = eVar.v;
                String str5 = eVar.w;
                String str6 = eVar.r;
                int i3 = eVar.t;
                DynamicWidgetConfig dynamicWidgetConfig3 = dynamicCreativeConfig.getDynamicWidgetConfig();
                dynamicWidgetConfig3.getClass();
                m1 m1Var3 = dynamicWidgetConfig3.getTemplatingConfig().get("bannerId");
                a1 a1Var2 = m1Var3 instanceof a1 ? (a1) m1Var3 : null;
                String strM2 = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var2 != null ? a1Var2.f25993d : null);
                DynamicWidgetAnalyticsData dynamicWidgetAnalyticsData = new DynamicWidgetAnalyticsData(i3, str2, str3, strM2 == null ? "" : strM2, str6, str4, str5, eVar.E.a(dynamicCreativeConfig), eVar.D ? eVar.Q0(null) : null);
                in.swiggy.android.analytics.interfaces.a aVar3 = eVar.p;
                in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar2 = eVar.p1;
                if (cVar2 == null) {
                    Intrinsics.l("lottiePlaceholderLoader");
                    throw null;
                }
                in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar4 = eVar.x1;
                if (aVar4 == null) {
                    Intrinsics.l("analyticsDelegator");
                    throw null;
                }
                dagger.a aVar5 = eVar.W;
                if (aVar5 == null) {
                    Intrinsics.l("dwRelativeImageUrlBuilder");
                    throw null;
                }
                Object obj3 = aVar5.get();
                obj3.getClass();
                in.swiggy.android.dynamicwidget.common.b bVar4 = (in.swiggy.android.dynamicwidget.common.b) obj3;
                IFeatureFlags iFeatureFlags = eVar.y1;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                i iVar2 = new i(dynamicWidgetConfig2, cVar, dVar, bVar4, bVar2, cVar2, aVar4, hVar2, q0Var, dynamicWidgetAnalyticsData, aVar3, dynamicCreativeViewModel$dynamicWidgetViewModel$2$vm$1, aVar2, bVar3, iFeatureFlags, new DynamicCreativeViewModel$dynamicWidgetViewModel$2$vm$2(1, eVar, e.class, "onDynamicWidgetContentLoaded", "onDynamicWidgetContentLoaded(Lcom/swiggy/android/dw/schema/model/v2/DynamicWidgetDataModel;)V", 0), eVar.F, eVar.G, new b(eVar, 1), new DynamicCreativeViewModel$dynamicWidgetViewModel$2$vm$3(0, eVar.T1, a.class, "wasPlaybackStartedByUser", "wasPlaybackStartedByUser()Z", 0), eVar.H, eVar.I);
                iVar2.init();
                return iVar2;
            case 1:
                e eVar2 = (e) obj;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar6 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str7 = eVar2.v;
                String str8 = eVar2.n;
                AnalyticsData analytics = eVar2.f58776k.getAnalytics();
                Map<String, String> extraData = analytics != null ? analytics.getExtraData() : null;
                aVar6.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str7, str8, extraData);
            case 2:
                IFeatureFlags iFeatureFlags2 = ((e) obj).y1;
                if (iFeatureFlags2 != null) {
                    return com.airbnb.lottie.compose.a.h(iFeatureFlags2, "android_dw_lottie_pause_resume_enabled", true);
                }
                Intrinsics.l("featureFlags");
                throw null;
            default:
                f fVar = (f) obj;
                in.swiggy.android.dynamicwidget.common.theme.b bVar5 = fVar.f58779a;
                com.google.android.exoplayer2.util.r rVar = bVar5.f47581a;
                SystemTheme systemTheme = bVar5.b;
                DynamicWidgetConfig dynamicWidgetConfig4 = fVar.f58780c;
                in.swiggy.android.commonsui.utils.dls.i iVar3 = fVar.f58781d;
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = BucketKey$BucketKeyValue.PASSIVE;
                iVar3.getClass();
                bucketKey$BucketKeyValue2.getClass();
                i iVar4 = new i(dynamicWidgetConfig4, new io.ktor.client.plugins.api.c(iVar3, bucketKey$BucketKeyValue2), fVar.f58782e, fVar.f58783f, fVar.f58784g, fVar.f58789l, fVar.f58790m, fVar.f58787j, fVar.p, fVar.q, fVar.f58788k, fVar.o, fVar.f58785h, fVar.f58786i, fVar.n, new DynamicWidgetBadge$vm$2$vm$1(1, fVar, f.class, "onLoaded", "onLoaded(Lcom/swiggy/android/dw/schema/model/v2/DynamicWidgetDataModel;)V", 0), rVar, systemTheme);
                iVar4.init();
                return iVar4;
        }
    }
}
