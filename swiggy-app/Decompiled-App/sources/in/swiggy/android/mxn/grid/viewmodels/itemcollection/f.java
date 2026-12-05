package in.swiggy.android.mxn.grid.viewmodels.itemcollection;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.discovery.reorder.p;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.ItemCollectionModel;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MenuItemsWithSectionTitle;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.restaurant.commons.services.i;
import in.swiggy.dls.componentkit.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.widget.commons.d implements in.swiggy.android.mxn.interfaces.a {
    public final Lazy A;
    public final Lazy A0;
    public final Lazy A1;
    public final ObservableField B;
    public final Lazy C;
    public final Lazy C0;
    public final c C1;
    public final ObservableBoolean D;
    public final HashMap E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;
    public final Lazy J;
    public final IconColor K;
    public int L;
    public final Lazy M;
    public final Lazy N;
    public final Lazy O;
    public final Lazy P;
    public final Lazy Q;
    public final ObservableInt R;
    public final Lazy S;
    public final Lazy T;
    public final c T1;
    public final Lazy U;
    public final Lazy U1;
    public final Lazy V;
    public final Lazy V1;
    public final Lazy W;
    public final Lazy X;
    public final Lazy Y;
    public final ObservableField Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ItemCollectionModel f59635a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f59636c;
    public final ObservableField c0;
    public final Lazy c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f59637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f59638e;
    public final Lazy e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f59639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f59640g;
    public final c g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f59641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k f59642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.mxn.utils.d f59643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f59644k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public i f59645l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public io.reactivex.internal.disposables.a f59646m;
    public in.swiggy.android.repositories.interfaces.a n;
    public in.swiggy.android.listingkit.interfaces.k o;
    public io.reactivex.internal.disposables.a p;
    public final Lazy p0;
    public final ObservableField p1;
    public dagger.b q;
    public ICartServiceProvider r;
    public in.swiggy.android.itemcollection.quicks.analytics.a s;
    public in.swiggy.android.analytics.interfaces.a t;
    public p u;
    public in.swiggy.android.listingkit.handlers.a v;
    public final Lazy w;
    public String x;
    public final ObservableField x1;
    public final Lazy y;
    public final ObservableField y1;
    public final ObservableField z;

    public f(ItemCollectionModel itemCollectionModel, int i2, String str, int i3, int i4, boolean z, int i5, in.swiggy.android.analytics.attribution.b bVar) {
        itemCollectionModel.getClass();
        this.f59635a = itemCollectionModel;
        this.b = i2;
        this.f59636c = str;
        this.f59637d = i3;
        this.f59638e = i4;
        this.f59639f = z;
        this.f59640g = i5;
        this.f59641h = bVar;
        final int i6 = 0;
        this.w = LazyKt.lazy(new c(this, i6));
        this.x = "";
        this.y = LazyKt.lazy(new c(this, 2));
        this.z = new ObservableField("");
        this.A = LazyKt.lazy(new c(this, 14));
        this.B = new ObservableField(EmptyList.f87280a);
        this.C = LazyKt.lazy(new c(this, 17));
        this.D = new ObservableBoolean(false);
        this.E = new HashMap();
        int i7 = 5;
        this.F = LazyKt.lazy(new in.swiggy.android.mxn.grid.nativemxn.i(5));
        this.G = LazyKt.lazy(new c(this, 18));
        this.H = LazyKt.lazy(new c(this, 19));
        this.I = LazyKt.lazy(new c(this, 20));
        this.J = LazyKt.lazy(new c(this, 22));
        this.K = M0().t() ? IconColor.COLOR_SECONDARY_ONE_BLCK : IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        this.L = -1;
        this.M = LazyKt.lazy(new c(this, 23));
        this.N = LazyKt.lazy(new c(this, 11));
        this.O = LazyKt.lazy(new c(this, 21));
        this.P = LazyKt.lazy(new c(this, 25));
        this.Q = LazyKt.lazy(new c(this, 26));
        this.R = new ObservableInt();
        this.S = LazyKt.lazy(new c(this, 27));
        this.T = LazyKt.lazy(new c(this, 28));
        this.U = LazyKt.lazy(new c(this, 29));
        this.V = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.itemcollection.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x0045  */
            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v8 java.lang.Object, still in use, count: 2, list:
                  (r3v8 java.lang.Object) from 0x0041: PHI (r3 I:??) = (r3v5 java.lang.Object), (r3v8 java.lang.Object) binds: [B:16:0x0040, B:52:0x0041] A[DONT_GENERATE, DONT_INLINE]
                  (r3v8 java.lang.Object) from 0x0035: CHECK_CAST (in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3) (r3v8 java.lang.Object)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
                	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
                	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
                	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
                */
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                /*
                    r7 = this;
                    int r0 = r2
                    in.swiggy.android.mxn.grid.viewmodels.itemcollection.f r7 = r7.b
                    switch(r0) {
                        case 0: goto Laa;
                        default: goto L7;
                    }
                L7:
                    in.swiggy.android.mxn.utils.d r0 = r7.f59643j
                    r1 = 0
                    if (r0 == 0) goto La4
                    in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.ItemCollectionModel r7 = r7.f59635a
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant r7 = r7.getRestaurant()
                    r7.getClass()
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV4 r0 = r7.mAggregatedDiscountInfoV4
                    if (r0 == 0) goto L49
                    java.util.List r0 = r0.getDiscountInfosList()
                    if (r0 == 0) goto L49
                    java.util.Collection r0 = (java.util.Collection) r0
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r2.<init>(r0)
                    java.util.Iterator r0 = r2.iterator()
                L2a:
                    boolean r3 = r0.hasNext()
                    if (r3 == 0) goto L40
                    java.lang.Object r3 = r0.next()
                    r4 = r3
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3 r4 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3) r4
                    in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2 r4 = r4.getHeaderType()
                    in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2 r5 = in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO
                    if (r4 != r5) goto L2a
                    goto L41
                L40:
                    r3 = r1
                L41:
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3 r3 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3) r3
                    if (r3 == 0) goto L4a
                    r2.remove(r3)
                    goto L4a
                L49:
                    r2 = r1
                L4a:
                    if (r2 == 0) goto L9d
                    boolean r0 = r2.isEmpty()
                    if (r0 == 0) goto L53
                    goto L9d
                L53:
                    java.util.Iterator r0 = r2.iterator()
                    r3 = r1
                L58:
                    boolean r4 = r0.hasNext()
                    if (r4 == 0) goto L70
                    java.lang.Object r4 = r0.next()
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3 r4 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3) r4
                    in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2 r5 = r4.getHeaderType()
                    in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2 r6 = in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2.HEADER_TYPE_V2_FREEBIE
                    if (r5 != r6) goto L6e
                    r1 = r4
                    goto L58
                L6e:
                    r3 = r4
                    goto L58
                L70:
                    int r0 = r2.size()
                    r4 = 1
                    if (r0 <= r4) goto L7e
                    if (r1 == 0) goto L7e
                    java.lang.String r7 = in.swiggy.android.mxn.utils.d.a(r3)
                    goto La3
                L7e:
                    int r0 = r2.size()
                    if (r0 != r4) goto L8b
                    if (r1 != 0) goto L8b
                    java.lang.String r7 = in.swiggy.android.mxn.utils.d.a(r3)
                    goto La3
                L8b:
                    int r0 = r2.size()
                    if (r0 != r4) goto L96
                    if (r1 == 0) goto L96
                    java.lang.String r7 = ""
                    goto La3
                L96:
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3 r7 = r7.mAggregatedDiscountInfoV3
                    java.lang.String r7 = in.swiggy.android.mxn.utils.d.a(r7)
                    goto La3
                L9d:
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3 r7 = r7.mAggregatedDiscountInfoV3
                    java.lang.String r7 = in.swiggy.android.mxn.utils.d.a(r7)
                La3:
                    return r7
                La4:
                    java.lang.String r7 = "restaurantDataHelper"
                    kotlin.jvm.internal.Intrinsics.l(r7)
                    throw r1
                Laa:
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant r7 = r7.M0()
                    boolean r7 = r7.isPromoted
                    java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.mxn.grid.viewmodels.itemcollection.e.invoke():java.lang.Object");
            }
        });
        final int i8 = 1;
        this.W = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.itemcollection.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v8 java.lang.Object, still in use, count: 2, list:
                  (r3v8 java.lang.Object) from 0x0041: PHI (r3 I:??) = (r3v5 java.lang.Object), (r3v8 java.lang.Object) binds: [B:16:0x0040, B:52:0x0041] A[DONT_GENERATE, DONT_INLINE]
                  (r3v8 java.lang.Object) from 0x0035: CHECK_CAST (in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3) (r3v8 java.lang.Object)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
                	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
                	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
                */
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                /*
                    r7 = this;
                    int r0 = r2
                    in.swiggy.android.mxn.grid.viewmodels.itemcollection.f r7 = r7.b
                    switch(r0) {
                        case 0: goto Laa;
                        default: goto L7;
                    }
                L7:
                    in.swiggy.android.mxn.utils.d r0 = r7.f59643j
                    r1 = 0
                    if (r0 == 0) goto La4
                    in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.ItemCollectionModel r7 = r7.f59635a
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant r7 = r7.getRestaurant()
                    r7.getClass()
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV4 r0 = r7.mAggregatedDiscountInfoV4
                    if (r0 == 0) goto L49
                    java.util.List r0 = r0.getDiscountInfosList()
                    if (r0 == 0) goto L49
                    java.util.Collection r0 = (java.util.Collection) r0
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r2.<init>(r0)
                    java.util.Iterator r0 = r2.iterator()
                L2a:
                    boolean r3 = r0.hasNext()
                    if (r3 == 0) goto L40
                    java.lang.Object r3 = r0.next()
                    r4 = r3
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3 r4 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3) r4
                    in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2 r4 = r4.getHeaderType()
                    in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2 r5 = in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO
                    if (r4 != r5) goto L2a
                    goto L41
                L40:
                    r3 = r1
                L41:
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3 r3 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3) r3
                    if (r3 == 0) goto L4a
                    r2.remove(r3)
                    goto L4a
                L49:
                    r2 = r1
                L4a:
                    if (r2 == 0) goto L9d
                    boolean r0 = r2.isEmpty()
                    if (r0 == 0) goto L53
                    goto L9d
                L53:
                    java.util.Iterator r0 = r2.iterator()
                    r3 = r1
                L58:
                    boolean r4 = r0.hasNext()
                    if (r4 == 0) goto L70
                    java.lang.Object r4 = r0.next()
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3 r4 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3) r4
                    in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2 r5 = r4.getHeaderType()
                    in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2 r6 = in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2.HEADER_TYPE_V2_FREEBIE
                    if (r5 != r6) goto L6e
                    r1 = r4
                    goto L58
                L6e:
                    r3 = r4
                    goto L58
                L70:
                    int r0 = r2.size()
                    r4 = 1
                    if (r0 <= r4) goto L7e
                    if (r1 == 0) goto L7e
                    java.lang.String r7 = in.swiggy.android.mxn.utils.d.a(r3)
                    goto La3
                L7e:
                    int r0 = r2.size()
                    if (r0 != r4) goto L8b
                    if (r1 != 0) goto L8b
                    java.lang.String r7 = in.swiggy.android.mxn.utils.d.a(r3)
                    goto La3
                L8b:
                    int r0 = r2.size()
                    if (r0 != r4) goto L96
                    if (r1 == 0) goto L96
                    java.lang.String r7 = ""
                    goto La3
                L96:
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3 r7 = r7.mAggregatedDiscountInfoV3
                    java.lang.String r7 = in.swiggy.android.mxn.utils.d.a(r7)
                    goto La3
                L9d:
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3 r7 = r7.mAggregatedDiscountInfoV3
                    java.lang.String r7 = in.swiggy.android.mxn.utils.d.a(r7)
                La3:
                    return r7
                La4:
                    java.lang.String r7 = "restaurantDataHelper"
                    kotlin.jvm.internal.Intrinsics.l(r7)
                    throw r1
                Laa:
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant r7 = r7.M0()
                    boolean r7 = r7.isPromoted
                    java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.mxn.grid.viewmodels.itemcollection.e.invoke():java.lang.Object");
            }
        });
        this.X = LazyKt.lazy(new c(this, i8));
        this.Y = LazyKt.lazy(new c(this, 3));
        this.Z = new ObservableField();
        this.c0 = new ObservableField();
        this.p0 = LazyKt.lazy(new c(this, 4));
        this.A0 = LazyKt.lazy(new c(this, i7));
        this.C0 = LazyKt.lazy(new c(this, 6));
        this.c1 = LazyKt.lazy(new c(this, 7));
        this.e1 = LazyKt.lazy(new c(this, 8));
        this.g1 = new c(this, 9);
        this.p1 = new ObservableField("");
        this.x1 = new ObservableField("");
        this.y1 = new ObservableField("");
        this.A1 = LazyKt.lazy(new c(this, 10));
        this.C1 = new c(this, 12);
        io.reactivex.android.schedulers.b.a();
        this.T1 = new c(this, 13);
        this.U1 = LazyKt.lazy(new c(this, 15));
        this.V1 = LazyKt.lazy(new c(this, 16));
    }

    public final in.swiggy.android.itemcollection.quicks.analytics.a F0() {
        in.swiggy.android.itemcollection.quicks.analytics.a aVar = this.s;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("analyticsEventHandler");
        throw null;
    }

    public final ObservableBoolean I0() {
        return (ObservableBoolean) this.C.getF87262a();
    }

    public final k K0() {
        k kVar = this.f59642i;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final Restaurant M0() {
        return (Restaurant) this.w.getF87262a();
    }

    public final String P0() {
        return (String) this.C0.getF87262a();
    }

    public final void Q0() {
        int iIntValue;
        int size;
        MenuItemsWithSectionTitle menuItemsWithSectionTitle;
        ArrayList arrayList = new ArrayList();
        ItemCollectionModel itemCollectionModel = this.f59635a;
        boolean areAllItemsVisible = itemCollectionModel.getAreAllItemsVisible();
        Lazy lazy = this.G;
        if (areAllItemsVisible) {
            iIntValue = ((Number) lazy.getF87262a()).intValue();
        } else {
            Integer collapseThreshold = itemCollectionModel.getCollapseThreshold();
            iIntValue = collapseThreshold != null ? collapseThreshold.intValue() : Integer.MAX_VALUE;
        }
        int i2 = iIntValue;
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        for (MenuItem menuItem : itemCollectionModel.getMenuItems()) {
            if (ref$IntRef.f87427a < i2) {
                Restaurant restaurantM0 = M0();
                int i3 = ref$IntRef.f87427a;
                String widgetId = itemCollectionModel.getWidgetId();
                in.swiggy.android.itemcollection.quicks.analytics.a aVarF0 = F0();
                in.swiggy.android.listingkit.handlers.a aVar = this.v;
                io.reactivex.internal.disposables.a aVar2 = this.f59646m;
                if (aVar2 == null) {
                    Intrinsics.l("subscriptions");
                    throw null;
                }
                arrayList.add(new in.swiggy.android.itemcollection.quicks.viewmodel.d(restaurantM0, menuItem, i3, this.b, this.f59636c, widgetId, aVarF0, aVar2, aVar, this.f59639f, true, this.x, this.f59641h));
                ref$IntRef.f87427a++;
            }
            itemCollectionModel = itemCollectionModel;
        }
        ItemCollectionModel itemCollectionModel2 = itemCollectionModel;
        if (ref$IntRef.f87427a < i2 && (menuItemsWithSectionTitle = itemCollectionModel2.getMenuItemsWithSectionTitle()) != null) {
            String title = menuItemsWithSectionTitle.getTitle();
            d dVar = new d(menuItemsWithSectionTitle, arrayList, ref$IntRef, i2, this, 0);
            if (title != null && com.google.android.play.core.appupdate.b.v0(title)) {
                dVar.invoke(title);
            }
        }
        ArrayList<in.swiggy.android.itemcollection.quicks.viewmodel.d> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof in.swiggy.android.itemcollection.quicks.viewmodel.d) {
                arrayList2.add(obj);
            }
        }
        for (in.swiggy.android.itemcollection.quicks.viewmodel.d dVar2 : arrayList2) {
            dagger.b bVar = this.q;
            if (bVar == null) {
                Intrinsics.l("quicksDishViewModelMembersInjector");
                throw null;
            }
            bVar.injectMembers(dVar2);
            ICartServiceProvider iCartServiceProvider = this.r;
            if (iCartServiceProvider == null) {
                Intrinsics.l("cartServiceProvider");
                throw null;
            }
            dVar2.getClass();
            dVar2.s = iCartServiceProvider;
        }
        ObservableField observableField = this.B;
        observableField.f(arrayList);
        int iIntValue2 = ((Number) lazy.getF87262a()).intValue();
        List list = (List) observableField.b;
        if (list != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof in.swiggy.android.itemcollection.quicks.viewmodel.d) {
                    arrayList3.add(obj2);
                }
            }
            size = arrayList3.size();
        } else {
            size = 0;
        }
        ObservableField observableField2 = this.p1;
        ObservableField observableField3 = this.z;
        if (size == iIntValue2) {
            observableField3.f("");
            observableField2.f("");
            return;
        }
        int i4 = iIntValue2 - size;
        this.L = i4;
        K0().getString(l.dls_ck_additional_count_info);
        observableField3.f(K0().d(l.dls_ck_additional_count_info, Integer.valueOf(i4)));
        observableField2.f(K0().d(in.swiggy.android.itemcollection.d.show_more_text, Integer.valueOf(i4)));
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        this.D.f(false);
        in.swiggy.android.itemcollection.quicks.analytics.a aVarF0 = F0();
        String strP0 = P0();
        String str = (String) this.c1.getF87262a();
        boolean z = I0().b;
        aVarF0.f(this.b, this.f59635a, strP0, str, this.f59636c, this.x, z);
        Q0();
    }

    public final void onDestroy() {
        List<in.swiggy.android.mvvm.aarch.a> list = (List) this.B.b;
        if (list != null) {
            for (in.swiggy.android.mvvm.aarch.a aVar : list) {
                in.swiggy.android.itemcollection.quicks.viewmodel.d dVar = aVar instanceof in.swiggy.android.itemcollection.quicks.viewmodel.d ? (in.swiggy.android.itemcollection.quicks.viewmodel.d) aVar : null;
                if (dVar != null) {
                    dVar.onDestroy();
                }
            }
        }
    }

    @Override // in.swiggy.android.mxn.interfaces.a
    public final void t(Map map) {
        HashMap map2 = this.E;
        map2.clear();
        if (map != null) {
            map2.putAll(map);
        }
    }
}
