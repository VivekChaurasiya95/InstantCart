package com.swiggy.assure.v1;

import android.graphics.drawable.GradientDrawable;
import android.os.Parcel;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import com.google.common.collect.ImmutableMap;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.Padding;
import in.swiggy.android.dagger.v1;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.grid.rxcards.RxWidgetType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class x0 {
    public static void A(String str, Map map, ArrayList arrayList) {
        arrayList.add(str + map);
    }

    public static void B(StringBuilder sb, TextColor textColor, String str, TextColor textColor2, String str2) {
        sb.append(textColor);
        sb.append(str);
        sb.append(textColor2);
        sb.append(str2);
    }

    public static void C(StringBuilder sb, Function0 function0, String str, Function0 function1, String str2) {
        sb.append(function0);
        sb.append(str);
        sb.append(function1);
        sb.append(str2);
    }

    public static void D(androidx.compose.runtime.i0 i0Var, int i2, androidx.compose.ui.n nVar, float f2, androidx.compose.runtime.i0 i0Var2) {
        i0Var.j0(i2);
        n1.a(i0Var2, n2.g(nVar, f2));
    }

    public static int a(FontName fontName, int i2, int i3) {
        return (fontName.hashCode() + i2) * i3;
    }

    public static int b(in.swiggy.android.dls.imageloading.a aVar, int i2, int i3) {
        return (aVar.hashCode() + i2) * i3;
    }

    public static int c(TextColor textColor, int i2, int i3) {
        return (textColor.hashCode() + i2) * i3;
    }

    public static GradientDrawable d(int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(i2);
        return gradientDrawable;
    }

    public static ImmutableMap e(in.swiggy.android.widget.grid.rxcards.dependencies.a aVar, com.google.common.collect.n0 n0Var, RxWidgetType rxWidgetType, in.swiggy.android.widget.grid.rxcards.items.factories.d dVar) {
        aVar.getClass();
        n0Var.b(rxWidgetType, dVar);
        return n0Var.a();
    }

    public static dagger.internal.c f(dagger.internal.a aVar, dagger.internal.e eVar, dagger.internal.e eVar2, v1 v1Var) {
        return dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(v1Var, eVar, aVar, eVar2, 14));
    }

    public static dagger.internal.c g(dagger.internal.c cVar, v1 v1Var) {
        return dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(cVar, v1Var, 12));
    }

    public static dagger.internal.c h(dagger.internal.e eVar) {
        return dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(eVar, 12));
    }

    public static dagger.internal.c i(v1 v1Var, dagger.internal.a aVar, dagger.internal.e eVar) {
        return dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(v1Var, aVar, eVar, 27));
    }

    public static in.swiggy.android.dovoucher.factory.a j(com.google.common.collect.n0 n0Var, Class cls, in.swiggy.android.widget.grid.rxcards.favourite.a aVar) {
        n0Var.b(cls, aVar);
        return new in.swiggy.android.dovoucher.factory.a(2);
    }

    public static String k(String str) {
        Locale locale = Locale.getDefault();
        locale.getClass();
        String upperCase = str.toUpperCase(locale);
        upperCase.getClass();
        return upperCase;
    }

    public static String l(String str, String str2, in.swiggy.android.commons.utils.gson.d dVar) {
        String strC = dVar.c(kotlin.collections.o0.b(new Pair(str, str2)));
        strC.getClass();
        return strC;
    }

    public static String m(StringBuilder sb, AnalyticsData analyticsData, String str) {
        sb.append(analyticsData);
        sb.append(str);
        return sb.toString();
    }

    public static String n(StringBuilder sb, String str, String str2, boolean z, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(z);
        sb.append(str3);
        return sb.toString();
    }

    public static String o(StringBuilder sb, Function0 function0, String str) {
        sb.append(function0);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder p(String str, String str2, String str3, HashMap map) {
        map.put(str, str2);
        return new StringBuilder(str3);
    }

    public static StringBuilder q(String str, String str2, String str3, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(z);
        sb.append(str2);
        sb.append(z2);
        sb.append(str3);
        return sb;
    }

    public static Iterator r(List list, Parcel parcel) {
        parcel.writeInt(list.size());
        return list.iterator();
    }

    public static void s(Parcel parcel, int i2, Boolean bool) {
        parcel.writeInt(i2);
        parcel.writeInt(bool.booleanValue() ? 1 : 0);
    }

    public static void t(androidx.compose.runtime.i0 i0Var, int i2, androidx.compose.ui.n nVar, float f2, androidx.compose.runtime.i0 i0Var2) {
        i0Var.j0(i2);
        n1.a(i0Var2, n2.s(nVar, f2));
    }

    public static void u(androidx.compose.runtime.i0 i0Var, boolean z, androidx.compose.ui.n nVar, float f2, androidx.compose.runtime.i0 i0Var2) {
        i0Var.s(z);
        n1.a(i0Var2, n2.g(nVar, f2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void v(in.swiggy.android.commonapp.search.compose.result.h hVar) throws Exception {
        boolean zIsTerminated;
        if (hVar instanceof AutoCloseable) {
            hVar.close();
            return;
        }
        if (!(hVar instanceof ExecutorService)) {
            kotlinx.io.a.w();
            return;
        }
        ExecutorService executorService = (ExecutorService) hVar;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static void w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar, ArrayList arrayList, HashMap map, String str) {
        aVar.getClass();
        map.put(str, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList));
    }

    public static void x(String str, ContainerStyle containerStyle, ArrayList arrayList) {
        arrayList.add(str + containerStyle);
    }

    public static void y(String str, Dimension dimension, ArrayList arrayList) {
        arrayList.add(str + dimension);
    }

    public static void z(String str, Padding padding, ArrayList arrayList) {
        arrayList.add(str + padding);
    }
}
