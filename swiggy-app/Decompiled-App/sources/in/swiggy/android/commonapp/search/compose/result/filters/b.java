package in.swiggy.android.commonapp.search.compose.result.filters;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import androidx.work.impl.model.p;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.gson.JsonObject;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.o;
import in.swiggy.android.accounts.components.ui.header.s;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.search.result.filters.SearchResultFacetType;
import in.swiggy.android.compose.search.result.filters.h0;
import in.swiggy.android.compose.search.result.filters.i0;
import in.swiggy.android.compose.search.result.filters.u;
import in.swiggy.android.dls.filterchip.FilterUiSize;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionType;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetViewType;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import in.swiggy.android.tejas.feature.listing.facets.model.n;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetChipType;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetSelectionType;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Set f31510i = x.U(new String[]{"none", "relevance", "default"});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31511a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f31512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f31513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.exoplayer2.text.cea.i f31514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f31515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.camera.core.imagecapture.k f31516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f31517h;

    public b(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, SharedPreferences sharedPreferences, in.swiggy.android.commonsui.utils.dls.j jVar, Context context, com.google.android.exoplayer2.text.cea.i iVar, e eVar) {
        in.swiggy.android.commons.utils.e eVar2 = in.swiggy.android.commons.utils.e.f31961a;
        aVar.getClass();
        kVar.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        jVar.getClass();
        context.getClass();
        this.f31511a = aVar;
        this.b = kVar;
        this.f31512c = sharedPreferences;
        this.f31513d = jVar;
        this.f31514e = iVar;
        this.f31515f = eVar;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.f31516g = new androidx.camera.core.imagecapture.k(kVar, cVar, aVar, sharedPreferences, new in.swiggy.android.commonsui.utils.dls.i(sharedPreferences, applicationContext, cVar));
        Resources resources = context.getResources();
        this.f31517h = resources.getDimension(in.swiggy.android.dls.h.filter_chip_new_height) / resources.getDisplayMetrics().density;
    }

    public static in.swiggy.android.tejas.feature.listing.facets.model.b a(in.swiggy.android.tejas.feature.listing.facets.model.b bVar) {
        AnalyticsData analyticsDataCopy$default;
        ArrayList arrayList;
        AnalyticsData analyticsDataCopy$default2;
        Map mapO;
        Map<String, String> extraData;
        Map<String, String> extraData2;
        AnalyticsData analyticsDataCopy$default3;
        Map<String, String> extraData3;
        AnalyticsData analyticsDataCopy$default4;
        Map<String, String> extraData4;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA = bVar.a();
        List listD = bVar.a().d();
        ArrayList arrayList2 = new ArrayList(b0.q(listD, 10));
        Iterator it = listD.iterator();
        while (true) {
            analyticsDataCopy$default = null;
            mapO = null;
            mapO = null;
            if (!it.hasNext()) {
                break;
            }
            in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) it.next();
            List<in.swiggy.android.tejas.feature.listing.facets.model.d> listE = eVar.e();
            ArrayList arrayList3 = new ArrayList(b0.q(listE, 10));
            for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar : listE) {
                Facet facetB = Facet.b(dVar.a(), false, 2047);
                AnalyticsData analyticsData = dVar.getAnalyticsData();
                if (analyticsData != null) {
                    AnalyticsData analyticsData2 = dVar.getAnalyticsData();
                    analyticsDataCopy$default4 = AnalyticsData.copy$default(analyticsData, null, null, null, null, null, null, null, (analyticsData2 == null || (extraData4 = analyticsData2.getExtraData()) == null) ? null : p0.o(extraData4), 127, null);
                } else {
                    analyticsDataCopy$default4 = null;
                }
                in.swiggy.android.tejas.feature.listing.facets.model.d dVar2 = new in.swiggy.android.tejas.feature.listing.facets.model.d(facetB, analyticsDataCopy$default4, dVar.getWidgetId());
                dVar2.setContextMetadata(b(dVar.getContextMetadata()));
                arrayList3.add(dVar2);
            }
            arrayList2.add(in.swiggy.android.tejas.feature.listing.facets.model.e.a(eVar, arrayList3, null, 4194301));
        }
        List listL = bVar.a().l();
        if (listL != null) {
            List<n> list = listL;
            arrayList = new ArrayList(b0.q(list, 10));
            for (n nVar : list) {
                AnalyticsData analyticsDataB = nVar.b();
                if (analyticsDataB != null) {
                    AnalyticsData analyticsDataB2 = nVar.b();
                    analyticsDataCopy$default3 = AnalyticsData.copy$default(analyticsDataB, null, null, null, null, null, null, null, (analyticsDataB2 == null || (extraData3 = analyticsDataB2.getExtraData()) == null) ? null : p0.o(extraData3), 127, null);
                } else {
                    analyticsDataCopy$default3 = null;
                }
                arrayList.add(n.a(nVar, analyticsDataCopy$default3));
            }
        } else {
            arrayList = null;
        }
        AnalyticsData analyticsDataK = bVar.a().k();
        if (analyticsDataK != null) {
            AnalyticsData analyticsDataK2 = bVar.a().k();
            analyticsDataCopy$default2 = AnalyticsData.copy$default(analyticsDataK, null, null, null, null, null, null, null, (analyticsDataK2 == null || (extraData2 = analyticsDataK2.getExtraData()) == null) ? null : p0.o(extraData2), 127, null);
        } else {
            analyticsDataCopy$default2 = null;
        }
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = new in.swiggy.android.tejas.feature.listing.facets.model.b(in.swiggy.android.tejas.feature.listing.facets.model.a.a(aVarA, arrayList2, arrayList, analyticsDataCopy$default2, 262136), bVar.getWidgetId());
        AnalyticsData analyticsData3 = bVar.getAnalyticsData();
        if (analyticsData3 != null) {
            AnalyticsData analyticsData4 = bVar.getAnalyticsData();
            if (analyticsData4 != null && (extraData = analyticsData4.getExtraData()) != null) {
                mapO = p0.o(extraData);
            }
            analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData3, null, null, null, null, null, null, null, mapO, 127, null);
        }
        bVar2.setAnalyticsData(analyticsDataCopy$default);
        bVar2.setContextMetadata(b(bVar.getContextMetadata()));
        return bVar2;
    }

    public static RequestContextMetadata b(RequestContextMetadata requestContextMetadata) {
        if (requestContextMetadata != null) {
            return new RequestContextMetadata(requestContextMetadata.getRequestId(), requestContextMetadata.getRequestSource(), p0.s(requestContextMetadata.getMetaData()), new HighPriorityMetaData(p0.s(requestContextMetadata.getHighPriorityMetaData().getContext()), p0.s(requestContextMetadata.getHighPriorityMetaData().getExtraParams())));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:115:0x0229  */
    /* JADX WARN: Code duplicated, block: B:116:0x0244  */
    /* JADX WARN: Code duplicated, block: B:120:0x0264  */
    /* JADX WARN: Code duplicated, block: B:122:0x0272  */
    /* JADX WARN: Code duplicated, block: B:123:0x0275  */
    /* JADX WARN: Code duplicated, block: B:127:0x028e A[LOOP:5: B:125:0x0288->B:127:0x028e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:129:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:130:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:134:0x0320  */
    /* JADX WARN: Code duplicated, block: B:136:0x0327  */
    /* JADX WARN: Code duplicated, block: B:140:0x0352  */
    /* JADX WARN: Code duplicated, block: B:142:0x035c  */
    /* JADX WARN: Code duplicated, block: B:144:0x036c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x036e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x0370  */
    /* JADX WARN: Code duplicated, block: B:148:0x0379  */
    /* JADX WARN: Code duplicated, block: B:149:0x038d  */
    /* JADX WARN: Code duplicated, block: B:152:0x039f  */
    /* JADX WARN: Code duplicated, block: B:153:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:156:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:158:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:163:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:165:0x0416  */
    /* JADX WARN: Code duplicated, block: B:169:0x042a  */
    /* JADX WARN: Code duplicated, block: B:171:0x0430  */
    /* JADX WARN: Code duplicated, block: B:172:0x0437  */
    /* JADX WARN: Code duplicated, block: B:174:0x0450  */
    /* JADX WARN: Code duplicated, block: B:177:0x0457 A[EDGE_INSN: B:177:0x0457->B:184:0x0476 BREAK  A[LOOP:9: B:179:0x045e->B:588:?]] */
    /* JADX WARN: Code duplicated, block: B:178:0x045a  */
    /* JADX WARN: Code duplicated, block: B:181:0x0464  */
    /* JADX WARN: Code duplicated, block: B:206:0x04ff A[LOOP:8: B:204:0x04f9->B:206:0x04ff, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:209:0x0583  */
    /* JADX WARN: Code duplicated, block: B:212:0x05da  */
    /* JADX WARN: Code duplicated, block: B:213:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:214:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:218:0x060e  */
    /* JADX WARN: Code duplicated, block: B:221:0x0622  */
    /* JADX WARN: Code duplicated, block: B:229:0x0655 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:230:0x0657  */
    /* JADX WARN: Code duplicated, block: B:246:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:252:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:255:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:262:0x0701  */
    /* JADX WARN: Code duplicated, block: B:265:0x0731  */
    /* JADX WARN: Code duplicated, block: B:266:0x0735 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:275:0x0776  */
    /* JADX WARN: Code duplicated, block: B:276:0x077d  */
    /* JADX WARN: Code duplicated, block: B:279:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:281:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:284:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:285:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:288:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:297:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:300:0x07f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:302:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:305:0x080a  */
    /* JADX WARN: Code duplicated, block: B:308:0x0813  */
    /* JADX WARN: Code duplicated, block: B:311:0x081b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:319:0x082d  */
    /* JADX WARN: Code duplicated, block: B:321:0x083b  */
    /* JADX WARN: Code duplicated, block: B:323:0x083f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:334:0x0860  */
    /* JADX WARN: Code duplicated, block: B:337:0x087b  */
    /* JADX WARN: Code duplicated, block: B:360:0x08be  */
    /* JADX WARN: Code duplicated, block: B:370:0x0948  */
    /* JADX WARN: Code duplicated, block: B:381:0x097c  */
    /* JADX WARN: Code duplicated, block: B:384:0x0997  */
    /* JADX WARN: Code duplicated, block: B:390:0x09c1 A[LOOP:14: B:388:0x09bb->B:390:0x09c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:394:0x09da  */
    /* JADX WARN: Code duplicated, block: B:396:0x09de  */
    /* JADX WARN: Code duplicated, block: B:397:0x09e9  */
    /* JADX WARN: Code duplicated, block: B:402:0x0a05  */
    /* JADX WARN: Code duplicated, block: B:404:0x0a0a  */
    /* JADX WARN: Code duplicated, block: B:406:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:407:0x0a12  */
    /* JADX WARN: Code duplicated, block: B:412:0x0a1c  */
    /* JADX WARN: Code duplicated, block: B:415:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:418:0x0a57  */
    /* JADX WARN: Code duplicated, block: B:423:0x0a6f  */
    /* JADX WARN: Code duplicated, block: B:426:0x0a79  */
    /* JADX WARN: Code duplicated, block: B:428:0x0a87  */
    /* JADX WARN: Code duplicated, block: B:434:0x0a95  */
    /* JADX WARN: Code duplicated, block: B:441:0x0ac7  */
    /* JADX WARN: Code duplicated, block: B:443:0x0acd  */
    /* JADX WARN: Code duplicated, block: B:452:0x0aef  */
    /* JADX WARN: Code duplicated, block: B:457:0x0b0c  */
    /* JADX WARN: Code duplicated, block: B:461:0x0b1c  */
    /* JADX WARN: Code duplicated, block: B:463:0x0b28 A[LOOP:16: B:459:0x0b16->B:463:0x0b28, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:468:0x0b56 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:469:0x0b58  */
    /* JADX WARN: Code duplicated, block: B:470:0x0b5a  */
    /* JADX WARN: Code duplicated, block: B:472:0x0b5e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:473:0x0b60 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:474:0x0b62  */
    /* JADX WARN: Code duplicated, block: B:475:0x0b68  */
    /* JADX WARN: Code duplicated, block: B:477:0x0b73  */
    /* JADX WARN: Code duplicated, block: B:480:0x0b85  */
    /* JADX WARN: Code duplicated, block: B:482:0x0b8c  */
    /* JADX WARN: Code duplicated, block: B:485:0x0bb1  */
    /* JADX WARN: Code duplicated, block: B:487:0x0bb9  */
    /* JADX WARN: Code duplicated, block: B:489:0x0bc3  */
    /* JADX WARN: Code duplicated, block: B:492:0x0bd3  */
    /* JADX WARN: Code duplicated, block: B:500:0x0c03 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:501:0x0c05  */
    /* JADX WARN: Code duplicated, block: B:502:0x0c08  */
    /* JADX WARN: Code duplicated, block: B:504:0x0c0c  */
    /* JADX WARN: Code duplicated, block: B:507:0x0c12  */
    /* JADX WARN: Code duplicated, block: B:511:0x0c23 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:512:0x0c25  */
    /* JADX WARN: Code duplicated, block: B:513:0x0c33 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:514:0x0c35  */
    /* JADX WARN: Code duplicated, block: B:525:0x0c79  */
    /* JADX WARN: Code duplicated, block: B:528:0x0ca8  */
    /* JADX WARN: Code duplicated, block: B:529:0x0cac  */
    /* JADX WARN: Code duplicated, block: B:537:0x0cde  */
    /* JADX WARN: Code duplicated, block: B:538:0x0ce7  */
    /* JADX WARN: Code duplicated, block: B:541:0x0ced  */
    /* JADX WARN: Code duplicated, block: B:542:0x0cef  */
    /* JADX WARN: Code duplicated, block: B:544:0x0cf3  */
    /* JADX WARN: Code duplicated, block: B:545:0x0cfe  */
    /* JADX WARN: Code duplicated, block: B:547:0x0d06  */
    /* JADX WARN: Code duplicated, block: B:572:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:577:0x091b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:578:0x0915 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x0457 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:587:0x0474 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:588:? A[LOOP:9: B:179:0x045e->B:588:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x09ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x0976 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:606:0x09a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x0991 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x0afc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x0ae9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x0b2c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:620:0x0cce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:621:0x0cbc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x0a92 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x0a95 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0196  */
    public static i0 d(b bVar, in.swiggy.android.tejas.feature.listing.facets.model.b bVar2, AnalyticsData analyticsData, boolean z, boolean z2, boolean z3, boolean z4, in.swiggy.android.smart_filters.g gVar, boolean z5, int i2) {
        AnalyticsData analyticsDataCopy$default;
        Object next;
        Object next2;
        boolean z6;
        AnalyticsData analyticsDataK;
        AnalyticsData analyticsData2;
        LinkedHashMap linkedHashMap;
        boolean z7;
        boolean zO;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        boolean z8;
        LinkedHashMap linkedHashMap2;
        in.swiggy.android.tejas.feature.listing.facets.model.k kVarG;
        int iD;
        int i3;
        boolean zO2;
        Iterator it3;
        boolean z9;
        boolean z10;
        int i4;
        int i5;
        Iterator it4;
        boolean z11;
        String str;
        boolean z12;
        ArrayList arrayList2;
        ArrayList<in.swiggy.android.tejas.feature.listing.facets.model.e> arrayList3;
        ArrayList arrayList4;
        FilterUiSize filterUiSize;
        float f2;
        float f3;
        boolean z13;
        AnalyticsData analyticsData3;
        AnalyticsData analyticsData4;
        RequestContextMetadata contextMetadata;
        Map<String, String> map;
        HighPriorityMetaData highPriorityMetaData;
        Map<String, String> extraParams;
        ArrayList<in.swiggy.android.widget.discovery.facets.compose.kit.b> arrayList5;
        int iA;
        LinkedHashMap linkedHashMap3;
        Map mapO;
        in.swiggy.android.tejas.feature.listing.facets.model.k kVarG2;
        Map map2;
        androidx.camera.core.imagecapture.k kVar;
        in.swiggy.android.tejas.feature.listing.facets.model.k kVar2;
        in.swiggy.android.smart_filters.g gVar2;
        com.google.android.exoplayer2.text.cea.i iVar;
        in.swiggy.android.tejas.feature.listing.facets.model.k kVarG3;
        int iD2;
        ArrayList arrayList6;
        ArrayList arrayList7;
        int i6;
        int i7;
        List listJ0;
        int i8;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar;
        Iterator it5;
        in.swiggy.android.tejas.feature.listing.facets.model.d dVar;
        Facet facetA;
        boolean z14;
        String str2;
        AnalyticsData analyticsData5;
        String str3;
        AnalyticsData analyticsDataCopyWithModifiedValue;
        String string;
        ArrayList arrayList8;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar2;
        ArrayList arrayList9;
        in.swiggy.android.compose.search.result.filters.b bVarV;
        in.swiggy.android.accounts.components.ui.header.c cVar;
        e eVar3;
        e eVar4;
        io.ktor.client.plugins.api.c cVar2;
        in.swiggy.android.smart_filters.g gVar3;
        String str4;
        String str5;
        List listD;
        Iterator it6;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar5;
        ArrayList arrayList10;
        ArrayList arrayList11;
        Iterator it7;
        Pair pair;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar6;
        Object next3;
        int i9;
        int i10;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar7;
        boolean z15;
        boolean z16;
        int i11;
        Iterator it8;
        in.swiggy.android.tejas.feature.listing.facets.model.d dVar2;
        Facet facetA2;
        boolean z17;
        boolean z18;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar8;
        String string2;
        AnalyticsData analyticsDataCopyWithModifiedValue2;
        RequestContextMetadata contextMetadata2;
        HighPriorityMetaData highPriorityMetaData2;
        LinkedHashMap linkedHashMap4;
        LinkedHashMap linkedHashMap5;
        LinkedHashMap linkedHashMap6;
        DiscoveryFacetSelectionType discoveryFacetSelectionType;
        boolean z19;
        String strI;
        boolean z20;
        String strL;
        String str6;
        boolean z21;
        TextColor textColorG;
        TextColor textColorG2;
        in.swiggy.android.dls.compose.filterchip.model.f fVarC;
        String strI2;
        String strP;
        String strI3;
        String strP2;
        String strL2;
        String strL3;
        AnalyticsData analyticsDataCopyWithModifiedValue3;
        androidx.camera.core.imagecapture.k kVar3;
        in.swiggy.android.mvvm.services.k kVar4;
        ArrayList<in.swiggy.android.tejas.feature.listing.facets.model.d> arrayList12;
        Iterator it9;
        AnalyticsData analyticsDataCopy$default2;
        Iterator it10;
        boolean z22;
        String strP3;
        String strF;
        ArrayList arrayList13;
        String strU;
        u uVar;
        String strI4;
        Map<String, String> extraData;
        Map mapO2;
        in.swiggy.android.tejas.feature.listing.facets.model.d dVar3;
        AnalyticsData analyticsData6;
        AnalyticsData analyticsDataCopy$default3;
        AnalyticsData analyticsData7;
        Map mapO3;
        Map<String, String> extraData2;
        String string3;
        boolean z23;
        ArrayList arrayList14;
        String strM;
        n nVar;
        String strD;
        in.swiggy.android.dls.compose.filterchip.model.f fVarC2;
        AnalyticsData analyticsDataCopyWithModifiedValue4;
        Object next4;
        Object next5;
        String string4;
        String strI5;
        boolean z24 = (i2 & 2) == 0;
        AnalyticsData analyticsData8 = (i2 & 4) != 0 ? null : analyticsData;
        boolean z25 = (i2 & 8) != 0 ? false : z;
        boolean z26 = (i2 & 32) != 0 ? false : z3;
        boolean z27 = (i2 & 64) != 0 ? false : z4;
        in.swiggy.android.smart_filters.g gVar4 = (i2 & 128) != 0 ? null : gVar;
        boolean z28 = (i2 & 256) != 0;
        boolean z29 = (i2 & 512) != 0 ? false : z5;
        SharedPreferences sharedPreferences = bVar.f31512c;
        in.swiggy.android.mvvm.services.k kVar5 = bVar.b;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVarA = a(bVar2);
        if (analyticsData8 != null) {
            Map<String, String> extraData3 = analyticsData8.getExtraData();
            analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData8, null, null, null, null, null, null, null, extraData3 != null ? p0.o(extraData3) : null, 127, null);
        } else {
            analyticsDataCopy$default = null;
        }
        ArrayList arrayList15 = new ArrayList();
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
        LinkedHashMap linkedHashMap9 = new LinkedHashMap();
        List listL = bVarA.a().l();
        if (listL == null) {
            listL = EmptyList.f87280a;
        }
        List list = listL;
        List<n> list2 = list;
        Iterator it11 = list2.iterator();
        do {
            if (!it11.hasNext()) {
                next = null;
                break;
            }
            next = it11.next();
        } while (!((n) next).h());
        n nVar2 = (n) next;
        String strE = nVar2 != null ? nVar2.e() : null;
        Iterator it12 = list2.iterator();
        while (true) {
            if (!it12.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it12.next();
            n nVar3 = (n) next2;
            if (nVar3.h()) {
                String strE2 = nVar3.e();
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = strE2.toLowerCase(locale);
                lowerCase.getClass();
                if (!f31510i.contains(lowerCase)) {
                    break;
                }
            }
        }
        n nVar4 = (n) next2;
        String str7 = "-";
        String str8 = "facetName";
        boolean z30 = z25;
        String str9 = "facetValue";
        if (analyticsDataCopy$default != null) {
            Iterator it13 = list2.iterator();
            do {
                if (!it13.hasNext()) {
                    next5 = null;
                    break;
                }
                next5 = it13.next();
            } while (!((n) next5).h());
            n nVar5 = (n) next5;
            if (nVar5 != null && (strI5 = nVar5.i()) != null) {
                str7 = strI5;
            }
            z6 = z26;
            try {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("facetName", "Sort");
                jsonObject.addProperty("facetValue", str7);
                string4 = jsonObject.toString();
                string4.getClass();
                while (true) {
                    it4 = it3;
                    if (it3.hasNext()) {
                        z11 = z9;
                        str = str9;
                        boolean z31 = zO2;
                        LinkedHashMap linkedHashMap10 = linkedHashMap;
                        z12 = z10;
                        in.swiggy.android.mvvm.services.k kVar6 = kVar5;
                        arrayList2 = arrayList15;
                        LinkedHashMap linkedHashMap11 = linkedHashMap7;
                        LinkedHashMap linkedHashMap12 = linkedHashMap8;
                        LinkedHashMap linkedHashMap13 = linkedHashMap2;
                        List listD2 = bVarA.a().d();
                        arrayList3 = new ArrayList();
                        for (Object obj : listD2) {
                            eVar6 = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj;
                            if (eVar6.w() != FacetViewType.VIEW_TYPE_HALF_CARD || eVar6.w() == FacetViewType.VIEW_TYPE_FLATTENED || (eVar6.w() == FacetViewType.VIEW_TYPE_OVERLAY && z31)) {
                                arrayList3.add(obj);
                            }
                        }
                        arrayList4 = new ArrayList();
                        for (in.swiggy.android.tejas.feature.listing.facets.model.e eVar9 : arrayList3) {
                            List listE = eVar9.e();
                            arrayList10 = new ArrayList();
                            for (Object obj2 : listE) {
                                if (((in.swiggy.android.tejas.feature.listing.facets.model.d) obj2).a().getSelected()) {
                                    arrayList10.add(obj2);
                                }
                            }
                            arrayList11 = new ArrayList(b0.q(arrayList10, 10));
                            it7 = arrayList10.iterator();
                            while (it7.hasNext()) {
                                arrayList11.add(f(((in.swiggy.android.tejas.feature.listing.facets.model.d) it7.next()).a()));
                            }
                            if (arrayList11.isEmpty()) {
                                arrayList11 = null;
                            }
                            if (arrayList11 != null) {
                                pair = new Pair(eVar9.j(), arrayList11);
                            } else {
                                pair = null;
                            }
                            if (pair != null) {
                                arrayList4.add(pair);
                            }
                        }
                        Map mapN = p0.n(arrayList4);
                        String widgetId = bVarA.getWidgetId();
                        DiscoveryFacetsRowType discoveryFacetsRowType = DiscoveryFacetsRowType.Main;
                        List listE0 = CollectionsKt.E0(arrayList2);
                        if (z2) {
                            filterUiSize = FilterUiSize.Compact;
                        } else {
                            filterUiSize = FilterUiSize.Normal;
                        }
                        FilterUiSize filterUiSize2 = filterUiSize;
                        if (z12) {
                            f2 = 44.0f;
                        } else {
                            f2 = bVar.f31517h;
                        }
                        if (z8 || !z6) {
                            f3 = 16.0f;
                        } else {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        in.swiggy.android.widget.discovery.facets.compose.kit.l lVar = new in.swiggy.android.widget.discovery.facets.compose.kit.l(widgetId, null, new in.swiggy.android.widget.discovery.facets.compose.kit.k(discoveryFacetsRowType, listE0, new in.swiggy.android.widget.discovery.facets.compose.kit.j(f3, (!z8 || z7) ? 8.0f : 16.0f, 1), filterUiSize2, Float.valueOf(f2), 24), null, null, ModuleDescriptor.MODULE_VERSION);
                        Map mapO4 = p0.o(linkedHashMap11);
                        boolean zP = bVarA.a().p();
                        if (arrayList2.isEmpty()) {
                            listD = bVarA.a().d();
                            if ((listD instanceof Collection) || !listD.isEmpty()) {
                                it6 = listD.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        eVar5 = (in.swiggy.android.tejas.feature.listing.facets.model.e) it6.next();
                                        if (eVar5.w() != FacetViewType.VIEW_TYPE_HALF_CARD || (eVar5.w() == FacetViewType.VIEW_TYPE_OVERLAY && z31)) {
                                            z13 = true;
                                        }
                                    }
                                }
                            }
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        analyticsData3 = analyticsDataCopy$default;
                        h0 h0Var = new h0(lVar, mapO4, mapN, strE, z8, zP, p0.c(), null, null, z13);
                        in.swiggy.android.analytics.interfaces.a aVar = bVar.f31511a;
                        analyticsData4 = bVarA.getAnalyticsData();
                        if (analyticsData4 != null || (mapO = analyticsData4.getExtraData()) == null) {
                            contextMetadata = bVarA.getContextMetadata();
                            if (contextMetadata != null || (highPriorityMetaData = contextMetadata.getHighPriorityMetaData()) == null || (extraParams = highPriorityMetaData.getExtraParams()) == null) {
                                map = null;
                            } else {
                                Map<String, String> mapO5 = p0.o(extraParams);
                                map = mapO5;
                            }
                        } else {
                            map = mapO5;
                        }
                        arrayList5 = new ArrayList();
                        for (Object obj3 : arrayList2) {
                            if (((in.swiggy.android.widget.discovery.facets.compose.kit.b) obj3).f70649j == DiscoveryFacetChipType.SortOption) {
                                arrayList5.add(obj3);
                            }
                        }
                        iA = o0.a(b0.q(arrayList5, 10));
                        if (iA < 16) {
                            iA = 16;
                        }
                        linkedHashMap3 = new LinkedHashMap(iA);
                        for (in.swiggy.android.widget.discovery.facets.compose.kit.b bVar3 : arrayList5) {
                            str4 = bVar3.f70641a;
                            str5 = bVar3.f70644e;
                            if (str5 != null) {
                                com.google.gson.internal.c.t("Required value was null.");
                                return null;
                            }
                            linkedHashMap3.put(str4, str5);
                        }
                        in.swiggy.android.web.utility.c cVar3 = new in.swiggy.android.web.utility.c(aVar, analyticsData2, list, map, linkedHashMap3, linkedHashMap10, linkedHashMap13, kVar6.getString(in.swiggy.android.filters.h.sort), z30, z8);
                        mapO = p0.o(linkedHashMap12);
                        kVarG2 = bVarA.a().g();
                        if (kVarG2 == null) {
                            map2 = mapO;
                            kVar = null;
                        } else {
                            if (z11) {
                                kVar2 = kVarG2;
                            } else {
                                kVar2 = null;
                            }
                            if (kVar2 != null) {
                                if (z8) {
                                    if (gVar4 == null) {
                                        gVar3 = new in.swiggy.android.smart_filters.g();
                                    } else {
                                        gVar3 = gVar4;
                                    }
                                    in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f31511a;
                                    aVar2.getClass();
                                    gVar3.f64446a = aVar2;
                                    gVar2 = gVar3;
                                } else {
                                    gVar2 = null;
                                }
                                String strC = kVar2.c();
                                iVar = bVar.f31514e;
                                kVarG3 = bVarA.a().g();
                                if (kVarG3 == null) {
                                    listJ0 = EmptyList.f87280a;
                                    map2 = mapO;
                                } else {
                                    iD2 = (int) kVarG3.d();
                                    arrayList6 = new ArrayList();
                                    arrayList7 = new ArrayList();
                                    i6 = 0;
                                    i7 = 0;
                                    for (Object obj4 : bVarA.a().d()) {
                                        i8 = i6 + 1;
                                        if (i6 >= 0) {
                                            a0.p();
                                            throw null;
                                        }
                                        eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj4;
                                        if (eVar.w() == FacetViewType.VIEW_TYPE_FLATTENED) {
                                            it5 = eVar.e().iterator();
                                            while (it5.hasNext()) {
                                                dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) it5.next();
                                                Iterator it14 = it5;
                                                facetA = dVar.a();
                                                if (bVarA.a().p() || facetA.getOpenFilter() || facetA.getSelected() || z8) {
                                                    if (i7 >= iD2) {
                                                        z14 = true;
                                                    } else {
                                                        z14 = false;
                                                    }
                                                    if (!z14) {
                                                        i7++;
                                                    }
                                                    int i12 = i7;
                                                    if (z14 && facetA.getSelected()) {
                                                        mapO = mapO;
                                                        str2 = str8;
                                                        arrayList9 = arrayList6;
                                                        arrayList8 = arrayList7;
                                                        eVar2 = eVar;
                                                    } else {
                                                        if (z8) {
                                                            str2 = str8;
                                                            analyticsDataCopyWithModifiedValue = null;
                                                            analyticsData5 = analyticsData3;
                                                            str3 = str;
                                                        } else if (analyticsData3 != null) {
                                                            String strK = eVar.k();
                                                            String title = facetA.getTitle();
                                                            strK.getClass();
                                                            title.getClass();
                                                            try {
                                                                JsonObject jsonObject2 = new JsonObject();
                                                                jsonObject2.addProperty(str8, strK);
                                                                str2 = str8;
                                                                str3 = str;
                                                                try {
                                                                    jsonObject2.addProperty(str3, title);
                                                                    string = jsonObject2.toString();
                                                                    string.getClass();
                                                                } catch (JSONException e2) {
                                                                    e = e2;
                                                                    w.g(e.getMessage());
                                                                    string = str7;
                                                                }
                                                            } catch (JSONException e3) {
                                                                e = e3;
                                                                str2 = str8;
                                                                str3 = str;
                                                            }
                                                            analyticsData5 = analyticsData3;
                                                            analyticsDataCopyWithModifiedValue = analyticsData5.copyWithModifiedValue(string);
                                                        } else {
                                                            str2 = str8;
                                                            analyticsData5 = analyticsData3;
                                                            str3 = str;
                                                            analyticsDataCopyWithModifiedValue = null;
                                                        }
                                                        UIType uITypeO = bVarA.a().o();
                                                        analyticsData3 = analyticsData5;
                                                        str = str3;
                                                        String string5 = Facet.b(facetA, false, 2015).toString();
                                                        arrayList8 = arrayList7;
                                                        eVar2 = eVar;
                                                        arrayList9 = arrayList6;
                                                        bVarV = iVar.v(dVar, eVar2, uITypeO, string5, i8, analyticsDataCopyWithModifiedValue);
                                                        if (z14) {
                                                            arrayList9.add(bVarV);
                                                        } else {
                                                            arrayList8.add(bVarV);
                                                        }
                                                    }
                                                    i7 = i12;
                                                } else {
                                                    mapO = mapO;
                                                    str2 = str8;
                                                    arrayList9 = arrayList6;
                                                    arrayList8 = arrayList7;
                                                    eVar2 = eVar;
                                                }
                                                str8 = str2;
                                                arrayList6 = arrayList9;
                                                eVar = eVar2;
                                                it5 = it14;
                                                arrayList7 = arrayList8;
                                                mapO = mapO;
                                            }
                                        }
                                        str8 = str8;
                                        arrayList6 = arrayList6;
                                        arrayList7 = arrayList7;
                                        i6 = i8;
                                        mapO = mapO;
                                    }
                                    map2 = mapO;
                                    listJ0 = CollectionsKt.j0(arrayList7, arrayList6);
                                }
                                List list3 = listJ0;
                                if (z8) {
                                    cVar = new in.swiggy.android.accounts.components.ui.header.c(bVar, 16);
                                } else {
                                    cVar = null;
                                }
                                eVar3 = bVar.f31515f;
                                if (z28) {
                                    eVar4 = eVar3;
                                } else {
                                    eVar4 = null;
                                }
                                if (gVar2 != null) {
                                    cVar2 = new io.ktor.client.plugins.api.c(gVar2, kVar2.c());
                                } else {
                                    cVar2 = null;
                                }
                                kVar = new androidx.camera.core.imagecapture.k(strC, list3, cVar, cVar2, eVar4);
                            } else {
                                map2 = mapO;
                                kVar = null;
                            }
                        }
                        return new i0(h0Var, cVar3, kVar, map2, z29);
                    }
                    next3 = it4.next();
                    i9 = i5;
                    i10 = i4 + 1;
                    if (i4 >= 0) {
                        a0.p();
                        throw null;
                    }
                    eVar7 = (in.swiggy.android.tejas.feature.listing.facets.model.e) next3;
                    z15 = z9;
                    z16 = zO2;
                    if (eVar7.w() == FacetViewType.VIEW_TYPE_OVERLAY) {
                        linkedHashMap = linkedHashMap;
                        z10 = z10;
                        kVar5 = kVar5;
                        i11 = i10;
                        if (eVar7.w() != FacetViewType.VIEW_TYPE_FLATTENED) {
                            it8 = eVar7.e().iterator();
                            boolean z32 = z15;
                            i5 = i9;
                            while (it8.hasNext()) {
                                dVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.d) it8.next();
                                facetA2 = dVar2.a();
                                if (!bVarA.a().p() && !facetA2.getOpenFilter() && !facetA2.getSelected() && !z8) {
                                    eVar8 = eVar7;
                                    arrayList15 = arrayList15;
                                    linkedHashMap4 = linkedHashMap7;
                                    linkedHashMap5 = linkedHashMap8;
                                    linkedHashMap6 = linkedHashMap2;
                                } else if (i5 >= i3 || bVarA.a().g() == null) {
                                    int i13 = i5 + 1;
                                    if (!facetA2.getSelected() || (strL3 = eVar7.l()) == null || strL3.length() == 0) {
                                        z17 = z10;
                                    } else {
                                        z17 = true;
                                    }
                                    if (!facetA2.getSelected() || (strL2 = eVar7.l()) == null || strL2.length() == 0 || !zO) {
                                        z18 = false;
                                    } else {
                                        z18 = true;
                                    }
                                    eVar8 = eVar7;
                                    String str10 = "facet_" + eVar7.j() + "_" + Facet.b(facetA2, false, 2015);
                                    linkedHashMap7.put(str10, f(facetA2));
                                    if (z8 && analyticsDataCopy$default != null) {
                                        String strK2 = eVar8.k();
                                        String title2 = facetA2.getTitle();
                                        strK2.getClass();
                                        title2.getClass();
                                        try {
                                            JsonObject jsonObject3 = new JsonObject();
                                            jsonObject3.addProperty("facetName", strK2);
                                            jsonObject3.addProperty(str9, title2);
                                            string2 = jsonObject3.toString();
                                            string2.getClass();
                                        } catch (JSONException e4) {
                                            w.g(e4.getMessage());
                                            string2 = str7;
                                        }
                                        analyticsDataCopyWithModifiedValue2 = analyticsDataCopy$default.copyWithModifiedValue(string2);
                                    } else {
                                        analyticsDataCopyWithModifiedValue2 = null;
                                    }
                                    LinkedHashMap linkedHashMap14 = linkedHashMap8;
                                    String strJ = eVar8.j();
                                    contextMetadata2 = bVarA.getContextMetadata();
                                    if (contextMetadata2 != null) {
                                        highPriorityMetaData2 = contextMetadata2.getHighPriorityMetaData();
                                    } else {
                                        highPriorityMetaData2 = null;
                                    }
                                    linkedHashMap4 = linkedHashMap7;
                                    linkedHashMap5 = linkedHashMap14;
                                    linkedHashMap6 = linkedHashMap2;
                                    linkedHashMap6.put(str10, new c(dVar2, strJ, i11, analyticsDataCopyWithModifiedValue2, highPriorityMetaData2, bVar.f31511a, z30));
                                    String title3 = facetA2.getTitle();
                                    String string6 = Facet.b(facetA2, false, 2015).toString();
                                    String strJ2 = eVar8.j();
                                    String id = facetA2.getId();
                                    boolean selected = facetA2.getSelected();
                                    DiscoveryFacetChipType discoveryFacetChipType = DiscoveryFacetChipType.InlineFacet;
                                    if (eVar8.r() == FacetSelectionType.SINGLE_SELECT) {
                                        discoveryFacetSelectionType = DiscoveryFacetSelectionType.SingleSelect;
                                    } else {
                                        discoveryFacetSelectionType = DiscoveryFacetSelectionType.MultiSelect;
                                    }
                                    DiscoveryFacetSelectionType discoveryFacetSelectionType2 = discoveryFacetSelectionType;
                                    if (bVarA.a().o() == UIType.SWIGGY_AI) {
                                        z19 = true;
                                    } else {
                                        z19 = false;
                                    }
                                    strI = eVar8.i();
                                    if (strI != null || strI.length() == 0 || (strP2 = eVar8.p()) == null || strP2.length() == 0) {
                                        z20 = false;
                                    } else {
                                        z20 = true;
                                    }
                                    strL = eVar8.l();
                                    if (strL == null && z18) {
                                        str6 = strL;
                                    } else {
                                        str6 = null;
                                    }
                                    String strH = eVar8.h();
                                    String strS = eVar8.s();
                                    if (z18 || !eVar8.f()) {
                                        z21 = false;
                                    } else {
                                        z21 = true;
                                    }
                                    String str11 = "text_color_high_emphasis";
                                    if (z20 || z18) {
                                        textColorG = null;
                                    } else {
                                        String strQ = eVar8.q();
                                        if (strQ == null) {
                                            strQ = "text_color_high_emphasis";
                                        } else {
                                            if (StringsKt.T(strQ)) {
                                                strQ = null;
                                            }
                                            if (strQ == null) {
                                                strQ = "text_color_high_emphasis";
                                            }
                                        }
                                        textColorG = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strQ, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                                    }
                                    if (z20 || z18) {
                                        textColorG2 = null;
                                    } else {
                                        String strV = eVar8.v();
                                        if (strV != null) {
                                            if (StringsKt.T(strV)) {
                                                strV = null;
                                            }
                                            if (strV != null) {
                                                str11 = strV;
                                            }
                                        }
                                        textColorG2 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(str11, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                                    }
                                    in.swiggy.android.widget.discovery.facets.compose.kit.e eVar10 = new in.swiggy.android.widget.discovery.facets.compose.kit.e(null, null, null, null, str6, strH, strS, null, null, z21, false, textColorG, textColorG2, 1423);
                                    if (!z18 || (strI2 = eVar8.i()) == null || strI2.length() == 0 || (strP = eVar8.p()) == null || strP.length() == 0) {
                                        fVarC = null;
                                    } else {
                                        if (facetA2.getSelected()) {
                                            strI3 = eVar8.p();
                                            if (strI3 == null) {
                                                com.google.gson.internal.c.t("Required value was null.");
                                                return null;
                                            }
                                        } else {
                                            strI3 = eVar8.i();
                                            if (strI3 == null) {
                                                com.google.gson.internal.c.t("Required value was null.");
                                                return null;
                                            }
                                        }
                                        fVarC = bVar.c(strI3, false);
                                    }
                                    arrayList15.add(new in.swiggy.android.widget.discovery.facets.compose.kit.b(str10, title3, strJ2, id, null, selected, false, null, discoveryFacetSelectionType2, discoveryFacetChipType, null, z19, null, null, null, null, false, eVar10, null, null, null, null, false, fVarC, string6, 16510160));
                                    i5 = i13;
                                    z10 = z17;
                                } else {
                                    in.swiggy.android.tejas.feature.listing.facets.model.k kVarG4 = bVarA.a().g();
                                    if (kVarG4 == null) {
                                        com.google.gson.internal.c.t("Required value was null.");
                                        return null;
                                    }
                                    if (!z32 && i5 == i3) {
                                        arrayList15.add(new in.swiggy.android.widget.discovery.facets.compose.kit.b("more_filter", kVarG4.b(), null, null, null, false, false, null, null, DiscoveryFacetChipType.More, null, bVarA.a().o() == UIType.SWIGGY_AI, null, null, null, null, false, null, null, null, null, null, false, bVar.c(kVarG4.a(), false), "more_filter", 16772604));
                                        z32 = true;
                                    }
                                    eVar8 = eVar7;
                                    arrayList15 = arrayList15;
                                    linkedHashMap4 = linkedHashMap7;
                                    linkedHashMap5 = linkedHashMap8;
                                    linkedHashMap6 = linkedHashMap2;
                                }
                                linkedHashMap2 = linkedHashMap6;
                                arrayList15 = arrayList15;
                                linkedHashMap7 = linkedHashMap4;
                                eVar7 = eVar8;
                                it8 = it8;
                                linkedHashMap8 = linkedHashMap5;
                                str9 = str9;
                            }
                            z9 = z32;
                        }
                        it3 = it4;
                        linkedHashMap2 = linkedHashMap2;
                        arrayList15 = arrayList15;
                        linkedHashMap7 = linkedHashMap7;
                        z10 = z10;
                        zO2 = z16;
                        linkedHashMap = linkedHashMap;
                        kVar5 = kVar5;
                        linkedHashMap8 = linkedHashMap8;
                        i4 = i11;
                        str9 = str9;
                    } else if (z16) {
                        if (analyticsDataCopy$default != null) {
                            analyticsDataCopy$default.setPosition(Integer.valueOf(i4));
                        }
                        if (analyticsDataCopy$default != null) {
                            analyticsDataCopyWithModifiedValue3 = analyticsDataCopy$default.copyWithModifiedValue(in.swiggy.android.utils.c.d(14, kVar5.getString(in.swiggy.android.filters.h.filter), null));
                        } else {
                            analyticsDataCopyWithModifiedValue3 = null;
                        }
                        kVar3 = bVar.f31516g;
                        kVar4 = (in.swiggy.android.mvvm.services.k) kVar3.f1365c;
                        if (eVar7.e().isEmpty()) {
                            i11 = i10;
                            uVar = null;
                        } else {
                            List listE2 = eVar7.e();
                            arrayList12 = new ArrayList(b0.q(listE2, 10));
                            it9 = listE2.iterator();
                            while (it9.hasNext()) {
                                dVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.d) it9.next();
                                Iterator it15 = it9;
                                int i14 = i10;
                                Facet facetB = Facet.b(dVar3.a(), false, 2047);
                                analyticsData6 = dVar3.getAnalyticsData();
                                if (analyticsData6 != null) {
                                    analyticsData7 = dVar3.getAnalyticsData();
                                    if (analyticsData7 != null || (extraData2 = analyticsData7.getExtraData()) == null) {
                                        mapO3 = null;
                                    } else {
                                        mapO3 = p0.o(extraData2);
                                    }
                                    analyticsDataCopy$default3 = AnalyticsData.copy$default(analyticsData6, null, null, null, null, null, null, null, mapO3, 127, null);
                                } else {
                                    analyticsDataCopy$default3 = null;
                                }
                                arrayList12.add(new in.swiggy.android.tejas.feature.listing.facets.model.d(facetB, analyticsDataCopy$default3, dVar3.getWidgetId()));
                                it9 = it15;
                                i10 = i14;
                            }
                            i11 = i10;
                            if (analyticsDataCopyWithModifiedValue3 != null) {
                                extraData = analyticsDataCopyWithModifiedValue3.getExtraData();
                                if (extraData != null) {
                                    mapO2 = p0.o(extraData);
                                } else {
                                    mapO2 = null;
                                }
                                analyticsDataCopy$default2 = AnalyticsData.copy$default(analyticsDataCopyWithModifiedValue3, null, null, null, null, null, null, null, mapO2, 127, null);
                            } else {
                                analyticsDataCopy$default2 = null;
                            }
                            if (arrayList12.isEmpty()) {
                                z22 = false;
                                break;
                            }
                            it10 = arrayList12.iterator();
                            while (true) {
                                if (it10.hasNext()) {
                                    z22 = false;
                                    break;
                                }
                                if (((in.swiggy.android.tejas.feature.listing.facets.model.d) it10.next()).a().getSelected()) {
                                    z22 = true;
                                    break;
                                }
                            }
                            HashMap mapE = p0.e(new Pair("id", eVar7.j()));
                            if (z22 ? !((strP3 = eVar7.p()) == null || strP3.length() == 0) : !((strI4 = eVar7.i()) == null || StringsKt.T(strI4))) {
                                strF = in.swiggy.android.commons.utils.contextservice.c.f((in.swiggy.android.commons.utils.contextservice.c) kVar3.f1366d, kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_24dp), kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_69dp), z22 ? eVar7.p() : eVar7.i(), null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                            }
                            String strJ3 = eVar7.j();
                            String strJ4 = eVar7.j();
                            String strJ5 = eVar7.j();
                            String strK3 = eVar7.k();
                            DiscoveryFacetChipType discoveryFacetChipType2 = DiscoveryFacetChipType.Dropdown;
                            DiscoveryFacetSelectionType discoveryFacetSelectionType3 = DiscoveryFacetSelectionType.SingleSelect;
                            arrayList13 = new ArrayList(b0.q(arrayList12, 10));
                            for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar4 : arrayList12) {
                                arrayList13.add(new in.swiggy.android.widget.discovery.facets.compose.kit.c(dVar4.a().getId(), dVar4.a().getTitle(), dVar4.a().getSelected(), false, (String) null, (in.swiggy.android.widget.discovery.facets.compose.kit.a) null, 120));
                            }
                            in.swiggy.android.widget.discovery.facets.compose.kit.b bVar4 = new in.swiggy.android.widget.discovery.facets.compose.kit.b(strJ3, strK3, strJ5, null, null, z22, false, null, discoveryFacetSelectionType3, discoveryFacetChipType2, null, false, null, arrayList13, kVar4.getString(in.swiggy.android.filters.h.clearall), null, false, new in.swiggy.android.widget.discovery.facets.compose.kit.e(null, null, strF, null, null, null, null, null, null, false, false, null, null, 8187), null, null, null, null, false, null, strJ4, 33242328);
                            in.swiggy.android.dls.imageloading.a aVar3 = (in.swiggy.android.dls.imageloading.a) kVar3.f1368f;
                            strU = eVar7.u();
                            if (strU == null) {
                                strU = "";
                            }
                            uVar = new u(bVar4, aVar3, strU, new androidx.navigation.p0(12, analyticsDataCopy$default2, kVar3), new o(z22, analyticsDataCopy$default2, arrayList12, kVar3, 7), new in.swiggy.android.accounts.components.ui.screen.i(1, arrayList12, analyticsDataCopy$default2, kVar3), new in.swiggy.android.accounts.components.ui.header.f(13), new s(9, kVar3, arrayList12), new androidx.navigation.p0(13, kVar3, eVar7), new coil3.disk.a(kVar3, 23));
                        }
                        if (uVar != null) {
                            in.swiggy.android.widget.discovery.facets.compose.kit.b bVar5 = uVar.f36837a;
                            arrayList15.add(bVar5);
                            linkedHashMap8.put(bVar5.f70641a, uVar);
                        }
                    } else {
                        linkedHashMap = linkedHashMap;
                        z10 = z10;
                        kVar5 = kVar5;
                        i11 = i10;
                    }
                    z9 = z15;
                    i5 = i9;
                    it3 = it4;
                    linkedHashMap2 = linkedHashMap2;
                    arrayList15 = arrayList15;
                    linkedHashMap7 = linkedHashMap7;
                    z10 = z10;
                    zO2 = z16;
                    linkedHashMap = linkedHashMap;
                    kVar5 = kVar5;
                    linkedHashMap8 = linkedHashMap8;
                    i4 = i11;
                    str9 = str9;
                }
            } catch (JSONException e5) {
                w.g(e5.getMessage());
                string4 = str7;
            }
            analyticsDataK = analyticsDataCopy$default.copyWithModifiedValue(string4);
            if (analyticsDataK != null) {
                if (analyticsDataK.getContext() == null) {
                    analyticsDataK = null;
                }
                if (analyticsDataK == null) {
                }
            }
            analyticsData2 = analyticsDataK;
            linkedHashMap = new LinkedHashMap();
            z7 = z27;
            zO = com.facebook.appevents.j.O(sharedPreferences.getString("hi_led_filter_enable", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
            arrayList = new ArrayList();
            it = list2.iterator();
            while (it.hasNext()) {
                Iterator it16 = it;
                next4 = it16.next();
                if (((n) next4).f()) {
                    arrayList.add(next4);
                }
                it = it16;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                nVar = (n) it2.next();
                Iterator it17 = it2;
                String strK4 = defpackage.w.k("open_sort_", nVar.e());
                String strG = nVar.g();
                String strE3 = nVar.e();
                boolean zH = nVar.h();
                DiscoveryFacetChipType discoveryFacetChipType3 = DiscoveryFacetChipType.SortOption;
                String strE4 = nVar.e();
                strD = nVar.d();
                if (strD.length() <= 0) {
                    strD = null;
                }
                if (strD != null) {
                    fVarC2 = bVar.c(strD, true);
                } else {
                    fVarC2 = null;
                }
                arrayList15.add(new in.swiggy.android.widget.discovery.facets.compose.kit.b(strK4, strG, null, null, strE3, zH, false, null, null, discoveryFacetChipType3, null, false, null, null, null, null, false, null, null, null, null, null, false, fVarC2, strE4, 16776652));
                if (analyticsDataCopy$default != null) {
                    analyticsDataCopyWithModifiedValue4 = analyticsDataCopy$default.copyWithModifiedValue(in.swiggy.android.utils.c.d(12, nVar.i(), String.valueOf(nVar.h())));
                } else {
                    analyticsDataCopyWithModifiedValue4 = null;
                }
                linkedHashMap.put(strK4, analyticsDataCopyWithModifiedValue4);
                it2 = it17;
                linkedHashMap9 = linkedHashMap9;
                z24 = z24;
            }
            z8 = z24;
            linkedHashMap2 = linkedHashMap9;
            if (!list.isEmpty()) {
                string3 = kVar5.getString(in.swiggy.android.filters.h.f50705rx);
                String string7 = kVar5.getString(in.swiggy.android.filters.h.sort_by_search);
                if (nVar4 != null) {
                    z23 = true;
                } else {
                    z23 = false;
                }
                DiscoveryFacetChipType discoveryFacetChipType4 = DiscoveryFacetChipType.SortMenu;
                DiscoveryFacetSelectionType discoveryFacetSelectionType4 = DiscoveryFacetSelectionType.SingleSelect;
                arrayList14 = new ArrayList(b0.q(list2, 10));
                for (n nVar6 : list2) {
                    arrayList14.add(new in.swiggy.android.widget.discovery.facets.compose.kit.c(nVar6.e(), nVar6.i(), nVar6.h(), nVar6.c(), (String) null, (in.swiggy.android.widget.discovery.facets.compose.kit.a) null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
                }
                if (nVar4 == null) {
                    strM = kVar5.d(in.swiggy.android.filters.h.sort_rx_list, string3);
                } else {
                    strM = defpackage.w.m(kVar5.d(in.swiggy.android.filters.h.rx_sorted_by, string3), " ", nVar4.i());
                }
                arrayList15.add(new in.swiggy.android.widget.discovery.facets.compose.kit.b("sort", string7, null, null, strE, z23, false, null, discoveryFacetSelectionType4, discoveryFacetChipType4, null, false, null, arrayList14, null, null, false, null, null, f31510i, StringsKt.u0(strM).toString(), kVar5.getString(in.swiggy.android.filters.h.open_sorting_options), z2, null, null, 51363020));
            }
            kVarG = bVarA.a().g();
            if (kVarG != null) {
                iD = (int) kVarG.d();
            } else {
                iD = Integer.MAX_VALUE;
            }
            i3 = iD;
            zO2 = com.facebook.appevents.j.O(sharedPreferences.getString("show_swiggy_one_benefits_filter_v4", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
            it3 = bVarA.a().d().iterator();
            z9 = false;
            z10 = false;
            i4 = 0;
            i5 = 0;
        } else {
            str7 = "-";
            z6 = z26;
        }
        analyticsDataK = bVarA.a().k();
        analyticsData2 = analyticsDataK;
        linkedHashMap = new LinkedHashMap();
        z7 = z27;
        zO = com.facebook.appevents.j.O(sharedPreferences.getString("hi_led_filter_enable", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
        arrayList = new ArrayList();
        it = list2.iterator();
        while (it.hasNext()) {
            Iterator it18 = it;
            next4 = it18.next();
            if (((n) next4).f()) {
                arrayList.add(next4);
            }
            it = it18;
        }
        it2 = arrayList.iterator();
        while (it2.hasNext()) {
            nVar = (n) it2.next();
            Iterator it19 = it2;
            String strK5 = defpackage.w.k("open_sort_", nVar.e());
            String strG2 = nVar.g();
            String strE5 = nVar.e();
            boolean zH2 = nVar.h();
            DiscoveryFacetChipType discoveryFacetChipType5 = DiscoveryFacetChipType.SortOption;
            String strE6 = nVar.e();
            strD = nVar.d();
            if (strD.length() <= 0) {
                strD = null;
            }
            if (strD != null) {
                fVarC2 = bVar.c(strD, true);
            } else {
                fVarC2 = null;
            }
            arrayList15.add(new in.swiggy.android.widget.discovery.facets.compose.kit.b(strK5, strG2, null, null, strE5, zH2, false, null, null, discoveryFacetChipType5, null, false, null, null, null, null, false, null, null, null, null, null, false, fVarC2, strE6, 16776652));
            if (analyticsDataCopy$default != null) {
                analyticsDataCopyWithModifiedValue4 = analyticsDataCopy$default.copyWithModifiedValue(in.swiggy.android.utils.c.d(12, nVar.i(), String.valueOf(nVar.h())));
            } else {
                analyticsDataCopyWithModifiedValue4 = null;
            }
            linkedHashMap.put(strK5, analyticsDataCopyWithModifiedValue4);
            it2 = it19;
            linkedHashMap9 = linkedHashMap9;
            z24 = z24;
        }
        z8 = z24;
        linkedHashMap2 = linkedHashMap9;
        if (!list.isEmpty()) {
            string3 = kVar5.getString(in.swiggy.android.filters.h.f50705rx);
            String string8 = kVar5.getString(in.swiggy.android.filters.h.sort_by_search);
            if (nVar4 != null) {
                z23 = true;
            } else {
                z23 = false;
            }
            DiscoveryFacetChipType discoveryFacetChipType6 = DiscoveryFacetChipType.SortMenu;
            DiscoveryFacetSelectionType discoveryFacetSelectionType5 = DiscoveryFacetSelectionType.SingleSelect;
            arrayList14 = new ArrayList(b0.q(list2, 10));
            while (r5.hasNext()) {
                arrayList14.add(new in.swiggy.android.widget.discovery.facets.compose.kit.c(nVar6.e(), nVar6.i(), nVar6.h(), nVar6.c(), (String) null, (in.swiggy.android.widget.discovery.facets.compose.kit.a) null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
            }
            if (nVar4 == null) {
                strM = kVar5.d(in.swiggy.android.filters.h.sort_rx_list, string3);
            } else {
                strM = defpackage.w.m(kVar5.d(in.swiggy.android.filters.h.rx_sorted_by, string3), " ", nVar4.i());
            }
            arrayList15.add(new in.swiggy.android.widget.discovery.facets.compose.kit.b("sort", string8, null, null, strE, z23, false, null, discoveryFacetSelectionType5, discoveryFacetChipType6, null, false, null, arrayList14, null, null, false, null, null, f31510i, StringsKt.u0(strM).toString(), kVar5.getString(in.swiggy.android.filters.h.open_sorting_options), z2, null, null, 51363020));
        }
        kVarG = bVarA.a().g();
        if (kVarG != null) {
            iD = (int) kVarG.d();
        } else {
            iD = Integer.MAX_VALUE;
        }
        i3 = iD;
        zO2 = com.facebook.appevents.j.O(sharedPreferences.getString("show_swiggy_one_benefits_filter_v4", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
        it3 = bVarA.a().d().iterator();
        z9 = false;
        z10 = false;
        i4 = 0;
        i5 = 0;
        while (true) {
            it4 = it3;
            if (it3.hasNext()) {
                z11 = z9;
                str = str9;
                boolean z33 = zO2;
                LinkedHashMap linkedHashMap15 = linkedHashMap;
                z12 = z10;
                in.swiggy.android.mvvm.services.k kVar7 = kVar5;
                arrayList2 = arrayList15;
                LinkedHashMap linkedHashMap16 = linkedHashMap7;
                LinkedHashMap linkedHashMap17 = linkedHashMap8;
                LinkedHashMap linkedHashMap18 = linkedHashMap2;
                List listD3 = bVarA.a().d();
                arrayList3 = new ArrayList();
                while (r0.hasNext()) {
                    eVar6 = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj;
                    if (eVar6.w() != FacetViewType.VIEW_TYPE_HALF_CARD) {
                    }
                    arrayList3.add(obj);
                }
                arrayList4 = new ArrayList();
                while (r3.hasNext()) {
                    List listE3 = eVar9.e();
                    arrayList10 = new ArrayList();
                    while (r7.hasNext()) {
                        if (((in.swiggy.android.tejas.feature.listing.facets.model.d) obj2).a().getSelected()) {
                            arrayList10.add(obj2);
                        }
                    }
                    arrayList11 = new ArrayList(b0.q(arrayList10, 10));
                    it7 = arrayList10.iterator();
                    while (it7.hasNext()) {
                        arrayList11.add(f(((in.swiggy.android.tejas.feature.listing.facets.model.d) it7.next()).a()));
                    }
                    if (arrayList11.isEmpty()) {
                        arrayList11 = null;
                    }
                    if (arrayList11 != null) {
                        pair = new Pair(eVar9.j(), arrayList11);
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        arrayList4.add(pair);
                    }
                }
                Map mapN2 = p0.n(arrayList4);
                String widgetId2 = bVarA.getWidgetId();
                DiscoveryFacetsRowType discoveryFacetsRowType2 = DiscoveryFacetsRowType.Main;
                List listE1 = CollectionsKt.E0(arrayList2);
                if (z2) {
                    filterUiSize = FilterUiSize.Compact;
                } else {
                    filterUiSize = FilterUiSize.Normal;
                }
                FilterUiSize filterUiSize3 = filterUiSize;
                if (z12) {
                    f2 = 44.0f;
                } else {
                    f2 = bVar.f31517h;
                }
                if (z8) {
                    f3 = 16.0f;
                } else {
                    f3 = 16.0f;
                }
                in.swiggy.android.widget.discovery.facets.compose.kit.l lVar2 = new in.swiggy.android.widget.discovery.facets.compose.kit.l(widgetId2, null, new in.swiggy.android.widget.discovery.facets.compose.kit.k(discoveryFacetsRowType2, listE1, new in.swiggy.android.widget.discovery.facets.compose.kit.j(f3, (!z8 || z7) ? 8.0f : 16.0f, 1), filterUiSize3, Float.valueOf(f2), 24), null, null, ModuleDescriptor.MODULE_VERSION);
                Map mapO6 = p0.o(linkedHashMap16);
                boolean zP2 = bVarA.a().p();
                if (arrayList2.isEmpty()) {
                    listD = bVarA.a().d();
                    if (listD instanceof Collection) {
                        it6 = listD.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                eVar5 = (in.swiggy.android.tejas.feature.listing.facets.model.e) it6.next();
                                if (eVar5.w() != FacetViewType.VIEW_TYPE_HALF_CARD) {
                                }
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                        }
                    } else {
                        it6 = listD.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                eVar5 = (in.swiggy.android.tejas.feature.listing.facets.model.e) it6.next();
                                if (eVar5.w() != FacetViewType.VIEW_TYPE_HALF_CARD) {
                                }
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                        }
                    }
                } else {
                    z13 = true;
                }
                analyticsData3 = analyticsDataCopy$default;
                h0 h0Var2 = new h0(lVar2, mapO6, mapN2, strE, z8, zP2, p0.c(), null, null, z13);
                in.swiggy.android.analytics.interfaces.a aVar4 = bVar.f31511a;
                analyticsData4 = bVarA.getAnalyticsData();
                if (analyticsData4 != null) {
                    contextMetadata = bVarA.getContextMetadata();
                    if (contextMetadata != null) {
                    }
                    map = null;
                } else {
                    contextMetadata = bVarA.getContextMetadata();
                    if (contextMetadata != null) {
                    }
                    map = null;
                }
                arrayList5 = new ArrayList();
                while (r5.hasNext()) {
                    if (((in.swiggy.android.widget.discovery.facets.compose.kit.b) obj3).f70649j == DiscoveryFacetChipType.SortOption) {
                        arrayList5.add(obj3);
                    }
                }
                iA = o0.a(b0.q(arrayList5, 10));
                if (iA < 16) {
                    iA = 16;
                }
                linkedHashMap3 = new LinkedHashMap(iA);
                while (r0.hasNext()) {
                    str4 = bVar3.f70641a;
                    str5 = bVar3.f70644e;
                    if (str5 != null) {
                        com.google.gson.internal.c.t("Required value was null.");
                        return null;
                    }
                    linkedHashMap3.put(str4, str5);
                }
                in.swiggy.android.web.utility.c cVar4 = new in.swiggy.android.web.utility.c(aVar4, analyticsData2, list, map, linkedHashMap3, linkedHashMap15, linkedHashMap18, kVar7.getString(in.swiggy.android.filters.h.sort), z30, z8);
                mapO = p0.o(linkedHashMap17);
                kVarG2 = bVarA.a().g();
                if (kVarG2 == null) {
                    map2 = mapO;
                    kVar = null;
                } else {
                    if (z11) {
                        kVar2 = kVarG2;
                    } else {
                        kVar2 = null;
                    }
                    if (kVar2 != null) {
                        if (z8) {
                            if (gVar4 == null) {
                                gVar3 = new in.swiggy.android.smart_filters.g();
                            } else {
                                gVar3 = gVar4;
                            }
                            in.swiggy.android.analytics.interfaces.a aVar5 = bVar.f31511a;
                            aVar5.getClass();
                            gVar3.f64446a = aVar5;
                            gVar2 = gVar3;
                        } else {
                            gVar2 = null;
                        }
                        String strC2 = kVar2.c();
                        iVar = bVar.f31514e;
                        kVarG3 = bVarA.a().g();
                        if (kVarG3 == null) {
                            listJ0 = EmptyList.f87280a;
                            map2 = mapO;
                        } else {
                            iD2 = (int) kVarG3.d();
                            arrayList6 = new ArrayList();
                            arrayList7 = new ArrayList();
                            i6 = 0;
                            i7 = 0;
                            while (r17.hasNext()) {
                                i8 = i6 + 1;
                                if (i6 >= 0) {
                                    a0.p();
                                    throw null;
                                }
                                eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj4;
                                if (eVar.w() == FacetViewType.VIEW_TYPE_FLATTENED) {
                                    it5 = eVar.e().iterator();
                                    while (it5.hasNext()) {
                                        dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) it5.next();
                                        Iterator it110 = it5;
                                        facetA = dVar.a();
                                        if (bVarA.a().p()) {
                                            if (i7 >= iD2) {
                                                z14 = true;
                                            } else {
                                                z14 = false;
                                            }
                                            if (!z14) {
                                                i7++;
                                            }
                                            int i15 = i7;
                                            if (z14) {
                                                if (z8) {
                                                    str2 = str8;
                                                    analyticsDataCopyWithModifiedValue = null;
                                                    analyticsData5 = analyticsData3;
                                                    str3 = str;
                                                } else if (analyticsData3 != null) {
                                                    String strK6 = eVar.k();
                                                    String title4 = facetA.getTitle();
                                                    strK6.getClass();
                                                    title4.getClass();
                                                    JsonObject jsonObject4 = new JsonObject();
                                                    jsonObject4.addProperty(str8, strK6);
                                                    str2 = str8;
                                                    str3 = str;
                                                    jsonObject4.addProperty(str3, title4);
                                                    string = jsonObject4.toString();
                                                    string.getClass();
                                                    analyticsData5 = analyticsData3;
                                                    analyticsDataCopyWithModifiedValue = analyticsData5.copyWithModifiedValue(string);
                                                } else {
                                                    str2 = str8;
                                                    analyticsData5 = analyticsData3;
                                                    str3 = str;
                                                    analyticsDataCopyWithModifiedValue = null;
                                                }
                                                UIType uITypeO2 = bVarA.a().o();
                                                analyticsData3 = analyticsData5;
                                                str = str3;
                                                String string9 = Facet.b(facetA, false, 2015).toString();
                                                arrayList8 = arrayList7;
                                                eVar2 = eVar;
                                                arrayList9 = arrayList6;
                                                bVarV = iVar.v(dVar, eVar2, uITypeO2, string9, i8, analyticsDataCopyWithModifiedValue);
                                                if (z14) {
                                                    arrayList9.add(bVarV);
                                                } else {
                                                    arrayList8.add(bVarV);
                                                }
                                            } else {
                                                if (z8) {
                                                    str2 = str8;
                                                    analyticsDataCopyWithModifiedValue = null;
                                                    analyticsData5 = analyticsData3;
                                                    str3 = str;
                                                } else if (analyticsData3 != null) {
                                                    String strK7 = eVar.k();
                                                    String title5 = facetA.getTitle();
                                                    strK7.getClass();
                                                    title5.getClass();
                                                    JsonObject jsonObject5 = new JsonObject();
                                                    jsonObject5.addProperty(str8, strK7);
                                                    str2 = str8;
                                                    str3 = str;
                                                    jsonObject5.addProperty(str3, title5);
                                                    string = jsonObject5.toString();
                                                    string.getClass();
                                                    analyticsData5 = analyticsData3;
                                                    analyticsDataCopyWithModifiedValue = analyticsData5.copyWithModifiedValue(string);
                                                } else {
                                                    str2 = str8;
                                                    analyticsData5 = analyticsData3;
                                                    str3 = str;
                                                    analyticsDataCopyWithModifiedValue = null;
                                                }
                                                UIType uITypeO3 = bVarA.a().o();
                                                analyticsData3 = analyticsData5;
                                                str = str3;
                                                String string10 = Facet.b(facetA, false, 2015).toString();
                                                arrayList8 = arrayList7;
                                                eVar2 = eVar;
                                                arrayList9 = arrayList6;
                                                bVarV = iVar.v(dVar, eVar2, uITypeO3, string10, i8, analyticsDataCopyWithModifiedValue);
                                                if (z14) {
                                                    arrayList9.add(bVarV);
                                                } else {
                                                    arrayList8.add(bVarV);
                                                }
                                            }
                                            i7 = i15;
                                        } else {
                                            if (i7 >= iD2) {
                                                z14 = true;
                                            } else {
                                                z14 = false;
                                            }
                                            if (!z14) {
                                                i7++;
                                            }
                                            int i16 = i7;
                                            if (z14) {
                                                if (z8) {
                                                    str2 = str8;
                                                    analyticsDataCopyWithModifiedValue = null;
                                                    analyticsData5 = analyticsData3;
                                                    str3 = str;
                                                } else if (analyticsData3 != null) {
                                                    String strK8 = eVar.k();
                                                    String title6 = facetA.getTitle();
                                                    strK8.getClass();
                                                    title6.getClass();
                                                    JsonObject jsonObject6 = new JsonObject();
                                                    jsonObject6.addProperty(str8, strK8);
                                                    str2 = str8;
                                                    str3 = str;
                                                    jsonObject6.addProperty(str3, title6);
                                                    string = jsonObject6.toString();
                                                    string.getClass();
                                                    analyticsData5 = analyticsData3;
                                                    analyticsDataCopyWithModifiedValue = analyticsData5.copyWithModifiedValue(string);
                                                } else {
                                                    str2 = str8;
                                                    analyticsData5 = analyticsData3;
                                                    str3 = str;
                                                    analyticsDataCopyWithModifiedValue = null;
                                                }
                                                UIType uITypeO4 = bVarA.a().o();
                                                analyticsData3 = analyticsData5;
                                                str = str3;
                                                String string11 = Facet.b(facetA, false, 2015).toString();
                                                arrayList8 = arrayList7;
                                                eVar2 = eVar;
                                                arrayList9 = arrayList6;
                                                bVarV = iVar.v(dVar, eVar2, uITypeO4, string11, i8, analyticsDataCopyWithModifiedValue);
                                                if (z14) {
                                                    arrayList9.add(bVarV);
                                                } else {
                                                    arrayList8.add(bVarV);
                                                }
                                            } else {
                                                if (z8) {
                                                    str2 = str8;
                                                    analyticsDataCopyWithModifiedValue = null;
                                                    analyticsData5 = analyticsData3;
                                                    str3 = str;
                                                } else if (analyticsData3 != null) {
                                                    String strK9 = eVar.k();
                                                    String title7 = facetA.getTitle();
                                                    strK9.getClass();
                                                    title7.getClass();
                                                    JsonObject jsonObject7 = new JsonObject();
                                                    jsonObject7.addProperty(str8, strK9);
                                                    str2 = str8;
                                                    str3 = str;
                                                    jsonObject7.addProperty(str3, title7);
                                                    string = jsonObject7.toString();
                                                    string.getClass();
                                                    analyticsData5 = analyticsData3;
                                                    analyticsDataCopyWithModifiedValue = analyticsData5.copyWithModifiedValue(string);
                                                } else {
                                                    str2 = str8;
                                                    analyticsData5 = analyticsData3;
                                                    str3 = str;
                                                    analyticsDataCopyWithModifiedValue = null;
                                                }
                                                UIType uITypeO5 = bVarA.a().o();
                                                analyticsData3 = analyticsData5;
                                                str = str3;
                                                String string12 = Facet.b(facetA, false, 2015).toString();
                                                arrayList8 = arrayList7;
                                                eVar2 = eVar;
                                                arrayList9 = arrayList6;
                                                bVarV = iVar.v(dVar, eVar2, uITypeO5, string12, i8, analyticsDataCopyWithModifiedValue);
                                                if (z14) {
                                                    arrayList9.add(bVarV);
                                                } else {
                                                    arrayList8.add(bVarV);
                                                }
                                            }
                                            i7 = i16;
                                        }
                                        str8 = str2;
                                        arrayList6 = arrayList9;
                                        eVar = eVar2;
                                        it5 = it110;
                                        arrayList7 = arrayList8;
                                        mapO = mapO;
                                    }
                                }
                                str8 = str8;
                                arrayList6 = arrayList6;
                                arrayList7 = arrayList7;
                                i6 = i8;
                                mapO = mapO;
                            }
                            map2 = mapO;
                            listJ0 = CollectionsKt.j0(arrayList7, arrayList6);
                        }
                        List list4 = listJ0;
                        if (z8) {
                            cVar = new in.swiggy.android.accounts.components.ui.header.c(bVar, 16);
                        } else {
                            cVar = null;
                        }
                        eVar3 = bVar.f31515f;
                        if (z28) {
                            eVar4 = eVar3;
                        } else {
                            eVar4 = null;
                        }
                        if (gVar2 != null) {
                            cVar2 = new io.ktor.client.plugins.api.c(gVar2, kVar2.c());
                        } else {
                            cVar2 = null;
                        }
                        kVar = new androidx.camera.core.imagecapture.k(strC2, list4, cVar, cVar2, eVar4);
                    } else {
                        map2 = mapO;
                        kVar = null;
                    }
                }
                return new i0(h0Var2, cVar4, kVar, map2, z29);
            }
            next3 = it4.next();
            i9 = i5;
            i10 = i4 + 1;
            if (i4 >= 0) {
                a0.p();
                throw null;
            }
            eVar7 = (in.swiggy.android.tejas.feature.listing.facets.model.e) next3;
            z15 = z9;
            z16 = zO2;
            if (eVar7.w() == FacetViewType.VIEW_TYPE_OVERLAY) {
                linkedHashMap = linkedHashMap;
                z10 = z10;
                kVar5 = kVar5;
                i11 = i10;
                if (eVar7.w() != FacetViewType.VIEW_TYPE_FLATTENED) {
                    it8 = eVar7.e().iterator();
                    boolean z34 = z15;
                    i5 = i9;
                    while (it8.hasNext()) {
                        dVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.d) it8.next();
                        facetA2 = dVar2.a();
                        if (!bVarA.a().p()) {
                            if (i5 >= i3) {
                            }
                            int i17 = i5 + 1;
                            if (facetA2.getSelected()) {
                                z17 = z10;
                            } else {
                                z17 = z10;
                            }
                            if (facetA2.getSelected()) {
                                z18 = false;
                            } else {
                                z18 = false;
                            }
                            eVar8 = eVar7;
                            String str12 = "facet_" + eVar7.j() + "_" + Facet.b(facetA2, false, 2015);
                            linkedHashMap7.put(str12, f(facetA2));
                            if (z8) {
                                analyticsDataCopyWithModifiedValue2 = null;
                            } else {
                                String strK10 = eVar8.k();
                                String title8 = facetA2.getTitle();
                                strK10.getClass();
                                title8.getClass();
                                JsonObject jsonObject8 = new JsonObject();
                                jsonObject8.addProperty("facetName", strK10);
                                jsonObject8.addProperty(str9, title8);
                                string2 = jsonObject8.toString();
                                string2.getClass();
                                analyticsDataCopyWithModifiedValue2 = analyticsDataCopy$default.copyWithModifiedValue(string2);
                            }
                            LinkedHashMap linkedHashMap19 = linkedHashMap8;
                            String strJ6 = eVar8.j();
                            contextMetadata2 = bVarA.getContextMetadata();
                            if (contextMetadata2 != null) {
                                highPriorityMetaData2 = contextMetadata2.getHighPriorityMetaData();
                            } else {
                                highPriorityMetaData2 = null;
                            }
                            linkedHashMap4 = linkedHashMap7;
                            linkedHashMap5 = linkedHashMap19;
                            linkedHashMap6 = linkedHashMap2;
                            linkedHashMap6.put(str12, new c(dVar2, strJ6, i11, analyticsDataCopyWithModifiedValue2, highPriorityMetaData2, bVar.f31511a, z30));
                            String title9 = facetA2.getTitle();
                            String string13 = Facet.b(facetA2, false, 2015).toString();
                            String strJ7 = eVar8.j();
                            String id2 = facetA2.getId();
                            boolean selected2 = facetA2.getSelected();
                            DiscoveryFacetChipType discoveryFacetChipType7 = DiscoveryFacetChipType.InlineFacet;
                            if (eVar8.r() == FacetSelectionType.SINGLE_SELECT) {
                                discoveryFacetSelectionType = DiscoveryFacetSelectionType.SingleSelect;
                            } else {
                                discoveryFacetSelectionType = DiscoveryFacetSelectionType.MultiSelect;
                            }
                            DiscoveryFacetSelectionType discoveryFacetSelectionType6 = discoveryFacetSelectionType;
                            if (bVarA.a().o() == UIType.SWIGGY_AI) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            strI = eVar8.i();
                            if (strI != null) {
                                z20 = false;
                            } else {
                                z20 = false;
                            }
                            strL = eVar8.l();
                            if (strL == null) {
                                str6 = null;
                            } else {
                                str6 = null;
                            }
                            String strH2 = eVar8.h();
                            String strS2 = eVar8.s();
                            if (z18) {
                                z21 = false;
                            } else {
                                z21 = false;
                            }
                            String str13 = "text_color_high_emphasis";
                            if (z20) {
                                textColorG = null;
                            } else {
                                textColorG = null;
                            }
                            if (z20) {
                                textColorG2 = null;
                            } else {
                                textColorG2 = null;
                            }
                            in.swiggy.android.widget.discovery.facets.compose.kit.e eVar11 = new in.swiggy.android.widget.discovery.facets.compose.kit.e(null, null, null, null, str6, strH2, strS2, null, null, z21, false, textColorG, textColorG2, 1423);
                            if (z18) {
                                fVarC = null;
                            } else {
                                fVarC = null;
                            }
                            arrayList15.add(new in.swiggy.android.widget.discovery.facets.compose.kit.b(str12, title9, strJ7, id2, null, selected2, false, null, discoveryFacetSelectionType6, discoveryFacetChipType7, null, z19, null, null, null, null, false, eVar11, null, null, null, null, false, fVarC, string13, 16510160));
                            i5 = i17;
                            z10 = z17;
                        } else {
                            if (i5 >= i3) {
                            }
                            int i18 = i5 + 1;
                            if (facetA2.getSelected()) {
                                z17 = z10;
                            } else {
                                z17 = z10;
                            }
                            if (facetA2.getSelected()) {
                                z18 = false;
                            } else {
                                z18 = false;
                            }
                            eVar8 = eVar7;
                            String str14 = "facet_" + eVar7.j() + "_" + Facet.b(facetA2, false, 2015);
                            linkedHashMap7.put(str14, f(facetA2));
                            if (z8) {
                                analyticsDataCopyWithModifiedValue2 = null;
                            } else {
                                String strK11 = eVar8.k();
                                String title10 = facetA2.getTitle();
                                strK11.getClass();
                                title10.getClass();
                                JsonObject jsonObject9 = new JsonObject();
                                jsonObject9.addProperty("facetName", strK11);
                                jsonObject9.addProperty(str9, title10);
                                string2 = jsonObject9.toString();
                                string2.getClass();
                                analyticsDataCopyWithModifiedValue2 = analyticsDataCopy$default.copyWithModifiedValue(string2);
                            }
                            LinkedHashMap linkedHashMap110 = linkedHashMap8;
                            String strJ8 = eVar8.j();
                            contextMetadata2 = bVarA.getContextMetadata();
                            if (contextMetadata2 != null) {
                                highPriorityMetaData2 = contextMetadata2.getHighPriorityMetaData();
                            } else {
                                highPriorityMetaData2 = null;
                            }
                            linkedHashMap4 = linkedHashMap7;
                            linkedHashMap5 = linkedHashMap110;
                            linkedHashMap6 = linkedHashMap2;
                            linkedHashMap6.put(str14, new c(dVar2, strJ8, i11, analyticsDataCopyWithModifiedValue2, highPriorityMetaData2, bVar.f31511a, z30));
                            String title11 = facetA2.getTitle();
                            String string14 = Facet.b(facetA2, false, 2015).toString();
                            String strJ9 = eVar8.j();
                            String id3 = facetA2.getId();
                            boolean selected3 = facetA2.getSelected();
                            DiscoveryFacetChipType discoveryFacetChipType8 = DiscoveryFacetChipType.InlineFacet;
                            if (eVar8.r() == FacetSelectionType.SINGLE_SELECT) {
                                discoveryFacetSelectionType = DiscoveryFacetSelectionType.SingleSelect;
                            } else {
                                discoveryFacetSelectionType = DiscoveryFacetSelectionType.MultiSelect;
                            }
                            DiscoveryFacetSelectionType discoveryFacetSelectionType7 = discoveryFacetSelectionType;
                            if (bVarA.a().o() == UIType.SWIGGY_AI) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            strI = eVar8.i();
                            if (strI != null) {
                                z20 = false;
                            } else {
                                z20 = false;
                            }
                            strL = eVar8.l();
                            if (strL == null) {
                                str6 = null;
                            } else {
                                str6 = null;
                            }
                            String strH3 = eVar8.h();
                            String strS3 = eVar8.s();
                            if (z18) {
                                z21 = false;
                            } else {
                                z21 = false;
                            }
                            String str15 = "text_color_high_emphasis";
                            if (z20) {
                                textColorG = null;
                            } else {
                                textColorG = null;
                            }
                            if (z20) {
                                textColorG2 = null;
                            } else {
                                textColorG2 = null;
                            }
                            in.swiggy.android.widget.discovery.facets.compose.kit.e eVar12 = new in.swiggy.android.widget.discovery.facets.compose.kit.e(null, null, null, null, str6, strH3, strS3, null, null, z21, false, textColorG, textColorG2, 1423);
                            if (z18) {
                                fVarC = null;
                            } else {
                                fVarC = null;
                            }
                            arrayList15.add(new in.swiggy.android.widget.discovery.facets.compose.kit.b(str14, title11, strJ9, id3, null, selected3, false, null, discoveryFacetSelectionType7, discoveryFacetChipType8, null, z19, null, null, null, null, false, eVar12, null, null, null, null, false, fVarC, string14, 16510160));
                            i5 = i18;
                            z10 = z17;
                        }
                        linkedHashMap2 = linkedHashMap6;
                        arrayList15 = arrayList15;
                        linkedHashMap7 = linkedHashMap4;
                        eVar7 = eVar8;
                        it8 = it8;
                        linkedHashMap8 = linkedHashMap5;
                        str9 = str9;
                    }
                    z9 = z34;
                }
                it3 = it4;
                linkedHashMap2 = linkedHashMap2;
                arrayList15 = arrayList15;
                linkedHashMap7 = linkedHashMap7;
                z10 = z10;
                zO2 = z16;
                linkedHashMap = linkedHashMap;
                kVar5 = kVar5;
                linkedHashMap8 = linkedHashMap8;
                i4 = i11;
                str9 = str9;
            } else if (z16) {
                if (analyticsDataCopy$default != null) {
                    analyticsDataCopy$default.setPosition(Integer.valueOf(i4));
                }
                if (analyticsDataCopy$default != null) {
                    analyticsDataCopyWithModifiedValue3 = analyticsDataCopy$default.copyWithModifiedValue(in.swiggy.android.utils.c.d(14, kVar5.getString(in.swiggy.android.filters.h.filter), null));
                } else {
                    analyticsDataCopyWithModifiedValue3 = null;
                }
                kVar3 = bVar.f31516g;
                kVar4 = (in.swiggy.android.mvvm.services.k) kVar3.f1365c;
                if (eVar7.e().isEmpty()) {
                    i11 = i10;
                    uVar = null;
                } else {
                    List listE4 = eVar7.e();
                    arrayList12 = new ArrayList(b0.q(listE4, 10));
                    it9 = listE4.iterator();
                    while (it9.hasNext()) {
                        dVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.d) it9.next();
                        Iterator it111 = it9;
                        int i19 = i10;
                        Facet facetB2 = Facet.b(dVar3.a(), false, 2047);
                        analyticsData6 = dVar3.getAnalyticsData();
                        if (analyticsData6 != null) {
                            analyticsData7 = dVar3.getAnalyticsData();
                            if (analyticsData7 != null) {
                                mapO3 = null;
                            } else {
                                mapO3 = null;
                            }
                            analyticsDataCopy$default3 = AnalyticsData.copy$default(analyticsData6, null, null, null, null, null, null, null, mapO3, 127, null);
                        } else {
                            analyticsDataCopy$default3 = null;
                        }
                        arrayList12.add(new in.swiggy.android.tejas.feature.listing.facets.model.d(facetB2, analyticsDataCopy$default3, dVar3.getWidgetId()));
                        it9 = it111;
                        i10 = i19;
                    }
                    i11 = i10;
                    if (analyticsDataCopyWithModifiedValue3 != null) {
                        extraData = analyticsDataCopyWithModifiedValue3.getExtraData();
                        if (extraData != null) {
                            mapO2 = p0.o(extraData);
                        } else {
                            mapO2 = null;
                        }
                        analyticsDataCopy$default2 = AnalyticsData.copy$default(analyticsDataCopyWithModifiedValue3, null, null, null, null, null, null, null, mapO2, 127, null);
                    } else {
                        analyticsDataCopy$default2 = null;
                    }
                    if (arrayList12.isEmpty()) {
                        z22 = false;
                        break;
                    }
                    it10 = arrayList12.iterator();
                    while (true) {
                        if (it10.hasNext()) {
                            z22 = false;
                            break;
                        }
                        if (((in.swiggy.android.tejas.feature.listing.facets.model.d) it10.next()).a().getSelected()) {
                            z22 = true;
                            break;
                        }
                    }
                    HashMap mapE2 = p0.e(new Pair("id", eVar7.j()));
                    strF = z22 ? null : null;
                    String strJ10 = eVar7.j();
                    String strJ11 = eVar7.j();
                    String strJ12 = eVar7.j();
                    String strK12 = eVar7.k();
                    DiscoveryFacetChipType discoveryFacetChipType9 = DiscoveryFacetChipType.Dropdown;
                    DiscoveryFacetSelectionType discoveryFacetSelectionType8 = DiscoveryFacetSelectionType.SingleSelect;
                    arrayList13 = new ArrayList(b0.q(arrayList12, 10));
                    while (r9.hasNext()) {
                        arrayList13.add(new in.swiggy.android.widget.discovery.facets.compose.kit.c(dVar4.a().getId(), dVar4.a().getTitle(), dVar4.a().getSelected(), false, (String) null, (in.swiggy.android.widget.discovery.facets.compose.kit.a) null, 120));
                    }
                    in.swiggy.android.widget.discovery.facets.compose.kit.b bVar6 = new in.swiggy.android.widget.discovery.facets.compose.kit.b(strJ10, strK12, strJ12, null, null, z22, false, null, discoveryFacetSelectionType8, discoveryFacetChipType9, null, false, null, arrayList13, kVar4.getString(in.swiggy.android.filters.h.clearall), null, false, new in.swiggy.android.widget.discovery.facets.compose.kit.e(null, null, strF, null, null, null, null, null, null, false, false, null, null, 8187), null, null, null, null, false, null, strJ11, 33242328);
                    in.swiggy.android.dls.imageloading.a aVar6 = (in.swiggy.android.dls.imageloading.a) kVar3.f1368f;
                    strU = eVar7.u();
                    if (strU == null) {
                        strU = "";
                    }
                    uVar = new u(bVar6, aVar6, strU, new androidx.navigation.p0(12, analyticsDataCopy$default2, kVar3), new o(z22, analyticsDataCopy$default2, arrayList12, kVar3, 7), new in.swiggy.android.accounts.components.ui.screen.i(1, arrayList12, analyticsDataCopy$default2, kVar3), new in.swiggy.android.accounts.components.ui.header.f(13), new s(9, kVar3, arrayList12), new androidx.navigation.p0(13, kVar3, eVar7), new coil3.disk.a(kVar3, 23));
                }
                if (uVar != null) {
                    in.swiggy.android.widget.discovery.facets.compose.kit.b bVar7 = uVar.f36837a;
                    arrayList15.add(bVar7);
                    linkedHashMap8.put(bVar7.f70641a, uVar);
                }
            } else {
                linkedHashMap = linkedHashMap;
                z10 = z10;
                kVar5 = kVar5;
                i11 = i10;
            }
            z9 = z15;
            i5 = i9;
            it3 = it4;
            linkedHashMap2 = linkedHashMap2;
            arrayList15 = arrayList15;
            linkedHashMap7 = linkedHashMap7;
            z10 = z10;
            zO2 = z16;
            linkedHashMap = linkedHashMap;
            kVar5 = kVar5;
            linkedHashMap8 = linkedHashMap8;
            i4 = i11;
            str9 = str9;
        }
    }

    public static in.swiggy.android.compose.search.result.filters.a0 f(Facet facet) {
        SearchResultFacetType searchResultFacetType;
        String id = facet.getId();
        String value = facet.getValue();
        String title = facet.getTitle();
        String operator = facet.getOperator();
        String subtitle = facet.getSubtitle();
        boolean selected = facet.getSelected();
        boolean openFilter = facet.getOpenFilter();
        int i2 = a.f31509a[facet.getFacetType().ordinal()];
        if (i2 == 1) {
            searchResultFacetType = SearchResultFacetType.Fixed;
        } else {
            if (i2 != 2) {
                p.j();
                return null;
            }
            searchResultFacetType = SearchResultFacetType.Quick;
        }
        return new in.swiggy.android.compose.search.result.filters.a0(id, value, title, operator, subtitle, selected, openFilter, searchResultFacetType, facet.getIcon(), facet.getSelectedIcon(), facet.getRanking());
    }

    public final in.swiggy.android.dls.compose.filterchip.model.f c(String str, boolean z) {
        in.swiggy.android.commonsui.utils.dls.j jVar = this.f31513d;
        return new in.swiggy.android.dls.compose.filterchip.model.f(str, z ? in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Food, null, null, false, false, 1022) : in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, null, null, false, false, 511), new in.swiggy.android.analytics.thirdparty.moengage.a(24), 52);
    }

    public final i0 e(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, in.swiggy.android.searchresults.analytics.b bVar2, boolean z) {
        in.swiggy.android.tejas.feature.listing.facets.model.b bVarA = a(bVar);
        AnalyticsData analyticsDataK = bVarA.a().k();
        if (analyticsDataK == null) {
            analyticsDataK = bVarA.getAnalyticsData();
        }
        AnalyticsData analyticsData = analyticsDataK;
        bVar2.b(bVarA);
        return d(this, bVarA, analyticsData, false, z, false, false, null, bVar.a().o() == UIType.SWIGGY_AI, 234);
    }
}
