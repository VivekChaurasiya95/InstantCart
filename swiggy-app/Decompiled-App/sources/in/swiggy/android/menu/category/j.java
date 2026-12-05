package in.swiggy.android.menu.category;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a {
    public static final /* synthetic */ kotlin.reflect.k[] w;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.virtualcombos.model.a f55700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f55701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f55702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f55703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f55704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f55705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.listingkit.handlers.a f55706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f55707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f55708l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f55709m;
    public in.swiggy.android.commons.utils.a n;
    public final g o;
    public String p;
    public final String q;
    public final ObservableBoolean r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final in.swiggy.android.dosplitbill.presentation.ui.c v;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(j.class, "itemsCount", "getItemsCount()I", 0);
        q.f87457a.getClass();
        w = new kotlin.reflect.k[]{mutablePropertyReference1Impl};
    }

    public j(in.swiggy.android.tejas.feature.menu.virtualcombos.model.a aVar, ArrayList arrayList, AnalyticsData analyticsData, boolean z, boolean z2) {
        String strD;
        aVar.getClass();
        this.f55700d = aVar;
        this.f55701e = arrayList;
        this.f55702f = analyticsData;
        this.f55703g = z;
        this.f55704h = z2;
        final int i2 = 1;
        this.f55705i = true;
        g gVar = new g(Integer.valueOf(!aVar.d().isEmpty() ? aVar.d().size() : aVar.c()), this, i2);
        this.o = gVar;
        kotlin.reflect.k[] kVarArr = w;
        final int i3 = 0;
        kVarArr[0].getClass();
        if (((Number) ((Comparable) gVar.b)).intValue() > 0) {
            String strD2 = aVar.e().getTitle();
            kVarArr[0].getClass();
            strD = strD2 + " (" + ((Number) ((Comparable) gVar.b)).intValue() + ")";
        } else {
            strD = aVar.e().getTitle();
        }
        this.p = strD;
        this.q = aVar.e().getSubTitle();
        this.r = new ObservableBoolean(this.f55703g);
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.category.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                j jVar = this.b;
                switch (i4) {
                    case 0:
                        SeparatorStyle separatorStyleF = jVar.f55700d.f();
                        if (separatorStyleF == null) {
                            separatorStyleF = new SeparatorStyle("#0D02060C", 16.0f, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null), null, 8, null);
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar = jVar.f55709m;
                        if (cVar != null) {
                            return new in.swiggy.android.widget.commons.i(separatorStyleF, cVar);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        HeaderStyling headerStyling = jVar.f55700d.e().getHeaderStyling();
                        if (headerStyling == null) {
                            headerStyling = new HeaderStyling(new Padding(16.0f, 16.0f, 16.0f, 16.0f), null, "text_color_highest_emphasis", null, LabelFont.DlsHeader4, null, false, null, null, null, null, null, 4074, null);
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = jVar.f55709m;
                        if (cVar2 != null) {
                            return new in.swiggy.android.widget.commons.b(headerStyling, cVar2);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    default:
                        float f2 = ((in.swiggy.android.widget.commons.b) jVar.t.getF87262a()).f69516d;
                        in.swiggy.android.mvvm.services.k kVar = jVar.f55708l;
                        if (kVar != null) {
                            return Float.valueOf(f2 + kVar.n(in.swiggy.android.commonsui.ui.g.dimen_2dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                }
            }
        });
        this.t = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.category.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                j jVar = this.b;
                switch (i4) {
                    case 0:
                        SeparatorStyle separatorStyleF = jVar.f55700d.f();
                        if (separatorStyleF == null) {
                            separatorStyleF = new SeparatorStyle("#0D02060C", 16.0f, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null), null, 8, null);
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar = jVar.f55709m;
                        if (cVar != null) {
                            return new in.swiggy.android.widget.commons.i(separatorStyleF, cVar);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        HeaderStyling headerStyling = jVar.f55700d.e().getHeaderStyling();
                        if (headerStyling == null) {
                            headerStyling = new HeaderStyling(new Padding(16.0f, 16.0f, 16.0f, 16.0f), null, "text_color_highest_emphasis", null, LabelFont.DlsHeader4, null, false, null, null, null, null, null, 4074, null);
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = jVar.f55709m;
                        if (cVar2 != null) {
                            return new in.swiggy.android.widget.commons.b(headerStyling, cVar2);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    default:
                        float f2 = ((in.swiggy.android.widget.commons.b) jVar.t.getF87262a()).f69516d;
                        in.swiggy.android.mvvm.services.k kVar = jVar.f55708l;
                        if (kVar != null) {
                            return Float.valueOf(f2 + kVar.n(in.swiggy.android.commonsui.ui.g.dimen_2dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                }
            }
        });
        final int i4 = 2;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.category.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                j jVar = this.b;
                switch (i5) {
                    case 0:
                        SeparatorStyle separatorStyleF = jVar.f55700d.f();
                        if (separatorStyleF == null) {
                            separatorStyleF = new SeparatorStyle("#0D02060C", 16.0f, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null), null, 8, null);
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar = jVar.f55709m;
                        if (cVar != null) {
                            return new in.swiggy.android.widget.commons.i(separatorStyleF, cVar);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        HeaderStyling headerStyling = jVar.f55700d.e().getHeaderStyling();
                        if (headerStyling == null) {
                            headerStyling = new HeaderStyling(new Padding(16.0f, 16.0f, 16.0f, 16.0f), null, "text_color_highest_emphasis", null, LabelFont.DlsHeader4, null, false, null, null, null, null, null, 4074, null);
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = jVar.f55709m;
                        if (cVar2 != null) {
                            return new in.swiggy.android.widget.commons.b(headerStyling, cVar2);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    default:
                        float f2 = ((in.swiggy.android.widget.commons.b) jVar.t.getF87262a()).f69516d;
                        in.swiggy.android.mvvm.services.k kVar = jVar.f55708l;
                        if (kVar != null) {
                            return Float.valueOf(f2 + kVar.n(in.swiggy.android.commonsui.ui.g.dimen_2dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                }
            }
        });
        this.v = new in.swiggy.android.dosplitbill.presentation.ui.c(15);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f55707k;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f55702f;
    }
}
