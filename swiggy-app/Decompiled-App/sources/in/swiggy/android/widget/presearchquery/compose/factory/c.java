package in.swiggy.android.widget.presearchquery.compose.factory;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.widget.presearchquery.compose.PreSearchQueryIconTint;
import in.swiggy.android.widget.presearchquery.compose.PreSearchQueryLocalIcon;
import in.swiggy.android.widget.presearchquery.compose.PreSearchQueryPresentation;
import in.swiggy.android.widget.presearchquery.compose.PreSearchQueryTitleStyle;
import in.swiggy.android.widget.presearchquery.compose.PreSearchQueryWidgetBackground;
import in.swiggy.android.widget.presearchquery.compose.PreSearchQueryWidgetKind;
import in.swiggy.android.widget.presearchquery.compose.d0;
import in.swiggy.android.widget.presearchquery.compose.m;
import in.swiggy.android.widget.presearchquery.compose.n;
import in.swiggy.android.widget.presearchquery.compose.o;
import in.swiggy.android.widget.presearchquery.compose.p;
import in.swiggy.android.widget.presearchquery.compose.r;
import in.swiggy.android.widget.presearchquery.compose.s;
import in.swiggy.android.widget.presearchquery.compose.t;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class c {
    public static final AtomicLong q = new AtomicLong(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.presearchquery.model.b f76180a;
    public final PreSearchQueryPresentation b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PreSearchQueryWidgetKind f76181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f76182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f76184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f76185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f76186h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f76187i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f76188j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f76189k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f76190l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f76191m;
    public boolean n;
    public final q0 o;
    public final q0 p;

    /* JADX WARN: Code duplicated, block: B:103:0x0224  */
    /* JADX WARN: Code duplicated, block: B:104:0x0227  */
    /* JADX WARN: Code duplicated, block: B:108:0x0235  */
    /* JADX WARN: Code duplicated, block: B:116:0x0257  */
    /* JADX WARN: Code duplicated, block: B:124:0x026f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0298  */
    /* JADX WARN: Code duplicated, block: B:160:0x033d  */
    /* JADX WARN: Code duplicated, block: B:162:0x0341  */
    /* JADX WARN: Code duplicated, block: B:275:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:285:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:325:0x0220 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:83:0x01da  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:94:0x0216  */
    /* JADX WARN: Code duplicated, block: B:96:0x0219  */
    /* JADX WARN: Code duplicated, block: B:98:0x021c  */
    /* JADX WARN: Multi-variable type inference failed */
    public c(in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar, PreSearchQueryPresentation preSearchQueryPresentation, PreSearchQueryWidgetKind preSearchQueryWidgetKind, boolean z, g gVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.listingkit.interfaces.k kVar, boolean z2, Function0 function0, int i2, Function0 function1, Function0 function2) {
        o oVar;
        int i3;
        PreSearchQueryTitleStyle preSearchQueryTitleStyle;
        int i4;
        boolean zBooleanValue;
        float f2;
        float f3;
        Integer numValueOf;
        p pVar;
        List list;
        boolean z3;
        String string;
        AnalyticsData analyticsDataCopyWithExtraParams;
        Iterator it;
        String iconId;
        PreSearchQueryLocalIcon preSearchQueryLocalIcon;
        m jVar;
        in.swiggy.android.widget.presearchquery.compose.i iVar;
        CTA cta;
        String link;
        in.swiggy.android.analytics.attribution.b bVar2;
        String str;
        String str2;
        Map<String, String> extraData;
        String str3;
        Map<String, String> extraData2;
        String str4;
        int i5;
        String str5;
        String requestId;
        int i6 = gVar.f76195a;
        h hVar = gVar.f76198e;
        preSearchQueryPresentation.getClass();
        aVar.getClass();
        function0.getClass();
        function2.getClass();
        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar3 = bVar;
        this.f76180a = bVar3;
        this.b = preSearchQueryPresentation;
        this.f76181c = preSearchQueryWidgetKind;
        this.f76182d = z;
        this.f76183e = aVar;
        this.f76184f = kVar;
        this.f76185g = z2;
        this.f76186h = function0;
        this.f76187i = i2;
        this.f76188j = function1;
        this.f76189k = function2;
        this.f76190l = new LinkedHashMap();
        this.f76191m = q.incrementAndGet();
        List listE = bVar3.a().e();
        ArrayList arrayList = new ArrayList(b0.q(listE, 10));
        Iterator it2 = listE.iterator();
        int i7 = 0;
        while (true) {
            String str6 = null;
            if (!it2.hasNext()) {
                int i8 = i6;
                if (preSearchQueryWidgetKind == PreSearchQueryWidgetKind.TRENDING) {
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    arrayList = new ArrayList();
                    while (!arrayList2.isEmpty()) {
                        int i9 = gVar.f76196c;
                        if (i9 <= 0) {
                            list = EmptyList.f87280a;
                        } else {
                            ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
                            Iterator it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add(Integer.valueOf((preSearchQueryWidgetKind == PreSearchQueryWidgetKind.RECENT ? 11 : 10) + 39 + (preSearchQueryPresentation == PreSearchQueryPresentation.V2 ? 4 : 6) + 3 + ((Number) ((PreSearchQueryRuntimeFactory$create$1) gVar.f76199f).invoke(((a) it3.next()).f76176a.b, preSearchQueryPresentation)).intValue()));
                            }
                            int size = arrayList2.size() + 1;
                            boolean[][] zArr = new boolean[size][];
                            for (int i10 = 0; i10 < size; i10++) {
                                zArr[i10] = new boolean[i9 + 1];
                            }
                            int size2 = arrayList2.size();
                            if (size2 >= 0) {
                                int i11 = 0;
                                while (true) {
                                    if (i9 >= 0) {
                                        int i12 = 0;
                                        while (true) {
                                            boolean[] zArr2 = zArr[i11];
                                            if (i12 == 0) {
                                                z3 = true;
                                            } else if (i11 == 0) {
                                                z3 = false;
                                            } else {
                                                int i13 = i11 - 1;
                                                if (((Number) arrayList3.get(i13)).intValue() > i12) {
                                                    z3 = zArr[i13][i12];
                                                } else if (zArr[i13][i12 - ((Number) arrayList3.get(i13)).intValue()] || zArr[i13][i12]) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                            }
                                            zArr2[i12] = z3;
                                            if (i12 == i9) {
                                                break;
                                            } else {
                                                i12++;
                                            }
                                        }
                                    }
                                    if (i11 == size2) {
                                        break;
                                    } else {
                                        i11++;
                                    }
                                }
                            }
                            while (i9 > 0 && !zArr[arrayList2.size()][i9]) {
                                i9--;
                            }
                            ArrayList arrayList4 = new ArrayList();
                            int size3 = arrayList2.size();
                            int i14 = 1;
                            if (1 <= size3) {
                                int iIntValue = i9;
                                int i15 = 1;
                                while (true) {
                                    int size4 = arrayList2.size() - i15;
                                    if (iIntValue >= ((Number) arrayList3.get(size4)).intValue() && zArr[(arrayList2.size() + i14) - i15][iIntValue - ((Number) arrayList3.get(size4)).intValue()]) {
                                        arrayList4.add(arrayList2.get(size4));
                                        iIntValue -= ((Number) arrayList3.get(size4)).intValue();
                                    }
                                    if (i15 == size3) {
                                        break;
                                    }
                                    i15++;
                                    i14 = 1;
                                }
                            }
                            list = arrayList4;
                        }
                        if (list.isEmpty()) {
                            arrayList.addAll(arrayList2);
                            break;
                        } else {
                            arrayList.addAll(list);
                            arrayList2.removeAll(CollectionsKt.I0(list));
                        }
                    }
                }
                LinkedHashMap linkedHashMap = this.f76190l;
                int iA = o0.a(b0.q(arrayList, 10));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA < 16 ? 16 : iA);
                for (Object obj : arrayList) {
                    linkedHashMap2.put(((a) obj).f76176a.f76223a, obj);
                }
                linkedHashMap.putAll(linkedHashMap2);
                boolean zM = bVar.a().m();
                String strD = bVar.a().d();
                PreSearchQueryPresentation preSearchQueryPresentation2 = this.b;
                if (preSearchQueryWidgetKind == PreSearchQueryWidgetKind.IDEAS_FOR_YOU || (preSearchQueryWidgetKind == PreSearchQueryWidgetKind.RECENT && z)) {
                    String strK = bVar.a().k();
                    strK.getClass();
                    i3 = 0;
                    p[] pVarArr = {new p(strK, false)};
                    kotlinx.collections.immutable.implementations.immutableList.g gVar2 = kotlinx.collections.immutable.implementations.immutableList.g.b;
                    List listAsList = Arrays.asList(pVarArr);
                    listAsList.getClass();
                    oVar = new o(gVar2.a(listAsList));
                } else {
                    if (preSearchQueryPresentation2 == PreSearchQueryPresentation.V1) {
                        String strK2 = bVar.a().k();
                        strK2.getClass();
                        p[] pVarArr2 = {new p(strK2, false)};
                        kotlinx.collections.immutable.implementations.immutableList.g gVar3 = kotlinx.collections.immutable.implementations.immutableList.g.b;
                        List listAsList2 = Arrays.asList(pVarArr2);
                        listAsList2.getClass();
                        oVar = new o(gVar3.a(listAsList2));
                    } else {
                        ArrayList<in.swiggy.android.tejas.feature.listing.removefilter.model.h> arrayListC = in.swiggy.android.tejas.utils.g.c(in.swiggy.android.tejas.utils.g.INSTANCE, bVar.a().k(), "{{", "}}");
                        ArrayList arrayList5 = new ArrayList();
                        for (in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar2 : arrayListC) {
                            if (hVar2 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                                String upperCase = ((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar2).a().toUpperCase(Locale.ROOT);
                                upperCase.getClass();
                                pVar = new p(upperCase, false);
                            } else if (hVar2 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                                String upperCase2 = ((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar2).a().toUpperCase(Locale.ROOT);
                                upperCase2.getClass();
                                pVar = new p(upperCase2, true);
                            } else {
                                pVar = null;
                            }
                            if (pVar != null) {
                                arrayList5.add(pVar);
                            }
                        }
                        oVar = new o(org.slf4j.helpers.g.j0(arrayList5));
                    }
                    i3 = 0;
                }
                o oVar2 = oVar;
                String str7 = preSearchQueryPresentation == PreSearchQueryPresentation.V2 ? (String) gVar.f76201h.invoke(bVar.a().k()) : null;
                int i16 = b.f76179a[preSearchQueryPresentation.ordinal()];
                if (i16 == 1) {
                    preSearchQueryTitleStyle = PreSearchQueryTitleStyle.V1;
                } else {
                    if (i16 != 2) {
                        androidx.work.impl.model.p.j();
                        throw null;
                    }
                    preSearchQueryTitleStyle = PreSearchQueryTitleStyle.V2_ALL_CAPS;
                }
                PreSearchQueryTitleStyle preSearchQueryTitleStyle2 = preSearchQueryTitleStyle;
                ArrayList arrayList6 = new ArrayList(b0.q(arrayList, 10));
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    arrayList6.add(((a) it4.next()).f76176a);
                }
                kotlinx.collections.immutable.b bVarJ0 = org.slf4j.helpers.g.j0(arrayList6);
                boolean z4 = this.f76182d;
                int[] iArr = b.b;
                int i17 = iArr[preSearchQueryWidgetKind.ordinal()];
                if (i17 != 1) {
                    i4 = (i17 == 2 && z) ? 2 : i8;
                } else {
                    int i18 = bVar.a().i();
                    i4 = i18 < 1 ? 1 : i18;
                }
                int i19 = z ? arrayList.size() >= gVar.f76197d / 2 ? 2 : 1 : i3;
                boolean z5 = !arrayList.isEmpty();
                Boolean bool = gVar.f76202i;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    int i20 = iArr[preSearchQueryWidgetKind.ordinal()];
                    if (i20 == 1) {
                        zBooleanValue = i3;
                    } else if (i20 != 2) {
                        if (i20 != 3) {
                            if (i20 != 4) {
                                androidx.work.impl.model.p.j();
                                throw null;
                            }
                            zBooleanValue = 1;
                        } else {
                            zBooleanValue = i3;
                        }
                    } else if (zM) {
                        zBooleanValue = i3;
                    } else {
                        zBooleanValue = 1;
                    }
                }
                PreSearchQueryPresentation preSearchQueryPresentation3 = PreSearchQueryPresentation.V2;
                boolean z6 = (preSearchQueryPresentation == preSearchQueryPresentation3 && zM) ? 1 : i3;
                PreSearchQueryPresentation preSearchQueryPresentation4 = PreSearchQueryPresentation.V1;
                float f4 = 24.0f;
                if (preSearchQueryPresentation != preSearchQueryPresentation4) {
                    if (zM) {
                        f2 = 12.0f;
                    } else if (this.f76185g) {
                        f2 = 8.0f;
                    } else {
                        f3 = 24.0f;
                    }
                    f3 = f2;
                } else {
                    f3 = 24.0f;
                }
                if (preSearchQueryPresentation == preSearchQueryPresentation4) {
                    f4 = 28.0f;
                } else if (zM) {
                    f4 = 16.0f;
                }
                float f5 = f4;
                PreSearchQueryWidgetBackground preSearchQueryWidgetBackground = (preSearchQueryPresentation == preSearchQueryPresentation3 && zM) ? PreSearchQueryWidgetBackground.REMOVAL : PreSearchQueryWidgetBackground.DEFAULT;
                PreSearchQueryWidgetKind preSearchQueryWidgetKind2 = PreSearchQueryWidgetKind.IDEAS_FOR_YOU;
                if (preSearchQueryWidgetKind == preSearchQueryWidgetKind2) {
                    int i21 = bVar.a().i();
                    numValueOf = Integer.valueOf(i21 < 1 ? 1 : i21);
                } else {
                    numValueOf = null;
                }
                if (preSearchQueryWidgetKind == preSearchQueryWidgetKind2 && (strF = bVar.a().f()) != null) {
                    String strF = StringsKt.T(strF) ? null : strF;
                    if (strF != null) {
                        str6 = (String) hVar.invoke(strF, 16);
                    }
                }
                q0 q0VarA = kotlinx.coroutines.flow.i.a(new d0(strD, preSearchQueryPresentation2, oVar2, str7, preSearchQueryTitleStyle2, bVarJ0, i4, i19, z4, z5, zBooleanValue, z6, f3, f5, preSearchQueryWidgetBackground, numValueOf, str6, null, this.f76191m));
                this.o = q0VarA;
                this.p = q0VarA;
                return;
            }
            Object next = it2.next();
            int i22 = i7 + 1;
            if (i7 < 0) {
                a0.p();
                throw null;
            }
            PreSearchQueryItem preSearchQueryItem = (PreSearchQueryItem) next;
            AnalyticsData analytics = preSearchQueryItem.getAnalytics();
            String context = analytics != null ? analytics.getContext() : null;
            String strM = "";
            try {
                JSONObject jSONObject = new JSONObject(context == null ? "" : context);
                string = jSONObject.has("trackingId") ? jSONObject.getString("trackingId") : null;
            } catch (JSONException e2) {
                w.l("SearchUtils", e2);
            }
            string = string == null ? androidx.compose.ui.unit.a.g() : string;
            AnalyticsData analytics2 = preSearchQueryItem.getAnalytics();
            if (analytics2 != null) {
                AnalyticsData analyticsDataCopyWithModifiedScreenName = new AnalyticsData(analytics2.getScreenName(), analytics2.getValue(), analytics2.getContext(), analytics2.getImpressionObjectName(), analytics2.getClickObjectName(), Integer.valueOf(i7), analytics2.getAttributionContext(), null, 128, null).copyWithModifiedScreenName("presearch");
                RequestContextMetadata contextMetadata = bVar3.getContextMetadata();
                analyticsDataCopyWithExtraParams = analyticsDataCopyWithModifiedScreenName.copyWithExtraParams((contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) ? "null" : requestId, bVar3.getWidgetId());
            } else {
                analyticsDataCopyWithExtraParams = null;
            }
            String query = preSearchQueryItem.getQuery();
            Integer maxCharLimit = preSearchQueryItem.getMaxCharLimit();
            int i23 = preSearchQueryWidgetKind == PreSearchQueryWidgetKind.IDEAS_FOR_YOU ? Integer.MAX_VALUE : gVar.b;
            if (maxCharLimit == null || maxCharLimit.intValue() <= 0) {
                maxCharLimit = null;
            }
            if (maxCharLimit != null) {
                it = it2;
                if (query.length() > maxCharLimit.intValue()) {
                    query = kotlin.text.b0.I(maxCharLimit.intValue(), query).concat("…");
                }
                String strI = androidx.compose.ui.unit.a.i(i7, bVar.a().d(), ":api:");
                String query2 = preSearchQueryItem.getQuery();
                PreSearchQueryWidgetKind preSearchQueryWidgetKind3 = this.f76181c;
                iconId = preSearchQueryItem.getIconId();
                if (iconId != null || StringsKt.T(iconId)) {
                    if (preSearchQueryWidgetKind == PreSearchQueryWidgetKind.TRENDING) {
                        preSearchQueryLocalIcon = PreSearchQueryLocalIcon.TRENDING;
                    } else {
                        preSearchQueryLocalIcon = PreSearchQueryLocalIcon.RECENT;
                    }
                    jVar = new in.swiggy.android.widget.presearchquery.compose.j(preSearchQueryLocalIcon, PreSearchQueryIconTint.SLATE_45);
                } else {
                    jVar = new in.swiggy.android.widget.presearchquery.compose.l((String) hVar.invoke(iconId, Integer.valueOf(preSearchQueryPresentation == PreSearchQueryPresentation.V1 ? 15 : 20)), preSearchQueryPresentation == PreSearchQueryPresentation.V2 ? PreSearchQueryIconTint.SLATE_ALPHA_45 : PreSearchQueryIconTint.NONE);
                }
                m mVar = jVar;
                if (preSearchQueryPresentation == PreSearchQueryPresentation.V2) {
                    iVar = (in.swiggy.android.widget.presearchquery.compose.i) gVar.f76200g.invoke(preSearchQueryWidgetKind, query);
                } else {
                    iVar = null;
                }
                n nVar = new n(strI, query, query2, preSearchQueryWidgetKind3, mVar, iVar);
                cta = preSearchQueryItem.getCta();
                if (cta != null) {
                    link = cta.getLink();
                } else {
                    link = null;
                }
                if (link != null && link.length() != 0) {
                    String strConcat = link.concat((StringsKt.K(link, "?", false) ? "&" : "?") + "randomTrackingId=" + string);
                    i5 = b.b[preSearchQueryWidgetKind.ordinal()];
                    str5 = "FREQUENT_SEARCH";
                    if (i5 != 1) {
                        if (i5 != 2) {
                            str5 = "STORED_SEARCH";
                        } else if (i5 != 3) {
                            str5 = "TRENDING_SEARCH";
                        } else if (i5 != 4) {
                            androidx.work.impl.model.p.j();
                            throw null;
                        }
                    }
                    strM = defpackage.w.m(strConcat, "&submitAction=", str5);
                }
                String str8 = strM;
                if (preSearchQueryWidgetKind == PreSearchQueryWidgetKind.RECENT) {
                    Integer numValueOf2 = Integer.valueOf(i7);
                    String query3 = preSearchQueryItem.getQuery();
                    if (analyticsDataCopyWithExtraParams != null || (extraData2 = analyticsDataCopyWithExtraParams.getExtraData()) == null || (str4 = extraData2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID)) == null) {
                        str = "null";
                    } else {
                        str = str4;
                    }
                    if (analyticsDataCopyWithExtraParams != null || (extraData = analyticsDataCopyWithExtraParams.getExtraData()) == null || (str3 = extraData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) == null) {
                        str2 = "null";
                    } else {
                        str2 = str3;
                    }
                    bVar2 = new in.swiggy.android.analytics.attribution.b("presearch", (String) null, (String) null, "recent_search", new in.swiggy.android.analytics.attribution.a(null, null, numValueOf2, null, null, query3, null, null, null, str, str2, null, null, null, 14811), 38);
                } else {
                    bVar2 = null;
                }
                arrayList.add(new a(nVar, str8, analyticsDataCopyWithExtraParams, bVar2));
                bVar3 = bVar;
                it2 = it;
                i7 = i22;
                i6 = i6;
            } else {
                it = it2;
            }
            if (maxCharLimit == null && query.length() > i23) {
                query = i23 > 0 ? kotlin.text.b0.I(i23, query).concat("…") : "";
            }
            String strI2 = androidx.compose.ui.unit.a.i(i7, bVar.a().d(), ":api:");
            String query4 = preSearchQueryItem.getQuery();
            PreSearchQueryWidgetKind preSearchQueryWidgetKind4 = this.f76181c;
            iconId = preSearchQueryItem.getIconId();
            if (iconId != null) {
                if (preSearchQueryWidgetKind == PreSearchQueryWidgetKind.TRENDING) {
                    preSearchQueryLocalIcon = PreSearchQueryLocalIcon.TRENDING;
                } else {
                    preSearchQueryLocalIcon = PreSearchQueryLocalIcon.RECENT;
                }
                jVar = new in.swiggy.android.widget.presearchquery.compose.j(preSearchQueryLocalIcon, PreSearchQueryIconTint.SLATE_45);
            } else {
                if (preSearchQueryWidgetKind == PreSearchQueryWidgetKind.TRENDING) {
                    preSearchQueryLocalIcon = PreSearchQueryLocalIcon.TRENDING;
                } else {
                    preSearchQueryLocalIcon = PreSearchQueryLocalIcon.RECENT;
                }
                jVar = new in.swiggy.android.widget.presearchquery.compose.j(preSearchQueryLocalIcon, PreSearchQueryIconTint.SLATE_45);
            }
            m mVar2 = jVar;
            if (preSearchQueryPresentation == PreSearchQueryPresentation.V2) {
                iVar = (in.swiggy.android.widget.presearchquery.compose.i) gVar.f76200g.invoke(preSearchQueryWidgetKind, query);
            } else {
                iVar = null;
            }
            n nVar2 = new n(strI2, query, query4, preSearchQueryWidgetKind4, mVar2, iVar);
            cta = preSearchQueryItem.getCta();
            if (cta != null) {
                link = cta.getLink();
            } else {
                link = null;
            }
            if (link != null) {
                if (StringsKt.K(link, "?", false)) {
                }
                String strConcat2 = link.concat((StringsKt.K(link, "?", false) ? "&" : "?") + "randomTrackingId=" + string);
                i5 = b.b[preSearchQueryWidgetKind.ordinal()];
                str5 = "FREQUENT_SEARCH";
                if (i5 != 1) {
                    if (i5 != 2) {
                        str5 = "STORED_SEARCH";
                    } else if (i5 != 3) {
                        str5 = "TRENDING_SEARCH";
                    } else if (i5 != 4) {
                        androidx.work.impl.model.p.j();
                        throw null;
                    }
                }
                strM = defpackage.w.m(strConcat2, "&submitAction=", str5);
            }
            String str9 = strM;
            if (preSearchQueryWidgetKind == PreSearchQueryWidgetKind.RECENT) {
                Integer numValueOf3 = Integer.valueOf(i7);
                String query5 = preSearchQueryItem.getQuery();
                if (analyticsDataCopyWithExtraParams != null) {
                    str = "null";
                } else {
                    str = "null";
                }
                if (analyticsDataCopyWithExtraParams != null) {
                    str2 = "null";
                } else {
                    str2 = "null";
                }
                bVar2 = new in.swiggy.android.analytics.attribution.b("presearch", (String) null, (String) null, "recent_search", new in.swiggy.android.analytics.attribution.a(null, null, numValueOf3, null, null, query5, null, null, null, str, str2, null, null, null, 14811), 38);
            } else {
                bVar2 = null;
            }
            arrayList.add(new a(nVar2, str9, analyticsDataCopyWithExtraParams, bVar2));
            bVar3 = bVar;
            it2 = it;
            i7 = i22;
            i6 = i6;
        }
    }

    public final void a(t tVar) {
        AnalyticsData analyticsData;
        String impressionObjectName;
        String screenName;
        if (((Boolean) this.f76186h.invoke()).booleanValue()) {
            boolean z = tVar instanceof r;
            LinkedHashMap linkedHashMap = this.f76190l;
            PreSearchQueryWidgetKind preSearchQueryWidgetKind = this.f76181c;
            in.swiggy.android.analytics.interfaces.a aVar = this.f76183e;
            if (!z) {
                if (!tVar.equals(s.f76234a)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                if (this.n) {
                    return;
                }
                this.n = true;
                kotlinx.collections.immutable.b bVar = ((d0) this.o.getValue()).f76161h;
                ArrayList arrayList = new ArrayList();
                Iterator<E> it = bVar.iterator();
                while (it.hasNext()) {
                    a aVar2 = (a) linkedHashMap.get(((n) it.next()).f76223a);
                    if (aVar2 != null) {
                        arrayList.add(aVar2);
                    }
                }
                if (preSearchQueryWidgetKind == PreSearchQueryWidgetKind.IDEAS_FOR_YOU) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        b((a) it2.next(), "impression-pre-search-suggest-pill", false);
                    }
                    return;
                }
                a aVar3 = (a) CollectionsKt.firstOrNull(arrayList);
                if (aVar3 == null || (analyticsData = aVar3.f76177c) == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
                    return;
                }
                String strB0 = CollectionsKt.b0(arrayList, "~", null, null, new in.swiggy.android.widget.page.section.navigator.compose.factory.a(4), 30);
                String context = analyticsData.getContext();
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar2 = this.f76180a;
                RequestContextMetadata contextMetadata = bVar2.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = bVar2.getWidgetId();
                aVar4.getClass();
                aVar.a(this.f76183e.s("presearch", impressionObjectName, strB0, 9999, context, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId)));
                return;
            }
            a aVar5 = (a) linkedHashMap.get(((r) tVar).f76233a);
            if (aVar5 == null) {
                return;
            }
            String strK = aVar5.b;
            PreSearchQueryWidgetKind preSearchQueryWidgetKind2 = PreSearchQueryWidgetKind.IDEAS_FOR_YOU;
            if (preSearchQueryWidgetKind == preSearchQueryWidgetKind2) {
                b(aVar5, "click-pre-search-suggest-pill", true);
            } else {
                AnalyticsData analyticsData2 = aVar5.f76177c;
                String clickObjectName = analyticsData2 != null ? analyticsData2.getClickObjectName() : null;
                if (analyticsData2 != null && (screenName = analyticsData2.getScreenName()) != null && clickObjectName != null) {
                    String value = analyticsData2.getValue();
                    String str = value == null ? "-" : value;
                    Integer position = analyticsData2.getPosition();
                    int iIntValue = position != null ? position.intValue() : 9999;
                    String context2 = analyticsData2.getContext();
                    String str2 = context2 == null ? "-" : context2;
                    Map<String, String> extraData = analyticsData2.getExtraData();
                    if (extraData == null) {
                        extraData = p0.c();
                    }
                    aVar.d(this.f76183e.s(screenName, clickObjectName, str, iIntValue, str2, extraData));
                }
            }
            in.swiggy.android.analytics.attribution.b bVar3 = aVar5.f76178d;
            if (bVar3 != null) {
                aVar.k(bVar3);
            }
            in.swiggy.android.listingkit.interfaces.k kVar = this.f76184f;
            if (kVar != null) {
                if (strK.length() == 0 && preSearchQueryWidgetKind == preSearchQueryWidgetKind2) {
                    String str3 = aVar5.f76176a.f76224c;
                    str3.getClass();
                    strK = defpackage.w.k("swiggy://search?query=", URLEncoder.encode(str3));
                }
                in.swiggy.android.listingkit.interfaces.k.q(kVar, "deeplink", strK, null, null, 4);
            }
        }
    }

    public final void b(a aVar, String str, boolean z) {
        String str2 = aVar.f76176a.f76224c;
        Function0 function0 = this.f76188j;
        int iIntValue = function0 != null ? ((Number) function0.invoke()).intValue() : this.f76187i;
        AnalyticsData analyticsDataB = this.f76180a.a().b();
        in.swiggy.android.analytics.gtm.c cVarS = this.f76183e.s("presearch", str, str2, iIntValue, analyticsDataB != null ? analyticsDataB.getContext() : null, (Map) this.f76189k.invoke());
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f76183e;
        if (z) {
            aVar2.d(cVarS);
        } else {
            aVar2.a(cVarS);
        }
    }
}
