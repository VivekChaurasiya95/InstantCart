package in.swiggy.android.widget.menu.combo.item.compose.factory;

import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.compose.kit.o;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f74932a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f74934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q0 f74935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e0 f74936f;

    public a(in.swiggy.android.widget.menu.combo.item.compose.kit.e eVar, Function1 function1, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar) {
        function1.getClass();
        aVar.getClass();
        this.f74932a = function1;
        this.b = analyticsData;
        this.f74933c = aVar;
        q0 q0VarA = i.a(eVar);
        this.f74935e = q0VarA;
        this.f74936f = i.d(q0VarA);
        boolean z = eVar.f75003f.f74993g;
        if (z) {
            return;
        }
        function1.invoke(new in.swiggy.android.widget.menu.combo.item.compose.kit.a(eVar.f75000c, z));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f74936f;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
        if (bVar.equals(in.swiggy.android.widget.menu.combo.item.compose.kit.b.f74980a)) {
            q0 q0Var = this.f74935e;
            Object value = q0Var.getValue();
            value.getClass();
            in.swiggy.android.widget.menu.combo.item.compose.kit.e eVar = (in.swiggy.android.widget.menu.combo.item.compose.kit.e) value;
            in.swiggy.android.widget.menu.combo.item.compose.kit.d dVar = eVar.f75003f;
            boolean z = !dVar.f74993g;
            String str = dVar.f74988a;
            String str2 = dVar.b;
            boolean z2 = dVar.f74989c;
            boolean z3 = dVar.f74990d;
            int i2 = dVar.f74991e;
            String str3 = dVar.f74992f;
            float f2 = dVar.f74994h;
            float f3 = dVar.f74995i;
            float f4 = dVar.f74996j;
            float f5 = dVar.f74997k;
            TextStyleV2 textStyleV2 = dVar.f74998l;
            TextColor textColor = dVar.f74999m;
            TextStyleV2 textStyleV3 = dVar.n;
            TextColor textColor2 = dVar.o;
            IconColor iconColor = dVar.p;
            in.swiggy.android.widget.menu.combo.item.compose.kit.c cVar = dVar.q;
            String str4 = dVar.r;
            String str5 = dVar.s;
            String str6 = dVar.t;
            String str7 = dVar.u;
            String str8 = dVar.v;
            String str9 = dVar.w;
            str.getClass();
            textStyleV2.getClass();
            textColor.getClass();
            textStyleV3.getClass();
            textColor2.getClass();
            iconColor.getClass();
            in.swiggy.android.widget.menu.combo.item.compose.kit.d dVar2 = new in.swiggy.android.widget.menu.combo.item.compose.kit.d(str, str2, z2, z3, i2, str3, z, f2, f3, f4, f5, textStyleV2, textColor, textStyleV3, textColor2, iconColor, cVar, str4, str5, str6, str7, str8, str9);
            String str10 = eVar.f75000c;
            in.swiggy.android.widget.griddishfirst.view.di.a aVar = eVar.f75001d;
            in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = eVar.f75002e;
            str10.getClass();
            aVar.getClass();
            aVar2.getClass();
            in.swiggy.android.widget.menu.combo.item.compose.kit.e eVar2 = new in.swiggy.android.widget.menu.combo.item.compose.kit.e(str10, aVar, aVar2, dVar2);
            q0Var.getClass();
            q0Var.l(null, eVar2);
            this.f74932a.invoke(new in.swiggy.android.widget.menu.combo.item.compose.kit.a(eVar2.f75000c, eVar2.f75003f.f74993g));
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        String impressionObjectName;
        if (this.f74934d) {
            return;
        }
        AnalyticsData analyticsData = this.b;
        String screenName = analyticsData.getScreenName();
        String str = !StringsKt.T(screenName) ? screenName : null;
        if (str == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            return;
        }
        String str2 = !StringsKt.T(impressionObjectName) ? impressionObjectName : null;
        if (str2 == null) {
            return;
        }
        this.f74934d = true;
        String value = analyticsData.getValue();
        String str3 = value == null ? "-" : value;
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : 9999;
        String context = analyticsData.getContext();
        String str4 = context == null ? "-" : context;
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData == null) {
            extraData = kotlin.collections.p0.c();
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f74933c;
        aVar.a(aVar.s(str, str2, str3, iIntValue, str4, extraData));
    }
}
