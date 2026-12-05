package in.swiggy.android.searchresults;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.assure.v1.x0;
import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.lottieloader.ScreenName;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService;
import in.swiggy.android.repositories.cart.services.MroCartContext;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.tejas.feature.menu.GuidedSearchFilter;
import in.swiggy.android.tejas.feature.search.request.srp.SrpGuidedFacetRequest;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuItem;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuItemEntity;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuStoreInfo;
import in.swiggy.android.tejas.im.inlinebanner.data.InlineBannerEntity;
import in.swiggy.android.tejas.im.oos.data.OutOfStockEntity;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;
import org.json.JSONException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class o0 extends in.swiggy.android.searchcommons.s implements in.swiggy.android.searchkit.g, in.swiggy.android.listingkit.handlers.a, in.swiggy.android.imCart.listeners.b, in.swiggy.android.giftingCartKit.interfaces.a {
    public final ArrayList A;
    public io.reactivex.d A0;
    public dagger.a A1;
    public LambdaSubscriber A2;
    public String A3;
    public final ObservableBoolean B;
    public final Lazy B2;
    public in.swiggy.android.logging.error.a B3;
    public final in.swiggy.android.pageconfigs.d C;
    public dagger.android.b C0;
    public Set C1;
    public final Lazy C2;
    public String C3;
    public final in.swiggy.android.clusterwidget.usecase.a D;
    public u1 D2;
    public boolean D3;
    public final c E;
    public boolean E2;
    public boolean E3;
    public final HashMap F;
    public String F2;
    public String F3;
    public final in.swiggy.android.feature.search.a0 G;
    public boolean G2;
    public boolean G3;
    public final n H;
    public u1 H2;
    public boolean H3;
    public final in.swiggy.android.feature.landing.viewmodel.k0 I;
    public long I2;
    public long I3;
    public final in.swiggy.android.smart_filters.j J;
    public String J2;
    public Long J3;
    public final in.swiggy.android.nux.databinding.a0 K;
    public String K2;
    public final in.swiggy.android.searchresults.guidedsearch.d K3;
    public final kotlin.jvm.functions.c L;
    public in.swiggy.android.feature.search.facets.f L2;
    public Boolean L3;
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a M;
    public in.swiggy.android.feature.search.facets.f M2;
    public final Lazy M3;
    public Map N;
    public List N2;
    public String N3;
    public ICartServiceProvider O;
    public final LinkedHashMap O2;
    public final HashMap O3;
    public IInstamartCartOperationsService P;
    public boolean P2;
    public in.swiggy.android.tejas.feature.listing.navigation.model.d P3;
    public IFoodCartMetadataService Q;
    public boolean Q2;
    public final Lazy Q3;
    public in.swiggy.android.tejas.feature.search.c R;
    public final boolean R2;
    public final Lazy R3;
    public in.swiggy.android.tejas.feature.landing.a S;
    public final boolean S2;
    public final Lazy S3;
    public in.swiggy.koordinates.compass.core.b T;
    public dagger.a T1;
    public final boolean T2;
    public final HashMap T3;
    public boolean U;
    public dagger.b U1;
    public final boolean U2;
    public boolean U3;
    public SharedPreferences V;
    public dagger.a V1;
    public final boolean V2;
    public final Lazy V3;
    public in.swiggy.android.repositories.interfaces.b W;
    public dagger.a W1;
    public final boolean W2;
    public final BusinessLine W3;
    public String X;
    public dagger.b X1;
    public final boolean X2;
    public String X3;
    public dagger.a Y;
    public dagger.b Y1;
    public final boolean Y2;
    public final LinkedHashMap Y3;
    public dagger.b Z;
    public Set Z1;
    public boolean Z2;
    public boolean Z3;
    public in.swiggy.android.discovery.trackers.b a2;
    public final boolean a3;
    public final HashMap a4;
    public in.swiggy.android.repositories.listing.d b2;
    public final ArrayList b3;
    public Function0 b4;
    public in.swiggy.android.listingkit.interfaces.k c0;
    public in.swiggy.android.apputils.bottombar.d c1;
    public dagger.a c2;
    public final ArrayList c3;
    public final q c4;
    public dagger.a d2;
    public final ArrayList d3;
    public in.swiggy.android.analytics.interfaces.a e1;
    public dagger.a e2;
    public ConsumerSingleObserver e3;
    public IFeatureFlags f2;
    public int f3;
    public in.swiggy.android.tejas.im.feature.g g1;
    public dagger.b g2;
    public int g3;
    public f h2;
    public int h3;
    public in.swiggy.android.widget.instamart.item.kit.dependencies.a i2;
    public int i3;
    public dagger.a j2;
    public Function1 j3;
    public in.swiggy.android.commonsui.exoplayerpool.c k2;
    public Function1 k3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.searchcommons.tabs.n f64090l;
    public dagger.a l2;
    public Function0 l3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.searchresults.categories.b f64091m;
    public dagger.a m2;
    public Function2 m3;
    public final in.swiggy.android.feature.search.facets.f n;
    public dagger.a n2;
    public String n3;
    public final in.swiggy.android.feature.search.facets.f o;
    public in.swiggy.android.mvvm.services.k o2;
    public String o3;
    public final r1 p;
    public dagger.a p0;
    public in.swiggy.android.cartkit.interfaces.a p1;
    public dagger.a p2;
    public String p3;
    public final in.swiggy.android.searchpagecommons.o q;
    public dagger.a q2;
    public boolean q3;
    public final com.bumptech.glide.manager.a r;
    public in.swiggy.android.smart_filters.g r2;
    public boolean r3;
    public final o s;
    public dagger.a s2;
    public String s3;
    public final SearchEntryPoint t;
    public in.swiggy.android.searchresults.aisearchloader.f t2;
    public Map t3;
    public final in.swiggy.android.feature.search.g0 u;
    public in.swiggy.android.searchresults.aisearchloader.g u2;
    public Map u3;
    public final in.swiggy.android.contextualtriggerkit.interfaces.a v;
    public in.swiggy.android.commonsui.utils.dls.j v2;
    public Map v3;
    public final Function1 w;
    public final Lazy w2;
    public Map w3;
    public final Function0 x;
    public in.swiggy.android.commons.utils.contextservice.c x1;
    public HighPriorityMetaData x2;
    public String x3;
    public final in.swiggy.android.imCart.y y;
    public in.swiggy.android.lottieloader.k y1;
    public dagger.a y2;
    public final String y3;
    public final boolean z;
    public LambdaSubscriber z2;
    public String z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(Function1 function1, in.swiggy.android.searchcommons.tabs.n nVar, in.swiggy.android.searchresults.categories.b bVar, in.swiggy.android.feature.search.facets.f fVar, in.swiggy.android.feature.search.facets.f fVar2, r1 r1Var, in.swiggy.android.searchpagecommons.o oVar, com.bumptech.glide.manager.a aVar, o oVar2, SearchEntryPoint searchEntryPoint, in.swiggy.android.feature.search.g0 g0Var, in.swiggy.android.contextualtriggerkit.interfaces.a aVar2, Function1 function2, Function0 function0, in.swiggy.android.imCart.y yVar, boolean z, ArrayList arrayList, ObservableBoolean observableBoolean, in.swiggy.android.pageconfigs.d dVar, in.swiggy.android.clusterwidget.usecase.a aVar3, c cVar, HashMap map, ThemeType themeType, in.swiggy.android.feature.search.a0 a0Var, n nVar2, in.swiggy.android.feature.landing.viewmodel.k0 k0Var, in.swiggy.android.smart_filters.j jVar, in.swiggy.android.nux.databinding.a0 a0Var2, kotlin.jvm.functions.c cVar2) {
        super(function1, themeType);
        nVar.getClass();
        bVar.getClass();
        r1Var.getClass();
        oVar.getClass();
        aVar.getClass();
        oVar2.getClass();
        aVar2.getClass();
        yVar.getClass();
        observableBoolean.getClass();
        dVar.getClass();
        aVar3.getClass();
        cVar.getClass();
        map.getClass();
        themeType.getClass();
        nVar2.getClass();
        k0Var.getClass();
        this.f64090l = nVar;
        this.f64091m = bVar;
        this.n = fVar;
        this.o = fVar2;
        this.p = r1Var;
        this.q = oVar;
        this.r = aVar;
        this.s = oVar2;
        this.t = searchEntryPoint;
        this.u = g0Var;
        this.v = aVar2;
        this.w = function2;
        this.x = function0;
        this.y = yVar;
        this.z = z;
        this.A = arrayList;
        this.B = observableBoolean;
        this.C = dVar;
        this.D = aVar3;
        this.E = cVar;
        this.F = map;
        this.G = a0Var;
        this.H = nVar2;
        this.I = k0Var;
        this.J = jVar;
        this.K = a0Var2;
        this.L = cVar2;
        this.N = kotlin.collections.p0.c();
        this.w2 = LazyKt.lazy(new q(this, 12));
        int i2 = 14;
        this.B2 = LazyKt.lazy(new q(this, i2));
        this.C2 = LazyKt.lazy(new in.swiggy.android.pnrscan_kit.l(28));
        this.F2 = "";
        this.N2 = kotlin.collections.z.c(MarketPlaces.FOOD.getMarketplace());
        this.O2 = new LinkedHashMap();
        int i3 = 0;
        int i4 = 1;
        boolean z2 = searchEntryPoint == SearchEntryPoint.DINEOUT;
        this.R2 = z2;
        boolean z3 = searchEntryPoint == SearchEntryPoint.EVENTS;
        this.S2 = z3;
        boolean z4 = searchEntryPoint == SearchEntryPoint.IRCTC_FOOD_SCREEN;
        this.T2 = z4;
        boolean z5 = searchEntryPoint == SearchEntryPoint.FOOD;
        this.U2 = z5;
        this.V2 = z5 || z4;
        boolean z6 = searchEntryPoint == SearchEntryPoint.INSTAMART;
        this.W2 = z6;
        this.X2 = searchEntryPoint == SearchEntryPoint.GIFTING;
        this.Y2 = searchEntryPoint == SearchEntryPoint.AIP_SEARCH;
        this.a3 = z6;
        this.b3 = new ArrayList();
        this.c3 = new ArrayList();
        this.d3 = new ArrayList();
        this.j3 = new in.swiggy.android.referral.c(17);
        this.k3 = new in.swiggy.android.referral.c(i2);
        this.l3 = n0.f64083a;
        this.n3 = "";
        this.o3 = "";
        this.p3 = "";
        this.s3 = "";
        this.y3 = androidx.compose.ui.unit.a.g();
        this.z3 = "";
        this.A3 = "";
        this.B3 = new in.swiggy.android.logging.error.a("", "", null);
        this.C3 = "";
        this.E3 = true;
        this.K3 = new in.swiggy.android.searchresults.guidedsearch.d();
        this.L3 = Boolean.FALSE;
        this.M3 = LazyKt.lazy(new q(this, i3));
        this.N3 = "";
        this.O3 = new HashMap();
        this.Q3 = LazyKt.lazy(new q(this, i4));
        this.R3 = LazyKt.lazy(new q(this, 2));
        this.S3 = LazyKt.lazy(new q(this, 3));
        this.T3 = new HashMap();
        this.V3 = LazyKt.lazy(new q(this, 5));
        this.W3 = z2 ? BusinessLine.Dineout : z3 ? BusinessLine.Events : z6 ? BusinessLine.Instamart : BusinessLine.Food;
        this.X3 = "";
        this.Y3 = new LinkedHashMap();
        oVar2.f64087e = new SearchResultVMProvider$1(2, this, o0.class, "handleSearchResult", "handleSearchResult(Ljava/lang/String;Lin/swiggy/android/searchkit/SearchResultHolder;)V", 0);
        oVar2.f64088f = new SearchResultVMProvider$2(0, this, o0.class, "showShimmerViewModel", "showShimmerViewModel(Z)V", 0);
        this.M = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
        this.a4 = new HashMap();
        this.b4 = new in.swiggy.android.pnrscan_kit.l(27);
        this.c4 = new q(this, 13);
    }

    public static List F4(HashMap map, List list) {
        String str;
        boolean selected;
        if (list == null) {
            return EmptyList.f87280a;
        }
        List<in.swiggy.android.tejas.feature.listing.facets.model.e> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        for (in.swiggy.android.tejas.feature.listing.facets.model.e eVar : list2) {
            List listE = eVar.e();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(listE, 10));
            Iterator it = listE.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) it.next();
                if (map != null) {
                    List list3 = (List) map.get(eVar.j());
                    selected = false;
                    if (list3 != null) {
                        Iterator it2 = list3.iterator();
                        int i2 = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                i2 = -1;
                                break;
                            }
                            if (Intrinsics.e(((Facet) it2.next()).getId(), dVar.a().getId())) {
                                break;
                            }
                            i2++;
                        }
                        selected = i2 != -1;
                    }
                } else {
                    selected = dVar.a().getSelected();
                }
                arrayList2.add(new in.swiggy.android.tejas.oldapi.models.listing.c(dVar.a().getTitle(), dVar.a().getId(), selected ? 1 : 0, 1, null));
            }
            int i3 = l0.b[eVar.r().ordinal()];
            if (i3 == 1) {
                in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                str = in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RADIO;
            } else if (i3 == 2) {
                in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                str = in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_CHECKBOX;
            } else {
                if (i3 != 3) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                str = in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE;
            }
            arrayList.add(new in.swiggy.android.tejas.oldapi.models.listing.b(eVar.k(), eVar.j(), arrayList2, str, 1, eVar.t(), Boolean.TRUE, Boolean.valueOf(eVar.b()), eVar.n()));
        }
        return arrayList;
    }

    public static boolean f5(in.swiggy.android.tejas.feature.listing.navigation.model.d dVar, String str) {
        Tab data;
        String id;
        List listE;
        if (dVar == null) {
            return Intrinsics.e(str, VoucherItemKt.DINEOUT);
        }
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB = dVar.b();
        TabEntity tabEntity = null;
        Object obj = null;
        tabEntity = null;
        if (cVarB != null && (listE = cVarB.e()) != null) {
            for (Object obj2 : listE) {
                if (((TabEntity) obj2).getData().isSelected()) {
                    obj = obj2;
                    break;
                }
            }
            tabEntity = (TabEntity) obj;
        }
        return (tabEntity == null || (data = tabEntity.getData()) == null || (id = data.getId()) == null || !id.equalsIgnoreCase(MarketPlaces.DINEOUT.getMarketplace().getBusinessLineId())) ? false : true;
    }

    public static boolean h5(in.swiggy.android.tejas.feature.listing.navigation.model.d dVar, String str) {
        in.swiggy.android.tejas.feature.listing.navigation.model.a aVarA;
        String strG;
        List listA;
        if (dVar == null) {
            return Intrinsics.e(str, OrderInfo.JOB_TYPE_INSTAMART);
        }
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB = dVar.b();
        in.swiggy.android.tejas.feature.listing.navigation.model.b bVar = null;
        Object obj = null;
        bVar = null;
        if (cVarB != null && (listA = cVarB.a()) != null) {
            for (Object obj2 : listA) {
                if (((in.swiggy.android.tejas.feature.listing.navigation.model.b) obj2).a().e()) {
                    obj = obj2;
                    break;
                }
            }
            bVar = (in.swiggy.android.tejas.feature.listing.navigation.model.b) obj;
        }
        return (bVar == null || (aVarA = bVar.a()) == null || (strG = aVarA.g()) == null || !strG.equalsIgnoreCase(OrderInfo.JOB_TYPE_INSTAMART)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x021b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0225  */
    /* JADX WARN: Code duplicated, block: B:162:0x0227  */
    /* JADX WARN: Code duplicated, block: B:164:0x022a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:169:0x0238  */
    /* JADX WARN: Code duplicated, block: B:172:0x023f  */
    /* JADX WARN: Code duplicated, block: B:175:0x024a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x025c  */
    /* JADX WARN: Code duplicated, block: B:182:0x0260  */
    /* JADX WARN: Code duplicated, block: B:183:0x0264  */
    /* JADX WARN: Code duplicated, block: B:187:0x0282  */
    /* JADX WARN: Code duplicated, block: B:197:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:200:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:201:0x02cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:205:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:206:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:209:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:212:0x0302  */
    /* JADX WARN: Code duplicated, block: B:214:0x0306 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:217:0x030b  */
    /* JADX WARN: Code duplicated, block: B:220:0x0316 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:223:0x031b  */
    /* JADX WARN: Code duplicated, block: B:226:0x0330 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:229:0x0335  */
    /* JADX WARN: Code duplicated, block: B:232:0x033a  */
    /* JADX WARN: Code duplicated, block: B:233:0x033c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:239:0x035e  */
    /* JADX WARN: Code duplicated, block: B:241:0x036b  */
    /* JADX WARN: Code duplicated, block: B:242:0x036d  */
    /* JADX WARN: Code duplicated, block: B:243:0x038e  */
    /* JADX WARN: Code duplicated, block: B:245:0x0394 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:248:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:250:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:252:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:254:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:257:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:259:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:262:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:264:0x0400  */
    /* JADX WARN: Code duplicated, block: B:288:0x0493 A[LOOP:0: B:286:0x048d->B:288:0x0493, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:291:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:297:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:300:0x0505  */
    /* JADX WARN: Code duplicated, block: B:301:0x0507  */
    /* JADX WARN: Code duplicated, block: B:305:0x0512  */
    /* JADX WARN: Code duplicated, block: B:308:0x0517  */
    /* JADX WARN: Code duplicated, block: B:310:0x0546  */
    /* JADX WARN: Code duplicated, block: B:311:0x0549  */
    /* JADX WARN: Code duplicated, block: B:313:0x055e  */
    /* JADX WARN: Code duplicated, block: B:315:0x0564  */
    /* JADX WARN: Code duplicated, block: B:316:0x0567  */
    /* JADX WARN: Code duplicated, block: B:318:0x0579  */
    /* JADX WARN: Code duplicated, block: B:320:0x057f  */
    /* JADX WARN: Code duplicated, block: B:321:0x0582  */
    /* JADX WARN: Code duplicated, block: B:324:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:325:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:328:0x05bd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:330:0x05cb A[PHI: r25 r26 r53 r56 r69 r70
  0x05cb: PHI (r25v12 java.lang.String) = (r7v19 java.lang.String), (r25v13 java.lang.String) binds: [B:352:0x06a3, B:329:0x05bf] A[DONT_GENERATE, DONT_INLINE]
  0x05cb: PHI (r26v8 double) = (r11v22 double), (r26v9 double) binds: [B:352:0x06a3, B:329:0x05bf] A[DONT_GENERATE, DONT_INLINE]
  0x05cb: PHI (r53v17 java.lang.Integer) = (r53v10 java.lang.Integer), (r53v18 java.lang.Integer) binds: [B:352:0x06a3, B:329:0x05bf] A[DONT_GENERATE, DONT_INLINE]
  0x05cb: PHI (r56v8 java.lang.String) = (r56v2 java.lang.String), (r56v9 java.lang.String) binds: [B:352:0x06a3, B:329:0x05bf] A[DONT_GENERATE, DONT_INLINE]
  0x05cb: PHI (r69v3 java.lang.String) = (r69v1 java.lang.String), (r69v4 java.lang.String) binds: [B:352:0x06a3, B:329:0x05bf] A[DONT_GENERATE, DONT_INLINE]
  0x05cb: PHI (r70v5 java.lang.String) = (r8v33 java.lang.String), (r70v6 java.lang.String) binds: [B:352:0x06a3, B:329:0x05bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:331:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:333:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:336:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:342:0x0622  */
    /* JADX WARN: Code duplicated, block: B:345:0x063d A[LOOP:3: B:343:0x0637->B:345:0x063d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:347:0x066e  */
    /* JADX WARN: Code duplicated, block: B:349:0x0674  */
    /* JADX WARN: Code duplicated, block: B:350:0x0699  */
    /* JADX WARN: Code duplicated, block: B:355:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:356:0x06af  */
    /* JADX WARN: Code duplicated, block: B:359:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:365:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:368:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:369:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:372:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:374:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:375:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:381:0x0704  */
    /* JADX WARN: Code duplicated, block: B:383:0x0707  */
    /* JADX WARN: Code duplicated, block: B:385:0x071a  */
    /* JADX WARN: Code duplicated, block: B:386:0x071c  */
    /* JADX WARN: Code duplicated, block: B:387:0x071e  */
    /* JADX WARN: Code duplicated, block: B:389:0x0731  */
    /* JADX WARN: Code duplicated, block: B:390:0x0733  */
    /* JADX WARN: Code duplicated, block: B:393:0x073e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:398:0x0747  */
    /* JADX WARN: Code duplicated, block: B:405:0x0760 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:410:0x0773  */
    /* JADX WARN: Code duplicated, block: B:412:0x0779  */
    /* JADX WARN: Code duplicated, block: B:415:0x0781  */
    /* JADX WARN: Code duplicated, block: B:417:0x0787  */
    /* JADX WARN: Code duplicated, block: B:420:0x0796  */
    /* JADX WARN: Code duplicated, block: B:422:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:424:0x0872  */
    /* JADX WARN: Code duplicated, block: B:426:0x087a  */
    /* JADX WARN: Code duplicated, block: B:428:0x0882  */
    /* JADX WARN: Code duplicated, block: B:430:0x0886  */
    /* JADX WARN: Code duplicated, block: B:433:0x088e A[PHI: r8
  0x088e: PHI (r8v19 java.lang.String) = (r8v13 java.lang.String), (r8v21 java.lang.String) binds: [B:435:0x0894, B:432:0x088c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:434:0x0892  */
    /* JADX WARN: Code duplicated, block: B:436:0x0896  */
    /* JADX WARN: Code duplicated, block: B:439:0x08bd  */
    /* JADX WARN: Code duplicated, block: B:444:0x08cb  */
    /* JADX WARN: Code duplicated, block: B:446:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:447:0x08d8  */
    /* JADX WARN: Code duplicated, block: B:450:0x091a  */
    /* JADX WARN: Code duplicated, block: B:453:0x0926  */
    /* JADX WARN: Code duplicated, block: B:455:0x092a  */
    /* JADX WARN: Code duplicated, block: B:456:0x0931  */
    /* JADX WARN: Code duplicated, block: B:458:0x093d  */
    /* JADX WARN: Code duplicated, block: B:459:0x0946  */
    /* JADX WARN: Code duplicated, block: B:461:0x0956  */
    /* JADX WARN: Code duplicated, block: B:463:0x0959  */
    /* JADX WARN: Code duplicated, block: B:466:0x0961  */
    /* JADX WARN: Code duplicated, block: B:469:0x0970  */
    /* JADX WARN: Code duplicated, block: B:472:0x09a6  */
    /* JADX WARN: Code duplicated, block: B:475:0x09ac  */
    /* JADX WARN: Code duplicated, block: B:479:0x09b8  */
    /* JADX WARN: Code duplicated, block: B:482:0x09c3  */
    /* JADX WARN: Code duplicated, block: B:485:0x0a34  */
    /* JADX WARN: Code duplicated, block: B:492:0x05fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:495:0x05e4 A[SYNTHETIC] */
    public static void j5(final o0 o0Var, String str, String str2, List list, String str3, Map map, String str4, boolean z, String str5, String str6, String str7, String str8, boolean z2, Map map2, String str9, boolean z3, Pair pair, Map map3, Boolean bool, Map map4, boolean z4, in.swiggy.android.widget.primaryfilters.b bVar, int i2) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        Long lValueOf;
        in.swiggy.android.searchresults.guidedsearch.d dVar;
        Long lValueOf2;
        in.swiggy.android.feature.search.facets.f fVar;
        boolean z10;
        String str10;
        in.swiggy.android.feature.search.facets.f fVar2;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        List list2;
        Object obj;
        List listC;
        LinkedHashMap linkedHashMap;
        ConsumerSingleObserver consumerSingleObserver;
        String str17;
        String str18;
        String str19;
        b bVar2;
        Map mapC;
        double d2;
        boolean z11;
        boolean z12;
        Object obj2;
        double d3;
        String string;
        String str20;
        List listL;
        in.swiggy.android.tejas.feature.search.request.srp.g gVar;
        String str21;
        in.swiggy.android.smart_filters.j jVar;
        in.swiggy.android.tejas.feature.common.a aVar;
        in.swiggy.android.tejas.feature.search.c cVar;
        io.reactivex.t tVarM;
        boolean z13;
        dagger.a aVar2;
        in.swiggy.android.instamart.repository.h hVar;
        double d4;
        double d5;
        StoreType storeType;
        String strF;
        StoreType storeType2;
        String strF2;
        String strC;
        String strJ;
        String str22;
        String strName;
        Long l2;
        Integer numValueOf;
        Pair pair2;
        ArrayList arrayList;
        String str23;
        Integer num;
        String str24;
        LinkedHashMap linkedHashMap2;
        Iterator it;
        Map.Entry entry;
        ArrayList arrayList2;
        Iterator it2;
        boolean z14;
        Boolean boolValueOf;
        String strEncode;
        ArrayList arrayList3;
        in.swiggy.android.tejas.feature.search.request.srp.a aVar3;
        dagger.a aVar4;
        boolean zA;
        boolean z15;
        boolean z16;
        int i3;
        Tab tab;
        String id;
        Tab tab2;
        String tabMetaInfo;
        String str25;
        List listE0;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        in.swiggy.android.mvvm.base.a aVar5;
        in.swiggy.android.searchresults.aisearchloader.g gVar2;
        o0 o0Var2 = o0Var;
        String str26 = str3;
        String str27 = (i2 & 2) != 0 ? "" : str2;
        Map map5 = (i2 & 32) != 0 ? null : map;
        String str28 = (i2 & 64) != 0 ? null : str4;
        boolean z21 = (i2 & 128) != 0 ? true : z;
        String str29 = (i2 & 256) != 0 ? null : str5;
        String str30 = (i2 & 512) != 0 ? null : str6;
        String str31 = (i2 & 1024) != 0 ? null : str7;
        String str32 = (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str8;
        boolean z22 = (i2 & 4096) != 0 ? false : z2;
        Map map6 = (i2 & 8192) != 0 ? null : map2;
        String str33 = (i2 & 16384) != 0 ? null : str9;
        boolean z23 = (i2 & MessageValidator.MAX_MESSAGE_LEN) == 0;
        boolean z24 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? false : z3;
        boolean z25 = (i2 & 131072) == 0;
        boolean z26 = (i2 & 262144) == 0;
        Pair pair3 = (i2 & 524288) != 0 ? null : pair;
        Map map7 = (i2 & 1048576) != 0 ? null : map3;
        Boolean bool2 = (i2 & 2097152) != 0 ? null : bool;
        Map map8 = (i2 & 4194304) != 0 ? null : map4;
        boolean z27 = (i2 & 8388608) == 0;
        boolean z28 = (i2 & 16777216) != 0 ? true : z4;
        in.swiggy.android.widget.primaryfilters.b bVar3 = (i2 & 33554432) != 0 ? null : bVar;
        o0Var2.getClass();
        str.getClass();
        str27.getClass();
        list.getClass();
        if (Intrinsics.e(bool2, Boolean.TRUE)) {
            o0Var2.G3 = true;
        }
        if (o0Var2.V2 && bool2 != null) {
            o0Var2.H3 = bool2.booleanValue();
        }
        o0Var2.w.invoke(b0.f63955e);
        in.swiggy.android.analytics.newrelic.b bVar4 = o0Var2.f63525f;
        if (bVar4 == null) {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
        in.swiggy.android.widget.primaryfilters.b bVar5 = bVar3;
        String str34 = str27;
        bVar4.f(o0Var2.V3().d(in.swiggy.android.analytics.b.firebase_page_load_trace, "search-pl-srp"));
        List listJ = kotlin.collections.a0.j(SearchEntryPoint.INSTAMART, SearchEntryPoint.DINEOUT);
        if (!z24 && o0Var2.E3 && o0Var2.T3() == FilterUiType.New && listJ.contains(o0Var2.t)) {
            o0Var2.w.invoke(new i0(null, -1));
        }
        boolean z29 = z25;
        if (o0Var2.E3 && !z29) {
            dagger.b bVar6 = o0Var2.g2;
            if (bVar6 == null) {
                Intrinsics.l("paginationDelegateMembersInjector");
                throw null;
            }
            bVar6.injectMembers(o0Var2.N4());
        }
        o0Var2.D3 = true;
        if (o0Var2.E3 && !z29) {
            o0Var2.w.invoke(new y(8));
        }
        if (o0Var2.E3) {
            o0Var2.w.invoke(new x(8));
        }
        o0Var2.o3 = str26;
        o0Var2.s3 = o0Var2.t == SearchEntryPoint.GIFTING ? "GIFTING" : str34;
        o0Var2.w3 = map6;
        o0Var2.x3 = str33;
        o0Var2.t3 = map5;
        Map map9 = map7;
        o0Var2.u3 = map9;
        Map map10 = map8;
        o0Var2.v3 = map10;
        o0Var2.p3 = str29;
        boolean z30 = z26;
        o0Var2.q3 = z30;
        o0Var2.r3 = z29;
        final long j2 = o0Var2.I3 + 1;
        o0Var2.I3 = j2;
        in.swiggy.android.widget.primaryfilters.b bVarI = bVar5 == null ? o0Var2.K3.i(o0Var2.f63529j) : bVar5;
        if (o0Var2.x5()) {
            z5 = z27;
            if (bVar5 == null && !z5 && !z24 && !z30 && !z23) {
            }
            if (!z28 && o0Var2.V2 && o0Var2.H3 && o0Var2.E3 && !z24 && !z29 && !z30) {
                z6 = z21;
                z7 = z29;
                z8 = com.facebook.appevents.j.O(o0Var2.E4().getValue("xp_food_ai_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                if (o0Var2.J3 != null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (!z8 && z9) {
                    o0Var2.q.y();
                }
                lValueOf = Long.valueOf(j2);
                if (!z8) {
                    lValueOf = null;
                }
                o0Var2.J3 = lValueOf;
                dVar = o0Var2.K3;
                if (!z5) {
                    dVar.b = null;
                }
                dVar.f64030c = bVarI;
                lValueOf2 = Long.valueOf(j2);
                if (!z5 && bVarI == null) {
                    lValueOf2 = null;
                }
                dVar.f64029a = lValueOf2;
                o0Var2.w.invoke(new f0(z5));
                if (z8) {
                    gVar2 = o0Var2.u2;
                    if (gVar2 == null) {
                        Intrinsics.l("aiSearchLoaderImagePreloader");
                        throw null;
                    }
                    gVar2.a();
                }
                o0Var2.F2 = str;
                ((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().f53999a = str;
                if (!o0Var2.E3 && o0Var2.W2 && com.google.android.play.core.splitinstall.l.z(o0Var2.E4()) && !z7 && !z24 && !o0Var2.a4.containsKey(str)) {
                    kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(o0Var2);
                    kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
                    kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new SearchResultVMProvider$makeIMAnimationsTextAPICall$1(o0Var2, str, null), 2);
                }
                in.swiggy.android.searchpagecommons.o oVar = o0Var2.q;
                String str35 = o0Var2.F2;
                oVar.s = true;
                oVar.V.f(str35);
                if (z8) {
                    o0Var2.q.w(true);
                } else if (z9) {
                    o0Var2.q.w(false);
                }
                o0Var2.W3().t(Integer.valueOf(o0Var2.U3()));
                o0Var2.N2 = list;
                fVar = o0Var2.n;
                z10 = !z24;
                fVar.E1(z10);
                if (z24) {
                    str10 = null;
                } else {
                    str10 = null;
                    fVar.D = null;
                }
                fVar2 = o0Var2.o;
                fVar2.E1(z10);
                if (!z24) {
                    fVar2.D = str10;
                }
                if (o0Var2.E3) {
                    boolean z31 = o0Var2.r3;
                    if (!z30 || z24) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    if (com.google.android.play.core.splitinstall.l.A(o0Var2.E4()) || (!z31 && !z17)) {
                        ((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().b = false;
                    }
                    boolean z32 = o0Var2.r3;
                    if (!z30 || z24) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (o0Var2.W2 || z32 || z18) {
                        z19 = false;
                    } else {
                        z19 = false;
                        ((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().f54001d = false;
                    }
                    o0Var2.Q2 = z19;
                    z20 = z19;
                    o0Var2.I2 = System.currentTimeMillis();
                    if (bVarI != 0) {
                        aVar5 = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(o0Var2.X3(null));
                        if (aVar5 != null) {
                            in.swiggy.android.mvvm.base.a[] aVarArr = new in.swiggy.android.mvvm.base.a[2];
                            aVarArr[z20 ? 1 : 0] = bVarI;
                            aVarArr[1] = aVar5;
                            in.swiggy.android.searchcommons.s.Z3(o0Var2, kotlin.collections.a0.j(aVarArr), 0, 0, null, 62);
                        }
                    } else {
                        o0Var2.h4(z10);
                    }
                    if (!z24 && !z5 && bVar5 == null) {
                        o0Var2.w.invoke(b0.f63954d);
                        o0Var2.w.invoke(b0.f63952a);
                    }
                }
                if (str30 != null) {
                    o0Var2.k3.invoke(str30);
                }
                if (str28 != null) {
                    o0Var2.J2 = str28;
                }
                if (str32 != null) {
                    o0Var2.K2 = str32;
                }
                Function2 function2 = (Function2) o0Var2.r.f15497c;
                Boolean bool3 = Boolean.FALSE;
                function2.invoke(bool3, bool3);
                str11 = o0Var2.s3;
                if (str11 == null) {
                    str12 = "";
                } else {
                    str12 = str11;
                }
                str13 = str33;
                str14 = o0Var2.J2;
                str15 = (String) o0Var2.l3.invoke();
                str16 = o0Var2.K2;
                list2 = o0Var2.N2;
                ((in.swiggy.android.searchcommons.g) o0Var2.K.b).c(new p(o0Var2, 3));
                o0Var2.B3 = new in.swiggy.android.logging.error.a(o0Var2.j(), o0Var2.A3);
                if (!o0Var2.R2 || o0Var2.S2) {
                    obj = null;
                    listC = kotlin.collections.z.c(MarketPlaces.DINEOUT.getMarketplace());
                } else {
                    if (o0Var2.T2) {
                        listE0 = kotlin.collections.z.c(MarketPlaces.FOOD.getMarketplace());
                    } else {
                        ArrayList arrayListL = kotlin.collections.a0.l(MarketPlaces.FOOD.getMarketplace());
                        in.swiggy.android.apputils.bottombar.d dVar2 = o0Var2.c1;
                        if (dVar2 == null) {
                            Intrinsics.l("dynamicBottomBarHelper");
                            throw null;
                        }
                        if (dVar2.g()) {
                            arrayListL.add(MarketPlaces.INSTAMART.getMarketplace());
                        }
                        in.swiggy.android.apputils.bottombar.d dVar3 = o0Var2.c1;
                        if (dVar3 == null) {
                            Intrinsics.l("dynamicBottomBarHelper");
                            throw null;
                        }
                        if (dVar3.f()) {
                            arrayListL.add(MarketPlaces.DINEOUT.getMarketplace());
                        }
                        listE0 = CollectionsKt.E0(arrayListL);
                    }
                    listC = listE0;
                    obj = null;
                }
                o0Var2.j3.invoke(obj);
                HashMap map11 = ((in.swiggy.android.smart_filters.f) o0Var2.R4().get()).b;
                linkedHashMap = new LinkedHashMap(kotlin.collections.o0.a(map11.size()));
                for (Map.Entry entry2 : map11.entrySet()) {
                    linkedHashMap.put(entry2.getKey(), CollectionsKt.G0((List) entry2.getValue()));
                }
                ((in.swiggy.android.smart_filters.f) o0Var2.R4().get()).a();
                if (map10 != null && !map10.isEmpty()) {
                    ((in.swiggy.android.smart_filters.f) o0Var2.R4().get()).b.putAll(linkedHashMap);
                }
                o0Var2.w.invoke(new h0(false));
                o0Var2.b4 = new in.swiggy.android.pnrscan_kit.l(26);
                consumerSingleObserver = o0Var2.e3;
                if (consumerSingleObserver != null) {
                    DisposableHelper.dispose(consumerSingleObserver);
                }
                o0Var2.H.d();
                ((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a();
                str17 = str29;
                if (o0Var2.W2) {
                    if (!z23 || o0Var2.y.G() == null) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    aVar2 = o0Var2.e2;
                    if (aVar2 == null) {
                        Intrinsics.l("instamartSearchRepository");
                        throw null;
                    }
                    Object obj3 = aVar2.get();
                    obj3.getClass();
                    hVar = (in.swiggy.android.instamart.repository.h) obj3;
                    d4 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) o0Var2.L4()).f85010f.getValue()).f84864a.f85061a;
                    d5 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) o0Var2.L4()).f85010f.getValue()).f84864a.b;
                    if (z13) {
                        strF = "";
                    } else {
                        Object obj4 = o0Var2.K4().get();
                        obj4.getClass();
                        storeType = StoreType.PRIMARY;
                        strF = ((in.swiggy.android.instamart.repository.k) obj4).f(storeType);
                        if (strF == null) {
                            strF = o0Var2.y4(storeType);
                        }
                    }
                    if (z13) {
                        strF2 = "";
                    } else {
                        in.swiggy.android.instamart.repository.k kVar = (in.swiggy.android.instamart.repository.k) o0Var2.K4().get();
                        storeType2 = StoreType.SECONDARY;
                        strF2 = kVar.f(storeType2);
                        if (strF2 == null) {
                            strF2 = o0Var2.y4(storeType2);
                        }
                    }
                    if (z13) {
                        strC = "";
                    } else {
                        strC = ((in.swiggy.android.instamart.repository.k) o0Var2.K4().get()).c();
                    }
                    strJ = o0Var2.j();
                    str22 = o0Var2.N4().f61615l;
                    strName = o0Var2.H4().name();
                    l2 = o0Var2.N4().f61616m;
                    if (l2 != null) {
                        numValueOf = Integer.valueOf((int) l2.longValue());
                    } else {
                        numValueOf = null;
                    }
                    pair2 = pair3;
                    try {
                        if (map5 == null || pair2 != null) {
                            arrayList = new ArrayList();
                            str23 = strC;
                            if (map5 != null) {
                                linkedHashMap2 = new LinkedHashMap();
                                for (Map.Entry entry3 : map5.entrySet()) {
                                    if (!((Collection) entry3.getValue()).isEmpty()) {
                                        linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                                        numValueOf = numValueOf;
                                        str17 = str17;
                                    }
                                }
                                num = numValueOf;
                                str24 = str17;
                                it = linkedHashMap2.entrySet().iterator();
                                while (it.hasNext()) {
                                    entry = (Map.Entry) it.next();
                                    arrayList2 = new ArrayList();
                                    it2 = ((Iterable) entry.getValue()).iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(new in.swiggy.android.tejas.feature.search.request.srp.c(((Facet) it2.next()).getValue()));
                                        it = it;
                                        entry = entry;
                                    }
                                    arrayList.add(new in.swiggy.android.tejas.feature.search.request.srp.b((String) entry.getKey(), arrayList2, null));
                                    it = it;
                                }
                            } else {
                                num = numValueOf;
                                str24 = str17;
                            }
                            if (pair2 != null) {
                                in.swiggy.android.tejas.feature.search.request.srp.f fVar3 = (in.swiggy.android.tejas.feature.search.request.srp.f) pair2.b;
                                arrayList.add(new in.swiggy.android.tejas.feature.search.request.srp.b((String) pair2.f87263a, null, new in.swiggy.android.tejas.feature.search.request.srp.f(fVar3.getMinValue(), fVar3.getMaxValue())));
                            }
                            if (arrayList.isEmpty()) {
                            }
                            if (o0Var2.H4() == IMPageType.PAGE_TYPE_INSTAMART_PRE_SEARCH_PAGE) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            boolValueOf = Boolean.valueOf(z14);
                            if (str26 == null) {
                                str26 = "";
                            }
                            strEncode = Uri.encode(str26);
                            arrayList3 = new ArrayList();
                            if (z6) {
                                arrayList3.add("AUGMENTATION_OPERATION_QUERY_SPELL_CORRECTION");
                            }
                            if (arrayList3.size() > 0) {
                                aVar3 = new in.swiggy.android.tejas.feature.search.request.srp.a(arrayList3);
                            } else {
                                aVar3 = null;
                            }
                            aVar4 = o0Var2.n2;
                            if (aVar4 != null) {
                                Intrinsics.l("searchParameterProvider");
                                throw null;
                            }
                            String strA = ((in.swiggy.android.tejas.feature.search.d) aVar4.get()).a().a();
                            zA = com.google.android.play.core.splitinstall.l.A(o0Var2.E4());
                            z15 = o0Var2.E3;
                            if (zA) {
                                if (z15 || o0Var2.r3 || o0Var2.q3 || z24) {
                                    z15 = false;
                                } else {
                                    z15 = true;
                                }
                            }
                            if (!z15) {
                                if (((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().f54000c) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                if ((!com.google.android.play.core.splitinstall.l.z(o0Var2.E4()) && !z16 && z15 && o0Var2.G3) || !(!com.google.android.play.core.splitinstall.l.z(o0Var2.E4()) || z16 || z15)) {
                                    i3 = 2;
                                } else if (com.google.android.play.core.splitinstall.l.z(o0Var2.E4()) || z16 || !z15) {
                                    i3 = 0;
                                } else {
                                    i3 = 1;
                                }
                            } else if (((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().b) {
                                i3 = 2;
                            } else {
                                i3 = 0;
                            }
                            Boolean boolValueOf2 = Boolean.valueOf(o0Var2.Q2);
                            tab = o0Var2.f64090l.v;
                            if (tab != null || (id = tab.getId()) == null) {
                                id = "";
                            }
                            tab2 = o0Var2.f64090l.v;
                            if (tab2 != null || (tabMetaInfo = tab2.getTabMetaInfo()) == null) {
                                tabMetaInfo = "";
                            }
                            in.swiggy.android.tejas.feature.search.request.srp.h hVar2 = new in.swiggy.android.tejas.feature.search.request.srp.h(id, tabMetaInfo);
                            if (com.google.android.play.core.splitinstall.l.C(o0Var2.E4())) {
                                str25 = o0Var2.F3;
                            } else {
                                str25 = null;
                            }
                            in.swiggy.android.tejas.feature.search.request.srp.e eVar2 = new in.swiggy.android.tejas.feature.search.request.srp.e(str, strName, num, arrayList, boolValueOf, str24, strEncode, aVar3, strA, i3, boolValueOf2, hVar2, str25);
                            String str36 = strF;
                            String str37 = str22;
                            kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarD = hVar.f54077a.d("search", String.valueOf(d4), String.valueOf(d5), str37, str36, strF2, str23, "search", strJ, eVar2);
                            hVar.f54078c.c("im_search", strJ, in.swiggy.android.widget.clustercard.di.a.k(new Pair[]{new Pair("lat", String.valueOf(d4)), new Pair("lng", String.valueOf(d5)), new Pair("offset", str37), new Pair("pod_id", str36), new Pair("sec_pod_id", strF2), new Pair("page_name", "search")}, null));
                            kotlinx.coroutines.flow.n nVarD = in.swiggy.android.tejas.r.d(in.swiggy.android.tejas.r.INSTANCE, gVarD, hVar.f54079d, hVar.f54078c, hVar.f54080e, hVar.f54081f, null, 66);
                            kotlinx.coroutines.reactive.a[] aVarArr2 = kotlinx.coroutines.reactive.g.f88202a;
                            tVarM = new io.reactivex.internal.operators.maybe.e(new kotlinx.coroutines.reactive.b(nVarD, kotlinx.coroutines.o0.b.plus(EmptyCoroutineContext.f87364a)), 5);
                            str21 = null;
                        } else {
                            str23 = strC;
                            num = numValueOf;
                            str24 = str17;
                            str22 = str22;
                            strF = strF;
                            d5 = d5;
                        }
                        strEncode = Uri.encode(str26);
                    } catch (Exception unused) {
                        strEncode = "";
                    }
                    arrayList = null;
                    if (o0Var2.H4() == IMPageType.PAGE_TYPE_INSTAMART_PRE_SEARCH_PAGE) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    boolValueOf = Boolean.valueOf(z14);
                    if (str26 == null) {
                        str26 = "";
                    }
                    arrayList3 = new ArrayList();
                    if (z6) {
                        arrayList3.add("AUGMENTATION_OPERATION_QUERY_SPELL_CORRECTION");
                    }
                    if (arrayList3.size() > 0) {
                        aVar3 = new in.swiggy.android.tejas.feature.search.request.srp.a(arrayList3);
                    } else {
                        aVar3 = null;
                    }
                    aVar4 = o0Var2.n2;
                    if (aVar4 != null) {
                        Intrinsics.l("searchParameterProvider");
                        throw null;
                    }
                    String strA2 = ((in.swiggy.android.tejas.feature.search.d) aVar4.get()).a().a();
                    zA = com.google.android.play.core.splitinstall.l.A(o0Var2.E4());
                    z15 = o0Var2.E3;
                    if (zA) {
                        if (z15) {
                            z15 = false;
                        } else {
                            z15 = false;
                        }
                    }
                    if (!z15) {
                        if (((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().f54000c) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if (!com.google.android.play.core.splitinstall.l.z(o0Var2.E4())) {
                            if (com.google.android.play.core.splitinstall.l.z(o0Var2.E4())) {
                                i3 = 0;
                            } else {
                                i3 = 0;
                            }
                        } else if (com.google.android.play.core.splitinstall.l.z(o0Var2.E4())) {
                            i3 = 0;
                        } else {
                            i3 = 0;
                        }
                    } else if (((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().b) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    Boolean boolValueOf3 = Boolean.valueOf(o0Var2.Q2);
                    tab = o0Var2.f64090l.v;
                    if (tab != null) {
                        id = "";
                    } else {
                        id = "";
                    }
                    tab2 = o0Var2.f64090l.v;
                    if (tab2 != null) {
                        tabMetaInfo = "";
                    } else {
                        tabMetaInfo = "";
                    }
                    in.swiggy.android.tejas.feature.search.request.srp.h hVar3 = new in.swiggy.android.tejas.feature.search.request.srp.h(id, tabMetaInfo);
                    if (com.google.android.play.core.splitinstall.l.C(o0Var2.E4())) {
                        str25 = o0Var2.F3;
                    } else {
                        str25 = null;
                    }
                    in.swiggy.android.tejas.feature.search.request.srp.e eVar3 = new in.swiggy.android.tejas.feature.search.request.srp.e(str, strName, num, arrayList, boolValueOf, str24, strEncode, aVar3, strA2, i3, boolValueOf3, hVar3, str25);
                    String str38 = strF;
                    String str39 = str22;
                    kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarD2 = hVar.f54077a.d("search", String.valueOf(d4), String.valueOf(d5), str39, str38, strF2, str23, "search", strJ, eVar3);
                    hVar.f54078c.c("im_search", strJ, in.swiggy.android.widget.clustercard.di.a.k(new Pair[]{new Pair("lat", String.valueOf(d4)), new Pair("lng", String.valueOf(d5)), new Pair("offset", str39), new Pair("pod_id", str38), new Pair("sec_pod_id", strF2), new Pair("page_name", "search")}, null));
                    kotlinx.coroutines.flow.n nVarD2 = in.swiggy.android.tejas.r.d(in.swiggy.android.tejas.r.INSTANCE, gVarD2, hVar.f54079d, hVar.f54078c, hVar.f54080e, hVar.f54081f, null, 66);
                    kotlinx.coroutines.reactive.a[] aVarArr3 = kotlinx.coroutines.reactive.g.f88202a;
                    tVarM = new io.reactivex.internal.operators.maybe.e(new kotlinx.coroutines.reactive.b(nVarD2, kotlinx.coroutines.o0.b.plus(EmptyCoroutineContext.f87364a)), 5);
                    str21 = null;
                } else {
                    if (o0Var2.T2 || str12.length() != 0) {
                        if (o0Var2.T2) {
                            str18 = null;
                            str19 = null;
                        }
                        Boolean bool4 = Boolean.TRUE;
                        String entryPointName = o0Var2.t.getEntryPointName();
                        boolean z33 = o0Var2.U;
                        in.swiggy.android.clusterwidget.usecase.a aVar6 = o0Var2.D;
                        list2.getClass();
                        listC.getClass();
                        in.swiggy.koordinates.core.e eVar4 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) o0Var2.L4()).f85010f.getValue()).f84864a;
                        if (map5 != null || map5.isEmpty()) {
                            bVar2 = (b) o0Var2.O2.get(str12);
                            if (bVar2 != null) {
                                mapC = bVar2.f63951a;
                            } else {
                                mapC = kotlin.collections.p0.c();
                            }
                        } else {
                            mapC = new LinkedHashMap();
                        }
                        String strC2 = aVar6.c(true);
                        String strB = aVar6.b(true);
                        String str40 = aVar6.f31295f;
                        aVar6.f31295f = str18;
                        double d6 = eVar4.f85061a;
                        d2 = eVar4.b;
                        String strS1 = o0Var2.s1();
                        String str41 = o0Var2.z3;
                        String str42 = str12;
                        z11 = o0Var2.U4().getBoolean("SWIGGY_DASH_AVAILABLE", false);
                        Map map12 = map6;
                        String str43 = o0Var2.y3;
                        if (o0Var2.R2) {
                            listL = kotlin.collections.z.c(VoucherItemKt.DINEOUT);
                        } else {
                            if (o0Var2.S2) {
                                listL = kotlin.collections.z.c("DINEOUT_EVENTS");
                            } else {
                                z12 = z11;
                                if (o0Var2.T2) {
                                    listL = kotlin.collections.a0.l(in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID, in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID);
                                    obj2 = VoucherItemKt.DINEOUT;
                                    d3 = d2;
                                } else {
                                    obj2 = VoucherItemKt.DINEOUT;
                                    d3 = d2;
                                    string = o0Var2.U4().getString("instamart_search_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                                    if (string == null) {
                                        str20 = "";
                                    } else {
                                        str20 = string;
                                    }
                                    if (com.facebook.appevents.j.O(str20, false) || !in.swiggy.android.accounts.utils.b.f29710f) {
                                        listL = EmptyList.f87280a;
                                    } else {
                                        listL = kotlin.collections.a0.l(in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID, in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID, OrderInfo.JOB_TYPE_INSTAMART);
                                    }
                                }
                            }
                            Object obj5 = obj2;
                            str21 = null;
                            List list3 = listL;
                            str12 = str42;
                            gVar = new in.swiggy.android.tejas.feature.search.request.srp.g(str, str12, d6, d3, strS1, str41, str3, null, z12, null, map5, str43, str14, str17, str19, bool4, list3, str31, str16, list2, listC, entryPointName, z22, map12, str13, in.swiggy.android.mxn.feature.filters.a.a(mapC), strB, strC2, str40, map9, map10, z33, o0Var2.H3, 512, 0);
                            o0Var2 = o0Var;
                            jVar = o0Var2.J;
                            if (jVar != null) {
                                jVar.r = gVar;
                            }
                            if (!o0Var2.R2 || str12.equals(obj5)) {
                                aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
                            } else {
                                aVar = null;
                            }
                            cVar = o0Var2.R;
                            if (cVar != null) {
                                Intrinsics.l("searchManager");
                                throw null;
                            }
                            tVarM = cVar.m(gVar, aVar);
                        }
                        z12 = z11;
                        obj2 = VoucherItemKt.DINEOUT;
                        d3 = d2;
                        Object obj6 = obj2;
                        str21 = null;
                        List list4 = listL;
                        str12 = str42;
                        gVar = new in.swiggy.android.tejas.feature.search.request.srp.g(str, str12, d6, d3, strS1, str41, str3, null, z12, null, map5, str43, str14, str17, str19, bool4, list4, str31, str16, list2, listC, entryPointName, z22, map12, str13, in.swiggy.android.mxn.feature.filters.a.a(mapC), strB, strC2, str40, map9, map10, z33, o0Var2.H3, 512, 0);
                        o0Var2 = o0Var;
                        jVar = o0Var2.J;
                        if (jVar != null) {
                            jVar.r = gVar;
                        }
                        if (o0Var2.R2) {
                            aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
                        } else {
                            aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
                        }
                        cVar = o0Var2.R;
                        if (cVar != null) {
                            Intrinsics.l("searchManager");
                            throw null;
                        }
                        tVarM = cVar.m(gVar, aVar);
                    } else {
                        str15 = "IRCTC";
                    }
                    str19 = str15;
                    str18 = null;
                    Boolean bool5 = Boolean.TRUE;
                    String entryPointName2 = o0Var2.t.getEntryPointName();
                    boolean z34 = o0Var2.U;
                    in.swiggy.android.clusterwidget.usecase.a aVar7 = o0Var2.D;
                    list2.getClass();
                    listC.getClass();
                    in.swiggy.koordinates.core.e eVar5 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) o0Var2.L4()).f85010f.getValue()).f84864a;
                    if (map5 != null) {
                        bVar2 = (b) o0Var2.O2.get(str12);
                        if (bVar2 != null) {
                            mapC = bVar2.f63951a;
                        } else {
                            mapC = kotlin.collections.p0.c();
                        }
                    } else {
                        bVar2 = (b) o0Var2.O2.get(str12);
                        if (bVar2 != null) {
                            mapC = bVar2.f63951a;
                        } else {
                            mapC = kotlin.collections.p0.c();
                        }
                    }
                    String strC3 = aVar7.c(true);
                    String strB2 = aVar7.b(true);
                    String str44 = aVar7.f31295f;
                    aVar7.f31295f = str18;
                    double d7 = eVar5.f85061a;
                    d2 = eVar5.b;
                    String strS2 = o0Var2.s1();
                    String str45 = o0Var2.z3;
                    String str46 = str12;
                    z11 = o0Var2.U4().getBoolean("SWIGGY_DASH_AVAILABLE", false);
                    Map map13 = map6;
                    String str47 = o0Var2.y3;
                    if (o0Var2.R2) {
                        listL = kotlin.collections.z.c(VoucherItemKt.DINEOUT);
                    } else {
                        if (o0Var2.S2) {
                            listL = kotlin.collections.z.c("DINEOUT_EVENTS");
                        } else {
                            z12 = z11;
                            if (o0Var2.T2) {
                                listL = kotlin.collections.a0.l(in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID, in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID);
                                obj2 = VoucherItemKt.DINEOUT;
                                d3 = d2;
                            } else {
                                obj2 = VoucherItemKt.DINEOUT;
                                d3 = d2;
                                string = o0Var2.U4().getString("instamart_search_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                                if (string == null) {
                                    str20 = "";
                                } else {
                                    str20 = string;
                                }
                                if (com.facebook.appevents.j.O(str20, false)) {
                                    listL = EmptyList.f87280a;
                                } else {
                                    listL = EmptyList.f87280a;
                                }
                            }
                        }
                        Object obj7 = obj2;
                        str21 = null;
                        List list5 = listL;
                        str12 = str46;
                        gVar = new in.swiggy.android.tejas.feature.search.request.srp.g(str, str12, d7, d3, strS2, str45, str3, null, z12, null, map5, str47, str14, str17, str19, bool5, list5, str31, str16, list2, listC, entryPointName2, z22, map13, str13, in.swiggy.android.mxn.feature.filters.a.a(mapC), strB2, strC3, str44, map9, map10, z34, o0Var2.H3, 512, 0);
                        o0Var2 = o0Var;
                        jVar = o0Var2.J;
                        if (jVar != null) {
                            jVar.r = gVar;
                        }
                        if (o0Var2.R2) {
                            aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
                        } else {
                            aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
                        }
                        cVar = o0Var2.R;
                        if (cVar != null) {
                            Intrinsics.l("searchManager");
                            throw null;
                        }
                        tVarM = cVar.m(gVar, aVar);
                    }
                    z12 = z11;
                    obj2 = VoucherItemKt.DINEOUT;
                    d3 = d2;
                    Object obj8 = obj2;
                    str21 = null;
                    List list6 = listL;
                    str12 = str46;
                    gVar = new in.swiggy.android.tejas.feature.search.request.srp.g(str, str12, d7, d3, strS2, str45, str3, null, z12, null, map5, str47, str14, str17, str19, bool5, list6, str31, str16, list2, listC, entryPointName2, z22, map13, str13, in.swiggy.android.mxn.feature.filters.a.a(mapC), strB2, strC3, str44, map9, map10, z34, o0Var2.H3, 512, 0);
                    o0Var2 = o0Var;
                    jVar = o0Var2.J;
                    if (jVar != null) {
                        jVar.r = gVar;
                    }
                    if (o0Var2.R2) {
                        aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
                    } else {
                        aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
                    }
                    cVar = o0Var2.R;
                    if (cVar != null) {
                        Intrinsics.l("searchManager");
                        throw null;
                    }
                    tVarM = cVar.m(gVar, aVar);
                }
                int i4 = 2;
                final String str48 = str12;
                final boolean z35 = z8;
                io.reactivex.internal.operators.single.a aVar8 = new io.reactivex.internal.operators.single.a(new io.reactivex.internal.operators.single.d(new io.reactivex.internal.operators.single.b(tVarM, new s(i4, new t(o0Var2, str12, str, str21, z23)), i4).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0), new io.reactivex.functions.a() { // from class: in.swiggy.android.searchresults.u
                    @Override // io.reactivex.functions.a
                    public final void run() {
                        Long l3;
                        o0 o0Var3 = o0Var;
                        long j3 = o0Var3.I3;
                        in.swiggy.android.searchpagecommons.o oVar2 = o0Var3.q;
                        Function1 function1 = o0Var3.w;
                        long j4 = j2;
                        if (j4 != j3) {
                            return;
                        }
                        o0Var3.B.f(true);
                        boolean zF5 = o0.f5(o0Var3.P3, str48);
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        if (zF5) {
                            linkedHashMap3.put("isDineoutTabSelected", Boolean.valueOf(zF5));
                        }
                        linkedHashMap3.put("searchEntryPoint", o0Var3.t.name());
                        String str49 = o0Var3.F3;
                        if (str49 != null && str49.length() != 0) {
                            linkedHashMap3.put("widget_pagination_enabled", "True");
                        }
                        o0Var3.S3("search-pl-srp", linkedHashMap3);
                        o0Var3.D3 = false;
                        function1.invoke(new f0(false));
                        function1.invoke(new x(0));
                        boolean z36 = z35;
                        if (z36 && (l3 = o0Var3.J3) != null && l3.longValue() == j4) {
                            oVar2.y();
                            o0Var3.J3 = null;
                            oVar2.w(false);
                        } else if (!z36) {
                            oVar2.A();
                        }
                        dagger.a aVar9 = o0Var3.s2;
                        if (aVar9 == null) {
                            Intrinsics.l("filterSuggestionsViewModel");
                            throw null;
                        }
                        ((in.swiggy.android.smart_filters.localsearch.c) aVar9.get()).R3();
                        function1.invoke(b0.f63953c);
                    }
                }, 0);
                int i5 = 4;
                ConsumerSingleObserver consumerSingleObserver2 = new ConsumerSingleObserver(new s(3, new v(j2, o0Var, str48, str)), new s(i5, new androidx.compose.foundation.lazy.layout.c0(j2, o0Var, i5)));
                aVar8.c(consumerSingleObserver2);
                o0Var.e3 = consumerSingleObserver2;
            }
            z6 = z21;
            z7 = z29;
            if (o0Var2.J3 != null) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (!z8) {
                o0Var2.q.y();
            }
            lValueOf = Long.valueOf(j2);
            if (!z8) {
                lValueOf = null;
            }
            o0Var2.J3 = lValueOf;
            dVar = o0Var2.K3;
            if (!z5) {
                dVar.b = null;
            }
            dVar.f64030c = bVarI;
            lValueOf2 = Long.valueOf(j2);
            if (!z5) {
                lValueOf2 = null;
            }
            dVar.f64029a = lValueOf2;
            o0Var2.w.invoke(new f0(z5));
            if (z8) {
                gVar2 = o0Var2.u2;
                if (gVar2 == null) {
                    Intrinsics.l("aiSearchLoaderImagePreloader");
                    throw null;
                }
                gVar2.a();
            }
            o0Var2.F2 = str;
            ((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().f53999a = str;
            if (!o0Var2.E3) {
            }
            in.swiggy.android.searchpagecommons.o oVar2 = o0Var2.q;
            String str310 = o0Var2.F2;
            oVar2.s = true;
            oVar2.V.f(str310);
            if (z8) {
                o0Var2.q.w(true);
            } else if (z9) {
                o0Var2.q.w(false);
            }
            o0Var2.W3().t(Integer.valueOf(o0Var2.U3()));
            o0Var2.N2 = list;
            fVar = o0Var2.n;
            z10 = !z24;
            fVar.E1(z10);
            if (z24) {
                str10 = null;
                fVar.D = null;
            } else {
                str10 = null;
            }
            fVar2 = o0Var2.o;
            fVar2.E1(z10);
            if (!z24) {
                fVar2.D = str10;
            }
            if (o0Var2.E3) {
                boolean z36 = o0Var2.r3;
                if (z30) {
                    z17 = true;
                } else {
                    z17 = true;
                }
                if (com.google.android.play.core.splitinstall.l.A(o0Var2.E4())) {
                    ((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().b = false;
                } else {
                    ((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().b = false;
                }
                boolean z37 = o0Var2.r3;
                if (z30) {
                    z18 = true;
                } else {
                    z18 = true;
                }
                if (o0Var2.W2) {
                    z19 = false;
                } else {
                    z19 = false;
                    ((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().f54001d = false;
                }
                o0Var2.Q2 = z19;
                z20 = z19;
                o0Var2.I2 = System.currentTimeMillis();
                if (bVarI != 0) {
                    aVar5 = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(o0Var2.X3(null));
                    if (aVar5 != null) {
                        in.swiggy.android.mvvm.base.a[] aVarArr4 = new in.swiggy.android.mvvm.base.a[2];
                        aVarArr4[z20 ? 1 : 0] = bVarI;
                        aVarArr4[1] = aVar5;
                        in.swiggy.android.searchcommons.s.Z3(o0Var2, kotlin.collections.a0.j(aVarArr4), 0, 0, null, 62);
                    }
                } else {
                    o0Var2.h4(z10);
                }
                if (!z24) {
                    o0Var2.w.invoke(b0.f63954d);
                    o0Var2.w.invoke(b0.f63952a);
                }
            }
            if (str30 != null) {
                o0Var2.k3.invoke(str30);
            }
            if (str28 != null) {
                o0Var2.J2 = str28;
            }
            if (str32 != null) {
                o0Var2.K2 = str32;
            }
            Function2 function3 = (Function2) o0Var2.r.f15497c;
            Boolean bool6 = Boolean.FALSE;
            function3.invoke(bool6, bool6);
            str11 = o0Var2.s3;
            if (str11 == null) {
                str12 = "";
            } else {
                str12 = str11;
            }
            str13 = str33;
            str14 = o0Var2.J2;
            str15 = (String) o0Var2.l3.invoke();
            str16 = o0Var2.K2;
            list2 = o0Var2.N2;
            ((in.swiggy.android.searchcommons.g) o0Var2.K.b).c(new p(o0Var2, 3));
            o0Var2.B3 = new in.swiggy.android.logging.error.a(o0Var2.j(), o0Var2.A3);
            if (o0Var2.R2) {
                obj = null;
                listC = kotlin.collections.z.c(MarketPlaces.DINEOUT.getMarketplace());
            } else {
                obj = null;
                listC = kotlin.collections.z.c(MarketPlaces.DINEOUT.getMarketplace());
            }
            o0Var2.j3.invoke(obj);
            HashMap map14 = ((in.swiggy.android.smart_filters.f) o0Var2.R4().get()).b;
            linkedHashMap = new LinkedHashMap(kotlin.collections.o0.a(map14.size()));
            while (r6.hasNext()) {
                linkedHashMap.put(entry2.getKey(), CollectionsKt.G0((List) entry2.getValue()));
            }
            ((in.swiggy.android.smart_filters.f) o0Var2.R4().get()).a();
            if (map10 != null) {
                ((in.swiggy.android.smart_filters.f) o0Var2.R4().get()).b.putAll(linkedHashMap);
            }
            o0Var2.w.invoke(new h0(false));
            o0Var2.b4 = new in.swiggy.android.pnrscan_kit.l(26);
            consumerSingleObserver = o0Var2.e3;
            if (consumerSingleObserver != null) {
                DisposableHelper.dispose(consumerSingleObserver);
            }
            o0Var2.H.d();
            ((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a();
            str17 = str29;
            if (o0Var2.W2) {
                if (z23) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                aVar2 = o0Var2.e2;
                if (aVar2 == null) {
                    Intrinsics.l("instamartSearchRepository");
                    throw null;
                }
                Object obj9 = aVar2.get();
                obj9.getClass();
                hVar = (in.swiggy.android.instamart.repository.h) obj9;
                d4 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) o0Var2.L4()).f85010f.getValue()).f84864a.f85061a;
                d5 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) o0Var2.L4()).f85010f.getValue()).f84864a.b;
                if (z13) {
                    strF = "";
                } else {
                    Object obj10 = o0Var2.K4().get();
                    obj10.getClass();
                    storeType = StoreType.PRIMARY;
                    strF = ((in.swiggy.android.instamart.repository.k) obj10).f(storeType);
                    if (strF == null) {
                        strF = o0Var2.y4(storeType);
                    }
                }
                if (z13) {
                    strF2 = "";
                } else {
                    in.swiggy.android.instamart.repository.k kVar2 = (in.swiggy.android.instamart.repository.k) o0Var2.K4().get();
                    storeType2 = StoreType.SECONDARY;
                    strF2 = kVar2.f(storeType2);
                    if (strF2 == null) {
                        strF2 = o0Var2.y4(storeType2);
                    }
                }
                if (z13) {
                    strC = "";
                } else {
                    strC = ((in.swiggy.android.instamart.repository.k) o0Var2.K4().get()).c();
                }
                strJ = o0Var2.j();
                str22 = o0Var2.N4().f61615l;
                strName = o0Var2.H4().name();
                l2 = o0Var2.N4().f61616m;
                if (l2 != null) {
                    numValueOf = Integer.valueOf((int) l2.longValue());
                } else {
                    numValueOf = null;
                }
                pair2 = pair3;
                if (map5 == null) {
                    arrayList = new ArrayList();
                    str23 = strC;
                    if (map5 != null) {
                        linkedHashMap2 = new LinkedHashMap();
                        while (r13.hasNext()) {
                            if (!((Collection) entry3.getValue()).isEmpty()) {
                                linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                                numValueOf = numValueOf;
                                str17 = str17;
                            }
                        }
                        num = numValueOf;
                        str24 = str17;
                        it = linkedHashMap2.entrySet().iterator();
                        while (it.hasNext()) {
                            entry = (Map.Entry) it.next();
                            arrayList2 = new ArrayList();
                            it2 = ((Iterable) entry.getValue()).iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(new in.swiggy.android.tejas.feature.search.request.srp.c(((Facet) it2.next()).getValue()));
                                it = it;
                                entry = entry;
                            }
                            arrayList.add(new in.swiggy.android.tejas.feature.search.request.srp.b((String) entry.getKey(), arrayList2, null));
                            it = it;
                        }
                    } else {
                        num = numValueOf;
                        str24 = str17;
                    }
                    if (pair2 != null) {
                        in.swiggy.android.tejas.feature.search.request.srp.f fVar4 = (in.swiggy.android.tejas.feature.search.request.srp.f) pair2.b;
                        arrayList.add(new in.swiggy.android.tejas.feature.search.request.srp.b((String) pair2.f87263a, null, new in.swiggy.android.tejas.feature.search.request.srp.f(fVar4.getMinValue(), fVar4.getMaxValue())));
                    }
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                } else {
                    arrayList = new ArrayList();
                    str23 = strC;
                    if (map5 != null) {
                        linkedHashMap2 = new LinkedHashMap();
                        while (r13.hasNext()) {
                            if (!((Collection) entry3.getValue()).isEmpty()) {
                                linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                                numValueOf = numValueOf;
                                str17 = str17;
                            }
                        }
                        num = numValueOf;
                        str24 = str17;
                        it = linkedHashMap2.entrySet().iterator();
                        while (it.hasNext()) {
                            entry = (Map.Entry) it.next();
                            arrayList2 = new ArrayList();
                            it2 = ((Iterable) entry.getValue()).iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(new in.swiggy.android.tejas.feature.search.request.srp.c(((Facet) it2.next()).getValue()));
                                it = it;
                                entry = entry;
                            }
                            arrayList.add(new in.swiggy.android.tejas.feature.search.request.srp.b((String) entry.getKey(), arrayList2, null));
                            it = it;
                        }
                    } else {
                        num = numValueOf;
                        str24 = str17;
                    }
                    if (pair2 != null) {
                        in.swiggy.android.tejas.feature.search.request.srp.f fVar5 = (in.swiggy.android.tejas.feature.search.request.srp.f) pair2.b;
                        arrayList.add(new in.swiggy.android.tejas.feature.search.request.srp.b((String) pair2.f87263a, null, new in.swiggy.android.tejas.feature.search.request.srp.f(fVar5.getMinValue(), fVar5.getMaxValue())));
                    }
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                }
                if (o0Var2.H4() == IMPageType.PAGE_TYPE_INSTAMART_PRE_SEARCH_PAGE) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolValueOf = Boolean.valueOf(z14);
                if (str26 == null) {
                    str26 = "";
                }
                strEncode = Uri.encode(str26);
                arrayList3 = new ArrayList();
                if (z6) {
                    arrayList3.add("AUGMENTATION_OPERATION_QUERY_SPELL_CORRECTION");
                }
                if (arrayList3.size() > 0) {
                    aVar3 = new in.swiggy.android.tejas.feature.search.request.srp.a(arrayList3);
                } else {
                    aVar3 = null;
                }
                aVar4 = o0Var2.n2;
                if (aVar4 != null) {
                    Intrinsics.l("searchParameterProvider");
                    throw null;
                }
                String strA3 = ((in.swiggy.android.tejas.feature.search.d) aVar4.get()).a().a();
                zA = com.google.android.play.core.splitinstall.l.A(o0Var2.E4());
                z15 = o0Var2.E3;
                if (zA) {
                    if (z15) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                }
                if (!z15) {
                    if (((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().f54000c) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (!com.google.android.play.core.splitinstall.l.z(o0Var2.E4())) {
                        if (com.google.android.play.core.splitinstall.l.z(o0Var2.E4())) {
                            i3 = 0;
                        } else {
                            i3 = 0;
                        }
                    } else if (com.google.android.play.core.splitinstall.l.z(o0Var2.E4())) {
                        i3 = 0;
                    } else {
                        i3 = 0;
                    }
                } else if (((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().b) {
                    i3 = 2;
                } else {
                    i3 = 0;
                }
                Boolean boolValueOf4 = Boolean.valueOf(o0Var2.Q2);
                tab = o0Var2.f64090l.v;
                if (tab != null) {
                    id = "";
                } else {
                    id = "";
                }
                tab2 = o0Var2.f64090l.v;
                if (tab2 != null) {
                    tabMetaInfo = "";
                } else {
                    tabMetaInfo = "";
                }
                in.swiggy.android.tejas.feature.search.request.srp.h hVar4 = new in.swiggy.android.tejas.feature.search.request.srp.h(id, tabMetaInfo);
                if (com.google.android.play.core.splitinstall.l.C(o0Var2.E4())) {
                    str25 = o0Var2.F3;
                } else {
                    str25 = null;
                }
                in.swiggy.android.tejas.feature.search.request.srp.e eVar6 = new in.swiggy.android.tejas.feature.search.request.srp.e(str, strName, num, arrayList, boolValueOf, str24, strEncode, aVar3, strA3, i3, boolValueOf4, hVar4, str25);
                String str311 = strF;
                String str312 = str22;
                kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarD3 = hVar.f54077a.d("search", String.valueOf(d4), String.valueOf(d5), str312, str311, strF2, str23, "search", strJ, eVar6);
                hVar.f54078c.c("im_search", strJ, in.swiggy.android.widget.clustercard.di.a.k(new Pair[]{new Pair("lat", String.valueOf(d4)), new Pair("lng", String.valueOf(d5)), new Pair("offset", str312), new Pair("pod_id", str311), new Pair("sec_pod_id", strF2), new Pair("page_name", "search")}, null));
                kotlinx.coroutines.flow.n nVarD3 = in.swiggy.android.tejas.r.d(in.swiggy.android.tejas.r.INSTANCE, gVarD3, hVar.f54079d, hVar.f54078c, hVar.f54080e, hVar.f54081f, null, 66);
                kotlinx.coroutines.reactive.a[] aVarArr5 = kotlinx.coroutines.reactive.g.f88202a;
                tVarM = new io.reactivex.internal.operators.maybe.e(new kotlinx.coroutines.reactive.b(nVarD3, kotlinx.coroutines.o0.b.plus(EmptyCoroutineContext.f87364a)), 5);
                str21 = null;
            } else {
                if (o0Var2.T2) {
                    if (o0Var2.T2) {
                        str18 = null;
                        str19 = null;
                    } else {
                        str19 = str15;
                        str18 = null;
                    }
                } else if (o0Var2.T2) {
                    str18 = null;
                    str19 = null;
                } else {
                    str19 = str15;
                    str18 = null;
                }
                Boolean bool7 = Boolean.TRUE;
                String entryPointName3 = o0Var2.t.getEntryPointName();
                boolean z38 = o0Var2.U;
                in.swiggy.android.clusterwidget.usecase.a aVar9 = o0Var2.D;
                list2.getClass();
                listC.getClass();
                in.swiggy.koordinates.core.e eVar7 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) o0Var2.L4()).f85010f.getValue()).f84864a;
                if (map5 != null) {
                    bVar2 = (b) o0Var2.O2.get(str12);
                    if (bVar2 != null) {
                        mapC = bVar2.f63951a;
                    } else {
                        mapC = kotlin.collections.p0.c();
                    }
                } else {
                    bVar2 = (b) o0Var2.O2.get(str12);
                    if (bVar2 != null) {
                        mapC = bVar2.f63951a;
                    } else {
                        mapC = kotlin.collections.p0.c();
                    }
                }
                String strC4 = aVar9.c(true);
                String strB3 = aVar9.b(true);
                String str49 = aVar9.f31295f;
                aVar9.f31295f = str18;
                double d8 = eVar7.f85061a;
                d2 = eVar7.b;
                String strS3 = o0Var2.s1();
                String str410 = o0Var2.z3;
                String str411 = str12;
                z11 = o0Var2.U4().getBoolean("SWIGGY_DASH_AVAILABLE", false);
                Map map15 = map6;
                String str412 = o0Var2.y3;
                if (o0Var2.R2) {
                    listL = kotlin.collections.z.c(VoucherItemKt.DINEOUT);
                } else {
                    if (o0Var2.S2) {
                        listL = kotlin.collections.z.c("DINEOUT_EVENTS");
                    } else {
                        z12 = z11;
                        if (o0Var2.T2) {
                            listL = kotlin.collections.a0.l(in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID, in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID);
                            obj2 = VoucherItemKt.DINEOUT;
                            d3 = d2;
                        } else {
                            obj2 = VoucherItemKt.DINEOUT;
                            d3 = d2;
                            string = o0Var2.U4().getString("instamart_search_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                            if (string == null) {
                                str20 = "";
                            } else {
                                str20 = string;
                            }
                            if (com.facebook.appevents.j.O(str20, false)) {
                                listL = EmptyList.f87280a;
                            } else {
                                listL = EmptyList.f87280a;
                            }
                        }
                    }
                    Object obj11 = obj2;
                    str21 = null;
                    List list7 = listL;
                    str12 = str411;
                    gVar = new in.swiggy.android.tejas.feature.search.request.srp.g(str, str12, d8, d3, strS3, str410, str3, null, z12, null, map5, str412, str14, str17, str19, bool7, list7, str31, str16, list2, listC, entryPointName3, z22, map15, str13, in.swiggy.android.mxn.feature.filters.a.a(mapC), strB3, strC4, str49, map9, map10, z38, o0Var2.H3, 512, 0);
                    o0Var2 = o0Var;
                    jVar = o0Var2.J;
                    if (jVar != null) {
                        jVar.r = gVar;
                    }
                    if (o0Var2.R2) {
                        aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
                    } else {
                        aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
                    }
                    cVar = o0Var2.R;
                    if (cVar != null) {
                        Intrinsics.l("searchManager");
                        throw null;
                    }
                    tVarM = cVar.m(gVar, aVar);
                }
                z12 = z11;
                obj2 = VoucherItemKt.DINEOUT;
                d3 = d2;
                Object obj12 = obj2;
                str21 = null;
                List list8 = listL;
                str12 = str411;
                gVar = new in.swiggy.android.tejas.feature.search.request.srp.g(str, str12, d8, d3, strS3, str410, str3, null, z12, null, map5, str412, str14, str17, str19, bool7, list8, str31, str16, list2, listC, entryPointName3, z22, map15, str13, in.swiggy.android.mxn.feature.filters.a.a(mapC), strB3, strC4, str49, map9, map10, z38, o0Var2.H3, 512, 0);
                o0Var2 = o0Var;
                jVar = o0Var2.J;
                if (jVar != null) {
                    jVar.r = gVar;
                }
                if (o0Var2.R2) {
                    aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
                } else {
                    aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
                }
                cVar = o0Var2.R;
                if (cVar != null) {
                    Intrinsics.l("searchManager");
                    throw null;
                }
                tVarM = cVar.m(gVar, aVar);
            }
            int i6 = 2;
            final String str413 = str12;
            final boolean z39 = z8;
            io.reactivex.internal.operators.single.a aVar10 = new io.reactivex.internal.operators.single.a(new io.reactivex.internal.operators.single.d(new io.reactivex.internal.operators.single.b(tVarM, new s(i6, new t(o0Var2, str12, str, str21, z23)), i6).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0), new io.reactivex.functions.a() { // from class: in.swiggy.android.searchresults.u
                @Override // io.reactivex.functions.a
                public final void run() {
                    Long l3;
                    o0 o0Var3 = o0Var;
                    long j3 = o0Var3.I3;
                    in.swiggy.android.searchpagecommons.o oVar3 = o0Var3.q;
                    Function1 function1 = o0Var3.w;
                    long j4 = j2;
                    if (j4 != j3) {
                        return;
                    }
                    o0Var3.B.f(true);
                    boolean zF5 = o0.f5(o0Var3.P3, str413);
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    if (zF5) {
                        linkedHashMap3.put("isDineoutTabSelected", Boolean.valueOf(zF5));
                    }
                    linkedHashMap3.put("searchEntryPoint", o0Var3.t.name());
                    String str414 = o0Var3.F3;
                    if (str414 != null && str414.length() != 0) {
                        linkedHashMap3.put("widget_pagination_enabled", "True");
                    }
                    o0Var3.S3("search-pl-srp", linkedHashMap3);
                    o0Var3.D3 = false;
                    function1.invoke(new f0(false));
                    function1.invoke(new x(0));
                    boolean z310 = z39;
                    if (z310 && (l3 = o0Var3.J3) != null && l3.longValue() == j4) {
                        oVar3.y();
                        o0Var3.J3 = null;
                        oVar3.w(false);
                    } else if (!z310) {
                        oVar3.A();
                    }
                    dagger.a aVar11 = o0Var3.s2;
                    if (aVar11 == null) {
                        Intrinsics.l("filterSuggestionsViewModel");
                        throw null;
                    }
                    ((in.swiggy.android.smart_filters.localsearch.c) aVar11.get()).R3();
                    function1.invoke(b0.f63953c);
                }
            }, 0);
            int i7 = 4;
            ConsumerSingleObserver consumerSingleObserver3 = new ConsumerSingleObserver(new s(3, new v(j2, o0Var, str413, str)), new s(i7, new androidx.compose.foundation.lazy.layout.c0(j2, o0Var, i7)));
            aVar10.c(consumerSingleObserver3);
            o0Var.e3 = consumerSingleObserver3;
        }
        z5 = z27;
        bVarI = null;
        if (!z28) {
            z6 = z21;
            z7 = z29;
        } else {
            z6 = z21;
            z7 = z29;
        }
        if (o0Var2.J3 != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (!z8) {
            o0Var2.q.y();
        }
        lValueOf = Long.valueOf(j2);
        if (!z8) {
            lValueOf = null;
        }
        o0Var2.J3 = lValueOf;
        dVar = o0Var2.K3;
        if (!z5) {
            dVar.b = null;
        }
        dVar.f64030c = bVarI;
        lValueOf2 = Long.valueOf(j2);
        if (!z5) {
            lValueOf2 = null;
        }
        dVar.f64029a = lValueOf2;
        o0Var2.w.invoke(new f0(z5));
        if (z8) {
            gVar2 = o0Var2.u2;
            if (gVar2 == null) {
                Intrinsics.l("aiSearchLoaderImagePreloader");
                throw null;
            }
            gVar2.a();
        }
        o0Var2.F2 = str;
        ((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().f53999a = str;
        if (!o0Var2.E3) {
        }
        in.swiggy.android.searchpagecommons.o oVar3 = o0Var2.q;
        String str313 = o0Var2.F2;
        oVar3.s = true;
        oVar3.V.f(str313);
        if (z8) {
            o0Var2.q.w(true);
        } else if (z9) {
            o0Var2.q.w(false);
        }
        o0Var2.W3().t(Integer.valueOf(o0Var2.U3()));
        o0Var2.N2 = list;
        fVar = o0Var2.n;
        z10 = !z24;
        fVar.E1(z10);
        if (z24) {
            str10 = null;
            fVar.D = null;
        } else {
            str10 = null;
        }
        fVar2 = o0Var2.o;
        fVar2.E1(z10);
        if (!z24) {
            fVar2.D = str10;
        }
        if (o0Var2.E3) {
            boolean z310 = o0Var2.r3;
            if (z30) {
                z17 = true;
            } else {
                z17 = true;
            }
            if (com.google.android.play.core.splitinstall.l.A(o0Var2.E4())) {
                ((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().b = false;
            } else {
                ((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().b = false;
            }
            boolean z311 = o0Var2.r3;
            if (z30) {
                z18 = true;
            } else {
                z18 = true;
            }
            if (o0Var2.W2) {
                z19 = false;
            } else {
                z19 = false;
                ((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().f54001d = false;
            }
            o0Var2.Q2 = z19;
            z20 = z19;
            o0Var2.I2 = System.currentTimeMillis();
            if (bVarI != 0) {
                aVar5 = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(o0Var2.X3(null));
                if (aVar5 != null) {
                    in.swiggy.android.mvvm.base.a[] aVarArr6 = new in.swiggy.android.mvvm.base.a[2];
                    aVarArr6[z20 ? 1 : 0] = bVarI;
                    aVarArr6[1] = aVar5;
                    in.swiggy.android.searchcommons.s.Z3(o0Var2, kotlin.collections.a0.j(aVarArr6), 0, 0, null, 62);
                }
            } else {
                o0Var2.h4(z10);
            }
            if (!z24) {
                o0Var2.w.invoke(b0.f63954d);
                o0Var2.w.invoke(b0.f63952a);
            }
        }
        if (str30 != null) {
            o0Var2.k3.invoke(str30);
        }
        if (str28 != null) {
            o0Var2.J2 = str28;
        }
        if (str32 != null) {
            o0Var2.K2 = str32;
        }
        Function2 function4 = (Function2) o0Var2.r.f15497c;
        Boolean bool8 = Boolean.FALSE;
        function4.invoke(bool8, bool8);
        str11 = o0Var2.s3;
        if (str11 == null) {
            str12 = "";
        } else {
            str12 = str11;
        }
        str13 = str33;
        str14 = o0Var2.J2;
        str15 = (String) o0Var2.l3.invoke();
        str16 = o0Var2.K2;
        list2 = o0Var2.N2;
        ((in.swiggy.android.searchcommons.g) o0Var2.K.b).c(new p(o0Var2, 3));
        o0Var2.B3 = new in.swiggy.android.logging.error.a(o0Var2.j(), o0Var2.A3);
        if (o0Var2.R2) {
            obj = null;
            listC = kotlin.collections.z.c(MarketPlaces.DINEOUT.getMarketplace());
        } else {
            obj = null;
            listC = kotlin.collections.z.c(MarketPlaces.DINEOUT.getMarketplace());
        }
        o0Var2.j3.invoke(obj);
        HashMap map16 = ((in.swiggy.android.smart_filters.f) o0Var2.R4().get()).b;
        linkedHashMap = new LinkedHashMap(kotlin.collections.o0.a(map16.size()));
        while (r6.hasNext()) {
            linkedHashMap.put(entry2.getKey(), CollectionsKt.G0((List) entry2.getValue()));
        }
        ((in.swiggy.android.smart_filters.f) o0Var2.R4().get()).a();
        if (map10 != null) {
            ((in.swiggy.android.smart_filters.f) o0Var2.R4().get()).b.putAll(linkedHashMap);
        }
        o0Var2.w.invoke(new h0(false));
        o0Var2.b4 = new in.swiggy.android.pnrscan_kit.l(26);
        consumerSingleObserver = o0Var2.e3;
        if (consumerSingleObserver != null) {
            DisposableHelper.dispose(consumerSingleObserver);
        }
        o0Var2.H.d();
        ((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a();
        str17 = str29;
        if (o0Var2.W2) {
            if (z23) {
                z13 = true;
            } else {
                z13 = true;
            }
            aVar2 = o0Var2.e2;
            if (aVar2 == null) {
                Intrinsics.l("instamartSearchRepository");
                throw null;
            }
            Object obj13 = aVar2.get();
            obj13.getClass();
            hVar = (in.swiggy.android.instamart.repository.h) obj13;
            d4 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) o0Var2.L4()).f85010f.getValue()).f84864a.f85061a;
            d5 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) o0Var2.L4()).f85010f.getValue()).f84864a.b;
            if (z13) {
                strF = "";
            } else {
                Object obj14 = o0Var2.K4().get();
                obj14.getClass();
                storeType = StoreType.PRIMARY;
                strF = ((in.swiggy.android.instamart.repository.k) obj14).f(storeType);
                if (strF == null) {
                    strF = o0Var2.y4(storeType);
                }
            }
            if (z13) {
                strF2 = "";
            } else {
                in.swiggy.android.instamart.repository.k kVar3 = (in.swiggy.android.instamart.repository.k) o0Var2.K4().get();
                storeType2 = StoreType.SECONDARY;
                strF2 = kVar3.f(storeType2);
                if (strF2 == null) {
                    strF2 = o0Var2.y4(storeType2);
                }
            }
            if (z13) {
                strC = "";
            } else {
                strC = ((in.swiggy.android.instamart.repository.k) o0Var2.K4().get()).c();
            }
            strJ = o0Var2.j();
            str22 = o0Var2.N4().f61615l;
            strName = o0Var2.H4().name();
            l2 = o0Var2.N4().f61616m;
            if (l2 != null) {
                numValueOf = Integer.valueOf((int) l2.longValue());
            } else {
                numValueOf = null;
            }
            pair2 = pair3;
            if (map5 == null) {
                arrayList = new ArrayList();
                str23 = strC;
                if (map5 != null) {
                    linkedHashMap2 = new LinkedHashMap();
                    while (r13.hasNext()) {
                        if (!((Collection) entry3.getValue()).isEmpty()) {
                            linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                            numValueOf = numValueOf;
                            str17 = str17;
                        }
                    }
                    num = numValueOf;
                    str24 = str17;
                    it = linkedHashMap2.entrySet().iterator();
                    while (it.hasNext()) {
                        entry = (Map.Entry) it.next();
                        arrayList2 = new ArrayList();
                        it2 = ((Iterable) entry.getValue()).iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(new in.swiggy.android.tejas.feature.search.request.srp.c(((Facet) it2.next()).getValue()));
                            it = it;
                            entry = entry;
                        }
                        arrayList.add(new in.swiggy.android.tejas.feature.search.request.srp.b((String) entry.getKey(), arrayList2, null));
                        it = it;
                    }
                } else {
                    num = numValueOf;
                    str24 = str17;
                }
                if (pair2 != null) {
                    in.swiggy.android.tejas.feature.search.request.srp.f fVar6 = (in.swiggy.android.tejas.feature.search.request.srp.f) pair2.b;
                    arrayList.add(new in.swiggy.android.tejas.feature.search.request.srp.b((String) pair2.f87263a, null, new in.swiggy.android.tejas.feature.search.request.srp.f(fVar6.getMinValue(), fVar6.getMaxValue())));
                }
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
            } else {
                arrayList = new ArrayList();
                str23 = strC;
                if (map5 != null) {
                    linkedHashMap2 = new LinkedHashMap();
                    while (r13.hasNext()) {
                        if (!((Collection) entry3.getValue()).isEmpty()) {
                            linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                            numValueOf = numValueOf;
                            str17 = str17;
                        }
                    }
                    num = numValueOf;
                    str24 = str17;
                    it = linkedHashMap2.entrySet().iterator();
                    while (it.hasNext()) {
                        entry = (Map.Entry) it.next();
                        arrayList2 = new ArrayList();
                        it2 = ((Iterable) entry.getValue()).iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(new in.swiggy.android.tejas.feature.search.request.srp.c(((Facet) it2.next()).getValue()));
                            it = it;
                            entry = entry;
                        }
                        arrayList.add(new in.swiggy.android.tejas.feature.search.request.srp.b((String) entry.getKey(), arrayList2, null));
                        it = it;
                    }
                } else {
                    num = numValueOf;
                    str24 = str17;
                }
                if (pair2 != null) {
                    in.swiggy.android.tejas.feature.search.request.srp.f fVar7 = (in.swiggy.android.tejas.feature.search.request.srp.f) pair2.b;
                    arrayList.add(new in.swiggy.android.tejas.feature.search.request.srp.b((String) pair2.f87263a, null, new in.swiggy.android.tejas.feature.search.request.srp.f(fVar7.getMinValue(), fVar7.getMaxValue())));
                }
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
            }
            if (o0Var2.H4() == IMPageType.PAGE_TYPE_INSTAMART_PRE_SEARCH_PAGE) {
                z14 = true;
            } else {
                z14 = false;
            }
            boolValueOf = Boolean.valueOf(z14);
            if (str26 == null) {
                str26 = "";
            }
            strEncode = Uri.encode(str26);
            arrayList3 = new ArrayList();
            if (z6) {
                arrayList3.add("AUGMENTATION_OPERATION_QUERY_SPELL_CORRECTION");
            }
            if (arrayList3.size() > 0) {
                aVar3 = new in.swiggy.android.tejas.feature.search.request.srp.a(arrayList3);
            } else {
                aVar3 = null;
            }
            aVar4 = o0Var2.n2;
            if (aVar4 != null) {
                Intrinsics.l("searchParameterProvider");
                throw null;
            }
            String strA4 = ((in.swiggy.android.tejas.feature.search.d) aVar4.get()).a().a();
            zA = com.google.android.play.core.splitinstall.l.A(o0Var2.E4());
            z15 = o0Var2.E3;
            if (zA) {
                if (z15) {
                    z15 = false;
                } else {
                    z15 = false;
                }
            }
            if (!z15) {
                if (((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().f54000c) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (!com.google.android.play.core.splitinstall.l.z(o0Var2.E4())) {
                    if (com.google.android.play.core.splitinstall.l.z(o0Var2.E4())) {
                        i3 = 0;
                    } else {
                        i3 = 0;
                    }
                } else if (com.google.android.play.core.splitinstall.l.z(o0Var2.E4())) {
                    i3 = 0;
                } else {
                    i3 = 0;
                }
            } else if (((in.swiggy.android.instamart.repository.g) o0Var2.J4().get()).a().b) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            Boolean boolValueOf5 = Boolean.valueOf(o0Var2.Q2);
            tab = o0Var2.f64090l.v;
            if (tab != null) {
                id = "";
            } else {
                id = "";
            }
            tab2 = o0Var2.f64090l.v;
            if (tab2 != null) {
                tabMetaInfo = "";
            } else {
                tabMetaInfo = "";
            }
            in.swiggy.android.tejas.feature.search.request.srp.h hVar5 = new in.swiggy.android.tejas.feature.search.request.srp.h(id, tabMetaInfo);
            if (com.google.android.play.core.splitinstall.l.C(o0Var2.E4())) {
                str25 = o0Var2.F3;
            } else {
                str25 = null;
            }
            in.swiggy.android.tejas.feature.search.request.srp.e eVar8 = new in.swiggy.android.tejas.feature.search.request.srp.e(str, strName, num, arrayList, boolValueOf, str24, strEncode, aVar3, strA4, i3, boolValueOf5, hVar5, str25);
            String str314 = strF;
            String str315 = str22;
            kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarD4 = hVar.f54077a.d("search", String.valueOf(d4), String.valueOf(d5), str315, str314, strF2, str23, "search", strJ, eVar8);
            hVar.f54078c.c("im_search", strJ, in.swiggy.android.widget.clustercard.di.a.k(new Pair[]{new Pair("lat", String.valueOf(d4)), new Pair("lng", String.valueOf(d5)), new Pair("offset", str315), new Pair("pod_id", str314), new Pair("sec_pod_id", strF2), new Pair("page_name", "search")}, null));
            kotlinx.coroutines.flow.n nVarD4 = in.swiggy.android.tejas.r.d(in.swiggy.android.tejas.r.INSTANCE, gVarD4, hVar.f54079d, hVar.f54078c, hVar.f54080e, hVar.f54081f, null, 66);
            kotlinx.coroutines.reactive.a[] aVarArr7 = kotlinx.coroutines.reactive.g.f88202a;
            tVarM = new io.reactivex.internal.operators.maybe.e(new kotlinx.coroutines.reactive.b(nVarD4, kotlinx.coroutines.o0.b.plus(EmptyCoroutineContext.f87364a)), 5);
            str21 = null;
        } else {
            if (o0Var2.T2) {
                if (o0Var2.T2) {
                    str18 = null;
                    str19 = null;
                } else {
                    str19 = str15;
                    str18 = null;
                }
            } else if (o0Var2.T2) {
                str18 = null;
                str19 = null;
            } else {
                str19 = str15;
                str18 = null;
            }
            Boolean bool9 = Boolean.TRUE;
            String entryPointName4 = o0Var2.t.getEntryPointName();
            boolean z312 = o0Var2.U;
            in.swiggy.android.clusterwidget.usecase.a aVar11 = o0Var2.D;
            list2.getClass();
            listC.getClass();
            in.swiggy.koordinates.core.e eVar9 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) o0Var2.L4()).f85010f.getValue()).f84864a;
            if (map5 != null) {
                bVar2 = (b) o0Var2.O2.get(str12);
                if (bVar2 != null) {
                    mapC = bVar2.f63951a;
                } else {
                    mapC = kotlin.collections.p0.c();
                }
            } else {
                bVar2 = (b) o0Var2.O2.get(str12);
                if (bVar2 != null) {
                    mapC = bVar2.f63951a;
                } else {
                    mapC = kotlin.collections.p0.c();
                }
            }
            String strC5 = aVar11.c(true);
            String strB4 = aVar11.b(true);
            String str414 = aVar11.f31295f;
            aVar11.f31295f = str18;
            double d9 = eVar9.f85061a;
            d2 = eVar9.b;
            String strS4 = o0Var2.s1();
            String str415 = o0Var2.z3;
            String str416 = str12;
            z11 = o0Var2.U4().getBoolean("SWIGGY_DASH_AVAILABLE", false);
            Map map17 = map6;
            String str417 = o0Var2.y3;
            if (o0Var2.R2) {
                listL = kotlin.collections.z.c(VoucherItemKt.DINEOUT);
            } else {
                if (o0Var2.S2) {
                    listL = kotlin.collections.z.c("DINEOUT_EVENTS");
                } else {
                    z12 = z11;
                    if (o0Var2.T2) {
                        listL = kotlin.collections.a0.l(in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID, in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID);
                        obj2 = VoucherItemKt.DINEOUT;
                        d3 = d2;
                    } else {
                        obj2 = VoucherItemKt.DINEOUT;
                        d3 = d2;
                        string = o0Var2.U4().getString("instamart_search_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                        if (string == null) {
                            str20 = "";
                        } else {
                            str20 = string;
                        }
                        if (com.facebook.appevents.j.O(str20, false)) {
                            listL = EmptyList.f87280a;
                        } else {
                            listL = EmptyList.f87280a;
                        }
                    }
                }
                Object obj15 = obj2;
                str21 = null;
                List list9 = listL;
                str12 = str416;
                gVar = new in.swiggy.android.tejas.feature.search.request.srp.g(str, str12, d9, d3, strS4, str415, str3, null, z12, null, map5, str417, str14, str17, str19, bool9, list9, str31, str16, list2, listC, entryPointName4, z22, map17, str13, in.swiggy.android.mxn.feature.filters.a.a(mapC), strB4, strC5, str414, map9, map10, z312, o0Var2.H3, 512, 0);
                o0Var2 = o0Var;
                jVar = o0Var2.J;
                if (jVar != null) {
                    jVar.r = gVar;
                }
                if (o0Var2.R2) {
                    aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
                } else {
                    aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
                }
                cVar = o0Var2.R;
                if (cVar != null) {
                    Intrinsics.l("searchManager");
                    throw null;
                }
                tVarM = cVar.m(gVar, aVar);
            }
            z12 = z11;
            obj2 = VoucherItemKt.DINEOUT;
            d3 = d2;
            Object obj16 = obj2;
            str21 = null;
            List list10 = listL;
            str12 = str416;
            gVar = new in.swiggy.android.tejas.feature.search.request.srp.g(str, str12, d9, d3, strS4, str415, str3, null, z12, null, map5, str417, str14, str17, str19, bool9, list10, str31, str16, list2, listC, entryPointName4, z22, map17, str13, in.swiggy.android.mxn.feature.filters.a.a(mapC), strB4, strC5, str414, map9, map10, z312, o0Var2.H3, 512, 0);
            o0Var2 = o0Var;
            jVar = o0Var2.J;
            if (jVar != null) {
                jVar.r = gVar;
            }
            if (o0Var2.R2) {
                aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
            } else {
                aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
            }
            cVar = o0Var2.R;
            if (cVar != null) {
                Intrinsics.l("searchManager");
                throw null;
            }
            tVarM = cVar.m(gVar, aVar);
        }
        int i8 = 2;
        final String str418 = str12;
        final boolean z313 = z8;
        io.reactivex.internal.operators.single.a aVar12 = new io.reactivex.internal.operators.single.a(new io.reactivex.internal.operators.single.d(new io.reactivex.internal.operators.single.b(tVarM, new s(i8, new t(o0Var2, str12, str, str21, z23)), i8).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0), new io.reactivex.functions.a() { // from class: in.swiggy.android.searchresults.u
            @Override // io.reactivex.functions.a
            public final void run() {
                Long l3;
                o0 o0Var3 = o0Var;
                long j3 = o0Var3.I3;
                in.swiggy.android.searchpagecommons.o oVar4 = o0Var3.q;
                Function1 function1 = o0Var3.w;
                long j4 = j2;
                if (j4 != j3) {
                    return;
                }
                o0Var3.B.f(true);
                boolean zF5 = o0.f5(o0Var3.P3, str418);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                if (zF5) {
                    linkedHashMap3.put("isDineoutTabSelected", Boolean.valueOf(zF5));
                }
                linkedHashMap3.put("searchEntryPoint", o0Var3.t.name());
                String str419 = o0Var3.F3;
                if (str419 != null && str419.length() != 0) {
                    linkedHashMap3.put("widget_pagination_enabled", "True");
                }
                o0Var3.S3("search-pl-srp", linkedHashMap3);
                o0Var3.D3 = false;
                function1.invoke(new f0(false));
                function1.invoke(new x(0));
                boolean z314 = z313;
                if (z314 && (l3 = o0Var3.J3) != null && l3.longValue() == j4) {
                    oVar4.y();
                    o0Var3.J3 = null;
                    oVar4.w(false);
                } else if (!z314) {
                    oVar4.A();
                }
                dagger.a aVar13 = o0Var3.s2;
                if (aVar13 == null) {
                    Intrinsics.l("filterSuggestionsViewModel");
                    throw null;
                }
                ((in.swiggy.android.smart_filters.localsearch.c) aVar13.get()).R3();
                function1.invoke(b0.f63953c);
            }
        }, 0);
        int i9 = 4;
        ConsumerSingleObserver consumerSingleObserver4 = new ConsumerSingleObserver(new s(3, new v(j2, o0Var, str418, str)), new s(i9, new androidx.compose.foundation.lazy.layout.c0(j2, o0Var, i9)));
        aVar12.c(consumerSingleObserver4);
        o0Var.e3 = consumerSingleObserver4;
    }

    public static MapBuilder k5(Map map, Map map2) {
        MapBuilder mapBuilder = new MapBuilder();
        for (Map.Entry entry : map.entrySet()) {
            mapBuilder.put((String) entry.getKey(), (List) entry.getValue());
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str = (String) entry2.getKey();
            List list = (List) entry2.getValue();
            Collection collection = (List) mapBuilder.get(str);
            if (collection == null) {
                collection = EmptyList.f87280a;
            }
            mapBuilder.put(str, CollectionsKt.j0(list, collection));
        }
        return mapBuilder.b();
    }

    public static final void l4(o0 o0Var, MenuItemV2Entity menuItemV2Entity) {
        Object obj = menuItemV2Entity.getData().getRestaurant().requestContexts;
        if (obj == null) {
            obj = EmptyList.f87280a;
        }
        HashMap mapE = kotlin.collections.p0.e(new Pair("restaurant_request_context", obj));
        if (!o0Var.N.isEmpty()) {
            for (Map.Entry entry : o0Var.N.entrySet()) {
                String str = (String) entry.getKey();
                mapE.put("nav_search_meta_" + str, (String) entry.getValue());
            }
        }
        in.swiggy.android.listingkit.interfaces.k kVar = o0Var.c0;
        if (kVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        kVar.c(mapE, "deeplink", menuItemV2Entity.getDeeplink());
        o0Var.U3 = false;
    }

    public static void u4(o0 o0Var, List list, int i2, int i3, Integer num, boolean z, int i4) {
        int i5;
        Object objPrevious;
        int i6 = (i4 & 4) != 0 ? 0 : i2;
        int i7 = (i4 & 8) != 0 ? 0 : i3;
        Object obj = null;
        Integer num2 = (i4 & 16) != 0 ? null : num;
        boolean z2 = (i4 & 32) == 0;
        boolean z3 = (i4 & 64) != 0 ? false : z;
        in.swiggy.android.feature.search.g0 g0Var = o0Var.u;
        if (list.isEmpty()) {
            in.swiggy.android.searchcommons.s.Z3(o0Var, kotlin.collections.z.c(o0Var.D4()), 0, 0, null, 62);
        } else {
            List<in.swiggy.android.mvvm.base.a> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i5 = 0;
            } else {
                i5 = 0;
                for (in.swiggy.android.mvvm.base.a aVar : list2) {
                    g0Var.getClass();
                    aVar.getClass();
                    if ((aVar instanceof in.swiggy.android.searchcommons.q) || (aVar instanceof in.swiggy.android.searchresults.didyoumean.a) || (aVar instanceof in.swiggy.android.feature.search.instamart.b) || (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.o)) {
                        i5++;
                        if (i5 < 0) {
                            kotlin.collections.a0.o();
                            throw null;
                        }
                    }
                }
            }
            if (i5 == list.size()) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                g0Var.getClass();
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!(((in.swiggy.android.mvvm.base.a) objPrevious) instanceof in.swiggy.android.mxn.grid.nativemxn.o));
                kotlin.jvm.internal.u.i(arrayList).remove(objPrevious);
                ListIterator listIterator2 = arrayList.listIterator(arrayList.size());
                while (listIterator2.hasPrevious()) {
                    Object objPrevious2 = listIterator2.previous();
                    if (((in.swiggy.android.mvvm.base.a) objPrevious2) instanceof in.swiggy.android.feature.search.instamart.b) {
                        obj = objPrevious2;
                        break;
                    }
                }
                kotlin.jvm.internal.u.i(arrayList).remove(obj);
                arrayList.addAll(kotlin.collections.z.c(o0Var.D4()));
                in.swiggy.android.searchcommons.s.Z3(o0Var, arrayList, i6, i7, num2, 48);
            } else {
                o0Var.f63523d.invoke(new in.swiggy.android.searchcommons.o(list, i6, i7, num2, z2, o0Var.E3 || !o0Var.a3 || z3, false, 64));
            }
        }
        o0Var.B5();
    }

    public static boolean v5(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof in.swiggy.android.widget.primaryfilters.b) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((in.swiggy.android.widget.primaryfilters.b) it.next()).f76415i) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList z5(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
            if (!(aVar instanceof in.swiggy.android.pagination.viewmodels.f) && !(aVar instanceof in.swiggy.android.pagination.viewmodels.e)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final in.swiggy.android.commons.utils.contextservice.c A4() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.x1;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextServices");
        throw null;
    }

    public final void A5(List list) {
        in.swiggy.android.searchresults.guidedsearch.c cVar;
        in.swiggy.android.searchresults.guidedsearch.d dVar = this.K3;
        dVar.getClass();
        list.getClass();
        boolean z = this.V2;
        if (z) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof in.swiggy.android.widget.primaryfilters.b) {
                    arrayList.add(obj);
                }
            }
            in.swiggy.android.widget.primaryfilters.b bVar = (in.swiggy.android.widget.primaryfilters.b) CollectionsKt.firstOrNull(arrayList);
            if (bVar != null) {
                dVar.f64030c = bVar;
            }
            if (bVar == null) {
                bVar = (in.swiggy.android.widget.primaryfilters.b) dVar.f64030c;
            }
            in.swiggy.android.searchresults.guidedsearch.b bVar2 = (in.swiggy.android.searchresults.guidedsearch.b) dVar.b;
            in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVarG = bVar2 != null ? bVar2.f64026d : bVar != null ? in.swiggy.android.searchresults.guidedsearch.d.g(bVar) : null;
            Map mapH = eVarG != null ? in.swiggy.android.searchresults.guidedsearch.d.h(eVarG) : null;
            if (mapH == null) {
                mapH = kotlin.collections.p0.c();
            }
            cVar = new in.swiggy.android.searchresults.guidedsearch.c(bVar, mapH, eVarG);
        } else {
            dVar.f64030c = null;
            cVar = new in.swiggy.android.searchresults.guidedsearch.c(null, kotlin.collections.p0.c(), null);
        }
        if (z && cVar.f64027a != null) {
            Map map = cVar.b;
            this.v3 = map.isEmpty() ? null : map;
            o5(cVar.f64028c);
        }
    }

    public final String B4() {
        String strG;
        String strK;
        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar = this.f64091m.f63981m;
        return (aVar == null || (strG = aVar.g()) == null || (strK = x0.k(strG)) == null) ? C4() : strK;
    }

    public final void B5() {
        int i2;
        int iT;
        if (this.W2) {
            W3().t(Integer.valueOf(U3()));
            return;
        }
        if (i5()) {
            W3().t(Integer.valueOf(P4().a(in.swiggy.android.commonsui.ui.f.white)));
            return;
        }
        io.reactivex.processors.c cVarW3 = W3();
        if (j().equals("DO-Event-srp")) {
            iT = -999;
        } else {
            ThemeType themeType = this.f63524e;
            int i3 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
            if (i3 == 1) {
                i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
            } else if (i3 != 2) {
                i2 = i3 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
            } else {
                i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
            }
            iT = V3().t(themeType == ThemeType.DINEOUT_LIGHT ? in.swiggy.android.dls.f.colorBackgroundPrimary : in.swiggy.android.dls.f.colorBackgroundSecondary, i2);
        }
        cVarW3.t(Integer.valueOf(iT));
    }

    public final String C4() {
        String id;
        String strK;
        Tab tab = this.f64090l.v;
        return (tab == null || (id = tab.getId()) == null || (strK = x0.k(id)) == null) ? "" : strK;
    }

    public final void C5(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, in.swiggy.android.tejas.feature.listing.navigation.model.d dVar, String str) {
        ((in.swiggy.android.smart_filters.f) R4().get()).f64445f = (bVar == null || !this.U2 || f5(dVar, str) || h5(dVar, str)) ? false : true;
    }

    @Override // in.swiggy.android.searchkit.g
    public final String D1() {
        return this.F2;
    }

    public final in.swiggy.android.searchcommons.error.c D4() {
        Triple triple;
        in.swiggy.android.searchcommons.error.c cVar = new in.swiggy.android.searchcommons.error.c(this.F2);
        dagger.b bVar = this.Y1;
        if (bVar == null) {
            Intrinsics.l("searchErrorViewModelMembersInjector");
            throw null;
        }
        bVar.injectMembers(cVar);
        SearchEntryPoint searchEntryPoint = SearchEntryPoint.GIFTING;
        SearchEntryPoint searchEntryPoint2 = this.t;
        if (searchEntryPoint2 == searchEntryPoint) {
            triple = new Triple(Integer.valueOf(in.swiggy.android.searchcommons.l.gifting_search_empty_state_title), Integer.valueOf(m.gifting_search_empty_state_description), Integer.valueOf(in.swiggy.android.searchcommons.i.gifting_empty_error_image));
        } else {
            in.swiggy.android.logging.error.b.e(k(), P4().getString(m.search_empty_state_title), P4().getString(m.search_empty_state_description), "no-results-found", this.B3, null, kotlin.collections.p0.e(new Pair("queryUniqueId", this.y3), new Pair("query", this.F2)), 32);
            triple = new Triple(Integer.valueOf(m.search_empty_state_title), Integer.valueOf(m.search_empty_state_description), Integer.valueOf(i.error_no_results));
        }
        int iIntValue = ((Number) triple.f87271a).intValue();
        int iIntValue2 = ((Number) triple.b).intValue();
        int iIntValue3 = ((Number) triple.f87272c).intValue();
        String string = V3().getString(iIntValue);
        String string2 = V3().getString(iIntValue2);
        string.getClass();
        string2.getClass();
        searchEntryPoint2.getClass();
        ObservableBoolean observableBoolean = cVar.y;
        if (searchEntryPoint2 != searchEntryPoint) {
            cVar.Y3(new in.swiggy.android.commonsui.model.c(iIntValue3), string, string2, null, null);
            observableBoolean.f(true);
            return cVar;
        }
        in.swiggy.android.searchcommons.error.b bVar2 = cVar.v;
        bVar2.getClass();
        bVar2.f63496a.f(string);
        bVar2.b.f(string2);
        bVar2.f63497c.f(Integer.valueOf(iIntValue3));
        observableBoolean.f(false);
        return cVar;
    }

    public final IFeatureFlags E4() {
        IFeatureFlags iFeatureFlags = this.f2;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final in.swiggy.android.mvvm.aarch.a G4(in.swiggy.android.tejas.commons.error.s sVar, Integer num) {
        boolean z = com.google.android.play.core.splitinstall.l.z(E4());
        in.swiggy.android.viewmodelfactoryutils.d dVarD = ((in.swiggy.android.viewmodelfactoryutils.error.j) this.B2.getF87262a()).d(sVar, new in.swiggy.android.logging.error.a(j(), "mReferrer", null), num);
        if (i5()) {
            String string = V3().getString(m.search_empty_state_title);
            String string2 = V3().getString(m.search_empty_state_description);
            in.swiggy.android.logging.error.b.e(k(), string, string2, "no-results-found", this.B3, null, kotlin.collections.p0.e(new Pair("queryUniqueId", this.y3), new Pair("query", this.F2)), 32);
            dVarD.S3(string, string2, new in.swiggy.android.commonsui.model.c(i.error_no_results), null);
        }
        if (!z || num == null || num.intValue() != 503) {
            return dVarD;
        }
        String string3 = V3().getString(in.swiggy.android.viewmodelfactoryutils.k.refresh);
        in.swiggy.android.searchresults.error.a aVar = new in.swiggy.android.searchresults.error.a(new SearchResultVMProvider$getIMErrorViewModel$1(0, this, o0.class, "triggerRetryImpressionEvent", "triggerRetryImpressionEvent()V", 0));
        aVar.Y3(new in.swiggy.android.commonsui.model.c(-1), "Couldn’t fetch results in time.", "Want to try again?", string3, new in.swiggy.android.discovery.pageviewmodels.b0(2, new q(this, 9)));
        return aVar;
    }

    public final IMPageType H4() {
        if (Intrinsics.e(this.L3, Boolean.TRUE)) {
            return IMPageType.PAGE_TYPE_INSTAMART_SEARCH_PAGE;
        }
        return ((Stack) this.p.f4070d).size() > 2 ? IMPageType.PAGE_TYPE_INSTAMART_AUTO_SUGGEST_PAGE : IMPageType.PAGE_TYPE_INSTAMART_PRE_SEARCH_PAGE;
    }

    public final IInstamartCartOperationsService I4() {
        IInstamartCartOperationsService iInstamartCartOperationsService = this.P;
        if (iInstamartCartOperationsService != null) {
            return iInstamartCartOperationsService;
        }
        Intrinsics.l("instamartCartOperationsService");
        throw null;
    }

    public final dagger.a J4() {
        dagger.a aVar = this.A1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("instamartSearchDataRepository");
        throw null;
    }

    public final dagger.a K4() {
        dagger.a aVar = this.c2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("instamartStoreIdRepository");
        throw null;
    }

    public final in.swiggy.koordinates.compass.core.b L4() {
        in.swiggy.koordinates.compass.core.b bVar = this.T;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("locationContext");
        throw null;
    }

    public final String M4() {
        if (this.W2) {
            return this.o3;
        }
        return null;
    }

    public final in.swiggy.android.pagination.d N4() {
        return (in.swiggy.android.pagination.d) this.M3.getF87262a();
    }

    @Override // in.swiggy.android.giftingCartKit.interfaces.a
    public final void O1(in.swiggy.android.giftingCartKit.operations.f fVar) {
        fVar.getClass();
        if (this.X2) {
            for (in.swiggy.android.mvvm.base.a aVar : this.f63529j) {
                if (aVar instanceof in.swiggy.android.giftingCartKit.interfaces.a) {
                    ((in.swiggy.android.giftingCartKit.interfaces.a) aVar).O1(fVar);
                }
            }
        }
    }

    public final HashMap O4() {
        String str;
        String id;
        if (!this.W2) {
            if (this.U2) {
                return kotlin.collections.p0.e(new Pair("veg_mode_state", ((VegModeSelectType) in.swiggy.android.vegmode.e.b.f87960a.getValue()).name()));
            }
            return null;
        }
        Boolean boolValueOf = Boolean.valueOf(((in.swiggy.android.instamart.repository.g) J4().get()).a().b);
        Pair pair = new Pair("pageType", H4().name());
        Object obj = K4().get();
        obj.getClass();
        String strF = ((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY);
        if (strF == null) {
            strF = "";
            str = strF;
        } else {
            str = "";
        }
        Pair pair2 = new Pair("storeId", strF);
        String str2 = str;
        Pair pair3 = new Pair("bl", "IM");
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        Pair pair4 = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(this.A));
        Pair pair5 = new Pair("searchString", this.F2);
        Pair pair6 = new Pair("ai_search", String.valueOf(boolValueOf));
        in.swiggy.android.searchcommons.tabs.n nVar = this.f64090l;
        Tab tab = nVar.v;
        Pair pair7 = new Pair("tabVal", String.valueOf(tab != null ? tab.getTitle() : null));
        Pair pair8 = new Pair("tabPos", String.valueOf(nVar.w));
        Tab tab2 = nVar.v;
        if (tab2 == null || (id = tab2.getId()) == null) {
            id = this.F2;
        }
        return kotlin.collections.p0.e(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair("tabId", id), new Pair("entry_source", this.G3 ? "ai-mode-nudge" : str2));
    }

    public final in.swiggy.android.mvvm.services.k P4() {
        in.swiggy.android.mvvm.services.k kVar = this.o2;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x028d  */
    /* JADX WARN: Code duplicated, block: B:80:0x017c  */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    @Override // in.swiggy.android.listingkit.handlers.a
    public final void Q0(ListingCardEntity listingCardEntity) {
        ?? r3;
        boolean z;
        boolean z2;
        listingCardEntity.getClass();
        if (((Boolean) this.x.invoke()).booleanValue()) {
            return;
        }
        if (listingCardEntity instanceof RestaurantEntity) {
            Restaurant data = ((RestaurantEntity) listingCardEntity).getData();
            in.swiggy.android.feature.search.g0 g0Var = this.u;
            g0Var.getClass();
            data.getClass();
            Object objW = CollectionsKt.W(0, (Stack) g0Var.f50384a.f4070d);
            in.swiggy.android.searchlanding.y yVar = objW instanceof in.swiggy.android.searchlanding.y ? (in.swiggy.android.searchlanding.y) objW : null;
            if (yVar != null) {
                String str = data.mName;
                str.getClass();
                String str2 = data.mId;
                str2.getClass();
                yVar.o4().e(str, str2, null);
                return;
            }
            return;
        }
        boolean z3 = listingCardEntity instanceof DinersoneRestaurantEntity;
        int i2 = 1;
        Function1 function1 = this.w;
        if (z3) {
            if (this.t == SearchEntryPoint.DINEOUT) {
                function1.invoke(new d0(new p(this, i2)));
            }
            in.swiggy.android.analytics.newrelic.b bVar = this.f63525f;
            if (bVar != null) {
                bVar.k("do_page_load_rn_rdp_load", kotlin.collections.p0.i(new Pair("source", "native_srp")));
                return;
            } else {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
        }
        if (listingCardEntity instanceof EntityTileListingCardEntity) {
            function1.invoke(new d0(new in.swiggy.android.orderdetails.viewmodel.account.c(11, this, BusinessLine.Events)));
            return;
        }
        if (!(listingCardEntity instanceof MenuItemV2Entity)) {
            if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b)) {
                if (listingCardEntity instanceof in.swiggy.android.tejas.instamart.inlineFilters.data.b) {
                    in.swiggy.android.tejas.instamart.inlineFilters.data.b bVar2 = (in.swiggy.android.tejas.instamart.inlineFilters.data.b) listingCardEntity;
                    n5(bVar2.b().e(), bVar2.b().b(), bVar2.c(), bVar2.a(), bVar2.getContextMetadata(), bVar2.getWidgetId());
                    return;
                }
                return;
            }
            in.swiggy.android.tejas.feature.listing.facets.model.b bVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
            List listL = bVar3.a().l();
            List listD = bVar3.a().d();
            in.swiggy.android.feature.search.facets.f fVar = this.L2;
            n5(listL, listD, null, fVar != null ? fVar.R : 0, bVar3.getContextMetadata(), bVar3.getWidgetId());
            return;
        }
        boolean zBooleanValue = ((Boolean) this.w2.getF87262a()).booleanValue();
        ICartServiceProvider iCartServiceProvider = this.O;
        boolean z4 = this.Y2;
        LinkedHashMap linkedHashMap = this.Y3;
        in.swiggy.android.feature.landing.viewmodel.k0 k0Var = this.I;
        if (zBooleanValue) {
            MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
            if (iCartServiceProvider == null) {
                Intrinsics.l("cartServiceProvider");
                throw null;
            }
            String str3 = menuItemV2Entity.getData().getRestaurant().mId;
            str3.getClass();
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str3).getCart();
            int iS = cart.S();
            String strG0 = cart.g0();
            strG0.getClass();
            if (StringsKt.T(strG0)) {
                strG0 = null;
            }
            if (strG0 == null && (strG0 = menuItemV2Entity.getData().getRestaurant().mId) == null) {
                strG0 = "";
            }
            u5();
            Integer num = (Integer) linkedHashMap.get(strG0);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue > iS) {
                iIntValue = 0;
            }
            if (StringsKt.T(this.X3) && iIntValue > 0) {
                this.X3 = strG0;
            }
            if (!Intrinsics.e(this.X3, strG0)) {
                this.X3 = "";
                iIntValue = 0;
            }
            boolean z5 = !Intrinsics.e(this.X3, strG0) || iIntValue == 0;
            boolean z6 = iIntValue < iS;
            if (z4 || this.Z2 || !z5 || !z6) {
                z2 = false;
            } else {
                IFeatureFlags iFeatureFlagsE4 = E4();
                in.swiggy.android.repositories.interfaces.b bVar4 = this.W;
                if (bVar4 == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                boolean zO = com.facebook.appevents.j.O(iFeatureFlagsE4.getValue("android_enable_skip_to_dish_page"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                boolean zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) bVar4).b("search_skip_dish_add", "dish_page").equals("dish_page");
                if (!zO || zEquals || this.U3) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            if (z2) {
                this.U3 = true;
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchResultVMProvider$handleMenuCartItemNavigationNew$1(this, menuItemV2Entity, null), 3);
            }
            Double dF = menuItemV2Entity.getData().getRestaurant().f();
            MovComputationType movComputationTypeE = menuItemV2Entity.getData().getRestaurant().e();
            dF.getClass();
            movComputationTypeE.getClass();
            String str4 = menuItemV2Entity.getData().getRestaurant().mId;
            k0Var.getClass();
            k0Var.g(z2, dF, movComputationTypeE, k0Var.f49384a, str4);
            this.X3 = strG0;
            if (StringsKt.T(strG0)) {
                return;
            }
            if (iS == 0) {
                linkedHashMap.remove(strG0);
                return;
            } else {
                linkedHashMap.put(strG0, Integer.valueOf(iS));
                return;
            }
        }
        MenuItemV2Entity menuItemV2Entity2 = (MenuItemV2Entity) listingCardEntity;
        if (iCartServiceProvider == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        String str5 = menuItemV2Entity2.getData().getRestaurant().mId;
        str5.getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str5).getCart();
        int iS2 = cart2.S();
        String strG1 = cart2.g0();
        strG1.getClass();
        if (StringsKt.T(strG1)) {
            strG1 = null;
        }
        if (strG1 == null && (strG1 = menuItemV2Entity2.getData().getRestaurant().mId) == null) {
            strG1 = "";
        }
        u5();
        Integer num2 = (Integer) linkedHashMap.get(strG1);
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        if (iIntValue2 > iS2) {
            iIntValue2 = 0;
        }
        if (StringsKt.T(this.X3) && iIntValue2 > 0) {
            this.X3 = strG1;
        }
        if ((iS2 == 1 && iIntValue2 - iS2 == 0) || !Intrinsics.e(this.X3, strG1)) {
            this.X3 = "";
            iIntValue2 = 0;
        }
        boolean zE = Intrinsics.e(this.X3, strG1);
        boolean z7 = iIntValue2 < iS2;
        if (z4 || this.Z2 || zE || !z7) {
            r3 = 0;
            z = false;
        } else {
            IFeatureFlags iFeatureFlagsE5 = E4();
            in.swiggy.android.repositories.interfaces.b bVar5 = this.W;
            if (bVar5 == null) {
                Intrinsics.l("xpExperimentContext");
                throw null;
            }
            boolean zO2 = com.facebook.appevents.j.O(iFeatureFlagsE5.getValue("android_enable_skip_to_dish_page"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
            boolean zEquals2 = ((in.swiggy.android.repositories.saveablecontexts.h) bVar5).b("search_skip_dish_add", "dish_page").equals("dish_page");
            if (!zO2 || zEquals2 || this.U3) {
                r3 = 0;
                z = false;
            } else {
                r3 = 0;
                z = true;
            }
        }
        if (z) {
            this.U3 = true;
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r3, r3, new SearchResultVMProvider$handleMenuCartItemNavigation$1(this, menuItemV2Entity2, r3), 3);
        }
        Double dF2 = menuItemV2Entity2.getData().getRestaurant().f();
        MovComputationType movComputationTypeE2 = menuItemV2Entity2.getData().getRestaurant().e();
        boolean z8 = z || this.U3;
        dF2.getClass();
        movComputationTypeE2.getClass();
        String str6 = menuItemV2Entity2.getData().getRestaurant().mId;
        k0Var.getClass();
        k0Var.g(z8, dF2, movComputationTypeE2, k0Var.f49384a, str6);
        this.X3 = strG1;
        if (StringsKt.T(strG1)) {
            return;
        }
        if (iS2 == 0) {
            linkedHashMap.remove(strG1);
        } else {
            linkedHashMap.put(strG1, Integer.valueOf(iS2));
        }
    }

    public final in.swiggy.android.mvvm.aarch.a Q4(in.swiggy.android.tejas.commons.error.s sVar) {
        in.swiggy.android.viewmodelfactoryutils.f fVarF = in.swiggy.android.viewmodelfactoryutils.error.e.f((in.swiggy.android.viewmodelfactoryutils.error.e) this.Q3.getF87262a(), sVar, this.B3, kotlin.collections.p0.e(new Pair("queryUniqueId", this.y3), new Pair("query", this.F2)), false, 8);
        fVarF.getClass();
        in.swiggy.android.searchcommons.error.c cVar = (in.swiggy.android.searchcommons.error.c) fVarF;
        if (!this.R2 || ((in.swiggy.android.commons.utils.contextservice.b) A4()).J()) {
            return cVar;
        }
        in.swiggy.android.doutils.viewmodels.b bVar = new in.swiggy.android.doutils.viewmodels.b();
        bVar.T3(in.swiggy.android.foodcartcommons.services.c.E(this.f63524e), new SearchResultVMProvider$getSearchErrorViewModel$1$1(0, this, o0.class, "retryDataHandler", "retryDataHandler()V", 0));
        return bVar;
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void R3() {
        ConsumerSingleObserver consumerSingleObserver = this.e3;
        if (consumerSingleObserver != null) {
            DisposableHelper.dispose(consumerSingleObserver);
        }
        if (this.J3 != null) {
            in.swiggy.android.searchpagecommons.o oVar = this.q;
            oVar.y();
            this.J3 = null;
            oVar.w(false);
        }
    }

    public final dagger.a R4() {
        dagger.a aVar = this.q2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("searchFilterStateManager");
        throw null;
    }

    public final dagger.b S4() {
        dagger.b bVar = this.X1;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("searchResultGutterViewModelMembersInjector");
        throw null;
    }

    public final String T4(String str) {
        str.getClass();
        HashMap map = this.O3;
        if (map.containsKey(str)) {
            String str2 = (String) map.get(str);
            if (str2 == null) {
                str2 = "";
            }
            if (str2.length() > 0) {
                return str2;
            }
        }
        return str;
    }

    public final SharedPreferences U4() {
        SharedPreferences sharedPreferences = this.V;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public final in.swiggy.android.smart_filters.g V4() {
        in.swiggy.android.smart_filters.g gVar = this.r2;
        if (gVar != null) {
            return gVar;
        }
        Intrinsics.l("smartFilterAnalyticsManager");
        throw null;
    }

    public final Pair W4(in.swiggy.android.tejas.feature.listing.facets.model.b bVar) {
        Object next;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (bVar != null) {
            List listL = bVar.a().l();
            String strI = null;
            if (listL != null) {
                Iterator it = listL.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((in.swiggy.android.tejas.feature.listing.facets.model.n) next).h());
                in.swiggy.android.tejas.feature.listing.facets.model.n nVar = (in.swiggy.android.tejas.feature.listing.facets.model.n) next;
                if (nVar != null) {
                    strI = nVar.i();
                }
            }
            ref$ObjectRef.f87429a = strI;
        }
        ArrayList arrayList = new ArrayList();
        Map map = this.t3;
        if (map != null) {
            Iterator it2 = map.values().iterator();
            while (it2.hasNext()) {
                Iterator it3 = ((List) it2.next()).iterator();
                while (it3.hasNext()) {
                    arrayList.add(((Facet) it3.next()).getTitle());
                }
            }
        }
        return new Pair(ref$ObjectRef.f87429a, arrayList.toString());
    }

    @Override // in.swiggy.android.searchcommons.s
    public final List X3(HashMap map) {
        ScreenName screenName;
        Object bVar;
        Integer intOrNull;
        String value;
        boolean zA = in.swiggy.android.perfmetrics.utils.b.f62146a.a(E4());
        boolean z = this.W2;
        in.swiggy.android.searchpagecommons.o oVar = this.q;
        if (z) {
            if (this.q3 || this.r3 || (!com.google.android.play.core.splitinstall.l.z(E4()) && ((value = E4().getValue("enable_instamart_search_new_shimmer")) == null || !com.facebook.appevents.j.O(value, com.facebook.appevents.j.O("true", false))))) {
                WidgetVariant widgetVariant = map != null ? (WidgetVariant) map.get(kotlin.jvm.internal.q.a(in.swiggy.android.interfaces.c.class)) : null;
                int iQ = this.E.a() ? com.google.android.play.core.appupdate.b.Q(16.0f, ((in.swiggy.android.commons.utils.contextservice.b) A4()).f31949a) : com.google.android.play.core.appupdate.b.Q(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((in.swiggy.android.commons.utils.contextservice.b) A4()).f31949a);
                int i2 = widgetVariant != null ? l0.f64069a[widgetVariant.ordinal()] : -1;
                if (i2 != 1) {
                    bVar = i2 != 2 ? new in.swiggy.android.searchresults.shimmer.c(iQ, E4()) : new in.swiggy.android.searchresults.shimmer.b(false, iQ, E4());
                } else {
                    bVar = new in.swiggy.android.searchresults.shimmer.b(true, iQ, E4());
                }
                return kotlin.collections.z.c(bVar);
            }
            oVar.z();
            if (com.google.android.play.core.splitinstall.l.z(E4()) && !((in.swiggy.android.instamart.repository.g) J4().get()).a().f54000c) {
                String value2 = E4().getValue("im_search_bar_animation_duration");
                long j2 = (value2 == null || (intOrNull = StringsKt.toIntOrNull(value2)) == null) ? Integer.parseInt("2000") : intOrNull.intValue();
                u1 u1Var = this.H2;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                this.H2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchResultVMProvider$startAISearchOnTimeout$1(j2, this, null), 3);
            }
            return kotlin.collections.z.c(new in.swiggy.android.pagination.viewmodels.b(-1, V3().a(in.swiggy.android.commonsui.ui.f.white)));
        }
        if (this.J3 != null) {
            oVar.A();
            oVar.B0.f(true);
            in.swiggy.android.searchresults.aisearchloader.f fVar = this.t2;
            if (fVar == null) {
                Intrinsics.l("aiSearchLoaderConfigProvider");
                throw null;
            }
            Map mapA = fVar.a();
            in.swiggy.android.commonsui.utils.dls.j jVar = this.v2;
            if (jVar != null) {
                return kotlin.collections.z.c(new in.swiggy.android.searchresults.aisearchloader.i(mapA, jVar));
            }
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        if (zA) {
            return kotlin.collections.z.c(new in.swiggy.android.searchcommons.t());
        }
        if (i5()) {
            screenName = ScreenName.SEARCH_RESULT_TOING;
        } else if (this.R2) {
            screenName = ScreenName.SEARCH_RESULT_DINEOUT;
        } else if (this.S2) {
            screenName = ScreenName.DO_EVENTS;
        } else if (this.U2) {
            screenName = ScreenName.SEARCH_RESULT_FOOD;
        } else {
            screenName = this.X2 ? ScreenName.GIFTING : ScreenName.SEARCH_RESULT;
        }
        in.swiggy.android.lottieloader.k kVar = this.y1;
        if (kVar != null) {
            return kotlin.collections.z.c(kVar.a(screenName, -1, new q(map, 15)));
        }
        Intrinsics.l("lottieLoaderFactory");
        throw null;
    }

    public final in.swiggy.android.repositories.listing.d X4() {
        in.swiggy.android.repositories.listing.d dVar = this.b2;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("sortFilterContext");
        throw null;
    }

    @Override // in.swiggy.android.searchcommons.s
    public final List Y3(boolean z) {
        if (in.swiggy.android.perfmetrics.utils.b.f62146a.a(E4())) {
            return kotlin.collections.z.c(new in.swiggy.android.searchcommons.t());
        }
        if (!z) {
            return kotlin.collections.z.c(new in.swiggy.android.pagination.viewmodels.b(-1, V3().a(in.swiggy.android.commonsui.ui.f.white)));
        }
        Set set = this.C1;
        if (set == null) {
            Intrinsics.l("imAiShimmerViewModelFactories");
            throw null;
        }
        if (((in.swiggy.android.instamart_widgets.searchresults.shimmer.b) CollectionsKt.V(set)) == null) {
            defpackage.e.f("Missing IIMSearchResultPageAIShimmerViewModelFactory binding");
            return null;
        }
        IFeatureFlags iFeatureFlagsE4 = E4();
        List list = (List) this.a4.get(this.F2);
        if (list == null) {
            list = EmptyList.f87280a;
        }
        list.getClass();
        q qVar = this.c4;
        qVar.getClass();
        return kotlin.collections.z.c(new in.swiggy.android.instamart_widgets.searchresults.shimmer.a(iFeatureFlagsE4, list, qVar));
    }

    public final in.swiggy.android.searchcommons.r Y4(String str) {
        return ((in.swiggy.android.searchcommons.g) this.K.b).get(str);
    }

    public final HashMap Z4(in.swiggy.android.tejas.feature.listing.navigation.model.d dVar, String str) {
        TabEntity tabEntity;
        Tab data;
        Tab data2;
        Tab data3;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB;
        List listE;
        String id = null;
        if (dVar == null || (cVarB = dVar.b()) == null || (listE = cVarB.e()) == null) {
            tabEntity = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listE) {
                if (((TabEntity) obj).getData().isSelected()) {
                    arrayList.add(obj);
                }
            }
            tabEntity = (TabEntity) CollectionsKt.firstOrNull(arrayList);
        }
        HashMap map = new HashMap();
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.cta.model.a.class);
        WidgetVariant widgetVariant = WidgetVariant.VARIANT_SEARCH;
        map.put(fVarA, widgetVariant);
        kotlin.jvm.internal.f fVarA2 = kotlin.jvm.internal.q.a(LabelEntity.class);
        WidgetVariant widgetVariant2 = WidgetVariant.VARIANT_V2;
        map.put(fVarA2, widgetVariant2);
        kotlin.jvm.internal.f fVarA3 = kotlin.jvm.internal.q.a(in.swiggy.android.searchcommons.q.class);
        WidgetVariant widgetVariant3 = WidgetVariant.VARIANT_V3;
        map.put(fVarA3, widgetVariant3);
        boolean z = this.W2;
        if (z || this.X2) {
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.facets.model.b.class), WidgetVariant.VARIANT_INSTAMART_SEARCH);
        } else {
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.facets.model.b.class), widgetVariant);
        }
        map.put(kotlin.jvm.internal.q.a(FilterUiType.class), T3() == FilterUiType.New ? WidgetVariant.VARIANT_NEW_FILTERS : WidgetVariant.DEFAULT);
        if (this.i2 == null) {
            Intrinsics.l("instamartDependenciesProvider");
            throw null;
        }
        if (z) {
            kotlin.jvm.internal.f fVarA4 = kotlin.jvm.internal.q.a(in.swiggy.android.widget.instamart.item.kit.marker.b.class);
            WidgetVariant widgetVariant4 = WidgetVariant.VARIANT_INSTAMART_SEARCH;
            map.put(fVarA4, widgetVariant4);
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.mxn.grid.nativemxn.u.class), widgetVariant4);
            map.put(kotlin.jvm.internal.q.a(InlineBannerEntity.class), widgetVariant4);
            map.put(kotlin.jvm.internal.q.a(OutOfStockEntity.class), widgetVariant4);
        } else {
            kotlin.jvm.internal.f fVarA5 = kotlin.jvm.internal.q.a(in.swiggy.android.widget.instamart.item.kit.marker.b.class);
            WidgetVariant widgetVariant5 = WidgetVariant.DEFAULT;
            map.put(fVarA5, widgetVariant5);
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.mxn.grid.nativemxn.u.class), widgetVariant5);
            map.put(kotlin.jvm.internal.q.a(InlineBannerEntity.class), widgetVariant5);
            map.put(kotlin.jvm.internal.q.a(OutOfStockEntity.class), widgetVariant5);
        }
        if (Intrinsics.e((tabEntity == null || (data3 = tabEntity.getData()) == null) ? null : data3.getId(), in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID) || str.equals(in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID)) {
            map.put(kotlin.jvm.internal.q.a(RestaurantEntity.class), widgetVariant2);
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.collection.model.f.class), widgetVariant2);
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.didyoumean.model.a.class), widgetVariant3);
            return map;
        }
        if (Intrinsics.e((tabEntity == null || (data2 = tabEntity.getData()) == null) ? null : data2.getId(), in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID) || str.equals(in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID)) {
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.didyoumean.model.a.class), widgetVariant3);
            map.put(kotlin.jvm.internal.q.a(MenuItemV2Entity.class), widgetVariant3);
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.removefilter.model.i.class), widgetVariant3);
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.collection.model.b.class), widgetVariant3);
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.searchcommons.q.class), widgetVariant3);
            return map;
        }
        if (tabEntity != null && (data = tabEntity.getData()) != null) {
            id = data.getId();
        }
        if (!Intrinsics.e(id, VoucherItemKt.DINEOUT) && !str.equals(VoucherItemKt.DINEOUT)) {
            return map;
        }
        map.put(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.facets.model.b.class), WidgetVariant.VARIANT_DINEOUT_SEARCH);
        this.u.getClass();
        map.putAll(kotlin.collections.o0.b(new Pair(kotlin.jvm.internal.q.a(in.swiggy.android.discovery.viewmodels.e.class), widgetVariant)));
        return map;
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void a4(int i2, int i3) {
        in.swiggy.android.searchcommons.tabs.n nVar = this.f64090l;
        if (nVar.f63566d.g().b == 0) {
            Lazy lazy = nVar.u;
            if (i3 == 2) {
                float f2 = i2 < ((Number) lazy.getF87262a()).intValue() ? 1.0f : 0.66f;
                if (nVar.r == f2) {
                    return;
                }
                nVar.i();
                nVar.r = f2;
                nVar.m(f2);
                return;
            }
            float fC = kotlin.ranges.r.c(1.0f - ((i2 / ((Number) lazy.getF87262a()).intValue()) * 0.33999997f), 0.66f, 1.0f);
            float f3 = nVar.r;
            if (f3 == fC) {
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f3, fC);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.addUpdateListener(new androidx.camera.view.l(nVar, 20));
            valueAnimatorOfFloat.addListener(new androidx.camera.view.n(nVar, 21));
            valueAnimatorOfFloat.start();
            nVar.q = valueAnimatorOfFloat;
        }
    }

    public final void a5(long j2, List list) {
        in.swiggy.android.widget.primaryfilters.b bVar;
        Map mapH;
        in.swiggy.android.searchresults.guidedsearch.a aVar;
        in.swiggy.android.widget.primaryfilters.b bVar2;
        Object next;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVarG;
        in.swiggy.android.searchresults.guidedsearch.d dVar = this.K3;
        dVar.getClass();
        list.getClass();
        if (dVar.d(j2)) {
            in.swiggy.android.searchresults.guidedsearch.b bVar3 = (in.swiggy.android.searchresults.guidedsearch.b) dVar.b;
            if (bVar3 == null || (bVar = bVar3.f64024a) == null) {
                bVar = (in.swiggy.android.widget.primaryfilters.b) dVar.f64030c;
            }
            if (bVar == null) {
                if (dVar.d(j2)) {
                    dVar.f64029a = null;
                    dVar.b = null;
                }
                aVar = null;
            } else {
                if (bVar3 != null && (bVar2 = bVar3.f64024a) != null) {
                    String str = bVar3.b;
                    if (str == null) {
                        eVarG = in.swiggy.android.searchresults.guidedsearch.d.g(bVar2);
                    } else {
                        List list2 = bVar2.F;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list2) {
                            if (obj instanceof in.swiggy.android.widget.primaryfilters.internal.e) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.e(((in.swiggy.android.widget.primaryfilters.internal.e) next).f76427a.g(), str));
                        in.swiggy.android.widget.primaryfilters.internal.e eVar = (in.swiggy.android.widget.primaryfilters.internal.e) next;
                        eVarG = eVar != null ? eVar.f76427a : null;
                    }
                    if (eVarG != null) {
                        bVar2.Q0(eVarG);
                    }
                }
                if (bVar3 != null) {
                    mapH = bVar3.f64025c;
                } else {
                    in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVarG2 = in.swiggy.android.searchresults.guidedsearch.d.g(bVar);
                    mapH = eVarG2 != null ? in.swiggy.android.searchresults.guidedsearch.d.h(eVarG2) : null;
                    if (mapH == null) {
                        mapH = kotlin.collections.p0.c();
                    }
                }
                if (dVar.d(j2)) {
                    dVar.f64029a = null;
                    dVar.b = null;
                }
                aVar = new in.swiggy.android.searchresults.guidedsearch.a(CollectionsKt.j0(list, kotlin.collections.z.c(bVar)), mapH);
            }
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return;
        }
        Map map = aVar.b;
        this.v3 = map.isEmpty() ? null : map;
        in.swiggy.android.searchcommons.s.Z3(this, aVar.f64023a, 0, 0, null, 62);
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void b4(int i2) {
        this.i3 = i2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    public final void b5(in.swiggy.android.tejas.feature.listing.navigation.model.d dVar, in.swiggy.android.tejas.feature.listing.l lVar) {
        String id;
        MartMenuItem data;
        MartMenuStoreInfo storeInfo;
        MartMenuItem data2;
        MartMenuStoreInfo storeInfo2;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB;
        List listE;
        Object next;
        if (dVar == null || (cVarB = dVar.b()) == null || (listE = cVarB.e()) == null) {
            id = null;
        } else {
            List list = listE;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TabEntity) it.next()).getData());
            }
            Iterator it2 = arrayList.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((Tab) next).isSelected());
            Tab tab = (Tab) next;
            if (tab != null) {
                id = tab.getId();
            } else {
                id = null;
            }
        }
        if (Intrinsics.e(id, OrderInfo.JOB_TYPE_INSTAMART) || this.W2) {
            List listI = lVar.i();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listI) {
                if (obj instanceof MartMenuItemEntity) {
                    arrayList2.add(obj);
                }
            }
            MartMenuItemEntity martMenuItemEntity = (MartMenuItemEntity) CollectionsKt.d0(arrayList2);
            if (martMenuItemEntity != null) {
                martMenuItemEntity.setLastItem(true);
            }
            this.M.f73254a = (martMenuItemEntity == null || (data2 = martMenuItemEntity.getData()) == null || (storeInfo2 = data2.getStoreInfo()) == null) ? null : storeInfo2.getStoreId();
            if (!this.z || martMenuItemEntity == null || (data = martMenuItemEntity.getData()) == null || (storeInfo = data.getStoreInfo()) == null) {
                return;
            }
            in.swiggy.android.instamart_base.store.l lVar2 = new in.swiggy.android.instamart_base.store.l(storeInfo.getStoreId(), (int) storeInfo.getStoreDetails().getMaxAllowedItemsInCart(), storeInfo.getStoreDetails().getMaxAllowedWeightInGrams(), storeInfo.getStoreDetails().getMaxAllowedCartVolumeInCc(), new in.swiggy.android.instamart_base.store.c(100000, 9999999.0d), null, 480);
            in.swiggy.android.imCart.y yVar = this.y;
            in.swiggy.android.imCart.e0 cart = yVar.getCart();
            if (cart instanceof in.swiggy.android.imCart.c0) {
                List list2 = ((in.swiggy.android.imCart.c0) cart).f52017a.f52260a;
                in.swiggy.android.instamart_base.store.m mVarL = in.swiggy.android.discovery.viewmodels.l.L(list2);
                List listC = kotlin.collections.z.c(lVar2);
                listC.getClass();
                List list3 = listC;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : list3) {
                    StoreType storeType = ((in.swiggy.android.instamart_base.store.l) obj2).f54250h;
                    Object arrayList3 = linkedHashMap.get(storeType);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap.put(storeType, arrayList3);
                    }
                    ((List) arrayList3).add(obj2);
                }
                int iA = kotlin.collections.o0.a(kotlin.collections.b0.q(list3, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA);
                for (Object obj3 : list3) {
                    linkedHashMap2.put(((in.swiggy.android.instamart_base.store.l) obj3).f54244a, obj3);
                }
                kotlin.collections.b0.r(linkedHashMap.values());
                for (in.swiggy.android.instamart_base.store.l lVar3 : mVarL.f54253c) {
                    String str = lVar3.f54244a;
                    str.getClass();
                    in.swiggy.android.instamart_base.store.l lVar4 = (in.swiggy.android.instamart_base.store.l) linkedHashMap2.get(str);
                    if (lVar4 == null || lVar3.f54250h != lVar4.f54250h) {
                    }
                }
                dagger.a aVar = this.y2;
                if (aVar == null) {
                    Intrinsics.l("storeIdLoggingUtil");
                    throw null;
                }
                ((in.swiggy.android.imCart.utils.c) aVar.get()).a(j(), in.swiggy.android.discovery.viewmodels.l.L(list2), new in.swiggy.android.instamart_base.store.m(kotlin.collections.z.c(lVar2)));
                yVar.P((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) L4()).f85010f.getValue());
                return;
            }
            yVar.I(lVar2, (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) L4()).f85010f.getValue(), j());
            Object obj4 = K4().get();
            obj4.getClass();
            ((in.swiggy.android.instamart.repository.k) obj4).j(kotlin.collections.z.c(storeInfo.getStoreId()), StoreType.PRIMARY);
        }
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void c4(in.swiggy.koordinates.core.e eVar) {
        eVar.getClass();
        String strM4 = M4();
        this.f64090l.a();
        this.n.K0();
        this.o.K0();
        ((in.swiggy.android.searchcommons.g) this.K.b).clear();
        this.O2.clear();
        j5(this, this.F2, C4(), this.N2, strM4, null, null, false, null, null, null, null, false, null, null, false, null, null, null, null, false, null, 67108840);
    }

    public final void c5(in.swiggy.android.searchcommons.r rVar, in.swiggy.android.tejas.feature.listing.navigation.model.d dVar, String str) throws JSONException {
        in.swiggy.android.feature.search.facets.f fVar = this.o;
        fVar.K0();
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = rVar.f63513d;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = rVar.b;
        C5(bVar, dVar, str);
        if (bVar != null) {
            in.swiggy.android.smart_filters.j jVar = this.J;
            if (jVar != null) {
                jVar.n = bVar2 != null;
            }
            fVar.F1(true);
            in.swiggy.android.smart_filters.g gVarV4 = V4();
            String str2 = this.F2;
            str2.getClass();
            gVarV4.b = str2;
            in.swiggy.android.tejas.feature.listing.facets.model.b bVarD = V4().d(rVar.b, rVar.f63513d, j(), W4(bVar2), rVar.f63520k, "");
            ((in.swiggy.android.smart_filters.f) R4().get()).c(dVar);
            fVar.y1(bVarD, null);
        }
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void d4(int i2) {
        this.h3 = i2;
    }

    /* JADX WARN: Code duplicated, block: B:261:0x0555  */
    /* JADX WARN: Code duplicated, block: B:263:0x0559  */
    /* JADX WARN: Code duplicated, block: B:265:0x0568  */
    /* JADX WARN: Code duplicated, block: B:267:0x0576  */
    /* JADX WARN: Code duplicated, block: B:268:0x0583  */
    /* JADX WARN: Code duplicated, block: B:271:0x0593  */
    /* JADX WARN: Code duplicated, block: B:272:0x0596  */
    /* JADX WARN: Code duplicated, block: B:274:0x059a  */
    /* JADX WARN: Code duplicated, block: B:276:0x059e  */
    /* JADX WARN: Code duplicated, block: B:283:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:286:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:293:0x0600  */
    /* JADX WARN: Code duplicated, block: B:294:0x0605  */
    /* JADX WARN: Code duplicated, block: B:296:0x060a  */
    /* JADX WARN: Code duplicated, block: B:302:0x061f  */
    /* JADX WARN: Code duplicated, block: B:305:0x0627  */
    /* JADX WARN: Code duplicated, block: B:307:0x0655  */
    /* JADX WARN: Code duplicated, block: B:309:0x0659  */
    /* JADX WARN: Code duplicated, block: B:314:0x0686  */
    /* JADX WARN: Code duplicated, block: B:315:0x068a  */
    /* JADX WARN: Code duplicated, block: B:317:0x068d  */
    /* JADX WARN: Code duplicated, block: B:318:0x0690  */
    /* JADX WARN: Code duplicated, block: B:320:0x0696  */
    /* JADX WARN: Code duplicated, block: B:321:0x069a  */
    /* JADX WARN: Code duplicated, block: B:330:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:332:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:334:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:339:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:341:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:345:0x0716  */
    /* JADX WARN: Code duplicated, block: B:349:0x0728  */
    /* JADX WARN: Code duplicated, block: B:351:0x0737  */
    /* JADX WARN: Code duplicated, block: B:356:0x075e  */
    /* JADX WARN: Code duplicated, block: B:361:0x076e  */
    /* JADX WARN: Code duplicated, block: B:364:0x0774  */
    /* JADX WARN: Code duplicated, block: B:476:0x095e  */
    /* JADX WARN: Code duplicated, block: B:507:0x0a4e  */
    /* JADX WARN: Code duplicated, block: B:573:0x0b92  */
    /* JADX WARN: Code duplicated, block: B:575:0x0b96  */
    /* JADX WARN: Code duplicated, block: B:576:0x0b9b  */
    /* JADX WARN: Code duplicated, block: B:580:0x0ba8  */
    /* JADX WARN: Code duplicated, block: B:582:0x0bed  */
    /* JADX WARN: Code duplicated, block: B:585:0x0bf7  */
    /* JADX WARN: Code duplicated, block: B:588:0x0c00  */
    /* JADX WARN: Code duplicated, block: B:591:0x0c0a  */
    /* JADX WARN: Code duplicated, block: B:594:0x0c2b  */
    /* JADX WARN: Code duplicated, block: B:597:0x0c37  */
    /* JADX WARN: Code duplicated, block: B:598:0x0c43  */
    /* JADX WARN: Code duplicated, block: B:601:0x0c4d  */
    /* JADX WARN: Code duplicated, block: B:604:0x0c56  */
    /* JADX WARN: Code duplicated, block: B:608:0x0c70  */
    /* JADX WARN: Code duplicated, block: B:612:0x0c8a  */
    /* JADX WARN: Code duplicated, block: B:617:0x0c9e  */
    /* JADX WARN: Code duplicated, block: B:621:0x0cb0  */
    /* JADX WARN: Code duplicated, block: B:626:0x0cc4  */
    /* JADX WARN: Code duplicated, block: B:629:0x0ce4  */
    /* JADX WARN: Code duplicated, block: B:674:0x07a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:0x067c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:0x06f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:677:0x06ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:0x0c67 A[EDGE_INSN: B:702:0x0c67->B:606:0x0c67 BREAK  A[LOOP:16: B:578:0x0ba0->B:605:0x0c5b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:704:0x0c5b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:706:0x0c92 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:708:0x0c84 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:0x0cb8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:713:0x0caa A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:351:0x0737, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v35, types: [in.swiggy.android.mvvm.services.k, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    public final Triple d5(in.swiggy.android.tejas.feature.listing.l lVar, String str, ArrayList arrayList, String str2, String str3, boolean z) throws Throwable {
        boolean z2;
        Throwable th;
        String str4;
        HighPriorityMetaData highPriorityMetaData;
        boolean z3;
        String str5;
        String str6;
        Object next;
        Object next2;
        Pair pair;
        Tab tab;
        String str7;
        Iterator it;
        boolean zHasNext;
        in.swiggy.android.feature.search.g0 g0Var;
        ?? r14;
        ArrayList arrayList2;
        in.swiggy.android.dish.dishviewmodels.u uVar;
        ArrayList arrayList3;
        in.swiggy.android.widget.rxcards.kit.contracts.g gVar;
        Function2 function2;
        in.swiggy.android.mvvm.base.a aVar;
        Map mapG;
        boolean z4;
        Map map;
        SearchResultVMProvider$setViewModelsCustomData$1$1 searchResultVMProvider$setViewModelsCustomData$1$1;
        String str8;
        in.swiggy.android.facets.a aVar2;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB;
        List listE;
        Object obj;
        Tab data;
        boolean z5;
        boolean z6;
        boolean z7;
        RequestContextMetadata contextMetadata;
        int i2;
        HashMap mapZ4;
        boolean z8;
        int i3;
        dagger.a aVar3;
        ListingCardEntity listingCardEntity;
        int i4;
        in.swiggy.android.mvvm.base.a aVarC;
        boolean z9;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar;
        boolean z10;
        in.swiggy.android.searchresults.interfaces.a aVar4;
        Object c0Var;
        String str9;
        AnalyticsData analyticsData;
        AnalyticsData analyticsData2;
        String context;
        AnalyticsData analyticsData3;
        String context2;
        in.swiggy.android.clusterwidget.k kVar;
        dagger.a aVar5;
        in.swiggy.android.listingkit.widgets.c cVar;
        dagger.a aVar6;
        dagger.a aVar7;
        LinkedHashMap linkedHashMapZ4;
        AnalyticsData analyticsData4;
        AnalyticsData analyticsData5;
        AnalyticsData analyticsDataCopyWithExtraParams;
        Map<String, String> extraData;
        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar2;
        AnalyticsData analyticsData6;
        AnalyticsData analyticsDataCopyWithExtraParams2;
        RequestContextMetadata contextMetadata2;
        HighPriorityMetaData highPriorityMetaData2;
        Map<String, String> context3;
        String id;
        List<TabEntity> listE2;
        ItemWidgetType itemWidgetTypeK;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB2;
        String value;
        List listF;
        Object next3;
        List listF2;
        Object next4;
        String str10;
        List listF3;
        Object next5;
        Boolean boolO;
        List listF4;
        Object next6;
        lVar.getClass();
        str2.getClass();
        boolean z11 = this.W2;
        if (z11 && com.google.android.play.core.splitinstall.l.z(E4()) && this.E3 && (listF4 = lVar.f()) != null && !listF4.isEmpty()) {
            Iterator it2 = listF4.iterator();
            do {
                if (!it2.hasNext()) {
                    next6 = null;
                    break;
                }
                next6 = it2.next();
            } while (!(((HomeConfig) next6) instanceof in.swiggy.android.tejas.im.configs.i));
            in.swiggy.android.tejas.im.configs.i iVar = next6 instanceof in.swiggy.android.tejas.im.configs.i ? (in.swiggy.android.tejas.im.configs.i) next6 : null;
            ((in.swiggy.android.instamart.repository.g) J4().get()).a().b = iVar != null ? Intrinsics.e(iVar.h(), Boolean.TRUE) : false;
        }
        if (this.E3 || lVar.e()) {
            this.Z2 = coil3.network.g.T(lVar, this.Z2, this.Y2);
        }
        if (z11 && (listF3 = lVar.f()) != null && !listF3.isEmpty()) {
            Iterator it3 = listF3.iterator();
            do {
                if (!it3.hasNext()) {
                    next5 = null;
                    break;
                }
                next5 = it3.next();
            } while (!(((HomeConfig) next5) instanceof in.swiggy.android.tejas.im.configs.i));
            in.swiggy.android.tejas.im.configs.i iVar2 = next5 instanceof in.swiggy.android.tejas.im.configs.i ? (in.swiggy.android.tejas.im.configs.i) next5 : null;
            this.Q2 = (iVar2 == null || (boolO = iVar2.o()) == null) ? false : boolO.booleanValue();
        }
        String str11 = "";
        if (z11 && this.E3) {
            Boolean boolValueOf = Boolean.valueOf(((in.swiggy.android.instamart.repository.g) J4().get()).a().b);
            in.swiggy.android.analytics.interfaces.a aVarK = k();
            String strJ = j();
            String str12 = this.F2;
            Object obj2 = K4().get();
            obj2.getClass();
            StoreType storeType = StoreType.PRIMARY;
            String strF = ((in.swiggy.android.instamart.repository.k) obj2).f(storeType);
            if (strF == null && (strF = y4(storeType)) == null) {
                strF = "";
            }
            Pair pair2 = new Pair("storeId", strF);
            in.swiggy.android.instamart.repository.k kVar2 = (in.swiggy.android.instamart.repository.k) K4().get();
            StoreType storeType2 = StoreType.SECONDARY;
            String strF2 = kVar2.f(storeType2);
            if (strF2 == null && (strF2 = y4(storeType2)) == null) {
                strF2 = "";
            }
            Pair pair3 = new Pair("secondaryStoreId", strF2);
            Pair pair4 = new Pair("bl", "IM");
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            th = null;
            z2 = z11;
            k().a(aVarK.v(9999, strJ, "impression-search-overview-event", str12, kotlin.collections.p0.g(pair2, pair3, pair4, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(this.A)), new Pair("ai_search", String.valueOf(boolValueOf)), new Pair("srp_load_latency_ms", String.valueOf(System.currentTimeMillis() - this.I2)), new Pair("widget_pagination_enabled", (!com.google.android.play.core.splitinstall.l.C(E4()) || (str10 = this.F3) == null || str10.length() == 0) ? "False" : "True"))));
        } else {
            z2 = z11;
            th = null;
        }
        if (z2) {
            in.swiggy.android.instamart_base.store.m mVarG = this.y.G();
            Lazy lazy = this.V3;
            if ((mVarG == null || ((Boolean) lazy.getF87262a()).booleanValue() || z) && (listF2 = lVar.f()) != null && !listF2.isEmpty()) {
                Iterator it4 = listF2.iterator();
                do {
                    if (!it4.hasNext()) {
                        next4 = th;
                        break;
                    }
                    next4 = it4.next();
                } while (!(((HomeConfig) next4) instanceof in.swiggy.android.tejas.im.configs.i));
                in.swiggy.android.tejas.im.configs.i iVar3 = next4 instanceof in.swiggy.android.tejas.im.configs.i ? (in.swiggy.android.tejas.im.configs.i) next4 : th;
                if (iVar3 != 0 && (!iVar3.j().isEmpty() || !((Boolean) lazy.getF87262a()).booleanValue())) {
                    dagger.a aVar8 = this.T1;
                    if (aVar8 == null) {
                        Intrinsics.l("instamartPageUseCase");
                        throw th;
                    }
                    ((in.swiggy.android.imCart.utils.b) aVar8.get()).b(iVar3, (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) L4()).f85010f.getValue(), j());
                    dagger.a aVar9 = this.T1;
                    if (aVar9 == null) {
                        Intrinsics.l("instamartPageUseCase");
                        throw th;
                    }
                    ((in.swiggy.android.imCart.utils.b) aVar9.get()).c(iVar3.j());
                }
            }
        }
        if (z2 && (listF = lVar.f()) != null && !listF.isEmpty()) {
            Iterator it5 = listF.iterator();
            do {
                if (!it5.hasNext()) {
                    next3 = th;
                    break;
                }
                next3 = it5.next();
            } while (!(((HomeConfig) next3) instanceof in.swiggy.android.tejas.im.configs.i));
            in.swiggy.android.tejas.im.configs.i iVar4 = next3 instanceof in.swiggy.android.tejas.im.configs.i ? (in.swiggy.android.tejas.im.configs.i) next3 : th;
            if (iVar4 != 0) {
                this.F3 = iVar4.n();
            }
        }
        MarketPlace marketPlace = (MarketPlace) CollectionsKt.firstOrNull(this.N2);
        if (Intrinsics.e(marketPlace != null ? marketPlace.getBusinessLineId() : th, "FOOD")) {
            String strH = lVar.h();
            in.swiggy.android.pageconfigs.d dVar = this.C;
            dVar.getClass();
            if (strH == null) {
                strH = "null";
            }
            dVar.t = strH;
            dVar.b(lVar.f());
        }
        List listI = lVar.i();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : listI) {
            if (obj3 instanceof MenuItemV2Entity) {
                arrayList4.add(obj3);
            }
        }
        MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) CollectionsKt.d0(arrayList4);
        if (menuItemV2Entity != null) {
            menuItemV2Entity.setLastItem(true);
        }
        Throwable th2 = th;
        this.j3.invoke(th2);
        HashMap map2 = this.T3;
        map2.put(str, th2);
        if (z2) {
            List listI2 = lVar.i();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : listI2) {
                if (obj4 instanceof in.swiggy.android.tejas.feature.listing.navigation.model.d) {
                    arrayList5.add(obj4);
                }
            }
            in.swiggy.android.tejas.feature.listing.navigation.model.d dVar2 = (in.swiggy.android.tejas.feature.listing.navigation.model.d) CollectionsKt.firstOrNull(arrayList5);
            if (dVar2 != null && (cVarB2 = dVar2.b()) != null) {
                ((in.swiggy.android.instamart.repository.g) J4().get()).a().f54001d = cVarB2.e().size() > 1 && !cVarB2.b() && (value = E4().getValue("enable_im_search_browsable")) != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O("true", false));
            }
        }
        List listI3 = lVar.i();
        listI3.getClass();
        if (z2) {
            ArrayList arrayList6 = this.f63529j;
            ArrayList arrayList7 = new ArrayList();
            for (Object obj5 : arrayList6) {
                if (obj5 instanceof in.swiggy.android.mxn.grid.nativemxn.u) {
                    arrayList7.add(obj5);
                }
            }
            ArrayList arrayList8 = new ArrayList(kotlin.collections.b0.q(arrayList7, 10));
            Iterator it6 = arrayList7.iterator();
            while (it6.hasNext()) {
                arrayList8.add(((in.swiggy.android.mxn.grid.nativemxn.u) it6.next()).f59351a);
            }
            ArrayList arrayList9 = new ArrayList(arrayList8);
            ArrayList arrayList10 = new ArrayList();
            for (Object obj6 : listI3) {
                if (obj6 instanceof GridEntity) {
                    arrayList10.add(obj6);
                }
            }
            arrayList9.addAll(arrayList10);
            Iterator it7 = arrayList9.iterator();
            int i5 = 1;
            while (it7.hasNext()) {
                GridWidgetItem widgetItem = ((GridEntity) it7.next()).getData().getWidgetItem();
                in.swiggy.android.tejas.commons.instamart.grid.models.a aVar10 = widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem : null;
                if (aVar10 != null && ((itemWidgetTypeK = aVar10.k()) == ItemWidgetType.VIEW_TYPE_OIC_V4 || itemWidgetTypeK == ItemWidgetType.VIEW_TYPE_OIC_V4_PRICE_FIRST || itemWidgetTypeK == ItemWidgetType.VIEW_TYPE_OPEN_ITEM_COLLECTION_V3)) {
                    aVar10.l(Integer.valueOf(i5));
                    i5++;
                }
            }
        }
        Iterator it8 = listI3.iterator();
        String str13 = str;
        int i6 = 0;
        int i7 = -1;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        ListingCardEntity listingCardEntity2 = null;
        ListingCardEntity listingCardEntity3 = null;
        ListingCardEntity listingCardEntity4 = null;
        while (true) {
            boolean zHasNext2 = it8.hasNext();
            Function1 function1 = this.w;
            boolean z15 = this.X2;
            String str14 = "query";
            String str15 = this.y3;
            Iterator it9 = it8;
            int i8 = i6;
            n nVar = this.H;
            if (!zHasNext2) {
                String str16 = str11;
                String str17 = str13;
                Object obj7 = "query";
                nVar.getClass();
                int i9 = 0;
                for (Object obj8 : arrayList) {
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.mvvm.base.a aVar11 = (in.swiggy.android.mvvm.base.a) obj8;
                    if (aVar11 instanceof in.swiggy.android.widget.rxcards.viewmodels.p) {
                        nVar.f64079j = i9;
                        break;
                    }
                    if (aVar11 instanceof in.swiggy.android.widget.rxcards.viewmodels.rig.r) {
                        nVar.f64080k = i9;
                        break;
                    }
                    if (aVar11 instanceof in.swiggy.android.widget_item_dinersone_restaurant_kit.e) {
                        nVar.f64081l = i9;
                        break;
                    }
                    i9 = i10;
                }
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity2;
                in.swiggy.android.tejas.feature.listing.navigation.model.d dVar3 = (in.swiggy.android.tejas.feature.listing.navigation.model.d) listingCardEntity3;
                Pair pairW4 = W4(bVar3);
                String str18 = (String) pairW4.f87263a;
                String str19 = (String) pairW4.b;
                if (dVar3 != null) {
                    RequestContextMetadata contextMetadata3 = dVar3.getContextMetadata();
                    if (contextMetadata3 == null) {
                        contextMetadata3 = new RequestContextMetadata(this.y3, "", null, null, 12, null);
                    }
                    Map<String, String> extraParams = contextMetadata3.getHighPriorityMetaData().getExtraParams();
                    if (str18 != null) {
                        extraParams.put("sort_by", str18);
                    }
                    extraParams.put("facet_enabled", str19);
                    dVar3.setContextMetadata(contextMetadata3);
                }
                if (dVar3 == null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(obj7, this.F2);
                    linkedHashMap.put("queryUniqueId", str15);
                    str4 = str17;
                    linkedHashMap.put("currentTab", str4);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (str18 != null) {
                    }
                    linkedHashMap2.put("facet_enabled", str19);
                    this.x2 = new HighPriorityMetaData(linkedHashMap, linkedHashMap2);
                } else {
                    str4 = str17;
                }
                in.swiggy.android.searchcommons.tabs.n nVar2 = this.f64090l;
                LinkedHashMap linkedHashMap3 = nVar2.s;
                if (dVar3 == null || (contextMetadata = dVar3.getContextMetadata()) == null || (highPriorityMetaData = contextMetadata.getHighPriorityMetaData()) == null) {
                    highPriorityMetaData = this.x2;
                }
                linkedHashMap3.put(str4, highPriorityMetaData);
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar4 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity4;
                Iterator it10 = lVar.i().iterator();
                int i11 = 0;
                while (true) {
                    if (!it10.hasNext()) {
                        i11 = -1;
                        break;
                    }
                    if (((ListingCardEntity) it10.next()) instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                        break;
                    }
                    i11++;
                }
                boolean z16 = i11 == 1;
                boolean zF5 = f5(this.P3, str);
                boolean z17 = zF5 && lVar.i().size() < 3;
                if (zF5) {
                    List listI4 = lVar.i();
                    ArrayList arrayList11 = new ArrayList();
                    Iterator it11 = listI4.iterator();
                    while (it11.hasNext()) {
                        Object next7 = it11.next();
                        Iterator it12 = it11;
                        if (next7 instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                            arrayList11.add(next7);
                        }
                        it11 = it12;
                    }
                    if (arrayList11.isEmpty()) {
                        z5 = false;
                        break;
                    }
                    Iterator it13 = arrayList11.iterator();
                    while (true) {
                        if (!it13.hasNext()) {
                            z5 = false;
                            break;
                        }
                        in.swiggy.android.tejas.feature.listing.facets.model.b bVar5 = (in.swiggy.android.tejas.feature.listing.facets.model.b) it13.next();
                        if (bVar5.a().p() && bVar5.a().o() == UIType.SWIGGY_AI) {
                            z5 = true;
                            break;
                        }
                    }
                    List listI5 = lVar.i();
                    if ((listI5 instanceof Collection) && listI5.isEmpty()) {
                        z6 = z5;
                        z7 = false;
                    } else {
                        Iterator it14 = listI5.iterator();
                        while (true) {
                            if (it14.hasNext()) {
                                ListingCardEntity listingCardEntity5 = (ListingCardEntity) it14.next();
                                z6 = z5;
                                if ((listingCardEntity5 instanceof RestaurantEntity) || (listingCardEntity5 instanceof DinersoneRestaurantEntity) || (listingCardEntity5 instanceof GridEntity) || (listingCardEntity5 instanceof RIGEntity)) {
                                    z7 = true;
                                } else {
                                    z5 = z6;
                                }
                            } else {
                                z6 = z5;
                                z7 = false;
                            }
                        }
                    }
                    if (!z6 || z7) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                } else {
                    z3 = false;
                }
                if (z17 || z3) {
                    ThemeType themeType = this.f63524e;
                    if (!in.swiggy.android.menu.header.s.w(themeType) || in.swiggy.android.foodcartcommons.services.c.E(themeType)) {
                        arrayList.add(new in.swiggy.android.searchcommons.error.a(V3(), z16));
                    } else {
                        in.swiggy.android.doutils.viewmodels.a aVar12 = new in.swiggy.android.doutils.viewmodels.a();
                        int iC = ((in.swiggy.android.commons.utils.contextservice.b) A4()).b.c();
                        aVar12.f47373h.f(in.swiggy.android.mxn.h.scenes_search_error_bg);
                        aVar12.q.f(str16);
                        aVar12.p.f(false);
                        aVar12.n.f(com.google.android.play.core.appupdate.b.Q(100.0f, ((in.swiggy.android.commons.utils.contextservice.b) A4()).f31949a));
                        float f2 = iC;
                        aVar12.f47374i.f(Integer.valueOf((int) (f2 - (0.15f * f2))));
                        aVar12.f47375j.f(P4().getString(m.nothin_showed_up));
                        aVar12.f47377l.f(P4().getString(m.Try_different_keyword_and_give_it_a_go));
                        TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                        aVar12.f47376k.f(textColor);
                        aVar12.f47378m.f(textColor);
                        aVar12.o.f(i.search_error_table);
                        arrayList.add(aVar12);
                    }
                }
                if (this.E3) {
                    if (i11 != -1) {
                        List listI6 = lVar.i();
                        ArrayList arrayList12 = new ArrayList();
                        int i12 = 0;
                        for (Iterator it15 = listI6.iterator(); it15.hasNext(); it15 = it15) {
                            Object next8 = it15.next();
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                kotlin.collections.a0.p();
                                throw null;
                            }
                            ListingCardEntity listingCardEntity6 = (ListingCardEntity) next8;
                            in.swiggy.android.tejas.feature.listing.facets.model.b bVar6 = listingCardEntity6 instanceof in.swiggy.android.tejas.feature.listing.facets.model.b ? (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity6 : null;
                            if (bVar6 == null) {
                                pair = null;
                            } else {
                                if (!bVar6.a().p()) {
                                    bVar6 = null;
                                }
                                if (bVar6 != null) {
                                    pair = new Pair(Integer.valueOf(i12), bVar6);
                                } else {
                                    pair = null;
                                }
                            }
                            if (pair != null) {
                                arrayList12.add(pair);
                            }
                            i12 = i13;
                        }
                        ArrayList arrayList13 = new ArrayList();
                        for (Object obj9 : arrayList) {
                            if (obj9 instanceof in.swiggy.android.feature.search.facets.f) {
                                arrayList13.add(obj9);
                            }
                        }
                        Iterator it16 = arrayList12.iterator();
                        while (true) {
                            if (!it16.hasNext()) {
                                str5 = str15;
                                next = null;
                                break;
                            }
                            next = it16.next();
                            str5 = str15;
                            if (((in.swiggy.android.tejas.feature.listing.facets.model.b) ((Pair) next).b).a().o() != UIType.SWIGGY_AI) {
                                break;
                            }
                            str15 = str5;
                        }
                        Pair pair5 = (Pair) next;
                        Iterator it17 = arrayList12.iterator();
                        do {
                            if (!it17.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it17.next();
                        } while (!w5((in.swiggy.android.tejas.feature.listing.facets.model.b) ((Pair) next2).b, dVar3, str));
                        Pair pair6 = (Pair) next2;
                        in.swiggy.android.feature.search.facets.f fVar = pair5 != null ? (in.swiggy.android.feature.search.facets.f) CollectionsKt.W(arrayList12.indexOf(pair5), arrayList13) : null;
                        this.L2 = fVar;
                        if (pair5 == null || z15) {
                            function1.invoke(new i0(null, -1));
                        } else {
                            function1.invoke(new i0(fVar, ((Number) pair5.f87263a).intValue()));
                        }
                        in.swiggy.android.feature.search.facets.f fVar2 = pair6 != null ? (in.swiggy.android.feature.search.facets.f) CollectionsKt.W(arrayList12.indexOf(pair6), arrayList13) : null;
                        if (pair6 == null || fVar2 == null || z15 != 0) {
                            str6 = null;
                            this.M2 = null;
                            function1.invoke(new j0(null, -1));
                        } else {
                            fVar2.F1(true);
                            this.M2 = fVar2;
                            function1.invoke(new j0(fVar2, ((Number) pair6.f87263a).intValue()));
                        }
                    } else {
                        str5 = str15;
                        str6 = null;
                        this.L2 = null;
                        this.M2 = null;
                        function1.invoke(new i0(null, -1));
                        function1.invoke(new j0(null, -1));
                    }
                    lVar = lVar;
                    b5(dVar3, lVar);
                    if (dVar3 != null || (cVarB = dVar3.b()) == null || (listE = cVarB.e()) == null) {
                        tab = nVar2.v;
                        if (tab != null) {
                            String title = tab.getTitle();
                            str7 = title;
                        } else {
                            str7 = str6;
                        }
                    } else {
                        Iterator it18 = listE.iterator();
                        while (true) {
                            if (!it18.hasNext()) {
                                obj = str6;
                                break;
                            }
                            Object next9 = it18.next();
                            if (((TabEntity) next9).getData().isSelected()) {
                                obj = next9;
                                break;
                            }
                        }
                        TabEntity tabEntity = (TabEntity) obj;
                        if (tabEntity == null || (data = tabEntity.getData()) == null || (title = data.getTitle()) == null) {
                            tab = nVar2.v;
                            if (tab != null) {
                                String title2 = tab.getTitle();
                                str7 = title2;
                            } else {
                                str7 = str6;
                            }
                        } else {
                            str7 = title2;
                        }
                    }
                    it = arrayList.iterator();
                    while (true) {
                        zHasNext = it.hasNext();
                        g0Var = this.u;
                        if (zHasNext) {
                            break;
                        }
                        aVar = (in.swiggy.android.mvvm.base.a) it.next();
                        Object obj10 = obj7;
                        in.swiggy.android.tejas.feature.listing.facets.model.b bVar7 = bVar3;
                        mapG = kotlin.collections.p0.g(new Pair(obj7, str2), new Pair("submitAction", this.z3), new Pair("suggestType", str3), new Pair(APIConstants.PAYMENT_API_META_DATA, this.o3), new Pair("tab_name", str7));
                        g0Var.getClass();
                        aVar.getClass();
                        z4 = aVar instanceof in.swiggy.android.menucommons.intefaces.f;
                        if (z4) {
                            ((in.swiggy.android.menucommons.intefaces.f) aVar).B3(mapG);
                        }
                        if (aVar instanceof in.swiggy.android.widget.item.unserviceable.restaurant.d) {
                            ((in.swiggy.android.widget.item.unserviceable.restaurant.d) aVar).f74557j = mapG;
                        }
                        map = this.N;
                        if (z4) {
                            ((in.swiggy.android.menucommons.intefaces.f) aVar).A0(map);
                        }
                        if (aVar instanceof in.swiggy.android.mxn.interfaces.a) {
                            ((in.swiggy.android.mxn.interfaces.a) aVar).t(map);
                        }
                        String str20 = str7;
                        searchResultVMProvider$setViewModelsCustomData$1$1 = new SearchResultVMProvider$setViewModelsCustomData$1$1(0, this, o0.class, "clearFilterCategory", "clearFilterCategory()V", 0);
                        if (aVar instanceof in.swiggy.android.searchresults.removefilter.a) {
                            ((in.swiggy.android.searchresults.removefilter.a) aVar).f64105j = searchResultVMProvider$setViewModelsCustomData$1$1;
                        }
                        str5.getClass();
                        if (aVar instanceof in.swiggy.android.searchresultskit.interfaces.c) {
                            in.swiggy.android.searchresultskit.interfaces.c cVar2 = (in.swiggy.android.searchresultskit.interfaces.c) aVar;
                            cVar2.o1(str2);
                            str8 = str5;
                            cVar2.C(str8);
                        } else {
                            str8 = str5;
                        }
                        aVar2 = this.n.d2;
                        if (aVar instanceof in.swiggy.android.feature.search.facets.f) {
                            ((in.swiggy.android.feature.search.facets.f) aVar).d2 = aVar2;
                        }
                        if (aVar instanceof in.swiggy.android.widget.inlineFilters.viewmodels.g) {
                            ((in.swiggy.android.widget.inlineFilters.viewmodels.g) aVar).O = aVar2;
                        }
                        bVar3 = bVar7;
                        str5 = str8;
                        str6 = null;
                        obj7 = obj10;
                        str7 = str20;
                    }
                    in.swiggy.android.tejas.feature.listing.facets.model.b bVar8 = bVar3;
                    r14 = str6;
                    n4(arrayList, dVar3, str, z16);
                    if (!z2) {
                        ListingDecoratorEngineSource listingDecoratorEngineSource = ListingDecoratorEngineSource.SEARCH;
                        g0Var.getClass();
                        e.b(arrayList, r14, listingDecoratorEngineSource, g0Var, 2);
                    }
                    g0Var.getClass();
                    arrayList2 = new ArrayList();
                    for (Object obj11 : arrayList) {
                        if (obj11 instanceof in.swiggy.android.dish.dishviewmodels.u) {
                            arrayList2.add(obj11);
                        }
                    }
                    uVar = (in.swiggy.android.dish.dishviewmodels.u) CollectionsKt.firstOrNull(arrayList2);
                    if (uVar != null) {
                        uVar.C = true;
                    }
                    arrayList3 = new ArrayList();
                    for (Object obj12 : arrayList) {
                        if (obj12 instanceof in.swiggy.android.widget.rxcards.kit.contracts.g) {
                            arrayList3.add(obj12);
                        }
                    }
                    gVar = (in.swiggy.android.widget.rxcards.kit.contracts.g) CollectionsKt.firstOrNull(arrayList3);
                    if (gVar != null) {
                        ((in.swiggy.android.widget.rxcards.viewmodels.p) gVar).f78007l = true;
                    }
                    v4(lVar, arrayList);
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), r14, new SearchResultVMProvider$handleSuccessResponse$$inlined$uiScope$1(r14, this, lVar), 2);
                    function2 = this.m3;
                    if (function2 != null) {
                        function2.invoke(lVar.f(), Boolean.valueOf(this.E3));
                    }
                    return new Triple(bVar8, dVar3, bVar4);
                }
                str5 = str15;
                str6 = null;
                b5(dVar3, lVar);
                if (dVar3 != null) {
                    tab = nVar2.v;
                    if (tab != null) {
                        String title3 = tab.getTitle();
                        str7 = title3;
                    } else {
                        str7 = str6;
                    }
                } else {
                    tab = nVar2.v;
                    if (tab != null) {
                        String title4 = tab.getTitle();
                        str7 = title4;
                    } else {
                        str7 = str6;
                    }
                }
                it = arrayList.iterator();
                while (true) {
                    zHasNext = it.hasNext();
                    g0Var = this.u;
                    if (zHasNext) {
                        break;
                        break;
                    }
                    aVar = (in.swiggy.android.mvvm.base.a) it.next();
                    Object obj13 = obj7;
                    in.swiggy.android.tejas.feature.listing.facets.model.b bVar9 = bVar3;
                    mapG = kotlin.collections.p0.g(new Pair(obj7, str2), new Pair("submitAction", this.z3), new Pair("suggestType", str3), new Pair(APIConstants.PAYMENT_API_META_DATA, this.o3), new Pair("tab_name", str7));
                    g0Var.getClass();
                    aVar.getClass();
                    z4 = aVar instanceof in.swiggy.android.menucommons.intefaces.f;
                    if (z4) {
                        ((in.swiggy.android.menucommons.intefaces.f) aVar).B3(mapG);
                    }
                    if (aVar instanceof in.swiggy.android.widget.item.unserviceable.restaurant.d) {
                        ((in.swiggy.android.widget.item.unserviceable.restaurant.d) aVar).f74557j = mapG;
                    }
                    map = this.N;
                    if (z4) {
                        ((in.swiggy.android.menucommons.intefaces.f) aVar).A0(map);
                    }
                    if (aVar instanceof in.swiggy.android.mxn.interfaces.a) {
                        ((in.swiggy.android.mxn.interfaces.a) aVar).t(map);
                    }
                    String str21 = str7;
                    searchResultVMProvider$setViewModelsCustomData$1$1 = new SearchResultVMProvider$setViewModelsCustomData$1$1(0, this, o0.class, "clearFilterCategory", "clearFilterCategory()V", 0);
                    if (aVar instanceof in.swiggy.android.searchresults.removefilter.a) {
                        ((in.swiggy.android.searchresults.removefilter.a) aVar).f64105j = searchResultVMProvider$setViewModelsCustomData$1$1;
                    }
                    str5.getClass();
                    if (aVar instanceof in.swiggy.android.searchresultskit.interfaces.c) {
                        in.swiggy.android.searchresultskit.interfaces.c cVar3 = (in.swiggy.android.searchresultskit.interfaces.c) aVar;
                        cVar3.o1(str2);
                        str8 = str5;
                        cVar3.C(str8);
                    } else {
                        str8 = str5;
                    }
                    aVar2 = this.n.d2;
                    if (aVar instanceof in.swiggy.android.feature.search.facets.f) {
                        ((in.swiggy.android.feature.search.facets.f) aVar).d2 = aVar2;
                    }
                    if (aVar instanceof in.swiggy.android.widget.inlineFilters.viewmodels.g) {
                        ((in.swiggy.android.widget.inlineFilters.viewmodels.g) aVar).O = aVar2;
                    }
                    bVar3 = bVar9;
                    str5 = str8;
                    str6 = null;
                    obj7 = obj13;
                    str7 = str21;
                }
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar10 = bVar3;
                r14 = str6;
                n4(arrayList, dVar3, str, z16);
                if (!z2) {
                    ListingDecoratorEngineSource listingDecoratorEngineSource2 = ListingDecoratorEngineSource.SEARCH;
                    g0Var.getClass();
                    e.b(arrayList, r14, listingDecoratorEngineSource2, g0Var, 2);
                }
                g0Var.getClass();
                arrayList2 = new ArrayList();
                while (r3.hasNext()) {
                    if (obj11 instanceof in.swiggy.android.dish.dishviewmodels.u) {
                        arrayList2.add(obj11);
                    }
                }
                uVar = (in.swiggy.android.dish.dishviewmodels.u) CollectionsKt.firstOrNull(arrayList2);
                if (uVar != null) {
                    uVar.C = true;
                }
                arrayList3 = new ArrayList();
                while (r3.hasNext()) {
                    if (obj12 instanceof in.swiggy.android.widget.rxcards.kit.contracts.g) {
                        arrayList3.add(obj12);
                    }
                }
                gVar = (in.swiggy.android.widget.rxcards.kit.contracts.g) CollectionsKt.firstOrNull(arrayList3);
                if (gVar != null) {
                    ((in.swiggy.android.widget.rxcards.viewmodels.p) gVar).f78007l = true;
                }
                v4(lVar, arrayList);
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), r14, new SearchResultVMProvider$handleSuccessResponse$$inlined$uiScope$1(r14, this, lVar), 2);
                function2 = this.m3;
                if (function2 != null) {
                    function2.invoke(lVar.f(), Boolean.valueOf(this.E3));
                }
                return new Triple(bVar10, dVar3, bVar4);
            }
            Object next10 = it9.next();
            int i14 = i8 + 1;
            if (i8 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            ListingCardEntity listingCardEntity7 = (ListingCardEntity) next10;
            int i15 = i7;
            boolean z18 = listingCardEntity7 instanceof in.swiggy.android.tejas.feature.listing.navigation.model.d;
            in.swiggy.android.smart_filters.j jVar = this.J;
            if (z18) {
                in.swiggy.android.tejas.feature.listing.navigation.model.d dVar4 = (in.swiggy.android.tejas.feature.listing.navigation.model.d) listingCardEntity7;
                in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB3 = dVar4.b();
                if (cVarB3 == null || (listE2 = cVarB3.e()) == null) {
                    id = str;
                } else {
                    id = str;
                    for (TabEntity tabEntity2 : listE2) {
                        if (tabEntity2.getData().isSelected()) {
                            id = tabEntity2.getData().getId();
                        }
                    }
                }
                nVar.getClass();
                id.getClass();
                nVar.f64082m = id;
                dVar4.setAnalyticsData(new AnalyticsData(j(), null, null, null, null, null, null, null, 254, null));
                AnalyticsData analyticsData7 = dVar4.getAnalyticsData();
                dVar4.setAnalyticsData(analyticsData7 != null ? analyticsData7.copyWithExtraParams(z4(listingCardEntity7, dVar4.getWidgetId())) : null);
                if (jVar != null) {
                    Map mapC = dVar4.b().c();
                    mapC.getClass();
                    jVar.f64471h = mapC;
                }
                this.N = dVar4.b().c();
                listingCardEntity = listingCardEntity7;
                listingCardEntity3 = listingCardEntity;
                str13 = id;
                z12 = true;
            } else {
                if (listingCardEntity7 instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                    in.swiggy.android.tejas.feature.listing.facets.model.b bVar11 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity7;
                    if (!w5(bVar11, (in.swiggy.android.tejas.feature.listing.navigation.model.d) listingCardEntity3, str) && (!bVar11.a().p() || z15 || bVar11.a().o() == UIType.SWIGGY_AI)) {
                        if (bVar11.a().o() == UIType.SWIGGY_AI) {
                            p4(bVar11, listingCardEntity7, true);
                            listingCardEntity4 = listingCardEntity7;
                        } else {
                            p4(bVar11, listingCardEntity7, true);
                            listingCardEntity2 = listingCardEntity7;
                        }
                        AnalyticsData analyticsData8 = bVar11.getAnalyticsData();
                        bVar11.setAnalyticsData(analyticsData8 != null ? analyticsData8.copyWithExtraParams(z4(listingCardEntity7, bVar11.getWidgetId())) : null);
                        listingCardEntity = listingCardEntity7;
                        z13 = true;
                    } else {
                        if (listingCardEntity7 instanceof in.swiggy.android.tejas.feature.listing.presearchquery.model.b) {
                            bVar2 = (in.swiggy.android.tejas.feature.listing.presearchquery.model.b) listingCardEntity7;
                            if (bVar2.a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_PREDICTED_SEARCHES) {
                                this.j3.invoke(listingCardEntity7);
                                map2.put(str13, listingCardEntity7);
                                analyticsData6 = bVar2.getAnalyticsData();
                                if (analyticsData6 != null) {
                                    analyticsDataCopyWithExtraParams2 = analyticsData6.copyWithExtraParams(z4(listingCardEntity7, bVar2.getWidgetId()));
                                } else {
                                    analyticsDataCopyWithExtraParams2 = null;
                                }
                                bVar2.setAnalyticsData(analyticsDataCopyWithExtraParams2);
                                listingCardEntity = listingCardEntity7;
                                z14 = true;
                            }
                        }
                        if (z12) {
                            i2 = i8 - 1;
                        } else {
                            i2 = i8;
                        }
                        if (z13) {
                            i2--;
                        }
                        if (z14) {
                            i2--;
                        }
                        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar5 = (in.swiggy.android.tejas.feature.listing.navigation.model.d) listingCardEntity3;
                        mapZ4 = Z4(dVar5, str);
                        if (!(listingCardEntity7 instanceof RIGEntity) || (listingCardEntity7 instanceof GridEntity)) {
                            z8 = false;
                            p4((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity2, listingCardEntity7, false);
                            q4((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity4, listingCardEntity7);
                            o4(listingCardEntity7);
                        } else {
                            z8 = false;
                        }
                        if (listingCardEntity7 instanceof RestaurantEntity) {
                            p4((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity2, listingCardEntity7, z8);
                            q4((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity4, listingCardEntity7);
                            o4(listingCardEntity7);
                            RestaurantEntity restaurantEntity = (RestaurantEntity) listingCardEntity7;
                            linkedHashMapZ4 = z4(listingCardEntity7, restaurantEntity.getWidgetId());
                            analyticsData4 = restaurantEntity.getAnalyticsData();
                            if (analyticsData4 != null && (extraData = analyticsData4.getExtraData()) != null) {
                                linkedHashMapZ4.putAll(extraData);
                            }
                            analyticsData5 = restaurantEntity.getAnalyticsData();
                            if (analyticsData5 != null) {
                                analyticsDataCopyWithExtraParams = analyticsData5.copyWithExtraParams(linkedHashMapZ4);
                            } else {
                                analyticsDataCopyWithExtraParams = null;
                            }
                            restaurantEntity.setAnalyticsData(analyticsDataCopyWithExtraParams);
                        }
                        if (Intrinsics.e(str13, in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID) || !listingCardEntity7.getIsMenuVisitable()) {
                            i3 = i15;
                        } else {
                            i3 = i15 + 1;
                            i2 = i3;
                        }
                        aVar3 = this.Y;
                        if (aVar3 != null) {
                            Intrinsics.l("viewModelFactory");
                            throw null;
                        }
                        Object obj14 = aVar3.get();
                        obj14.getClass();
                        int i16 = i3;
                        str14 = "query";
                        str11 = str11;
                        String str22 = str13;
                        listingCardEntity = listingCardEntity7;
                        i4 = i2;
                        aVarC = ((in.swiggy.android.viewmodelfactoryutils.l) obj14).c(i4, listingCardEntity, arrayList, mapZ4, this.W3, new q(this, 6), O4());
                        if (aVarC == null) {
                            aVar7 = this.p0;
                            if (aVar7 != null) {
                                Intrinsics.l("widgetRegistry");
                                throw null;
                            }
                            aVarC = ((in.swiggy.android.listingkit.widgets.c) aVar7.get()).a(i4, this.W3, listingCardEntity, O4(), mapZ4, new q(this, 7));
                        }
                        z9 = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b;
                        if (z9) {
                            bVar = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
                        } else {
                            bVar = null;
                        }
                        if (bVar == null) {
                            z10 = z9;
                        } else {
                            z10 = z9;
                            if (aVarC instanceof in.swiggy.android.searchresults.interfaces.a) {
                                aVar4 = (in.swiggy.android.searchresults.interfaces.a) aVarC;
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null && w5(bVar, dVar5, str)) {
                                in.swiggy.android.smart_filters.g gVarV4 = V4();
                                in.swiggy.android.searchresults.interfaces.a aVar13 = aVar4;
                                String str23 = this.F2;
                                str23.getClass();
                                gVarV4.b = str23;
                                in.swiggy.android.discovery.viewmodels.e eVar = (in.swiggy.android.discovery.viewmodels.e) aVar13;
                                eVar.o = jVar;
                                eVar.a2();
                            }
                        }
                        if (aVarC instanceof in.swiggy.android.clusterwidget.k) {
                            kVar = (in.swiggy.android.clusterwidget.k) aVarC;
                            aVar5 = this.p0;
                            if (aVar5 != null) {
                                Intrinsics.l("widgetRegistry");
                                throw null;
                            }
                            Object obj15 = aVar5.get();
                            obj15.getClass();
                            cVar = (in.swiggy.android.listingkit.widgets.c) obj15;
                            aVar6 = this.Y;
                            if (aVar6 != null) {
                                Intrinsics.l("viewModelFactory");
                                throw null;
                            }
                            Object obj16 = aVar6.get();
                            obj16.getClass();
                            in.swiggy.android.clusterwidget.k.I0(kVar, cVar, (in.swiggy.android.viewmodelfactoryutils.l) obj16, mapZ4, this.F, null, 112);
                        } else if (aVarC instanceof in.swiggy.android.interfaces.c) {
                            if (z10 || !w5((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity, dVar5, str)) {
                                c0Var = new c0(new r(aVarC, 1));
                            } else {
                                c0Var = new e0(new r(aVarC, 0));
                            }
                            function1.invoke(c0Var);
                        }
                        if (aVarC instanceof in.swiggy.android.widget_item_dinersone_restaurant_kit.e) {
                            str9 = this.x3;
                            in.swiggy.android.widget_item_dinersone_restaurant.c cVar4 = (in.swiggy.android.widget_item_dinersone_restaurant.c) ((in.swiggy.android.widget_item_dinersone_restaurant_kit.e) aVarC);
                            DinersoneRestaurantEntity dinersoneRestaurantEntity = cVar4.f79297k;
                            analyticsData = dinersoneRestaurantEntity.getAnalyticsData();
                            if (analyticsData != null) {
                                analyticsData.setContext(analyticsData.getContext() + "~~entity=" + str9);
                            }
                            analyticsData2 = dinersoneRestaurantEntity.getAnalyticsData();
                            if (analyticsData2 != null || (context = analyticsData2.getContext()) == null) {
                                context = str11;
                            }
                            cVar4.f69572d = context;
                            analyticsData3 = dinersoneRestaurantEntity.getAnalyticsData();
                            if (analyticsData3 != null || (context2 = analyticsData3.getContext()) == null) {
                                context2 = str11;
                            }
                            cVar4.f69575g = context2;
                        }
                        if (aVarC != null) {
                            arrayList.add(aVarC);
                        }
                        i15 = i16;
                        str13 = str22;
                    }
                } else {
                    if (listingCardEntity7 instanceof in.swiggy.android.tejas.feature.listing.presearchquery.model.b) {
                        bVar2 = (in.swiggy.android.tejas.feature.listing.presearchquery.model.b) listingCardEntity7;
                        if (bVar2.a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_PREDICTED_SEARCHES) {
                            this.j3.invoke(listingCardEntity7);
                            map2.put(str13, listingCardEntity7);
                            analyticsData6 = bVar2.getAnalyticsData();
                            if (analyticsData6 != null) {
                                analyticsDataCopyWithExtraParams2 = analyticsData6.copyWithExtraParams(z4(listingCardEntity7, bVar2.getWidgetId()));
                            } else {
                                analyticsDataCopyWithExtraParams2 = null;
                            }
                            bVar2.setAnalyticsData(analyticsDataCopyWithExtraParams2);
                            listingCardEntity = listingCardEntity7;
                            z14 = true;
                        }
                    }
                    if (z12) {
                        i2 = i8 - 1;
                    } else {
                        i2 = i8;
                    }
                    if (z13) {
                        i2--;
                    }
                    if (z14) {
                        i2--;
                    }
                    in.swiggy.android.tejas.feature.listing.navigation.model.d dVar6 = (in.swiggy.android.tejas.feature.listing.navigation.model.d) listingCardEntity3;
                    mapZ4 = Z4(dVar6, str);
                    if (listingCardEntity7 instanceof RIGEntity) {
                        z8 = false;
                        p4((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity2, listingCardEntity7, false);
                        q4((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity4, listingCardEntity7);
                        o4(listingCardEntity7);
                    } else {
                        z8 = false;
                        p4((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity2, listingCardEntity7, false);
                        q4((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity4, listingCardEntity7);
                        o4(listingCardEntity7);
                    }
                    if (listingCardEntity7 instanceof RestaurantEntity) {
                        p4((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity2, listingCardEntity7, z8);
                        q4((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity4, listingCardEntity7);
                        o4(listingCardEntity7);
                        RestaurantEntity restaurantEntity2 = (RestaurantEntity) listingCardEntity7;
                        linkedHashMapZ4 = z4(listingCardEntity7, restaurantEntity2.getWidgetId());
                        analyticsData4 = restaurantEntity2.getAnalyticsData();
                        if (analyticsData4 != null) {
                            linkedHashMapZ4.putAll(extraData);
                        }
                        analyticsData5 = restaurantEntity2.getAnalyticsData();
                        if (analyticsData5 != null) {
                            analyticsDataCopyWithExtraParams = analyticsData5.copyWithExtraParams(linkedHashMapZ4);
                        } else {
                            analyticsDataCopyWithExtraParams = null;
                        }
                        restaurantEntity2.setAnalyticsData(analyticsDataCopyWithExtraParams);
                    }
                    if (Intrinsics.e(str13, in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID)) {
                        i3 = i15;
                    } else {
                        i3 = i15;
                    }
                    aVar3 = this.Y;
                    if (aVar3 != null) {
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    }
                    Object obj17 = aVar3.get();
                    obj17.getClass();
                    int i17 = i3;
                    str14 = "query";
                    str11 = str11;
                    String str24 = str13;
                    listingCardEntity = listingCardEntity7;
                    i4 = i2;
                    aVarC = ((in.swiggy.android.viewmodelfactoryutils.l) obj17).c(i4, listingCardEntity, arrayList, mapZ4, this.W3, new q(this, 6), O4());
                    if (aVarC == null) {
                        aVar7 = this.p0;
                        if (aVar7 != null) {
                            Intrinsics.l("widgetRegistry");
                            throw null;
                        }
                        aVarC = ((in.swiggy.android.listingkit.widgets.c) aVar7.get()).a(i4, this.W3, listingCardEntity, O4(), mapZ4, new q(this, 7));
                    }
                    z9 = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b;
                    if (z9) {
                        bVar = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
                    } else {
                        bVar = null;
                    }
                    if (bVar == null) {
                        z10 = z9;
                    } else {
                        z10 = z9;
                        if (aVarC instanceof in.swiggy.android.searchresults.interfaces.a) {
                            aVar4 = (in.swiggy.android.searchresults.interfaces.a) aVarC;
                        } else {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            in.swiggy.android.smart_filters.g gVarV5 = V4();
                            in.swiggy.android.searchresults.interfaces.a aVar14 = aVar4;
                            String str25 = this.F2;
                            str25.getClass();
                            gVarV5.b = str25;
                            in.swiggy.android.discovery.viewmodels.e eVar2 = (in.swiggy.android.discovery.viewmodels.e) aVar14;
                            eVar2.o = jVar;
                            eVar2.a2();
                        }
                    }
                    if (aVarC instanceof in.swiggy.android.clusterwidget.k) {
                        kVar = (in.swiggy.android.clusterwidget.k) aVarC;
                        aVar5 = this.p0;
                        if (aVar5 != null) {
                            Intrinsics.l("widgetRegistry");
                            throw null;
                        }
                        Object obj18 = aVar5.get();
                        obj18.getClass();
                        cVar = (in.swiggy.android.listingkit.widgets.c) obj18;
                        aVar6 = this.Y;
                        if (aVar6 != null) {
                            Intrinsics.l("viewModelFactory");
                            throw null;
                        }
                        Object obj19 = aVar6.get();
                        obj19.getClass();
                        in.swiggy.android.clusterwidget.k.I0(kVar, cVar, (in.swiggy.android.viewmodelfactoryutils.l) obj19, mapZ4, this.F, null, 112);
                    } else if (aVarC instanceof in.swiggy.android.interfaces.c) {
                        if (z10) {
                            c0Var = new c0(new r(aVarC, 1));
                        } else {
                            c0Var = new c0(new r(aVarC, 1));
                        }
                        function1.invoke(c0Var);
                    }
                    if (aVarC instanceof in.swiggy.android.widget_item_dinersone_restaurant_kit.e) {
                        str9 = this.x3;
                        in.swiggy.android.widget_item_dinersone_restaurant.c cVar5 = (in.swiggy.android.widget_item_dinersone_restaurant.c) ((in.swiggy.android.widget_item_dinersone_restaurant_kit.e) aVarC);
                        DinersoneRestaurantEntity dinersoneRestaurantEntity2 = cVar5.f79297k;
                        analyticsData = dinersoneRestaurantEntity2.getAnalyticsData();
                        if (analyticsData != null) {
                            analyticsData.setContext(analyticsData.getContext() + "~~entity=" + str9);
                        }
                        analyticsData2 = dinersoneRestaurantEntity2.getAnalyticsData();
                        if (analyticsData2 != null) {
                            context = str11;
                        } else {
                            context = str11;
                        }
                        cVar5.f69572d = context;
                        analyticsData3 = dinersoneRestaurantEntity2.getAnalyticsData();
                        if (analyticsData3 != null) {
                            context2 = str11;
                        } else {
                            context2 = str11;
                        }
                        cVar5.f69575g = context2;
                    }
                    if (aVarC != null) {
                        arrayList.add(aVarC);
                    }
                    i15 = i17;
                    str13 = str24;
                }
                contextMetadata2 = listingCardEntity.getContextMetadata();
                if (contextMetadata2 == null && (highPriorityMetaData2 = contextMetadata2.getHighPriorityMetaData()) != null && (context3 = highPriorityMetaData2.getContext()) != null) {
                    context3.put(str14, this.F2);
                    context3.put("queryUniqueId", str15);
                    context3.put("currentTab", str13);
                }
                it8 = it9;
                i6 = i14;
                i7 = i15;
                map2 = map2;
                str11 = str11;
            }
            contextMetadata2 = listingCardEntity.getContextMetadata();
            if (contextMetadata2 == null) {
            }
            it8 = it9;
            i6 = i14;
            i7 = i15;
            map2 = map2;
            str11 = str11;
        }
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void e4() throws JSONException {
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB;
        String strT4 = this.C3;
        if (strT4.length() == 0) {
            strT4 = T4(B4());
        }
        in.swiggy.android.searchcommons.r rVarY4 = Y4(strT4);
        if (rVarY4 != null) {
            ArrayList arrayList = rVarY4.f63519j;
            A5(arrayList);
            String str = this.F2;
            boolean z = !arrayList.isEmpty();
            in.swiggy.android.tejas.feature.listing.navigation.model.d dVar = rVarY4.f63520k;
            this.f64090l.h(str, z, this.b3, this.c3, this.d3, dVar, false, "", (((dVar == null || (cVarB = dVar.b()) == null) ? false : cVarB.b()) || v5(arrayList)) ? false : true, this.y3);
            in.swiggy.android.smart_filters.j jVar = this.J;
            if (jVar != null) {
                jVar.k(rVarY4.f63513d != null);
            }
            this.n.y1(rVarY4.b, null);
            c5(rVarY4, rVarY4.f63520k, strT4);
            s5();
            B5();
            in.swiggy.android.searchcommons.s.Z3(this, arrayList, rVarY4.f63521l, rVarY4.n, rVarY4.o, 48);
        }
    }

    public final void e5() {
        if (this.W2) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchResultVMProvider$initForInstamartEntryPoint$1(this, null), 3);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchResultVMProvider$initForInstamartEntryPoint$2(this, null), 3);
        }
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void f4(int i2) {
        this.f3 = i2;
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void g4(int i2) {
        this.g3 = i2;
    }

    public final boolean g5() {
        String strG;
        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar = this.f64091m.f63981m;
        return (aVar == null || (strG = aVar.g()) == null || !strG.equalsIgnoreCase(OrderInfo.JOB_TYPE_INSTAMART)) ? false : true;
    }

    public final boolean i5() {
        dagger.a aVar = this.p2;
        if (aVar != null) {
            return com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar.get())).a());
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    public final String j() {
        String str = this.X;
        if (str != null) {
            return str;
        }
        Intrinsics.l("screenName");
        throw null;
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void j4() {
        super.j4();
        u5();
    }

    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.e1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void k4() {
        super.k4();
        in.swiggy.android.searchcommons.r rVarY4 = Y4(C4());
        if (rVarY4 != null) {
            rVarY4.f63521l = this.f3;
        }
        in.swiggy.android.searchcommons.r rVarY5 = Y4(C4());
        if (rVarY5 != null) {
            rVarY5.n = rVarY5.n;
            Integer num = rVarY5.o;
            if (num != null) {
                rVarY5.o = Integer.valueOf(num.intValue());
            }
            rVarY5.f63522m = this.g3;
        }
        in.swiggy.android.searchcommons.tabs.n nVar = this.f64090l;
        nVar.j(false);
        nVar.M.f(false);
        this.w.invoke(b0.f63954d);
        this.n.q1();
        this.o.q1();
        ((in.swiggy.android.searchcommons.g) this.K.b).c(new p(this, 3));
        in.swiggy.android.commonsui.exoplayerpool.c cVar = this.k2;
        if (cVar != null) {
            cVar.a();
        } else {
            Intrinsics.l("exoPlayerProvider");
            throw null;
        }
    }

    public final void l5() {
        MarketPlace marketPlaceD;
        in.swiggy.android.contextualtriggerkit.interfaces.a aVar = this.v;
        boolean z = aVar.b().b;
        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar2 = this.f64091m.f63981m;
        boolean zE = Intrinsics.e((aVar2 == null || (marketPlaceD = aVar2.d()) == null) ? null : marketPlaceD.getBusinessLineId(), MarketPlaces.FOOD.getMarketplace().getBusinessLineId());
        aVar.b().f(zE);
        if (!z && zE) {
            aVar.f();
        } else {
            if (!z || zE) {
                return;
            }
            aVar.l();
        }
    }

    public final void m4(String str, Map map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            LinkedHashMap linkedHashMap = this.O2;
            if (linkedHashMap.get(str) == null) {
                linkedHashMap.put(str, new b(kotlin.collections.p0.e(new Pair(entry.getKey(), entry.getValue()))));
            } else {
                b bVar = (b) linkedHashMap.get(str);
                if (bVar != null) {
                }
            }
        }
    }

    public final void m5(in.swiggy.android.imCart.q qVar) {
        qVar.getClass();
        if (this.W2) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchResultVMProvider$onCrossSellOpsTriggered$1(this, qVar, null), 3);
        }
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        Object next;
        iVar.getClass();
        boolean z = this.z;
        boolean z2 = this.W2;
        if (z || z2) {
            if (!this.E.a() || this.f64090l == null) {
                ArrayList<in.swiggy.android.mvvm.base.a> arrayList = this.f63529j;
                if (arrayList != null) {
                    for (in.swiggy.android.mvvm.base.a aVar : arrayList) {
                        if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                            ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
                        }
                    }
                }
            } else {
                ((in.swiggy.android.searchcommons.g) this.K.b).c(new r(iVar, 2));
                Iterator it = this.f63529j.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a));
                in.swiggy.android.imCart.listeners.b bVar = next instanceof in.swiggy.android.imCart.listeners.b ? (in.swiggy.android.imCart.listeners.b) next : null;
                if (bVar != null) {
                    bVar.n1(iVar);
                }
            }
            if (z2) {
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchResultVMProvider$cartUpdated$2(this, iVar, null), 3);
            }
        }
    }

    public final void n4(ArrayList arrayList, in.swiggy.android.tejas.feature.listing.navigation.model.d dVar, String str, boolean z) {
        boolean zF5 = f5(dVar, str);
        boolean zIsEmpty = arrayList.isEmpty();
        boolean z2 = this.W2;
        if (!zIsEmpty) {
            this.u.getClass();
            if (!(CollectionsKt.U(arrayList) instanceof in.swiggy.android.feature.search.collections.f) && !(CollectionsKt.U(arrayList) instanceof in.swiggy.android.feature.search.collections.g) && !(CollectionsKt.U(arrayList) instanceof in.swiggy.android.searchresults.didyoumean.a) && this.K3.i(arrayList) == null && !h5(dVar, str) && !zF5 && !z2) {
                HashMap mapZ4 = Z4(dVar, str);
                if (((WidgetVariant) mapZ4.get(kotlin.jvm.internal.q.a(in.swiggy.android.searchcommons.q.class))) == WidgetVariant.VARIANT_V3) {
                    in.swiggy.android.searchcommons.q qVar = new in.swiggy.android.searchcommons.q(in.swiggy.android.dls.h.spacing_medium, in.swiggy.android.commonsui.ui.f.transparent, 4);
                    S4().injectMembers(qVar);
                    arrayList.add(0, qVar);
                } else if (((WidgetVariant) mapZ4.get(kotlin.jvm.internal.q.a(in.swiggy.android.searchcommons.q.class))) == WidgetVariant.VARIANT_V2) {
                    in.swiggy.android.searchcommons.q qVar2 = new in.swiggy.android.searchcommons.q(in.swiggy.android.commonsui.ui.g.dimen_14dp, g.dish_v3_bg_color, 4);
                    S4().injectMembers(qVar2);
                    arrayList.add(0, qVar2);
                } else {
                    in.swiggy.android.searchcommons.q qVar3 = new in.swiggy.android.searchcommons.q(0, 0, 7);
                    S4().injectMembers(qVar3);
                    arrayList.add(0, qVar3);
                }
            }
        }
        if (h5(dVar, str) && !z2) {
            in.swiggy.android.searchcommons.q qVar4 = new in.swiggy.android.searchcommons.q(in.swiggy.android.dls.h.spacing_medium, in.swiggy.android.commonsui.ui.f.transparent, 4);
            S4().injectMembers(qVar4);
            arrayList.add(0, qVar4);
        }
        if (z2) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(arrayList);
            c cVar = this.E;
            boolean z3 = cVar.b() && (dVar != null || cVar.a());
            if (z3 && !arrayList.isEmpty()) {
                in.swiggy.android.searchcommons.q qVar5 = new in.swiggy.android.searchcommons.q(in.swiggy.android.commonsui.ui.g.dimen_16dp, in.swiggy.android.commonsui.ui.f.transparent, 4);
                S4().injectMembers(qVar5);
                arrayList.add(0, qVar5);
            }
            if ((aVar instanceof in.swiggy.android.feature.search.facets.f) && arrayList.indexOf(aVar) == 0) {
                in.swiggy.android.feature.search.facets.f fVar = (in.swiggy.android.feature.search.facets.f) aVar;
                if (!fVar.u1() || z3) {
                    Object objW = CollectionsKt.W(1, arrayList);
                    in.swiggy.android.widget.item.label.kit.a aVar2 = objW instanceof in.swiggy.android.widget.item.label.kit.a ? (in.swiggy.android.widget.item.label.kit.a) objW : null;
                    if (aVar2 != null) {
                        int i2 = i.bg_white_border_24dp;
                        in.swiggy.android.widget.item.label.d dVar2 = (in.swiggy.android.widget.item.label.d) aVar2;
                        dVar2.p = i2;
                        dVar2.r.f(Integer.valueOf(i2));
                    }
                } else {
                    in.swiggy.android.searchcommons.q qVar6 = new in.swiggy.android.searchcommons.q(in.swiggy.android.dls.h.spacing_0, in.swiggy.android.commonsui.ui.f.transparent, 4);
                    S4().injectMembers(qVar6);
                    arrayList.add(0, qVar6);
                    this.w.invoke(new i0(fVar, arrayList.indexOf(aVar)));
                }
            }
        }
        if (zF5) {
            in.swiggy.android.searchcommons.q qVar7 = new in.swiggy.android.searchcommons.q(z ? in.swiggy.android.commonsui.ui.g.dimen_8dp : in.swiggy.android.commonsui.ui.g.dimen_0dp, in.swiggy.android.commonsui.ui.f.transparent, 4);
            S4().injectMembers(qVar7);
            arrayList.add(0, qVar7);
        }
    }

    public final void n5(List list, List list2, HashMap map, int i2, RequestContextMetadata requestContextMetadata, String str) {
        ArrayList arrayList;
        String requestId;
        if (list != null) {
            List<in.swiggy.android.tejas.feature.listing.facets.model.n> list3 = list;
            arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
            for (in.swiggy.android.tejas.feature.listing.facets.model.n nVar : list3) {
                arrayList.add(new in.swiggy.android.tejas.oldapi.models.listing.e(nVar.e(), nVar.i(), nVar.g(), nVar.c(), nVar.d(), nVar.h() ? 1 : 0, 1, nVar.f()));
            }
        } else {
            arrayList = null;
        }
        X4().e(arrayList);
        List listF4 = F4(map, list2);
        X4().d(listF4);
        this.z2 = (LambdaSubscriber) X4().b.i(io.reactivex.android.schedulers.b.a()).l(new s(0, new in.swiggy.android.orderdetails.viewmodel.account.c(12, this, listF4)), new in.swiggy.android.perfkit.perfprofiling.network.a(4, new in.swiggy.android.referral.c(15)));
        this.A2 = (LambdaSubscriber) X4().f62802c.i(io.reactivex.android.schedulers.b.a()).l(new s(1, new p(this, 2)), new in.swiggy.android.perfkit.perfprofiling.network.a(5, new in.swiggy.android.referral.c(16)));
        X4().b(F4(null, list2));
        this.w.invoke(new g0(i2));
        in.swiggy.android.analytics.interfaces.a aVarK = k();
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        if (requestContextMetadata == null || (requestId = requestContextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        aVar.getClass();
        k().d(aVarK.v(9999, "explore", "click-sort-filter", "explore", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, str)));
    }

    public final void o4(ListingCardEntity listingCardEntity) {
        RequestContextMetadata contextMetadata;
        Map<String, String> metaData;
        Collection collectionValues;
        SrpGuidedFacetRequest srpGuidedFacetRequest;
        Map map = this.v3;
        String label = (map == null || (collectionValues = map.values()) == null || (srpGuidedFacetRequest = (SrpGuidedFacetRequest) CollectionsKt.firstOrNull(kotlin.collections.b0.r(collectionValues))) == null) ? null : srpGuidedFacetRequest.getLabel();
        listingCardEntity.getClass();
        if (label != null) {
            String str = StringsKt.T(label) ? null : label;
            if (str == null) {
                return;
            }
            if (listingCardEntity instanceof RIGEntity) {
                AnalyticsData restaurantAnalyticsData = ((RIGEntity) listingCardEntity).getData().getRestaurantAnalyticsData();
                if (restaurantAnalyticsData != null) {
                    restaurantAnalyticsData.addExtraParam(new Pair("guided_search_selected_label", str));
                    return;
                }
                return;
            }
            if (listingCardEntity instanceof RestaurantEntity) {
                AnalyticsData analyticsData = ((RestaurantEntity) listingCardEntity).getAnalyticsData();
                if (analyticsData != null) {
                    analyticsData.addExtraParam(new Pair("guided_search_selected_label", str));
                    return;
                }
                return;
            }
            if (!(listingCardEntity instanceof GridEntity) || (contextMetadata = ((GridEntity) listingCardEntity).getContextMetadata()) == null || (metaData = contextMetadata.getMetaData()) == null) {
                return;
            }
            metaData.put("guided_search_selected_label", str);
        }
    }

    public final void o5(in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar) {
        ((in.swiggy.android.smart_filters.f) R4().get()).b.clear();
        if (eVar != null) {
            ((in.swiggy.android.smart_filters.f) R4().get()).b.put("QUERY_SUBSTITUTIONS", kotlin.collections.a0.l(new GuidedSearchFilter(eVar.g(), eVar.i(), eVar.n())));
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.f63530k.dispose();
        this.L2 = null;
        this.M2 = null;
        ((in.swiggy.android.viewmodelfactoryutils.error.j) this.B2.getF87262a()).a();
        ((in.swiggy.android.searchcommons.g) this.K.b).c(new p(this, 3));
        super.onCleared();
    }

    public final void p4(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, ListingCardEntity listingCardEntity, boolean z) {
        r1 r1Var;
        Map<String, String> extraParams;
        HighPriorityMetaData highPriorityMetaData;
        Pair pairW4 = W4(bVar);
        String str = (String) pairW4.f87263a;
        String str2 = (String) pairW4.b;
        RequestContextMetadata contextMetadata = listingCardEntity.getContextMetadata();
        if (contextMetadata != null && (highPriorityMetaData = contextMetadata.getHighPriorityMetaData()) != null) {
            Map<String, String> extraParams2 = highPriorityMetaData.getExtraParams();
            if (str != null) {
                extraParams2.put("sort_by", str);
            }
            extraParams2.put("facet_enabled", str2);
        }
        if (!z || (r1Var = this.C.f61590e) == null) {
            return;
        }
        RequestContextMetadata contextMetadata2 = listingCardEntity.getContextMetadata();
        HighPriorityMetaData highPriorityMetaData2 = contextMetadata2 != null ? contextMetadata2.getHighPriorityMetaData() : null;
        if (highPriorityMetaData2 != null && (extraParams = highPriorityMetaData2.getExtraParams()) != null) {
            extraParams.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.DISCOUNT_TAGS);
            extraParams.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.SLA_VALUES);
            extraParams.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.LM);
        }
        r1Var.f4070d = highPriorityMetaData2;
    }

    public final void p5(List list, boolean z, boolean z2) {
        list.getClass();
        String strM4 = M4();
        boolean z3 = !z2 && x5();
        ArrayList arrayList = this.f63529j;
        in.swiggy.android.searchresults.guidedsearch.d dVar = this.K3;
        in.swiggy.android.widget.primaryfilters.b bVarI = z3 ? dVar.i(arrayList) : null;
        if (z2) {
            this.v3 = null;
            o5(null);
            dVar.f64029a = null;
            dVar.b = null;
            dVar.f64030c = null;
            this.w.invoke(b0.f63954d);
        }
        q5(true);
        this.f64090l.a();
        this.n.K0();
        this.o.K0();
        ((in.swiggy.android.searchcommons.g) this.K.b).clear();
        this.O2.clear();
        String str = this.F2;
        Map map = z3 ? this.t3 : null;
        Map map2 = z3 ? this.u3 : null;
        j5(this, str, null, list, strM4, map, null, false, z3 ? this.p3 : null, null, null, null, false, z3 ? this.w3 : null, z3 ? this.x3 : null, false, null, map2, null, z3 ? this.v3 : null, z, bVarI, 11509450);
    }

    public final void q4(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, ListingCardEntity listingCardEntity) {
        RequestContextMetadata contextMetadata;
        Map<String, String> metaData;
        AnalyticsData analyticsData;
        AnalyticsData restaurantAnalyticsData;
        if (bVar == null) {
            return;
        }
        Iterator it = bVar.a().d().iterator();
        boolean z = false;
        while (it.hasNext()) {
            Iterator it2 = ((in.swiggy.android.tejas.feature.listing.facets.model.e) it.next()).e().iterator();
            while (it2.hasNext()) {
                if (((in.swiggy.android.tejas.feature.listing.facets.model.d) it2.next()).a().getSelected()) {
                    ((in.swiggy.android.smart_filters.f) R4().get()).f64443d = true;
                    z = true;
                }
            }
        }
        if (!z) {
            ((in.swiggy.android.smart_filters.f) R4().get()).f64443d = false;
        }
        if ((listingCardEntity instanceof RIGEntity) && (restaurantAnalyticsData = ((RIGEntity) listingCardEntity).getData().getRestaurantAnalyticsData()) != null) {
            restaurantAnalyticsData.addExtraParam(new Pair("smart_facet_enabled", String.valueOf(z)));
        }
        if ((listingCardEntity instanceof RestaurantEntity) && (analyticsData = ((RestaurantEntity) listingCardEntity).getAnalyticsData()) != null) {
            analyticsData.addExtraParam(new Pair("smart_facet_enabled", String.valueOf(z)));
        }
        if (!(listingCardEntity instanceof GridEntity) || (contextMetadata = ((GridEntity) listingCardEntity).getContextMetadata()) == null || (metaData = contextMetadata.getMetaData()) == null) {
            return;
        }
        metaData.put("smart_facet_enabled", String.valueOf(z));
    }

    public final void q5(boolean z) {
        this.E3 = true;
        this.F3 = null;
        N4().g();
        if (z) {
            this.L2 = null;
            this.M2 = null;
            this.f63529j.clear();
        } else {
            Iterator it = this.f63529j.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.interfaces.c) {
                    break;
                } else {
                    i2++;
                }
            }
            int i3 = i2 + 1;
            boolean z2 = CollectionsKt.W(i3, this.f63529j) instanceof in.swiggy.android.pagination.viewmodels.a;
            ArrayList arrayList = this.f63529j;
            if (z2) {
                arrayList.subList(i2 + 2, arrayList.size()).clear();
            } else {
                arrayList.subList(i3, arrayList.size()).clear();
            }
        }
        this.s.a();
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0124  */
    /* JADX WARN: Code duplicated, block: B:82:0x0133  */
    /* JADX WARN: Code duplicated, block: B:98:0x0188  */
    public final void r4(Map map, String str, Pair pair, boolean z, boolean z2, HashMap map2, boolean z3) {
        Map mapC;
        Map mapK5;
        String str2;
        String str3;
        in.swiggy.android.tejas.feature.listing.facets.model.l lVar;
        Long selectedMin;
        Map mapC2;
        Map mapC3;
        map.getClass();
        Pair pair2 = null;
        if (z) {
            this.k3.invoke(null);
        }
        in.swiggy.android.feature.search.facets.f fVar = this.n;
        HashMap map3 = fVar.Z;
        in.swiggy.android.feature.search.facets.f fVar2 = this.o;
        HashMap map4 = fVar2.Z;
        String strC4 = C4();
        if (y5(strC4)) {
            in.swiggy.android.feature.search.facets.f fVar3 = this.M2;
            mapC = fVar3 != null ? fVar3.Z : null;
            if (mapC == null) {
                mapC = kotlin.collections.p0.c();
            }
        } else {
            mapC = kotlin.collections.p0.c();
        }
        m4(strC4, map3);
        m4(strC4, map4);
        m4(strC4, mapC);
        fVar.Z.clear();
        fVar2.Z.clear();
        in.swiggy.android.feature.search.facets.f fVar4 = this.M2;
        if (fVar4 != null) {
            fVar4.Z.clear();
        }
        if (map2 != null && !map2.isEmpty()) {
            String strC5 = C4();
            for (Map.Entry entry : map2.entrySet()) {
                LinkedHashMap linkedHashMap = this.O2;
                if (linkedHashMap.get(strC5) == null) {
                    linkedHashMap.put(strC5, new b(kotlin.collections.p0.e(new Pair(entry.getKey(), entry.getValue()))));
                } else {
                    b bVar = (b) linkedHashMap.get(strC5);
                    if (bVar != null) {
                    }
                }
            }
        }
        if (T3() == FilterUiType.Old) {
            fVar.q1();
        }
        String strC6 = (!z3 && z2) ? "" : C4();
        if (y5(strC6)) {
            if (z3) {
                in.swiggy.android.feature.search.facets.f fVar5 = this.L2;
                mapC2 = fVar5 != null ? fVar5.c0 : null;
                if (mapC2 == null) {
                    mapC2 = kotlin.collections.p0.c();
                }
            } else {
                mapC2 = map;
            }
            if (z3) {
                mapC3 = map;
            } else {
                in.swiggy.android.feature.search.facets.f fVar6 = this.M2;
                mapC3 = fVar6 != null ? fVar6.c0 : null;
                if (mapC3 == null) {
                    mapC3 = kotlin.collections.p0.c();
                }
            }
            mapK5 = k5(mapC2, mapC3);
        } else {
            mapK5 = z3 ? fVar.c0 : map;
        }
        Map mapC4 = y5(strC6) ? kotlin.collections.p0.c() : fVar2.c0;
        if (y5(strC6)) {
            if (z3) {
                in.swiggy.android.feature.search.facets.f fVar7 = this.L2;
                if (fVar7 == null ? (str2 = fVar.e1) == null : (str2 = fVar7.e1) == null) {
                    str2 = "";
                }
                str3 = str2;
            } else {
                str3 = str;
            }
        } else if (z3) {
            str2 = fVar.e1;
            if (str2 == null) {
                str2 = "";
            }
            str3 = str2;
        } else {
            str3 = str;
        }
        String strM4 = M4();
        q5(false);
        String str4 = this.F2;
        List list = this.N2;
        Map map5 = this.w3;
        String str5 = this.x3;
        boolean z4 = T3() == FilterUiType.New;
        Map map6 = x5() ? this.v3 : null;
        if (pair != null && (lVar = (in.swiggy.android.tejas.feature.listing.facets.model.l) pair.b) != null && (selectedMin = lVar.getSelectedMin()) != null) {
            long jLongValue = selectedMin.longValue();
            Long selectedMax = lVar.getSelectedMax();
            if (selectedMax != null) {
                pair2 = new Pair(pair.f87263a, new in.swiggy.android.tejas.feature.search.request.srp.f(jLongValue, selectedMax.longValue()));
            }
        }
        j5(this, str4, strC6, list, strM4, mapK5, null, false, str3, null, null, null, z2, map5, str5, z4, pair2, mapC4, null, map6, false, null, 60985032);
    }

    public final void r5(in.swiggy.android.searchcommons.r rVar, String str, boolean z) {
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB2;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB3;
        str.getClass();
        ArrayList arrayList = rVar.f63519j;
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar = rVar.f63520k;
        A5(arrayList);
        String str2 = this.F2;
        boolean z2 = !arrayList.isEmpty();
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar2 = rVar.f63520k;
        this.f64090l.h(str2, z2, this.b3, this.c3, this.d3, dVar2, false, "", (((dVar2 == null || (cVarB3 = dVar2.b()) == null) ? false : cVarB3.b()) || v5(arrayList)) ? false : true, this.y3);
        in.swiggy.android.smart_filters.j jVar = this.J;
        if (jVar != null) {
            jVar.k(rVar.f63513d != null);
        }
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = rVar.b;
        in.swiggy.android.feature.search.facets.f fVar = this.n;
        fVar.y1(bVar, null);
        if (this.W2) {
            String str3 = rVar.f63518i;
            if (str3 == null && (str3 = fVar.e1) == null) {
                str3 = "";
            }
            this.p3 = str3;
            Map map = rVar.f63516g;
            if (map == null) {
                map = fVar.c0;
            }
            this.t3 = map;
            Map map2 = rVar.f63517h;
            if (map2 == null) {
                map2 = this.o.c0;
            }
            this.u3 = map2;
        }
        c5(rVar, dVar, str);
        s5();
        if (((dVar == null || (cVarB2 = dVar.b()) == null) ? null : cVarB2.a()) != null) {
            in.swiggy.android.searchresults.categories.b.i(this.f64091m, (dVar == null || (cVarB = dVar.b()) == null) ? null : cVarB.a(), false, 4);
            l5();
        }
        com.bumptech.glide.manager.a aVar = this.r;
        aVar.f15496a = true;
        if (!aVar.b) {
            ((Function2) aVar.f15497c).invoke(Boolean.TRUE, Boolean.FALSE);
        }
        o oVar = this.s;
        oVar.f64089g = true;
        oVar.b();
        u4(this, arrayList, rVar.f63521l, rVar.n, rVar.o, z, 32);
        if (g5()) {
            if (this.z) {
                this.y.P((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) L4()).f85010f.getValue());
            } else if (this.M.D() && !I4().isInstamartCartEmpty()) {
                in.swiggy.android.cartkit.interfaces.a aVar2 = this.p1;
                if (aVar2 == null) {
                    Intrinsics.l("cartCommunicationService");
                    throw null;
                }
                aVar2.u();
            }
        }
        this.j3.invoke(this.T3.get(str));
        in.swiggy.android.tejas.feature.home.model.b bVar2 = rVar.f63512c;
        int i2 = rVar.f63522m;
        n nVar = this.H;
        nVar.getClass();
        if (bVar2 == null) {
            nVar.f64073d = null;
            nVar.f64076g.f(false);
        } else {
            nVar.f64082m = str;
            nVar.e(bVar2);
            nVar.c(i2);
        }
    }

    @Override // in.swiggy.android.searchkit.g
    public final String s1() {
        if (this.n3.length() == 0) {
            this.n3 = androidx.compose.ui.unit.a.g();
        }
        return this.n3;
    }

    public final void s4(String str) {
        if (this.W2) {
            return;
        }
        in.swiggy.android.searchcommons.r rVarY4 = Y4(str);
        if (rVarY4 != null) {
            rVarY4.f63521l = this.f3;
        }
        in.swiggy.android.searchcommons.r rVarY5 = Y4(str);
        if (rVarY5 != null) {
            rVarY5.n = this.h3;
        }
        in.swiggy.android.searchcommons.r rVarY6 = Y4(str);
        if (rVarY6 != null) {
            rVarY6.o = Integer.valueOf(this.i3);
        }
        in.swiggy.android.searchcommons.r rVarY7 = Y4(str);
        if (rVarY7 != null) {
            rVarY7.f63522m = this.g3;
        }
    }

    public final void s5() {
        if (x5()) {
            in.swiggy.android.feature.search.facets.f fVar = this.n;
            this.t3 = fVar.c0;
            this.u3 = this.o.c0;
            String str = fVar.e1;
            if (str == null) {
                str = "";
            }
            this.p3 = str;
        }
    }

    public final void t4() {
        h4(false);
        kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
        kotlinx.coroutines.n.w(kotlinx.coroutines.n.a(kotlinx.coroutines.scheduling.d.f88225a), null, null, new SearchResultVMProvider$callSubmitFeedbackApi$1(this, null), 3);
    }

    public final void t5() {
        String strC4 = C4();
        String strM4 = M4();
        boolean zX5 = x5();
        q5(true);
        if (this.W2) {
            ((in.swiggy.android.instamart.repository.k) K4().get()).a();
            dagger.a aVar = this.d2;
            if (aVar == null) {
                Intrinsics.l("discountInfoRepository");
                throw null;
            }
            ((in.swiggy.android.instamart.repository.a) aVar.get()).f54063a = null;
        }
        String str = this.F2;
        List list = this.N2;
        Map map = this.t3;
        if (!zX5) {
            map = null;
        }
        Map map2 = zX5 ? this.u3 : null;
        String str2 = this.p3;
        if (!zX5) {
            str2 = null;
        }
        j5(this, str, strC4, list, strM4, map, null, false, str2, null, null, null, false, zX5 ? this.w3 : null, zX5 ? this.x3 : null, false, null, map2, null, zX5 ? this.v3 : null, false, null, 61808328);
    }

    public final void u5() {
        LinkedHashMap linkedHashMap;
        if (this.Z3) {
            return;
        }
        ICartServiceProvider iCartServiceProvider = this.O;
        if (iCartServiceProvider == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        Iterator<T> it = iCartServiceProvider.getActiveCartEntries().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedHashMap = this.Y3;
            if (!zHasNext) {
                break;
            }
            MroCartEntry mroCartEntry = (MroCartEntry) it.next();
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = mroCartEntry.getCart();
            String restaurantId = mroCartEntry.getContext().getRestaurantId();
            if (StringsKt.T(restaurantId)) {
                restaurantId = null;
            }
            if (restaurantId != null) {
                linkedHashMap.put(restaurantId, Integer.valueOf(cart.S()));
            }
        }
        IFoodCartMetadataService iFoodCartMetadataService = this.Q;
        if (iFoodCartMetadataService == null) {
            Intrinsics.l("foodCartMetadataService");
            throw null;
        }
        MroCartContext lastInteractedCartContext$default = IFoodCartMetadataService.getLastInteractedCartContext$default(iFoodCartMetadataService, null, 1, null);
        if (lastInteractedCartContext$default != null) {
            String restaurantId2 = lastInteractedCartContext$default.getRestaurantId();
            if (StringsKt.T(restaurantId2)) {
                restaurantId2 = null;
            }
            if (restaurantId2 != null) {
                ICartServiceProvider iCartServiceProvider2 = this.O;
                if (iCartServiceProvider2 == null) {
                    Intrinsics.l("cartServiceProvider");
                    throw null;
                }
                linkedHashMap.put(restaurantId2, Integer.valueOf(iCartServiceProvider2.getCartService(new CartServiceProviderContext(restaurantId2, lastInteractedCartContext$default.getScope())).getCart().S()));
                if (StringsKt.T(this.X3)) {
                    this.X3 = restaurantId2;
                }
            }
        }
        this.Z3 = true;
    }

    public final void v4(in.swiggy.android.tejas.feature.listing.l lVar, ArrayList arrayList) {
        Object next;
        if (this.W2) {
            Iterator it = lVar.i().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((ListingCardEntity) next) instanceof in.swiggy.android.tejas.feature.listing.facets.model.b));
            ListingCardEntity listingCardEntity = (ListingCardEntity) next;
            in.swiggy.android.tejas.feature.listing.facets.model.b bVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b ? (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity : null;
            if (bVar != null) {
                Iterator it2 = bVar.a().d().iterator();
                while (it2.hasNext()) {
                    List listE = ((in.swiggy.android.tejas.feature.listing.facets.model.e) it2.next()).e();
                    if (listE != null) {
                        Iterator it3 = listE.iterator();
                        while (it3.hasNext()) {
                            if (((in.swiggy.android.tejas.feature.listing.facets.model.d) it3.next()).a().getSelected()) {
                                List listI = lVar.i();
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj : listI) {
                                    if (!(((ListingCardEntity) obj) instanceof in.swiggy.android.tejas.feature.listing.facets.model.b)) {
                                        arrayList2.add(obj);
                                    }
                                }
                                if (arrayList2.isEmpty() && this.E3) {
                                    in.swiggy.android.instamart_widgets_kit.searchresults.nofilter.a aVar = new in.swiggy.android.instamart_widgets_kit.searchresults.nofilter.a(V3().getString(m.search_no_filter_title), V3().getString(m.search_no_filter_subtitle), new q(this, 8));
                                    Set set = this.Z1;
                                    if (set == null) {
                                        Intrinsics.l("imSearchNoFilterItemsViewModelFactories");
                                        throw null;
                                    }
                                    Object objV = CollectionsKt.V(set);
                                    if (objV == null) {
                                        com.google.gson.internal.c.t("Required value was null.");
                                        return;
                                    }
                                    in.swiggy.android.instamart_widgets.searchresults.nofilter.a aVar2 = new in.swiggy.android.instamart_widgets.searchresults.nofilter.a(aVar);
                                    ((in.swiggy.android.instamart_widgets.searchresults.nofilter.b) objV).f54899a.injectMembers(aVar2);
                                    arrayList.add(aVar2);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    public final ArrayList w4() {
        ArrayList arrayList = this.A;
        if (arrayList != null) {
            return new ArrayList(arrayList);
        }
        return null;
    }

    public final boolean w5(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, in.swiggy.android.tejas.feature.listing.navigation.model.d dVar, String str) {
        if (bVar.a().p() && bVar.a().o() == UIType.SWIGGY_AI) {
            return this.R2 || f5(dVar, str);
        }
        return false;
    }

    public final void x4(String str, boolean z, boolean z2) {
        in.swiggy.android.searchutils.perf.a aVar;
        if (z && (aVar = (in.swiggy.android.searchutils.perf.a) in.swiggy.android.searchutils.perf.b.f64239a.getAndSet(null)) != null) {
            LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(new Pair("status", z2 ? "success" : LoggingConstants.FAILURE), new Pair("submitAction", aVar.f64238a), new Pair("widget_pagination_enabled", String.valueOf(com.google.android.play.core.splitinstall.l.C(E4()))));
            if (str != null) {
                linkedHashMapI.put("failure_reason", str);
            }
            in.swiggy.android.analytics.newrelic.b bVar = this.f63525f;
            if (bVar != null) {
                bVar.c("im_auto_suggest_or_enter_to_srp_rendered", linkedHashMapI);
            } else {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
        }
    }

    public final boolean x5() {
        return this.V2 && ((this.H3 && com.facebook.appevents.j.O(E4().getValue("xp_food_ai_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) || this.K3.i(this.f63529j) != null);
    }

    public final String y4(StoreType storeType) {
        in.swiggy.android.imCart.e0 cart = this.y.getCart();
        if (!(cart instanceof in.swiggy.android.imCart.c0)) {
            return null;
        }
        if (storeType == StoreType.PRIMARY) {
            in.swiggy.android.instamart_base.store.l lVar = (in.swiggy.android.instamart_base.store.l) CollectionsKt.firstOrNull(((in.swiggy.android.imCart.c0) cart).f52017a.f52260a);
            if (lVar != null) {
                return lVar.f54244a;
            }
            return null;
        }
        in.swiggy.android.instamart_base.store.l lVar2 = (in.swiggy.android.instamart_base.store.l) CollectionsKt.W(1, ((in.swiggy.android.imCart.c0) cart).f52017a.f52260a);
        if (lVar2 != null) {
            return lVar2.f54244a;
        }
        return null;
    }

    public final boolean y5(String str) {
        if (this.M2 != null) {
            return this.R2 || f5(this.P3, str);
        }
        return false;
    }

    public final LinkedHashMap z4(ListingCardEntity listingCardEntity, String str) {
        String requestId;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RequestContextMetadata contextMetadata = listingCardEntity.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId);
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str);
        if (this.U2) {
            linkedHashMap.put("veg_mode_state", ((VegModeSelectType) in.swiggy.android.vegmode.e.b.f87960a.getValue()).name());
        }
        return linkedHashMap;
    }
}
