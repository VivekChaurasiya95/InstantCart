package androidx.compose.foundation;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.text.u2;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.repositories.cart.services.MroCartService;
import in.swiggy.android.repositories.cart.services.MroRetainedState;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSectionItem;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutContentBannerData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g2 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3042a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3044d;

    public /* synthetic */ g2(androidx.compose.ui.layout.t1 t1Var, int i2, androidx.compose.ui.layout.t1 t1Var2) {
        this.f3042a = 3;
        this.f3044d = t1Var;
        this.b = i2;
        this.f3043c = t1Var2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f3042a;
        int i3 = this.b;
        Object obj2 = this.f3044d;
        Object obj3 = this.f3043c;
        switch (i2) {
            case 0:
                i2 i2Var = (i2) obj3;
                androidx.compose.ui.layout.t1 t1Var = (androidx.compose.ui.layout.t1) obj2;
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                int iG = i2Var.o.g();
                if (iG < 0) {
                    iG = 0;
                }
                if (iG <= i3) {
                    i3 = iG;
                }
                int i4 = -i3;
                boolean z = i2Var.p;
                int i5 = z ? 0 : i4;
                if (!z) {
                    i4 = 0;
                }
                s1Var.f7697a = true;
                androidx.compose.ui.layout.s1.m(s1Var, t1Var, i5, i4);
                s1Var.f7697a = false;
                return Unit.f87273a;
            case 1:
                Function1 function1 = (Function1) obj3;
                androidx.compose.foundation.lazy.u uVar = (androidx.compose.foundation.lazy.u) obj2;
                androidx.compose.foundation.lazy.layout.q1 q1Var = (androidx.compose.foundation.lazy.layout.q1) obj;
                if (function1 != null) {
                    androidx.compose.ui.layout.z1 z1Var = q1Var.f4056e;
                    int iA = z1Var != null ? z1Var.a() : 0;
                    int iB = 0;
                    for (int i6 = 0; i6 < iA; i6++) {
                        Orientation orientation = uVar.o;
                        Orientation orientation2 = Orientation.Vertical;
                        androidx.compose.ui.layout.z1 z1Var2 = q1Var.f4056e;
                        iB += (int) (orientation == orientation2 ? (z1Var2 != null ? z1Var2.b(i6) : 0L) & 4294967295L : (z1Var2 != null ? z1Var2.b(i6) : 0L) >> 32);
                    }
                    function1.invoke(new androidx.compose.foundation.lazy.w(i3, iB));
                }
                return Unit.f87273a;
            case 2:
                u2 u2Var = (u2) obj3;
                androidx.compose.ui.layout.t1 t1Var2 = (androidx.compose.ui.layout.t1) obj2;
                androidx.compose.ui.layout.s1 s1Var2 = (androidx.compose.ui.layout.s1) obj;
                int i7 = u2Var.f5253c;
                androidx.compose.foundation.text.i2 i2Var2 = u2Var.b;
                androidx.compose.ui.text.input.g0 g0Var = u2Var.f5254d;
                androidx.compose.foundation.text.m2 m2Var = (androidx.compose.foundation.text.m2) u2Var.f5255e.invoke();
                i2Var2.a(Orientation.Vertical, androidx.compose.foundation.text.t0.j(s1Var2, i7, g0Var, m2Var != null ? m2Var.f4920a : null, false, t1Var2.f7711a), i3, t1Var2.b);
                androidx.compose.ui.layout.s1.k(s1Var2, t1Var2, 0, Math.round(-i2Var2.f4769a.i()));
                return Unit.f87273a;
            case 3:
                androidx.compose.ui.layout.t1 t1Var3 = (androidx.compose.ui.layout.t1) obj2;
                androidx.compose.ui.layout.t1 t1Var4 = (androidx.compose.ui.layout.t1) obj3;
                androidx.compose.ui.layout.s1 s1Var3 = (androidx.compose.ui.layout.s1) obj;
                s1Var3.getClass();
                androidx.compose.ui.layout.s1.k(s1Var3, t1Var3, 0, (i3 - t1Var3.b) / 2);
                if (t1Var4 != null) {
                    androidx.compose.ui.layout.s1.k(s1Var3, t1Var4, t1Var3.f7711a, (i3 - t1Var4.b) / 2);
                }
                return Unit.f87273a;
            case 4:
                Function1 function2 = (Function1) obj3;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj2;
                androidx.compose.ui.text.input.y yVar = (androidx.compose.ui.text.input.y) obj;
                yVar.getClass();
                androidx.compose.ui.text.h hVar = yVar.f8540a;
                if (hVar.b.length() <= i3) {
                    String str = hVar.b;
                    if (TextUtils.isDigitsOnly(str)) {
                        long j2 = yVar.b;
                        int length = str.length();
                        int i8 = androidx.compose.ui.text.a1.f8308c;
                        h1Var.setValue(androidx.compose.ui.text.input.y.a(yVar, null, com.facebook.appevents.j.e(kotlin.ranges.r.d((int) (j2 >> 32), 0, length), kotlin.ranges.r.d((int) (j2 & 4294967295L), 0, length)), 5));
                        function2.invoke(str);
                    }
                }
                return Unit.f87273a;
            case 5:
                Integer num = (Integer) obj3;
                Context context = (Context) obj2;
                TypedArray typedArrayObtainStyledAttributes = (num != null ? new ContextThemeWrapper(context, num.intValue()).getTheme() : context.getTheme()).obtainStyledAttributes(new int[]{((Integer) obj).intValue()});
                typedArrayObtainStyledAttributes.getClass();
                int color = typedArrayObtainStyledAttributes.getColor(0, i3);
                typedArrayObtainStyledAttributes.recycle();
                return Integer.valueOf(color);
            case 6:
                in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.q qVar = (in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.q) obj3;
                DineoutRestaurantSectionItem.ContentBanner contentBanner = (DineoutRestaurantSectionItem.ContentBanner) obj2;
                DineoutContentBannerData dineoutContentBannerData = (DineoutContentBannerData) obj;
                dineoutContentBannerData.getClass();
                if (dineoutContentBannerData.getCta() != null) {
                    qVar.f46983h.invoke(contentBanner.getEntity(), Integer.valueOf(qVar.f46978c + i3), Boolean.FALSE);
                }
                CTA cta = dineoutContentBannerData.getCta();
                if (cta != null) {
                    kotlin.jvm.functions.c cVar = qVar.f46982g;
                    String type = cta.getType();
                    if (StringsKt.T(type)) {
                        type = "deeplink";
                    }
                    cVar.invoke(type, cta.getLink(), null);
                }
                return Unit.f87273a;
            case 7:
                in.swiggy.android.feature.filters.viewmodel.a aVar = (in.swiggy.android.feature.filters.viewmodel.a) obj;
                aVar.getClass();
                ((in.swiggy.android.feature.filters.viewmodel.h) obj3).q4(aVar, (in.swiggy.android.tejas.oldapi.models.listing.b) obj2, i3 + 1);
                return Unit.f87273a;
            case 8:
                in.swiggy.android.feature.filters.viewmodel.h hVar2 = (in.swiggy.android.feature.filters.viewmodel.h) obj3;
                in.swiggy.android.feature.filters.viewmodel.d dVar = (in.swiggy.android.feature.filters.viewmodel.d) obj;
                dVar.getClass();
                hVar2.b2.invoke(dVar, Integer.valueOf(i3 + ((Ref$IntRef) obj2).f87427a));
                ObservableInt observableInt = hVar2.Y;
                observableInt.f(-1);
                observableInt.f(0);
                ObservableBoolean observableBoolean = hVar2.X1;
                observableBoolean.f(true);
                observableBoolean.b();
                return Unit.f87273a;
            case 9:
                Function2 function3 = (Function2) obj3;
                androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) obj2;
                androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) obj;
                c0Var.getClass();
                if (!((Boolean) h1Var2.getValue()).booleanValue()) {
                    h1Var2.setValue(Boolean.TRUE);
                    long jC = c0Var.C(0L);
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jC & 4294967295L)) + ((int) (c0Var.g() & 4294967295L)) + i3;
                    if (function3 != null) {
                        function3.invoke(Integer.valueOf((int) Float.intBitsToFloat((int) (jC >> 32))), Integer.valueOf((int) fIntBitsToFloat));
                    }
                }
                return Unit.f87273a;
            case 10:
                ArrayList arrayList = (ArrayList) obj3;
                androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj;
                lVar.getClass();
                lVar.n(arrayList.size(), new androidx.compose.runtime.s0(16, new in.swiggy.android.dosplitbill.presentation.ui.c(11), arrayList), new in.swiggy.android.accounts.components.ui.screen.s(5, arrayList), new androidx.compose.runtime.internal.f(new in.swiggy.android.instamart.discovery.landing.compose.screen.q(arrayList, i3, (Function1) obj2), true, 2039820996));
                return Unit.f87273a;
            case 11:
                in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.b bVar = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.b) obj3;
                in.swiggy.android.tejas.feature.search.suggestions.model.c cVar2 = (in.swiggy.android.tejas.feature.search.suggestions.model.c) obj2;
                ((String) obj).getClass();
                TextInfoV2 textInfoV2E = cVar2.e();
                if (bVar.p.add(androidx.compose.ui.unit.a.i(i3, textInfoV2E != null ? textInfoV2E.getTitle() : null, "_"))) {
                    bVar.R3(cVar2, i3, false);
                }
                return Unit.f87273a;
            case 12:
                return MroCartService.retainSubscriptionPlanIdMetadata$lambda$0((MroCartService) obj3, (String) obj2, i3, (MroRetainedState) obj);
            case 13:
                List list = (List) obj2;
                androidx.sqlite.a aVar2 = (androidx.sqlite.a) obj;
                aVar2.getClass();
                androidx.sqlite.c cVarU1 = aVar2.u1((String) obj3);
                try {
                    Iterator it = list.iterator();
                    int i9 = 1;
                    while (it.hasNext()) {
                        cVarU1.y(i9, (String) it.next());
                        i9++;
                    }
                    cVarU1.y(i3 + 1, "FAILED");
                    ArrayList arrayList2 = new ArrayList();
                    while (cVarU1.s1()) {
                        arrayList2.add(cVarU1.R0(0));
                        break;
                    }
                    return arrayList2;
                } finally {
                    cVarU1.close();
                }
            default:
                List list2 = (List) obj2;
                androidx.compose.ui.graphics.w0 w0Var = (androidx.compose.ui.graphics.w0) obj;
                w0Var.getClass();
                float fFloatValue = i3 - (((Number) ((androidx.compose.animation.core.b) obj3).d()).floatValue() % list2.size());
                if (fFloatValue <= -1.0f) {
                    fFloatValue += list2.size();
                }
                w0Var.G(Float.intBitsToFloat((int) (w0Var.r & 4294967295L)) * fFloatValue);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ g2(int i2, kotlin.f fVar, androidx.compose.runtime.h1 h1Var, int i3) {
        this.f3042a = i3;
        this.b = i2;
        this.f3043c = fVar;
        this.f3044d = h1Var;
    }

    public /* synthetic */ g2(Object obj, int i2, Object obj2, int i3) {
        this.f3042a = i3;
        this.f3043c = obj;
        this.b = i2;
        this.f3044d = obj2;
    }

    public /* synthetic */ g2(Object obj, Object obj2, int i2, int i3) {
        this.f3042a = i3;
        this.f3043c = obj;
        this.f3044d = obj2;
        this.b = i2;
    }
}
