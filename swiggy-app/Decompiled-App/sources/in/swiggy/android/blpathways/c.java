package in.swiggy.android.blpathways;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.accounts.servicelines.o;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.usecases.u1;
import in.swiggy.android.food.pageviewmodels.s;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30531a;
    public final /* synthetic */ e b;

    public /* synthetic */ c(e eVar, int i2) {
        this.f30531a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f30531a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                e eVar2 = this.b;
                in.swiggy.android.commonsui.utils.dls.i iVar = eVar2.f30599a;
                in.swiggy.android.commonsui.utils.dls.j jVar = eVar2.b;
                BusinessLine businessLine = eVar2.f30600c;
                in.swiggy.android.commons.utils.contextservice.c cVar = eVar2.f30601d;
                BlPathwaysUseCase$viewModel$2$1 blPathwaysUseCase$viewModel$2$1 = new BlPathwaysUseCase$viewModel$2$1(1, eVar2, e.class, "onTabClick", "onTabClick(Lin/swiggy/android/blpathways/viewmodel/BlPathwaysItemViewModel;)V", 0);
                ArrayList arrayList = eVar2.f30606i;
                s sVar = eVar2.f30605h;
                return new in.swiggy.android.blpathways.viewmodel.f(iVar, jVar, businessLine, cVar, blPathwaysUseCase$viewModel$2$1, eVar2.f30604g, sVar, arrayList, eVar2.f30607j, eVar2.f30608k, eVar2.f30609l, eVar2.f30610m, eVar2.f30602e, eVar2.s, eVar2.t);
            case 1:
                return new in.swiggy.android.discovery.utils.j(new in.swiggy.android.pagination.d(eVar.f30606i, BusinessLine.Food, eVar.f30604g, eVar.f30605h, null), new com.mixpanel.android.util.b(eVar.f30607j), new u1(eVar.f30610m));
            case 2:
                String value = eVar.f30607j.getValue("enable_bl_pathways_ftue_config");
                if (value == null) {
                    value = "\n{\n  \"title\": \"Now, find your favourite\\nfood subcategories here\",\n  \"cta_text\": \"Okay, Got It!\",\n  \"lottie_url\": \"https://media-assets.swiggy.com/Food%20Pathways/Lottie%20cursor_webp.lottie\",\n  \"frequency\": 2,\n  \"enabled\": true\n}\n";
                }
                return (in.swiggy.android.blpathways.datamodel.d) m.t().a(value, in.swiggy.android.blpathways.datamodel.d.class);
            case 3:
                return in.swiggy.android.restaurantlistingpage.repeatitems.e.B(eVar.f30607j);
            case 4:
                Lazy lazy = eVar.A;
                return new in.swiggy.android.blpathways.tutorial.a(new in.swiggy.android.blpathways.tutorial.i(((in.swiggy.android.blpathways.datamodel.d) lazy.getF87262a()).getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String()), new in.swiggy.android.blpathways.tutorial.h(((in.swiggy.android.blpathways.datamodel.d) lazy.getF87262a()).getCtaText()), new in.swiggy.android.blpathways.tutorial.k(((in.swiggy.android.blpathways.datamodel.d) lazy.getF87262a()).getLottieUrl()));
            case 5:
                in.swiggy.android.commonsui.utils.dls.i iVar2 = eVar.f30599a;
                in.swiggy.android.commonsui.utils.dls.j jVar2 = eVar.b;
                BusinessLine businessLine2 = eVar.f30600c;
                in.swiggy.android.commons.utils.contextservice.c cVar2 = eVar.f30601d;
                ArrayList arrayList2 = eVar.f30606i;
                IFeatureFlags iFeatureFlags = eVar.f30607j;
                dagger.b bVar = eVar.f30608k;
                in.swiggy.android.cappingsdk.b bVar2 = eVar.f30609l;
                in.swiggy.android.mvvm.services.k kVar = eVar.f30602e;
                in.swiggy.android.blpathways.analytics.a aVar = eVar.s;
                b bVar3 = eVar.t;
                in.swiggy.android.analytics.thirdparty.moengage.a aVar2 = new in.swiggy.android.analytics.thirdparty.moengage.a(13);
                d dVar = new d(0);
                o oVar = new o(29);
                androidx.compose.animation.graphics.res.e eVar3 = new androidx.compose.animation.graphics.res.e(2);
                jVar2.getClass();
                businessLine2.getClass();
                arrayList2.getClass();
                iFeatureFlags.getClass();
                kVar.getClass();
                aVar.getClass();
                return new in.swiggy.android.blpathways.viewmodel.h(iVar2, jVar2, businessLine2, cVar2, aVar2, dVar, oVar, arrayList2, iFeatureFlags, bVar, bVar2, eVar3, kVar, aVar, bVar3);
            case 6:
                return new in.swiggy.android.blpathways.cache.d(eVar.f30600c, eVar.f30607j, new c(eVar, 7));
            default:
                ObservableArrayList observableArrayList = eVar.e().v;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : observableArrayList) {
                    if (obj instanceof in.swiggy.android.blpathways.viewmodel.c) {
                        arrayList3.add(obj);
                    }
                }
                return arrayList3;
        }
    }
}
