package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Rect;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.TabType;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import in.swiggy.dls.im.componentkit.stackedWidget.StackedWidgetImageProgressBarTab;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends in.swiggy.android.mvvm.aarch.a {
    public final in.swiggy.android.mxn.feature.stackedwidget.a A;
    public final Lazy A0;
    public boolean B;
    public final boolean C;
    public final int C0;
    public final String D;
    public final Lazy E;
    public final boolean F;
    public final boolean G;
    public final boolean H;
    public final ObservableInt I;
    public final Lazy J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public final Lazy N;
    public final ObservableInt O;
    public final ArrayList P;
    public final Lazy Q;
    public u1 R;
    public long S;
    public long T;
    public final in.swiggy.dls.componentkit.tabs.h U;
    public final Lazy V;
    public final Lazy W;
    public final Lazy X;
    public final Lazy Y;
    public final Lazy Z;
    public final Lazy c0;
    public final int c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f59295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f59296e;
    public final in.swiggy.android.listingkit.f e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f59297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f59298g;
    public final ObservableInt g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f59299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59300i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SharedPreferences f59301j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.stackedwidget.h f59302k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AnalyticsData f59303l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.mndutils.h f59304m;
    public final in.swiggy.android.commonsui.utils.dls.i n;
    public final in.swiggy.android.commonsui.utils.dls.a o;
    public final boolean p;
    public final Lazy p0;
    public final ObservableInt p1;
    public final BusinessLine q;
    public final in.swiggy.android.tejas.feature.home.model.stackedwidget.i r;
    public final String s;
    public final in.swiggy.android.mxn.feature.stackedwidget.m t;
    public final in.swiggy.android.commons.utils.contextservice.c u;
    public final ThemeType v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final in.swiggy.android.mxn.feature.stackedwidget.a z;

    /* JADX WARN: Code duplicated, block: B:82:0x0229  */
    /* JADX WARN: Code duplicated, block: B:84:0x022d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0232  */
    /* JADX WARN: Code duplicated, block: B:87:0x0235  */
    /* JADX WARN: Multi-variable type inference failed */
    public r(List list, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.mxn.feature.stackedwidget.m mVar, String str, String str2, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.mxn.feature.stackedwidget.h hVar, AnalyticsData analyticsData, in.swiggy.android.mndutils.h hVar2, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.a aVar2, boolean z, BusinessLine businessLine, in.swiggy.android.tejas.feature.home.model.stackedwidget.i iVar2, String str3, in.swiggy.android.mxn.feature.stackedwidget.m mVar2, in.swiggy.android.commons.utils.contextservice.c cVar, ThemeType themeType) throws Throwable {
        Object next;
        int i2;
        Integer numValueOf;
        Iterator it;
        Object obj;
        Tab tabE;
        AnalyticsData analyticsData2;
        String screenName;
        String context;
        Throwable th;
        AnalyticsData analyticsData3;
        AnalyticsData analyticsData4;
        int i3;
        s hVar3;
        s tVar;
        s nVar;
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue;
        Integer num;
        s kVar2;
        Tab data;
        String id;
        list.getClass();
        kVar.getClass();
        mVar.getClass();
        str.getClass();
        aVar.getClass();
        sharedPreferences.getClass();
        hVar2.getClass();
        iVar.getClass();
        businessLine.getClass();
        iVar2.getClass();
        themeType.getClass();
        this.f59295d = list;
        this.f59296e = kVar;
        this.f59297f = mVar;
        this.f59298g = str;
        this.f59299h = str2;
        this.f59300i = aVar;
        this.f59301j = sharedPreferences;
        this.f59302k = hVar;
        this.f59303l = analyticsData;
        this.f59304m = hVar2;
        this.n = iVar;
        this.o = aVar2;
        this.p = z;
        this.q = businessLine;
        this.r = iVar2;
        this.s = str3;
        this.t = mVar2;
        this.u = cVar;
        this.v = themeType;
        GridLayoutOrientation gridLayoutOrientation = GridLayoutOrientation.LINEAR;
        final int i4 = 1;
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str4;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i5 = i4;
                z = false;
                boolean z2 = false;
                r rVar = this.b;
                switch (i5) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar2 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar2 != null) {
                            return (e) cVar2.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList == null ? EmptyList.f87280a : arrayList;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList2 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList2 == null ? EmptyList.f87280a : arrayList2;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str4 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str4;
                    case 12:
                        TabEntity tabEntity = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data2 = tabEntity != null ? tabEntity.getData() : null;
                        if ((data2 != null ? data2.getSelectedMediaDetails() : null) != null && data2.getUnselectedMediaDetails() != null) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar3 = rVar.f59296e;
                        return Integer.valueOf(((kVar3.q() - (kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList3 = rVar.P;
                        ArrayList arrayList4 = new ArrayList();
                        for (s sVar : arrayList3) {
                            t tVar2 = sVar instanceof t ? (t) sVar : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList4.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList4, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        final int i5 = 3;
        this.x = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str4;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i6 = i5;
                z2 = false;
                boolean z2 = false;
                r rVar = this.b;
                switch (i6) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar2 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar2 != null) {
                            return (e) cVar2.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList == null ? EmptyList.f87280a : arrayList;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList2 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList2 == null ? EmptyList.f87280a : arrayList2;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str4 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str4;
                    case 12:
                        TabEntity tabEntity = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data2 = tabEntity != null ? tabEntity.getData() : null;
                        if ((data2 != null ? data2.getSelectedMediaDetails() : null) != null && data2.getUnselectedMediaDetails() != null) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar3 = rVar.f59296e;
                        return Integer.valueOf(((kVar3.q() - (kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList3 = rVar.P;
                        ArrayList arrayList4 = new ArrayList();
                        for (s sVar : arrayList3) {
                            t tVar2 = sVar instanceof t ? (t) sVar : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList4.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList4, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        final int i6 = 11;
        this.y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str4;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i7 = i6;
                z2 = false;
                boolean z2 = false;
                r rVar = this.b;
                switch (i7) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar2 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar2 != null) {
                            return (e) cVar2.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList == null ? EmptyList.f87280a : arrayList;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList2 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList2 == null ? EmptyList.f87280a : arrayList2;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str4 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str4;
                    case 12:
                        TabEntity tabEntity = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data2 = tabEntity != null ? tabEntity.getData() : null;
                        if ((data2 != null ? data2.getSelectedMediaDetails() : null) != null && data2.getUnselectedMediaDetails() != null) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar3 = rVar.f59296e;
                        return Integer.valueOf(((kVar3.q() - (kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList3 = rVar.P;
                        ArrayList arrayList4 = new ArrayList();
                        for (s sVar : arrayList3) {
                            t tVar2 = sVar instanceof t ? (t) sVar : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList4.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList4, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        this.z = new in.swiggy.android.mxn.feature.stackedwidget.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 200L);
        this.A = new in.swiggy.android.mxn.feature.stackedwidget.a(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 100L);
        final int i7 = 0;
        this.C = businessLine == BusinessLine.Dineout && iVar2.e() == TabType.TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW;
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((TabEntity) next).getData().isSelected());
        TabEntity tabEntity = (TabEntity) next;
        this.D = (tabEntity == null || (data = tabEntity.getData()) == null || (id = data.getId()) == null) ? "" : id;
        this.E = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str4;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i8 = i7;
                z2 = false;
                boolean z2 = false;
                r rVar = this.b;
                switch (i8) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar2 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar2 != null) {
                            return (e) cVar2.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList == null ? EmptyList.f87280a : arrayList;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList2 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList2 == null ? EmptyList.f87280a : arrayList2;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str4 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str4;
                    case 12:
                        TabEntity tabEntity2 = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data2 = tabEntity2 != null ? tabEntity2.getData() : null;
                        if ((data2 != null ? data2.getSelectedMediaDetails() : null) != null && data2.getUnselectedMediaDetails() != null) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar3 = rVar.f59296e;
                        return Integer.valueOf(((kVar3.q() - (kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList3 = rVar.P;
                        ArrayList arrayList4 = new ArrayList();
                        for (s sVar : arrayList3) {
                            t tVar2 = sVar instanceof t ? (t) sVar : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList4.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList4, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        this.F = this.r.e() == TabType.TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT || this.r.e() == TabType.TAB_TYPE_TEXT_ADJACENT_SQUARE;
        this.G = this.r.e() == TabType.TAB_TYPE_TEXT_ADJACENT_SQUARE;
        this.H = this.r.e() == TabType.TAB_TYPE_THEMED_IMAGE_WITH_TEXT_BELOW;
        Iterator it3 = this.f59295d.iterator();
        int i8 = 0;
        while (true) {
            i2 = -1;
            if (!it3.hasNext()) {
                i8 = -1;
                break;
            } else if (((TabEntity) it3.next()).getData().isSelected()) {
                break;
            } else {
                i8++;
            }
        }
        this.I = new ObservableInt(i8 < 0 ? 0 : i8);
        final int i9 = 12;
        this.J = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str4;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i10 = i9;
                z2 = false;
                boolean z2 = false;
                r rVar = this.b;
                switch (i10) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar2 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar2 != null) {
                            return (e) cVar2.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList == null ? EmptyList.f87280a : arrayList;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList2 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList2 == null ? EmptyList.f87280a : arrayList2;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str4 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str4;
                    case 12:
                        TabEntity tabEntity2 = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data2 = tabEntity2 != null ? tabEntity2.getData() : null;
                        if ((data2 != null ? data2.getSelectedMediaDetails() : null) != null && data2.getUnselectedMediaDetails() != null) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar3 = rVar.f59296e;
                        return Integer.valueOf(((kVar3.q() - (kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList3 = rVar.P;
                        ArrayList arrayList4 = new ArrayList();
                        for (s sVar : arrayList3) {
                            t tVar2 = sVar instanceof t ? (t) sVar : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList4.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList4, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        final int i10 = 13;
        this.K = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str4;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i11 = i10;
                z2 = false;
                boolean z2 = false;
                r rVar = this.b;
                switch (i11) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar2 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar2 != null) {
                            return (e) cVar2.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList == null ? EmptyList.f87280a : arrayList;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList2 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList2 == null ? EmptyList.f87280a : arrayList2;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str4 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str4;
                    case 12:
                        TabEntity tabEntity2 = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data2 = tabEntity2 != null ? tabEntity2.getData() : null;
                        if ((data2 != null ? data2.getSelectedMediaDetails() : null) != null && data2.getUnselectedMediaDetails() != null) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar3 = rVar.f59296e;
                        return Integer.valueOf(((kVar3.q() - (kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList3 = rVar.P;
                        ArrayList arrayList4 = new ArrayList();
                        for (s sVar : arrayList3) {
                            t tVar2 = sVar instanceof t ? (t) sVar : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList4.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList4, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        final int i11 = 14;
        this.L = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str4;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i12 = i11;
                z2 = false;
                boolean z2 = false;
                r rVar = this.b;
                switch (i12) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar2 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar2 != null) {
                            return (e) cVar2.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList == null ? EmptyList.f87280a : arrayList;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList2 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList2 == null ? EmptyList.f87280a : arrayList2;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str4 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str4;
                    case 12:
                        TabEntity tabEntity2 = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data2 = tabEntity2 != null ? tabEntity2.getData() : null;
                        if ((data2 != null ? data2.getSelectedMediaDetails() : null) != null && data2.getUnselectedMediaDetails() != null) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar3 = rVar.f59296e;
                        return Integer.valueOf(((kVar3.q() - (kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList3 = rVar.P;
                        ArrayList arrayList4 = new ArrayList();
                        for (s sVar : arrayList3) {
                            t tVar2 = sVar instanceof t ? (t) sVar : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList4.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList4, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        final int i12 = 15;
        this.M = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str4;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i13 = i12;
                z2 = false;
                boolean z2 = false;
                r rVar = this.b;
                switch (i13) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar2 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar2 != null) {
                            return (e) cVar2.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList == null ? EmptyList.f87280a : arrayList;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList2 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList2 == null ? EmptyList.f87280a : arrayList2;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str4 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str4;
                    case 12:
                        TabEntity tabEntity2 = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data2 = tabEntity2 != null ? tabEntity2.getData() : null;
                        if ((data2 != null ? data2.getSelectedMediaDetails() : null) != null && data2.getUnselectedMediaDetails() != null) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar3 = rVar.f59296e;
                        return Integer.valueOf(((kVar3.q() - (kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList3 = rVar.P;
                        ArrayList arrayList4 = new ArrayList();
                        for (s sVar : arrayList3) {
                            t tVar2 = sVar instanceof t ? (t) sVar : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList4.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList4, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        final int i13 = 16;
        this.N = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str4;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i14 = i13;
                z2 = false;
                boolean z2 = false;
                r rVar = this.b;
                switch (i14) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar2 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar2 != null) {
                            return (e) cVar2.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList == null ? EmptyList.f87280a : arrayList;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList2 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList2 == null ? EmptyList.f87280a : arrayList2;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str4 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str4;
                    case 12:
                        TabEntity tabEntity2 = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data2 = tabEntity2 != null ? tabEntity2.getData() : null;
                        if ((data2 != null ? data2.getSelectedMediaDetails() : null) != null && data2.getUnselectedMediaDetails() != null) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar3 = rVar.f59296e;
                        return Integer.valueOf(((kVar3.q() - (kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList3 = rVar.P;
                        ArrayList arrayList4 = new ArrayList();
                        for (s sVar : arrayList3) {
                            t tVar2 = sVar instanceof t ? (t) sVar : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList4.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList4, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        Iterator it4 = this.f59295d.iterator();
        int i14 = 0;
        while (it4.hasNext()) {
            if (((TabEntity) it4.next()).getData().isSelected()) {
                i2 = i14;
                break;
            }
            i14++;
        }
        Integer numValueOf2 = i2 < 0 ? null : Integer.valueOf(i2);
        this.O = new ObservableInt(numValueOf2 != null ? numValueOf2.intValue() : 0);
        List list2 = this.f59295d;
        ArrayList<s> arrayList = new ArrayList(b0.q(list2, 10));
        int i15 = 0;
        for (Object obj2 : list2) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                a0.p();
                throw null;
            }
            TabEntity tabEntity2 = (TabEntity) obj2;
            if (this.C) {
                analyticsData3 = tabEntity2.getAnalyticsData();
                th = null;
            } else {
                AnalyticsData analyticsData5 = tabEntity2.getAnalyticsData();
                if (analyticsData5 == null || (screenName = analyticsData5.getScreenName()) == null) {
                    analyticsData2 = this.f59303l;
                    if (analyticsData2 != null) {
                        screenName = analyticsData2.getScreenName();
                    } else {
                        screenName = null;
                    }
                    if (screenName == null) {
                        screenName = "";
                    }
                } else {
                    screenName = StringsKt.T(screenName) ? null : screenName;
                    if (screenName == null) {
                        analyticsData2 = this.f59303l;
                        if (analyticsData2 != null) {
                            screenName = analyticsData2.getScreenName();
                        } else {
                            screenName = null;
                        }
                        if (screenName == null) {
                            screenName = "";
                        }
                    }
                }
                String title = tabEntity2.getData().getTitle();
                String subTitle = tabEntity2.getData().getSubTitle();
                String string = StringsKt.u0(title + (subTitle == null ? "" : subTitle)).toString();
                BusinessLine businessLine2 = this.q;
                BusinessLine businessLine3 = BusinessLine.Dineout;
                if (businessLine2 == businessLine3 && (analyticsData4 = tabEntity2.getAnalyticsData()) != null && (value = analyticsData4.getValue()) != null) {
                    String value = StringsKt.T(value) ? null : value;
                    if (value != null) {
                        string = value;
                    }
                }
                String id2 = tabEntity2.getData().getId();
                AnalyticsData analyticsData6 = tabEntity2.getAnalyticsData();
                id2.getClass();
                String strC = kotlin.jvm.internal.m.r().c(androidx.compose.ui.unit.a.q("property_type", w.m(this.f59298g, "-->", id2)));
                BusinessLine businessLine4 = this.q;
                if ((businessLine4 == BusinessLine.Instamart || businessLine4 == businessLine3) && analyticsData6 != null && (context = analyticsData6.getContext()) != null) {
                    strC = context;
                }
                strC.getClass();
                AnalyticsData analyticsData7 = tabEntity2.getAnalyticsData();
                String impressionObjectName = (analyticsData7 == null || (impressionObjectName = analyticsData7.getImpressionObjectName()) == null) ? String.format("impression%s-tab", Arrays.copyOf(new Object[]{this.f59299h}, i4)) : impressionObjectName;
                AnalyticsData analyticsData8 = tabEntity2.getAnalyticsData();
                String clickObjectName = (analyticsData8 == null || (clickObjectName = analyticsData8.getClickObjectName()) == null) ? String.format("click%s-tab", Arrays.copyOf(new Object[]{this.f59299h}, i4)) : clickObjectName;
                Integer numValueOf3 = Integer.valueOf(i16);
                th = null;
                AnalyticsData analyticsData9 = this.f59303l;
                Map<String, String> extraData = analyticsData9 != null ? analyticsData9.getExtraData() : null;
                AnalyticsData analyticsData10 = tabEntity2.getAnalyticsData();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (analyticsData10 != null) {
                    if (extraData != null) {
                        linkedHashMap.putAll(extraData);
                    }
                    Map<String, String> extraData2 = analyticsData10.getExtraData();
                    if (extraData2 != null) {
                        linkedHashMap.putAll(extraData2);
                    }
                    linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, String.valueOf(i16));
                } else {
                    linkedHashMap.put("tab_type", this.r.e().name());
                }
                analyticsData3 = new AnalyticsData(screenName, string, strC, impressionObjectName, clickObjectName, numValueOf3, null, linkedHashMap, 64, null);
            }
            AnalyticsData analyticsData11 = analyticsData3;
            if (this.C) {
                Tab data2 = tabEntity2.getData();
                in.swiggy.android.analytics.interfaces.a aVar3 = this.f59300i;
                in.swiggy.android.mvvm.services.k kVar3 = this.f59296e;
                in.swiggy.android.commons.utils.contextservice.c cVar2 = this.u;
                if (cVar2 == null) {
                    com.google.gson.internal.c.t("IContextService is required for custom-sized stacked widget tabs");
                    throw th;
                }
                kVar2 = new c(data2, analyticsData11, aVar3, kVar3, cVar2, this.o, V3(), this.r, ((Number) this.L.getF87262a()).intValue(), ((Number) this.M.getF87262a()).intValue(), this.v, new o(this, 1, (byte) 0));
            } else {
                if (this.r.e() == TabType.TAB_TYPE_THEMED_IMAGE_WITH_TEXT_BELOW) {
                    tVar = new t(tabEntity2.getData(), analyticsData11, this.f59300i, new o(this, 0, (byte) 0));
                    i3 = 1;
                } else {
                    if (this.p || this.r.e() == TabType.TAB_TYPE_IMAGE_WITH_TEXT_BELOW || this.r.e() == TabType.TAB_TYPE_IMAGE_WITH_TEXT_BELOW_CENTERED) {
                        i3 = 1;
                        if (this.r.e() == TabType.TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_SQUARE) {
                            Tab data3 = tabEntity2.getData();
                            boolean z2 = i15 == 0;
                            in.swiggy.android.analytics.interfaces.a aVar4 = this.f59300i;
                            in.swiggy.android.mvvm.services.k kVar4 = this.f59296e;
                            in.swiggy.android.commonsui.utils.dls.g gVarV3 = V3();
                            in.swiggy.android.commonsui.utils.dls.a aVar5 = this.o;
                            BusinessLine businessLine5 = this.q;
                            o oVar = new o(this, 4, (byte) 0);
                            data3.getClass();
                            kVar4.getClass();
                            aVar4.getClass();
                            aVar5.getClass();
                            businessLine5.getClass();
                            hVar3 = new f(data3, z2, kVar4, analyticsData11, aVar4, aVar5, gVarV3, oVar, businessLine5, false, ThemeType.LIGHT);
                        } else {
                            hVar3 = new h(tabEntity2.getData(), i15 == 0, this.f59296e, analyticsData11, this.f59300i, this.o, V3(), new o(this, 5, (byte) 0), this.q, this.r.e() == TabType.TAB_TYPE_IMAGE_WITH_TEXT_BELOW_CENTERED, this.v);
                        }
                    } else if (this.r.e() == TabType.TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT) {
                        Tab data4 = tabEntity2.getData();
                        in.swiggy.android.analytics.interfaces.a aVar6 = this.f59300i;
                        in.swiggy.android.mvvm.services.k kVar5 = this.f59296e;
                        in.swiggy.android.commonsui.utils.dls.i iVar3 = this.n;
                        Integer numValueOf4 = Integer.valueOf(in.swiggy.android.mxn_common.b.gourmet_dark_placeholder);
                        if (this.q == BusinessLine.Dineout && in.swiggy.android.menu.header.s.w(this.v)) {
                            bucketKey$BucketKeyValue = th;
                            num = numValueOf4;
                        } else {
                            Throwable th2 = th;
                            bucketKey$BucketKeyValue = th2;
                            num = th2;
                        }
                        kVar2 = new k(aVar6, data4, analyticsData11, ((Boolean) this.J.getF87262a()).booleanValue(), kVar5, this.o, in.swiggy.android.commonsui.utils.dls.i.b(iVar3, bucketKey$BucketKeyValue, num, 1), new o(this, 6, (byte) 0));
                    } else {
                        if (this.r.e() == TabType.TAB_TYPE_TEXT_ADJACENT_SQUARE) {
                            i3 = 1;
                            nVar = new m(this.f59300i, tabEntity2.getData(), analyticsData11, ((Boolean) this.J.getF87262a()).booleanValue(), this.f59296e, this.o, in.swiggy.android.commonsui.utils.dls.i.b(this.n, null, (this.q == BusinessLine.Dineout && in.swiggy.android.menu.header.s.w(this.v)) ? Integer.valueOf(in.swiggy.android.mxn_common.b.gourmet_dark_placeholder) : null, 1), new o(this, 7, (byte) 0));
                        } else {
                            i3 = 1;
                            if (this.r.e() == TabType.TAB_TYPE_IMAGE_WITH_PROGRESS_BAR) {
                                hVar3 = new i(tabEntity2.getData(), i15 == 0, this.f59296e, analyticsData11, this.f59300i, this.o, V3(), new o(this, 8, (byte) 0), this.q, ((Number) this.K.getF87262a()).intValue(), this.r.a());
                            } else {
                                nVar = new n(tabEntity2.getData(), analyticsData11, this.f59300i, this.f59296e, new o(this, 9, (byte) 0), new o(this, i15));
                            }
                        }
                        hVar3 = nVar;
                    }
                    tVar = hVar3;
                }
                tVar.N(tabEntity2.getData().isSelected());
                arrayList.add(tVar);
                i4 = i3;
                i15 = i16;
            }
            tVar = kVar2;
            i3 = 1;
            tVar.N(tabEntity2.getData().isSelected());
            arrayList.add(tVar);
            i4 = i3;
            i15 = i16;
        }
        int i17 = i4;
        this.P = arrayList;
        final int i18 = 17;
        this.Q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str4;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i19 = i18;
                z2 = false;
                boolean z3 = false;
                r rVar = this.b;
                switch (i19) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar3 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar3 != null) {
                            return (e) cVar3.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList2 = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList2 == null ? EmptyList.f87280a : arrayList2;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList3 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList3 == null ? EmptyList.f87280a : arrayList3;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str4 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str4;
                    case 12:
                        TabEntity tabEntity3 = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data5 = tabEntity3 != null ? tabEntity3.getData() : null;
                        if ((data5 != null ? data5.getSelectedMediaDetails() : null) != null && data5.getUnselectedMediaDetails() != null) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar6 = rVar.f59296e;
                        return Integer.valueOf(((kVar6.q() - (kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList4 = rVar.P;
                        ArrayList arrayList5 = new ArrayList();
                        for (s sVar : arrayList4) {
                            t tVar2 = sVar instanceof t ? (t) sVar : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList5.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList5, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        if (this.r.e() == TabType.TAB_TYPE_IMAGE_WITH_PROGRESS_BAR) {
            b4(Y3());
        }
        ArrayList arrayList2 = new ArrayList();
        for (s sVar : arrayList) {
            in.swiggy.dls.componentkit.tabs.k kVarA = sVar instanceof k ? ((k) sVar).a() : null;
            if (kVarA != null) {
                arrayList2.add(kVarA);
            }
        }
        TextColor textColorP = in.swiggy.android.instamart_widgets.di.a.P(this.r.c(), TextColor.COLOR_BACKGROUND_SECONDARY);
        try {
            String str4 = this.s;
            numValueOf = str4 != null ? Integer.valueOf(Color.parseColor(str4)) : null;
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                Object next2 = it.next();
                s sVar2 = (s) next2;
                if ((sVar2 instanceof h) || (sVar2 instanceof i) || (sVar2 instanceof c)) {
                    obj = next2;
                    break;
                }
            }
        } catch (Exception unused) {
        }
        this.U = new in.swiggy.dls.componentkit.tabs.h(arrayList2, textColorP, null, numValueOf, 20);
        final int i19 = 2;
        this.V = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str5;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i110 = i19;
                z3 = false;
                boolean z3 = false;
                r rVar = this.b;
                switch (i110) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar3 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar3 != null) {
                            return (e) cVar3.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList3 = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList3 == null ? EmptyList.f87280a : arrayList3;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList4 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList4 == null ? EmptyList.f87280a : arrayList4;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str5 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str5;
                    case 12:
                        TabEntity tabEntity3 = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data5 = tabEntity3 != null ? tabEntity3.getData() : null;
                        if ((data5 != null ? data5.getSelectedMediaDetails() : null) != null && data5.getUnselectedMediaDetails() != null) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar6 = rVar.f59296e;
                        return Integer.valueOf(((kVar6.q() - (kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList5 = rVar.P;
                        ArrayList arrayList6 = new ArrayList();
                        for (s sVar3 : arrayList5) {
                            t tVar2 = sVar3 instanceof t ? (t) sVar3 : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList6.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList6, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        final int i20 = 4;
        this.W = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str5;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i110 = i20;
                z3 = false;
                boolean z3 = false;
                r rVar = this.b;
                switch (i110) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar3 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar3 != null) {
                            return (e) cVar3.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList3 = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList3 == null ? EmptyList.f87280a : arrayList3;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList4 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList4 == null ? EmptyList.f87280a : arrayList4;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str5 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str5;
                    case 12:
                        TabEntity tabEntity3 = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data5 = tabEntity3 != null ? tabEntity3.getData() : null;
                        if ((data5 != null ? data5.getSelectedMediaDetails() : null) != null && data5.getUnselectedMediaDetails() != null) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar6 = rVar.f59296e;
                        return Integer.valueOf(((kVar6.q() - (kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList5 = rVar.P;
                        ArrayList arrayList6 = new ArrayList();
                        for (s sVar3 : arrayList5) {
                            t tVar2 = sVar3 instanceof t ? (t) sVar3 : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList6.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList6, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        final int i21 = 5;
        this.X = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str5;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i110 = i21;
                z3 = false;
                boolean z3 = false;
                r rVar = this.b;
                switch (i110) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar3 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar3 != null) {
                            return (e) cVar3.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList3 = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList3 == null ? EmptyList.f87280a : arrayList3;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList4 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList4 == null ? EmptyList.f87280a : arrayList4;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str5 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str5;
                    case 12:
                        TabEntity tabEntity3 = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data5 = tabEntity3 != null ? tabEntity3.getData() : null;
                        if ((data5 != null ? data5.getSelectedMediaDetails() : null) != null && data5.getUnselectedMediaDetails() != null) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar6 = rVar.f59296e;
                        return Integer.valueOf(((kVar6.q() - (kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList5 = rVar.P;
                        ArrayList arrayList6 = new ArrayList();
                        for (s sVar3 : arrayList5) {
                            t tVar2 = sVar3 instanceof t ? (t) sVar3 : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList6.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList6, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        final int i22 = 6;
        this.Y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str5;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i110 = i22;
                z3 = false;
                boolean z3 = false;
                r rVar = this.b;
                switch (i110) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar3 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar3 != null) {
                            return (e) cVar3.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList3 = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList3 == null ? EmptyList.f87280a : arrayList3;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList4 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList4 == null ? EmptyList.f87280a : arrayList4;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str5 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str5;
                    case 12:
                        TabEntity tabEntity3 = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data5 = tabEntity3 != null ? tabEntity3.getData() : null;
                        if ((data5 != null ? data5.getSelectedMediaDetails() : null) != null && data5.getUnselectedMediaDetails() != null) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar6 = rVar.f59296e;
                        return Integer.valueOf(((kVar6.q() - (kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList5 = rVar.P;
                        ArrayList arrayList6 = new ArrayList();
                        for (s sVar3 : arrayList5) {
                            t tVar2 = sVar3 instanceof t ? (t) sVar3 : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList6.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList6, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        final int i23 = 7;
        this.Z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str5;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i110 = i23;
                z3 = false;
                boolean z3 = false;
                r rVar = this.b;
                switch (i110) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar3 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar3 != null) {
                            return (e) cVar3.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList3 = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList3 == null ? EmptyList.f87280a : arrayList3;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList4 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList4 == null ? EmptyList.f87280a : arrayList4;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str5 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str5;
                    case 12:
                        TabEntity tabEntity3 = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data5 = tabEntity3 != null ? tabEntity3.getData() : null;
                        if ((data5 != null ? data5.getSelectedMediaDetails() : null) != null && data5.getUnselectedMediaDetails() != null) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar6 = rVar.f59296e;
                        return Integer.valueOf(((kVar6.q() - (kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList5 = rVar.P;
                        ArrayList arrayList6 = new ArrayList();
                        for (s sVar3 : arrayList5) {
                            t tVar2 = sVar3 instanceof t ? (t) sVar3 : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList6.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList6, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        final int i24 = 8;
        this.c0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str5;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i110 = i24;
                z3 = false;
                boolean z3 = false;
                r rVar = this.b;
                switch (i110) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar3 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar3 != null) {
                            return (e) cVar3.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList3 = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList3 == null ? EmptyList.f87280a : arrayList3;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList4 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList4 == null ? EmptyList.f87280a : arrayList4;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str5 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str5;
                    case 12:
                        TabEntity tabEntity3 = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data5 = tabEntity3 != null ? tabEntity3.getData() : null;
                        if ((data5 != null ? data5.getSelectedMediaDetails() : null) != null && data5.getUnselectedMediaDetails() != null) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar6 = rVar.f59296e;
                        return Integer.valueOf(((kVar6.q() - (kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList5 = rVar.P;
                        ArrayList arrayList6 = new ArrayList();
                        for (s sVar3 : arrayList5) {
                            t tVar2 = sVar3 instanceof t ? (t) sVar3 : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList6.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList6, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        final int i25 = 9;
        this.p0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str5;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i110 = i25;
                z3 = false;
                boolean z3 = false;
                r rVar = this.b;
                switch (i110) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar3 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar3 != null) {
                            return (e) cVar3.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList3 = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList3 == null ? EmptyList.f87280a : arrayList3;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList4 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList4 == null ? EmptyList.f87280a : arrayList4;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str5 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str5;
                    case 12:
                        TabEntity tabEntity3 = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data5 = tabEntity3 != null ? tabEntity3.getData() : null;
                        if ((data5 != null ? data5.getSelectedMediaDetails() : null) != null && data5.getUnselectedMediaDetails() != null) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar6 = rVar.f59296e;
                        return Integer.valueOf(((kVar6.q() - (kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList5 = rVar.P;
                        ArrayList arrayList6 = new ArrayList();
                        for (s sVar3 : arrayList5) {
                            t tVar2 = sVar3 instanceof t ? (t) sVar3 : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList6.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList6, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        final int i26 = 10;
        this.A0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV2;
                in.swiggy.android.apputils.models.c numOfSessionsForShimmerV3;
                String str5;
                in.swiggy.dls.im.componentkit.stackedWidget.e eVar;
                int i110 = i26;
                z3 = false;
                boolean z3 = false;
                r rVar = this.b;
                switch (i110) {
                    case 0:
                        r rVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(rVar2);
                        TabGroupViewModel$showShimmerOnIdle$2$1 tabGroupViewModel$showShimmerOnIdle$2$1 = new TabGroupViewModel$showShimmerOnIdle$2$1(1, rVar2, r.class, "showToolTipOnIdle", "showToolTipOnIdle(Landroid/view/View;)V", 0);
                        viewModelScope.getClass();
                        return new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, tabGroupViewModel$showShimmerOnIdle$2$1);
                    case 1:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar4 = rVar.f59302k;
                        return Integer.valueOf(hVar4 != null ? hVar4.getNumOfSeqForShimmerAnim() : 2);
                    case 2:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(rVar.P);
                        c cVar3 = objFirstOrNull instanceof c ? (c) objFirstOrNull : null;
                        if (cVar3 != null) {
                            return (e) cVar3.n.getF87262a();
                        }
                        return null;
                    case 3:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar5 = rVar.f59302k;
                        return Integer.valueOf((hVar5 == null || (numOfSessionsForShimmerV2 = hVar5.getNumOfSessionsForShimmerV2()) == null) ? 10 : ((Number) numOfSessionsForShimmerV2.getValue()).intValue());
                    case 4:
                        e eVarS3 = rVar.S3();
                        return Integer.valueOf(eVarS3 != null ? eVarS3.b.f59241a : 0);
                    case 5:
                        e eVarS4 = rVar.S3();
                        return Integer.valueOf(eVarS4 != null ? eVarS4.b.b : 0);
                    case 6:
                        e eVarS5 = rVar.S3();
                        ArrayList arrayList3 = eVarS5 != null ? eVarS5.b.f59242c : null;
                        return arrayList3 == null ? EmptyList.f87280a : arrayList3;
                    case 7:
                        e eVarS6 = rVar.S3();
                        return Integer.valueOf(eVarS6 != null ? eVarS6.f59243a.f59241a : 0);
                    case 8:
                        e eVarS7 = rVar.S3();
                        return Integer.valueOf(eVarS7 != null ? eVarS7.f59243a.b : 0);
                    case 9:
                        e eVarS8 = rVar.S3();
                        ArrayList arrayList4 = eVarS8 != null ? eVarS8.f59243a.f59242c : null;
                        return arrayList4 == null ? EmptyList.f87280a : arrayList4;
                    case 10:
                        e eVarS9 = rVar.S3();
                        if (eVarS9 != null) {
                            e eVar2 = rVar.C ? eVarS9 : null;
                            if (eVar2 != null) {
                                return eVar2.f59244c;
                            }
                        }
                        return new Rect();
                    case 11:
                        in.swiggy.android.mxn.feature.stackedwidget.h hVar6 = rVar.f59302k;
                        return (hVar6 == null || (numOfSessionsForShimmerV3 = hVar6.getNumOfSessionsForShimmerV2()) == null || (str5 = numOfSessionsForShimmerV3.getCom.payu.threeDS2.constants.PayU3DS2Constants.KEY java.lang.String()) == null) ? "" : str5;
                    case 12:
                        TabEntity tabEntity3 = (TabEntity) CollectionsKt.firstOrNull(rVar.f59295d);
                        Tab data5 = tabEntity3 != null ? tabEntity3.getData() : null;
                        if ((data5 != null ? data5.getSelectedMediaDetails() : null) != null && data5.getUnselectedMediaDetails() != null) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 13:
                        in.swiggy.android.mvvm.services.k kVar6 = rVar.f59296e;
                        return Integer.valueOf(((kVar6.q() - (kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) * 2)) - kVar6.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) / Math.min(rVar.f59295d.size(), 3));
                    case 14:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
                    case 15:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp));
                    case 16:
                        return Integer.valueOf(rVar.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    default:
                        if (!rVar.H) {
                            return null;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(rVar.n, 0, false, null, false, 31);
                        ArrayList<s> arrayList5 = rVar.P;
                        ArrayList arrayList6 = new ArrayList();
                        for (s sVar3 : arrayList5) {
                            t tVar2 = sVar3 instanceof t ? (t) sVar3 : null;
                            if (tVar2 == null) {
                                eVar = null;
                            } else {
                                Tab tab = tVar2.f59305a;
                                eVar = new in.swiggy.dls.im.componentkit.stackedWidget.e(tab.getId(), tab.getTitle(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), rVar.o, gVarC), tab.getSelectedTextColor(), tab.getUnselectedTextColor(), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor());
                            }
                            if (eVar != null) {
                                arrayList6.add(eVar);
                            }
                        }
                        return new in.swiggy.dls.im.componentkit.stackedWidget.m(arrayList6, new o(rVar, 2, (byte) 0), new o(rVar, 3, (byte) 0));
                }
            }
        });
        it = this.P.iterator();
        s sVar3 = (s) obj;
        int i27 = sVar3 != null ? i17 : 0;
        if (sVar3 != null && (tabE = sVar3.E()) != null) {
            tabE.getUnselectedBorderColor();
        }
        int i28 = (i27 != 0 || this.r.e() == TabType.TAB_TYPE_THEMED_IMAGE_WITH_TEXT_BELOW) ? i17 : 0;
        this.C0 = i28 != 0 ? 0 : this.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        this.c1 = i28 != 0 ? 0 : this.f59296e.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        this.e1 = new in.swiggy.android.listingkit.f((List) this.P, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
        this.g1 = new ObservableInt(0);
        this.p1 = new ObservableInt(0);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0093  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x009f -> B:31:0x00a2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object R3(double r12, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.mxn.feature.stackedwidget.tabs.r.R3(double, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final e S3() {
        return (e) this.V.getF87262a();
    }

    public final void T3(String str) {
        str.getClass();
        int i2 = 0;
        for (Object obj : this.P) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            s sVar = (s) obj;
            sVar.N(Intrinsics.e(sVar.E().getId(), str));
            if (Intrinsics.e(sVar.E().getId(), str)) {
                this.g1.f(i2);
                if (this.C) {
                    this.O.f(i2);
                }
                if (this.H) {
                    this.I.f(i2);
                }
                in.swiggy.android.mxn.feature.stackedwidget.m mVar = this.t;
                if (mVar != null) {
                    mVar.invoke(sVar.E().getParentBackgroundColor());
                }
            }
            i2 = i3;
        }
        this.f59297f.invoke(str);
        if (this.r.e() == TabType.TAB_TYPE_IMAGE_WITH_PROGRESS_BAR) {
            this.T = 0L;
            b4(Y3());
        }
    }

    public final void U3() {
        ObjectAnimator objectAnimator;
        u1 u1Var = this.R;
        if ((u1Var == null || !u1Var.a()) && this.T > 0) {
            return;
        }
        long jY3 = Y3() - (this.S > 0 ? System.currentTimeMillis() - this.S : 0L);
        this.T = jY3 >= 0 ? jY3 : 0L;
        u1 u1Var2 = this.R;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        i iVarX3 = X3();
        if (iVarX3 != null) {
            iVarX3.o = true;
            in.swiggy.android.imshoppinglist.databinding.f fVar = iVarX3.n;
            if (fVar == null || (objectAnimator = ((StackedWidgetImageProgressBarTab) fVar.b).f84244k) == null) {
                return;
            }
            objectAnimator.pause();
        }
    }

    public final in.swiggy.android.commonsui.utils.dls.g V3() {
        Integer numValueOf = Integer.valueOf(in.swiggy.android.mxn_common.b.gourmet_dark_placeholder);
        if (this.q != BusinessLine.Dineout || !in.swiggy.android.menu.header.s.w(this.v)) {
            numValueOf = null;
        }
        in.swiggy.android.commonsui.utils.dls.i iVar = this.n;
        return numValueOf != null ? in.swiggy.android.commonsui.utils.dls.i.c(iVar, numValueOf.intValue(), false, null, false, 30) : in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 31);
    }

    public final void W3() {
        ObjectAnimator objectAnimator;
        if (this.r.e() != TabType.TAB_TYPE_IMAGE_WITH_PROGRESS_BAR) {
            return;
        }
        u1 u1Var = this.R;
        if (u1Var == null || !u1Var.a()) {
            i iVarX3 = X3();
            if (iVarX3 != null) {
                iVarX3.o = false;
                in.swiggy.android.imshoppinglist.databinding.f fVar = iVarX3.n;
                if (fVar != null && (objectAnimator = ((StackedWidgetImageProgressBarTab) fVar.b).f84244k) != null) {
                    objectAnimator.resume();
                }
            }
            long jY3 = this.T;
            if (jY3 <= 0) {
                jY3 = Y3();
            }
            b4(jY3);
            this.T = 0L;
        }
    }

    public final i X3() {
        Object next;
        Iterator it = this.P.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            s sVar = (s) next;
            if ((sVar instanceof i) && ((i) sVar).f59257a.isSelected()) {
                break;
            }
        }
        if (next instanceof i) {
            return (i) next;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050 A[RETURN] */
    public final long Y3() {
        Object next;
        in.swiggy.android.tejas.feature.home.model.stackedwidget.b bVarA;
        int iD;
        Tab tabE;
        AutoscrollConfig autoScrollConfig;
        Iterator it = this.P.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((s) next).E().isSelected());
        s sVar = (s) next;
        if (sVar == null || (tabE = sVar.E()) == null || (autoScrollConfig = tabE.getAutoScrollConfig()) == null) {
            bVarA = this.r.a();
            if (bVarA != null) {
                return 5000L;
            }
            iD = bVarA.d();
        } else {
            int durationInSec = autoScrollConfig.getDurationInSec();
            Integer numValueOf = durationInSec > 0 ? Integer.valueOf(durationInSec) : null;
            if (numValueOf != null) {
                iD = numValueOf.intValue();
            } else {
                bVarA = this.r.a();
                if (bVarA != null) {
                    return 5000L;
                }
                iD = bVarA.d();
            }
        }
        return iD;
    }

    public final void Z3(int i2, in.swiggy.android.mxn.feature.stackedwidget.a aVar, Function0 function0) {
        ArrayList arrayList = this.P;
        if (i2 >= Math.min(arrayList.size(), 4)) {
            function0.invoke();
            return;
        }
        s sVar = (s) arrayList.get(i2);
        if (sVar instanceof n) {
            n nVar = (n) sVar;
            aVar.getClass();
            if (!nVar.f59286g) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(aVar.f59135a, aVar.b);
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.dodigitalmenu.view.a(valueAnimatorOfFloat, new Ref$BooleanRef(), aVar, nVar));
                if (valueAnimatorOfFloat.isRunning()) {
                    valueAnimatorOfFloat.end();
                }
                valueAnimatorOfFloat.start();
            }
            nVar.f59290k = new com.moengage.richnotification.internal.b(this, i2, aVar, function0, 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0093, code lost:
    
        if (r9.s() == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a4(ContinuationImpl continuationImpl) {
        TabGroupViewModel$showShimmer$1 tabGroupViewModel$showShimmer$1;
        if (continuationImpl instanceof TabGroupViewModel$showShimmer$1) {
            tabGroupViewModel$showShimmer$1 = (TabGroupViewModel$showShimmer$1) continuationImpl;
            int i2 = tabGroupViewModel$showShimmer$1.f59222c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tabGroupViewModel$showShimmer$1.f59222c = i2 - Integer.MIN_VALUE;
            } else {
                tabGroupViewModel$showShimmer$1 = new TabGroupViewModel$showShimmer$1(this, continuationImpl);
            }
        } else {
            tabGroupViewModel$showShimmer$1 = new TabGroupViewModel$showShimmer$1(this, continuationImpl);
        }
        Object obj = tabGroupViewModel$showShimmer$1.f59221a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = tabGroupViewModel$showShimmer$1.f59222c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            tabGroupViewModel$showShimmer$1.f59222c = 1;
            if (kotlinx.coroutines.n.l(500L, tabGroupViewModel$showShimmer$1) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        in.swiggy.android.mndutils.h hVar = this.f59304m;
        if (!hVar.b) {
            Lazy lazy = this.y;
            String str = (String) lazy.getF87262a();
            SharedPreferences sharedPreferences = this.f59301j;
            sharedPreferences.edit().putInt((String) lazy.getF87262a(), sharedPreferences.getInt(str, 0) + 1).apply();
            hVar.b = true;
        }
        hVar.f57130a.put(this.f59298g, Boolean.TRUE);
        tabGroupViewModel$showShimmer$1.f59222c = 2;
        kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(tabGroupViewModel$showShimmer$1));
        mVar.t();
        this.B = true;
        Z3(0, this.z, new q(this, mVar));
    }

    public final void b4(long j2) {
        u1 u1Var = this.R;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.S = System.currentTimeMillis();
        this.R = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new TabGroupViewModel$startAutoAdvance$1(j2, this, null), 3);
    }
}
