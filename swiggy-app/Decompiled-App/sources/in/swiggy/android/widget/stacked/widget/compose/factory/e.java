package in.swiggy.android.widget.stacked.widget.compose.factory;

import com.facebook.appevents.j;
import com.google.common.collect.ImmutableSet;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.TabType;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.g;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.v;
import in.swiggy.android.widget.stacked.widget.compose.kit.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements in.swiggy.android.widget.compose.kit.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.e f78379a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f78381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b2 f78382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f78383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.e f78384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.b f78385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f78386i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.a f78387j;

    public e(in.swiggy.android.listingkit.interfaces.e eVar, in.swiggy.android.analytics.interfaces.a aVar, String str, ImmutableSet immutableSet, b2 b2Var, IFeatureFlags iFeatureFlags, in.swiggy.android.instamart.repository.e eVar2, in.swiggy.android.instamart.repository.b bVar, k kVar, dagger.a aVar2) {
        eVar.getClass();
        aVar.getClass();
        str.getClass();
        immutableSet.getClass();
        b2Var.getClass();
        iFeatureFlags.getClass();
        eVar2.getClass();
        bVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        this.f78379a = eVar;
        this.b = aVar;
        this.f78380c = str;
        this.f78381d = immutableSet;
        this.f78382e = b2Var;
        this.f78383f = iFeatureFlags;
        this.f78384g = eVar2;
        this.f78385h = bVar;
        this.f78386i = kVar;
        this.f78387j = aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01da  */
    /* JADX WARN: Code duplicated, block: B:137:0x0237  */
    /* JADX WARN: Code duplicated, block: B:139:0x0241 A[EDGE_INSN: B:139:0x0241->B:151:0x0277 BREAK  A[LOOP:12: B:146:0x025f->B:375:?]] */
    /* JADX WARN: Code duplicated, block: B:140:0x0243  */
    /* JADX WARN: Code duplicated, block: B:142:0x0251  */
    /* JADX WARN: Code duplicated, block: B:145:0x025b  */
    /* JADX WARN: Code duplicated, block: B:148:0x0265  */
    /* JADX WARN: Code duplicated, block: B:153:0x027a  */
    /* JADX WARN: Code duplicated, block: B:155:0x0280  */
    /* JADX WARN: Code duplicated, block: B:156:0x0282  */
    /* JADX WARN: Code duplicated, block: B:159:0x028f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    /* JADX WARN: Code duplicated, block: B:160:0x0291  */
    /* JADX WARN: Code duplicated, block: B:162:0x0297  */
    /* JADX WARN: Code duplicated, block: B:163:0x029a  */
    /* JADX WARN: Code duplicated, block: B:165:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:168:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:170:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:171:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:174:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:176:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:179:0x0310  */
    /* JADX WARN: Code duplicated, block: B:181:0x0315  */
    /* JADX WARN: Code duplicated, block: B:184:0x0324  */
    /* JADX WARN: Code duplicated, block: B:186:0x032c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:187:0x032e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0335  */
    /* JADX WARN: Code duplicated, block: B:190:0x0339  */
    /* JADX WARN: Code duplicated, block: B:193:0x0346  */
    /* JADX WARN: Code duplicated, block: B:199:0x0359  */
    /* JADX WARN: Code duplicated, block: B:202:0x0380  */
    /* JADX WARN: Code duplicated, block: B:205:0x038b  */
    /* JADX WARN: Code duplicated, block: B:208:0x039d  */
    /* JADX WARN: Code duplicated, block: B:210:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:217:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:219:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:222:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:224:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:227:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:229:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:233:0x040c  */
    /* JADX WARN: Code duplicated, block: B:236:0x0413  */
    /* JADX WARN: Code duplicated, block: B:239:0x0419  */
    /* JADX WARN: Code duplicated, block: B:241:0x041f  */
    /* JADX WARN: Code duplicated, block: B:242:0x0422  */
    /* JADX WARN: Code duplicated, block: B:245:0x0427  */
    /* JADX WARN: Code duplicated, block: B:246:0x0429 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:247:0x042b  */
    /* JADX WARN: Code duplicated, block: B:250:0x043f  */
    /* JADX WARN: Code duplicated, block: B:253:0x0448  */
    /* JADX WARN: Code duplicated, block: B:256:0x045c  */
    /* JADX WARN: Code duplicated, block: B:258:0x0466  */
    /* JADX WARN: Code duplicated, block: B:261:0x046d  */
    /* JADX WARN: Code duplicated, block: B:263:0x0471  */
    /* JADX WARN: Code duplicated, block: B:266:0x048f  */
    /* JADX WARN: Code duplicated, block: B:271:0x049e  */
    /* JADX WARN: Code duplicated, block: B:273:0x04a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:274:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:275:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:278:0x04b7 A[LOOP:11: B:276:0x04b1->B:278:0x04b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:282:0x0509  */
    /* JADX WARN: Code duplicated, block: B:285:0x0513  */
    /* JADX WARN: Code duplicated, block: B:289:0x0559 A[LOOP:10: B:287:0x0553->B:289:0x0559, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:292:0x0575  */
    /* JADX WARN: Code duplicated, block: B:298:0x0588  */
    /* JADX WARN: Code duplicated, block: B:301:0x059c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:302:0x059e  */
    /* JADX WARN: Code duplicated, block: B:309:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:311:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:364:0x03b3 A[EDGE_INSN: B:364:0x03b3->B:214:0x03b3 BREAK  A[LOOP:8: B:206:0x0393->B:367:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x03b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x03fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x0241 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:? A[LOOP:12: B:146:0x025f->B:375:?, LOOP_END, SYNTHETIC] */
    public static h0 e(e eVar, in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar2, h hVar, AnalyticsData analyticsData, Set set, in.swiggy.android.widget.stacked.widget.compose.kit.b bVar, int i2) {
        String str;
        List listK;
        Iterator it;
        boolean z;
        String str2;
        d dVar;
        AnalyticsData analyticsDataA;
        HashMap map;
        Function0 function0;
        Map map2;
        int i3;
        BusinessLine businessLine;
        Integer position;
        in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar3;
        HashMap mapB;
        Map<String, String> extraData;
        AnalyticsData analyticsDataCopyWithExtraParams;
        Map<String, String> extraData2;
        IFeatureFlags iFeatureFlags;
        boolean z2;
        e0 e0Var;
        kotlinx.collections.immutable.e eVar4;
        ArrayList arrayList;
        Iterator it2;
        boolean z3;
        v vVar;
        Map<String, String> extraData3;
        String strI;
        RequestContextMetadata contextMetadata;
        Map<String, String> metaData;
        String strF;
        LinkedHashMap linkedHashMap;
        Map<String, String> extraData4;
        Map<String, String> extraData5;
        String str3;
        Map<String, String> extraData6;
        ArrayList arrayList2;
        String str4;
        String str5;
        String value;
        ListIterator listIterator;
        Object objPrevious;
        HashMap map3;
        String str6;
        String str7;
        HashMap map4;
        String str8;
        String str9;
        boolean z4;
        boolean z5;
        Set set2 = (i2 & 8) != 0 ? eVar.f78381d : set;
        in.swiggy.android.widget.stacked.widget.compose.kit.b bVar2 = (i2 & 16) != 0 ? null : bVar;
        String str10 = eVar.f78380c;
        dagger.a aVar = eVar.f78387j;
        BusinessLine businessLine2 = hVar.f69886k;
        set2.getClass();
        if (eVar2.a().m().e() != TabType.TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT) {
            if (businessLine2 != BusinessLine.Instamart) {
                z5 = false;
            } else {
                ((a) aVar.get()).getClass();
                in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVarA = eVar2.a();
                if (fVarA.p() && !fVarA.k().isEmpty()) {
                    String strZ = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.z(eVar2);
                    List listK2 = fVarA.k();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : listK2) {
                        g gVar = (g) obj;
                        if (gVar.c().getItemsCount() > 0 || Intrinsics.e(gVar.g(), strZ)) {
                            arrayList3.add(obj);
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        z5 = !fVarA.k().isEmpty();
                    } else {
                        if (!arrayList3.isEmpty()) {
                            Iterator it3 = arrayList3.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    g gVar2 = (g) it3.next();
                                    if (gVar2.c().getItemsCount() != 0) {
                                        GridWidgetItem gridWidgetItemC = gVar2.c();
                                        in.swiggy.android.tejas.commons.instamart.grid.models.a aVar2 = gridWidgetItemC instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) gridWidgetItemC : null;
                                        if (aVar2 == null) {
                                            GridWidgetItem gridWidgetItemC2 = gVar2.c();
                                            in.swiggy.android.tejas.im.dynamicItemCard.a aVar3 = gridWidgetItemC2 instanceof in.swiggy.android.tejas.im.dynamicItemCard.a ? (in.swiggy.android.tejas.im.dynamicItemCard.a) gridWidgetItemC2 : null;
                                            if (aVar3 != null) {
                                                List items = aVar3.getItems();
                                                ArrayList arrayList4 = new ArrayList();
                                                for (Object obj2 : items) {
                                                    if (obj2 instanceof in.swiggy.android.tejas.im.dynamicItemCard.b) {
                                                        arrayList4.add(obj2);
                                                    }
                                                }
                                                ArrayList arrayList5 = new ArrayList(b0.q(arrayList4, 10));
                                                Iterator it4 = arrayList4.iterator();
                                                while (it4.hasNext()) {
                                                    arrayList5.add(((in.swiggy.android.tejas.im.dynamicItemCard.b) it4.next()).a());
                                                }
                                                if (arrayList5.isEmpty()) {
                                                    List items2 = aVar3.getItems();
                                                    if (!(items2 instanceof Collection) || !items2.isEmpty()) {
                                                        Iterator it5 = items2.iterator();
                                                        while (true) {
                                                            if (it5.hasNext()) {
                                                                in.swiggy.android.tejas.im.dynamicItemCard.e eVar5 = (in.swiggy.android.tejas.im.dynamicItemCard.e) it5.next();
                                                                if (eVar5 instanceof in.swiggy.android.tejas.im.dynamicItemCard.d) {
                                                                    List<Object> info = ((in.swiggy.android.tejas.im.dynamicItemCard.d) eVar5).a().getInfo();
                                                                    if (!(info instanceof Collection) || !info.isEmpty()) {
                                                                        Iterator<T> it6 = info.iterator();
                                                                        while (true) {
                                                                            if (!it6.hasNext()) {
                                                                                continue;
                                                                            } else if (it6.next() instanceof DynamicCreativeConfig) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (arrayList5.isEmpty()) {
                                                    continue;
                                                } else {
                                                    Iterator it7 = arrayList5.iterator();
                                                    while (true) {
                                                        if (it7.hasNext()) {
                                                            in.swiggy.android.tejas.commons.instamart.grid.models.a aVar4 = (in.swiggy.android.tejas.commons.instamart.grid.models.a) it7.next();
                                                            if (aVar4.k() == ItemWidgetType.VIEW_TYPE_OIC_V4 || aVar4.k() == ItemWidgetType.VIEW_TYPE_OIC_V4_PRICE_FIRST) {
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            }
                                            z5 = false;
                                        } else if ((!gVar2.j() && aVar2.getItems().isEmpty()) || (aVar2.k() != ItemWidgetType.VIEW_TYPE_OIC_V4 && aVar2.k() != ItemWidgetType.VIEW_TYPE_OIC_V4_PRICE_FIRST)) {
                                            z5 = false;
                                        }
                                    }
                                }
                            }
                        }
                        z5 = true;
                    }
                } else {
                    z5 = false;
                }
            }
            if (z5) {
                str = hVar.f69878c;
                if (Intrinsics.e(str, "explore") || eVar2.a().p()) {
                    if (eVar2.a().p()) {
                        z = false;
                        break;
                    }
                    listK = eVar2.a().k();
                    if (!(listK instanceof Collection) && listK.isEmpty()) {
                        z = false;
                        break;
                    }
                    it = listK.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (((g) it.next()).c().getItemsCount() == 0) {
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        if (StringsKt.T(str)) {
                            str2 = str10;
                        } else {
                            str2 = str;
                        }
                        analyticsDataA = eVar2.a().a();
                        if (analyticsDataA == null) {
                            if (analyticsData == null) {
                                if (StringsKt.T(str)) {
                                    str9 = str10;
                                } else {
                                    str9 = str;
                                }
                                analyticsDataA = new AnalyticsData(str9, null, null, null, null, null, null, null, 254, null);
                            } else {
                                analyticsDataA = analyticsData;
                            }
                        }
                        map = hVar.f69881f;
                        function0 = hVar.f69882g;
                        map2 = hVar.f69885j;
                        i3 = hVar.f69877a;
                        businessLine = BusinessLine.Instamart;
                        if (businessLine2 == businessLine) {
                            a aVar5 = (a) aVar.get();
                            if (analyticsData != null) {
                                extraData3 = analyticsData.getExtraData();
                            } else {
                                extraData3 = null;
                            }
                            strI = eVar2.a().i();
                            contextMetadata = eVar2.getContextMetadata();
                            if (contextMetadata != null) {
                                metaData = contextMetadata.getMetaData();
                            } else {
                                metaData = null;
                            }
                            strF = eVar.f78386i.f(StoreType.PRIMARY);
                            aVar5.getClass();
                            strI.getClass();
                            linkedHashMap = new LinkedHashMap();
                            extraData4 = analyticsDataA.getExtraData();
                            if (extraData4 != null) {
                                linkedHashMap.putAll(extraData4);
                            }
                            if (extraData3 != null) {
                                linkedHashMap.putAll(extraData3);
                            }
                            extraData5 = analyticsDataA.getExtraData();
                            if (extraData5 != null || (str3 = extraData5.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) == null) {
                                if (extraData3 != null) {
                                    str3 = extraData3.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null) {
                                    str3 = "null";
                                }
                            }
                            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str3);
                            extraData6 = analyticsDataA.getExtraData();
                            if (extraData6 != null && (str8 = extraData6.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID)) != null) {
                                strI = str8;
                            }
                            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, strI);
                            if (!map2.isEmpty()) {
                                linkedHashMap.putAll(map2);
                            }
                            int i4 = i3 + 1;
                            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i4));
                            linkedHashMap.put("vposw", String.valueOf(i4));
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar6 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            ArrayList arrayList6 = (ArrayList) function0.invoke();
                            aVar6.getClass();
                            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList6));
                            if (map != null) {
                                linkedHashMap.putAll(map);
                            }
                            arrayList2 = (ArrayList) function0.invoke();
                            if (arrayList2 != null) {
                                listIterator = arrayList2.listIterator(arrayList2.size());
                                do {
                                    if (listIterator.hasPrevious()) {
                                        objPrevious = null;
                                        break;
                                    }
                                    objPrevious = listIterator.previous();
                                    map4 = (HashMap) objPrevious;
                                    if (!map4.containsKey("l2NodeVal")) {
                                        break;
                                    }
                                } while (!map4.containsKey("l2NodePos"));
                                map3 = (HashMap) objPrevious;
                                if (map3 != null) {
                                    str6 = (String) map3.get("l2NodeVal");
                                    if (str6 != null) {
                                    }
                                    str7 = (String) map3.get("l2NodePos");
                                    if (str7 != null) {
                                    }
                                }
                            }
                            if (metaData != null) {
                                for (Map.Entry<String, String> entry : metaData.entrySet()) {
                                    String key = entry.getKey();
                                    value = entry.getValue();
                                    if (value.length() == 0) {
                                        value = "null";
                                    }
                                    linkedHashMap.put(key, value);
                                }
                            }
                            str4 = (String) linkedHashMap.get("storeId");
                            if (str4 != null || StringsKt.T(str4)) {
                                str4 = null;
                            }
                            if (strF == null) {
                                if (StringsKt.T(strF)) {
                                    str5 = null;
                                } else {
                                    str5 = strF;
                                }
                                if (str5 == null) {
                                    str4 = str5;
                                } else if (str4 == null) {
                                    str4 = "-";
                                }
                            } else if (str4 == null) {
                                str4 = "-";
                            }
                            linkedHashMap.put("storeId", str4);
                            linkedHashMap.put("bl", "IM");
                            linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
                            if (linkedHashMap.containsKey(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) {
                                String str11 = (String) linkedHashMap.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                                linkedHashMap.put("requestId", str11 != null ? str11 : "-");
                                linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                            }
                            linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION);
                            analyticsDataCopyWithExtraParams = analyticsDataA.copyWithExtraParams(linkedHashMap);
                            eVar3 = eVar2;
                        } else {
                            position = analyticsDataA.getPosition();
                            if (position == null) {
                                position = Integer.valueOf(hVar.b);
                            } else {
                                if (position.intValue() <= 0) {
                                    position = null;
                                }
                                if (position == null) {
                                    position = Integer.valueOf(hVar.b);
                                }
                            }
                            analyticsDataA.setPosition(position);
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String strI2 = eVar2.a().i();
                            aVar7.getClass();
                            eVar3 = eVar2;
                            mapB = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.b(eVar3, strI2);
                            if (analyticsData != null && (extraData2 = analyticsData.getExtraData()) != null) {
                                mapB.putAll(extraData2);
                            }
                            extraData = analyticsDataA.getExtraData();
                            if (extraData != null) {
                                mapB.putAll(extraData);
                            }
                            if (map != null) {
                                if (businessLine2 == businessLine) {
                                    mapB.putAll(map);
                                } else {
                                    for (Map.Entry entry2 : map.entrySet()) {
                                        mapB.putIfAbsent((String) entry2.getKey(), (String) entry2.getValue());
                                    }
                                }
                            }
                            int i5 = i3 + 1;
                            mapB.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i5));
                            mapB.put("vposw", String.valueOf(i5));
                            x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, (ArrayList) function0.invoke(), mapB, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
                            analyticsDataCopyWithExtraParams = analyticsDataA.copyWithExtraParams(mapB);
                        }
                        in.swiggy.android.analytics.interfaces.a aVar8 = eVar.b;
                        String str12 = str2;
                        b2 b2Var = eVar.f78382e;
                        iFeatureFlags = eVar.f78383f;
                        iFeatureFlags.getClass();
                        if (j.O(iFeatureFlags.getValue("android_stacked_widget_parallax_enabled_v2"), j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) || in.swiggy.android.commons.liteListing.g.c()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        dVar = new d(eVar3, analyticsDataCopyWithExtraParams, str12, aVar8, set2, hVar, b2Var, z2, eVar.f78384g, eVar.f78385h, eVar.f78386i, eVar.f78387j, bVar2, in.swiggy.android.commons.utils.f.b());
                        e0Var = dVar.F;
                        Object value2 = e0Var.f87960a.getValue();
                        value2.getClass();
                        eVar4 = ((q) value2).f78500h;
                        List listK3 = eVar2.a().k();
                        arrayList = new ArrayList(b0.q(listK3, 10));
                        it2 = listK3.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(((g) it2.next()).g());
                        }
                        Set setI0 = CollectionsKt.I0(arrayList);
                        if (!eVar4.containsKey(in.swiggy.android.widget.list.unserviceable.restaurant.di.b.z(eVar2)) || (eVar2.a().p() && !eVar4.isEmpty())) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolean zE = Intrinsics.e(eVar4.keySet(), setI0);
                        if ((eVar2.a().p() && !zE) || (eVar2.a().p() && !z3)) {
                            dVar.a();
                            return null;
                        }
                        dVar.init();
                        StackedWidgetComposeWidgetFactory$createItemSlot$2 stackedWidgetComposeWidgetFactory$createItemSlot$2 = new StackedWidgetComposeWidgetFactory$createItemSlot$2(1, dVar, d.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
                        StackedWidgetComposeWidgetFactory$createItemSlot$3 stackedWidgetComposeWidgetFactory$createItemSlot$3 = new StackedWidgetComposeWidgetFactory$createItemSlot$3(0, dVar, d.class, "onImpression", "onImpression()V", 0);
                        StackedWidgetComposeWidgetFactory$createItemSlot$4 stackedWidgetComposeWidgetFactory$createItemSlot$4 = new StackedWidgetComposeWidgetFactory$createItemSlot$4(0, dVar, d.class, "dispose", "dispose()V", 0);
                        if (eVar2.a().p()) {
                            vVar = new v(0.01f, null, 5);
                        } else {
                            vVar = new v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
                        }
                        return new h0(e0Var, stackedWidgetComposeWidgetFactory$createItemSlot$2, stackedWidgetComposeWidgetFactory$createItemSlot$3, vVar, null, null, false, null, null, null, null, null, stackedWidgetComposeWidgetFactory$createItemSlot$4, null, null, null, 61424);
                    }
                } else {
                    List listK4 = eVar2.a().k();
                    if (!(listK4 instanceof Collection) || !listK4.isEmpty()) {
                        Iterator it8 = listK4.iterator();
                        while (true) {
                            if (!it8.hasNext()) {
                                z4 = false;
                                break;
                            }
                            GridWidgetItem gridWidgetItemC3 = ((g) it8.next()).c();
                            if (((gridWidgetItemC3 instanceof GridMediaSection) || (gridWidgetItemC3 instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b) || (gridWidgetItemC3 instanceof GridSimilarRestaurantSection) || (gridWidgetItemC3 instanceof GridDishFirstSection)) ? false : true) {
                                z4 = true;
                                break;
                            }
                        }
                    } else {
                        z4 = false;
                        break;
                    }
                    if (!z4) {
                        if (eVar2.a().p()) {
                            z = false;
                            break;
                        }
                        listK = eVar2.a().k();
                        if (!(listK instanceof Collection)) {
                            it = listK.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z = false;
                                    break;
                                }
                                if (((g) it.next()).c().getItemsCount() == 0) {
                                    z = true;
                                    break;
                                }
                            }
                        } else {
                            it = listK.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z = false;
                                    break;
                                }
                                if (((g) it.next()).c().getItemsCount() == 0) {
                                    z = true;
                                    break;
                                }
                            }
                        }
                        if (!z) {
                            if (StringsKt.T(str)) {
                                str2 = str10;
                            } else {
                                str2 = str;
                            }
                            analyticsDataA = eVar2.a().a();
                            if (analyticsDataA == null) {
                                if (analyticsData == null) {
                                    if (StringsKt.T(str)) {
                                        str9 = str10;
                                    } else {
                                        str9 = str;
                                    }
                                    analyticsDataA = new AnalyticsData(str9, null, null, null, null, null, null, null, 254, null);
                                } else {
                                    analyticsDataA = analyticsData;
                                }
                            }
                            map = hVar.f69881f;
                            function0 = hVar.f69882g;
                            map2 = hVar.f69885j;
                            i3 = hVar.f69877a;
                            businessLine = BusinessLine.Instamart;
                            if (businessLine2 == businessLine) {
                                a aVar9 = (a) aVar.get();
                                if (analyticsData != null) {
                                    extraData3 = analyticsData.getExtraData();
                                } else {
                                    extraData3 = null;
                                }
                                strI = eVar2.a().i();
                                contextMetadata = eVar2.getContextMetadata();
                                if (contextMetadata != null) {
                                    metaData = contextMetadata.getMetaData();
                                } else {
                                    metaData = null;
                                }
                                strF = eVar.f78386i.f(StoreType.PRIMARY);
                                aVar9.getClass();
                                strI.getClass();
                                linkedHashMap = new LinkedHashMap();
                                extraData4 = analyticsDataA.getExtraData();
                                if (extraData4 != null) {
                                    linkedHashMap.putAll(extraData4);
                                }
                                if (extraData3 != null) {
                                    linkedHashMap.putAll(extraData3);
                                }
                                extraData5 = analyticsDataA.getExtraData();
                                if (extraData5 != null) {
                                    if (extraData3 != null) {
                                        str3 = extraData3.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                                    } else {
                                        str3 = null;
                                    }
                                    if (str3 == null) {
                                        str3 = "null";
                                    }
                                } else {
                                    if (extraData3 != null) {
                                        str3 = extraData3.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                                    } else {
                                        str3 = null;
                                    }
                                    if (str3 == null) {
                                        str3 = "null";
                                    }
                                }
                                linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str3);
                                extraData6 = analyticsDataA.getExtraData();
                                if (extraData6 != null) {
                                    strI = str8;
                                }
                                linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, strI);
                                if (!map2.isEmpty()) {
                                    linkedHashMap.putAll(map2);
                                }
                                int i6 = i3 + 1;
                                linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i6));
                                linkedHashMap.put("vposw", String.valueOf(i6));
                                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar10 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                ArrayList arrayList7 = (ArrayList) function0.invoke();
                                aVar10.getClass();
                                linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList7));
                                if (map != null) {
                                    linkedHashMap.putAll(map);
                                }
                                arrayList2 = (ArrayList) function0.invoke();
                                if (arrayList2 != null) {
                                    listIterator = arrayList2.listIterator(arrayList2.size());
                                    do {
                                        if (listIterator.hasPrevious()) {
                                            objPrevious = null;
                                            break;
                                        }
                                        objPrevious = listIterator.previous();
                                        map4 = (HashMap) objPrevious;
                                        if (!map4.containsKey("l2NodeVal")) {
                                            break;
                                            break;
                                        }
                                    } while (!map4.containsKey("l2NodePos"));
                                    map3 = (HashMap) objPrevious;
                                    if (map3 != null) {
                                        str6 = (String) map3.get("l2NodeVal");
                                        if (str6 != null) {
                                        }
                                        str7 = (String) map3.get("l2NodePos");
                                        if (str7 != null) {
                                        }
                                    }
                                }
                                if (metaData != null) {
                                    while (r1.hasNext()) {
                                        String key2 = entry.getKey();
                                        value = entry.getValue();
                                        if (value.length() == 0) {
                                            value = "null";
                                        }
                                        linkedHashMap.put(key2, value);
                                    }
                                }
                                str4 = (String) linkedHashMap.get("storeId");
                                if (str4 != null) {
                                    str4 = null;
                                } else {
                                    str4 = null;
                                }
                                if (strF == null) {
                                    if (StringsKt.T(strF)) {
                                        str5 = strF;
                                    } else {
                                        str5 = null;
                                    }
                                    if (str5 == null) {
                                        str4 = str5;
                                    } else if (str4 == null) {
                                        str4 = "-";
                                    }
                                } else if (str4 == null) {
                                    str4 = "-";
                                }
                                linkedHashMap.put("storeId", str4);
                                linkedHashMap.put("bl", "IM");
                                linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
                                if (linkedHashMap.containsKey(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) {
                                    String str13 = (String) linkedHashMap.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                                    linkedHashMap.put("requestId", str13 != null ? str13 : "-");
                                    linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                                }
                                linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION);
                                analyticsDataCopyWithExtraParams = analyticsDataA.copyWithExtraParams(linkedHashMap);
                                eVar3 = eVar2;
                            } else {
                                position = analyticsDataA.getPosition();
                                if (position == null) {
                                    position = Integer.valueOf(hVar.b);
                                } else {
                                    if (position.intValue() <= 0) {
                                        position = null;
                                    }
                                    if (position == null) {
                                        position = Integer.valueOf(hVar.b);
                                    }
                                }
                                analyticsDataA.setPosition(position);
                                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar11 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                String strI3 = eVar2.a().i();
                                aVar11.getClass();
                                eVar3 = eVar2;
                                mapB = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.b(eVar3, strI3);
                                if (analyticsData != null) {
                                    mapB.putAll(extraData2);
                                }
                                extraData = analyticsDataA.getExtraData();
                                if (extraData != null) {
                                    mapB.putAll(extraData);
                                }
                                if (map != null) {
                                    if (businessLine2 == businessLine) {
                                        mapB.putAll(map);
                                    } else {
                                        while (r1.hasNext()) {
                                            mapB.putIfAbsent((String) entry2.getKey(), (String) entry2.getValue());
                                        }
                                    }
                                }
                                int i7 = i3 + 1;
                                mapB.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i7));
                                mapB.put("vposw", String.valueOf(i7));
                                x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, (ArrayList) function0.invoke(), mapB, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
                                analyticsDataCopyWithExtraParams = analyticsDataA.copyWithExtraParams(mapB);
                            }
                            in.swiggy.android.analytics.interfaces.a aVar12 = eVar.b;
                            String str14 = str2;
                            b2 b2Var2 = eVar.f78382e;
                            iFeatureFlags = eVar.f78383f;
                            iFeatureFlags.getClass();
                            if (j.O(iFeatureFlags.getValue("android_stacked_widget_parallax_enabled_v2"), j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            dVar = new d(eVar3, analyticsDataCopyWithExtraParams, str14, aVar12, set2, hVar, b2Var2, z2, eVar.f78384g, eVar.f78385h, eVar.f78386i, eVar.f78387j, bVar2, in.swiggy.android.commons.utils.f.b());
                            e0Var = dVar.F;
                            Object value3 = e0Var.f87960a.getValue();
                            value3.getClass();
                            eVar4 = ((q) value3).f78500h;
                            List listK5 = eVar2.a().k();
                            arrayList = new ArrayList(b0.q(listK5, 10));
                            it2 = listK5.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(((g) it2.next()).g());
                            }
                            Set setI1 = CollectionsKt.I0(arrayList);
                            if (eVar4.containsKey(in.swiggy.android.widget.list.unserviceable.restaurant.di.b.z(eVar2))) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            boolean zE2 = Intrinsics.e(eVar4.keySet(), setI1);
                            if (eVar2.a().p()) {
                                dVar.init();
                                StackedWidgetComposeWidgetFactory$createItemSlot$2 stackedWidgetComposeWidgetFactory$createItemSlot$5 = new StackedWidgetComposeWidgetFactory$createItemSlot$2(1, dVar, d.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
                                StackedWidgetComposeWidgetFactory$createItemSlot$3 stackedWidgetComposeWidgetFactory$createItemSlot$6 = new StackedWidgetComposeWidgetFactory$createItemSlot$3(0, dVar, d.class, "onImpression", "onImpression()V", 0);
                                StackedWidgetComposeWidgetFactory$createItemSlot$4 stackedWidgetComposeWidgetFactory$createItemSlot$7 = new StackedWidgetComposeWidgetFactory$createItemSlot$4(0, dVar, d.class, "dispose", "dispose()V", 0);
                                if (eVar2.a().p()) {
                                    vVar = new v(0.01f, null, 5);
                                } else {
                                    vVar = new v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
                                }
                                return new h0(e0Var, stackedWidgetComposeWidgetFactory$createItemSlot$5, stackedWidgetComposeWidgetFactory$createItemSlot$6, vVar, null, null, false, null, null, null, null, null, stackedWidgetComposeWidgetFactory$createItemSlot$7, null, null, null, 61424);
                            }
                            dVar.init();
                            StackedWidgetComposeWidgetFactory$createItemSlot$2 stackedWidgetComposeWidgetFactory$createItemSlot$8 = new StackedWidgetComposeWidgetFactory$createItemSlot$2(1, dVar, d.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
                            StackedWidgetComposeWidgetFactory$createItemSlot$3 stackedWidgetComposeWidgetFactory$createItemSlot$9 = new StackedWidgetComposeWidgetFactory$createItemSlot$3(0, dVar, d.class, "onImpression", "onImpression()V", 0);
                            StackedWidgetComposeWidgetFactory$createItemSlot$4 stackedWidgetComposeWidgetFactory$createItemSlot$10 = new StackedWidgetComposeWidgetFactory$createItemSlot$4(0, dVar, d.class, "dispose", "dispose()V", 0);
                            if (eVar2.a().p()) {
                                vVar = new v(0.01f, null, 5);
                            } else {
                                vVar = new v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
                            }
                            return new h0(e0Var, stackedWidgetComposeWidgetFactory$createItemSlot$8, stackedWidgetComposeWidgetFactory$createItemSlot$9, vVar, null, null, false, null, null, null, null, null, stackedWidgetComposeWidgetFactory$createItemSlot$10, null, null, null, 61424);
                            dVar.a();
                            return null;
                        }
                    }
                }
            }
        } else {
            str = hVar.f69878c;
            if (Intrinsics.e(str, "explore")) {
                if (eVar2.a().p()) {
                    z = false;
                    break;
                }
                listK = eVar2.a().k();
                if (!(listK instanceof Collection)) {
                    it = listK.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (((g) it.next()).c().getItemsCount() == 0) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    it = listK.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (((g) it.next()).c().getItemsCount() == 0) {
                            z = true;
                            break;
                        }
                    }
                }
                if (!z) {
                    if (StringsKt.T(str)) {
                        str2 = str10;
                    } else {
                        str2 = str;
                    }
                    analyticsDataA = eVar2.a().a();
                    if (analyticsDataA == null) {
                        if (analyticsData == null) {
                            if (StringsKt.T(str)) {
                                str9 = str10;
                            } else {
                                str9 = str;
                            }
                            analyticsDataA = new AnalyticsData(str9, null, null, null, null, null, null, null, 254, null);
                        } else {
                            analyticsDataA = analyticsData;
                        }
                    }
                    map = hVar.f69881f;
                    function0 = hVar.f69882g;
                    map2 = hVar.f69885j;
                    i3 = hVar.f69877a;
                    businessLine = BusinessLine.Instamart;
                    if (businessLine2 == businessLine) {
                        a aVar13 = (a) aVar.get();
                        if (analyticsData != null) {
                            extraData3 = analyticsData.getExtraData();
                        } else {
                            extraData3 = null;
                        }
                        strI = eVar2.a().i();
                        contextMetadata = eVar2.getContextMetadata();
                        if (contextMetadata != null) {
                            metaData = contextMetadata.getMetaData();
                        } else {
                            metaData = null;
                        }
                        strF = eVar.f78386i.f(StoreType.PRIMARY);
                        aVar13.getClass();
                        strI.getClass();
                        linkedHashMap = new LinkedHashMap();
                        extraData4 = analyticsDataA.getExtraData();
                        if (extraData4 != null) {
                            linkedHashMap.putAll(extraData4);
                        }
                        if (extraData3 != null) {
                            linkedHashMap.putAll(extraData3);
                        }
                        extraData5 = analyticsDataA.getExtraData();
                        if (extraData5 != null) {
                            if (extraData3 != null) {
                                str3 = extraData3.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                            } else {
                                str3 = null;
                            }
                            if (str3 == null) {
                                str3 = "null";
                            }
                        } else {
                            if (extraData3 != null) {
                                str3 = extraData3.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                            } else {
                                str3 = null;
                            }
                            if (str3 == null) {
                                str3 = "null";
                            }
                        }
                        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str3);
                        extraData6 = analyticsDataA.getExtraData();
                        if (extraData6 != null) {
                            strI = str8;
                        }
                        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, strI);
                        if (!map2.isEmpty()) {
                            linkedHashMap.putAll(map2);
                        }
                        int i8 = i3 + 1;
                        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i8));
                        linkedHashMap.put("vposw", String.valueOf(i8));
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar14 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        ArrayList arrayList8 = (ArrayList) function0.invoke();
                        aVar14.getClass();
                        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList8));
                        if (map != null) {
                            linkedHashMap.putAll(map);
                        }
                        arrayList2 = (ArrayList) function0.invoke();
                        if (arrayList2 != null) {
                            listIterator = arrayList2.listIterator(arrayList2.size());
                            do {
                                if (listIterator.hasPrevious()) {
                                    objPrevious = null;
                                    break;
                                }
                                objPrevious = listIterator.previous();
                                map4 = (HashMap) objPrevious;
                                if (!map4.containsKey("l2NodeVal")) {
                                    break;
                                    break;
                                }
                            } while (!map4.containsKey("l2NodePos"));
                            map3 = (HashMap) objPrevious;
                            if (map3 != null) {
                                str6 = (String) map3.get("l2NodeVal");
                                if (str6 != null) {
                                }
                                str7 = (String) map3.get("l2NodePos");
                                if (str7 != null) {
                                }
                            }
                        }
                        if (metaData != null) {
                            while (r1.hasNext()) {
                                String key3 = entry.getKey();
                                value = entry.getValue();
                                if (value.length() == 0) {
                                    value = "null";
                                }
                                linkedHashMap.put(key3, value);
                            }
                        }
                        str4 = (String) linkedHashMap.get("storeId");
                        if (str4 != null) {
                            str4 = null;
                        } else {
                            str4 = null;
                        }
                        if (strF == null) {
                            if (StringsKt.T(strF)) {
                                str5 = strF;
                            } else {
                                str5 = null;
                            }
                            if (str5 == null) {
                                str4 = str5;
                            } else if (str4 == null) {
                                str4 = "-";
                            }
                        } else if (str4 == null) {
                            str4 = "-";
                        }
                        linkedHashMap.put("storeId", str4);
                        linkedHashMap.put("bl", "IM");
                        linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
                        if (linkedHashMap.containsKey(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) {
                            String str15 = (String) linkedHashMap.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                            linkedHashMap.put("requestId", str15 != null ? str15 : "-");
                            linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                        }
                        linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION);
                        analyticsDataCopyWithExtraParams = analyticsDataA.copyWithExtraParams(linkedHashMap);
                        eVar3 = eVar2;
                    } else {
                        position = analyticsDataA.getPosition();
                        if (position == null) {
                            position = Integer.valueOf(hVar.b);
                        } else {
                            if (position.intValue() <= 0) {
                                position = null;
                            }
                            if (position == null) {
                                position = Integer.valueOf(hVar.b);
                            }
                        }
                        analyticsDataA.setPosition(position);
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar15 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String strI4 = eVar2.a().i();
                        aVar15.getClass();
                        eVar3 = eVar2;
                        mapB = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.b(eVar3, strI4);
                        if (analyticsData != null) {
                            mapB.putAll(extraData2);
                        }
                        extraData = analyticsDataA.getExtraData();
                        if (extraData != null) {
                            mapB.putAll(extraData);
                        }
                        if (map != null) {
                            if (businessLine2 == businessLine) {
                                mapB.putAll(map);
                            } else {
                                while (r1.hasNext()) {
                                    mapB.putIfAbsent((String) entry2.getKey(), (String) entry2.getValue());
                                }
                            }
                        }
                        int i9 = i3 + 1;
                        mapB.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i9));
                        mapB.put("vposw", String.valueOf(i9));
                        x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, (ArrayList) function0.invoke(), mapB, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
                        analyticsDataCopyWithExtraParams = analyticsDataA.copyWithExtraParams(mapB);
                    }
                    in.swiggy.android.analytics.interfaces.a aVar16 = eVar.b;
                    String str16 = str2;
                    b2 b2Var3 = eVar.f78382e;
                    iFeatureFlags = eVar.f78383f;
                    iFeatureFlags.getClass();
                    if (j.O(iFeatureFlags.getValue("android_stacked_widget_parallax_enabled_v2"), j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    dVar = new d(eVar3, analyticsDataCopyWithExtraParams, str16, aVar16, set2, hVar, b2Var3, z2, eVar.f78384g, eVar.f78385h, eVar.f78386i, eVar.f78387j, bVar2, in.swiggy.android.commons.utils.f.b());
                    e0Var = dVar.F;
                    Object value4 = e0Var.f87960a.getValue();
                    value4.getClass();
                    eVar4 = ((q) value4).f78500h;
                    List listK6 = eVar2.a().k();
                    arrayList = new ArrayList(b0.q(listK6, 10));
                    it2 = listK6.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((g) it2.next()).g());
                    }
                    Set setI2 = CollectionsKt.I0(arrayList);
                    if (eVar4.containsKey(in.swiggy.android.widget.list.unserviceable.restaurant.di.b.z(eVar2))) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    boolean zE3 = Intrinsics.e(eVar4.keySet(), setI2);
                    if (eVar2.a().p()) {
                        dVar.init();
                        StackedWidgetComposeWidgetFactory$createItemSlot$2 stackedWidgetComposeWidgetFactory$createItemSlot$11 = new StackedWidgetComposeWidgetFactory$createItemSlot$2(1, dVar, d.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
                        StackedWidgetComposeWidgetFactory$createItemSlot$3 stackedWidgetComposeWidgetFactory$createItemSlot$12 = new StackedWidgetComposeWidgetFactory$createItemSlot$3(0, dVar, d.class, "onImpression", "onImpression()V", 0);
                        StackedWidgetComposeWidgetFactory$createItemSlot$4 stackedWidgetComposeWidgetFactory$createItemSlot$13 = new StackedWidgetComposeWidgetFactory$createItemSlot$4(0, dVar, d.class, "dispose", "dispose()V", 0);
                        if (eVar2.a().p()) {
                            vVar = new v(0.01f, null, 5);
                        } else {
                            vVar = new v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
                        }
                        return new h0(e0Var, stackedWidgetComposeWidgetFactory$createItemSlot$11, stackedWidgetComposeWidgetFactory$createItemSlot$12, vVar, null, null, false, null, null, null, null, null, stackedWidgetComposeWidgetFactory$createItemSlot$13, null, null, null, 61424);
                    }
                    dVar.init();
                    StackedWidgetComposeWidgetFactory$createItemSlot$2 stackedWidgetComposeWidgetFactory$createItemSlot$14 = new StackedWidgetComposeWidgetFactory$createItemSlot$2(1, dVar, d.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
                    StackedWidgetComposeWidgetFactory$createItemSlot$3 stackedWidgetComposeWidgetFactory$createItemSlot$15 = new StackedWidgetComposeWidgetFactory$createItemSlot$3(0, dVar, d.class, "onImpression", "onImpression()V", 0);
                    StackedWidgetComposeWidgetFactory$createItemSlot$4 stackedWidgetComposeWidgetFactory$createItemSlot$16 = new StackedWidgetComposeWidgetFactory$createItemSlot$4(0, dVar, d.class, "dispose", "dispose()V", 0);
                    if (eVar2.a().p()) {
                        vVar = new v(0.01f, null, 5);
                    } else {
                        vVar = new v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
                    }
                    return new h0(e0Var, stackedWidgetComposeWidgetFactory$createItemSlot$14, stackedWidgetComposeWidgetFactory$createItemSlot$15, vVar, null, null, false, null, null, null, null, null, stackedWidgetComposeWidgetFactory$createItemSlot$16, null, null, null, 61424);
                    dVar.a();
                    return null;
                }
            } else {
                if (eVar2.a().p()) {
                    z = false;
                    break;
                }
                listK = eVar2.a().k();
                if (!(listK instanceof Collection)) {
                    it = listK.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (((g) it.next()).c().getItemsCount() == 0) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    it = listK.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (((g) it.next()).c().getItemsCount() == 0) {
                            z = true;
                            break;
                        }
                    }
                }
                if (!z) {
                    if (StringsKt.T(str)) {
                        str2 = str10;
                    } else {
                        str2 = str;
                    }
                    analyticsDataA = eVar2.a().a();
                    if (analyticsDataA == null) {
                        if (analyticsData == null) {
                            if (StringsKt.T(str)) {
                                str9 = str10;
                            } else {
                                str9 = str;
                            }
                            analyticsDataA = new AnalyticsData(str9, null, null, null, null, null, null, null, 254, null);
                        } else {
                            analyticsDataA = analyticsData;
                        }
                    }
                    map = hVar.f69881f;
                    function0 = hVar.f69882g;
                    map2 = hVar.f69885j;
                    i3 = hVar.f69877a;
                    businessLine = BusinessLine.Instamart;
                    if (businessLine2 == businessLine) {
                        a aVar17 = (a) aVar.get();
                        if (analyticsData != null) {
                            extraData3 = analyticsData.getExtraData();
                        } else {
                            extraData3 = null;
                        }
                        strI = eVar2.a().i();
                        contextMetadata = eVar2.getContextMetadata();
                        if (contextMetadata != null) {
                            metaData = contextMetadata.getMetaData();
                        } else {
                            metaData = null;
                        }
                        strF = eVar.f78386i.f(StoreType.PRIMARY);
                        aVar17.getClass();
                        strI.getClass();
                        linkedHashMap = new LinkedHashMap();
                        extraData4 = analyticsDataA.getExtraData();
                        if (extraData4 != null) {
                            linkedHashMap.putAll(extraData4);
                        }
                        if (extraData3 != null) {
                            linkedHashMap.putAll(extraData3);
                        }
                        extraData5 = analyticsDataA.getExtraData();
                        if (extraData5 != null) {
                            if (extraData3 != null) {
                                str3 = extraData3.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                            } else {
                                str3 = null;
                            }
                            if (str3 == null) {
                                str3 = "null";
                            }
                        } else {
                            if (extraData3 != null) {
                                str3 = extraData3.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                            } else {
                                str3 = null;
                            }
                            if (str3 == null) {
                                str3 = "null";
                            }
                        }
                        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str3);
                        extraData6 = analyticsDataA.getExtraData();
                        if (extraData6 != null) {
                            strI = str8;
                        }
                        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, strI);
                        if (!map2.isEmpty()) {
                            linkedHashMap.putAll(map2);
                        }
                        int i10 = i3 + 1;
                        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i10));
                        linkedHashMap.put("vposw", String.valueOf(i10));
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar18 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        ArrayList arrayList9 = (ArrayList) function0.invoke();
                        aVar18.getClass();
                        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList9));
                        if (map != null) {
                            linkedHashMap.putAll(map);
                        }
                        arrayList2 = (ArrayList) function0.invoke();
                        if (arrayList2 != null) {
                            listIterator = arrayList2.listIterator(arrayList2.size());
                            do {
                                if (listIterator.hasPrevious()) {
                                    objPrevious = null;
                                    break;
                                }
                                objPrevious = listIterator.previous();
                                map4 = (HashMap) objPrevious;
                                if (!map4.containsKey("l2NodeVal")) {
                                    break;
                                    break;
                                }
                            } while (!map4.containsKey("l2NodePos"));
                            map3 = (HashMap) objPrevious;
                            if (map3 != null) {
                                str6 = (String) map3.get("l2NodeVal");
                                if (str6 != null) {
                                }
                                str7 = (String) map3.get("l2NodePos");
                                if (str7 != null) {
                                }
                            }
                        }
                        if (metaData != null) {
                            while (r1.hasNext()) {
                                String key4 = entry.getKey();
                                value = entry.getValue();
                                if (value.length() == 0) {
                                    value = "null";
                                }
                                linkedHashMap.put(key4, value);
                            }
                        }
                        str4 = (String) linkedHashMap.get("storeId");
                        if (str4 != null) {
                            str4 = null;
                        } else {
                            str4 = null;
                        }
                        if (strF == null) {
                            if (StringsKt.T(strF)) {
                                str5 = strF;
                            } else {
                                str5 = null;
                            }
                            if (str5 == null) {
                                str4 = str5;
                            } else if (str4 == null) {
                                str4 = "-";
                            }
                        } else if (str4 == null) {
                            str4 = "-";
                        }
                        linkedHashMap.put("storeId", str4);
                        linkedHashMap.put("bl", "IM");
                        linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
                        if (linkedHashMap.containsKey(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) {
                            String str17 = (String) linkedHashMap.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                            linkedHashMap.put("requestId", str17 != null ? str17 : "-");
                            linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                        }
                        linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION);
                        analyticsDataCopyWithExtraParams = analyticsDataA.copyWithExtraParams(linkedHashMap);
                        eVar3 = eVar2;
                    } else {
                        position = analyticsDataA.getPosition();
                        if (position == null) {
                            position = Integer.valueOf(hVar.b);
                        } else {
                            if (position.intValue() <= 0) {
                                position = null;
                            }
                            if (position == null) {
                                position = Integer.valueOf(hVar.b);
                            }
                        }
                        analyticsDataA.setPosition(position);
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar19 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String strI5 = eVar2.a().i();
                        aVar19.getClass();
                        eVar3 = eVar2;
                        mapB = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.b(eVar3, strI5);
                        if (analyticsData != null) {
                            mapB.putAll(extraData2);
                        }
                        extraData = analyticsDataA.getExtraData();
                        if (extraData != null) {
                            mapB.putAll(extraData);
                        }
                        if (map != null) {
                            if (businessLine2 == businessLine) {
                                mapB.putAll(map);
                            } else {
                                while (r1.hasNext()) {
                                    mapB.putIfAbsent((String) entry2.getKey(), (String) entry2.getValue());
                                }
                            }
                        }
                        int i11 = i3 + 1;
                        mapB.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i11));
                        mapB.put("vposw", String.valueOf(i11));
                        x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, (ArrayList) function0.invoke(), mapB, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
                        analyticsDataCopyWithExtraParams = analyticsDataA.copyWithExtraParams(mapB);
                    }
                    in.swiggy.android.analytics.interfaces.a aVar110 = eVar.b;
                    String str18 = str2;
                    b2 b2Var4 = eVar.f78382e;
                    iFeatureFlags = eVar.f78383f;
                    iFeatureFlags.getClass();
                    if (j.O(iFeatureFlags.getValue("android_stacked_widget_parallax_enabled_v2"), j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    dVar = new d(eVar3, analyticsDataCopyWithExtraParams, str18, aVar110, set2, hVar, b2Var4, z2, eVar.f78384g, eVar.f78385h, eVar.f78386i, eVar.f78387j, bVar2, in.swiggy.android.commons.utils.f.b());
                    e0Var = dVar.F;
                    Object value5 = e0Var.f87960a.getValue();
                    value5.getClass();
                    eVar4 = ((q) value5).f78500h;
                    List listK7 = eVar2.a().k();
                    arrayList = new ArrayList(b0.q(listK7, 10));
                    it2 = listK7.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((g) it2.next()).g());
                    }
                    Set setI3 = CollectionsKt.I0(arrayList);
                    if (eVar4.containsKey(in.swiggy.android.widget.list.unserviceable.restaurant.di.b.z(eVar2))) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    boolean zE4 = Intrinsics.e(eVar4.keySet(), setI3);
                    if (eVar2.a().p()) {
                        dVar.init();
                        StackedWidgetComposeWidgetFactory$createItemSlot$2 stackedWidgetComposeWidgetFactory$createItemSlot$17 = new StackedWidgetComposeWidgetFactory$createItemSlot$2(1, dVar, d.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
                        StackedWidgetComposeWidgetFactory$createItemSlot$3 stackedWidgetComposeWidgetFactory$createItemSlot$18 = new StackedWidgetComposeWidgetFactory$createItemSlot$3(0, dVar, d.class, "onImpression", "onImpression()V", 0);
                        StackedWidgetComposeWidgetFactory$createItemSlot$4 stackedWidgetComposeWidgetFactory$createItemSlot$19 = new StackedWidgetComposeWidgetFactory$createItemSlot$4(0, dVar, d.class, "dispose", "dispose()V", 0);
                        if (eVar2.a().p()) {
                            vVar = new v(0.01f, null, 5);
                        } else {
                            vVar = new v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
                        }
                        return new h0(e0Var, stackedWidgetComposeWidgetFactory$createItemSlot$17, stackedWidgetComposeWidgetFactory$createItemSlot$18, vVar, null, null, false, null, null, null, null, null, stackedWidgetComposeWidgetFactory$createItemSlot$19, null, null, null, 61424);
                    }
                    dVar.init();
                    StackedWidgetComposeWidgetFactory$createItemSlot$2 stackedWidgetComposeWidgetFactory$createItemSlot$110 = new StackedWidgetComposeWidgetFactory$createItemSlot$2(1, dVar, d.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
                    StackedWidgetComposeWidgetFactory$createItemSlot$3 stackedWidgetComposeWidgetFactory$createItemSlot$111 = new StackedWidgetComposeWidgetFactory$createItemSlot$3(0, dVar, d.class, "onImpression", "onImpression()V", 0);
                    StackedWidgetComposeWidgetFactory$createItemSlot$4 stackedWidgetComposeWidgetFactory$createItemSlot$112 = new StackedWidgetComposeWidgetFactory$createItemSlot$4(0, dVar, d.class, "dispose", "dispose()V", 0);
                    if (eVar2.a().p()) {
                        vVar = new v(0.01f, null, 5);
                    } else {
                        vVar = new v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
                    }
                    return new h0(e0Var, stackedWidgetComposeWidgetFactory$createItemSlot$110, stackedWidgetComposeWidgetFactory$createItemSlot$111, vVar, null, null, false, null, null, null, null, null, stackedWidgetComposeWidgetFactory$createItemSlot$112, null, null, null, 61424);
                    dVar.a();
                    return null;
                }
            }
        }
        return null;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return kotlin.collections.x0.b(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.home.model.stackedwidget.e.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.stackedwidget.e ? (in.swiggy.android.tejas.feature.home.model.stackedwidget.e) listingCardEntity : null;
        if (eVar == null) {
            return null;
        }
        in.swiggy.android.listingkit.interfaces.e eVar2 = this.f78379a;
        in.swiggy.android.mxn.analytics.c cVar = eVar2 instanceof in.swiggy.android.mxn.analytics.c ? (in.swiggy.android.mxn.analytics.c) eVar2 : null;
        if (cVar != null) {
            cVar.b = (ArrayList) hVar.f69882g.invoke();
        }
        return e(this, eVar, hVar, (AnalyticsData) eVar2.a(hVar.f69877a, eVar), null, null, 24);
    }
}
