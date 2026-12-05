package in.swiggy.android.widget.instamart.grid.viewModel.section;

import androidx.databinding.ObservableInt;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.grid.model.FestiveItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.widget.instamart.item.grid.viewModel.f0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements in.swiggy.android.widget.commons.grid.a, in.swiggy.android.instamart_widgets_kit.pdp.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dynamicwidget.common.theme.b f73654a;
    public final in.swiggy.android.tejas.im.dynamicItemCard.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f73655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f73656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f73657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final GridLayout f73658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlin.jvm.functions.d f73659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f73660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f73661i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f73662j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f73663k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.mvvm.h f73664l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final BusinessLine f73665m;
    public final in.swiggy.android.imCart.listeners.k n;
    public final Function0 o;
    public final HashMap p;
    public final in.swiggy.android.widget.instamart.item.kit.dependencies.a q;
    public final ThemeType r;
    public final float s;
    public final MapBuilder t;
    public final dagger.b u;
    public final ArrayList v;
    public int w;
    public int x;
    public final ObservableInt y;
    public final ObservableInt z;

    public e(in.swiggy.android.dynamicwidget.common.theme.b bVar, in.swiggy.android.tejas.im.dynamicItemCard.a aVar, Map map, int i2, int i3, GridLayout gridLayout, kotlin.jvm.functions.d dVar, Function1 function1, String str, int i4, String str2, String str3, in.swiggy.android.mvvm.h hVar, BusinessLine businessLine, in.swiggy.android.imCart.listeners.k kVar, Function0 function0, HashMap map2, in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar2, ThemeType themeType, float f2, MapBuilder mapBuilder, dagger.b bVar2) {
        aVar.getClass();
        gridLayout.getClass();
        str.getClass();
        str2.getClass();
        businessLine.getClass();
        aVar2.getClass();
        themeType.getClass();
        this.f73654a = bVar;
        this.b = aVar;
        this.f73655c = map;
        this.f73656d = i2;
        this.f73657e = i3;
        this.f73658f = gridLayout;
        this.f73659g = dVar;
        this.f73660h = function1;
        this.f73661i = str;
        this.f73662j = i4;
        this.f73663k = str2;
        this.f73664l = hVar;
        this.f73665m = businessLine;
        this.n = kVar;
        this.o = function0;
        this.p = map2;
        this.q = aVar2;
        this.r = themeType;
        this.s = f2;
        this.t = mapBuilder;
        this.u = bVar2;
        this.v = new ArrayList();
        this.y = new ObservableInt(0);
        this.z = new ObservableInt(0);
    }

    public static final void a(e eVar, String str, String str2, HashMap map, ArrayList arrayList) {
        HashMap map2;
        in.swiggy.android.listingkit.interfaces.k kVar;
        ArrayList arrayList2;
        ArrayList arrayList3 = arrayList;
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar = eVar.q;
        ArrayList arrayList4 = eVar.v;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : arrayList4) {
            if (((in.swiggy.android.widget.commons.d) obj) instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a) {
                arrayList5.add(obj);
            }
        }
        Object obj2 = eVar.t.get("INSTAMART_RECYCLER_ACTION_HANDLER");
        in.swiggy.android.listingkit.handlers.c cVarA = obj2 instanceof in.swiggy.android.listingkit.handlers.c ? (in.swiggy.android.listingkit.handlers.c) obj2 : null;
        if (cVarA == null) {
            cVarA = aVar.b.a();
        }
        in.swiggy.android.listingkit.handlers.c cVar = cVarA;
        if (cVar != null) {
            map2 = map;
            in.swiggy.android.instamart_widgets_kit.pdp.a.G3(eVar, arrayList5, str, map2, eVar.f73658f.getHorizontalScrollEnabled(), 0, eVar.y, cVar, eVar.z, false, 256);
        } else {
            map2 = map;
        }
        if (!Intrinsics.e(str, "IM_PDP_V2") || (kVar = aVar.b.y) == null) {
            eVar.f73659g.invoke(str, str2, map2, arrayList3);
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        Function0 function0 = eVar.o;
        if (function0 != null && (arrayList2 = (ArrayList) function0.invoke()) != null) {
            arrayList6.addAll(arrayList2);
        }
        if (arrayList3 != null) {
            arrayList6.addAll(arrayList3);
        }
        if (!arrayList6.isEmpty()) {
            arrayList3 = arrayList6;
        }
        kVar.h(str, str2, arrayList3, map2);
    }

    public final void b() {
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar;
        Object obj;
        in.swiggy.android.tejas.im.dynamicItemCard.a aVar2;
        int i2;
        int iD;
        boolean z;
        ArrayList arrayList;
        Variation variation;
        String shortDescription;
        e eVar = this;
        ArrayList arrayList2 = eVar.v;
        arrayList2.clear();
        in.swiggy.android.tejas.im.dynamicItemCard.a aVar3 = eVar.b;
        ItemStyle itemStyle = aVar3.getItemStyle();
        in.swiggy.android.mvvm.h hVar = eVar.f73664l;
        if (itemStyle != null) {
            in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(eVar.f73658f, itemStyle.getWidth(), itemStyle.getHeight(), eVar.s, 8);
            hVar.a(dVar);
            eVar.w = dVar.e();
            eVar.x = dVar.d();
        }
        ArrayList arrayList3 = new ArrayList(aVar3.getItems().size());
        Iterator it = aVar3.getItems().iterator();
        int iMax = 0;
        int i3 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar4 = eVar.q;
            if (zHasNext) {
                Object next = it.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.android.tejas.im.dynamicItemCard.e eVar2 = (in.swiggy.android.tejas.im.dynamicItemCard.e) next;
                if (eVar2 instanceof in.swiggy.android.tejas.im.dynamicItemCard.b) {
                    in.swiggy.android.tejas.im.dynamicItemCard.b bVar = (in.swiggy.android.tejas.im.dynamicItemCard.b) eVar2;
                    in.swiggy.android.tejas.commons.instamart.grid.models.a aVarA = bVar.a();
                    ItemStyle style = bVar.a().getStyle();
                    if (style == null) {
                        style = aVar3.getItemStyle();
                    }
                    in.swiggy.android.tejas.commons.instamart.grid.models.a aVarA2 = in.swiggy.android.tejas.commons.instamart.grid.models.a.a(aVarA, style);
                    in.swiggy.android.widget.instamart.item.dependencies.a aVar5 = aVar4.b;
                    int i5 = eVar.w;
                    int i6 = eVar.x;
                    ItemStyle style2 = aVarA2.getStyle();
                    if (style2 != null) {
                        in.swiggy.swiggy.mxn_kit.common.d dVar2 = new in.swiggy.swiggy.mxn_kit.common.d(eVar.f73658f, style2.getWidth(), style2.getHeight(), eVar.s, 8);
                        hVar.a(dVar2);
                        int iE = dVar2.e();
                        iD = dVar2.d();
                        i2 = iE;
                    } else {
                        i2 = i5;
                        iD = i6;
                    }
                    ItemWidgetType itemWidgetTypeK = aVarA2.k();
                    Integer numG = aVarA2.g();
                    int iIntValue = numG != null ? numG.intValue() : eVar.f73662j;
                    DynamicItemCardCollectionSectionViewModel$createItemCollectionItems$factory$1 dynamicItemCardCollectionSectionViewModel$createItemCollectionItems$factory$1 = new DynamicItemCardCollectionSectionViewModel$createItemCollectionItems$factory$1(4, eVar, e.class, "composedCta", "composedCta(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/ArrayList;)V", 0);
                    e eVar3 = eVar;
                    GridItemOrdering itemOrdering = eVar3.f73658f.getItemOrdering();
                    FestiveItemStyle festiveItemStyleD = aVarA2.d();
                    ItemStyle style3 = aVarA2.getStyle();
                    f0 f0Var = new f0(eVar3.f73655c, itemWidgetTypeK, i2, iD, iIntValue, eVar3.f73661i, eVar3.f73663k, dynamicItemCardCollectionSectionViewModel$createItemCollectionItems$factory$1, eVar3.f73660h, eVar3.n, eVar3.f73656d, eVar3.f73657e, itemOrdering, eVar3.o, eVar3.p, festiveItemStyleD, aVar5, eVar3.r, in.swiggy.android.instamart.utils.b.b(style3 != null ? style3.getWidth() : null, aVarA2.getItems().size()));
                    int i7 = iD;
                    ObservableInt observableInt = new ObservableInt();
                    in.swiggy.android.widget.instamart.item.kit.model.a aVar6 = new in.swiggy.android.widget.instamart.item.kit.model.a();
                    List items = aVarA2.getItems();
                    if ((items instanceof Collection) && items.isEmpty()) {
                        z = false;
                        break;
                    }
                    Iterator it2 = items.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        }
                        List<Variation> variations = ((IMProductWithAnalytics) it2.next()).getItem().getVariations();
                        if (!(variations instanceof Collection) || !variations.isEmpty()) {
                            Iterator<T> it3 = variations.iterator();
                            while (it3.hasNext()) {
                                String quantityLeftText = ((Variation) it3.next()).getQuantityLeftText();
                                if (quantityLeftText != null && quantityLeftText.length() > 0) {
                                    z = true;
                                    break;
                                }
                            }
                        }
                    }
                    aVar6.f74441f = z;
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = arrayList4;
                    int i8 = 0;
                    for (Object obj2 : aVarA2.getItems()) {
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            a0.p();
                            throw null;
                        }
                        IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj2;
                        f0 f0Var2 = f0Var;
                        aVar6.f74437a = androidx.camera.camera2.internal.l.o(aVar6.f74437a, iMProductWithAnalytics.getItem().getBrand());
                        aVar6.f74438c = aVar6.f74438c || iMProductWithAnalytics.getItem().getInStock();
                        String str = aVar6.f74439d;
                        int i10 = i8;
                        String str2 = "";
                        if (Intrinsics.e(eVar3.f73661i, "store-menu-search-instamart")) {
                            InstamartProduct item = iMProductWithAnalytics.getItem();
                            if (n0.A(item)) {
                                variation = null;
                            } else {
                                Iterator<T> it4 = item.getVariations().iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        aVar3 = aVar3;
                                        variation = item.getVariations().get(0);
                                        break;
                                    } else {
                                        variation = (Variation) it4.next();
                                        if (variation.isListingVariant()) {
                                        }
                                    }
                                }
                                if (variation != null && (shortDescription = variation.getShortDescription()) != null) {
                                    str2 = shortDescription;
                                }
                            }
                            if (variation != null) {
                                str2 = shortDescription;
                            }
                        } else {
                            aVar3 = aVar3;
                        }
                        aVar6.f74439d = str.concat(str2);
                        if (iMProductWithAnalytics.getItem().getVariations().isEmpty()) {
                            arrayList = arrayList5;
                            f0Var = f0Var2;
                        } else {
                            arrayList = arrayList5;
                            f0Var = f0Var2;
                            in.swiggy.android.widget.instamart.item.kit.interfaces.a aVarJ = f0Var.j(i10, observableInt, eVar3.f73665m, iMProductWithAnalytics, aVar6);
                            if (aVarJ instanceof in.swiggy.android.widget.instamart.item.kit.c) {
                                aVar6.f74440e = Math.max(aVar6.f74440e, ((in.swiggy.android.widget.instamart.item.kit.c) aVarJ).b());
                            }
                            arrayList.add(aVarJ);
                        }
                        arrayList5 = arrayList;
                        i8 = i9;
                        aVar3 = aVar3;
                    }
                    ArrayList arrayList6 = arrayList5;
                    aVar2 = aVar3;
                    int i11 = aVar6.f74440e;
                    Integer numValueOf = Integer.valueOf(i11);
                    if (i11 <= 0) {
                        numValueOf = null;
                    }
                    iMax = Math.max(iMax, Integer.valueOf(Math.max(i7, numValueOf != null ? numValueOf.intValue() : 0)).intValue());
                    arrayList3.add(new Pair(Integer.valueOf(i3), arrayList6));
                    eVar = eVar3;
                } else {
                    aVar2 = aVar3;
                    if (!(eVar2 instanceof in.swiggy.android.tejas.im.dynamicItemCard.d) && !Intrinsics.e(eVar2, in.swiggy.android.tejas.im.dynamicItemCard.c.INSTANCE)) {
                        p.j();
                        return;
                    }
                }
                i3 = i4;
                aVar3 = aVar2;
            } else {
                in.swiggy.android.tejas.im.dynamicItemCard.a aVar7 = aVar3;
                int i12 = 0;
                Integer numValueOf2 = Integer.valueOf(iMax);
                if (iMax <= 0) {
                    numValueOf2 = null;
                }
                int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : eVar.x;
                if (iIntValue2 > 0) {
                    eVar.x = iIntValue2;
                }
                Iterator it5 = aVar7.getItems().iterator();
                while (true) {
                    int i13 = i12;
                    if (!it5.hasNext()) {
                        Iterator it6 = CollectionsKt.s0(new in.swiggy.android.feature.address.a(22), arrayList3).iterator();
                        while (it6.hasNext()) {
                            arrayList2.addAll((List) ((Pair) it6.next()).b);
                        }
                        return;
                    }
                    Object next2 = it5.next();
                    i12 = i13 + 1;
                    if (i13 < 0) {
                        a0.p();
                        throw null;
                    }
                    in.swiggy.android.tejas.im.dynamicItemCard.e eVar4 = (in.swiggy.android.tejas.im.dynamicItemCard.e) next2;
                    if (eVar4 instanceof in.swiggy.android.tejas.im.dynamicItemCard.d) {
                        Integer numValueOf3 = Integer.valueOf(i13);
                        GridMediaSection gridMediaSectionA = ((in.swiggy.android.tejas.im.dynamicItemCard.d) eVar4).a();
                        dagger.b bVar2 = eVar.u;
                        if (bVar2 == null) {
                            obj = EmptyList.f87280a;
                            aVar = aVar4;
                        } else {
                            in.swiggy.android.analytics.interfaces.a aVar8 = aVar4.b.p;
                            if (aVar8 != null) {
                                List<Object> info = gridMediaSectionA.getInfo();
                                ArrayList<DynamicCreativeConfig> arrayList7 = new ArrayList();
                                for (Object obj3 : info) {
                                    if (obj3 instanceof DynamicCreativeConfig) {
                                        arrayList7.add(obj3);
                                    }
                                }
                                ArrayList arrayList8 = new ArrayList(b0.q(arrayList7, 10));
                                for (DynamicCreativeConfig dynamicCreativeConfig : arrayList7) {
                                    in.swiggy.android.dynamicwidget.common.theme.b bVar3 = eVar.f73654a;
                                    in.swiggy.android.mxn.feature.dynamicwidget.e eVar5 = new in.swiggy.android.mxn.feature.dynamicwidget.e(dynamicCreativeConfig, eVar.w, iIntValue2, eVar.f73663k, eVar.f73661i, aVar8, new DynamicItemCardCollectionSectionViewModel$createDynamicWidgetViewModels$1$1(4, eVar, e.class, "composedCta", "composedCta(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/ArrayList;)V", 0), "", eVar.f73662j, 0, false, null, null, eVar.f73665m, eVar.f73657e, eVar.f73656d, eVar.f73655c, null, eVar.o, null, null, null, null, bVar3.f47581a, bVar3.b, 66337792);
                                    bVar2.injectMembers(eVar5);
                                    eVar5.init();
                                    arrayList8.add(eVar5);
                                    aVar4 = aVar4;
                                }
                                aVar = aVar4;
                                obj = arrayList8;
                            } else {
                                aVar = aVar4;
                                obj = EmptyList.f87280a;
                            }
                        }
                        arrayList3.add(new Pair(numValueOf3, obj));
                    } else {
                        aVar = aVar4;
                        iIntValue2 = iIntValue2;
                        if (!(eVar4 instanceof in.swiggy.android.tejas.im.dynamicItemCard.b) && !Intrinsics.e(eVar4, in.swiggy.android.tejas.im.dynamicItemCard.c.INSTANCE)) {
                            p.j();
                            return;
                        }
                    }
                    aVar4 = aVar;
                    iIntValue2 = iIntValue2;
                }
            }
        }
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.w;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.x;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.v;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.x;
    }
}
