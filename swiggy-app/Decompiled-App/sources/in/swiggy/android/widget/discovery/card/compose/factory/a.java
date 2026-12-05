package in.swiggy.android.widget.discovery.card.compose.factory;

import androidx.work.impl.model.p;
import com.amazon.identity.auth.device.authorization.RegionUtil;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commonsui.view.video.VideoCache;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.discovery.card.compose.kit.d;
import in.swiggy.android.widget.discovery.card.compose.kit.e;
import in.swiggy.android.widget.discovery.card.compose.kit.f;
import in.swiggy.android.widget.discovery.card.compose.kit.g;
import in.swiggy.android.widget.discovery.card.compose.kit.h;
import in.swiggy.android.widget.discovery.card.compose.kit.j;
import in.swiggy.android.widget.discovery.card.compose.kit.k;
import in.swiggy.android.widget.discovery.card.compose.kit.l;
import in.swiggy.android.widget.discovery.card.compose.kit.s;
import in.swiggy.android.widget.discovery.card.compose.kit.t;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70346a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MapBuilder f70347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f70348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b2 f70349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f70350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f70351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f70352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f70353i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f70354j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f70355k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f70356l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e0 f70357m;
    public boolean n;

    public a(k kVar, String str, String str2, MapBuilder mapBuilder, in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var, Function0 function0, HashMap map, q0 q0Var, in.swiggy.android.analytics.newrelic.b bVar, Function0 function1, Map map2) {
        q0 q0Var2 = c.f70364a;
        str.getClass();
        str2.getClass();
        aVar.getClass();
        b2Var.getClass();
        function0.getClass();
        bVar.getClass();
        function1.getClass();
        this.f70346a = str;
        this.b = str2;
        this.f70347c = mapBuilder;
        this.f70348d = aVar;
        this.f70349e = b2Var;
        this.f70350f = function0;
        this.f70351g = map;
        this.f70352h = q0Var;
        this.f70353i = bVar;
        this.f70354j = function1;
        this.f70355k = map2;
        q0 q0VarA = i.a(kVar);
        this.f70356l = q0VarA;
        this.f70357m = i.d(q0VarA);
    }

    public static String h(String str, s sVar, int i2) {
        String string = JSONObjectInstrumentation.toString(new JSONObject(p0.f(new Pair("story_identifier", sVar.f70471a), new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, sVar.b), new Pair("dish_id", ""), new Pair("collection_id", str), new Pair("preview_length", String.valueOf(sVar.f70476g)), new Pair("inside_position", String.valueOf(i2 + 1)))));
        string.getClass();
        return string;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final kotlinx.coroutines.flow.p0 b() {
        return this.f70357m;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        t tVar;
        String str;
        in.swiggy.android.widget.discovery.card.compose.kit.o oVar;
        s sVar;
        s sVar2;
        Object failure;
        String str2;
        q0 q0Var = c.f70364a;
        bVar.getClass();
        if (((Boolean) this.f70354j.invoke()).booleanValue()) {
            j jVar = bVar instanceof j ? (j) bVar : null;
            if (jVar == null) {
                return;
            }
            boolean z = jVar instanceof in.swiggy.android.widget.discovery.card.compose.kit.b;
            MapBuilder mapBuilder = this.f70347c;
            Function0 function0 = this.f70350f;
            Map map = this.f70355k;
            b2 b2Var = this.f70349e;
            String str3 = this.b;
            boolean zBooleanValue = true;
            if (z) {
                in.swiggy.android.widget.discovery.card.compose.kit.b bVar2 = (in.swiggy.android.widget.discovery.card.compose.kit.b) jVar;
                int i2 = bVar2.f70411a;
                int i3 = bVar2.b;
                l lVar = (l) CollectionsKt.W(i2, g().f70425d);
                if (lVar == null || (sVar2 = (s) CollectionsKt.W(i3, lVar.f70436c)) == null) {
                    return;
                }
                String str4 = sVar2.f70474e;
                String str5 = sVar2.f70475f;
                if (StringsKt.T(str5) || StringsKt.T(str4)) {
                    return;
                }
                int i4 = i2 + 1;
                String str6 = lVar.b;
                String str7 = this.b;
                in.swiggy.android.analytics.interfaces.a aVar = this.f70348d;
                aVar.d(aVar.s(this.f70346a, "click-image-card-item", str6, i4, str7, mapBuilder));
                if (!Intrinsics.e(this.f70346a, "") && !Intrinsics.e(str3, "")) {
                    String strH = h(lVar.b, sVar2, i3);
                    String str8 = this.b;
                    in.swiggy.android.analytics.interfaces.a aVar2 = this.f70348d;
                    aVar2.d(aVar2.s(this.f70346a, "click-preview-video", strH, i4, str8, mapBuilder));
                }
                if (StringsKt.K(str5, "swiggy://webviewV2?cart_plugin=true&webview_url=", false)) {
                    try {
                        kotlin.k kVar = Result.b;
                        Charset charset = Charsets.UTF_8;
                        String strDecode = URLDecoder.decode(str5, charset.name());
                        strDecode.getClass();
                        failure = "swiggy://webviewV2?cart_plugin=true&webview_url=" + URLEncoder.encode(StringsKt.j0(strDecode, "swiggy://webviewV2?cart_plugin=true&webview_url=", strDecode), charset.name());
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    if (failure instanceof Result.Failure) {
                        failure = str5;
                    }
                    str2 = (String) failure;
                } else {
                    str2 = str5;
                }
                HashMap map2 = new HashMap();
                com.facebook.appevents.iap.t.p(str4, map2, map);
                b2Var.f69854a.a(new h1(str4, str2, map2, (ArrayList) function0.invoke(), this.f70351g, null, null, this.f70354j, 96));
                return;
            }
            boolean z2 = jVar instanceof in.swiggy.android.widget.discovery.card.compose.kit.a;
            q0 q0Var2 = this.f70352h;
            if (z2) {
                in.swiggy.android.widget.discovery.card.compose.kit.a aVar3 = (in.swiggy.android.widget.discovery.card.compose.kit.a) jVar;
                l lVar2 = (l) CollectionsKt.W(aVar3.f70408a, g().f70425d);
                if (lVar2 == null) {
                    return;
                }
                s sVar3 = (s) CollectionsKt.W(aVar3.b, lVar2.f70436c);
                if (sVar3 == null) {
                    return;
                }
                if (sVar3.f70478i) {
                    zBooleanValue = c.b ? ((Boolean) c.f70364a.getValue()).booleanValue() : sVar3.f70477h;
                }
                q0Var2.l(null, Boolean.valueOf(zBooleanValue));
                return;
            }
            if (jVar instanceof d) {
                d dVar = (d) jVar;
                int i5 = dVar.f70413a;
                ArrayList arrayList = g().f70425d;
                int i6 = dVar.b;
                l lVar3 = (l) CollectionsKt.W(i5, arrayList);
                if (lVar3 == null) {
                    return;
                }
                String str9 = lVar3.b;
                s sVar4 = (s) CollectionsKt.W(i6, lVar3.f70436c);
                if (sVar4 == null) {
                    return;
                }
                int i7 = i5 + 1;
                if (i6 == 0) {
                    String str10 = this.b;
                    in.swiggy.android.analytics.interfaces.a aVar4 = this.f70348d;
                    aVar4.a(aVar4.s(this.f70346a, "impression-image-card-item", str9, i7, str10, mapBuilder));
                }
                String strH2 = h(str9, sVar4, i6);
                String str11 = this.b;
                in.swiggy.android.analytics.interfaces.a aVar5 = this.f70348d;
                aVar5.a(aVar5.s(this.f70346a, "impression-preview-video", strH2, i7, str11, mapBuilder));
                i(lVar3.b, sVar4, i7, dVar.b, dVar.f70414c, dVar.f70415d);
                return;
            }
            if (jVar instanceof g) {
                g gVar = (g) jVar;
                int i8 = gVar.f70420a;
                ArrayList arrayList2 = g().f70425d;
                int i9 = gVar.b;
                l lVar4 = (l) CollectionsKt.W(i8, arrayList2);
                if (lVar4 == null || (sVar = (s) CollectionsKt.W(i9, lVar4.f70436c)) == null) {
                    return;
                }
                Map mapL = p0.l(mapBuilder, new Pair("video_duration", String.valueOf(gVar.f70421c)));
                in.swiggy.android.analytics.interfaces.a aVar6 = this.f70348d;
                aVar6.a(aVar6.s(this.f70346a, "impression-duration-video", h(lVar4.b, sVar, i9), i8 + 1, this.b, mapL));
                return;
            }
            if (jVar instanceof in.swiggy.android.widget.discovery.card.compose.kit.c) {
                in.swiggy.android.widget.discovery.card.compose.kit.c cVar = (in.swiggy.android.widget.discovery.card.compose.kit.c) jVar;
                l lVar5 = (l) CollectionsKt.W(cVar.f70412a, g().f70425d);
                if (lVar5 == null) {
                    return;
                }
                s sVar5 = (s) CollectionsKt.W(cVar.b, lVar5.f70436c);
                if (sVar5 == null || (oVar = sVar5.n) == null) {
                    return;
                }
                String str12 = this.b;
                in.swiggy.android.analytics.interfaces.a aVar7 = this.f70348d;
                aVar7.d(aVar7.s(this.f70346a, "click-explore-button", "-", 9999, str12, mapBuilder));
                String str13 = oVar.f70456d;
                HashMap map3 = new HashMap();
                com.facebook.appevents.iap.t.p("DEEPLINK", map3, map);
                b2Var.f69854a.a(new h1("DEEPLINK", str13, map3, (ArrayList) function0.invoke(), this.f70351g, null, null, this.f70354j, 96));
                return;
            }
            if (jVar instanceof f) {
                f fVar = (f) jVar;
                String str14 = fVar.f70419d;
                String str15 = fVar.f70418c;
                String str16 = fVar.b;
                in.swiggy.android.commonsFeature.utils.b.b(fVar.f70417a, str16, str15, fVar.f70419d, this.f70353i, "");
                in.swiggy.android.commonsFeature.utils.b.a(fVar.f70417a, str16, str15, str14, "");
                VideoCache.INSTANCE.removeResource(x.t(str14, "f_webm,", "", false));
                return;
            }
            if (jVar.equals(in.swiggy.android.widget.discovery.card.compose.kit.i.f70423a)) {
                t tVar2 = g().f70426e;
                if (tVar2 == null) {
                    return;
                }
                String str17 = tVar2.f70485d;
                String str18 = tVar2.f70484c;
                String str19 = tVar2.f70490i;
                if (str19 != null) {
                    if (StringsKt.T(str19)) {
                        str19 = null;
                    }
                    if (str19 != null) {
                        String str20 = tVar2.f70491j;
                        String str21 = str20 == null ? "-" : str20;
                        int size = g().f70425d.size() + 1;
                        String str22 = tVar2.f70492k;
                        String str23 = str22 == null ? str3 : str22;
                        in.swiggy.android.analytics.interfaces.a aVar8 = this.f70348d;
                        aVar8.d(aVar8.s(this.f70346a, str19, str21, size, str23, mapBuilder));
                    }
                }
                if (StringsKt.T(str18) || StringsKt.T(str17)) {
                    return;
                }
                String str24 = tVar2.f70484c;
                HashMap map4 = new HashMap();
                com.facebook.appevents.iap.t.p(str18, map4, map);
                b2Var.f69854a.a(new h1(str24, str17, map4, (ArrayList) function0.invoke(), this.f70351g, null, null, this.f70354j, 96));
                return;
            }
            if (!jVar.equals(h.f70422a)) {
                if (!jVar.equals(e.f70416a)) {
                    p.j();
                    return;
                }
                boolean z3 = !((Boolean) q0Var2.getValue()).booleanValue();
                c.b = true;
                q0 q0Var3 = c.f70364a;
                Boolean boolValueOf = Boolean.valueOf(z3);
                q0Var3.getClass();
                q0Var3.l(null, boolValueOf);
                q0Var2.l(null, Boolean.valueOf(z3));
                return;
            }
            if (this.n || (tVar = g().f70426e) == null || (str = tVar.f70487f) == null) {
                return;
            }
            String str25 = !StringsKt.T(str) ? str : null;
            if (str25 == null) {
                return;
            }
            this.n = true;
            String str26 = tVar.f70488g;
            String str27 = str26 == null ? "-" : str26;
            int size2 = g().f70425d.size() + 1;
            String str28 = tVar.f70489h;
            String str29 = str28 == null ? str3 : str28;
            in.swiggy.android.analytics.interfaces.a aVar9 = this.f70348d;
            aVar9.a(aVar9.s(this.f70346a, str25, str27, size2, str29, mapBuilder));
        }
    }

    public final k g() {
        Object value = this.f70356l.getValue();
        value.getClass();
        return (k) value;
    }

    public final void i(String str, s sVar, int i2, int i3, String str2, String str3) {
        String strH = h(str, sVar, i3);
        LinkedHashMap linkedHashMapK = p0.k(this.f70347c, p0.g(new Pair(CTAData.TYPE_TRANSITION, str2), new Pair("direction", str3)));
        in.swiggy.android.analytics.interfaces.a aVar = this.f70348d;
        aVar.d(aVar.s(this.f70346a, "click-scroll-video", strH, i2, this.b, linkedHashMapK));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        l lVar;
        if (((Boolean) this.f70354j.invoke()).booleanValue() && (lVar = (l) CollectionsKt.firstOrNull(g().f70425d)) != null) {
            String str = lVar.b;
            s sVar = (s) CollectionsKt.firstOrNull(lVar.f70436c);
            if (sVar == null) {
                return;
            }
            String str2 = this.b;
            in.swiggy.android.analytics.interfaces.a aVar = this.f70348d;
            String str3 = this.f70346a;
            MapBuilder mapBuilder = this.f70347c;
            aVar.a(aVar.s(str3, "impression-image-card-item", str, 1, str2, mapBuilder));
            String strH = h(str, sVar, 0);
            String str4 = this.b;
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f70348d;
            aVar2.a(aVar2.s(this.f70346a, "impression-preview-video", strH, 1, str4, mapBuilder));
            i(lVar.b, sVar, 1, 0, RegionUtil.REGION_STRING_AUTO, "LEFT");
        }
    }
}
