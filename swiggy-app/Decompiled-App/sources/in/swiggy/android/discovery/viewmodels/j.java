package in.swiggy.android.discovery.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarItem;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43265a;
    public final /* synthetic */ n b;

    public /* synthetic */ j(n nVar, int i2) {
        this.f43265a = i2;
        this.b = nVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CTA cta;
        in.swiggy.android.tejas.feature.listing.searchbar.model.b bVarB;
        List<String> listC;
        String strA;
        String strB;
        in.swiggy.android.feature.fingerprint.e eVar;
        BusinessLine businessLine;
        String str;
        String str2;
        String str3;
        CTA cta2;
        String link;
        int i2 = this.f43265a;
        String link2 = null;
        ArrayList arrayList = null;
        link2 = null;
        n nVar = this.b;
        switch (i2) {
            case 0:
                return new ObservableBoolean(nVar.o != BusinessLine.Instamart ? com.facebook.appevents.j.O(nVar.U3().getValue("xp_search_icon_left"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) : false);
            case 1:
                nVar.d4();
                return Unit.f87273a;
            case 2:
                String value = nVar.U3().getValue("android_instamart_wishlist_with_shopping_list_enabled");
                return Boolean.valueOf(value != null ? Boolean.parseBoolean(value) : false);
            case 3:
                if (nVar.H.b) {
                    nVar.d4();
                    if (!Intrinsics.e(nVar.E, "food-page")) {
                        nVar.V.invoke();
                        in.swiggy.android.discovery.usecases.e eVar2 = nVar.n;
                        if (eVar2 != null) {
                            SearchBarItem searchBarItem = (SearchBarItem) nVar.f43270e.e();
                            if (searchBarItem != null && (cta = searchBarItem.getCta()) != null) {
                                link2 = cta.getLink();
                            }
                            eVar2.f42807f.d(eVar2.f42807f.q(eVar2.f42808g, "auto-transition-event", "-", "-", link2 == null ? "" : link2));
                        }
                    }
                }
                return Unit.f87273a;
            case 4:
                String str4 = nVar.f43277l;
                BusinessLine businessLine2 = nVar.o;
                ObservableInt observableInt = nVar.G;
                in.swiggy.android.tejas.feature.listing.searchbar.model.a aVarO = str4 != null ? in.swiggy.android.feature.fingerprint.e.O(str4) : null;
                nVar.R = aVarO;
                if (aVarO == null) {
                    String str5 = nVar.f43271f;
                    try {
                        in.swiggy.android.commons.utils.a aVar = nVar.u;
                        if (aVar == null) {
                            Intrinsics.l("appBuildDetails");
                            throw null;
                        }
                        bVarB = m.f43268a[((in.swiggy.android.dependencyconfig.d) aVar).a().ordinal()] == 1 ? ((in.swiggy.android.tejas.feature.listing.searchbar.model.a) in.swiggy.android.tejas.commons.utils.a.a().a(str5, in.swiggy.android.tejas.feature.listing.searchbar.model.a.class)).getPlaceholderData() : (in.swiggy.android.tejas.feature.listing.searchbar.model.b) in.swiggy.android.tejas.commons.utils.a.a().a(str5, in.swiggy.android.tejas.feature.listing.searchbar.model.b.class);
                        bVarB.getClass();
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("DiscoverySearchViewModel", e2);
                        bVarB = new in.swiggy.android.tejas.feature.listing.searchbar.model.b(0);
                    }
                } else {
                    nVar.i4(Float.valueOf(aVarO.getHeight()));
                    in.swiggy.android.tejas.feature.listing.searchbar.model.a aVar2 = nVar.R;
                    aVar2.getClass();
                    bVarB = aVar2.getPlaceholderData();
                }
                j jVar = nVar.V;
                in.swiggy.android.dinersone.ui.scenes.a aVar3 = nVar.c4() ? nVar.U : null;
                in.swiggy.android.discovery.b gVar = nVar.f43276k ? new in.swiggy.dls.componentkit.searchbar.g(nVar.W, new in.swiggy.android.dls.a(nVar.X3().getString(in.swiggy.android.foodcommons.i.mic), nVar.X3().getString(in.swiggy.android.foodcommons.i.action_go_to_voice_search_content_description))) : in.swiggy.dls.componentkit.searchbar.f.b;
                in.swiggy.android.dls.a aVar4 = new in.swiggy.android.dls.a("", nVar.X3().getString(in.swiggy.android.foodcommons.i.open_search_page));
                SearchBarItem searchBarItem2 = nVar.K;
                if (searchBarItem2 == null || (listC = searchBarItem2.getTokens()) == null) {
                    listC = bVarB.getTokens();
                }
                SearchBarItem searchBarItem3 = nVar.K;
                if (searchBarItem3 == null || (strA = searchBarItem3.getInitialPlaceHolder()) == null) {
                    strA = bVarB.getInitialPlaceHolder();
                }
                SearchBarItem searchBarItem4 = nVar.K;
                if (searchBarItem4 == null || (strB = searchBarItem4.getStaticPlaceholder()) == null) {
                    strB = bVarB.getStaticPlaceholder();
                }
                in.swiggy.dls.componentkit.searchbar.hint.b bVarZ3 = nVar.Z3(strA, strB, listC);
                String value2 = nVar.U3().getValue("android_shopping_list_enabled");
                boolean z = value2 != null ? Boolean.parseBoolean(value2) : false;
                in.swiggy.dls.componentkit.searchbar.d dVar = in.swiggy.dls.componentkit.searchbar.d.b;
                if (z && businessLine2 == (businessLine = BusinessLine.Instamart) && (str = (String) nVar.X.getF87262a()) != null) {
                    int iS = (int) nVar.X3().s(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                    dagger.a aVar5 = nVar.B;
                    if (aVar5 == null) {
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    }
                    Object obj = aVar5.get();
                    obj.getClass();
                    in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c((in.swiggy.android.commonsui.utils.dls.i) obj, 0, false, null, false, 31);
                    dagger.a aVar6 = nVar.A;
                    if (aVar6 == null) {
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    }
                    Object obj2 = aVar6.get();
                    obj2.getClass();
                    eVar = new in.swiggy.dls.componentkit.searchbar.e(new in.swiggy.android.dls.imageloading.e(str, in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) obj2, businessLine, Integer.valueOf(iS), Integer.valueOf(iS), false, false, 930), gVarC));
                } else {
                    eVar = dVar;
                }
                in.swiggy.dls.componentkit.searchbar.a aVar7 = new in.swiggy.dls.componentkit.searchbar.a(jVar, gVar, aVar4, bVarZ3, aVar3, false, eVar, businessLine2.name(), true, !((Boolean) nVar.N.getF87262a()).booleanValue(), 32);
                if (nVar.F.b) {
                    observableInt.f(in.swiggy.android.commonsui.ui.f.grey_white);
                    observableInt.b();
                } else {
                    nVar.I.f(Integer.valueOf(nVar.X3().n(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.C(businessLine2))));
                    observableInt.f(in.swiggy.android.commonsui.ui.f.transparent);
                    observableInt.b();
                }
                return aVar7;
            case 5:
                in.swiggy.android.discovery.utils.cache.c cVar = new in.swiggy.android.discovery.utils.cache.c(2);
                Function1 function1 = nVar.p;
                c0 c0Var = nVar.D;
                if (c0Var != null) {
                    return new in.swiggy.android.pageconfigs.d(null, null, null, cVar, function1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, null, c0Var.c(), 7938);
                }
                Intrinsics.l("swiggyDataSourceHandler");
                throw null;
            case 6:
                BusinessLine businessLine3 = nVar.o;
                Map map = nVar.f43275j;
                BusinessLine businessLine4 = BusinessLine.Instamart;
                if (businessLine3 == businessLine4) {
                    HashMap map2 = new HashMap();
                    map2.put("screenName", nVar.E);
                    arrayList = new ArrayList();
                    arrayList.add(map2);
                }
                SearchBarItem searchBarItem5 = (SearchBarItem) nVar.f43270e.e();
                if (searchBarItem5 == null || (cta2 = searchBarItem5.getCta()) == null || (link = cta2.getLink()) == null) {
                    in.swiggy.android.tejas.feature.listing.searchbar.model.a aVar8 = nVar.R;
                    if (aVar8 != null) {
                        nVar.b4(aVar8.getSearchLink(), arrayList);
                    }
                } else {
                    nVar.b4(link, arrayList);
                }
                nVar.W3().k(new in.swiggy.android.analytics.attribution.b(nVar.E, (String) null, (String) null, "image_card", new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, "search_bar_widget", "image_card", null, null, (map == null || (str2 = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID)) == null) ? "null" : str2, (map == null || (str3 = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) == null) ? "null" : str3, null, null, null, 14751), 38));
                nVar.W3().d(nVar.V3(businessLine3 == businessLine4 ? "click-search" : "click-search-bar", "-"));
                return Unit.f87273a;
            case 7:
                nVar.W3().d(nVar.V3("click-voice-search-mic", "-"));
                HashMap map3 = new HashMap();
                map3.put("screenName", nVar.E);
                new ArrayList().add(map3);
                String value3 = nVar.U3().getValue("android_shopping_list_enabled");
                if ((value3 != null ? Boolean.parseBoolean(value3) : false) && nVar.o == BusinessLine.Instamart) {
                    nVar.W3().d(nVar.V3("click-easy-cart", "-"));
                    Function0 function0 = nVar.q;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else {
                    nVar.f43272g.invoke();
                }
                return Unit.f87273a;
            default:
                try {
                    String value4 = nVar.U3().getValue("im_shopping_list_icon_id");
                    return value4 == null ? "" : value4;
                } catch (Exception e3) {
                    in.swiggy.android.commons.utils.w.g("Error in parsing FullscreenLottieData : " + e3);
                    return null;
                }
        }
    }
}
