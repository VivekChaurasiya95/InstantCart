package in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions;

import androidx.compose.foundation.g2;
import com.moengage.pushbase.internal.r;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.bindingadapters.e0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.search.suggestions.model.d f58684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f58685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f58686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.a f58687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f58688h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f58689i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f58690j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final BusinessLine f58691k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ThemeType f58692l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f58693m;
    public final Lazy n;
    public final Lazy o;
    public final LinkedHashSet p;
    public final Lazy q;

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    public b(in.swiggy.android.tejas.feature.search.suggestions.model.d dVar, String str, int i2, dagger.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, BusinessLine businessLine, ThemeType themeType) {
        int iIntValue;
        str.getClass();
        businessLine.getClass();
        this.f58684d = dVar;
        this.f58685e = str;
        this.f58686f = i2;
        this.f58687g = aVar;
        this.f58688h = aVar2;
        this.f58689i = cVar;
        this.f58690j = kVar;
        this.f58691k = businessLine;
        this.f58692l = themeType;
        GridLayout gridLayoutA = dVar.a();
        final int i3 = 1;
        if (gridLayoutA != null) {
            int rows = gridLayoutA.getRows();
            Integer numValueOf = rows < 1 ? null : Integer.valueOf(rows);
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 1;
            }
        } else {
            iIntValue = 1;
        }
        this.f58693m = iIntValue;
        final int i4 = 0;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r12v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r12v10, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r9v7, types: [java.util.ArrayList] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ?? J;
                ?? J2;
                int i5;
                int i6 = i4;
                int i7 = 0;
                b bVar = this.b;
                switch (i6) {
                    case 0:
                        k kVar2 = bVar.f58690j;
                        return new e0(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_8dp), kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_8dp), 0, 0);
                    case 1:
                        k kVar3 = bVar.f58690j;
                        Lazy lazy = bVar.q;
                        Integer num = (Integer) lazy.getF87262a();
                        if (num != null) {
                            int iIntValue2 = num.intValue();
                            List listJ = a0.j(Integer.valueOf(in.swiggy.android.dls.f.gradientAiTextH1), Integer.valueOf(in.swiggy.android.dls.f.gradientAiTextH2), Integer.valueOf(in.swiggy.android.dls.f.gradientAiTextH3));
                            J = new ArrayList(b0.q(listJ, 10));
                            Iterator it = listJ.iterator();
                            while (it.hasNext()) {
                                J.add(kVar3.l(((Number) it.next()).intValue(), iIntValue2));
                            }
                        } else {
                            J = a0.j("#0050FF", "#F332F9", "#FF5200");
                        }
                        Integer num2 = (Integer) lazy.getF87262a();
                        if (num2 != null) {
                            int iIntValue3 = num2.intValue();
                            List listJ2 = a0.j(Integer.valueOf(in.swiggy.android.dls.f.gradientAiBorderH1), Integer.valueOf(in.swiggy.android.dls.f.gradientAiBorderH2), Integer.valueOf(in.swiggy.android.dls.f.gradientAiBorderH1));
                            J2 = new ArrayList(b0.q(listJ2, 10));
                            Iterator it2 = listJ2.iterator();
                            while (it2.hasNext()) {
                                J2.add(kVar3.l(((Number) it2.next()).intValue(), iIntValue3));
                            }
                        } else {
                            J2 = a0.j("#336541E4", "#33C048C8", "#336541E4");
                        }
                        in.swiggy.android.mxn.coloredChips.a aVar3 = new in.swiggy.android.mxn.coloredChips.a(J, 8, J2);
                        int iN = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_14dp);
                        Integer num3 = (Integer) lazy.getF87262a();
                        Integer numValueOf2 = num3 != null ? Integer.valueOf(kVar3.t(in.swiggy.android.dls.f.colorBackgroundPrimary, num3.intValue())) : null;
                        List listB = bVar.f58684d.b();
                        ArrayList arrayList = new ArrayList(b0.q(listB, 10));
                        for (Object obj : listB) {
                            int i8 = i7 + 1;
                            if (i7 < 0) {
                                a0.p();
                                throw null;
                            }
                            in.swiggy.android.tejas.feature.search.suggestions.model.c cVar2 = (in.swiggy.android.tejas.feature.search.suggestions.model.c) obj;
                            TextInfoV2 textInfoV2E = cVar2.e();
                            String title = textInfoV2E != null ? textInfoV2E.getTitle() : null;
                            if (title == null) {
                                title = "";
                            }
                            r rVar = new r(bVar, cVar2, i7, 14);
                            ArrayList arrayList2 = arrayList;
                            String str2 = title;
                            g2 g2Var = new g2(bVar, cVar2, i7, 11);
                            String strC = cVar2.c();
                            String strL = (strC == null || StringsKt.T(strC)) ? null : in.swiggy.android.commons.utils.contextservice.c.l(bVar.f58689i, iN, iN, strC, bVar.f58691k, 48);
                            String strD = cVar2.d();
                            arrayList2.add(new in.swiggy.android.mxn.coloredChips.c(str2, rVar, g2Var, 1, true, aVar3, strL, (strD == null || StringsKt.T(strD)) ? null : in.swiggy.android.commons.utils.contextservice.c.l(bVar.f58689i, iN, iN, strD, bVar.f58691k, 48), null, numValueOf2, 256));
                            arrayList = arrayList2;
                            iN = iN;
                            i7 = i8;
                        }
                        return arrayList;
                    default:
                        ThemeType themeType2 = bVar.f58692l;
                        if (themeType2 == null) {
                            return null;
                        }
                        if (bVar.f58691k != BusinessLine.Dineout) {
                            themeType2 = null;
                        }
                        if (themeType2 == null) {
                            return null;
                        }
                        int i9 = in.swiggy.android.dlsutils.g.b[themeType2.ordinal()];
                        if (i9 == 1) {
                            i5 = q.Theme_Swiggy_Storefront_Dark;
                        } else if (i9 != 2) {
                            i5 = i9 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
                        } else {
                            i5 = q.Theme_Swiggy_Dineout_Light;
                        }
                        return Integer.valueOf(i5);
                }
            }
        });
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r12v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r12v10, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r9v7, types: [java.util.ArrayList] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ?? J;
                ?? J2;
                int i5;
                int i6 = i3;
                int i7 = 0;
                b bVar = this.b;
                switch (i6) {
                    case 0:
                        k kVar2 = bVar.f58690j;
                        return new e0(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_8dp), kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_8dp), 0, 0);
                    case 1:
                        k kVar3 = bVar.f58690j;
                        Lazy lazy = bVar.q;
                        Integer num = (Integer) lazy.getF87262a();
                        if (num != null) {
                            int iIntValue2 = num.intValue();
                            List listJ = a0.j(Integer.valueOf(in.swiggy.android.dls.f.gradientAiTextH1), Integer.valueOf(in.swiggy.android.dls.f.gradientAiTextH2), Integer.valueOf(in.swiggy.android.dls.f.gradientAiTextH3));
                            J = new ArrayList(b0.q(listJ, 10));
                            Iterator it = listJ.iterator();
                            while (it.hasNext()) {
                                J.add(kVar3.l(((Number) it.next()).intValue(), iIntValue2));
                            }
                        } else {
                            J = a0.j("#0050FF", "#F332F9", "#FF5200");
                        }
                        Integer num2 = (Integer) lazy.getF87262a();
                        if (num2 != null) {
                            int iIntValue3 = num2.intValue();
                            List listJ2 = a0.j(Integer.valueOf(in.swiggy.android.dls.f.gradientAiBorderH1), Integer.valueOf(in.swiggy.android.dls.f.gradientAiBorderH2), Integer.valueOf(in.swiggy.android.dls.f.gradientAiBorderH1));
                            J2 = new ArrayList(b0.q(listJ2, 10));
                            Iterator it2 = listJ2.iterator();
                            while (it2.hasNext()) {
                                J2.add(kVar3.l(((Number) it2.next()).intValue(), iIntValue3));
                            }
                        } else {
                            J2 = a0.j("#336541E4", "#33C048C8", "#336541E4");
                        }
                        in.swiggy.android.mxn.coloredChips.a aVar3 = new in.swiggy.android.mxn.coloredChips.a(J, 8, J2);
                        int iN = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_14dp);
                        Integer num3 = (Integer) lazy.getF87262a();
                        Integer numValueOf2 = num3 != null ? Integer.valueOf(kVar3.t(in.swiggy.android.dls.f.colorBackgroundPrimary, num3.intValue())) : null;
                        List listB = bVar.f58684d.b();
                        ArrayList arrayList = new ArrayList(b0.q(listB, 10));
                        for (Object obj : listB) {
                            int i8 = i7 + 1;
                            if (i7 < 0) {
                                a0.p();
                                throw null;
                            }
                            in.swiggy.android.tejas.feature.search.suggestions.model.c cVar2 = (in.swiggy.android.tejas.feature.search.suggestions.model.c) obj;
                            TextInfoV2 textInfoV2E = cVar2.e();
                            String title = textInfoV2E != null ? textInfoV2E.getTitle() : null;
                            if (title == null) {
                                title = "";
                            }
                            r rVar = new r(bVar, cVar2, i7, 14);
                            ArrayList arrayList2 = arrayList;
                            String str2 = title;
                            g2 g2Var = new g2(bVar, cVar2, i7, 11);
                            String strC = cVar2.c();
                            String strL = (strC == null || StringsKt.T(strC)) ? null : in.swiggy.android.commons.utils.contextservice.c.l(bVar.f58689i, iN, iN, strC, bVar.f58691k, 48);
                            String strD = cVar2.d();
                            arrayList2.add(new in.swiggy.android.mxn.coloredChips.c(str2, rVar, g2Var, 1, true, aVar3, strL, (strD == null || StringsKt.T(strD)) ? null : in.swiggy.android.commons.utils.contextservice.c.l(bVar.f58689i, iN, iN, strD, bVar.f58691k, 48), null, numValueOf2, 256));
                            arrayList = arrayList2;
                            iN = iN;
                            i7 = i8;
                        }
                        return arrayList;
                    default:
                        ThemeType themeType2 = bVar.f58692l;
                        if (themeType2 == null) {
                            return null;
                        }
                        if (bVar.f58691k != BusinessLine.Dineout) {
                            themeType2 = null;
                        }
                        if (themeType2 == null) {
                            return null;
                        }
                        int i9 = in.swiggy.android.dlsutils.g.b[themeType2.ordinal()];
                        if (i9 == 1) {
                            i5 = q.Theme_Swiggy_Storefront_Dark;
                        } else if (i9 != 2) {
                            i5 = i9 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
                        } else {
                            i5 = q.Theme_Swiggy_Dineout_Light;
                        }
                        return Integer.valueOf(i5);
                }
            }
        });
        this.p = new LinkedHashSet();
        final int i5 = 2;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r12v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r12v10, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r9v7, types: [java.util.ArrayList] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ?? J;
                ?? J2;
                int i6;
                int i7 = i5;
                int i8 = 0;
                b bVar = this.b;
                switch (i7) {
                    case 0:
                        k kVar2 = bVar.f58690j;
                        return new e0(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_8dp), kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_8dp), 0, 0);
                    case 1:
                        k kVar3 = bVar.f58690j;
                        Lazy lazy = bVar.q;
                        Integer num = (Integer) lazy.getF87262a();
                        if (num != null) {
                            int iIntValue2 = num.intValue();
                            List listJ = a0.j(Integer.valueOf(in.swiggy.android.dls.f.gradientAiTextH1), Integer.valueOf(in.swiggy.android.dls.f.gradientAiTextH2), Integer.valueOf(in.swiggy.android.dls.f.gradientAiTextH3));
                            J = new ArrayList(b0.q(listJ, 10));
                            Iterator it = listJ.iterator();
                            while (it.hasNext()) {
                                J.add(kVar3.l(((Number) it.next()).intValue(), iIntValue2));
                            }
                        } else {
                            J = a0.j("#0050FF", "#F332F9", "#FF5200");
                        }
                        Integer num2 = (Integer) lazy.getF87262a();
                        if (num2 != null) {
                            int iIntValue3 = num2.intValue();
                            List listJ2 = a0.j(Integer.valueOf(in.swiggy.android.dls.f.gradientAiBorderH1), Integer.valueOf(in.swiggy.android.dls.f.gradientAiBorderH2), Integer.valueOf(in.swiggy.android.dls.f.gradientAiBorderH1));
                            J2 = new ArrayList(b0.q(listJ2, 10));
                            Iterator it2 = listJ2.iterator();
                            while (it2.hasNext()) {
                                J2.add(kVar3.l(((Number) it2.next()).intValue(), iIntValue3));
                            }
                        } else {
                            J2 = a0.j("#336541E4", "#33C048C8", "#336541E4");
                        }
                        in.swiggy.android.mxn.coloredChips.a aVar3 = new in.swiggy.android.mxn.coloredChips.a(J, 8, J2);
                        int iN = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_14dp);
                        Integer num3 = (Integer) lazy.getF87262a();
                        Integer numValueOf2 = num3 != null ? Integer.valueOf(kVar3.t(in.swiggy.android.dls.f.colorBackgroundPrimary, num3.intValue())) : null;
                        List listB = bVar.f58684d.b();
                        ArrayList arrayList = new ArrayList(b0.q(listB, 10));
                        for (Object obj : listB) {
                            int i9 = i8 + 1;
                            if (i8 < 0) {
                                a0.p();
                                throw null;
                            }
                            in.swiggy.android.tejas.feature.search.suggestions.model.c cVar2 = (in.swiggy.android.tejas.feature.search.suggestions.model.c) obj;
                            TextInfoV2 textInfoV2E = cVar2.e();
                            String title = textInfoV2E != null ? textInfoV2E.getTitle() : null;
                            if (title == null) {
                                title = "";
                            }
                            r rVar = new r(bVar, cVar2, i8, 14);
                            ArrayList arrayList2 = arrayList;
                            String str2 = title;
                            g2 g2Var = new g2(bVar, cVar2, i8, 11);
                            String strC = cVar2.c();
                            String strL = (strC == null || StringsKt.T(strC)) ? null : in.swiggy.android.commons.utils.contextservice.c.l(bVar.f58689i, iN, iN, strC, bVar.f58691k, 48);
                            String strD = cVar2.d();
                            arrayList2.add(new in.swiggy.android.mxn.coloredChips.c(str2, rVar, g2Var, 1, true, aVar3, strL, (strD == null || StringsKt.T(strD)) ? null : in.swiggy.android.commons.utils.contextservice.c.l(bVar.f58689i, iN, iN, strD, bVar.f58691k, 48), null, numValueOf2, 256));
                            arrayList = arrayList2;
                            iN = iN;
                            i8 = i9;
                        }
                        return arrayList;
                    default:
                        ThemeType themeType2 = bVar.f58692l;
                        if (themeType2 == null) {
                            return null;
                        }
                        if (bVar.f58691k != BusinessLine.Dineout) {
                            themeType2 = null;
                        }
                        if (themeType2 == null) {
                            return null;
                        }
                        int i10 = in.swiggy.android.dlsutils.g.b[themeType2.ordinal()];
                        if (i10 == 1) {
                            i6 = q.Theme_Swiggy_Storefront_Dark;
                        } else if (i10 != 2) {
                            i6 = i10 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
                        } else {
                            i6 = q.Theme_Swiggy_Dineout_Light;
                        }
                        return Integer.valueOf(i6);
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public final void R3(in.swiggy.android.tejas.feature.search.suggestions.model.c cVar, int i2, boolean z) {
        String impressionObjectName;
        String strValueOf;
        String screenName;
        String str;
        String context;
        String value;
        Integer position;
        AnalyticsData analyticsDataA = cVar.a();
        if (z) {
            if (analyticsDataA != null) {
                impressionObjectName = analyticsDataA.getClickObjectName();
            } else {
                impressionObjectName = null;
            }
        } else if (analyticsDataA != null) {
            impressionObjectName = analyticsDataA.getImpressionObjectName();
        } else {
            impressionObjectName = null;
        }
        if (impressionObjectName == null) {
            impressionObjectName = "inline_widget_object_name";
        }
        String str2 = impressionObjectName;
        if (StringsKt.T(str2)) {
            return;
        }
        Map<String, String> extraData = analyticsDataA != null ? analyticsDataA.getExtraData() : null;
        int i3 = this.f58686f;
        if (i3 != -1) {
            if (extraData == null) {
                extraData = p0.c();
            }
            extraData = p0.l(extraData, new Pair("vertical_position_of_widget", String.valueOf(i3)));
        }
        if (analyticsDataA == null || (position = analyticsDataA.getPosition()) == null || (strValueOf = String.valueOf(position.intValue())) == null) {
            strValueOf = String.valueOf(i2 + 1);
        }
        String str3 = strValueOf;
        if (analyticsDataA == null || (screenName = analyticsDataA.getScreenName()) == null) {
            screenName = this.f58685e;
        }
        String str4 = screenName;
        if (analyticsDataA == null || (value = analyticsDataA.getValue()) == null) {
            TextInfoV2 textInfoV2E = cVar.e();
            String title = textInfoV2E != null ? textInfoV2E.getTitle() : null;
            str = title == null ? "" : title;
        } else {
            str = value;
        }
        String str5 = (analyticsDataA == null || (context = analyticsDataA.getContext()) == null) ? "" : context;
        if (extraData == null) {
            extraData = new LinkedHashMap<>();
        }
        in.swiggy.android.analytics.gtm.c cVarI = this.f58688h.i(str4, str2, str, str3, str5, extraData);
        in.swiggy.android.analytics.interfaces.a aVar = this.f58688h;
        if (z) {
            aVar.d(cVarI);
        } else {
            aVar.a(cVarI);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
