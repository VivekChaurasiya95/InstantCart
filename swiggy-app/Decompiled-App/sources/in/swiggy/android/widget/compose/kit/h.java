package in.swiggy.android.widget.compose.kit;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69877a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f69879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f69880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f69881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f69882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f69883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j0 f69884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f69885j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final BusinessLine f69886k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f69887l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map f69888m;
    public final boolean n;
    public final boolean o;
    public final Function1 p;
    public final Boolean q;
    public final ThemeCategories r;
    public final String s;
    public final List t;
    public final in.swiggy.android.instamart.discovery.landing.compose.screen.f1 u;
    public final float v;
    public final boolean w;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ h(int i2, int i3, String str, boolean z, Map map, HashMap map2, Function0 function0, String str2, j0 j0Var, MapBuilder mapBuilder, BusinessLine businessLine, in.swiggy.android.accounts.components.ui.header.m mVar, Map map3, boolean z2, boolean z3, Function1 function1, Boolean bool, ThemeCategories themeCategories, List list, in.swiggy.android.instamart.discovery.landing.compose.screen.f1 f1Var, float f2, int i4) {
        int i5 = (i4 & 1) != 0 ? 0 : i2;
        this(i5, (i4 & 2) != 0 ? i5 + 1 : i3, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? kotlin.collections.p0.c() : map, (i4 & 32) != 0 ? null : map2, (i4 & 64) != 0 ? g.f69874a : function0, (i4 & 128) != 0 ? "" : str2, (i4 & 256) != 0 ? r.f69950a : j0Var, (i4 & 512) != 0 ? kotlin.collections.p0.c() : mapBuilder, (i4 & 1024) != 0 ? BusinessLine.Food : businessLine, (i4 & Barcode.FORMAT_PDF417) != 0 ? new defpackage.h(23) : mVar, (i4 & 4096) != 0 ? null : map3, (i4 & 16384) != 0 ? true : z2, (i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? true : z3, (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? new in.swiggy.android.viewmodels.g(17) : function1, (131072 & i4) != 0 ? null : bool, (262144 & i4) != 0 ? ThemeCategories.THEME_DEFAULT : themeCategories, (1048576 & i4) != 0 ? null : "menu_search", (2097152 & i4) != 0 ? new ArrayList() : list, (4194304 & i4) != 0 ? null : f1Var, (8388608 & i4) != 0 ? 0.0f : f2, (i4 & 16777216) == 0);
    }

    public static h a(h hVar, int i2, int i3, String str, boolean z, Map map, HashMap map2, String str2, j0 j0Var, MapBuilder mapBuilder, BusinessLine businessLine, androidx.compose.animation.core.a aVar, ThemeCategories themeCategories, int i4) {
        int i5 = (i4 & 1) != 0 ? hVar.f69877a : i2;
        int i6 = (i4 & 2) != 0 ? hVar.b : i3;
        String str3 = (i4 & 4) != 0 ? hVar.f69878c : str;
        boolean z2 = (i4 & 8) != 0 ? hVar.f69879d : z;
        Map map3 = (i4 & 16) != 0 ? hVar.f69880e : map;
        HashMap map4 = (i4 & 32) != 0 ? hVar.f69881f : map2;
        Function0 function0 = hVar.f69882g;
        String str4 = (i4 & 128) != 0 ? hVar.f69883h : str2;
        j0 j0Var2 = (i4 & 256) != 0 ? hVar.f69884i : j0Var;
        Map map5 = (i4 & 512) != 0 ? hVar.f69885j : mapBuilder;
        BusinessLine businessLine2 = (i4 & 1024) != 0 ? hVar.f69886k : businessLine;
        Function0 function1 = hVar.f69887l;
        Map map6 = hVar.f69888m;
        hVar.getClass();
        boolean z3 = hVar.n;
        boolean z4 = hVar.o;
        Function1 function2 = (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? hVar.p : aVar;
        Boolean bool = hVar.q;
        ThemeCategories themeCategories2 = (i4 & 262144) != 0 ? hVar.r : themeCategories;
        hVar.getClass();
        String str5 = hVar.s;
        List list = hVar.t;
        in.swiggy.android.instamart.discovery.landing.compose.screen.f1 f1Var = hVar.u;
        float f2 = hVar.v;
        boolean z5 = hVar.w;
        hVar.getClass();
        str3.getClass();
        map3.getClass();
        function0.getClass();
        str4.getClass();
        j0Var2.getClass();
        map5.getClass();
        businessLine2.getClass();
        function1.getClass();
        function2.getClass();
        themeCategories2.getClass();
        list.getClass();
        return new h(i5, i6, str3, z2, map3, map4, function0, str4, j0Var2, map5, businessLine2, function1, map6, z3, z4, function2, bool, themeCategories2, str5, list, f1Var, f2, z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f69877a == hVar.f69877a && this.b == hVar.b && Intrinsics.e(this.f69878c, hVar.f69878c) && this.f69879d == hVar.f69879d && Intrinsics.e(this.f69880e, hVar.f69880e) && Intrinsics.e(this.f69881f, hVar.f69881f) && Intrinsics.e(this.f69882g, hVar.f69882g) && Intrinsics.e(this.f69883h, hVar.f69883h) && Intrinsics.e(this.f69884i, hVar.f69884i) && Intrinsics.e(this.f69885j, hVar.f69885j) && this.f69886k == hVar.f69886k && Intrinsics.e(this.f69887l, hVar.f69887l) && Intrinsics.e(this.f69888m, hVar.f69888m) && this.n == hVar.n && this.o == hVar.o && Intrinsics.e(this.p, hVar.p) && Intrinsics.e(this.q, hVar.q) && this.r == hVar.r && Intrinsics.e(this.s, hVar.s) && Intrinsics.e(this.t, hVar.t) && Intrinsics.e(this.u, hVar.u) && Float.compare(this.v, hVar.v) == 0 && this.w == hVar.w;
    }

    public final int hashCode() {
        int iD = androidx.activity.a.d(this.f69880e, defpackage.w.c(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f69877a) * 31, 31), 31, this.f69878c), 31, this.f69879d), 31);
        HashMap map = this.f69881f;
        int iE = androidx.activity.a.e(this.f69887l, (this.f69886k.hashCode() + androidx.activity.a.d(this.f69885j, (this.f69884i.hashCode() + defpackage.w.b(androidx.activity.a.e(this.f69882g, (iD + (map == null ? 0 : map.hashCode())) * 31, 31), 31, this.f69883h)) * 31, 31)) * 31, 31);
        Map map2 = this.f69888m;
        int iB = androidx.activity.a.b(defpackage.w.c(defpackage.w.c((iE + (map2 == null ? 0 : map2.hashCode())) * 961, 31, this.n), 31, this.o), 31, this.p);
        Boolean bool = this.q;
        int iC = defpackage.w.c((this.r.hashCode() + ((iB + (bool == null ? 0 : bool.hashCode())) * 31)) * 31, 31, false);
        String str = this.s;
        int iD2 = androidx.camera.camera2.internal.l.d((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.t);
        in.swiggy.android.instamart.discovery.landing.compose.screen.f1 f1Var = this.u;
        return Boolean.hashCode(this.w) + androidx.appcompat.widget.a1.c(this.v, (iD2 + (f1Var != null ? f1Var.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbU = defpackage.w.u("ComposeWidgetFactoryParams(adapterIndex=", ", relativePosition=", this.f69877a, this.b, ", screenName=");
        androidx.compose.ui.unit.a.A(sbU, this.f69878c, ", isDarkTheme=", this.f69879d, ", variantMap=");
        sbU.append(this.f69880e);
        sbU.append(", parentWidgetData=");
        sbU.append(this.f69881f);
        sbU.append(", parentData=");
        sbU.append(this.f69882g);
        sbU.append(", hostSlotId=");
        sbU.append(this.f69883h);
        sbU.append(", slotMutator=");
        sbU.append(this.f69884i);
        sbU.append(", analyticsExtraData=");
        sbU.append(this.f69885j);
        sbU.append(", businessLine=");
        sbU.append(this.f69886k);
        sbU.append(", isActive=");
        sbU.append(this.f69887l);
        sbU.append(", searchMetaMap=");
        sbU.append(this.f69888m);
        sbU.append(", onMenuClicked=null, isOutletSelectorEnabled=");
        sbU.append(this.n);
        sbU.append(", isFasterOutletEnabled=");
        sbU.append(this.o);
        sbU.append(", onHostEvent=");
        sbU.append(this.p);
        sbU.append(", showTopSeparator=");
        sbU.append(this.q);
        sbU.append(", themeCategories=");
        sbU.append(this.r);
        sbU.append(", shouldTriggerGridEventsPerView=false, dishCategory=");
        androidx.activity.a.A(sbU, this.s, ", sharedProducts=", this.t, ", sharedViewBoundsSink=");
        sbU.append(this.u);
        sbU.append(", reservedStartWidthDp=");
        sbU.append(this.v);
        sbU.append(", suppressCrossSellHost=");
        return defpackage.w.q(sbU, this.w, ")");
    }

    public h(int i2, int i3, String str, boolean z, Map map, HashMap map2, Function0 function0, String str2, j0 j0Var, Map map3, BusinessLine businessLine, Function0 function1, Map map4, boolean z2, boolean z3, Function1 function2, Boolean bool, ThemeCategories themeCategories, String str3, List list, in.swiggy.android.instamart.discovery.landing.compose.screen.f1 f1Var, float f2, boolean z4) {
        str.getClass();
        map.getClass();
        function0.getClass();
        str2.getClass();
        j0Var.getClass();
        map3.getClass();
        businessLine.getClass();
        function1.getClass();
        function2.getClass();
        themeCategories.getClass();
        list.getClass();
        this.f69877a = i2;
        this.b = i3;
        this.f69878c = str;
        this.f69879d = z;
        this.f69880e = map;
        this.f69881f = map2;
        this.f69882g = function0;
        this.f69883h = str2;
        this.f69884i = j0Var;
        this.f69885j = map3;
        this.f69886k = businessLine;
        this.f69887l = function1;
        this.f69888m = map4;
        this.n = z2;
        this.o = z3;
        this.p = function2;
        this.q = bool;
        this.r = themeCategories;
        this.s = str3;
        this.t = list;
        this.u = f1Var;
        this.v = f2;
        this.w = z4;
    }
}
