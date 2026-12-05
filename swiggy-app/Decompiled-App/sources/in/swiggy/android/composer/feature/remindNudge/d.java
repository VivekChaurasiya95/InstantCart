package in.swiggy.android.composer.feature.remindNudge;

import android.content.Context;
import androidx.compose.foundation.lazy.l;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import in.swiggy.address.ui.editaddressV2.j;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38824a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f38825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f38827e;

    public /* synthetic */ d(List list, int i2, Context context, int i3) {
        this.f38824a = 0;
        this.f38826d = list;
        this.b = i2;
        this.f38827e = context;
        this.f38825c = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f38824a;
        int i3 = this.f38825c;
        int i4 = this.b;
        Object obj2 = this.f38827e;
        Object obj3 = this.f38826d;
        switch (i2) {
            case 0:
                List list = (List) obj3;
                l lVar = (l) obj;
                lVar.getClass();
                lVar.n(list.size(), null, new j(list, 9), new androidx.compose.runtime.internal.f(new f(list, i4, (Context) obj2, i3), true, 802480018));
                break;
            case 1:
                AnalyticsData analyticsData = (AnalyticsData) obj2;
                String str = (String) obj;
                str.getClass();
                in.swiggy.android.analytics.interfaces.a aVar = ((in.swiggy.android.widget.animated.carousel.compose.factory.f) obj3).f68849f;
                String screenName = analyticsData.getScreenName();
                String value = analyticsData.getValue();
                String str2 = value == null ? "" : value;
                int i5 = i4 + 1;
                String context = analyticsData.getContext();
                String str3 = context == null ? "" : context;
                Map<String, String> extraData = analyticsData.getExtraData();
                if (extraData == null) {
                    extraData = p0.c();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(extraData);
                int i6 = i3 + 1;
                linkedHashMap.putIfAbsent(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i6));
                linkedHashMap.putIfAbsent("vposw", String.valueOf(i6));
                aVar.d(aVar.s(screenName, str, str2, i5, str3, linkedHashMap));
                break;
            case 2:
                t1 t1Var = (t1) obj2;
                s1 s1Var = (s1) obj;
                s1Var.getClass();
                int i7 = 0;
                for (t1 t1Var2 : (ArrayList) obj3) {
                    s1.k(s1Var, t1Var2, i7, (i4 - t1Var2.b) / 2);
                    i7 += t1Var2.f7711a + i3;
                }
                if (t1Var != null) {
                    s1.k(s1Var, t1Var, i7, (i4 - t1Var.b) / 2);
                }
                break;
            default:
                AnalyticsData analyticsData2 = (AnalyticsData) obj2;
                String str4 = (String) obj;
                str4.getClass();
                in.swiggy.android.analytics.interfaces.a aVar2 = ((in.swiggy.android.widget.meals.compose.factory.c) obj3).f74862k;
                String screenName2 = analyticsData2.getScreenName();
                String value2 = analyticsData2.getValue();
                String str5 = value2 == null ? "" : value2;
                int i8 = i4 + 1;
                String context2 = analyticsData2.getContext();
                String str6 = context2 == null ? "" : context2;
                Map<String, String> extraData2 = analyticsData2.getExtraData();
                if (extraData2 == null) {
                    extraData2 = p0.c();
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(extraData2);
                int i9 = i3 + 1;
                linkedHashMap2.putIfAbsent(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i9));
                linkedHashMap2.putIfAbsent("vposw", String.valueOf(i9));
                aVar2.d(aVar2.s(screenName2, str4, str5, i8, str6, linkedHashMap2));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d(int i2, int i3, int i4, Object obj, Object obj2) {
        this.f38824a = i4;
        this.f38826d = obj;
        this.f38827e = obj2;
        this.b = i2;
        this.f38825c = i3;
    }
}
