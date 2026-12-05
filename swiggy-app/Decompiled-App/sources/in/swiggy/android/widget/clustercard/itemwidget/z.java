package in.swiggy.android.widget.clustercard.itemwidget;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.gandalf.widgets.v2.MediaConfig;
import com.swiggy.gandalf.widgets.v2.MediaType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.CardRefreshInfo;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.CardListStyle;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import in.swiggy.android.tejas.im.shoppingList.ItemWidgetEntity;
import in.swiggy.dls.im.componentkit.items.CreativeAssetType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class z extends in.swiggy.android.widget.commons.d implements in.swiggy.android.listingkit.interfaces.g, in.swiggy.android.imCart.listeners.b {
    public final float A;
    public int A0;
    public dagger.a A1;
    public final ObservableInt B;
    public final ObservableInt C;
    public int C0;
    public dagger.a C1;
    public final ObservableInt D;
    public final int E;
    public final ObservableField F;
    public final ObservableInt G;
    public final ObservableField H;
    public final Lazy I;
    public final ObservableBoolean J;
    public final ObservableBoolean K;
    public final ObservableBoolean L;
    public final Lazy M;
    public final ObservableInt N;
    public final ObservableArrayList O;
    public final ObservableArrayList P;
    public final ObservableField Q;
    public final ObservableField R;
    public final ObservableBoolean S;
    public final ObservableField T;
    public dagger.a T1;
    public final ObservableBoolean U;
    public dagger.a U1;
    public final ObservableBoolean V;
    public dagger.b V1;
    public final ObservableInt W;
    public in.swiggy.android.widget.instamart.item.kit.dependencies.a W1;
    public final ObservableBoolean X;
    public in.swiggy.android.listingkit.handlers.c X1;
    public final q0 Y;
    public final ObservableInt Y1;
    public final q0 Z;
    public final ObservableInt Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69441a;
    public final Lazy a2;
    public final String b;
    public final ObservableBoolean b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ItemsCollectionCardEntity f69442c;
    public final LinkedHashMap c0;
    public final x c1;
    public final ObservableField c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f69443d;
    public final ObservableInt d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f69444e;
    public final in.swiggy.android.widget.clustercard.itemwidget.utils.a e1;
    public final ObservableInt e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f69445f;
    public final ObservableInt f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.imCart.listeners.k f69446g;
    public final Lazy g1;
    public final ObservableInt g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.imCart.y f69447h;
    public final ObservableInt h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f69448i;
    public final ObservableField i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f69449j;
    public final ObservableBoolean j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f69450k;
    public final w1 k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f69451l;
    public final androidx.concurrent.futures.q l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f69452m;
    public u1 m2;
    public final BusinessLine n;
    public ItemsCollectionClusterCardViewModel$CardRefreshState n2;
    public final ReXClusterWidgetVariant o;
    public CardRefreshInfo o2;
    public final Function0 p;
    public int p0;
    public final Lazy p1;
    public boolean p2;
    public final Function2 q;
    public boolean q2;
    public final Lazy r;
    public final int s;
    public final String t;
    public final Lazy u;
    public final int v;
    public final int w;
    public final int x;
    public Set x1;
    public final int y;
    public dagger.a y1;
    public final float z;

    /* JADX WARN: Code duplicated, block: B:41:0x01d5  */
    public z(int i2, String str, ItemsCollectionCardEntity itemsCollectionCardEntity, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.imCart.listeners.k kVar2, in.swiggy.android.imCart.y yVar, in.swiggy.android.analytics.interfaces.a aVar, Function0 function0, in.swiggy.android.instamart.repository.k kVar3, HashMap map, String str2, BusinessLine businessLine, ReXClusterWidgetVariant reXClusterWidgetVariant, Function0 function1) {
        int iN;
        String str3;
        int iB;
        boolean z;
        in.swiggy.android.dosplitbill.presentation.ui.c cVar = new in.swiggy.android.dosplitbill.presentation.ui.c(25);
        int i3 = 0;
        str.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        yVar.getClass();
        aVar.getClass();
        kVar3.getClass();
        businessLine.getClass();
        reXClusterWidgetVariant.getClass();
        this.f69441a = i2;
        this.b = str;
        this.f69442c = itemsCollectionCardEntity;
        this.f69443d = jVar;
        this.f69444e = iVar;
        this.f69445f = kVar;
        this.f69446g = kVar2;
        this.f69447h = yVar;
        this.f69448i = aVar;
        this.f69449j = function0;
        this.f69450k = kVar3;
        this.f69451l = map;
        this.f69452m = str2;
        this.n = businessLine;
        this.o = reXClusterWidgetVariant;
        this.p = function1;
        this.q = cVar;
        this.r = LazyKt.lazy(new w(this, 6));
        int[] iArr = y.f69439a;
        int i4 = iArr[reXClusterWidgetVariant.ordinal()];
        Integer numValueOf = null;
        int i5 = 2;
        int i6 = 1;
        if (i4 == 1) {
            iN = kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_64dp);
        } else {
            if (i4 != 2) {
                androidx.work.impl.model.p.j();
                throw null;
            }
            iN = kVar.n(in.swiggy.android.widget.clustercard.v.items_collection_cluster_card_tabbed_header_height);
        }
        this.s = iN;
        int i7 = iArr[reXClusterWidgetVariant.ordinal()];
        if (i7 == 1) {
            str3 = "W,64:266";
        } else {
            if (i7 != 2) {
                androidx.work.impl.model.p.j();
                throw null;
            }
            str3 = "W,106:260";
        }
        this.t = str3;
        this.u = LazyKt.lazy(new w(this, 7));
        CardListStyle parentStyling = itemsCollectionCardEntity.getParentStyling();
        int containerWidthPx = parentStyling != null ? parentStyling.getContainerWidthPx() : 0;
        this.v = containerWidthPx;
        CardListStyle parentStyling2 = itemsCollectionCardEntity.getParentStyling();
        this.w = parentStyling2 != null ? parentStyling2.getContainerHeightPx() : 0;
        this.x = (int) (containerWidthPx * 0.13533835f);
        String strC = itemsCollectionCardEntity.getData().c();
        int iZ = strC != null ? in.swiggy.android.widget.grid.rxcards.view.di.b.Z(strC, 0) : 0;
        this.y = iZ;
        float fD = itemsCollectionCardEntity.getData().d();
        this.z = fD;
        this.A = kVar.s(in.swiggy.dls.componentkit.e.dls_ck_corner_radius_16dp);
        this.B = new ObservableInt(M0());
        this.C = new ObservableInt(I0());
        this.D = new ObservableInt(K0());
        if (fD <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || iZ == 0) {
            iB = 0;
        } else {
            iB = kotlin.math.c.b(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_1dp) * fD);
            if (iB < 1) {
                iB = 1;
            }
        }
        this.E = iB;
        this.F = new ObservableField();
        this.G = new ObservableInt(in.swiggy.android.widget.clustercard.w.im_placeholder_transparent_grey_bg);
        this.H = new ObservableField();
        this.I = LazyKt.lazy(new w(this, 8));
        this.J = new ObservableBoolean(false);
        this.K = new ObservableBoolean(false);
        this.L = new ObservableBoolean(false);
        this.M = LazyKt.lazy(new w(this, i3));
        this.N = new ObservableInt();
        this.O = new ObservableArrayList();
        this.P = new ObservableArrayList();
        this.Q = new ObservableField("");
        in.swiggy.android.dls.textview.s sVar = TextColor.Companion;
        this.R = new ObservableField();
        this.S = new ObservableBoolean(false);
        this.T = new ObservableField();
        this.U = new ObservableBoolean(true);
        int size = itemsCollectionCardEntity.getData().i().size();
        int i8 = iArr[reXClusterWidgetVariant.ordinal()];
        if (i8 == 1) {
            z = false;
        } else {
            if (i8 != 2) {
                androidx.work.impl.model.p.j();
                throw null;
            }
            if (size > 1) {
                z = true;
            } else {
                z = false;
            }
        }
        this.V = new ObservableBoolean(z);
        this.W = new ObservableInt();
        this.X = new ObservableBoolean(true);
        this.Y = kotlinx.coroutines.flow.i.a(0);
        this.Z = kotlinx.coroutines.flow.i.a(0);
        this.c0 = new LinkedHashMap();
        Iterator it = itemsCollectionCardEntity.getData().i().iterator();
        int i9 = 0;
        while (true) {
            if (!it.hasNext()) {
                i9 = -1;
                break;
            } else if (((in.swiggy.android.tejas.im.itemscard.data.b) it.next()).e().k()) {
                break;
            } else {
                i9++;
            }
        }
        Integer numValueOf2 = i9 < 0 ? null : Integer.valueOf(i9);
        this.p0 = numValueOf2 != null ? numValueOf2.intValue() : 0;
        this.c1 = new x(this);
        int i10 = y.f69439a[this.o.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                androidx.work.impl.model.p.j();
                throw null;
            }
            numValueOf = Integer.valueOf(this.f69445f.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp));
        }
        this.e1 = new in.swiggy.android.widget.clustercard.itemwidget.utils.a(numValueOf);
        this.g1 = LazyKt.lazy(new w(this, i6));
        this.p1 = LazyKt.lazy(new in.swiggy.android.track.v4.service.a0(16));
        this.Y1 = new ObservableInt(-1);
        this.Z1 = new ObservableInt(0);
        this.a2 = LazyKt.lazy(new w(this, i5));
        this.b2 = new ObservableBoolean(false);
        this.c2 = new ObservableField("Unlocking\nnew deals for you");
        this.d2 = new ObservableInt(-16042842);
        this.e2 = new ObservableInt(-773326849);
        this.f2 = new ObservableInt(0);
        this.g2 = new ObservableInt(-16042842);
        this.h2 = new ObservableInt(856372390);
        this.i2 = new ObservableField();
        this.j2 = new ObservableBoolean(false);
        w1 w1VarD = kotlinx.coroutines.n.d();
        this.k2 = w1VarD;
        this.l2 = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, in.swiggy.android.commons.utils.f.b().w2()));
        this.n2 = ItemsCollectionClusterCardViewModel$CardRefreshState.IDLE;
        this.q2 = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object F0(z zVar, long j2, ContinuationImpl continuationImpl) {
        ItemsCollectionClusterCardViewModel$awaitStaggerProgress$1 itemsCollectionClusterCardViewModel$awaitStaggerProgress$1;
        long j3;
        long jElapsedRealtime;
        ObservableInt observableInt = zVar.f2;
        if (continuationImpl instanceof ItemsCollectionClusterCardViewModel$awaitStaggerProgress$1) {
            itemsCollectionClusterCardViewModel$awaitStaggerProgress$1 = (ItemsCollectionClusterCardViewModel$awaitStaggerProgress$1) continuationImpl;
            int i2 = itemsCollectionClusterCardViewModel$awaitStaggerProgress$1.f69339e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                itemsCollectionClusterCardViewModel$awaitStaggerProgress$1.f69339e = i2 - Integer.MIN_VALUE;
            } else {
                itemsCollectionClusterCardViewModel$awaitStaggerProgress$1 = new ItemsCollectionClusterCardViewModel$awaitStaggerProgress$1(zVar, continuationImpl);
            }
        } else {
            itemsCollectionClusterCardViewModel$awaitStaggerProgress$1 = new ItemsCollectionClusterCardViewModel$awaitStaggerProgress$1(zVar, continuationImpl);
        }
        Object obj = itemsCollectionClusterCardViewModel$awaitStaggerProgress$1.f69337c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = itemsCollectionClusterCardViewModel$awaitStaggerProgress$1.f69339e;
        if (i3 == 0) {
            kotlin.l.b(obj);
            if (j2 <= 0) {
                observableInt.f(100);
                return Unit.f87273a;
            }
            j3 = j2;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jElapsedRealtime = itemsCollectionClusterCardViewModel$awaitStaggerProgress$1.b;
            long j4 = itemsCollectionClusterCardViewModel$awaitStaggerProgress$1.f69336a;
            kotlin.l.b(obj);
            j3 = j4;
        }
        do {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            int iD = kotlin.ranges.r.d((int) ((100 * jElapsedRealtime2) / j3), 0, 100);
            if (iD != observableInt.b) {
                observableInt.f(iD);
            }
            if (jElapsedRealtime2 >= j3) {
                observableInt.f(100);
                return Unit.f87273a;
            }
            itemsCollectionClusterCardViewModel$awaitStaggerProgress$1.f69336a = j3;
            itemsCollectionClusterCardViewModel$awaitStaggerProgress$1.b = jElapsedRealtime;
            itemsCollectionClusterCardViewModel$awaitStaggerProgress$1.f69339e = 1;
        } while (kotlinx.coroutines.n.l(250L, itemsCollectionClusterCardViewModel$awaitStaggerProgress$1) != coroutineSingletons);
        return coroutineSingletons;
    }

    public final int I0() {
        int i2 = y.f69439a[this.o.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return this.f69445f.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
        }
        androidx.work.impl.model.p.j();
        return 0;
    }

    public final int K0() {
        int i2 = y.f69439a[this.o.ordinal()];
        in.swiggy.android.mvvm.services.k kVar = this.f69445f;
        if (i2 == 1) {
            return kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
        }
        if (i2 == 2) {
            return kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp);
        }
        androidx.work.impl.model.p.j();
        return 0;
    }

    public final int M0() {
        int i2 = y.f69439a[this.o.ordinal()];
        in.swiggy.android.mvvm.services.k kVar = this.f69445f;
        if (i2 == 1) {
            return kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
        }
        if (i2 == 2) {
            return kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_20dp);
        }
        androidx.work.impl.model.p.j();
        return 0;
    }

    public final void P0(int i2, String str) {
        WeakReference<LifecycleOwner> lifecycleOwner;
        LifecycleOwner lifecycleOwner2;
        CTA ctaU0 = U0(i2);
        if (ctaU0 == null || (lifecycleOwner = getLifecycleOwner()) == null || (lifecycleOwner2 = lifecycleOwner.get()) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.c0;
        Object obj = linkedHashMap.get(str);
        in.swiggy.android.widget.clustercard.itemwidget.tab.h hVar = in.swiggy.android.widget.clustercard.itemwidget.tab.h.f69410a;
        if (Intrinsics.e(obj, hVar)) {
            if (this.p0 == i2) {
                p1();
            }
        } else {
            linkedHashMap.put(str, hVar);
            if (this.p0 == i2) {
                p1();
            }
            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2), null, null, new ItemsCollectionClusterCardViewModel$fetchTabItems$1(this, ctaU0, i2, str, null), 3);
        }
    }

    public final LinkedHashMap Q0(EventType eventType, String str, String str2, String str3, String str4, Map map) {
        ArrayList arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map == null) {
            map = p0.c();
        }
        linkedHashMap.putAll(map);
        linkedHashMap.put("bl", "IM");
        HashMap map2 = this.f69451l;
        if (map2 != null) {
            linkedHashMap.putAll(map2);
        }
        linkedHashMap.put("vposw", String.valueOf(this.f69441a));
        ArrayList arrayList2 = new ArrayList();
        Function0 function0 = this.f69449j;
        if (function0 == null || (arrayList = (ArrayList) function0.invoke()) == null) {
            arrayList = new ArrayList();
        }
        arrayList2.addAll(arrayList);
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        String strN = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList2);
        if (StringsKt.T(strN)) {
            strN = null;
        }
        if (strN != null) {
            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, strN);
        }
        if (str3 == null) {
            str3 = "-";
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.f69448i.s(str, str2, str3, this.f69441a, str4, linkedHashMap);
        EventType eventType2 = EventType.IMPRESSION;
        in.swiggy.android.analytics.interfaces.a aVar = this.f69448i;
        if (eventType == eventType2) {
            aVar.a(cVarS);
            return linkedHashMap;
        }
        aVar.d(cVarS);
        return linkedHashMap;
    }

    public final AnalyticsData R0() {
        return (AnalyticsData) this.r.getF87262a();
    }

    public final CTA T0() {
        CTA cta;
        ReXClusterWidgetVariant reXClusterWidgetVariant = this.o;
        ReXClusterWidgetVariant reXClusterWidgetVariant2 = ReXClusterWidgetVariant.TAB;
        ItemsCollectionCardEntity itemsCollectionCardEntity = this.f69442c;
        if (reXClusterWidgetVariant != reXClusterWidgetVariant2) {
            return itemsCollectionCardEntity.getData().e();
        }
        String strC = ((in.swiggy.android.tejas.im.itemscard.data.b) itemsCollectionCardEntity.getData().i().get(this.p0)).c();
        in.swiggy.android.widget.clustercard.itemwidget.tab.i iVar = strC != null ? (in.swiggy.android.widget.clustercard.itemwidget.tab.i) this.c0.get(strC) : null;
        if (iVar instanceof in.swiggy.android.widget.clustercard.itemwidget.tab.g) {
            cta = ((in.swiggy.android.widget.clustercard.itemwidget.tab.g) iVar).b;
        } else if (iVar instanceof in.swiggy.android.widget.clustercard.itemwidget.tab.f) {
            cta = ((in.swiggy.android.widget.clustercard.itemwidget.tab.f) iVar).f69408a;
        } else {
            if (!(iVar instanceof in.swiggy.android.widget.clustercard.itemwidget.tab.e) && !Intrinsics.e(iVar, in.swiggy.android.widget.clustercard.itemwidget.tab.h.f69410a) && iVar != null) {
                androidx.work.impl.model.p.j();
                return null;
            }
            cta = null;
        }
        if (cta != null) {
            return cta;
        }
        in.swiggy.android.tejas.im.itemscard.data.b bVar = (in.swiggy.android.tejas.im.itemscard.data.b) CollectionsKt.W(this.p0, itemsCollectionCardEntity.getData().i());
        if (bVar != null) {
            return bVar.b();
        }
        return null;
    }

    public final CTA U0(int i2) {
        in.swiggy.android.tejas.im.itemscard.data.c cVarE;
        in.swiggy.android.tejas.im.itemscard.data.b bVar = (in.swiggy.android.tejas.im.itemscard.data.b) CollectionsKt.W(i2, this.f69442c.getData().i());
        CTA ctaA = (bVar == null || (cVarE = bVar.e()) == null) ? null : cVarE.a();
        if (ctaA == null || in.swiggy.android.commons.utils.p.f(ctaA.getLink()) == null) {
            return null;
        }
        return ctaA;
    }

    public final void V0(in.swiggy.android.widget.instamart.item.kit.f fVar) {
        if (fVar instanceof in.swiggy.android.widget.instamart.item.kit.e) {
            dagger.a aVar = this.U1;
            if (aVar != null) {
                ((in.swiggy.android.mndutils.interfaces.p) aVar.get()).D(((in.swiggy.android.widget.instamart.item.kit.e) fVar).f74371a);
                return;
            } else {
                Intrinsics.l("clickActionNavigationService");
                throw null;
            }
        }
        if (!(fVar instanceof in.swiggy.android.widget.instamart.item.kit.d)) {
            androidx.work.impl.model.p.j();
            return;
        }
        dagger.a aVar2 = this.U1;
        if (aVar2 != null) {
            ((in.swiggy.android.mndutils.interfaces.p) aVar2.get()).w();
        } else {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
    }

    public final void X0() {
        if (this.p2 && this.q2) {
            int i2 = y.b[this.n2.ordinal()];
            if (i2 != 3) {
                if (i2 != 4) {
                    x1();
                    return;
                } else {
                    u1();
                    return;
                }
            }
            CardRefreshInfo cardRefreshInfo = this.o2;
            this.i2.f(cardRefreshInfo != null ? cardRefreshInfo.getImageUrl() : null);
            this.j2.f(true);
            this.b2.f(false);
        }
    }

    public final void Y0() {
        if (this.n2 == ItemsCollectionClusterCardViewModel$CardRefreshState.STAGGERING) {
            u1 u1Var = this.m2;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.m2 = null;
            this.f2.f(100);
            this.n2 = ItemsCollectionClusterCardViewModel$CardRefreshState.READY;
        }
        this.b2.f(false);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        this.L.f(true);
        this.p2 = true;
        X0();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a1() {
        int iT;
        CtaMetaInfo meta;
        List<String> backgroundGradientColors;
        CtaMetaInfo meta2;
        CtaMetaInfo meta3;
        CtaMetaInfo meta4;
        CtaMetaInfo meta5;
        CTA ctaT0 = T0();
        this.U.f((this.V.b && ctaT0 == null) ? false : true);
        Object colorDrawable = null;
        this.Q.f(ctaT0 != null ? ctaT0.getText() : null);
        boolean zH = in.swiggy.android.dlsutils.e.h((ctaT0 == null || (meta5 = ctaT0.getMeta()) == null) ? null : meta5.getCtaTextColor());
        in.swiggy.android.mvvm.services.k kVar = this.f69445f;
        if (zH) {
            String ctaTextColor = (ctaT0 == null || (meta4 = ctaT0.getMeta()) == null) ? null : meta4.getCtaTextColor();
            iT = kVar.t(in.swiggy.android.dlsutils.e.f("color_primary", "button_background_primary"), in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
            try {
                iT = h0.W(iT, ctaTextColor);
            } catch (Exception unused) {
            }
        } else {
            iT = kVar.t(in.swiggy.android.dlsutils.e.f((ctaT0 == null || (meta = ctaT0.getMeta()) == null) ? null : meta.getCtaTextColor(), "color_primary"), in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
        }
        this.W.f(iT);
        String ctaBgImage = (ctaT0 == null || (meta3 = ctaT0.getMeta()) == null) ? null : meta3.getCtaBgImage();
        ObservableField observableField = this.T;
        ObservableBoolean observableBoolean = this.S;
        ObservableField observableField2 = this.R;
        int i2 = this.v;
        if (ctaBgImage != null && !StringsKt.T(ctaBgImage)) {
            BusinessLine businessLine = BusinessLine.Instamart;
            Integer numValueOf = i2 > 0 ? Integer.valueOf(i2) : null;
            int i3 = this.x;
            observableField2.f(in.swiggy.android.commonsui.utils.dls.j.a(this.f69443d, businessLine, numValueOf, i3 > 0 ? Integer.valueOf(i3) : null, false, false, 994).b(i3, i2, ctaBgImage));
            observableBoolean.f(true);
            observableField.f(null);
            return;
        }
        observableField2.f(null);
        observableBoolean.f(false);
        if (ctaT0 == null || (meta2 = ctaT0.getMeta()) == null || (backgroundGradientColors = meta2.getBackgroundGradientColors()) == null) {
            backgroundGradientColors = EmptyList.f87280a;
        }
        List<String> list = backgroundGradientColors;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(in.swiggy.android.widget.grid.rxcards.view.di.b.Z((String) it.next(), 0)));
        }
        int[] iArrD0 = CollectionsKt.D0(arrayList);
        int length = iArrD0.length;
        if (length != 0) {
            if (length != 1) {
                Integer numValueOf2 = i2 > 0 ? Integer.valueOf(i2) : null;
                int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_160dp);
                int iN = kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_24dp) + (kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_10dp) * 2);
                if (iN < 1) {
                    iN = 1;
                }
                float fHypot = (float) Math.hypot(((double) iIntValue) / 2.0d, iN);
                if (fHypot < 1.0f) {
                    fHypot = 1.0f;
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setGradientType(1);
                gradientDrawable.setGradientCenter(0.5f, -2.0f);
                gradientDrawable.setGradientRadius(fHypot);
                gradientDrawable.setColors(iArrD0);
                colorDrawable = gradientDrawable;
            } else {
                colorDrawable = new ColorDrawable(iArrD0[0]);
            }
        }
        observableField.f(colorDrawable);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        this.L.f(false);
        this.p2 = false;
        Y0();
    }

    public final void d1() {
        for (in.swiggy.android.mvvm.base.a aVar : CollectionsKt.E0(this.O)) {
            r rVar = aVar instanceof r ? (r) aVar : null;
            if (rVar != null) {
                rVar.s1(ItemWidgetReXStoreViewModel$ReXPreselectTooltipKind.AWARENESS, null);
            }
        }
    }

    public final void f1() {
        ObservableArrayList observableArrayList = this.O;
        Iterator it = CollectionsKt.E0(observableArrayList).iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
        observableArrayList.clear();
    }

    public final void h1() {
        this.B.f(0);
        this.C.f(0);
        this.D.f(0);
    }

    public final void i1() {
        z zVar;
        AnalyticsData analyticsDataA;
        if (this.A0 <= 0 || this.C0 <= 0) {
            return;
        }
        h1();
        in.swiggy.android.tejas.im.itemscard.data.b bVar = (in.swiggy.android.tejas.im.itemscard.data.b) CollectionsKt.W(this.p0, this.f69442c.getData().i());
        if (bVar == null || (analyticsDataA = bVar.a()) == null) {
            zVar = this;
        } else {
            EventType eventType = EventType.IMPRESSION;
            String screenName = analyticsDataA.getScreenName();
            String impressionObjectName = analyticsDataA.getImpressionObjectName();
            if (impressionObjectName == null) {
                impressionObjectName = "-";
            }
            String str = impressionObjectName;
            String context = analyticsDataA.getContext();
            if (context == null || StringsKt.T(context)) {
                context = "{\"state\":\"No item found\"}";
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(context);
                    jSONObject.put("state", "No item found");
                    context = JSONObjectInstrumentation.toString(jSONObject);
                } catch (Exception unused) {
                }
            }
            String str2 = context;
            zVar = this;
            zVar.Q0(eventType, screenName, str, null, str2, analyticsDataA.getExtraData());
        }
        zVar.f1();
        zVar.O.add(new in.swiggy.android.widget.clustercard.itemwidget.tab.a(zVar.C0));
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0114  */
    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        String impressionObjectName;
        String screenName;
        boolean z;
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        LinkedHashMap linkedHashMap;
        int i2;
        z zVar = this;
        super.init();
        EventType eventType = EventType.IMPRESSION;
        AnalyticsData analyticsDataR0 = zVar.R0();
        if (analyticsDataR0 == null || (impressionObjectName = analyticsDataR0.getImpressionObjectName()) == null) {
            impressionObjectName = "-";
        }
        String str = impressionObjectName;
        AnalyticsData analyticsDataR1 = zVar.R0();
        if (analyticsDataR1 == null || (screenName = analyticsDataR1.getScreenName()) == null) {
            screenName = zVar.b;
        }
        AnalyticsData analyticsDataR2 = zVar.R0();
        String context = analyticsDataR2 != null ? analyticsDataR2.getContext() : null;
        AnalyticsData analyticsDataR3 = zVar.R0();
        zVar.Q0(eventType, screenName, str, null, context, analyticsDataR3 != null ? analyticsDataR3.getExtraData() : null);
        ItemsCollectionCardEntity itemsCollectionCardEntity = zVar.f69442c;
        MediaConfig mediaConfigH = itemsCollectionCardEntity.getData().h();
        int i3 = zVar.v;
        ObservableField observableField = zVar.F;
        ObservableBoolean observableBoolean = zVar.K;
        ObservableBoolean observableBoolean2 = zVar.J;
        ObservableField observableField2 = zVar.H;
        if (mediaConfigH == null) {
            observableField.f(null);
            observableField2.f(null);
            observableBoolean2.f(false);
            observableBoolean.f(false);
        } else {
            Integer numValueOf = Integer.valueOf(i3);
            if (i3 <= 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
            MediaType media_type = mediaConfigH.getMedia_type();
            int i4 = y.f69440c[(Intrinsics.e(media_type, MediaType.MEDIA_TYPE_IMAGE.INSTANCE) ? CreativeAssetType.IMAGE : Intrinsics.e(media_type, MediaType.MEDIA_TYPE_LOTTIE.INSTANCE) ? CreativeAssetType.LOTTIE : CreativeAssetType.INVALID).ordinal()];
            if (i4 == 1) {
                observableField.f(((in.swiggy.android.dls.imageloading.h) zVar.u.getF87262a()).b(zVar.s, iIntValue, mediaConfigH.getCreative_id()));
                observableField2.f(null);
                observableBoolean2.f(true);
                observableBoolean.f(false);
            } else if (i4 != 2) {
                observableField.f(null);
                observableField2.f(null);
                observableBoolean2.f(false);
                observableBoolean.f(false);
            } else {
                observableField.f(null);
                observableField2.f(mediaConfigH.getCreative_id());
                observableBoolean2.f(false);
                observableBoolean.f(true);
            }
        }
        String strB = itemsCollectionCardEntity.getData().b();
        zVar.N.f(strB != null ? in.swiggy.android.widget.grid.rxcards.view.di.b.Z(strB, 0) : 0);
        List listI = itemsCollectionCardEntity.getData().i();
        int size = listI.size();
        int i5 = y.f69439a[zVar.o.ordinal()];
        if (i5 == 1) {
            z = false;
        } else if (i5 != 2) {
            androidx.work.impl.model.p.j();
            return;
        } else if (size > 1) {
            z = true;
        } else {
            z = false;
        }
        zVar.V.f(z);
        if (z) {
            Iterator it = listI.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                linkedHashMap = zVar.c0;
                if (!zHasNext) {
                    break;
                }
                in.swiggy.android.tejas.im.itemscard.data.b bVar = (in.swiggy.android.tejas.im.itemscard.data.b) it.next();
                String strC = bVar.c();
                if (strC != null) {
                    if (bVar.d().isEmpty()) {
                        CTA ctaA = bVar.e().a();
                        if (in.swiggy.android.commons.utils.p.f(ctaA != null ? ctaA.getLink() : null) == null) {
                            linkedHashMap.put(strC, new in.swiggy.android.widget.clustercard.itemwidget.tab.f(bVar.b()));
                        }
                    } else {
                        linkedHashMap.put(strC, new in.swiggy.android.widget.clustercard.itemwidget.tab.g(bVar.d(), null));
                    }
                }
            }
            int iD = kotlin.ranges.r.d(zVar.p0, 0, listI.size() - 1);
            zVar.p0 = iD;
            in.swiggy.android.tejas.im.itemscard.data.b bVar2 = (in.swiggy.android.tejas.im.itemscard.data.b) listI.get(iD);
            String strC2 = bVar2.c();
            if (strC2 != null && bVar2.d().isEmpty() && !itemsCollectionCardEntity.getData().g().isEmpty()) {
                linkedHashMap.put(strC2, new in.swiggy.android.widget.clustercard.itemwidget.tab.g(itemsCollectionCardEntity.getData().g(), null));
            }
            ObservableArrayList observableArrayList = zVar.P;
            observableArrayList.clear();
            List list = listI;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            int i6 = 0;
            for (Object obj : list) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                in.swiggy.android.tejas.im.itemscard.data.b bVar3 = (in.swiggy.android.tejas.im.itemscard.data.b) obj;
                boolean z2 = i6 == zVar.p0;
                w wVar = new w(zVar, 4);
                int size2 = listI.size();
                if (size2 <= 0) {
                    i2 = 0;
                } else {
                    int iN = zVar.f69445f.n(in.swiggy.android.commonsui.ui.g.dimen_86dp);
                    if (i3 > 0) {
                        int i8 = i3 - (zVar.E * 2);
                        if (i8 < size2) {
                            i8 = size2;
                        }
                        int i9 = i8 / size2;
                        int i10 = i8 % size2;
                        if (i6 == size2 - 1) {
                            iN = i10 + i9;
                            i2 = iN;
                        } else {
                            i2 = i9;
                        }
                    } else {
                        i2 = iN;
                    }
                }
                z zVar2 = zVar;
                zVar = zVar2;
                in.swiggy.android.widget.clustercard.itemwidget.tab.d dVar = new in.swiggy.android.widget.clustercard.itemwidget.tab.d(i6, bVar3, z2, zVar.f69445f, zVar.f69443d, wVar, i2, new ItemsCollectionClusterCardViewModel$initTabs$1$2(1, zVar2, z.class, "onTabSelected", "onTabSelected(I)V", 0), zVar.f69448i, zVar.f69441a);
                dVar.init();
                arrayList.add(dVar);
                i6 = i7;
            }
            observableArrayList.addAll(arrayList);
        }
        zVar.a1();
        WeakReference<LifecycleOwner> lifecycleOwner2 = zVar.getLifecycleOwner();
        if (lifecycleOwner2 == null || (lifecycleOwner = lifecycleOwner2.get()) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            return;
        }
        kotlinx.coroutines.n.w(lifecycleScope, null, null, new ItemsCollectionClusterCardViewModel$startItemsConfigCollector$1(zVar, null), 3);
    }

    public final void k1(in.swiggy.android.tejas.commons.error.s sVar, Integer num, Function0 function0) {
        if (this.A0 <= 0 || this.C0 <= 0) {
            return;
        }
        h1();
        int i2 = in.swiggy.android.widget.clustercard.w.img_rex_error;
        int i3 = in.swiggy.android.widget.clustercard.z.items_collection_tab_error_title;
        in.swiggy.android.mvvm.services.k kVar = this.f69445f;
        in.swiggy.android.viewmodelfactoryutils.error.j jVar = new in.swiggy.android.viewmodelfactoryutils.error.j(i2, kVar.getString(i3), null, function0, new w(this, 5));
        dagger.b bVar = this.V1;
        if (bVar == null) {
            Intrinsics.l("instamartErrorVmFactoryMembersInjector");
            throw null;
        }
        bVar.injectMembers(jVar);
        in.swiggy.android.viewmodelfactoryutils.d dVarD = jVar.d(sVar, null, num);
        String string = kVar.getString(in.swiggy.android.widget.clustercard.z.items_collection_tab_error_title);
        String string2 = kVar.getString(in.swiggy.android.widget.clustercard.z.items_collection_tab_error_subtitle);
        String string3 = kVar.getString(in.swiggy.android.widget.clustercard.z.items_collection_tab_retry);
        this.U.f(false);
        f1();
        if (!dVarD.f68377h.b) {
            dVarD.f68375f.f(string);
            dVarD.f68376g.f(string2);
            dVarD.f68380k.f(string3);
            dVarD.f68381l = function0;
        }
        this.O.add(dVarD);
    }

    public final void l1(int i2, String str, in.swiggy.android.widget.clustercard.itemwidget.usecase.c cVar) {
        in.swiggy.android.tejas.commons.error.s qVar = cVar.f69419a;
        if (qVar == null) {
            Throwable th = cVar.b;
            String message = th != null ? th.getMessage() : null;
            if (message == null) {
                message = "";
            }
            qVar = new in.swiggy.android.tejas.commons.error.q(message, null, null, null, cVar.b, 14);
        }
        k1(qVar, cVar.f69420c, new com.moengage.pushbase.internal.r(this, i2, str));
    }

    public final void m1(int i2, int i3, List list) {
        int iN;
        int i4;
        ArrayList arrayList;
        Function0 function0;
        ObservableInt observableInt;
        String str;
        in.swiggy.android.imCart.y yVar;
        in.swiggy.android.instamart.repository.k kVar;
        in.swiggy.android.widget.instamart.item.kit.helpers.l lVar;
        ObservableInt observableInt2;
        in.swiggy.android.imCart.listeners.m mVar;
        in.swiggy.android.listingkit.handlers.c cVar;
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        this.B.f(M0());
        this.C.f(I0());
        this.D.f(K0());
        int i5 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_42dp;
        in.swiggy.android.mvvm.services.k kVar2 = this.f69445f;
        int iN2 = kVar2.n(i5);
        int iN3 = kVar2.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_80dp);
        int[] iArr = y.f69439a;
        ReXClusterWidgetVariant reXClusterWidgetVariant = this.o;
        int i6 = iArr[reXClusterWidgetVariant.ordinal()];
        if (i6 == 1) {
            iN = kVar2.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
        } else {
            if (i6 != 2) {
                androidx.work.impl.model.p.j();
                return;
            }
            iN = kVar2.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp);
        }
        int i7 = iArr[reXClusterWidgetVariant.ordinal()];
        int i8 = 3;
        if (i7 == 1) {
            i4 = 4;
        } else {
            if (i7 != 2) {
                androidx.work.impl.model.p.j();
                return;
            }
            i4 = 3;
        }
        int iD = kotlin.ranges.r.d((i3 - (iN * i4)) / i4, iN2, iN3);
        dagger.a aVar = this.y1;
        if (aVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.listingkit.interfaces.k kVar3 = (in.swiggy.android.listingkit.interfaces.k) obj;
        dagger.a aVar2 = this.A1;
        if (aVar2 == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        Object obj2 = aVar2.get();
        obj2.getClass();
        IFeatureFlags iFeatureFlags = (IFeatureFlags) obj2;
        dagger.a aVar3 = this.C1;
        if (aVar3 == null) {
            Intrinsics.l("preSelectService");
            throw null;
        }
        Object obj3 = aVar3.get();
        obj3.getClass();
        in.swiggy.android.widget.instamart.item.kit.helpers.l lVar2 = (in.swiggy.android.widget.instamart.item.kit.helpers.l) obj3;
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar4 = this.W1;
        if (aVar4 == null) {
            Intrinsics.l("instamartDependenciesProvider");
            throw null;
        }
        in.swiggy.android.widget.instamart.item.dependencies.a aVar5 = aVar4.b;
        ItemsCollectionClusterCardViewModel$renderItems$factory$1 itemsCollectionClusterCardViewModel$renderItems$factory$1 = new ItemsCollectionClusterCardViewModel$renderItems$factory$1(1, this, z.class, "handleInstamartCollectionActionEvents", "handleInstamartCollectionActionEvents(Lin/swiggy/android/widget/instamart/item/kit/InstamartCollectionActionEvent;)V", 0);
        in.swiggy.android.listingkit.handlers.c cVar2 = this.X1;
        w wVar = new w(this, i8);
        boolean zBooleanValue = ((Boolean) this.a2.getF87262a()).booleanValue();
        in.swiggy.android.commonsui.utils.dls.i iVar = this.f69444e;
        iVar.getClass();
        in.swiggy.android.commonsui.utils.dls.j jVar = this.f69443d;
        jVar.getClass();
        in.swiggy.android.imCart.listeners.k kVar4 = this.f69446g;
        kVar4.getClass();
        in.swiggy.android.imCart.y yVar2 = this.f69447h;
        yVar2.getClass();
        in.swiggy.android.instamart.repository.k kVar5 = this.f69450k;
        kVar5.getClass();
        Function0 function1 = this.p;
        function1.getClass();
        ObservableInt observableInt3 = this.Y1;
        observableInt3.getClass();
        ObservableInt observableInt4 = this.Z1;
        observableInt4.getClass();
        BusinessLine businessLine = BusinessLine.Instamart;
        Function0 function2 = this.f69449j;
        ArrayList arrayList2 = function2 != null ? (ArrayList) function2.invoke() : null;
        AnalyticsData analyticsDataR0 = R0();
        Map<String, String> extraData = analyticsDataR0 != null ? analyticsDataR0.getExtraData() : null;
        businessLine.getClass();
        ItemsCollectionClusterCardViewModel$renderItems$factory$1 itemsCollectionClusterCardViewModel$renderItems$factory$2 = itemsCollectionClusterCardViewModel$renderItems$factory$1;
        String str2 = this.b;
        if (extraData != null) {
            HashMap mapR = a1.r(extraData);
            if (str2 != null) {
                mapR.put("screenName", str2);
            }
            arrayList = new ArrayList();
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
            mapR.remove("storeId");
            arrayList.add(mapR);
        } else {
            arrayList = null;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i10 = i9 + 1;
            if (i9 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            ItemWidgetEntity itemWidgetEntity = (ItemWidgetEntity) next;
            Iterator it2 = it;
            com.moengage.core.internal.data.reports.j jVar2 = new com.moengage.core.internal.data.reports.j(1, arrayList);
            str2.getClass();
            itemWidgetEntity.getClass();
            in.swiggy.android.analytics.interfaces.a aVar6 = this.f69448i;
            aVar6.getClass();
            int i11 = in.swiggy.android.widget.clustercard.itemwidget.factory.a.f69360a[itemWidgetEntity.getViewType().ordinal()];
            ArrayList arrayList4 = arrayList;
            HashMap map = this.f69451l;
            if (i11 == 1) {
                function0 = function1;
                observableInt = observableInt4;
                str = str2;
                yVar = yVar2;
                kVar = kVar5;
                lVar = lVar2;
                observableInt2 = observableInt3;
                cVar = cVar2;
                mVar = new m(i9, str, itemWidgetEntity, jVar, iVar, kVar2, kVar4, kVar3, iFeatureFlags, yVar, iD, jVar2, aVar6, kVar, map, cVar, wVar, observableInt2, observableInt, aVar5, zBooleanValue);
            } else if (i11 != 2) {
                function0 = function1;
                observableInt2 = observableInt3;
                observableInt = observableInt4;
                lVar = lVar2;
                str = str2;
                yVar = yVar2;
                kVar = kVar5;
                mVar = null;
                cVar = cVar2;
            } else {
                str = str2;
                Function0 function3 = function1;
                observableInt = observableInt4;
                int i12 = iD;
                yVar = yVar2;
                in.swiggy.android.instamart.repository.k kVar6 = kVar5;
                in.swiggy.android.widget.instamart.item.kit.helpers.l lVar3 = lVar2;
                observableInt2 = observableInt3;
                mVar = new r(i9, str, itemWidgetEntity, jVar, iVar, kVar2, kVar4, kVar3, iFeatureFlags, yVar, lVar3, i12, jVar2, aVar6, kVar6, map, aVar5, itemsCollectionClusterCardViewModel$renderItems$factory$2, function3);
                lVar = lVar3;
                function0 = function3;
                cVar = cVar2;
                iD = i12;
                kVar = kVar6;
            }
            if (mVar != null) {
                arrayList3.add(mVar);
            }
            it = it2;
            observableInt3 = observableInt2;
            observableInt4 = observableInt;
            str2 = str;
            yVar2 = yVar;
            cVar2 = cVar;
            i9 = i10;
            lVar2 = lVar;
            arrayList = arrayList4;
            itemsCollectionClusterCardViewModel$renderItems$factory$2 = itemsCollectionClusterCardViewModel$renderItems$factory$2;
            function1 = function0;
            kVar5 = kVar;
        }
        f1();
        this.O.addAll(CollectionsKt.w0(arrayList3, i2 < 350 ? 3 : Integer.MAX_VALUE));
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : CollectionsKt.E0(this.O)) {
            in.swiggy.android.imCart.listeners.b bVar = aVar instanceof in.swiggy.android.imCart.listeners.b ? (in.swiggy.android.imCart.listeners.b) aVar : null;
            if (bVar != null) {
                bVar.n1(iVar);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        u1 u1Var = this.m2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.k2.e(null);
        f1();
        ((in.swiggy.android.widget.multisizemxn.item.d) this.M.getF87262a()).a();
        super.onRelease();
    }

    public final void p1() {
        if (this.A0 <= 0 || this.C0 <= 0) {
            return;
        }
        this.U.f(false);
        int iI0 = I0() + M0();
        h1();
        f1();
        int i2 = this.C0;
        int i3 = this.x;
        int i4 = i2 + i3 + iI0;
        dagger.a aVar = this.A1;
        if (aVar == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        this.O.add(new in.swiggy.android.widget.clustercard.itemwidget.tab.b(i4, i3, (IFeatureFlags) aVar.get()));
    }

    public final void q1() {
        String strC = ((in.swiggy.android.tejas.im.itemscard.data.b) this.f69442c.getData().i().get(this.p0)).c();
        if (strC == null) {
            return;
        }
        in.swiggy.android.widget.clustercard.itemwidget.tab.i iVar = (in.swiggy.android.widget.clustercard.itemwidget.tab.i) this.c0.get(strC);
        if (iVar instanceof in.swiggy.android.widget.clustercard.itemwidget.tab.g) {
            m1(this.A0, this.C0, ((in.swiggy.android.widget.clustercard.itemwidget.tab.g) iVar).f69409a);
            return;
        }
        if (Intrinsics.e(iVar, in.swiggy.android.widget.clustercard.itemwidget.tab.h.f69410a)) {
            p1();
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.clustercard.itemwidget.tab.e) {
            l1(this.p0, strC, ((in.swiggy.android.widget.clustercard.itemwidget.tab.e) iVar).f69407a);
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.clustercard.itemwidget.tab.f) {
            i1();
            return;
        }
        if (iVar != null) {
            androidx.work.impl.model.p.j();
            return;
        }
        int i2 = this.p0;
        if (U0(i2) == null) {
            i1();
            return;
        }
        m1(this.A0, this.C0, EmptyList.f87280a);
        P0(i2, strC);
    }

    public final void s1(in.swiggy.android.tejas.commons.error.s sVar, Integer num) {
        this.n2 = ItemsCollectionClusterCardViewModel$CardRefreshState.ERROR;
        this.b2.f(false);
        if (sVar == null) {
            sVar = new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30);
        }
        k1(sVar, num, new ItemsCollectionClusterCardViewModel$showRefreshError$1(0, this, z.class, "onRefreshRetryClick", "onRefreshRetryClick()V", 0));
    }

    public final void u1() {
        CardRefreshInfo cardRefreshInfo;
        String endpoint;
        if (this.n2 == ItemsCollectionClusterCardViewModel$CardRefreshState.READY && this.p2 && this.q2 && (cardRefreshInfo = this.o2) != null && (endpoint = cardRefreshInfo.getEndpoint()) != null) {
            if (StringsKt.T(endpoint)) {
                endpoint = null;
            }
            if (endpoint == null) {
                return;
            }
            if (((Boolean) this.q.invoke(Integer.valueOf(this.f69441a), endpoint)).booleanValue()) {
                this.n2 = ItemsCollectionClusterCardViewModel$CardRefreshState.FETCHING;
                this.b2.f(false);
                p1();
            }
        }
    }

    public final void x1() {
        this.b2.f(this.p2 && this.q2 && this.n2 == ItemsCollectionClusterCardViewModel$CardRefreshState.STAGGERING);
    }
}
