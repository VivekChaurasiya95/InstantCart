package in.swiggy.android.mxn.databinding;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.search.suggestions.model.SuggestionsType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class m1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58424a;
    public in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f b;

    public m1 a(in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f fVar) {
        this.b = fVar;
        if (fVar == null) {
            return null;
        }
        return this;
    }

    public m1 b(in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f fVar) {
        this.b = fVar;
        if (fVar == null) {
            return null;
        }
        return this;
    }

    public m1 c(in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f fVar) {
        this.b = fVar;
        if (fVar == null) {
            return null;
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x0073  */
    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x009c  */
    /* JADX WARN: Code duplicated, block: B:40:0x009f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:72:0x0101  */
    /* JADX WARN: Code duplicated, block: B:74:0x0104  */
    /* JADX WARN: Code duplicated, block: B:77:0x0114  */
    /* JADX WARN: Code duplicated, block: B:79:0x011c  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        dagger.a aVar;
        CTA ctaP;
        String type;
        CTA ctaP2;
        String link;
        AnalyticsData analyticsDataC;
        String clickObjectName;
        Map<String, String> linkedHashMap;
        String str;
        String screenName;
        String value;
        String strValueOf;
        String str2;
        in.swiggy.android.analytics.gtm.c cVarI;
        String context;
        Integer position;
        switch (this.f58424a) {
            case 0:
                in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f fVar = this.b;
                if (!fVar.f58703a.a().V() && fVar.f58703a.a().T() != SuggestionsType.SUGGESTION_TYPE_DINEOUT_OUTLETS) {
                    fVar.onClick();
                } else if (in.swiggy.android.mndutils.litemode.a.b) {
                    CTA ctaP3 = fVar.f58703a.a().p();
                    String link2 = ctaP3 != null ? ctaP3.getLink() : null;
                    if (link2 != null && !StringsKt.T(link2)) {
                        aVar = fVar.C2;
                        if (aVar != null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) obj;
                        ctaP = fVar.f58703a.a().p();
                        if (ctaP != null) {
                            type = "deeplink";
                        } else {
                            type = "deeplink";
                        }
                        ctaP2 = fVar.f58703a.a().p();
                        if (ctaP2 != null) {
                            link = ctaP2.getLink();
                        } else {
                            link = null;
                        }
                        in.swiggy.android.listingkit.interfaces.k.v(kVar, type, link, null, 4);
                        analyticsDataC = fVar.f58703a.a().c();
                        if (analyticsDataC != null) {
                            clickObjectName = analyticsDataC.getClickObjectName();
                        } else {
                            clickObjectName = null;
                        }
                        if (analyticsDataC != null) {
                            linkedHashMap = analyticsDataC.getExtraData();
                        } else {
                            linkedHashMap = null;
                        }
                        if (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f.B3 != -1) {
                            if (linkedHashMap == null) {
                                linkedHashMap = kotlin.collections.p0.c();
                            }
                            linkedHashMap = kotlin.collections.p0.l(linkedHashMap, new Pair("vertical_position_of_widget", String.valueOf(in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f.B3)));
                        }
                        if (clickObjectName == null) {
                            clickObjectName = "inline_widget_object_name";
                        }
                        str = clickObjectName;
                        in.swiggy.android.analytics.interfaces.a aVarK = fVar.k();
                        if (analyticsDataC != null) {
                            screenName = fVar.y2;
                        } else {
                            screenName = fVar.y2;
                        }
                        String str3 = screenName;
                        if (analyticsDataC != null) {
                            value = "";
                        } else {
                            value = "";
                        }
                        if (analyticsDataC != null) {
                            strValueOf = "";
                        } else {
                            strValueOf = "";
                        }
                        if (analyticsDataC != null) {
                            str2 = "";
                        } else {
                            str2 = "";
                        }
                        if (linkedHashMap == null) {
                            linkedHashMap = new LinkedHashMap<>();
                        }
                        cVarI = aVarK.i(str3, str, value, strValueOf, str2, linkedHashMap);
                        if (!StringsKt.T(str)) {
                            fVar.k().d(cVarI);
                        }
                    }
                } else {
                    aVar = fVar.C2;
                    if (aVar != null) {
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    }
                    Object obj2 = aVar.get();
                    obj2.getClass();
                    in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) obj2;
                    ctaP = fVar.f58703a.a().p();
                    if (ctaP != null || (type = ctaP.getType()) == null) {
                        type = "deeplink";
                    }
                    ctaP2 = fVar.f58703a.a().p();
                    if (ctaP2 != null) {
                        link = ctaP2.getLink();
                    } else {
                        link = null;
                    }
                    in.swiggy.android.listingkit.interfaces.k.v(kVar2, type, link, null, 4);
                    analyticsDataC = fVar.f58703a.a().c();
                    if (analyticsDataC != null) {
                        clickObjectName = analyticsDataC.getClickObjectName();
                    } else {
                        clickObjectName = null;
                    }
                    if (analyticsDataC != null) {
                        linkedHashMap = analyticsDataC.getExtraData();
                    } else {
                        linkedHashMap = null;
                    }
                    if (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f.B3 != -1) {
                        if (linkedHashMap == null) {
                            linkedHashMap = kotlin.collections.p0.c();
                        }
                        linkedHashMap = kotlin.collections.p0.l(linkedHashMap, new Pair("vertical_position_of_widget", String.valueOf(in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f.B3)));
                    }
                    if (clickObjectName == null) {
                        clickObjectName = "inline_widget_object_name";
                    }
                    str = clickObjectName;
                    in.swiggy.android.analytics.interfaces.a aVarK2 = fVar.k();
                    if (analyticsDataC != null || (screenName = analyticsDataC.getScreenName()) == null) {
                        screenName = fVar.y2;
                    }
                    String str4 = screenName;
                    if (analyticsDataC != null || (value = analyticsDataC.getValue()) == null) {
                        value = "";
                    }
                    if (analyticsDataC != null || (position = analyticsDataC.getPosition()) == null || (strValueOf = String.valueOf(position.intValue())) == null) {
                        strValueOf = "";
                    }
                    if (analyticsDataC != null || (context = analyticsDataC.getContext()) == null) {
                        str2 = "";
                    } else {
                        str2 = context;
                    }
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap<>();
                    }
                    cVarI = aVarK2.i(str4, str, value, strValueOf, str2, linkedHashMap);
                    if (!StringsKt.T(str)) {
                        fVar.k().d(cVarI);
                    }
                }
                return null;
            case 1:
                this.b.a2();
                return null;
            default:
                this.b.Z1();
                return null;
        }
    }
}
