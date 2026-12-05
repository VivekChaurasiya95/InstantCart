package in.swiggy.android.discovery.usecases;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.DiscoveryScreenLinkProcessor;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.instamart_base.store.ServiceabilityType;
import in.swiggy.android.mndutils.navigation.g3;
import in.swiggy.android.mndutils.navigation.s4;
import in.swiggy.android.mndutils.navigation.w2;
import in.swiggy.android.mndutils.navigation.y2;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.feature.address.model.Address;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.commonapp_kit.discovery.a {
    public SharedPreferences A;
    public final MutableLiveData A0;
    public boolean A1;
    public in.swiggy.android.mvvm.services.k B;
    public in.swiggy.koordinates.compass.core.b C;
    public final io.reactivex.disposables.a C0;
    public boolean C1;
    public in.swiggy.android.splashcommon.b D;
    public in.swiggy.android.repositories.interfaces.a E;
    public in.swiggy.android.commonsui.utils.dls.i F;
    public in.swiggy.android.feature.address.dormantNudges.a G;
    public ICartOperationsService H;
    public IFeatureFlags I;
    public in.swiggy.android.discovery.pageskeleton.datamanager.b J;
    public in.swiggy.android.commons.utils.contextservice.c K;
    public dagger.a L;
    public dagger.a M;
    public in.swiggy.android.feature.homevideopopup.c N;
    public in.swiggy.android.fragments.p004dynamicwidget.k O;
    public in.swiggy.android.discovery.permissions.pushnotification.a P;
    public in.swiggy.android.feature.dbbpopup.datamanager.d Q;
    public in.swiggy.android.feature.splash.a R;
    public in.swiggy.android.discovery.utils.k S;
    public in.swiggy.android.feature.instamart.usecase.b T;
    public boolean T1;
    public in.swiggy.android.apputils.c0 U;
    public boolean U1;
    public in.swiggy.android.composer.common.m V;
    public final ObservableBoolean V1;
    public in.swiggy.android.utils.y W;
    public final ObservableBoolean W1;
    public in.swiggy.android.feature.home.c X;
    public final ObservableInt X1;
    public in.swiggy.koordinates.core.e Y;
    public final ObservableBoolean Y1;
    public in.swiggy.android.locationhalfcard.handler.c Z;
    public boolean Z1;
    public boolean a2;
    public boolean b2;
    public final MediatorLiveData c0;
    public final io.reactivex.android.schedulers.e c1;
    public final ObservableBoolean c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f43012d;
    public final boolean d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData f43013e;
    public final io.reactivex.s e1;
    public boolean e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData f43014f;
    public String f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o0 f43015g;
    public final ObservableBoolean g1;
    public dagger.a g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.discovery.overlay.a f43016h;
    public final Lazy h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.overlay.handler.b f43017i;
    public final t i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f43018j;
    public final Lazy j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.a f43019k;
    public final Lazy k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.clusterwidget.masthead.i f43020l;
    public final Lazy l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f43021m;
    public final com.google.android.material.snackbar.e m2;
    public final in.swiggy.android.commons.utils.a n;
    public final Lazy n2;
    public final ObservableField o;
    public final Lazy o2;
    public final in.swiggy.android.utils.w p;
    public final MediatorLiveData p0;
    public final ObservableField p1;
    public final Lazy p2;
    public final in.swiggy.android.discovery.pageviewmodels.e q;
    public final Lazy q2;
    public final Function0 r;
    public final Lazy r2;
    public final in.swiggy.android.discovery.pageviewmodels.f0 s;
    public final Lazy s2;
    public final MutableLiveData t;
    public final b2 u;
    public final in.swiggy.android.feature.dineout.loyalty.d v;
    public final in.swiggy.android.mxn.feature.habitforming.j w;
    public final in.swiggy.android.discovery.dynamicbottombar.d x;
    public final ObservableField x1;
    public in.swiggy.android.commoninterfaces.d y;
    public final ObservableBoolean y1;
    public dagger.b z;

    public y(q qVar, MediatorLiveData mediatorLiveData, MediatorLiveData mediatorLiveData2, MutableLiveData mutableLiveData, o0 o0Var, in.swiggy.android.discovery.overlay.a aVar, in.swiggy.android.overlay.handler.b bVar, in.swiggy.android.instamart.repository.k kVar, in.swiggy.android.instamart.repository.a aVar2, in.swiggy.android.clusterwidget.masthead.i iVar, in.swiggy.android.cappingsdk.b bVar2, in.swiggy.android.commons.utils.a aVar3, ObservableField observableField, in.swiggy.android.utils.w wVar, in.swiggy.android.discovery.pageviewmodels.e eVar, Function0 function0, in.swiggy.android.discovery.pageviewmodels.f0 f0Var, MediatorLiveData mediatorLiveData3, ObservableArrayList observableArrayList, b2 b2Var, in.swiggy.android.feature.dineout.loyalty.d dVar, in.swiggy.android.mxn.feature.habitforming.j jVar, in.swiggy.android.discovery.dynamicbottombar.d dVar2) {
        qVar.getClass();
        mediatorLiveData.getClass();
        mediatorLiveData2.getClass();
        mutableLiveData.getClass();
        o0Var.getClass();
        aVar.getClass();
        bVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        iVar.getClass();
        observableField.getClass();
        f0Var.getClass();
        mediatorLiveData3.getClass();
        observableArrayList.getClass();
        b2Var.getClass();
        dVar.getClass();
        dVar2.getClass();
        this.f43012d = qVar;
        this.f43013e = mediatorLiveData;
        this.f43014f = mutableLiveData;
        this.f43015g = o0Var;
        this.f43016h = aVar;
        this.f43017i = bVar;
        this.f43018j = kVar;
        this.f43019k = aVar2;
        this.f43020l = iVar;
        this.f43021m = bVar2;
        this.n = aVar3;
        this.o = observableField;
        this.p = wVar;
        this.q = eVar;
        this.r = function0;
        this.s = f0Var;
        this.t = mediatorLiveData3;
        this.u = b2Var;
        this.v = dVar;
        this.w = jVar;
        this.x = dVar2;
        MediatorLiveData mediatorLiveData4 = new MediatorLiveData();
        this.c0 = mediatorLiveData4;
        this.p0 = mediatorLiveData4;
        this.A0 = new MutableLiveData(kotlin.collections.p0.c());
        this.C0 = new io.reactivex.disposables.a();
        this.c1 = io.reactivex.android.schedulers.b.a();
        io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.e1 = sVar;
        int i2 = 0;
        this.g1 = new ObservableBoolean(false);
        this.p1 = new ObservableField();
        this.x1 = new ObservableField("");
        int i3 = 1;
        this.y1 = new ObservableBoolean(true);
        this.C1 = true;
        this.U1 = true;
        this.V1 = new ObservableBoolean(false);
        this.W1 = new ObservableBoolean(true);
        this.X1 = new ObservableInt(0);
        this.Y1 = new ObservableBoolean(!in.swiggy.android.dish.dishviewmodels.s.O(qVar) && qVar.k() == DiscoveryType.LANDING);
        this.c2 = new ObservableBoolean(false);
        this.d2 = qVar.F() || qVar.f42943j;
        this.f2 = "";
        int i4 = 7;
        this.h2 = LazyKt.lazy(new w(this, i4));
        this.i2 = new t(this, i4);
        this.j2 = LazyKt.lazy(new w(this, i2));
        this.k2 = LazyKt.lazy(new w(this, 9));
        this.l2 = LazyKt.lazy(new w(this, 10));
        this.m2 = new com.google.android.material.snackbar.e(this, 17);
        this.n2 = LazyKt.lazy(new w(this, 11));
        this.o2 = LazyKt.lazy(new w(this, i3));
        this.p2 = LazyKt.lazy(new w(this, 2));
        this.q2 = LazyKt.lazy(new w(this, 3));
        this.r2 = LazyKt.lazy(new w(this, 4));
        this.s2 = LazyKt.lazy(new w(this, 8));
    }

    public static final void R3(y yVar, in.swiggy.android.tejas.feature.home.model.o oVar, Drawable drawable) {
        if (yVar.b2) {
            return;
        }
        yVar.b2 = true;
        String strF = oVar.f();
        long jB = ((long) oVar.b()) * 1000;
        if (drawable == null) {
            drawable = yVar.a4().f(in.swiggy.android.accounts.d.ic_clear_filled);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryLandingUseCase$showSnackBar$$inlined$ioScope$1(null, yVar, new in.swiggy.dls.componentkit.snackbar.datamodels.g(strF, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawable, new in.swiggy.android.discovery.fragment.c(21)), jB, false, (in.swiggy.android.dls.a) null, 64)), 2);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void L3() {
        this.A1 = false;
        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) this.o.e();
        if (iVar != null) {
            iVar.s();
        }
        this.T1 = false;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void N3() {
        this.A1 = true;
        ((in.swiggy.android.instamart_tooltip_kit.e1) this.h2.getF87262a()).c();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        this.A1 = true;
        this.V1.f(false);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:20:0x0046  */
    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0072  */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:38:0x007c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0117  */
    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        o0 o0Var;
        dagger.a aVar;
        boolean z;
        LambdaSubscriber lambdaSubscriber;
        dagger.a aVar2;
        boolean z2;
        this.A1 = false;
        this.V1.f(true);
        if (this.T1) {
            o0.u5(this.f43015g);
            this.T1 = false;
        }
        o0 o0Var2 = this.f43015g;
        if (o0Var2.B3) {
            o0Var = this.f43015g;
            if (in.swiggy.android.dish.dishviewmodels.s.O(o0Var.f42908d)) {
                aVar = o0Var.p1;
                if (aVar != null) {
                    Intrinsics.l("itemPassWrapperUseCase");
                    throw null;
                }
                z = ((i1) aVar.get()).b;
            } else {
                z = false;
            }
            if (z) {
                aVar2 = o0Var.p1;
                if (aVar2 != null) {
                    Intrinsics.l("itemPassWrapperUseCase");
                    throw null;
                }
                i1 i1Var = (i1) aVar2.get();
                boolean z3 = i1Var.b;
                i1Var.b = false;
                o0.u5(o0Var);
            } else if (o0Var.B3) {
                lambdaSubscriber = o0Var.C3;
                if (lambdaSubscriber != null) {
                    if (lambdaSubscriber.isDisposed()) {
                        lambdaSubscriber = null;
                    }
                    if (lambdaSubscriber != null) {
                        SubscriptionHelper.cancel(lambdaSubscriber);
                    }
                }
                int i2 = io.reactivex.d.f86431a;
                io.reactivex.internal.operators.flowable.p0 p0VarQ = io.reactivex.d.q(2L, TimeUnit.SECONDS, io.reactivex.schedulers.f.b);
                Object f87262a = o0Var.c3.getF87262a();
                f87262a.getClass();
                io.reactivex.disposables.b bVarL = p0VarQ.i((io.reactivex.s) f87262a).l(new v(4, new a0(o0Var, 3)), new com.squareup.wire.a(new in.swiggy.android.discovery.pageviewmodels.z(8), 25));
                o0Var.C3 = (LambdaSubscriber) bVarL;
                o0Var.a3.b(bVarL);
            }
        } else {
            if (in.swiggy.android.dish.dishviewmodels.s.O(o0Var2.f42908d)) {
                dagger.a aVar3 = o0Var2.p1;
                if (aVar3 == null) {
                    Intrinsics.l("itemPassWrapperUseCase");
                    throw null;
                }
                z2 = ((i1) aVar3.get()).b;
            } else {
                z2 = false;
            }
            if (z2) {
                o0Var = this.f43015g;
                if (in.swiggy.android.dish.dishviewmodels.s.O(o0Var.f42908d)) {
                    z = false;
                } else {
                    aVar = o0Var.p1;
                    if (aVar != null) {
                        Intrinsics.l("itemPassWrapperUseCase");
                        throw null;
                    }
                    z = ((i1) aVar.get()).b;
                }
                if (z) {
                    aVar2 = o0Var.p1;
                    if (aVar2 != null) {
                        Intrinsics.l("itemPassWrapperUseCase");
                        throw null;
                    }
                    i1 i1Var2 = (i1) aVar2.get();
                    boolean z4 = i1Var2.b;
                    i1Var2.b = false;
                    o0.u5(o0Var);
                } else if (o0Var.B3) {
                    lambdaSubscriber = o0Var.C3;
                    if (lambdaSubscriber != null) {
                        if (lambdaSubscriber.isDisposed()) {
                            lambdaSubscriber = null;
                        }
                        if (lambdaSubscriber != null) {
                            SubscriptionHelper.cancel(lambdaSubscriber);
                        }
                    }
                    int i3 = io.reactivex.d.f86431a;
                    io.reactivex.internal.operators.flowable.p0 p0VarQ2 = io.reactivex.d.q(2L, TimeUnit.SECONDS, io.reactivex.schedulers.f.b);
                    Object f87262a2 = o0Var.c3.getF87262a();
                    f87262a2.getClass();
                    io.reactivex.disposables.b bVarL2 = p0VarQ2.i((io.reactivex.s) f87262a2).l(new v(4, new a0(o0Var, 3)), new com.squareup.wire.a(new in.swiggy.android.discovery.pageviewmodels.z(8), 25));
                    o0Var.C3 = (LambdaSubscriber) bVarL2;
                    o0Var.a3.b(bVarL2);
                }
            }
        }
        in.swiggy.android.apputils.c0 c0Var = this.U;
        if (c0Var == null) {
            Intrinsics.l("swiggyDataSourceHandler");
            throw null;
        }
        if (((AtomicBoolean) c0Var.f30298a.f22678a).get()) {
            o0.u5(this.f43015g);
        }
        if (this.Z1) {
            this.r.invoke();
        }
        f4().k();
        if (in.swiggy.android.dish.dishviewmodels.s.O(this.f43012d)) {
            this.f43013e.setValue(new in.swiggy.android.commons.utils.l(new w2(this.f43015g.w.d())));
        }
        this.f43020l.i();
        this.f43020l.j();
    }

    public final void S3(List list) {
        boolean z = false;
        if (list != null) {
            List<HomeConfig> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                loop0: for (HomeConfig homeConfig : list2) {
                    if (homeConfig instanceof in.swiggy.android.tejas.feature.home.transformers.d) {
                        List listB = ((in.swiggy.android.tejas.feature.home.transformers.d) homeConfig).b();
                        if (!(listB instanceof Collection) || !listB.isEmpty()) {
                            Iterator it = listB.iterator();
                            while (it.hasNext()) {
                                if (((ListingCardEntity) it.next()) instanceof BottomBarEntity) {
                                    z = true;
                                    break loop0;
                                }
                            }
                        }
                    }
                }
            }
        }
        this.e2 = z;
        n4();
    }

    public final ObservableInt T3() {
        return this.X1;
    }

    public final in.swiggy.android.discovery.viewmodels.n U3() {
        return (in.swiggy.android.discovery.viewmodels.n) this.j2.getF87262a();
    }

    public final IFeatureFlags V3() {
        IFeatureFlags iFeatureFlags = this.I;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final in.swiggy.android.feature.home.c W3() {
        return this.X;
    }

    public final dagger.a X3() {
        dagger.a aVar = this.M;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final com.google.android.material.appbar.f Y3() {
        return (com.google.android.material.appbar.f) this.l2.getF87262a();
    }

    public final in.swiggy.android.discovery.pageskeleton.datamanager.b Z3() {
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.J;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("pageSkeletonDataManager");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k a4() {
        in.swiggy.android.mvvm.services.k kVar = this.B;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final String b4() {
        int i2 = x.f43010a[this.f43012d.o().ordinal()];
        if (i2 == 1) {
            return com.facebook.appevents.j.T(c4().getString("search_bar_item_dineout", "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"restaurants\",\"localities\",\"malls & landmarks\",\"cuisines\"],\"staticPlaceholder\":\"Search for restaurant, area, vibe...\"},\"height\":56,\"searchLink\":\"swiggy://explore?screenSource=dineout\"}"), "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"restaurants\",\"localities\",\"malls & landmarks\",\"cuisines\"],\"staticPlaceholder\":\"Search for restaurant, area, vibe...\"},\"height\":56,\"searchLink\":\"swiggy://explore?screenSource=dineout\"}");
        }
        if (i2 == 2) {
            return com.facebook.appevents.j.T(c4().getString("search_bar_item_instamart_v2", "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Cakes'\",\"'Notebooks'\",\"'Lassi'\",\"'Mango'\",\"'Biscuits'\",\"'Namkeens'\",\"'Tea'\",\"'Pasta'\"],\"staticPlaceholder\":\"Search for 'Atta, Curd, Earphones and more'\"},\"height\":50,\"searchLink\":\"swiggy://stores/instamart/search\"}"), "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Cakes'\",\"'Notebooks'\",\"'Lassi'\",\"'Mango'\",\"'Biscuits'\",\"'Namkeens'\",\"'Tea'\",\"'Pasta'\"],\"staticPlaceholder\":\"Search for 'Atta, Curd, Earphones and more'\"},\"height\":50,\"searchLink\":\"swiggy://stores/instamart/search\"}");
        }
        if (i2 == 3) {
            return com.facebook.appevents.j.T(c4().getString("search_bar_item_events", "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Party'\",\"'Live events'\",\"'Workshop'\",\"'Comedy'\",\"Venues\"],\"staticPlaceholder\":\"Search for Scenes around you\"},\"height\":56,\"searchLink\":\"swiggy://explore?screenSource=events\"}"), "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Party'\",\"'Live events'\",\"'Workshop'\",\"'Comedy'\",\"Venues\"],\"staticPlaceholder\":\"Search for Scenes around you\"},\"height\":56,\"searchLink\":\"swiggy://explore?screenSource=events\"}");
        }
        if (i2 != 4) {
            return null;
        }
        return com.facebook.appevents.j.T(c4().getString("android_gifting_search_bar_config", "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Gifts'\",\"'Occasions'\",\"'Cakes'\",\"'Beauty'\",\"'Clothing'\"],\"staticPlaceholder\":\"Let's find a gift they'll love…\"},\"height\":56,\"searchLink\":\"swiggy://explore?screenSource=gifting\"}"), "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Gifts'\",\"'Occasions'\",\"'Cakes'\",\"'Beauty'\",\"'Clothing'\"],\"staticPlaceholder\":\"Let's find a gift they'll love…\"},\"height\":56,\"searchLink\":\"swiggy://explore?screenSource=gifting\"}");
    }

    public final SharedPreferences c4() {
        SharedPreferences sharedPreferences = this.A;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public final boolean d4() {
        return ((Boolean) this.s2.getF87262a()).booleanValue();
    }

    public final dagger.a e4() {
        dagger.a aVar = this.g2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("surgeWidgetHandler");
        throw null;
    }

    public final in.swiggy.android.clusterwidget.themedrop.c f4() {
        return (in.swiggy.android.clusterwidget.themedrop.c) this.k2.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:123:0x027a  */
    public final void g4(ApiSource apiSource, Long l2, String str, List list) {
        int[] iArrD0;
        List listD;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVarF;
        in.swiggy.android.tejas.feature.home.model.pageconfig.l lVarA;
        String strB;
        int i2;
        int iZ;
        List listB;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.c cVarA;
        List listA;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b bVar;
        String strM;
        in.swiggy.android.instamart_base.store.l lVar;
        apiSource.getClass();
        if (this.y == null) {
            Intrinsics.l("buildConfigDataProvider");
            throw null;
        }
        ObservableField observableField = this.o;
        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
        if (iVar != null) {
            iVar.n(list, false);
        }
        q qVar = this.f43012d;
        int i3 = 1;
        if (in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
            List list2 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (obj instanceof in.swiggy.android.tejas.im.configs.g) {
                    arrayList.add(obj);
                }
            }
            in.swiggy.android.tejas.im.configs.g gVar = (in.swiggy.android.tejas.im.configs.g) CollectionsKt.firstOrNull(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof in.swiggy.android.tejas.im.configs.i) {
                    arrayList2.add(obj2);
                }
            }
            in.swiggy.android.tejas.im.configs.i iVar2 = (in.swiggy.android.tejas.im.configs.i) CollectionsKt.firstOrNull(arrayList2);
            if (gVar != null) {
                com.facebook.appevents.internal.e.P(c4(), "im_toolbar_icon_background_color", gVar.b());
                strM = defpackage.w.m(gVar.g(), " ", gVar.e());
            } else {
                strM = "";
            }
            this.f2 = strM;
            in.swiggy.android.commons.utils.l lVar2 = new in.swiggy.android.commons.utils.l(new s4(strM));
            MutableLiveData mutableLiveData = this.f43013e;
            mutableLiveData.setValue(lVar2);
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new y2(new in.swiggy.android.mndutils.model.m(a4().getString(in.swiggy.android.accounts.h.instamart), gVar == null ? null : a4().d(in.swiggy.android.commonapp.m.instamart_sla_string, gVar.g(), gVar.e()), ((iVar2 == null || (lVar = (in.swiggy.android.instamart_base.store.l) CollectionsKt.firstOrNull(iVar2.j())) == null) ? null : lVar.f54249g) == ServiceabilityType.FAST_SERVICEABLE ? Integer.valueOf(in.swiggy.android.dls.i.dls_ic_bolt_12dp) : null))));
        }
        if (this.s.c()) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list) {
                if (obj3 instanceof in.swiggy.android.tejas.feature.home.model.o) {
                    arrayList3.add(obj3);
                }
            }
            in.swiggy.android.tejas.feature.home.model.o oVar = (in.swiggy.android.tejas.feature.home.model.o) CollectionsKt.firstOrNull(arrayList3);
            if (oVar != null) {
                in.swiggy.android.commons.utils.contextservice.c cVar = this.K;
                if (cVar == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                String strA = ((in.swiggy.android.commons.utils.contextservice.b) cVar).A(((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), oVar.e());
                in.swiggy.android.commonsui.utils.dls.i iVar3 = this.F;
                if (iVar3 == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                in.swiggy.android.commonsui.utils.dls.i.b(iVar3, BucketKey$BucketKeyValue.PASSIVE, null, 2).R(strA, new a(this, oVar));
            }
        } else {
            in.swiggy.android.discovery.utils.s sVar = (in.swiggy.android.discovery.utils.s) e4().get();
            t tVar = new t(this, i3);
            sVar.getClass();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : list) {
                if (obj4 instanceof in.swiggy.android.tejas.feature.home.model.o) {
                    arrayList4.add(obj4);
                }
            }
            in.swiggy.android.tejas.feature.home.model.o oVar2 = (in.swiggy.android.tejas.feature.home.model.o) CollectionsKt.firstOrNull(arrayList4);
            if (oVar2 != null && !sVar.f43228g) {
                sVar.f43224c = oVar2;
                sVar.f43225d.f(true);
                tVar.invoke(oVar2);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                in.swiggy.android.tejas.feature.home.model.o oVar3 = sVar.f43224c;
                if (oVar3 == null || (listD = oVar3.d()) == null) {
                    iArrD0 = null;
                } else {
                    List list3 = listD;
                    ArrayList arrayList5 = new ArrayList(kotlin.collections.b0.q(list3, 10));
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList5.add(Integer.valueOf(androidx.transition.h.E((String) it.next())));
                    }
                    iArrD0 = CollectionsKt.D0(arrayList5);
                }
                GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArrD0);
                in.swiggy.android.tejas.feature.home.model.o oVar4 = sVar.f43224c;
                gradientDrawable.setOrientation(in.swiggy.android.widget.instamart.grid.di.a.m(oVar4 != null ? oVar4.c() : 0));
                sVar.f43226e.f(gradientDrawable);
            }
        }
        in.swiggy.android.discovery.viewmodels.i iVar4 = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
        if (iVar4 != null) {
            iVar4.p(list);
        }
        String str2 = qVar.o;
        if (!(str2 != null ? StringsKt.K(str2, "pathwayPageType", false) : false)) {
            in.swiggy.android.clusterwidget.themedrop.c.l(f4(), list, in.swiggy.android.menu.header.s.x(apiSource), 4);
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj5 : list) {
            if (obj5 instanceof in.swiggy.android.tejas.feature.home.transformers.g) {
                arrayList6.add(obj5);
            }
        }
        in.swiggy.android.tejas.feature.home.transformers.g gVar2 = (in.swiggy.android.tejas.feature.home.transformers.g) CollectionsKt.firstOrNull(arrayList6);
        if (gVar2 == null || (listB = gVar2.b()) == null) {
            bVarF = null;
        } else {
            ArrayList arrayList7 = new ArrayList();
            for (Object obj6 : listB) {
                if (obj6 instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a) {
                    arrayList7.add(obj6);
                }
            }
            in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a aVar = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a) CollectionsKt.firstOrNull(arrayList7);
            if (aVar == null || (cVarA = aVar.a()) == null || (listA = cVarA.a()) == null || (bVar = (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b) CollectionsKt.firstOrNull(listA)) == null) {
                bVarF = null;
            } else {
                bVarF = bVar.f();
            }
        }
        if (bVarF instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) {
            if (qVar.c() == BusinessLine.Dineout) {
                in.swiggy.android.mvvm.services.k kVarA4 = a4();
                String strB2 = ((in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) bVarF).b();
                ThemeType themeType = this.f43015g.a5() ? ThemeType.DINEOUT_DARK : ThemeType.DINEOUT_LIGHT;
                themeType.getClass();
                int i4 = in.swiggy.android.dlsutils.c.f45336a[themeType.ordinal()];
                iZ = in.swiggy.android.restaurantlistingpage.repeatitems.e.F(kVarA4, strB2, -1, i4 != 1 ? i4 != 2 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light);
            } else {
                iZ = k.a.z(((in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) bVarF).b(), a4().b(in.swiggy.android.commonsui.ui.f.white));
            }
            ((ObservableInt) f4().p.getF87262a()).f(iZ);
        } else {
            in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.c cVar2 = bVarF instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.c ? (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.c) bVarF : null;
            if (cVar2 == null || (strB = cVar2.b()) == null) {
                in.swiggy.android.clusterwidget.themedrop.c cVarF4 = f4();
                ObservableField observableFieldH = cVarF4.h();
                in.swiggy.android.tejas.feature.home.model.pageconfig.m mVar = cVarF4.D;
                observableFieldH.f(cVarF4.d((mVar == null || (lVarA = mVar.a()) == null) ? null : lVarA.d()));
            } else {
                f4().h().f(f4().d(strB));
            }
        }
        S3(list);
        LayoutType layoutTypeO = qVar.o();
        LayoutType layoutType = LayoutType.DINEOUT;
        in.swiggy.android.overlay.handler.b bVar2 = this.f43017i;
        if (layoutTypeO == layoutType) {
            bVar2.getClass();
            i2 = 4;
        } else {
            bVar2.getClass();
            i2 = 1;
        }
        in.swiggy.android.feature.homevideopopup.c cVar3 = this.N;
        if (cVar3 == null) {
            Intrinsics.l("videoDataManager");
            throw null;
        }
        in.swiggy.android.fragments.p004dynamicwidget.k kVar = this.O;
        if (kVar == null) {
            Intrinsics.l("dynamicWidgetDataManger");
            throw null;
        }
        in.swiggy.android.feature.dbbpopup.datamanager.d dVar = this.Q;
        if (dVar == null) {
            Intrinsics.l("bottomBarPopupDataManager");
            throw null;
        }
        in.swiggy.android.discovery.permissions.pushnotification.a aVar2 = this.P;
        if (aVar2 == null) {
            Intrinsics.l("multiCTAPopUpWidgetDataManager");
            throw null;
        }
        SharedPreferences sharedPreferencesC4 = c4();
        String str3 = str == null ? "null" : str;
        in.swiggy.android.feature.splash.a aVar3 = this.R;
        if (aVar3 == null) {
            Intrinsics.l("splashDataManager");
            throw null;
        }
        this.X = new in.swiggy.android.feature.home.c(list, cVar3, kVar, dVar, aVar2, this.f43013e, sharedPreferencesC4, this.f43017i, this, i2, l2, str3, aVar3, qVar.c(), ((Boolean) this.n2.getF87262a()).booleanValue(), 32);
        if (this.A1) {
            this.Z1 = true;
        } else {
            this.t.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.m0(new t(this, 2))));
        }
    }

    public final void h4(in.swiggy.android.discovery.pageskeleton.datamanager.e eVar) {
        BottomBarInfo data;
        BottomBarInfo data2;
        BottomBarItemThemeConfig lightThemeConfigs = null;
        BottomBarEntity bottomBarEntityD = this.s.d(this.x, null);
        BusinessLine businessLineC = this.f43012d.c();
        BusinessLine businessLine = BusinessLine.Dineout;
        o0 o0Var = this.f43015g;
        boolean z = businessLineC == businessLine && o0Var.a5();
        if (!(eVar instanceof in.swiggy.android.discovery.pageskeleton.datamanager.c)) {
            in.swiggy.android.mndutils.theming.f fVar = o0Var.w;
            fVar.f57454c[4] = null;
            fVar.g(fVar.b(), false, true);
            return;
        }
        if (z) {
            if (bottomBarEntityD != null && (data2 = bottomBarEntityD.getData()) != null) {
                lightThemeConfigs = data2.getDarkThemeConfigs();
            }
        } else if (bottomBarEntityD != null && (data = bottomBarEntityD.getData()) != null) {
            lightThemeConfigs = data.getLightThemeConfigs();
        }
        o0Var.w.f(lightThemeConfigs, z ? in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK : in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_LIGHT);
    }

    public final boolean i4() {
        return Boolean.valueOf(c4().getBoolean("launched_from_deeplink", false)).booleanValue();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        io.reactivex.processors.a aVar;
        ObservableField observableField = this.o;
        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
        if (iVar != null) {
            in.swiggy.android.utils.toolargetool.d.h(iVar.B, this.c0);
        }
        dagger.b bVar = this.z;
        if (bVar == null) {
            Intrinsics.l("discoverySearchVmMembersInjector");
            throw null;
        }
        bVar.injectMembers(U3());
        in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
        if (iVar2 != null) {
            iVar2.k();
        }
        in.swiggy.android.discovery.viewmodels.i iVar3 = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
        int i2 = 0;
        if (iVar3 != null) {
            iVar3.l(false);
        }
        in.swiggy.android.discovery.viewmodels.i iVar4 = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
        q qVar = this.f43012d;
        if (iVar4 != null) {
            String strF = in.swiggy.android.commons.utils.p.f(qVar.s());
            if (strF == null) {
                strF = "Discovery";
            }
            iVar4.y = strF;
        }
        in.swiggy.android.discovery.viewmodels.n nVarU3 = U3();
        String strF2 = in.swiggy.android.commons.utils.p.f(qVar.s());
        String str = strF2 != null ? strF2 : "Discovery";
        nVarU3.getClass();
        nVarU3.E = str;
        if (!in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
            U3().g4();
        }
        int i3 = 6;
        w wVar = new w(this, i3);
        in.swiggy.koordinates.compass.core.b bVar2 = this.C;
        if (bVar2 == null) {
            Intrinsics.l("mLocationContext");
            throw null;
        }
        this.W = new in.swiggy.android.utils.y(this.p, wVar, this.f43013e, bVar2, new DiscoveryLandingUseCase$init$3(0, this, y.class, "showPopupIfRequiredAndSetFlagsUtil", "showPopupIfRequiredAndSetFlagsUtil()V", 0), qVar.c());
        o0 o0Var = this.f43015g;
        t1 t1VarW4 = o0Var.w4();
        DiscoveryLandingUseCase$init$4 discoveryLandingUseCase$init$4 = new DiscoveryLandingUseCase$init$4(0, this, y.class, "playSurgeUpwardAnimation", "playSurgeUpwardAnimation()V", 0);
        t1VarW4.getClass();
        t1VarW4.K = discoveryLandingUseCase$init$4;
        n4();
        in.swiggy.android.discovery.viewmodels.i iVar5 = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
        int i4 = 4;
        int i5 = 1;
        io.reactivex.android.schedulers.e eVar = this.c1;
        io.reactivex.s sVar = this.e1;
        io.reactivex.disposables.b bVarL = (iVar5 == null || (aVar = iVar5.N) == null) ? null : aVar.p(sVar).i(eVar).l(new v(i5, new t(this, i4)), new com.squareup.wire.a(new in.swiggy.android.discovery.pageviewmodels.z(i3), 23));
        io.reactivex.processors.c cVar = ((in.swiggy.android.discovery.datamanager.c) Z3()).D;
        cVar.getClass();
        io.reactivex.disposables.b[] bVarArr = {bVarL, new io.reactivex.internal.operators.flowable.e0(cVar, i5).k(new v(2, new t(this, 5)))};
        io.reactivex.disposables.a aVar2 = this.C0;
        aVar2.d(bVarArr);
        h4(new in.swiggy.android.discovery.pageskeleton.datamanager.c(((in.swiggy.android.discovery.datamanager.c) Z3()).j()));
        in.swiggy.android.repositories.interfaces.a aVar3 = this.E;
        if (aVar3 == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        aVar2.d(((in.swiggy.android.repositories.saveablecontexts.f) aVar3).O.p(sVar).i(eVar).k(new v(i2, new t(this, 3))));
        if (in.swiggy.android.dish.dishviewmodels.s.J(qVar)) {
            String value = V3().getValue("dineout_events_search_wp");
            if (value == null) {
                value = "true";
            }
            boolean zO = com.facebook.appevents.j.O(value, false);
            this.W1.f(zO);
            this.Y1.f(zO);
            this.X1.f(a4().n(zO ? in.swiggy.android.commonsui.ui.g.dimen_0dp : in.swiggy.android.commonsui.ui.g.dimen_12dp));
        }
        if (in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
            ObservableBoolean observableBoolean = o0Var.b4().f42822h;
            in.swiggy.android.composer.common.m mVar = new in.swiggy.android.composer.common.m(i4, this, observableBoolean);
            this.V = mVar;
            observableBoolean.z(mVar);
        }
    }

    @Override // in.swiggy.android.commonapp_kit.discovery.a
    public final String j() {
        return this.f43012d.s();
    }

    public final void j4(int i2, int i3) {
        in.swiggy.android.feature.home.c cVar;
        Function0 function0;
        this.f43013e.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.i0.f57297a));
        o0 o0Var = this.f43015g;
        boolean z = o0Var.w4().B.b;
        q qVar = this.f43012d;
        if (z) {
            in.swiggy.android.clusterwidget.themedrop.c cVarF4 = f4();
            boolean zO = in.swiggy.android.dish.dishviewmodels.s.O(qVar);
            if (cVarF4.D != null) {
                int iAbs = Math.abs(i2);
                cVarF4.y = iAbs;
                cVarF4.z = i3;
                if ((zO ? -1 : 0) + 1 <= iAbs && iAbs < i3) {
                    cVarF4.A = i2;
                    cVarF4.f().f(cVarF4.A - cVarF4.y);
                }
                cVarF4.q(cVarF4.n());
            }
            t1 t1VarW4 = o0Var.w4();
            if (t1VarW4.x != null && i2 > -50 && (function0 = t1VarW4.K) != null) {
                ((DiscoveryLandingUseCase$init$4) function0).invoke();
            }
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
            in.swiggy.android.instamart_tooltip_kit.u.q();
            return;
        }
        if (in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
            in.swiggy.android.feature.instamart.usecase.b bVar = this.T;
            if (bVar == null) {
                Intrinsics.l("imLaunchUseCase");
                throw null;
            }
            if (!bVar.a()) {
                ObservableBoolean observableBoolean = this.g1;
                boolean z2 = observableBoolean.b;
                observableBoolean.f(((float) Math.abs(i2)) / (((float) i3) * 0.5f) >= 1.0f);
                boolean z3 = observableBoolean.b;
                if (z2 != z3) {
                    in.swiggy.android.discovery.viewmodels.n nVarU3 = U3();
                    if (observableBoolean.b) {
                        nVarU3.e4(false);
                    } else {
                        nVarU3.f4();
                    }
                    in.swiggy.android.clusterwidget.themedrop.c cVarF5 = f4();
                    boolean z4 = !observableBoolean.b;
                    cVarF5.v = z4;
                    this.f43020l.F = z4;
                }
                if (!z2 && z3 && (cVar = this.X) != null && cVar.h()) {
                    in.swiggy.android.discovery.utils.s sVar = (in.swiggy.android.discovery.utils.s) e4().get();
                    if (sVar.f43229h) {
                        sVar.f43230i = true;
                    } else {
                        sVar.a();
                    }
                }
            }
        }
        if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
            return;
        }
        in.swiggy.android.discovery.overlay.a aVar = this.f43016h;
        if (i2 == 0) {
            if (this.U1) {
                return;
            }
            this.U1 = true;
            in.swiggy.android.discovery.utils.k kVar = this.S;
            if (kVar == null) {
                Intrinsics.l("hideOverlayV2Utils");
                throw null;
            }
            kVar.a();
            aVar.a(true);
            return;
        }
        if (Math.abs(i2) < i3 || !this.U1) {
            return;
        }
        this.U1 = false;
        in.swiggy.android.discovery.utils.k kVar2 = this.S;
        if (kVar2 == null) {
            Intrinsics.l("hideOverlayV2Utils");
            throw null;
        }
        kVar2.a();
        aVar.a(false);
    }

    public final void k4(in.swiggy.koordinates.core.e eVar) {
        eVar.getClass();
        if (in.swiggy.android.dish.dishviewmodels.s.R(this.f43012d)) {
            this.f43018j.a();
            this.f43019k.f54063a = null;
        }
        this.Y = eVar;
        in.swiggy.android.repositories.interfaces.a aVar = this.E;
        if (aVar == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        int i2 = 0;
        if (((in.swiggy.android.repositories.saveablecontexts.f) aVar).v()) {
            in.swiggy.android.repositories.interfaces.a aVar2 = this.E;
            if (aVar2 == null) {
                Intrinsics.l("mUser");
                throw null;
            }
            ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).e0();
        } else {
            c4().edit().putBoolean("IM_SHOULD_NOT_MAKE_API_CALL", false).apply();
        }
        ICartOperationsService iCartOperationsService = this.H;
        if (iCartOperationsService == null) {
            Intrinsics.l("cartOperationsService");
            throw null;
        }
        in.swiggy.koordinates.compass.core.b bVar = this.C;
        if (bVar == null) {
            Intrinsics.l("mLocationContext");
            throw null;
        }
        in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).b;
        iCartOperationsService.clearStaleFoodCartDeliveryAddress(qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : null);
        boolean z = this.A1;
        o0 o0Var = this.f43015g;
        if (z || !this.C1) {
            this.T1 = true;
        } else {
            k1 k1VarO4 = o0Var.o4();
            k1VarO4.D = null;
            k1VarO4.O = null;
            k1VarO4.J.clear();
            o0Var.j3.f(true);
            o0.u5(o0Var);
        }
        o0Var.w2 = true;
        q qVar2 = o0Var.f42908d;
        if (in.swiggy.android.dish.dishviewmodels.s.O(qVar2)) {
            o0Var.v5();
            o0Var.b4().d();
            qVar2.o = null;
            o0Var.E3.remove("layout_id");
        }
        if (in.swiggy.android.dish.dishviewmodels.s.L(qVar2)) {
            dagger.a aVar3 = o0Var.e2;
            if (aVar3 == null) {
                Intrinsics.l(DiscoveryScreenLinkProcessor.QUERY_PARAM_OPEN_GIFTING_CART);
                throw null;
            }
            in.swiggy.android.repositories.cart.interfaces.cart.a aVar4 = ((in.swiggy.android.giftingCart.d) aVar3.get()).b().b;
            in.swiggy.android.repositories.cart.impl.c cVar = aVar4 instanceof in.swiggy.android.repositories.cart.impl.c ? (in.swiggy.android.repositories.cart.impl.c) aVar4 : null;
            if (cVar != null) {
                Object obj = o0Var.r4().get();
                obj.getClass();
                in.swiggy.koordinates.compass.core.dataModels.q qVar3 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) obj)).f85010f.getValue()).b;
                String str = qVar3 instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar3).f84868a : null;
                Address addressM = cVar.M();
                if (!Intrinsics.e(addressM != null ? addressM.getId() : null, str)) {
                    cVar.f62754a.o = null;
                }
            }
        }
        o0Var.o4().M = true;
        o0Var.l4.g();
        in.swiggy.android.utils.y yVar = this.W;
        if (yVar != null) {
            in.swiggy.android.utils.w wVar = yVar.f68116a;
            if (!yVar.f68121g) {
                Pair pairC = wVar.c();
                if (wVar.a(pairC, true)) {
                    in.swiggy.android.utils.w.f68108h = true;
                    OperationType operationType = pairC != null ? (OperationType) pairC.f87263a : null;
                    Address address = pairC != null ? (Address) pairC.b : null;
                    in.swiggy.android.utils.x xVar = new in.swiggy.android.utils.x(yVar, i2);
                    if (operationType != null && address != null) {
                        xVar.invoke(operationType, address);
                    }
                } else {
                    in.swiggy.android.utils.w.f68108h = false;
                }
            }
            yVar.f68121g = false;
        }
    }

    public final void l4() {
        if (!this.A1) {
            in.swiggy.android.splashcommon.b bVar = this.D;
            if (bVar == null) {
                Intrinsics.l("splashRevampUseCase");
                throw null;
            }
            if (!bVar.f64514f) {
                this.t.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.m0(new t(this, 0))));
                return;
            }
        }
        this.Z1 = true;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ea  */
    public final void m4(boolean z) {
        boolean z2;
        boolean z3;
        Object next;
        if (in.swiggy.android.dish.dishviewmodels.s.H(this.f43012d)) {
            boolean z4 = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
            if (in.swiggy.android.discovery.pageviewmodels.n.f42267e) {
                this.Z1 = true;
                return;
            }
        }
        in.swiggy.android.splashcommon.b bVar = this.D;
        if (bVar == null) {
            Intrinsics.l("splashRevampUseCase");
            throw null;
        }
        if (bVar.f64514f) {
            this.Z1 = true;
            return;
        }
        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) this.o.e();
        if (iVar == null || !com.facebook.appevents.j.C(Boolean.valueOf(iVar.z0))) {
            return;
        }
        in.swiggy.android.feature.home.c cVar = this.X;
        if ((cVar != null ? cVar.h() : false) && this.s.c()) {
            return;
        }
        if (d4()) {
            in.swiggy.android.feature.address.dormantNudges.a aVar = this.G;
            if (aVar == null) {
                Intrinsics.l("dormantAddressHalfCardManager");
                throw null;
            }
            if (aVar.f47634e || in.swiggy.android.utils.w.f68107g || !this.C1) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        in.swiggy.android.locationhalfcard.handler.c cVar2 = this.Z;
        boolean z5 = cVar2 != null ? cVar2.o : false;
        if (z2 && !z5) {
            this.f43013e.setValue(new in.swiggy.android.commons.utils.l(new g3(this.f43012d.c())));
            return;
        }
        boolean z6 = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
        if (!in.swiggy.android.discovery.pageviewmodels.n.a(this.f43012d.c()) || z) {
            return;
        }
        in.swiggy.android.feature.home.c cVar3 = this.X;
        if (cVar3 != null) {
            cVar3.j();
        }
        if (this.f43017i.e()) {
            return;
        }
        BusinessLine businessLineC = this.f43012d.c();
        if (businessLineC != BusinessLine.Instamart) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryLandingUseCase$showVideoPopUp$1(this, businessLineC, null), 3);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryLandingUseCase$showDynamicWidget$1(this, businessLineC, null), 3);
            return;
        }
        in.swiggy.android.tejas.feature.listing.l lVar = this.f43015g.O2;
        in.swiggy.android.mxn.feature.habitforming.j jVar = this.w;
        if (lVar != null && jVar != null) {
            Iterator it = lVar.i().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((ListingCardEntity) next) instanceof in.swiggy.android.tejas.feature.listing.habitforming.models.a));
            z3 = next != null && jVar.b() && jVar.f58902g;
        }
        if (!z3) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryLandingUseCase$showDynamicWidget$1(this, businessLineC, null), 3);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryLandingUseCase$showVideoPopUp$1(this, businessLineC, null), 3);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryLandingUseCase$showBottomBarPopUp$1(this, null), 3);
        } else {
            in.swiggy.android.mxn.feature.habitforming.j jVar2 = this.w;
            if (jVar2 != null) {
                jVar2.f58900e.setValue(Boolean.TRUE);
            }
            this.Z1 = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    public final void n4() {
        boolean z;
        if (!in.swiggy.android.dish.dishviewmodels.s.J(this.f43012d) || this.d2) {
            in.swiggy.android.discovery.pageviewmodels.f0 f0Var = this.s;
            q qVar = f0Var.f42210e;
            if (!((in.swiggy.android.discovery.datamanager.c) f0Var.f42207a).u() || f0Var.f42213h || qVar == null || qVar.i() == null || !(in.swiggy.android.dish.dishviewmodels.s.H(qVar) || in.swiggy.android.dish.dishviewmodels.s.O(qVar) || ((in.swiggy.android.dish.dishviewmodels.s.J(qVar) && !qVar.E()) || in.swiggy.android.dish.dishviewmodels.s.K(qVar)))) {
                z = false;
            } else if (this.e2) {
                z = false;
            } else {
                z = true;
            }
        } else if (this.e2) {
            z = true;
        } else {
            z = false;
        }
        this.c2.f(z);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ((in.swiggy.android.discovery.datamanager.c) Z3()).J = null;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        in.swiggy.android.composer.common.m mVar = this.V;
        if (mVar != null) {
            this.f43015g.b4().f42822h.y3(mVar);
            this.V = null;
        }
        this.C0.dispose();
        this.W = null;
        this.Z = null;
        this.X = null;
        ((in.swiggy.android.discovery.datamanager.c) Z3()).J = null;
    }
}
