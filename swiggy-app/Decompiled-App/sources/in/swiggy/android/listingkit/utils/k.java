package in.swiggy.android.listingkit.utils;

import android.graphics.Color;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.TabType;
import in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.f0;
import kotlin.collections.z;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f55485a;

    public k(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f55485a = bVar;
    }

    public static String a(AnalyticsData analyticsData) {
        return c(analyticsData, "collectionId", "collection_id");
    }

    public static j b(String str, String str2) {
        return new j(str, str2, null, null);
    }

    public static String c(AnalyticsData analyticsData, String... strArr) {
        String strK;
        Map<String, String> extraData;
        int length = strArr.length;
        int i2 = 0;
        while (true) {
            strK = null;
            if (i2 >= length) {
                break;
            }
            String str = strArr[i2];
            if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
                strK = extraData.get(str);
            }
            strK = k(strK);
            if (strK != null) {
                break;
            }
            i2++;
        }
        return strK;
    }

    public static String d(String... strArr) {
        for (String str : strArr) {
            String strK = k(str);
            if (strK != null) {
                return strK;
            }
        }
        return null;
    }

    public static boolean h(String str) {
        Object failure;
        String strK = k(str);
        if (strK == null) {
            return false;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = Integer.valueOf(Color.parseColor(strK));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return failure instanceof Result.Failure;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00cf  */
    public static void j(k kVar, BusinessLine businessLine, j jVar, List list, List list2, ArrayList arrayList, List list3, List list4, int i2) {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        String strK;
        String strK2;
        String strK3;
        Object next5;
        Object next6;
        boolean z;
        Object failure;
        boolean z2;
        if ((i2 & 4) != 0) {
            list = EmptyList.f87280a;
        }
        if ((i2 & 8) != 0) {
            list2 = EmptyList.f87280a;
        }
        Iterable iterable = arrayList;
        if ((i2 & 16) != 0) {
            iterable = EmptyList.f87280a;
        }
        if ((i2 & 32) != 0) {
            list3 = EmptyList.f87280a;
        }
        if ((i2 & 64) != 0) {
            list4 = EmptyList.f87280a;
        }
        kVar.getClass();
        if (businessLine == BusinessLine.Instamart) {
            String str = jVar.b;
            String str2 = jVar.f55482a;
            if ((str2 == null || StringsKt.T(str2) || str2.equals("null")) && (str == null || StringsKt.T(str) || str.equals("null"))) {
                return;
            }
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String strK4 = k((String) next);
                if (strK4 == null) {
                    z2 = false;
                } else {
                    try {
                        kotlin.k kVar2 = Result.b;
                        if (!x.x(strK4, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)) {
                            strK4 = ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(strK4);
                        }
                        failure = Integer.valueOf(Color.parseColor(strK4));
                    } catch (Throwable th) {
                        kotlin.k kVar3 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    z2 = failure instanceof Result.Failure;
                }
            } while (!z2);
            String str3 = (String) next;
            if (str3 == null) {
                Iterator it2 = list2.iterator();
                do {
                    if (!it2.hasNext()) {
                        next5 = null;
                        break;
                    }
                    next5 = it2.next();
                } while (!h((String) next5));
                str3 = (String) next5;
                if (str3 == null) {
                    Iterator it3 = list3.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next6 = null;
                            break;
                        }
                        next6 = it3.next();
                        String strK5 = k((String) next6);
                        if (strK5 == null) {
                            z = false;
                        } else {
                            Pattern patternCompile = Pattern.compile("^#(?:[0-9a-fA-F]{2}){0,1}(?:[0-9a-fA-F]{3}){1,2}$");
                            if ((patternCompile.matcher(strK5).matches() || patternCompile.matcher(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(strK5)).matches()) && h(strK5)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                    } while (!z);
                    str3 = (String) next6;
                }
            }
            Iterator it4 = iterable.iterator();
            do {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                } else {
                    next2 = it4.next();
                    strK3 = k((String) next2);
                }
            } while (!(strK3 == null ? false : !in.swiggy.android.dlsutils.e.i(strK3)));
            String str4 = (String) next2;
            if (str4 == null) {
                Iterator it5 = list3.iterator();
                do {
                    if (!it5.hasNext()) {
                        next3 = null;
                        break;
                    } else {
                        next3 = it5.next();
                        strK2 = k((String) next3);
                    }
                } while (!((strK2 == null || in.swiggy.android.dlsutils.e.h(strK2) || in.swiggy.android.dlsutils.e.i(strK2)) ? false : true));
                str4 = (String) next3;
                if (str4 == null) {
                    Iterator it6 = list4.iterator();
                    do {
                        if (!it6.hasNext()) {
                            next4 = null;
                            break;
                        } else {
                            next4 = it6.next();
                            strK = k((String) next4);
                        }
                    } while (!((strK == null || in.swiggy.android.dlsutils.e.h(strK) || in.swiggy.android.dlsutils.e.i(strK)) ? false : true));
                    str4 = (String) next4;
                }
            }
            if (str3 != null) {
                kVar.i("instamart_widget_hex_color_invalid", j.a(jVar, str3, null, 11));
            }
            if (str4 != null) {
                kVar.i("instamart_widget_dls_color_invalid", j.a(jVar, null, str4, 7));
            }
        }
    }

    public static String k(String str) {
        if (str == null || StringsKt.T(str) || str.equals("null")) {
            return null;
        }
        return str;
    }

    public final void e(ClusterCardContainerEntity clusterCardContainerEntity, ArrayList arrayList, BusinessLine businessLine) {
        CtaMetaInfo meta;
        CtaMetaInfo meta2;
        j jVarB = b(clusterCardContainerEntity.getWidgetId(), a(clusterCardContainerEntity.getData().a()));
        String str = jVarB.b;
        String str2 = jVarB.f55482a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.im.clustercard.data.g gVarA = ((in.swiggy.android.tejas.im.clustercard.data.h) it.next()).a();
            String ctaTextColor = null;
            ctaTextColor = null;
            if (gVarA instanceof in.swiggy.android.tejas.im.clustercard.data.c) {
                ListingCardEntity listingCardEntityA = ((in.swiggy.android.tejas.im.clustercard.data.c) gVarA).a();
                ItemsCollectionCardEntity itemsCollectionCardEntity = listingCardEntityA instanceof ItemsCollectionCardEntity ? (ItemsCollectionCardEntity) listingCardEntityA : null;
                if (itemsCollectionCardEntity != null) {
                    in.swiggy.android.tejas.im.itemscard.data.a data = itemsCollectionCardEntity.getData();
                    j jVarB2 = b(d(c(data.a(), "widgetId", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID), str2), d(a(data.a()), str));
                    List listJ = a0.j(data.b(), data.c());
                    CTA ctaE = data.e();
                    List<String> backgroundGradientColors = (ctaE == null || (meta2 = ctaE.getMeta()) == null) ? null : meta2.getBackgroundGradientColors();
                    if (backgroundGradientColors == null) {
                        backgroundGradientColors = EmptyList.f87280a;
                    }
                    ArrayList arrayListJ0 = CollectionsKt.j0(backgroundGradientColors, listJ);
                    List<in.swiggy.android.tejas.im.itemscard.data.b> listI = data.i();
                    ArrayList arrayList2 = new ArrayList();
                    for (in.swiggy.android.tejas.im.itemscard.data.b bVar : listI) {
                        f0.u(a0.j(bVar.e().b(), bVar.e().g(), bVar.e().c(), bVar.e().h(), bVar.e().e(), bVar.e().j()), arrayList2);
                    }
                    ArrayList arrayListJ1 = CollectionsKt.j0(arrayList2, arrayListJ0);
                    CTA ctaE2 = data.e();
                    if (ctaE2 != null && (meta = ctaE2.getMeta()) != null) {
                        ctaTextColor = meta.getCtaTextColor();
                    }
                    j(this, businessLine, jVarB2, null, arrayListJ1, null, z.c(ctaTextColor), null, 84);
                }
            } else if (gVarA instanceof in.swiggy.android.tejas.im.clustercard.data.d) {
                ListingCardEntity listingCardEntityA2 = ((in.swiggy.android.tejas.im.clustercard.data.d) gVarA).a();
                in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar = listingCardEntityA2 instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d ? (in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) listingCardEntityA2 : null;
                if (dVar != null) {
                    g(dVar, businessLine, str2, str);
                }
            }
        }
    }

    public final void f(in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar, BusinessLine businessLine) {
        List list;
        List arrayList;
        ThemeInfo defaultMode;
        eVar.getClass();
        businessLine.getClass();
        if (businessLine != BusinessLine.Instamart) {
            return;
        }
        try {
            kotlin.k kVar = Result.b;
            in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVarA = eVar.a();
            TabType tabTypeE = fVarA.m().e();
            boolean z = fVarA.j() || tabTypeE == TabType.TAB_TYPE_IMAGE_WITH_TEXT_BELOW || tabTypeE == TabType.TAB_TYPE_IMAGE_WITH_TEXT_BELOW_CENTERED;
            if (z || tabTypeE == TabType.TAB_TYPE_IMAGE_WITH_PROGRESS_BAR) {
                List<TabEntity> listL = fVarA.l();
                ArrayList arrayList2 = new ArrayList();
                for (TabEntity tabEntity : listL) {
                    f0.u(a0.j(tabEntity.getData().getSelectedBgColor(), tabEntity.getData().getUnselectedBgColor(), tabEntity.getData().getSelectedBorderColor()), arrayList2);
                }
                list = arrayList2;
            } else {
                list = EmptyList.f87280a;
            }
            List<TabEntity> listL2 = fVarA.l();
            ArrayList arrayList3 = new ArrayList();
            for (TabEntity tabEntity2 : listL2) {
                ListBuilder listBuilderB = z.b();
                listBuilderB.add(tabEntity2.getData().getSelectedTextColor());
                listBuilderB.add(tabEntity2.getData().getUnselectedTextColor());
                if (!z && tabTypeE == TabType.TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT) {
                    listBuilderB.add(tabEntity2.getData().getSelectedBgColor());
                    listBuilderB.add(tabEntity2.getData().getUnselectedBgColor());
                }
                f0.u(z.a(listBuilderB), arrayList3);
            }
            String strC = fVarA.m().c();
            in.swiggy.android.tejas.feature.home.model.stackedwidget.b bVarA = fVarA.m().a();
            String backgroundColor = null;
            String strA = bVarA != null ? bVarA.a() : null;
            in.swiggy.android.tejas.feature.home.model.stackedwidget.b bVarA2 = fVarA.m().a();
            ArrayList arrayListJ0 = CollectionsKt.j0(kotlin.collections.x.v(new String[]{strC, strA, bVarA2 != null ? bVarA2.e() : null}), arrayList3);
            if (z || tabTypeE != TabType.TAB_TYPE_TEXT_ADJACENT_SQUARE) {
                arrayList = EmptyList.f87280a;
            } else {
                List<TabEntity> listL3 = fVarA.l();
                arrayList = new ArrayList();
                for (TabEntity tabEntity3 : listL3) {
                    f0.u(a0.j(tabEntity3.getData().getSelectedBgColor(), tabEntity3.getData().getUnselectedBgColor()), arrayList);
                }
            }
            List list2 = arrayList;
            j jVarB = b(d(fVarA.i(), c(fVarA.a(), "widgetId", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID)), a(fVarA.a()));
            WidgetTheme widgetThemeO = fVarA.o();
            if (widgetThemeO != null && (defaultMode = widgetThemeO.getDefaultMode()) != null) {
                backgroundColor = defaultMode.getBackgroundColor();
            }
            List listC = z.c(backgroundColor);
            List listL4 = fVarA.l();
            ArrayList arrayList4 = new ArrayList(b0.q(listL4, 10));
            Iterator it = listL4.iterator();
            while (it.hasNext()) {
                arrayList4.add(((TabEntity) it.next()).getData().getParentBackgroundColor());
            }
            j(this, businessLine, jVarB, CollectionsKt.j0(arrayList4, listC), list, arrayListJ0, null, list2, 32);
            kotlin.k kVar2 = Result.b;
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            new Result.Failure(th);
        }
    }

    public final void g(in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar, BusinessLine businessLine, String str, String str2) {
        ThemeInfo defaultMode;
        businessLine.getClass();
        if (businessLine != BusinessLine.Instamart) {
            return;
        }
        try {
            kotlin.k kVar = Result.b;
            in.swiggy.android.tejas.feature.home.model.staggeredgrid.f fVarA = dVar.a();
            j jVarB = b(d(fVarA.d(), c(fVarA.a(), "widgetId", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID), str), d(a(fVarA.a()), str2));
            WidgetTheme widgetTheme = fVarA.f().getWidgetTheme();
            List listC = z.c((widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null) ? null : defaultMode.getBackgroundColor());
            List listE = fVarA.e();
            ArrayList arrayList = new ArrayList(b0.q(listE, 10));
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                in.swiggy.android.tejas.feature.home.model.staggeredgrid.b bVarG = ((in.swiggy.android.tejas.feature.home.model.staggeredgrid.e) it.next()).g();
                arrayList.add(bVarG != null ? bVarG.a() : null);
            }
            ArrayList arrayListJ0 = CollectionsKt.j0(arrayList, listC);
            List listE2 = fVarA.e();
            ArrayList arrayList2 = new ArrayList(b0.q(listE2, 10));
            Iterator it2 = listE2.iterator();
            while (it2.hasNext()) {
                in.swiggy.android.tejas.feature.home.model.staggeredgrid.a aVarA = ((in.swiggy.android.tejas.feature.home.model.staggeredgrid.e) it2.next()).a();
                arrayList2.add(aVarA != null ? aVarA.a() : null);
            }
            j(this, businessLine, jVarB, arrayListJ0, null, arrayList2, null, null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            kotlin.k kVar2 = Result.b;
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            new Result.Failure(th);
        }
    }

    public final void i(String str, j jVar) {
        try {
            kotlin.k kVar = Result.b;
            MapBuilder mapBuilder = new MapBuilder();
            String strK = k(jVar.f55482a);
            if (strK != null) {
                mapBuilder.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, strK);
            }
            String strK2 = k(jVar.b);
            if (strK2 != null) {
                mapBuilder.put("collection_id", strK2);
            }
            String strK3 = k(jVar.f55483c);
            if (strK3 != null) {
                mapBuilder.put("color_hex", strK3);
            }
            String strK4 = k(jVar.f55484d);
            if (strK4 != null) {
                mapBuilder.put("color_dls", strK4);
            }
            this.f55485a.h(str, mapBuilder.b());
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }
}
