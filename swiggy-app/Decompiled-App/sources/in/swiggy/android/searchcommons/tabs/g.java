package in.swiggy.android.searchcommons.tabs;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabBadge;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public class g extends k {
    public final boolean A;
    public in.swiggy.android.commonsui.utils.dls.j B;
    public in.swiggy.android.instamart.repository.k C;
    public in.swiggy.android.commonsui.utils.dls.a D;
    public in.swiggy.android.commons.utils.contextservice.c E;
    public final ObservableField F;
    public final ObservableField G;
    public final ObservableField H;
    public final ObservableInt I;
    public final ObservableInt J;
    public final ObservableInt K;
    public final ObservableBoolean L;
    public final ObservableField M;
    public final ObservableField N;
    public final Lazy O;
    public final Lazy P;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy U;
    public final Lazy V;
    public final Lazy W;
    public final Lazy X;
    public final Lazy Y;
    public final Tab w;
    public final String x;
    public final Function2 y;
    public final boolean z;

    /* JADX WARN: Illegal instructions before constructor call */
    public g(Tab tab, String str, Function2 function2, int i2, AnalyticsData analyticsData, int i3, boolean z, boolean z2) {
        tab.getClass();
        String title = tab.getTitle();
        boolean zIsSelected = tab.isSelected();
        super(tab, title, zIsSelected, i2, analyticsData, function2, 192);
        this.w = tab;
        this.x = str;
        this.y = function2;
        this.z = z;
        this.A = z2;
        tab.getId();
        this.F = new ObservableField("");
        this.G = new ObservableField("");
        this.H = new ObservableField(tab.getTitle());
        this.I = new ObservableInt(i3);
        final int i4 = 0;
        this.J = new ObservableInt(0);
        this.K = new ObservableInt(0);
        this.L = new ObservableBoolean(false);
        this.M = new ObservableField(TextStyleV2.OVERLINE_SMALL_NEUTRAL_MEDIUM);
        this.N = new ObservableField();
        this.O = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z3;
                int i5 = i4;
                float f2 = 1.0f;
                g gVar = this.b;
                switch (i5) {
                    case 0:
                        float fS = gVar.a().s(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        return Float.valueOf(gVar.a().q() / (fS >= 1.0f ? fS : 1.0f));
                    case 1:
                        return new ObservableInt(gVar.h());
                    case 2:
                        return gVar.a().f(in.swiggy.android.commonsui.ui.h.image_placeholder);
                    case 3:
                        if (gVar.A) {
                            f2 = 0.5625f;
                        } else {
                            in.swiggy.android.commons.utils.contextservice.c cVar = gVar.E;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                            float fT = bVar.t();
                            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                z3 = false;
                            } else {
                                in.swiggy.android.commons.utils.j jVar = bVar.b;
                                z3 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
                            }
                            if (z3) {
                                f2 = 0.75f;
                            }
                        }
                        return Float.valueOf(f2);
                    case 4:
                        return Float.valueOf(((Number) gVar.P.getF87262a()).floatValue() * (((Number) gVar.O.getF87262a()).floatValue() / 375.0f));
                    case 5:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_52dp)));
                    case 6:
                        return new ObservableInt(gVar.i());
                    case 7:
                        return Integer.valueOf(gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                    case 8:
                        return Integer.valueOf(gVar.A ? ((Number) gVar.T.getF87262a()).intValue() : (int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_56dp)));
                    case 9:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                    default:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_10dp)));
                }
            }
        });
        final int i5 = 3;
        this.P = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z3;
                int i6 = i5;
                float f2 = 1.0f;
                g gVar = this.b;
                switch (i6) {
                    case 0:
                        float fS = gVar.a().s(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        return Float.valueOf(gVar.a().q() / (fS >= 1.0f ? fS : 1.0f));
                    case 1:
                        return new ObservableInt(gVar.h());
                    case 2:
                        return gVar.a().f(in.swiggy.android.commonsui.ui.h.image_placeholder);
                    case 3:
                        if (gVar.A) {
                            f2 = 0.5625f;
                        } else {
                            in.swiggy.android.commons.utils.contextservice.c cVar = gVar.E;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                            float fT = bVar.t();
                            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                z3 = false;
                            } else {
                                in.swiggy.android.commons.utils.j jVar = bVar.b;
                                z3 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
                            }
                            if (z3) {
                                f2 = 0.75f;
                            }
                        }
                        return Float.valueOf(f2);
                    case 4:
                        return Float.valueOf(((Number) gVar.P.getF87262a()).floatValue() * (((Number) gVar.O.getF87262a()).floatValue() / 375.0f));
                    case 5:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_52dp)));
                    case 6:
                        return new ObservableInt(gVar.i());
                    case 7:
                        return Integer.valueOf(gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                    case 8:
                        return Integer.valueOf(gVar.A ? ((Number) gVar.T.getF87262a()).intValue() : (int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_56dp)));
                    case 9:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                    default:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_10dp)));
                }
            }
        });
        final int i6 = 4;
        this.Q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z3;
                int i7 = i6;
                float f2 = 1.0f;
                g gVar = this.b;
                switch (i7) {
                    case 0:
                        float fS = gVar.a().s(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        return Float.valueOf(gVar.a().q() / (fS >= 1.0f ? fS : 1.0f));
                    case 1:
                        return new ObservableInt(gVar.h());
                    case 2:
                        return gVar.a().f(in.swiggy.android.commonsui.ui.h.image_placeholder);
                    case 3:
                        if (gVar.A) {
                            f2 = 0.5625f;
                        } else {
                            in.swiggy.android.commons.utils.contextservice.c cVar = gVar.E;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                            float fT = bVar.t();
                            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                z3 = false;
                            } else {
                                in.swiggy.android.commons.utils.j jVar = bVar.b;
                                z3 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
                            }
                            if (z3) {
                                f2 = 0.75f;
                            }
                        }
                        return Float.valueOf(f2);
                    case 4:
                        return Float.valueOf(((Number) gVar.P.getF87262a()).floatValue() * (((Number) gVar.O.getF87262a()).floatValue() / 375.0f));
                    case 5:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_52dp)));
                    case 6:
                        return new ObservableInt(gVar.i());
                    case 7:
                        return Integer.valueOf(gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                    case 8:
                        return Integer.valueOf(gVar.A ? ((Number) gVar.T.getF87262a()).intValue() : (int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_56dp)));
                    case 9:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                    default:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_10dp)));
                }
            }
        });
        final int i7 = 5;
        this.R = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z3;
                int i8 = i7;
                float f2 = 1.0f;
                g gVar = this.b;
                switch (i8) {
                    case 0:
                        float fS = gVar.a().s(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        return Float.valueOf(gVar.a().q() / (fS >= 1.0f ? fS : 1.0f));
                    case 1:
                        return new ObservableInt(gVar.h());
                    case 2:
                        return gVar.a().f(in.swiggy.android.commonsui.ui.h.image_placeholder);
                    case 3:
                        if (gVar.A) {
                            f2 = 0.5625f;
                        } else {
                            in.swiggy.android.commons.utils.contextservice.c cVar = gVar.E;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                            float fT = bVar.t();
                            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                z3 = false;
                            } else {
                                in.swiggy.android.commons.utils.j jVar = bVar.b;
                                z3 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
                            }
                            if (z3) {
                                f2 = 0.75f;
                            }
                        }
                        return Float.valueOf(f2);
                    case 4:
                        return Float.valueOf(((Number) gVar.P.getF87262a()).floatValue() * (((Number) gVar.O.getF87262a()).floatValue() / 375.0f));
                    case 5:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_52dp)));
                    case 6:
                        return new ObservableInt(gVar.i());
                    case 7:
                        return Integer.valueOf(gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                    case 8:
                        return Integer.valueOf(gVar.A ? ((Number) gVar.T.getF87262a()).intValue() : (int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_56dp)));
                    case 9:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                    default:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_10dp)));
                }
            }
        });
        final int i8 = 6;
        this.S = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z3;
                int i9 = i8;
                float f2 = 1.0f;
                g gVar = this.b;
                switch (i9) {
                    case 0:
                        float fS = gVar.a().s(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        return Float.valueOf(gVar.a().q() / (fS >= 1.0f ? fS : 1.0f));
                    case 1:
                        return new ObservableInt(gVar.h());
                    case 2:
                        return gVar.a().f(in.swiggy.android.commonsui.ui.h.image_placeholder);
                    case 3:
                        if (gVar.A) {
                            f2 = 0.5625f;
                        } else {
                            in.swiggy.android.commons.utils.contextservice.c cVar = gVar.E;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                            float fT = bVar.t();
                            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                z3 = false;
                            } else {
                                in.swiggy.android.commons.utils.j jVar = bVar.b;
                                z3 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
                            }
                            if (z3) {
                                f2 = 0.75f;
                            }
                        }
                        return Float.valueOf(f2);
                    case 4:
                        return Float.valueOf(((Number) gVar.P.getF87262a()).floatValue() * (((Number) gVar.O.getF87262a()).floatValue() / 375.0f));
                    case 5:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_52dp)));
                    case 6:
                        return new ObservableInt(gVar.i());
                    case 7:
                        return Integer.valueOf(gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                    case 8:
                        return Integer.valueOf(gVar.A ? ((Number) gVar.T.getF87262a()).intValue() : (int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_56dp)));
                    case 9:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                    default:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_10dp)));
                }
            }
        });
        final int i9 = 7;
        this.T = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z3;
                int i10 = i9;
                float f2 = 1.0f;
                g gVar = this.b;
                switch (i10) {
                    case 0:
                        float fS = gVar.a().s(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        return Float.valueOf(gVar.a().q() / (fS >= 1.0f ? fS : 1.0f));
                    case 1:
                        return new ObservableInt(gVar.h());
                    case 2:
                        return gVar.a().f(in.swiggy.android.commonsui.ui.h.image_placeholder);
                    case 3:
                        if (gVar.A) {
                            f2 = 0.5625f;
                        } else {
                            in.swiggy.android.commons.utils.contextservice.c cVar = gVar.E;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                            float fT = bVar.t();
                            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                z3 = false;
                            } else {
                                in.swiggy.android.commons.utils.j jVar = bVar.b;
                                z3 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
                            }
                            if (z3) {
                                f2 = 0.75f;
                            }
                        }
                        return Float.valueOf(f2);
                    case 4:
                        return Float.valueOf(((Number) gVar.P.getF87262a()).floatValue() * (((Number) gVar.O.getF87262a()).floatValue() / 375.0f));
                    case 5:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_52dp)));
                    case 6:
                        return new ObservableInt(gVar.i());
                    case 7:
                        return Integer.valueOf(gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                    case 8:
                        return Integer.valueOf(gVar.A ? ((Number) gVar.T.getF87262a()).intValue() : (int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_56dp)));
                    case 9:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                    default:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_10dp)));
                }
            }
        });
        final int i10 = 8;
        this.U = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z3;
                int i11 = i10;
                float f2 = 1.0f;
                g gVar = this.b;
                switch (i11) {
                    case 0:
                        float fS = gVar.a().s(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        return Float.valueOf(gVar.a().q() / (fS >= 1.0f ? fS : 1.0f));
                    case 1:
                        return new ObservableInt(gVar.h());
                    case 2:
                        return gVar.a().f(in.swiggy.android.commonsui.ui.h.image_placeholder);
                    case 3:
                        if (gVar.A) {
                            f2 = 0.5625f;
                        } else {
                            in.swiggy.android.commons.utils.contextservice.c cVar = gVar.E;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                            float fT = bVar.t();
                            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                z3 = false;
                            } else {
                                in.swiggy.android.commons.utils.j jVar = bVar.b;
                                z3 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
                            }
                            if (z3) {
                                f2 = 0.75f;
                            }
                        }
                        return Float.valueOf(f2);
                    case 4:
                        return Float.valueOf(((Number) gVar.P.getF87262a()).floatValue() * (((Number) gVar.O.getF87262a()).floatValue() / 375.0f));
                    case 5:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_52dp)));
                    case 6:
                        return new ObservableInt(gVar.i());
                    case 7:
                        return Integer.valueOf(gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                    case 8:
                        return Integer.valueOf(gVar.A ? ((Number) gVar.T.getF87262a()).intValue() : (int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_56dp)));
                    case 9:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                    default:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_10dp)));
                }
            }
        });
        final int i11 = 9;
        this.V = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z3;
                int i12 = i11;
                float f2 = 1.0f;
                g gVar = this.b;
                switch (i12) {
                    case 0:
                        float fS = gVar.a().s(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        return Float.valueOf(gVar.a().q() / (fS >= 1.0f ? fS : 1.0f));
                    case 1:
                        return new ObservableInt(gVar.h());
                    case 2:
                        return gVar.a().f(in.swiggy.android.commonsui.ui.h.image_placeholder);
                    case 3:
                        if (gVar.A) {
                            f2 = 0.5625f;
                        } else {
                            in.swiggy.android.commons.utils.contextservice.c cVar = gVar.E;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                            float fT = bVar.t();
                            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                z3 = false;
                            } else {
                                in.swiggy.android.commons.utils.j jVar = bVar.b;
                                z3 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
                            }
                            if (z3) {
                                f2 = 0.75f;
                            }
                        }
                        return Float.valueOf(f2);
                    case 4:
                        return Float.valueOf(((Number) gVar.P.getF87262a()).floatValue() * (((Number) gVar.O.getF87262a()).floatValue() / 375.0f));
                    case 5:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_52dp)));
                    case 6:
                        return new ObservableInt(gVar.i());
                    case 7:
                        return Integer.valueOf(gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                    case 8:
                        return Integer.valueOf(gVar.A ? ((Number) gVar.T.getF87262a()).intValue() : (int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_56dp)));
                    case 9:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                    default:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_10dp)));
                }
            }
        });
        final int i12 = 10;
        this.W = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z3;
                int i13 = i12;
                float f2 = 1.0f;
                g gVar = this.b;
                switch (i13) {
                    case 0:
                        float fS = gVar.a().s(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        return Float.valueOf(gVar.a().q() / (fS >= 1.0f ? fS : 1.0f));
                    case 1:
                        return new ObservableInt(gVar.h());
                    case 2:
                        return gVar.a().f(in.swiggy.android.commonsui.ui.h.image_placeholder);
                    case 3:
                        if (gVar.A) {
                            f2 = 0.5625f;
                        } else {
                            in.swiggy.android.commons.utils.contextservice.c cVar = gVar.E;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                            float fT = bVar.t();
                            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                z3 = false;
                            } else {
                                in.swiggy.android.commons.utils.j jVar = bVar.b;
                                z3 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
                            }
                            if (z3) {
                                f2 = 0.75f;
                            }
                        }
                        return Float.valueOf(f2);
                    case 4:
                        return Float.valueOf(((Number) gVar.P.getF87262a()).floatValue() * (((Number) gVar.O.getF87262a()).floatValue() / 375.0f));
                    case 5:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_52dp)));
                    case 6:
                        return new ObservableInt(gVar.i());
                    case 7:
                        return Integer.valueOf(gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                    case 8:
                        return Integer.valueOf(gVar.A ? ((Number) gVar.T.getF87262a()).intValue() : (int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_56dp)));
                    case 9:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                    default:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_10dp)));
                }
            }
        });
        final int i13 = 1;
        this.X = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z3;
                int i14 = i13;
                float f2 = 1.0f;
                g gVar = this.b;
                switch (i14) {
                    case 0:
                        float fS = gVar.a().s(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        return Float.valueOf(gVar.a().q() / (fS >= 1.0f ? fS : 1.0f));
                    case 1:
                        return new ObservableInt(gVar.h());
                    case 2:
                        return gVar.a().f(in.swiggy.android.commonsui.ui.h.image_placeholder);
                    case 3:
                        if (gVar.A) {
                            f2 = 0.5625f;
                        } else {
                            in.swiggy.android.commons.utils.contextservice.c cVar = gVar.E;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                            float fT = bVar.t();
                            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                z3 = false;
                            } else {
                                in.swiggy.android.commons.utils.j jVar = bVar.b;
                                z3 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
                            }
                            if (z3) {
                                f2 = 0.75f;
                            }
                        }
                        return Float.valueOf(f2);
                    case 4:
                        return Float.valueOf(((Number) gVar.P.getF87262a()).floatValue() * (((Number) gVar.O.getF87262a()).floatValue() / 375.0f));
                    case 5:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_52dp)));
                    case 6:
                        return new ObservableInt(gVar.i());
                    case 7:
                        return Integer.valueOf(gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                    case 8:
                        return Integer.valueOf(gVar.A ? ((Number) gVar.T.getF87262a()).intValue() : (int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_56dp)));
                    case 9:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                    default:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_10dp)));
                }
            }
        });
        final int i14 = 2;
        this.Y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z3;
                int i15 = i14;
                float f2 = 1.0f;
                g gVar = this.b;
                switch (i15) {
                    case 0:
                        float fS = gVar.a().s(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        return Float.valueOf(gVar.a().q() / (fS >= 1.0f ? fS : 1.0f));
                    case 1:
                        return new ObservableInt(gVar.h());
                    case 2:
                        return gVar.a().f(in.swiggy.android.commonsui.ui.h.image_placeholder);
                    case 3:
                        if (gVar.A) {
                            f2 = 0.5625f;
                        } else {
                            in.swiggy.android.commons.utils.contextservice.c cVar = gVar.E;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                            float fT = bVar.t();
                            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                z3 = false;
                            } else {
                                in.swiggy.android.commons.utils.j jVar = bVar.b;
                                z3 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
                            }
                            if (z3) {
                                f2 = 0.75f;
                            }
                        }
                        return Float.valueOf(f2);
                    case 4:
                        return Float.valueOf(((Number) gVar.P.getF87262a()).floatValue() * (((Number) gVar.O.getF87262a()).floatValue() / 375.0f));
                    case 5:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_52dp)));
                    case 6:
                        return new ObservableInt(gVar.i());
                    case 7:
                        return Integer.valueOf(gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                    case 8:
                        return Integer.valueOf(gVar.A ? ((Number) gVar.T.getF87262a()).intValue() : (int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_56dp)));
                    case 9:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                    default:
                        return Integer.valueOf((int) (gVar.j() * gVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_10dp)));
                }
            }
        });
        this.r.f(tab.getTitle());
        this.q.f(zIsSelected);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        String clickObjectName;
        cVar.getClass();
        AnalyticsData analyticsData = this.f63553e;
        if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
            clickObjectName = "";
        }
        in.swiggy.android.analytics.gtm.c cVarD = d(clickObjectName, c());
        cVarD.getClass();
        return cVarD;
    }

    @Override // in.swiggy.android.searchcommons.tabs.k
    public final void b(boolean z) {
        ObservableField observableField = this.M;
        ObservableField observableField2 = this.f63557i;
        Tab tab = this.w;
        ObservableBoolean observableBoolean = this.q;
        if (z) {
            observableBoolean.f(true);
            observableField2.f(in.swiggy.android.dlsutils.e.c(tab.getSelectedTextColor(), "text_color_high_emphasis"));
            observableField.f(TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD);
        } else {
            observableBoolean.f(false);
            observableField2.f(in.swiggy.android.dlsutils.e.c(tab.getUnselectedTextColor(), "text_color_high_emphasis"));
            observableField.f(TextStyleV2.OVERLINE_SMALL_NEUTRAL_MEDIUM);
        }
        r(z);
    }

    public LinkedHashMap c() {
        Map<String, String> extraData;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String title = this.w.getTitle();
        if (title == null) {
            title = "";
        }
        linkedHashMap.put("tabVal", title);
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, String.valueOf(this.f63552d));
        in.swiggy.android.instamart.repository.k kVar = this.C;
        if (kVar == null) {
            Intrinsics.l("instamartStoreIdRepository");
            throw null;
        }
        String strF = kVar.f(StoreType.PRIMARY);
        linkedHashMap.put("storeId", strF != null ? strF : "");
        linkedHashMap.put("bl", "IM");
        AnalyticsData analyticsData = this.f63553e;
        if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
            linkedHashMap.putAll(extraData);
        }
        return linkedHashMap;
    }

    public final in.swiggy.android.analytics.gtm.c d(String str, Map map) {
        String screenName;
        String value;
        in.swiggy.android.analytics.interfaces.a aVarK = k();
        AnalyticsData analyticsData = this.f63553e;
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "store-menu-search-instamart";
        }
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "";
        }
        return aVarK.s(screenName, str, value, this.f63552d, analyticsData != null ? analyticsData.getContext() : null, map);
    }

    public int e() {
        return ((Number) this.U.getF87262a()).intValue();
    }

    public ObservableInt f() {
        return (ObservableInt) this.X.getF87262a();
    }

    public ObservableInt g() {
        return (ObservableInt) this.S.getF87262a();
    }

    public int h() {
        return ((Number) this.W.getF87262a()).intValue();
    }

    public int i() {
        return ((Number) this.R.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.searchcommons.tabs.k, in.swiggy.android.mvvm.base.a
    public final void init() {
        String clickObjectName;
        super.init();
        AnalyticsData analyticsData = this.f63553e;
        if (analyticsData == null || (clickObjectName = analyticsData.getImpressionObjectName()) == null) {
            clickObjectName = analyticsData != null ? analyticsData.getClickObjectName() : null;
            if (clickObjectName == null) {
                clickObjectName = "";
            }
        }
        k().a(d(clickObjectName, c()));
    }

    public final float j() {
        return ((Number) this.Q.getF87262a()).floatValue();
    }

    public int m() {
        return ((Number) this.V.getF87262a()).intValue();
    }

    public void o() {
        int i2 = this.f63552d;
        ObservableInt observableInt = this.J;
        if (i2 == 0) {
            observableInt.f(p(in.swiggy.android.commonsui.ui.g.dimen_16dp));
        } else {
            observableInt.f(p(in.swiggy.android.commonsui.ui.g.dimen_14dp));
        }
        if (this.z) {
            this.K.f(p(in.swiggy.android.commonsui.ui.g.dimen_16dp));
        }
        int iN = a().n(in.swiggy.android.commonsui.ui.g.dimen_44dp);
        in.swiggy.android.commonsui.utils.dls.j jVar = this.B;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        this.D = in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
        String str = this.x;
        if (str != null) {
            this.F.f(str);
            in.swiggy.android.commonsui.utils.dls.a aVar = this.D;
            if (aVar == null) {
                Intrinsics.l("bgImageUrlBuilder");
                throw null;
            }
            this.G.f(aVar.b(iN, iN, str));
        }
        TabBadge tabBadge = this.w.getTabBadge();
        if (tabBadge == null || tabBadge.getIconUrl() == null) {
            return;
        }
        r(this.f63551c);
    }

    @Override // in.swiggy.android.searchcommons.tabs.k, in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        if (this.q.b) {
            return;
        }
        super.onClick();
    }

    public final int p(int i2) {
        if (this.A) {
            return 0;
        }
        return (int) (((Number) this.P.getF87262a()).floatValue() * a().n(i2));
    }

    public final void r(boolean z) {
        String iconUrl;
        Object failure;
        Object failure2;
        TabBadge tabBadge = this.w.getTabBadge();
        if (tabBadge == null || (iconUrl = tabBadge.getIconUrl()) == null) {
            return;
        }
        int i2 = (int) (i() * 0.32f);
        try {
            kotlin.k kVar = Result.b;
            failure = new ColorDrawable(Color.parseColor(z ? tabBadge.getSelectedBgColor() : tabBadge.getUnselectedBgColor()));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        ColorDrawable colorDrawable = (ColorDrawable) failure;
        try {
            failure2 = ColorStateList.valueOf(Color.parseColor(z ? tabBadge.getSelectedIconColor() : tabBadge.getUnselectedIconColor()));
        } catch (Throwable th2) {
            kotlin.k kVar3 = Result.b;
            failure2 = new Result.Failure(th2);
        }
        this.N.f(new d(iconUrl, i2, colorDrawable, (ColorStateList) (failure2 instanceof Result.Failure ? null : failure2)));
    }
}
