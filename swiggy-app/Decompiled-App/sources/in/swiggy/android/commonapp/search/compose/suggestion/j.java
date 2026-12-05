package in.swiggy.android.commonapp.search.compose.suggestion;

import androidx.compose.animation.core.j0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.label.compose.factory.b f31780a;
    public final a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.jvm.internal.f f31782d;

    public j(in.swiggy.android.widget.label.compose.factory.b bVar, a0 a0Var, in.swiggy.android.analytics.interfaces.a aVar) {
        a0Var.getClass();
        aVar.getClass();
        this.f31780a = bVar;
        this.b = a0Var;
        this.f31781c = aVar;
        this.f31782d = kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.aisuggestions.model.c.class);
    }

    @Override // in.swiggy.android.commonapp.search.compose.suggestion.s
    public final kotlin.jvm.internal.f a() {
        return this.f31782d;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0077  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r22v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [in.swiggy.android.widget.label.compose.f] */
    @Override // in.swiggy.android.commonapp.search.compose.suggestion.s
    public final h0 c(ListingCardEntity listingCardEntity, q qVar) {
        p0 p0Var;
        in.swiggy.android.widget.compose.kit.g0 g0Var;
        String str;
        Object obj;
        Object pair;
        String impressionObjectName;
        Integer position;
        String screenName;
        listingCardEntity.getClass();
        h0 h0Var = null;
        in.swiggy.android.tejas.feature.listing.aisuggestions.model.c cVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.aisuggestions.model.c ? (in.swiggy.android.tejas.feature.listing.aisuggestions.model.c) listingCardEntity : null;
        if (cVar == null) {
            return null;
        }
        androidx.navigation.p0 p0Var2 = new androidx.navigation.p0(15, qVar, this);
        a0 a0Var = this.b;
        BusinessLine businessLine = a0Var.f31749a;
        String str2 = a0Var.f31750c;
        in.swiggy.android.widget.label.compose.factory.c cVar2 = new in.swiggy.android.widget.label.compose.factory.c(businessLine);
        LabelEntity labelEntityA = cVar.a().a();
        in.swiggy.android.widget.label.compose.factory.b bVar = this.f31780a;
        h0 h0VarE = labelEntityA != null ? bVar.e(com.facebook.appevents.iap.t.o(labelEntityA, cVar, null, str2), (in.swiggy.android.widget.compose.kit.h) p0Var2.invoke(0), cVar2) : null;
        List listB = cVar.a().b();
        ArrayList arrayList = new ArrayList();
        int iIntValue = 0;
        for (Object obj2 : listB) {
            int i2 = iIntValue + 1;
            if (iIntValue < 0) {
                ?? r16 = h0Var;
                kotlin.collections.a0.p();
                throw r16;
            }
            in.swiggy.android.tejas.feature.listing.aisuggestions.model.a aVar = (in.swiggy.android.tejas.feature.listing.aisuggestions.model.a) obj2;
            h0 h0Var2 = h0Var;
            LabelEntity labelEntityB = aVar.b();
            if (labelEntityB != null) {
                AnalyticsData analyticsDataA = aVar.a();
                if (analyticsDataA == null) {
                    analyticsDataA = labelEntityB.getAnalyticsData();
                }
                AnalyticsData analyticsData = analyticsDataA == null ? new AnalyticsData(a0Var.f31750c, null, null, null, null, null, null, null, 254, null) : analyticsDataA;
                if (analyticsDataA == null || (screenName = analyticsDataA.getScreenName()) == null) {
                    str = str2;
                } else {
                    if (StringsKt.T(screenName)) {
                        screenName = str2;
                    }
                    if (screenName == null) {
                        str = str2;
                    } else {
                        str = screenName;
                    }
                }
                String text = labelEntityB.getData().getText();
                if (analyticsDataA != null && (position = analyticsDataA.getPosition()) != null) {
                    iIntValue = position.intValue();
                }
                if (analyticsDataA == null || (impressionObjectName = analyticsDataA.getImpressionObjectName()) == null) {
                    obj = "impression-ai-auto-suggest-result";
                } else {
                    boolean zT = StringsKt.T(impressionObjectName);
                    obj = impressionObjectName;
                    if (zT) {
                        obj = h0Var2;
                    }
                    if (obj == null) {
                        obj = "impression-ai-auto-suggest-result";
                    }
                }
                h0 h0VarE2 = bVar.e(com.facebook.appevents.iap.t.o(labelEntityB, cVar, AnalyticsData.copy$default(analyticsData, str, text, null, obj, "click-ai-auto-suggest-result", Integer.valueOf(iIntValue), null, null, 196, null), str2), (in.swiggy.android.widget.compose.kit.h) p0Var2.invoke(Integer.valueOf(i2)), cVar2);
                if (h0VarE2 == null) {
                    pair = h0Var2;
                } else {
                    Object value = h0VarE2.f69889a.getValue();
                    Object obj3 = value instanceof in.swiggy.android.widget.label.compose.f ? (in.swiggy.android.widget.label.compose.f) value : h0Var2;
                    if (obj3 != null) {
                        pair = new Pair(h0VarE2, obj3);
                    } else {
                        pair = h0Var2;
                    }
                }
            } else {
                pair = h0Var2;
            }
            if (pair != null) {
                arrayList.add(pair);
            }
            iIntValue = i2;
            h0Var = h0Var2;
        }
        h0 h0Var3 = h0Var;
        if (arrayList.isEmpty()) {
            if (h0VarE == null || (g0Var = h0VarE.v) == null) {
                return h0Var3;
            }
            g0Var.invoke();
            return h0Var3;
        }
        String widgetId = cVar.getWidgetId();
        RequestContextMetadata contextMetadata = cVar.getContextMetadata();
        ?? requestId = contextMetadata != null ? contextMetadata.getRequestId() : h0Var3;
        if (requestId == 0) {
            requestId = "";
        }
        int i3 = qVar.f31799e;
        StringBuilder sbW = defpackage.w.w("ai-suggestions:", widgetId, ":", requestId, ":");
        sbW.append(i3);
        String string = sbW.toString();
        Object obj4 = (h0VarE == null || (p0Var = h0VarE.f69889a) == null) ? h0Var3 : (c2) p0Var.getValue();
        ?? r3 = obj4 instanceof in.swiggy.android.widget.label.compose.f ? (in.swiggy.android.widget.label.compose.f) obj4 : h0Var3;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((in.swiggy.android.widget.label.compose.f) ((Pair) it.next()).b);
        }
        return new h0(kotlinx.coroutines.flow.i.a(new p(string, r3, arrayList2)), new androidx.navigation.p0(16, arrayList, h0VarE), new j0(new AtomicBoolean(false), this, cVar, qVar, 11), null, null, null, false, null, null, null, null, null, new in.swiggy.android.commonapp.search.compose.result.r(2, h0VarE, arrayList), null, null, null, 61432);
    }
}
