package in.swiggy.android.dodigitalmenu.viewmodel;

import android.content.SharedPreferences;
import android.os.Build;
import android.view.View;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.android.material.appbar.AppBarLayout;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.payu.threedsui.constants.UIConstant;
import com.swiggy.presentation.food.v2.CategoryType;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dodigitalmenu.analytics.CurationAnalyticsSurface;
import in.swiggy.android.dodigitalmenu.curation.TasteProfileOutcome;
import in.swiggy.android.dodigitalmenu.manager.DigitalMenuAction$TablePinAction$PinState;
import in.swiggy.android.dodigitalmenu.model.response.TablePinData$PinStatus;
import in.swiggy.android.dodigitalmenu.view.ParentCategoryView;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.ondevicellm.food.DietaryPreference;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.DigitalMenuVersion;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealAndOfferInfoEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ApplicableFacetsEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorData;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryItem;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryParentTypeMapperData;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryParentTypeMapperEntity;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.NameInfo;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.ParentType;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.TitleFontItem;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.OverlayType;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.facets.a, in.swiggy.android.listingkit.handlers.c, in.swiggy.android.repositories.cart.interfaces.d {

    @NotNull
    public static final x Companion = new x();
    public in.swiggy.android.apputils.f A;
    public String A0;
    public String A1;
    public final MutableLiveData A2;
    public in.swiggy.android.repositories.interfaces.b B;
    public final MutableLiveData B2;
    public in.swiggy.android.analytics.newrelic.b C;
    public String C0;
    public CategoryParentTypeMapperEntity C1;
    public final MutableLiveData C2;
    public in.swiggy.android.dodigitalmenu.curation.f D;
    public final MutableLiveData D2;
    public in.swiggy.android.dodigitalmenu.curation.r E;
    public final MutableLiveData E2;
    public in.swiggy.android.dodigitalmenu.mapper.c F;
    public final MutableLiveData F2;
    public in.swiggy.android.dodigitalmenu.delegates.a G;
    public final MutableLiveData G2;
    public final ObservableInt H;
    public final MutableLiveData H2;
    public final ObservableArrayList I;
    public final MutableLiveData I2;
    public final ObservableArrayList J;
    public final MutableLiveData J2;
    public final ObservableArrayList K;
    public final MutableLiveData K2;
    public final ObservableBoolean L;
    public final MutableLiveData L2;
    public final ObservableBoolean M;
    public final MutableLiveData M2;
    public u1 N;
    public final MutableLiveData N2;
    public String O;
    public final MutableLiveData O2;
    public final LinkedHashMap P;
    public final MutableLiveData P2;
    public boolean Q;
    public final MutableLiveData Q2;
    public int R;
    public final MutableLiveData R2;
    public List S;
    public final MutableLiveData S2;
    public final DoDigitalMenuViewModel$curationCache$1 T;
    public in.swiggy.android.dodigitalmenu.model.g T1;
    public final MutableLiveData T2;
    public boolean U;
    public Map U1;
    public final MutableLiveData U2;
    public boolean V;
    public Map V1;
    public final MutableLiveData V2;
    public boolean W;
    public final LinkedHashMap W1;
    public final MutableLiveData W2;
    public boolean X;
    public boolean X1;
    public final MutableLiveData X2;
    public boolean Y;
    public float Y1;
    public final MutableLiveData Y2;
    public final io.reactivex.disposables.a Z;
    public float Z1;
    public final MutableLiveData Z2;
    public m0 a2;
    public final MutableLiveData a3;
    public boolean b2;
    public u1 b3;
    public List c0;
    public boolean c1;
    public boolean c2;
    public final MutableLiveData c3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.usecase.h f46394d;
    public u1 d2;
    public final MutableLiveData d3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.usecase.j f46395e;
    public final LinkedHashMap e1;
    public in.swiggy.android.tejas.feature.listing.l e2;
    public dagger.a e3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.usecase.l f46396f;
    public boolean f2;
    public dagger.a f3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.usecase.l f46397g;
    public final LinkedHashMap g1;
    public u1 g2;
    public h1 g3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f46398h;
    public final Lazy h2;
    public l h3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f46399i;
    public final in.swiggy.android.mxn.grid.helpers.f i2;
    public String i3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.a f46400j;
    public final in.swiggy.android.mxn.grid.helpers.f j2;
    public final Lazy j3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.mapper.e f46401k;
    public final Lazy k2;
    public final s k3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final BusinessLine f46402l;
    public final Lazy l2;
    public final w l3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.repository.a f46403m;
    public final ObservableBoolean m2;
    public final in.swiggy.android.dodigitalmenu.usecase.f n;
    public String n2;
    public final dagger.a o;
    public String o2;
    public final dagger.a p;
    public List p0;
    public Map p1;
    public String p2;
    public final dagger.a q;
    public final ObservableBoolean q2;
    public in.swiggy.android.repositories.interfaces.a r;
    public final ObservableField r2;
    public in.swiggy.android.listingkit.interfaces.k s;
    public final ObservableField s2;
    public in.swiggy.android.mndutils.interfaces.p t;
    public final ObservableBoolean t2;
    public m u;
    public final ObservableFloat u2;
    public in.swiggy.android.docart.cart.d v;
    public final ObservableBoolean v2;
    public in.swiggy.android.commons.utils.contextservice.c w;
    public int w2;
    public in.swiggy.android.doutils.viewmodels.a x;
    public Map x1;
    public final int x2;
    public in.swiggy.android.analytics.interfaces.a y;
    public final LinkedHashMap y1;
    public final int y2;
    public IFeatureFlags z;
    public final MutableLiveData z2;

    /* JADX WARN: Type inference failed for: r1v18, types: [in.swiggy.android.dodigitalmenu.viewmodel.w] */
    public e0(in.swiggy.android.dodigitalmenu.usecase.h hVar, in.swiggy.android.dodigitalmenu.usecase.j jVar, in.swiggy.android.dodigitalmenu.usecase.l lVar, in.swiggy.android.dodigitalmenu.usecase.l lVar2, in.swiggy.android.mvvm.services.k kVar, String str, dagger.a aVar, in.swiggy.android.dodigitalmenu.mapper.e eVar, BusinessLine businessLine, in.swiggy.android.dodigitalmenu.repository.a aVar2, in.swiggy.android.dodigitalmenu.usecase.f fVar, dagger.a aVar3, dagger.a aVar4, dagger.a aVar5) {
        hVar.getClass();
        jVar.getClass();
        kVar.getClass();
        str.getClass();
        aVar.getClass();
        businessLine.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        this.f46394d = hVar;
        this.f46395e = jVar;
        this.f46396f = lVar;
        this.f46397g = lVar2;
        this.f46398h = kVar;
        this.f46399i = str;
        this.f46400j = aVar;
        this.f46401k = eVar;
        this.f46402l = businessLine;
        this.f46403m = aVar2;
        this.n = fVar;
        this.o = aVar3;
        this.p = aVar4;
        this.q = aVar5;
        this.H = new ObservableInt(-1);
        this.I = new ObservableArrayList();
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.J = observableArrayList;
        ObservableArrayList observableArrayList2 = new ObservableArrayList();
        this.K = observableArrayList2;
        this.L = new ObservableBoolean(false);
        this.M = new ObservableBoolean(false);
        this.P = new LinkedHashMap();
        EmptyList emptyList = EmptyList.f87280a;
        this.S = emptyList;
        this.T = new DoDigitalMenuViewModel$curationCache$1(8, 0.75f, true);
        this.Z = new io.reactivex.disposables.a();
        this.c0 = emptyList;
        this.p0 = emptyList;
        this.e1 = new LinkedHashMap();
        this.g1 = new LinkedHashMap();
        this.p1 = kotlin.collections.p0.c();
        this.x1 = kotlin.collections.p0.c();
        this.y1 = new LinkedHashMap();
        this.U1 = kotlin.collections.p0.c();
        this.V1 = kotlin.collections.p0.c();
        this.W1 = new LinkedHashMap();
        this.h2 = LazyKt.lazy(new u(this, 5));
        this.i2 = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList, str, null, null, 28);
        this.j2 = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList2, str, null, null, 28);
        this.k2 = LazyKt.lazy(new u(this, 6));
        this.l2 = LazyKt.lazy(new u(this, 7));
        this.m2 = new ObservableBoolean(false);
        this.n2 = "";
        this.o2 = "";
        this.p2 = "";
        this.q2 = new ObservableBoolean(false);
        this.r2 = new ObservableField();
        this.s2 = new ObservableField();
        this.t2 = new ObservableBoolean(false);
        this.u2 = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.v2 = new ObservableBoolean(false);
        this.x2 = 35;
        this.y2 = 3;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.z2 = mutableLiveData;
        this.A2 = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.B2 = mutableLiveData2;
        this.C2 = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this.D2 = mutableLiveData3;
        this.E2 = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this.F2 = mutableLiveData4;
        this.G2 = mutableLiveData4;
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        this.H2 = mutableLiveData5;
        this.I2 = mutableLiveData5;
        MutableLiveData mutableLiveData6 = new MutableLiveData();
        this.J2 = mutableLiveData6;
        MutableLiveData mutableLiveData7 = new MutableLiveData();
        this.K2 = mutableLiveData7;
        this.L2 = mutableLiveData7;
        MutableLiveData mutableLiveData8 = new MutableLiveData();
        this.M2 = mutableLiveData8;
        this.N2 = mutableLiveData8;
        MutableLiveData mutableLiveData9 = new MutableLiveData();
        this.O2 = mutableLiveData9;
        this.P2 = mutableLiveData9;
        MutableLiveData mutableLiveData10 = new MutableLiveData(in.swiggy.android.dodigitalmenu.model.h.f45978a);
        this.Q2 = mutableLiveData10;
        this.R2 = mutableLiveData10;
        Boolean bool = Boolean.FALSE;
        this.S2 = new MutableLiveData(bool);
        MutableLiveData mutableLiveData11 = new MutableLiveData(bool);
        this.T2 = mutableLiveData11;
        this.U2 = mutableLiveData11;
        this.V2 = new MutableLiveData(bool);
        MutableLiveData mutableLiveData12 = new MutableLiveData();
        this.W2 = mutableLiveData12;
        this.X2 = mutableLiveData12;
        MutableLiveData mutableLiveData13 = new MutableLiveData();
        this.Y2 = mutableLiveData13;
        this.Z2 = mutableLiveData13;
        this.a3 = new MutableLiveData();
        MutableLiveData mutableLiveData14 = new MutableLiveData();
        this.c3 = mutableLiveData14;
        this.d3 = mutableLiveData14;
        this.i3 = "THEME_DEFAULT";
        this.j3 = LazyKt.lazy(new u(this, 8));
        this.k3 = new s(this, 4);
        v0 v0Var = new v0();
        v0Var.f46507g = new s(this, 3);
        mutableLiveData6.postValue(v0Var);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new DoDigitalMenuViewModel$observePinDataSignals$$inlined$ioScope$1(this, null), 2);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DoDigitalMenuViewModel$observeMenuRefreshSignals$1(this, null), 3);
        this.l3 = new com.google.android.material.appbar.f() { // from class: in.swiggy.android.dodigitalmenu.viewmodel.w
            @Override // com.google.android.material.appbar.f
            public final void a(AppBarLayout appBarLayout, int i2) {
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                float fC = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (totalScrollRange > 0) {
                    fC = kotlin.ranges.r.c(Math.abs(i2) / totalScrollRange, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                }
                e0 e0Var = this.f46508a;
                e0Var.u2.f(fC);
                boolean z = false;
                boolean z2 = Math.abs(i2) >= totalScrollRange;
                ObservableBoolean observableBoolean = e0Var.t2;
                if (z2 && totalScrollRange > 0) {
                    z = true;
                }
                observableBoolean.f(z);
            }
        };
    }

    public static void N4(Object obj) {
        in.swiggy.android.dodigitalmenu.manager.observer.a aVar = obj instanceof in.swiggy.android.dodigitalmenu.manager.observer.a ? (in.swiggy.android.dodigitalmenu.manager.observer.a) obj : null;
        if (aVar != null) {
            in.swiggy.android.dodigitalmenu.manager.j.b.remove(aVar);
        }
    }

    public static final void R3(e0 e0Var, String str) {
        LinkedHashMap linkedHashMap = e0Var.P;
        Integer num = (Integer) linkedHashMap.get(str);
        int iIntValue = (num != null ? num.intValue() : 0) + 1;
        linkedHashMap.put(str, Integer.valueOf(iIntValue));
        if (iIntValue >= 3 || !Intrinsics.e(e0Var.O, str)) {
            return;
        }
        e0Var.O = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007e, code lost:
    
        if (kotlinx.coroutines.n.D(r8, r2, r0) == r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object S3(e0 e0Var, in.swiggy.android.tejas.feature.listing.l lVar, ContinuationImpl continuationImpl) {
        DoDigitalMenuViewModel$applyRefreshedMenu$1 doDigitalMenuViewModel$applyRefreshedMenu$1;
        CategoryParentTypeMapperData data;
        List<ParentType> parentTypes;
        ParentType parentType;
        if (continuationImpl instanceof DoDigitalMenuViewModel$applyRefreshedMenu$1) {
            doDigitalMenuViewModel$applyRefreshedMenu$1 = (DoDigitalMenuViewModel$applyRefreshedMenu$1) continuationImpl;
            int i2 = doDigitalMenuViewModel$applyRefreshedMenu$1.f46319c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                doDigitalMenuViewModel$applyRefreshedMenu$1.f46319c = i2 - Integer.MIN_VALUE;
            } else {
                doDigitalMenuViewModel$applyRefreshedMenu$1 = new DoDigitalMenuViewModel$applyRefreshedMenu$1(e0Var, continuationImpl);
            }
        } else {
            doDigitalMenuViewModel$applyRefreshedMenu$1 = new DoDigitalMenuViewModel$applyRefreshedMenu$1(e0Var, continuationImpl);
        }
        Object obj = doDigitalMenuViewModel$applyRefreshedMenu$1.f46318a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = doDigitalMenuViewModel$applyRefreshedMenu$1.f46319c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            e0Var.Q4();
            e0Var.M4(lVar);
            doDigitalMenuViewModel$applyRefreshedMenu$1.f46319c = 1;
            if (e0Var.V4(doDigitalMenuViewModel$applyRefreshedMenu$1) != obj2) {
            }
            return obj2;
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
        e0Var.n.b((b0) e0Var.h2.getF87262a(), e0Var.n2, e0Var.o2, ViewModelKt.getViewModelScope(e0Var));
        e0Var.b5((in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) e0Var.K2.getValue());
        return Unit.f87273a;
        CategoryParentTypeMapperEntity categoryParentTypeMapperEntity = e0Var.C1;
        String id = (categoryParentTypeMapperEntity == null || (data = categoryParentTypeMapperEntity.getData()) == null || (parentTypes = data.getParentTypes()) == null || (parentType = (ParentType) CollectionsKt.firstOrNull(parentTypes)) == null) ? null : parentType.getId();
        if (id != null) {
            e0Var.T4(id, false);
            kotlinx.coroutines.z zVarW2 = in.swiggy.android.commons.utils.f.b().w2();
            DoDigitalMenuViewModel$applyRefreshedMenu$2$1 doDigitalMenuViewModel$applyRefreshedMenu$2$1 = new DoDigitalMenuViewModel$applyRefreshedMenu$2$1(e0Var, id, null);
            doDigitalMenuViewModel$applyRefreshedMenu$1.f46319c = 2;
        }
        e0Var.n.b((b0) e0Var.h2.getF87262a(), e0Var.n2, e0Var.o2, ViewModelKt.getViewModelScope(e0Var));
        e0Var.b5((in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) e0Var.K2.getValue());
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Serializable T3(e0 e0Var, ContinuationImpl continuationImpl) {
        DoDigitalMenuViewModel$awaitCurationReady$1 doDigitalMenuViewModel$awaitCurationReady$1;
        Serializable failure;
        if (continuationImpl instanceof DoDigitalMenuViewModel$awaitCurationReady$1) {
            doDigitalMenuViewModel$awaitCurationReady$1 = (DoDigitalMenuViewModel$awaitCurationReady$1) continuationImpl;
            int i2 = doDigitalMenuViewModel$awaitCurationReady$1.f46322c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                doDigitalMenuViewModel$awaitCurationReady$1.f46322c = i2 - Integer.MIN_VALUE;
            } else {
                doDigitalMenuViewModel$awaitCurationReady$1 = new DoDigitalMenuViewModel$awaitCurationReady$1(e0Var, continuationImpl);
            }
        } else {
            doDigitalMenuViewModel$awaitCurationReady$1 = new DoDigitalMenuViewModel$awaitCurationReady$1(e0Var, continuationImpl);
        }
        Object objS = doDigitalMenuViewModel$awaitCurationReady$1.f46321a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = doDigitalMenuViewModel$awaitCurationReady$1.f46322c;
        try {
            if (i3 == 0) {
                kotlin.l.b(objS);
                in.swiggy.android.ondevicellm.core.a aVar = in.swiggy.android.ondevicellm.core.a.f61098a;
                if (in.swiggy.android.ondevicellm.core.a.f61100d.get()) {
                    return Boolean.TRUE;
                }
                if (Build.VERSION.SDK_INT < 26) {
                    return Boolean.FALSE;
                }
                kotlin.k kVar = Result.b;
                kotlinx.coroutines.i0 i0VarB = aVar.b();
                doDigitalMenuViewModel$awaitCurationReady$1.f46322c = 1;
                objS = i0VarB.s(doDigitalMenuViewModel$awaitCurationReady$1);
                if (objS == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objS);
            }
            failure = (Boolean) objS;
            failure.getClass();
            kotlin.k kVar2 = Result.b;
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        Boolean bool = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = bool;
        }
        return failure;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Enum U3(e0 e0Var, ContinuationImpl continuationImpl) {
        DoDigitalMenuViewModel$awaitProfileOutcome$1 doDigitalMenuViewModel$awaitProfileOutcome$1;
        if (continuationImpl instanceof DoDigitalMenuViewModel$awaitProfileOutcome$1) {
            doDigitalMenuViewModel$awaitProfileOutcome$1 = (DoDigitalMenuViewModel$awaitProfileOutcome$1) continuationImpl;
            int i2 = doDigitalMenuViewModel$awaitProfileOutcome$1.f46324c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                doDigitalMenuViewModel$awaitProfileOutcome$1.f46324c = i2 - Integer.MIN_VALUE;
            } else {
                doDigitalMenuViewModel$awaitProfileOutcome$1 = new DoDigitalMenuViewModel$awaitProfileOutcome$1(e0Var, continuationImpl);
            }
        } else {
            doDigitalMenuViewModel$awaitProfileOutcome$1 = new DoDigitalMenuViewModel$awaitProfileOutcome$1(e0Var, continuationImpl);
        }
        Object objH = doDigitalMenuViewModel$awaitProfileOutcome$1.f46323a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = doDigitalMenuViewModel$awaitProfileOutcome$1.f46324c;
        if (i3 == 0) {
            kotlin.l.b(objH);
            DoDigitalMenuViewModel$awaitProfileOutcome$2 doDigitalMenuViewModel$awaitProfileOutcome$2 = new DoDigitalMenuViewModel$awaitProfileOutcome$2(e0Var, null);
            doDigitalMenuViewModel$awaitProfileOutcome$1.f46324c = 1;
            objH = kotlinx.coroutines.f0.h(30000L, doDigitalMenuViewModel$awaitProfileOutcome$2, doDigitalMenuViewModel$awaitProfileOutcome$1);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objH);
        }
        TasteProfileOutcome tasteProfileOutcome = (TasteProfileOutcome) objH;
        return tasteProfileOutcome == null ? TasteProfileOutcome.PENDING : tasteProfileOutcome;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object V3(e0 e0Var, ContinuationImpl continuationImpl) {
        DoDigitalMenuViewModel$isV2MenuVersion$1 doDigitalMenuViewModel$isV2MenuVersion$1;
        if (continuationImpl instanceof DoDigitalMenuViewModel$isV2MenuVersion$1) {
            doDigitalMenuViewModel$isV2MenuVersion$1 = (DoDigitalMenuViewModel$isV2MenuVersion$1) continuationImpl;
            int i2 = doDigitalMenuViewModel$isV2MenuVersion$1.f46337c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                doDigitalMenuViewModel$isV2MenuVersion$1.f46337c = i2 - Integer.MIN_VALUE;
            } else {
                doDigitalMenuViewModel$isV2MenuVersion$1 = new DoDigitalMenuViewModel$isV2MenuVersion$1(e0Var, continuationImpl);
            }
        } else {
            doDigitalMenuViewModel$isV2MenuVersion$1 = new DoDigitalMenuViewModel$isV2MenuVersion$1(e0Var, continuationImpl);
        }
        Object objA = doDigitalMenuViewModel$isV2MenuVersion$1.f46336a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = doDigitalMenuViewModel$isV2MenuVersion$1.f46337c;
        if (i3 == 0) {
            kotlin.l.b(objA);
            in.swiggy.android.swiggylynx.plugin.dinersCart.i iVar = (in.swiggy.android.swiggylynx.plugin.dinersCart.i) e0Var.o.get();
            doDigitalMenuViewModel$isV2MenuVersion$1.f46337c = 1;
            objA = iVar.a();
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objA);
        }
        RestaurantMenuConfig restaurantMenuConfig = (RestaurantMenuConfig) objA;
        return Boolean.valueOf((restaurantMenuConfig != null ? restaurantMenuConfig.f65271a : null) == DigitalMenuVersion.DIGITAL_MENU_VERSION_V2);
    }

    public static final void W3(e0 e0Var) {
        in.swiggy.android.dodigitalmenu.curation.i iVar = in.swiggy.android.dodigitalmenu.curation.j.Companion;
        IFeatureFlags iFeatureFlags = e0Var.z;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        iVar.getClass();
        if (in.swiggy.android.dodigitalmenu.curation.i.a(iFeatureFlags) && e0Var.s4().d() != null) {
            in.swiggy.android.ondevicellm.core.a.f61098a.b();
            e0Var.s4().e(ViewModelKt.getViewModelScope(e0Var));
        }
    }

    public static void W4(Map map, Function1 function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.o0.a(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), Integer.valueOf(((Number) function1.invoke(Integer.valueOf(((Number) entry.getValue()).intValue()))).intValue()));
        }
        map.clear();
        map.putAll(linkedHashMap);
    }

    @Override // in.swiggy.android.facets.a
    public final void A(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, View view, HashMap map, String str) {
        view.getClass();
        map.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A4() {
        String str;
        String str2;
        if (!((in.swiggy.android.repositories.saveablecontexts.f) u4()).T()) {
            K4();
            return false;
        }
        if (this.W) {
            return true;
        }
        if (!this.Y) {
            j4();
            return false;
        }
        in.swiggy.android.dodigitalmenu.model.response.d dVar = (in.swiggy.android.dodigitalmenu.model.response.d) this.d3.getValue();
        this.W = false;
        String str3 = "";
        if (dVar == null || (str = dVar.b) == null) {
            str = "";
        }
        if (dVar != null && (str2 = dVar.f46023d) != null) {
            str3 = str2;
        }
        DigitalMenuAction$TablePinAction$PinState digitalMenuAction$TablePinAction$PinState = DigitalMenuAction$TablePinAction$PinState.ENTER_PIN;
        in.swiggy.android.dodigitalmenu.manager.i iVar = in.swiggy.android.dodigitalmenu.manager.j.f45941a;
        in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.h(str, str3, digitalMenuAction$TablePinAction$PinState));
        return false;
    }

    @Override // in.swiggy.android.facets.a
    public final void B2(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, HashMap map, String str, Map map2) throws JSONException {
        eVar.getClass();
        map.getClass();
        String strK = eVar.k();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("facetName", strK);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        p4().d(p4().q("DO-QR-Menu-Page", "click-image-card-item", string, "0", c4()));
        this.Y2.setValue(new in.swiggy.android.commons.utils.l(new z(eVar, new HashMap(map), str, new AnalyticsData("DO-QR-Menu-Page", null, c4(), null, null, null, null, null, AnalyticsEvent.EVENT_TYPE_LIMIT, null))));
    }

    public final void B4(String str, String str2) {
        in.swiggy.android.dodigitalmenu.curation.i iVar = in.swiggy.android.dodigitalmenu.curation.j.Companion;
        IFeatureFlags iFeatureFlags = this.z;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        iVar.getClass();
        if (in.swiggy.android.dodigitalmenu.curation.i.a(iFeatureFlags) && Build.VERSION.SDK_INT >= 26) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DoDigitalMenuViewModel$loadCombinedData$1(this, null), 3);
        }
        u1 u1Var = this.g2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.g2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DoDigitalMenuViewModel$loadCombinedData$2(this, str, str2, null), 3);
    }

    public final void C4(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.n2 = str;
        this.o2 = str2;
        P4();
        in.swiggy.android.docart.cart.c cVar = m4().f46449f;
        if (cVar != null) {
            cVar.invoke();
        }
        k4(str, str2);
        this.Z.b(((in.swiggy.android.repositories.saveablecontexts.f) u4()).O.p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new o(2, new s(this, 0)), new o(3, new in.swiggy.android.dls.compose.addbutton.u(24))));
        B4(str, str2);
    }

    public final void D4() {
        ObservableBoolean observableBoolean = this.L;
        observableBoolean.f(true);
        observableBoolean.b();
    }

    public final void E4(String str, float f2, float f3) {
        str.getClass();
        if (this.f2) {
            return;
        }
        in.swiggy.android.apputils.f fVar = this.A;
        if (fVar == null) {
            Intrinsics.l("flowUtil");
            throw null;
        }
        fVar.b.f(true);
        if (((in.swiggy.android.repositories.saveablecontexts.f) u4()).T()) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DoDigitalMenuViewModel$fetchTablePinFirstTimeUserAndShowMenu$1(this, null), 3);
        } else {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DoDigitalMenuViewModel$onCategoryTransitionTriggered$1(this, null), 3);
        }
        this.Q2.postValue(new in.swiggy.android.dodigitalmenu.model.i(f2, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.C0 = str;
        i5(str);
        j5(str);
        h5(str);
    }

    public final void F4(String str) {
        List list;
        WeakReference weakReference;
        if (this.f2) {
            return;
        }
        m0 m0Var = this.a2;
        ParentCategoryView parentCategoryView = null;
        if (m0Var != null && (weakReference = m0Var.f46461l) != null) {
            parentCategoryView = (ParentCategoryView) weakReference.get();
        }
        if (parentCategoryView == null) {
            E4(str, this.Y1, this.Z1);
            return;
        }
        if (parentCategoryView.f46270c) {
            return;
        }
        in.swiggy.android.dinersone.dineoutHalfCard.e eVar = parentCategoryView.f46271d;
        if (eVar == null || (list = eVar.f41544e) == null) {
            list = EmptyList.f87280a;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (Intrinsics.e(((in.swiggy.android.dodigitalmenu.model.m) it.next()).f45983a, str)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 != -1) {
            parentCategoryView.l(i2, str, new in.swiggy.android.dochatbot.viewmodels.f(13));
        }
    }

    public final void G4() {
        in.swiggy.android.dish.crosssell.d dVar;
        String strV3;
        b0 b0Var = (b0) this.h2.getF87262a();
        in.swiggy.android.dodigitalmenu.usecase.f fVar = this.n;
        fVar.getClass();
        b0Var.getClass();
        if (fVar.f46253j >= 0 && (dVar = fVar.f46252i) != null && (strV3 = dVar.V3()) != null) {
            MenuItem menuItem = new MenuItem();
            menuItem.mId = strV3;
            in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart = fVar.f46250g.getDineoutCart();
            if ((dineoutCart != null ? ((in.swiggy.android.docart.cart.a) dineoutCart).e(menuItem) : 0) == 0) {
                fVar.f(b0Var);
            }
        }
        in.swiggy.android.docart.cart.d dVar2 = this.v;
        if (dVar2 == null) {
            Intrinsics.l("dineoutCartService");
            throw null;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart2 = dVar2.getDineoutCart();
        d5(dineoutCart2 != null ? ((in.swiggy.android.docart.cart.a) dineoutCart2).b : 0);
    }

    public final void H4() {
        if (this.c2) {
            this.c2 = false;
            u1 u1Var = this.d2;
            if (u1Var == null) {
                return;
            }
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DoDigitalMenuViewModel$onScreenResumed$1(this, u1Var, null), 3);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void I4(MenuItem menuItem) {
        in.swiggy.android.dish.crosssell.d dVar;
        in.swiggy.android.dish.crosssell.d dVar2;
        Object next;
        ListingMenuItem listingMenuItemB3;
        String title;
        in.swiggy.android.menucommons.helpers.a aVar;
        ListingMenuItem listingMenuItemB4;
        MenuItem menuItem2;
        Set<String> setI0;
        Set<String> setI1;
        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar2;
        in.swiggy.android.tejas.feature.menu.crossSell.model.c cVarB;
        Integer numD;
        String str;
        ArrayList arrayList;
        b0 b0Var = (b0) this.h2.getF87262a();
        in.swiggy.android.dodigitalmenu.usecase.f fVar = this.n;
        fVar.getClass();
        b0Var.getClass();
        e0 e0Var = b0Var.f46378a;
        ObservableArrayList observableArrayList = e0Var.J;
        in.swiggy.android.dodigitalmenu.crosssell.b bVar = fVar.f46246c;
        String str2 = menuItem.mId;
        if (str2 == null || (dVar = fVar.f46252i) == null) {
            return;
        }
        if (!dVar.T3(str2, in.swiggy.android.dodigitalmenu.usecase.f.e(e0Var.V1), null)) {
            if (fVar.f46253j >= 0) {
                fVar.f(b0Var);
                return;
            }
            return;
        }
        Pair pairC = in.swiggy.android.dodigitalmenu.usecase.f.c(b0Var, str2);
        int iIntValue = ((Number) pairC.f87263a).intValue();
        if (iIntValue < 0) {
            return;
        }
        if (fVar.f46253j == iIntValue + 1 && Intrinsics.e(dVar.V3(), str2)) {
            return;
        }
        if (fVar.f46253j >= 0) {
            in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar3 = dVar.f43356d;
            MenuItem menuItem3 = dVar.f43360h;
            if (menuItem3 != null && (str = menuItem3.mId) != null && !str.equals(str2) && (arrayList = (ArrayList) aVar3.b().b().b().get(str)) != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ListingMenuItem listingMenuItem = (ListingMenuItem) aVar3.b().b().c().get((String) it.next());
                    if (listingMenuItem != null && Intrinsics.e(listingMenuItem.getMenuItem().mId, str2)) {
                        return;
                    }
                }
            }
        }
        in.swiggy.android.dish.crosssell.d dVar3 = fVar.f46252i;
        int iIntValue2 = (dVar3 == null || (aVar2 = dVar3.f43356d) == null || (cVarB = aVar2.b()) == null || (numD = cVarB.d()) == null) ? 0 : numD.intValue();
        bVar.getClass();
        SharedPreferences sharedPreferences = bVar.f45838a;
        if (iIntValue2 > 0) {
            Set<String> set = EmptySet.f87282a;
            Set<String> stringSet = sharedPreferences.getStringSet("dm_cross_sell_menu_ids", set);
            if (stringSet != null && (setI1 = CollectionsKt.I0(stringSet)) != null) {
                set = setI1;
            }
            if (!set.contains(str2) && sharedPreferences.getInt("dm_cross_sell_exhausted_count", 0) > iIntValue2) {
                if (fVar.f46253j >= 0) {
                    fVar.f(b0Var);
                    return;
                }
                return;
            }
        }
        Pair pairC2 = in.swiggy.android.dodigitalmenu.usecase.f.c(b0Var, str2);
        int iIntValue3 = ((Number) pairC2.f87263a).intValue();
        Integer num = (Integer) pairC2.b;
        if (iIntValue3 >= 0 && (dVar2 = fVar.f46252i) != null) {
            if (fVar.f46253j >= 0) {
                fVar.f(b0Var);
            }
            in.swiggy.android.mvvm.base.a aVar4 = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(iIntValue3, observableArrayList);
            if (aVar4 == null) {
                return;
            }
            if (aVar4 instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                in.swiggy.android.dish.dishviewmodels.c0 c0Var = (in.swiggy.android.dish.dishviewmodels.c0) aVar4;
                listingMenuItemB3 = c0Var.L.getData();
                title = c0Var.T3();
                c0Var.C1.f(false);
                c0Var.T1.f(false);
            } else {
                if (!(aVar4 instanceof in.swiggy.android.mxn.grid.nativemxn.u)) {
                    return;
                }
                in.swiggy.android.mxn.grid.nativemxn.u uVar = (in.swiggy.android.mxn.grid.nativemxn.u) aVar4;
                Iterator it2 = uVar.I.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it2.next();
                        in.swiggy.android.mvvm.base.a aVar5 = (in.swiggy.android.mvvm.base.a) next;
                        aVar = aVar5 instanceof in.swiggy.android.menucommons.helpers.a ? (in.swiggy.android.menucommons.helpers.a) aVar5 : null;
                    }
                } while (!Intrinsics.e((aVar == null || (listingMenuItemB4 = aVar.b3()) == null || (menuItem2 = listingMenuItemB4.getMenuItem()) == null) ? null : menuItem2.mId, str2));
                in.swiggy.android.menucommons.helpers.a aVar6 = next instanceof in.swiggy.android.menucommons.helpers.a ? (in.swiggy.android.menucommons.helpers.a) next : null;
                if (aVar6 == null) {
                    return;
                }
                listingMenuItemB3 = aVar6.b3();
                GridHeaderData header = uVar.f59351a.getData().getHeader();
                title = header != null ? header.getTitle() : null;
                uVar.V.f(false);
            }
            dVar2.f43360h = listingMenuItemB3.getMenuItem();
            Restaurant restaurant = listingMenuItemB3.getRestaurant();
            restaurant.getClass();
            dVar2.f43365m = restaurant;
            dVar2.n = title;
            dVar2.f43362j = true;
            dVar2.f43363k = in.swiggy.android.dodigitalmenu.usecase.f.e(e0Var.V1);
            dVar2.f43364l = null;
            String str3 = e0Var.i3;
            str3.getClass();
            dVar2.p = str3;
            dVar2.f43361i = iIntValue3;
            dVar2.j4(num == null || num.intValue() <= 0);
            dVar2.b4(fVar.d(e0Var.r4()));
            HashMap mapR4 = e0Var.r4();
            in.swiggy.android.analytics.interfaces.a aVar7 = fVar.f46251h;
            in.swiggy.android.analytics.gtm.c cVarI = fVar.f46251h.i("DO-QR-Menu-Page", "add-item", "click-qr-menu-item", String.valueOf(fVar.f46253j), fVar.d(mapR4), kotlin.collections.p0.c());
            cVarI.getClass();
            aVar7.a(cVarI);
            int i2 = iIntValue3 + 1;
            observableArrayList.add(i2, dVar2);
            fVar.f46253j = i2;
            e0Var.D4();
            Set<String> set2 = EmptySet.f87282a;
            Set<String> stringSet2 = sharedPreferences.getStringSet("dm_cross_sell_menu_ids", set2);
            if (stringSet2 != null && (setI0 = CollectionsKt.I0(stringSet2)) != null) {
                set2 = setI0;
            }
            LinkedHashSet linkedHashSetH0 = CollectionsKt.H0(set2);
            if (linkedHashSetH0.contains(str2)) {
                return;
            }
            linkedHashSetH0.add(str2);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putStringSet("dm_cross_sell_menu_ids", linkedHashSetH0);
            editorEdit.putInt("dm_cross_sell_exhausted_count", sharedPreferences.getInt("dm_cross_sell_exhausted_count", 0) + 1);
            editorEdit.apply();
        }
    }

    public final void J4() {
        Object next;
        in.swiggy.android.dodigitalmenu.model.c cVar;
        in.swiggy.android.dodigitalmenu.model.f fVar;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        ScrollAnchorData scrollAnchorDataB;
        Iterator it = this.g1.entrySet().iterator();
        String strD = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iIntValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                do {
                    Object next2 = it.next();
                    int iIntValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                    if (iIntValue > iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            in.swiggy.android.dodigitalmenu.manager.i iVar = in.swiggy.android.dodigitalmenu.manager.j.f45941a;
            in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.e((String) entry.getKey()));
            return;
        }
        String str = this.A0;
        if (str == null) {
            return;
        }
        in.swiggy.android.dodigitalmenu.model.g gVar = this.T1;
        if (gVar != null && (cVar = (in.swiggy.android.dodigitalmenu.model.c) gVar.f45977a.get(str)) != null && (fVar = (in.swiggy.android.dodigitalmenu.model.f) CollectionsKt.firstOrNull(cVar.b)) != null) {
            if (fVar instanceof in.swiggy.android.dodigitalmenu.model.d) {
                in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVarE = ((in.swiggy.android.dodigitalmenu.model.d) fVar).f45975a.c().e();
                if (aVarE != null && (scrollAnchorDataB = aVarE.b()) != null) {
                    strD = scrollAnchorDataB.getScrollAnchorId();
                }
            } else {
                if (!(fVar instanceof in.swiggy.android.dodigitalmenu.model.e)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                in.swiggy.android.tejas.feature.menu.header.model.d dVarG = ((in.swiggy.android.dodigitalmenu.model.e) fVar).f45976a.b().g();
                if (dVarG != null && (cVarA = dVarG.a()) != null) {
                    strD = cVarA.d();
                }
            }
        }
        if (strD != null) {
            in.swiggy.android.dodigitalmenu.manager.i iVar2 = in.swiggy.android.dodigitalmenu.manager.j.f45941a;
            in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.e(strD));
        }
    }

    public final void K4() {
        in.swiggy.android.listingkit.interfaces.k kVar = this.s;
        if (kVar != null) {
            kVar.c(kotlin.collections.p0.e(new Pair("screen_name", this.f46399i), new Pair("enforce_login", Boolean.FALSE)), "login", null);
        } else {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
    }

    public final void L4() {
        in.swiggy.android.mxn.feature.home.video.f fVar;
        for (in.swiggy.android.mvvm.base.a aVar : this.K) {
            if (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.u) {
                for (in.swiggy.android.mvvm.base.a aVar2 : ((in.swiggy.android.mxn.grid.nativemxn.u) aVar).I) {
                    if ((aVar2 instanceof in.swiggy.android.mxn.grid.viewmodels.w) && (fVar = ((in.swiggy.android.mxn.grid.viewmodels.w) aVar2).A) != null) {
                        fVar.h();
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M4(in.swiggy.android.tejas.feature.listing.l lVar) {
        Object next;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA2;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA3;
        ScrollAnchorData scrollAnchorDataB;
        Map mapC;
        Restaurant data;
        RestaurantEntity restaurantEntityI;
        Restaurant restaurant;
        ListingMenuItem menuItem;
        Restaurant restaurant2;
        List listI = lVar.i();
        in.swiggy.android.dodigitalmenu.mapper.e eVar = this.f46401k;
        eVar.getClass();
        listI.getClass();
        List<ListingCardEntity> list = listI;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((ListingCardEntity) next) instanceof RestaurantEntity));
        RestaurantEntity restaurantEntity = next instanceof RestaurantEntity ? (RestaurantEntity) next : null;
        if (restaurantEntity == null) {
            for (ListingCardEntity listingCardEntity : list) {
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
                    in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity;
                    restaurantEntityI = dVar.c().i();
                    if (restaurantEntityI == null) {
                        ListingCardEntity listingCardEntity2 = (ListingCardEntity) CollectionsKt.firstOrNull(dVar.c().h());
                        if (listingCardEntity2 != null && (listingCardEntity2 instanceof MenuItemV2Entity) && (restaurant = ((MenuItemV2Entity) listingCardEntity2).getData().getRestaurant()) != null) {
                            restaurantEntityI = new RestaurantEntity(restaurant, null, null, null, null, null, false, null, null, 510, null);
                        }
                    }
                    restaurantEntity = restaurantEntityI;
                } else if (listingCardEntity instanceof GridEntity) {
                    GridEntity gridEntity = (GridEntity) listingCardEntity;
                    if (gridEntity.getData().getWidgetItem() instanceof GridDishFirstSection) {
                        GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
                        widgetItem.getClass();
                        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = (in.swiggy.android.tejas.commons.feature.dishfirst.a) CollectionsKt.firstOrNull(((GridDishFirstSection) widgetItem).getItems());
                        if (aVar != null && (menuItem = aVar.getMenuItem()) != null && (restaurant2 = menuItem.getRestaurant()) != null) {
                            restaurantEntityI = new RestaurantEntity(restaurant2, null, null, null, null, null, false, null, null, 510, null);
                            restaurantEntity = restaurantEntityI;
                        }
                    }
                }
            }
        }
        if (restaurantEntity != null && (data = restaurantEntity.getData()) != null) {
            RestaurantSla restaurantSla = data.sla;
            if (restaurantSla != null && (Intrinsics.e(restaurantSla.serviceability, RestaurantSla.NOT_SERVICEABLE) || restaurantSla.serviceability == null)) {
                restaurantSla.serviceability = "SERVICEABLE";
            }
            if (!data.mIsOpen) {
                data.mIsOpen = true;
            }
        }
        if (restaurantEntity != null) {
            h1 h1Var = eVar.f45949c;
            h1Var.getClass();
            h1Var.f56068f = true;
            h1Var.f56064a = restaurantEntity;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (obj3 instanceof CategoryParentTypeMapperEntity) {
                arrayList3.add(obj3);
            }
        }
        CategoryParentTypeMapperEntity categoryParentTypeMapperEntity = (CategoryParentTypeMapperEntity) CollectionsKt.firstOrNull(arrayList3);
        if ((!arrayList.isEmpty() || !arrayList2.isEmpty()) && categoryParentTypeMapperEntity != null) {
            this.c0 = arrayList;
            this.p0 = arrayList2;
            this.C1 = categoryParentTypeMapperEntity;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<T> it2 = categoryParentTypeMapperEntity.getData().getParentTypes().iterator();
            while (it2.hasNext()) {
                for (CategoryItem categoryItem : ((ParentType) it2.next()).getCategories()) {
                    linkedHashMap.put(categoryItem.getId(), categoryItem.getName().getInfo());
                }
            }
            for (in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar2 : this.c0) {
                in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVarE = dVar2.c().e();
                String scrollAnchorId = (aVarE == null || (scrollAnchorDataB = aVarE.b()) == null) ? null : scrollAnchorDataB.getScrollAnchorId();
                in.swiggy.android.tejas.feature.menu.header.model.d dVarG = dVar2.c().g();
                String strJ = (dVarG == null || (cVarA3 = dVarG.a()) == null) ? null : cVarA3.j();
                if (scrollAnchorId != null && scrollAnchorId.length() != 0 && strJ != null && strJ.length() != 0) {
                    linkedHashMap.put(scrollAnchorId, strJ);
                }
            }
            for (in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar2 : this.p0) {
                in.swiggy.android.tejas.feature.menu.header.model.d dVarG2 = aVar2.b().g();
                String strD = (dVarG2 == null || (cVarA2 = dVarG2.a()) == null) ? null : cVarA2.d();
                in.swiggy.android.tejas.feature.menu.header.model.d dVarG3 = aVar2.b().g();
                String strJ2 = (dVarG3 == null || (cVarA = dVarG3.a()) == null) ? null : cVarA.j();
                if (strD != null && strD.length() != 0 && strJ2 != null && strJ2.length() != 0) {
                    linkedHashMap.put(strD, strJ2);
                }
            }
            this.x1 = linkedHashMap;
        }
        CategoryParentTypeMapperEntity categoryParentTypeMapperEntity2 = this.C1;
        int i2 = 0;
        if (categoryParentTypeMapperEntity2 != null) {
            List list2 = this.c0;
            List list3 = this.p0;
            list2.getClass();
            list3.getClass();
            if (list2.isEmpty() && list3.isEmpty()) {
                mapC = kotlin.collections.p0.c();
            } else {
                in.swiggy.android.dodigitalmenu.model.g gVarA = in.swiggy.android.dodigitalmenu.mapper.e.a(list2, list3, categoryParentTypeMapperEntity2);
                ArrayList<String> arrayList4 = gVarA.b;
                int iA = kotlin.collections.o0.a(kotlin.collections.b0.q(arrayList4, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA);
                for (String str : arrayList4) {
                    in.swiggy.android.dodigitalmenu.model.c cVar = (in.swiggy.android.dodigitalmenu.model.c) gVarA.f45977a.get(str);
                    linkedHashMap2.put(str, Boolean.valueOf((cVar != null ? cVar.f45967a : null) != null));
                }
                mapC = linkedHashMap2;
            }
            this.U1 = mapC;
        }
        List listI2 = lVar.i();
        HashMap map = new HashMap();
        map.put(kotlin.jvm.internal.q.a(FilterUiType.class), WidgetVariant.VARIANT_NEW_FILTERS);
        map.put(kotlin.jvm.internal.q.a(DealAndOfferInfoEntity.class), WidgetVariant.VARIANT_DO_DIGITAL_MENU);
        int i3 = 0;
        for (Object obj4 : listI2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            ListingCardEntity listingCardEntity3 = (ListingCardEntity) obj4;
            if (!(listingCardEntity3 instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d)) {
                if (listingCardEntity3 instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                    ((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity3).setAnalyticsData(new AnalyticsData("DO-QR-Menu-Page", null, c4(), "impression-image-card-item", null, null, null, d4(), Ed448PrivateKeyParameters.SIGNATURE_SIZE, null));
                }
                h1 h1Var2 = this.g3;
                if (h1Var2 == null) {
                    Intrinsics.l("menuItemRestaurant");
                    throw null;
                }
                h1Var2.b(listingCardEntity3);
                dagger.a aVar3 = this.e3;
                if (aVar3 == null) {
                    Intrinsics.l("viewModelFactory");
                    throw null;
                }
                Object obj5 = aVar3.get();
                obj5.getClass();
                Object objB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.l) obj5, i3, listingCardEntity3, EmptyList.f87280a, map, this.f46402l, null, null, 96);
                if (objB == null) {
                    Object obj6 = this.f46400j.get();
                    obj6.getClass();
                    objB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj6, i3, listingCardEntity3, null, null, null, null, 60);
                }
                if (objB != null) {
                    if (objB instanceof in.swiggy.android.feature.search.facets.f) {
                        ((in.swiggy.android.feature.search.facets.f) objB).d2 = this;
                        this.r2.f(objB);
                    } else {
                        boolean z = objB instanceof c;
                        MutableLiveData mutableLiveData = this.d3;
                        if (z) {
                            MutableLiveData mutableLiveData2 = this.z2;
                            if (mutableLiveData2.getValue() == 0) {
                                c cVar2 = (c) objB;
                                String str2 = this.n2;
                                String str3 = this.o2;
                                in.swiggy.android.dodigitalmenu.model.response.d dVar3 = (in.swiggy.android.dodigitalmenu.model.response.d) mutableLiveData.getValue();
                                String str4 = dVar3 != null ? dVar3.b : null;
                                String strB = ((in.swiggy.android.repositories.saveablecontexts.f) u4()).B();
                                in.swiggy.android.dodigitalmenu.model.response.d dVar4 = (in.swiggy.android.dodigitalmenu.model.response.d) mutableLiveData.getValue();
                                String str5 = dVar4 != null ? dVar4.f46022c : null;
                                cVar2.f46386k = str2;
                                cVar2.f46384i = str3;
                                cVar2.f46383h = str4;
                                cVar2.f46387l = strB;
                                cVar2.f46385j = str5;
                                if (this.p2.length() > 0) {
                                    cVar2.R3(this.p2, false);
                                }
                                mutableLiveData2.postValue(objB);
                            }
                        } else {
                            boolean z2 = objB instanceof h0;
                            MutableLiveData mutableLiveData3 = this.c3;
                            if (z2) {
                                MutableLiveData mutableLiveData4 = this.B2;
                                if (mutableLiveData4.getValue() == 0) {
                                    h0 h0Var = (h0) objB;
                                    in.swiggy.android.dodigitalmenu.model.response.d dVar5 = (in.swiggy.android.dodigitalmenu.model.response.d) mutableLiveData3.getValue();
                                    if (dVar5 != null) {
                                        String str6 = this.o2;
                                        h0Var.f46412i = dVar5;
                                        h0Var.f46413j = str6;
                                    }
                                    mutableLiveData4.postValue(objB);
                                }
                            } else if (objB instanceof p0) {
                                MutableLiveData mutableLiveData5 = this.D2;
                                if (mutableLiveData5.getValue() == 0) {
                                    p0 p0Var = (p0) objB;
                                    p0Var.p = this.o2;
                                    in.swiggy.android.dodigitalmenu.model.response.d dVar6 = (in.swiggy.android.dodigitalmenu.model.response.d) mutableLiveData3.getValue();
                                    if (dVar6 != null) {
                                        String str7 = dVar6.f46022c;
                                        String str8 = dVar6.b;
                                        String str9 = dVar6.f46026g;
                                        p0Var.q = str7;
                                        p0Var.r = str8;
                                        p0Var.s = str9;
                                    }
                                    mutableLiveData5.postValue(objB);
                                }
                            } else if (objB instanceof z0) {
                                MutableLiveData mutableLiveData6 = this.F2;
                                if (mutableLiveData6.getValue() == 0) {
                                    z0 z0Var = (z0) objB;
                                    String str10 = this.n2;
                                    String str11 = this.o2;
                                    in.swiggy.android.dodigitalmenu.model.response.d dVar7 = (in.swiggy.android.dodigitalmenu.model.response.d) mutableLiveData.getValue();
                                    String str12 = dVar7 != null ? dVar7.b : null;
                                    String strB2 = ((in.swiggy.android.repositories.saveablecontexts.f) u4()).B();
                                    z0Var.f46523l = str10;
                                    z0Var.f46522k = str11;
                                    z0Var.f46521j = str12;
                                    z0Var.f46524m = strB2;
                                    z0Var.f46519h = new t(this, 0);
                                    mutableLiveData6.postValue(objB);
                                }
                            } else if (objB instanceof k0) {
                                MutableLiveData mutableLiveData7 = this.O2;
                                if (mutableLiveData7.getValue() == 0) {
                                    k0 k0Var = (k0) objB;
                                    k0Var.f46430f = new u(this, i2);
                                    String str13 = this.n2;
                                    String str14 = this.o2;
                                    in.swiggy.android.dodigitalmenu.model.response.d dVar8 = (in.swiggy.android.dodigitalmenu.model.response.d) mutableLiveData.getValue();
                                    String str15 = dVar8 != null ? dVar8.b : null;
                                    String strB3 = ((in.swiggy.android.repositories.saveablecontexts.f) u4()).B();
                                    k0Var.f46434j = str13;
                                    k0Var.f46433i = str14;
                                    k0Var.f46432h = str15;
                                    k0Var.f46435k = strB3;
                                    mutableLiveData7.postValue(objB);
                                }
                            } else if (objB instanceof i) {
                                MutableLiveData mutableLiveData8 = this.H2;
                                if (mutableLiveData8.getValue() == 0) {
                                    i iVar = (i) objB;
                                    String str16 = this.n2;
                                    String str17 = this.o2;
                                    in.swiggy.android.dodigitalmenu.model.response.d dVar9 = (in.swiggy.android.dodigitalmenu.model.response.d) mutableLiveData.getValue();
                                    String str18 = dVar9 != null ? dVar9.b : null;
                                    String strB4 = ((in.swiggy.android.repositories.saveablecontexts.f) u4()).B();
                                    iVar.o = str16;
                                    iVar.p = str17;
                                    iVar.q = str18;
                                    iVar.r = strB4;
                                    mutableLiveData8.postValue(objB);
                                }
                            } else if (objB instanceof in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) {
                                b5((in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) objB);
                                MutableLiveData mutableLiveData9 = this.K2;
                                if (mutableLiveData9.getValue() == 0) {
                                    mutableLiveData9.postValue(objB);
                                }
                            } else if (objB instanceof in.swiggy.android.widget_item_textbanner.d) {
                                in.swiggy.android.widget_item_textbanner.d dVar10 = (in.swiggy.android.widget_item_textbanner.d) objB;
                                dVar10.f79412k = this.p2;
                                in.swiggy.android.dodigitalmenu.model.response.d dVar11 = (in.swiggy.android.dodigitalmenu.model.response.d) mutableLiveData.getValue();
                                dVar10.f79413l = dVar11 != null ? dVar11.b : null;
                                in.swiggy.android.dodigitalmenu.model.response.d dVar12 = (in.swiggy.android.dodigitalmenu.model.response.d) mutableLiveData.getValue();
                                dVar10.f79414m = dVar12 != null ? dVar12.f46022c : null;
                                MutableLiveData mutableLiveData10 = this.M2;
                                if (mutableLiveData10.getValue() == 0) {
                                    mutableLiveData10.postValue(objB);
                                }
                            }
                        }
                    }
                }
            }
            i3 = i4;
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        L4();
        in.swiggy.android.menu.category.b bVar = (in.swiggy.android.menu.category.b) this.f46401k.f45956j.b;
        if (bVar != null) {
            bVar.c();
        }
    }

    /* JADX WARN: Code duplicated, block: B:153:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:97:0x0200  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void O4(String str, in.swiggy.android.dodigitalmenu.model.b bVar, ArrayList arrayList, boolean z) {
        y yVar;
        String info;
        CategoryParentTypeMapperData data;
        List<ParentType> parentTypes;
        Object next;
        NameInfo parentName;
        Object next2;
        y yVar2;
        List list;
        List list2;
        List list3;
        ObservableArrayList observableArrayList = this.I;
        observableArrayList.clear();
        ObservableArrayList observableArrayList2 = this.J;
        observableArrayList2.clear();
        this.n.f46253j = -1;
        LinkedHashMap linkedHashMap = this.g1;
        linkedHashMap.clear();
        LinkedHashMap linkedHashMap2 = this.y1;
        linkedHashMap2.clear();
        in.swiggy.android.dodigitalmenu.model.b bVar2 = (in.swiggy.android.dodigitalmenu.model.b) this.e1.get(str);
        in.swiggy.android.menu.category.b bVar3 = (bVar2 == null || (list3 = bVar2.f45963a) == null) ? null : (in.swiggy.android.menu.category.b) CollectionsKt.firstOrNull(list3);
        in.swiggy.android.dodigitalmenu.mapper.e eVar = this.f46401k;
        if (bVar3 != null) {
            eVar.f45956j.f(bVar3);
            in.swiggy.android.mxn.grid.viewmodels.a0 a0Var = (in.swiggy.android.mxn.grid.viewmodels.a0) bVar3.f55673l.getF87262a();
            ObservableField observableField = eVar.f45955i;
            a0Var.getClass();
            a0Var.c(a0Var.b > 1);
            observableField.f(a0Var);
            observableField.b();
            if (bVar3.b().isEmpty()) {
                this.c1 = false;
            } else {
                ArrayList<in.swiggy.android.mvvm.base.a> arrayListB = bVar3.b();
                for (in.swiggy.android.mvvm.base.a aVar : arrayListB) {
                    if (aVar instanceof in.swiggy.android.dish.dishviewmodels.d) {
                        in.swiggy.android.dish.dishviewmodels.d dVar = (in.swiggy.android.dish.dishviewmodels.d) aVar;
                        dVar.A0 = new u(this, 4);
                        dVar.p0.f(this.H2.getValue() != 0);
                        String str2 = this.o2;
                        MutableLiveData mutableLiveData = this.d3;
                        in.swiggy.android.dodigitalmenu.model.response.d dVar2 = (in.swiggy.android.dodigitalmenu.model.response.d) mutableLiveData.getValue();
                        String str3 = dVar2 != null ? dVar2.b : null;
                        String strB = ((in.swiggy.android.repositories.saveablecontexts.f) u4()).B();
                        dVar.c1 = str2;
                        dVar.C0 = str3;
                        dVar.e1 = strB;
                    }
                }
                observableArrayList.addAll(arrayListB);
                this.c1 = true;
            }
        } else {
            in.swiggy.android.menu.category.b bVar4 = (in.swiggy.android.menu.category.b) eVar.f45956j.b;
            if (bVar4 != null) {
                bVar4.c();
            }
            this.c1 = false;
            eVar.f45956j.f(null);
            eVar.f45955i.f(null);
        }
        boolean z2 = CollectionsKt.firstOrNull(arrayList) instanceof f;
        in.swiggy.android.dodigitalmenu.model.b bVarB4 = z2 ? null : this.U ? b4(str) : Z3(str);
        String strG4 = g4(str);
        int size = (bVarB4 == null || (list2 = bVarB4.b) == null) ? 0 : list2.size();
        this.R = size;
        if (size > 0) {
            if (bVarB4 != null && (list = bVarB4.b) != null) {
                observableArrayList2.addAll(list);
            }
            linkedHashMap.put(strG4, 0);
        }
        observableArrayList2.addAll(arrayList);
        Lazy lazy = this.l2;
        in.swiggy.android.commonsui.analytics.d dVar3 = (in.swiggy.android.commonsui.analytics.d) lazy.getF87262a();
        if (dVar3 != null) {
            dVar3.f32108h = observableArrayList2.size();
        }
        if (!z2) {
            for (Map.Entry entry : bVar.f45964c.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), Integer.valueOf(((Number) entry.getValue()).intValue() + size));
            }
            for (Map.Entry entry2 : bVar.f45966e.entrySet()) {
                linkedHashMap2.put((String) entry2.getKey(), Integer.valueOf(((Number) entry2.getValue()).intValue() + size));
            }
            this.p1 = bVar.f45965d;
        }
        LinkedHashMap linkedHashMap3 = this.W1;
        if (linkedHashMap3.get(str) == null && bVar2 != null) {
            linkedHashMap3.put(str, bVar2.f45964c);
        }
        ObservableField observableField2 = this.s2;
        if (z2) {
            observableField2.f("");
            yVar = null;
            this.C0 = null;
            this.A1 = null;
        } else if (linkedHashMap.isEmpty()) {
            CategoryParentTypeMapperEntity categoryParentTypeMapperEntity = this.C1;
            if (categoryParentTypeMapperEntity == null || (data = categoryParentTypeMapperEntity.getData()) == null || (parentTypes = data.getParentTypes()) == null) {
                info = null;
            } else {
                Iterator<T> it = parentTypes.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.e(((ParentType) next).getId(), str));
                ParentType parentType = (ParentType) next;
                if (parentType == null || (parentName = parentType.getParentName()) == null) {
                    info = null;
                } else {
                    info = parentName.getInfo();
                }
            }
            observableField2.f(info);
            yVar = null;
            this.C0 = null;
            this.A1 = null;
        } else {
            yVar = null;
            String strG5 = this.C0;
            if (!z || strG5 == null || !linkedHashMap.containsKey(strG5)) {
                String str4 = (String) i4().get(str);
                if (v4(str) && str4 != null) {
                    String str5 = (strG5 == null || strG5.equals(str4) || this.c1) ? str4 : null;
                    if (str5 == null) {
                        if (!linkedHashMap.containsKey(strG5)) {
                            strG5 = null;
                        }
                        if (strG5 == null) {
                            strG5 = str4;
                        }
                    } else {
                        strG5 = str5;
                    }
                } else if (X4(str, strG5)) {
                    strG5 = g4(str);
                } else if ((strG5 == null || !linkedHashMap.containsKey(strG5)) && ((strG5 = (String) i4().get(str)) == null || !v4(str))) {
                    strG5 = g4(str);
                    if (!this.V1.isEmpty() || ((this.S.isEmpty() && !this.U) || !linkedHashMap.containsKey(strG5))) {
                        strG5 = l4(str);
                    }
                }
            }
            if (strG5 != null) {
                this.C0 = strG5;
                i5(strG5);
            }
        }
        p0 p0Var = (p0) this.D2.getValue();
        if (p0Var != null) {
            p0Var.n = i4();
        }
        CategoryParentTypeMapperEntity categoryParentTypeMapperEntity2 = this.C1;
        if (categoryParentTypeMapperEntity2 == null) {
            yVar2 = yVar;
        } else {
            List<ParentType> parentTypes2 = categoryParentTypeMapperEntity2.getData().getParentTypes();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(parentTypes2, 10));
            Iterator<T> it2 = parentTypes2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ParentType) it2.next()).getId());
            }
            int iIndexOf = arrayList2.indexOf(str);
            if (iIndexOf == -1 || iIndexOf >= arrayList2.size() - 1) {
                yVar2 = yVar;
            } else {
                String str6 = (String) arrayList2.get(iIndexOf + 1);
                Iterator<T> it3 = categoryParentTypeMapperEntity2.getData().getParentTypes().iterator();
                do {
                    if (!it3.hasNext()) {
                        next2 = yVar;
                        break;
                    }
                    next2 = it3.next();
                } while (!Intrinsics.e(((ParentType) next2).getId(), str6));
                ParentType parentType2 = (ParentType) next2;
                if (parentType2 != null) {
                    yVar2 = new y(parentType2.getId(), parentType2.getParentName().getInfo());
                } else {
                    yVar2 = yVar;
                }
            }
        }
        if (yVar2 != null && observableArrayList2.size() > 1) {
            observableArrayList2.add(new h(yVar2.b, new in.swiggy.android.dash.tracking.cards.viewmodels.l(23, this, yVar2)));
            in.swiggy.android.commonsui.analytics.d dVar4 = (in.swiggy.android.commonsui.analytics.d) lazy.getF87262a();
            if (dVar4 != null) {
                dVar4.f32108h = observableArrayList2.size();
            }
        }
        D4();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        in.swiggy.android.menu.category.b bVar;
        if (this.f2) {
            return;
        }
        this.j2.n();
        if (!this.c1 || (bVar = (in.swiggy.android.menu.category.b) this.f46401k.f45956j.b) == null) {
            return;
        }
        bVar.d();
    }

    public final void P4() {
        u1 u1Var = this.N;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.N = null;
        this.O = null;
        this.P.clear();
        this.T.clear();
        EmptyList emptyList = EmptyList.f87280a;
        this.S = emptyList;
        this.U = false;
        this.V = false;
        f5();
        in.swiggy.android.dodigitalmenu.mapper.c cVarO4 = o4();
        cVarO4.f45943a = emptyList;
        cVarO4.b = emptyList;
        cVarO4.f45944c = EmptySet.f87282a;
        cVarO4.f45945d = kotlin.collections.p0.c();
    }

    @Override // in.swiggy.android.facets.a
    public final void Q2(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, View view, HashMap map, String str, Function1 function1) {
        view.getClass();
        map.getClass();
        function1.getClass();
        X3(map, false);
    }

    public final void Q4() {
        this.C0 = null;
        this.A1 = null;
        this.A0 = null;
        this.V1 = kotlin.collections.p0.c();
        this.s2.f("");
        this.W1.clear();
        MutableLiveData mutableLiveData = this.B2;
        N4(mutableLiveData.getValue());
        MutableLiveData mutableLiveData2 = this.D2;
        N4(mutableLiveData2.getValue());
        MutableLiveData mutableLiveData3 = this.F2;
        N4(mutableLiveData3.getValue());
        MutableLiveData mutableLiveData4 = this.O2;
        N4(mutableLiveData4.getValue());
        MutableLiveData mutableLiveData5 = this.K2;
        N4(mutableLiveData5.getValue());
        MutableLiveData mutableLiveData6 = this.M2;
        N4(mutableLiveData6.getValue());
        MutableLiveData mutableLiveData7 = this.H2;
        N4(mutableLiveData7.getValue());
        mutableLiveData.setValue(null);
        mutableLiveData2.setValue(null);
        mutableLiveData3.setValue(null);
        mutableLiveData4.setValue(null);
        mutableLiveData5.setValue(null);
        mutableLiveData6.setValue(null);
        mutableLiveData7.setValue(null);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:? A[LOOP:2: B:35:0x0087->B:108:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:37:0x008d  */
    /* JADX WARN: Code duplicated, block: B:40:0x009e A[EDGE_INSN: B:40:0x009e->B:30:0x007a BREAK  A[LOOP:2: B:35:0x0087->B:108:?]] */
    public final void R4() {
        DietaryPreference dietaryPreference;
        Iterator it;
        ArrayList arrayList;
        DoDigitalMenuViewModel$curationCache$1 doDigitalMenuViewModel$curationCache$1 = this.T;
        in.swiggy.android.dodigitalmenu.curation.i iVar = in.swiggy.android.dodigitalmenu.curation.j.Companion;
        IFeatureFlags iFeatureFlags = this.z;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        iVar.getClass();
        if (!in.swiggy.android.dodigitalmenu.curation.i.a(iFeatureFlags)) {
            if (!this.S.isEmpty() || this.U) {
                e5(EmptyList.f87280a, false);
                return;
            }
            return;
        }
        if (s4().d() == null) {
            u1 u1Var = this.N;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.N = null;
            this.O = null;
            if (!this.S.isEmpty() || this.U) {
                e5(EmptyList.f87280a, false);
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT < 26) {
            e5(EmptyList.f87280a, false);
            return;
        }
        if (o4().f45943a.isEmpty()) {
            return;
        }
        ArrayList arrayListR = kotlin.collections.b0.r(this.V1.values());
        if (arrayListR.isEmpty()) {
            if (arrayListR.isEmpty()) {
                dietaryPreference = DietaryPreference.NO_PREFERENCE;
                break;
            }
            it = arrayListR.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (StringsKt.K((String) it.next(), "isVegfacetquery1", false)) {
                        dietaryPreference = DietaryPreference.NON_VEG_PREFERRED;
                        break;
                    }
                } else {
                    dietaryPreference = DietaryPreference.NO_PREFERENCE;
                    break;
                }
            }
        } else {
            Iterator it2 = arrayListR.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    if (arrayListR.isEmpty()) {
                        dietaryPreference = DietaryPreference.NO_PREFERENCE;
                        break;
                    }
                    it = arrayListR.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (StringsKt.K((String) it.next(), "isVegfacetquery1", false)) {
                                dietaryPreference = DietaryPreference.NON_VEG_PREFERRED;
                                break;
                            }
                        } else {
                            dietaryPreference = DietaryPreference.NO_PREFERENCE;
                            break;
                        }
                    }
                } else if (StringsKt.K((String) it2.next(), "isVegfacetquery0", false)) {
                    dietaryPreference = DietaryPreference.VEG_ONLY;
                }
            }
        }
        DietaryPreference dietaryPreference2 = dietaryPreference;
        Map map = this.V1;
        String strM = defpackage.w.m(dietaryPreference2.name(), "::", CollectionsKt.b0(CollectionsKt.s0(new androidx.compose.animation.graphics.vector.d(28), map.entrySet()), CLConstants.SALT_DELIMETER, null, null, new in.swiggy.android.dls.compose.addbutton.u(23), 30));
        if (strM.equals(this.O)) {
            return;
        }
        String str = this.O;
        this.O = strM;
        List list = (List) doDigitalMenuViewModel$curationCache$1.get(strM);
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                String str2 = (String) obj;
                in.swiggy.android.dodigitalmenu.mapper.c cVarO4 = o4();
                str2.getClass();
                if (cVarO4.f45944c.contains(str2)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            u1 u1Var2 = this.N;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            this.N = null;
            e5(arrayList, false);
            return;
        }
        doDigitalMenuViewModel$curationCache$1.remove(strM);
        u1 u1Var3 = this.N;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
        s4().e(ViewModelKt.getViewModelScope(this));
        boolean z = str != null;
        boolean z2 = this.U;
        boolean z3 = z;
        List list2 = this.S;
        boolean zIsEmpty = list2.isEmpty();
        boolean z4 = (z3 || zIsEmpty) ? false : true;
        if (!zIsEmpty || (z3 && z2)) {
            e5(EmptyList.f87280a, true);
        } else if (z3 || this.S.isEmpty()) {
            e5(EmptyList.f87280a, false);
        }
        this.N = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DoDigitalMenuViewModel$runOnDeviceCuration$1(this, z4, strM, list2, dietaryPreference2, map, null), 3);
    }

    public final void S4(String str) {
        Object next;
        if (str == null) {
            return;
        }
        if (z4(str)) {
            in.swiggy.android.dodigitalmenu.manager.i iVar = in.swiggy.android.dodigitalmenu.manager.j.f45941a;
            in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.e(str));
            return;
        }
        String str2 = (String) this.p1.get(str);
        if (str2 == null) {
            str2 = str;
        }
        LinkedHashMap linkedHashMap = this.g1;
        Integer num = (Integer) linkedHashMap.get(str2);
        if ((num != null ? num.intValue() : -1) >= 0) {
            in.swiggy.android.dodigitalmenu.manager.i iVar2 = in.swiggy.android.dodigitalmenu.manager.j.f45941a;
            in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.e(str));
            return;
        }
        Iterator it = linkedHashMap.keySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (w4((String) next));
        String str3 = (String) next;
        if (str3 == null) {
            str3 = (String) CollectionsKt.V(linkedHashMap.keySet());
        }
        if (str3 != null) {
            in.swiggy.android.dodigitalmenu.manager.i iVar3 = in.swiggy.android.dodigitalmenu.manager.j.f45941a;
            in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.e(str3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:162:0x0370  */
    /* JADX WARN: Code duplicated, block: B:207:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e6 A[PHI: r7
  0x00e6: PHI (r7v35 java.util.Iterator) = (r7v34 java.util.Iterator), (r7v34 java.util.Iterator), (r7v37 java.util.Iterator) binds: [B:31:0x00ce, B:38:0x00e4, B:199:0x00e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x0184  */
    /* JADX WARN: Code duplicated, block: B:69:0x0192  */
    /* JADX WARN: Code duplicated, block: B:92:0x0217 A[PHI: r9
  0x0217: PHI (r9v5 in.swiggy.android.dodigitalmenu.mapper.e) = 
  (r9v4 in.swiggy.android.dodigitalmenu.mapper.e)
  (r9v4 in.swiggy.android.dodigitalmenu.mapper.e)
  (r9v7 in.swiggy.android.dodigitalmenu.mapper.e)
 binds: [B:84:0x01ff, B:91:0x0215, B:212:0x0217] A[DONT_GENERATE, DONT_INLINE]] */
    public final int T4(String str, boolean z) {
        int i2;
        boolean z2;
        Object obj;
        String info;
        CategoryParentTypeMapperData data;
        List<ParentType> parentTypes;
        Object obj2;
        NameInfo parentName;
        Iterator it;
        Map map;
        in.swiggy.android.dodigitalmenu.mapper.e eVar;
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVarA;
        Iterator it2;
        Map map2;
        in.swiggy.android.dodigitalmenu.mapper.e eVar2;
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.e eVarA;
        in.swiggy.android.dodigitalmenu.mapper.e eVar3;
        List<String> facetIds;
        com.google.net.cronet.okhttptransport.b bVar;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar;
        Iterator it3;
        List<String> facetIds2;
        str.getClass();
        in.swiggy.android.dodigitalmenu.model.b bVar2 = (in.swiggy.android.dodigitalmenu.model.b) this.e1.get(str);
        if (bVar2 == null) {
            return -1;
        }
        this.A0 = str;
        ArrayList arrayList = new ArrayList();
        if (this.V1.isEmpty()) {
            i2 = -1;
            z2 = false;
            arrayList.addAll(bVar2.b);
        } else {
            in.swiggy.android.dodigitalmenu.model.g gVar = this.T1;
            in.swiggy.android.dodigitalmenu.model.c cVar = gVar != null ? (in.swiggy.android.dodigitalmenu.model.c) gVar.f45977a.get(str) : null;
            if (cVar != null) {
                Map map3 = this.V1;
                in.swiggy.android.dodigitalmenu.mapper.e eVar4 = this.f46401k;
                eVar4.getClass();
                map3.getClass();
                ArrayList arrayList2 = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                com.google.net.cronet.okhttptransport.b bVar3 = new com.google.net.cronet.okhttptransport.b(18);
                HashMap map4 = new HashMap();
                map4.put(kotlin.jvm.internal.q.a(FilterUiType.class), WidgetVariant.VARIANT_NEW_FILTERS);
                Iterator it4 = cVar.b.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it4.hasNext()) {
                    Object next = it4.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.dodigitalmenu.model.f fVar = (in.swiggy.android.dodigitalmenu.model.f) next;
                    if (fVar instanceof in.swiggy.android.dodigitalmenu.model.d) {
                        in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVarA = ((in.swiggy.android.dodigitalmenu.model.d) fVar).f45975a;
                        if (Intrinsics.e(dVarA.c().d(), CategoryType.CATEGORY_TYPE_RECOMMENDED.INSTANCE)) {
                            bVar = bVar3;
                            it = it4;
                        } else {
                            if (map3.isEmpty()) {
                                it = it4;
                            } else {
                                List listH = dVarA.c().h();
                                ArrayList arrayList3 = new ArrayList();
                                Iterator it5 = listH.iterator();
                                while (it5.hasNext()) {
                                    Object next2 = it5.next();
                                    ListingCardEntity listingCardEntity = (ListingCardEntity) next2;
                                    Iterator it6 = it4;
                                    if (listingCardEntity instanceof MenuItemV2Entity) {
                                        ApplicableFacetsEntity applicableFacets = ((MenuItemV2Entity) listingCardEntity).getApplicableFacets();
                                        if (applicableFacets == null || (facetIds2 = applicableFacets.getFacetIds()) == null) {
                                            facetIds2 = EmptyList.f87280a;
                                        }
                                        if (map3.isEmpty()) {
                                            it3 = it5;
                                            arrayList3.add(next2);
                                        } else {
                                            Iterator it7 = map3.entrySet().iterator();
                                            while (true) {
                                                if (it7.hasNext()) {
                                                    List<String> list = facetIds2;
                                                    Set set = (Set) ((Map.Entry) it7.next()).getValue();
                                                    Iterator it8 = it7;
                                                    List<String> list2 = list;
                                                    it3 = it5;
                                                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                        Iterator<T> it9 = list2.iterator();
                                                        while (true) {
                                                            if (it9.hasNext()) {
                                                                if (set.contains((String) it9.next())) {
                                                                    it7 = it8;
                                                                    facetIds2 = list;
                                                                    it5 = it3;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it3 = it5;
                                                    arrayList3.add(next2);
                                                }
                                            }
                                        }
                                    } else {
                                        it3 = it5;
                                        arrayList3.add(next2);
                                    }
                                    it4 = it6;
                                    it5 = it3;
                                }
                                it = it4;
                                if (!arrayList3.isEmpty()) {
                                    Iterator it10 = arrayList3.iterator();
                                    while (true) {
                                        if (it10.hasNext()) {
                                            if (((ListingCardEntity) it10.next()) instanceof MenuItemV2Entity) {
                                                dVarA = in.swiggy.android.tejas.feature.menu.itemcategory.models.d.a(dVarA, in.swiggy.android.tejas.feature.menu.itemcategory.models.c.a(dVarA.c(), null, new ArrayList(arrayList3), null, null, 2045), null, null, 126);
                                            }
                                        }
                                    }
                                }
                                dVar = null;
                                if (dVar != null) {
                                    eVar4.d(dVar, i3, arrayList2, linkedHashMap, map4);
                                    com.google.net.cronet.okhttptransport.b bVar4 = bVar3;
                                    map4 = map4;
                                    bVar = bVar4;
                                    map = map3;
                                    z3 = true;
                                } else {
                                    bVar = bVar3;
                                }
                            }
                            dVar = dVarA;
                            if (dVar != null) {
                                eVar4.d(dVar, i3, arrayList2, linkedHashMap, map4);
                                com.google.net.cronet.okhttptransport.b bVar5 = bVar3;
                                map4 = map4;
                                bVar = bVar5;
                                map = map3;
                                z3 = true;
                            } else {
                                bVar = bVar3;
                            }
                        }
                        map = map3;
                    } else {
                        it = it4;
                        if (!(fVar instanceof in.swiggy.android.dodigitalmenu.model.e)) {
                            androidx.work.impl.model.p.j();
                            return 0;
                        }
                        in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar = ((in.swiggy.android.dodigitalmenu.model.e) fVar).f45976a;
                        if (map3.isEmpty()) {
                            aVarA = aVar;
                            map = map3;
                            eVar = eVar4;
                        } else {
                            List listH2 = aVar.b().h();
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it11 = listH2.iterator();
                            while (it11.hasNext()) {
                                ListingCardEntity listingCardEntity2 = (ListingCardEntity) it11.next();
                                if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
                                    in.swiggy.android.tejas.feature.menu.nestedCategory.model.e eVar5 = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) listingCardEntity2;
                                    List listF = eVar5.b().f();
                                    ArrayList arrayList5 = new ArrayList();
                                    Iterator it12 = listF.iterator();
                                    while (it12.hasNext()) {
                                        Iterator it13 = it11;
                                        Object next3 = it12.next();
                                        Iterator it14 = it12;
                                        ListingCardEntity listingCardEntity3 = (ListingCardEntity) next3;
                                        Map map5 = map3;
                                        if (listingCardEntity3 instanceof MenuItemV2Entity) {
                                            ApplicableFacetsEntity applicableFacets2 = ((MenuItemV2Entity) listingCardEntity3).getApplicableFacets();
                                            if (applicableFacets2 == null || (facetIds = applicableFacets2.getFacetIds()) == null) {
                                                facetIds = EmptyList.f87280a;
                                            }
                                            if (map5.isEmpty()) {
                                                eVar3 = eVar4;
                                                arrayList5.add(next3);
                                            } else {
                                                Iterator it15 = map5.entrySet().iterator();
                                                while (true) {
                                                    if (it15.hasNext()) {
                                                        List<String> list3 = facetIds;
                                                        Set set2 = (Set) ((Map.Entry) it15.next()).getValue();
                                                        Iterator it16 = it15;
                                                        List<String> list4 = list3;
                                                        eVar3 = eVar4;
                                                        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                                            Iterator<T> it17 = list4.iterator();
                                                            while (true) {
                                                                if (it17.hasNext()) {
                                                                    if (set2.contains((String) it17.next())) {
                                                                        it15 = it16;
                                                                        facetIds = list3;
                                                                        eVar4 = eVar3;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        eVar3 = eVar4;
                                                        arrayList5.add(next3);
                                                    }
                                                }
                                            }
                                        } else {
                                            eVar3 = eVar4;
                                            arrayList5.add(next3);
                                        }
                                        it11 = it13;
                                        it12 = it14;
                                        map3 = map5;
                                        eVar4 = eVar3;
                                    }
                                    it2 = it11;
                                    map2 = map3;
                                    eVar2 = eVar4;
                                    if (!arrayList5.isEmpty()) {
                                        Iterator it18 = arrayList5.iterator();
                                        while (true) {
                                            if (it18.hasNext()) {
                                                if (((ListingCardEntity) it18.next()) instanceof MenuItemV2Entity) {
                                                    eVarA = in.swiggy.android.tejas.feature.menu.nestedCategory.model.e.a(eVar5, in.swiggy.android.tejas.feature.menu.nestedCategory.model.d.a(eVar5.b(), new ArrayList(arrayList5)));
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    if (eVarA != null) {
                                        arrayList4.add(eVarA);
                                    }
                                    it11 = it2;
                                    map3 = map2;
                                    eVar4 = eVar2;
                                } else {
                                    it2 = it11;
                                    map2 = map3;
                                    eVar2 = eVar4;
                                }
                                eVarA = null;
                                if (eVarA != null) {
                                    arrayList4.add(eVarA);
                                }
                                it11 = it2;
                                map3 = map2;
                                eVar4 = eVar2;
                            }
                            map = map3;
                            eVar = eVar4;
                            aVarA = arrayList4.isEmpty() ? null : in.swiggy.android.tejas.feature.menu.nestedCategory.model.a.a(aVar, in.swiggy.android.tejas.feature.menu.itemcategory.models.c.a(aVar.b(), null, arrayList4, null, null, 2045));
                        }
                        com.google.net.cronet.okhttptransport.b bVar6 = bVar3;
                        map4 = map4;
                        bVar = bVar6;
                        eVar4 = eVar;
                        if (aVarA != null) {
                            eVar4.c(aVarA, i3, arrayList2, linkedHashMap, bVar, map4);
                            z3 = true;
                        }
                    }
                    HashMap map6 = map4;
                    bVar3 = bVar;
                    map4 = map6;
                    i3 = i4;
                    it4 = it;
                    map3 = map;
                }
                com.google.net.cronet.okhttptransport.b bVar7 = bVar3;
                i2 = -1;
                z2 = false;
                obj = null;
                bVar2 = !z3 ? null : new in.swiggy.android.dodigitalmenu.model.b(EmptyList.f87280a, arrayList2, linkedHashMap, (LinkedHashMap) bVar7.f23455a, (LinkedHashMap) bVar7.b);
            } else {
                i2 = -1;
                z2 = false;
                obj = null;
                bVar2 = null;
            }
            if (bVar2 == null) {
                CategoryParentTypeMapperEntity categoryParentTypeMapperEntity = this.C1;
                if (categoryParentTypeMapperEntity == null || (data = categoryParentTypeMapperEntity.getData()) == null || (parentTypes = data.getParentTypes()) == null) {
                    info = "this category";
                } else {
                    Iterator<T> it19 = parentTypes.iterator();
                    while (true) {
                        if (!it19.hasNext()) {
                            obj2 = obj;
                            break;
                        }
                        Object next4 = it19.next();
                        if (Intrinsics.e(((ParentType) next4).getId(), str)) {
                            obj2 = next4;
                            break;
                        }
                    }
                    ParentType parentType = (ParentType) obj2;
                    if (parentType == null || (parentName = parentType.getParentName()) == null || (info = parentName.getInfo()) == null) {
                        info = "this category";
                    }
                }
                arrayList.add(new f(defpackage.w.D("We couldn't find any results in '", info, "' that match your filters.")));
                EmptyList emptyList = EmptyList.f87280a;
                bVar2 = new in.swiggy.android.dodigitalmenu.model.b(emptyList, emptyList, new LinkedHashMap());
            } else {
                arrayList.addAll(bVar2.b);
            }
        }
        this.Q = true;
        try {
            R4();
            O4(str, bVar2, arrayList, z);
            this.Q = z2;
            if (this.c1) {
                return i2;
            }
            LinkedHashMap linkedHashMap2 = this.g1;
            if (linkedHashMap2.isEmpty()) {
                return i2;
            }
            Integer num = (Integer) CollectionsKt.g0(linkedHashMap2.values());
            int iIntValue = num != null ? num.intValue() : 0;
            return (bVar2.f45963a.isEmpty() || iIntValue <= 0) ? iIntValue : iIntValue - 1;
        } catch (Throwable th) {
            this.Q = false;
            throw th;
        }
    }

    public final void U4(boolean z) {
        this.c1 = z;
        in.swiggy.android.dodigitalmenu.mapper.e eVar = this.f46401k;
        if (!z) {
            in.swiggy.android.menu.category.b bVar = (in.swiggy.android.menu.category.b) eVar.f45956j.b;
            if (bVar != null) {
                bVar.c();
            }
            eVar.f45955i.f(null);
            return;
        }
        ObservableField observableField = eVar.f45956j;
        ObservableField observableField2 = eVar.f45956j;
        in.swiggy.android.menu.category.b bVar2 = (in.swiggy.android.menu.category.b) observableField.b;
        if (bVar2 != null) {
            bVar2.d();
        }
        in.swiggy.android.menu.category.b bVar3 = (in.swiggy.android.menu.category.b) observableField2.b;
        if (bVar3 != null) {
            try {
                in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVar = bVar3.f55664c;
                AnalyticsData analyticsDataA = aVar != null ? aVar.a() : null;
                if (analyticsDataA != null) {
                    in.swiggy.android.analytics.interfaces.a aVar2 = bVar3.f55670i;
                    if (aVar2 == null) {
                        Intrinsics.l("eventHandler");
                        throw null;
                    }
                    in.swiggy.android.analytics.gtm.c cVarF = aVar2.f(0, analyticsDataA.getScreenName(), analyticsDataA.getImpressionObjectName(), analyticsDataA.getValue(), analyticsDataA.getContext());
                    in.swiggy.android.analytics.interfaces.a aVar3 = bVar3.f55670i;
                    if (aVar3 == null) {
                        Intrinsics.l("eventHandler");
                        throw null;
                    }
                    aVar3.a(cVarF);
                }
            } catch (Exception unused) {
            }
        }
        in.swiggy.android.menu.category.b bVar4 = (in.swiggy.android.menu.category.b) observableField2.b;
        if (bVar4 != null) {
            in.swiggy.android.mxn.grid.viewmodels.a0 a0Var = (in.swiggy.android.mxn.grid.viewmodels.a0) bVar4.f55673l.getF87262a();
            ObservableField observableField3 = eVar.f45955i;
            a0Var.getClass();
            a0Var.c(a0Var.b > 1);
            observableField3.f(a0Var);
            observableField3.b();
        }
    }

    @Override // in.swiggy.android.facets.a
    public final void V0(HashMap map, String str, Pair pair, boolean z, boolean z2) {
        map.getClass();
        X3(map, false);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008a  */
    /* JADX WARN: Code duplicated, block: B:33:0x008c  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e9 A[EDGE_INSN: B:64:0x00e9->B:56:0x00e9 BREAK  A[LOOP:0: B:40:0x00a2->B:68:0x00a2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00e9 A[EDGE_INSN: B:67:0x00e9->B:56:0x00e9 BREAK  A[LOOP:0: B:40:0x00a2->B:68:0x00a2, LOOP_LABEL: LOOP:0: B:40:0x00a2->B:68:0x00a2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[LOOP:1: B:50:0x00d1->B:71:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object V4(kotlin.coroutines.d dVar) throws Throwable {
        DoDigitalMenuViewModel$setupMenuViewModels$1 doDigitalMenuViewModel$setupMenuViewModels$1;
        e0 e0Var;
        String str;
        CategoryParentTypeMapperEntity categoryParentTypeMapperEntity;
        CategoryParentTypeMapperData data;
        List<ParentType> parentTypes;
        Iterator<T> it;
        Object next;
        ParentType parentType;
        ParentType parentType2;
        List<CategoryItem> categories;
        Iterator<T> it2;
        if (dVar instanceof DoDigitalMenuViewModel$setupMenuViewModels$1) {
            doDigitalMenuViewModel$setupMenuViewModels$1 = (DoDigitalMenuViewModel$setupMenuViewModels$1) dVar;
            int i2 = doDigitalMenuViewModel$setupMenuViewModels$1.f46370c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                doDigitalMenuViewModel$setupMenuViewModels$1.f46370c = i2 - Integer.MIN_VALUE;
            } else {
                doDigitalMenuViewModel$setupMenuViewModels$1 = new DoDigitalMenuViewModel$setupMenuViewModels$1(this, dVar);
            }
        } else {
            doDigitalMenuViewModel$setupMenuViewModels$1 = new DoDigitalMenuViewModel$setupMenuViewModels$1(this, dVar);
        }
        Object objD = doDigitalMenuViewModel$setupMenuViewModels$1.f46369a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = doDigitalMenuViewModel$setupMenuViewModels$1.f46370c;
        LinkedHashMap linkedHashMap = this.e1;
        String id = null;
        if (i3 == 0) {
            kotlin.l.b(objD);
            List list = this.c0;
            List list2 = this.p0;
            CategoryParentTypeMapperEntity categoryParentTypeMapperEntity2 = this.C1;
            if ((list.isEmpty() && list2.isEmpty()) || categoryParentTypeMapperEntity2 == null) {
                e0Var = this;
            } else {
                kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
                e0Var = this;
                DoDigitalMenuViewModel$setupMenuViewModels$mappingResult$1 doDigitalMenuViewModel$setupMenuViewModels$mappingResult$1 = new DoDigitalMenuViewModel$setupMenuViewModels$mappingResult$1(e0Var, list, list2, categoryParentTypeMapperEntity2, null);
                doDigitalMenuViewModel$setupMenuViewModels$1.f46370c = 1;
                objD = kotlinx.coroutines.n.D(eVar, doDigitalMenuViewModel$setupMenuViewModels$mappingResult$1, doDigitalMenuViewModel$setupMenuViewModels$1);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            e0Var.S2.postValue(Boolean.TRUE);
            str = e0Var.C0;
            if (str != null && !StringsKt.T(str)) {
                if (linkedHashMap.containsKey(str)) {
                    id = str;
                } else {
                    categoryParentTypeMapperEntity = e0Var.C1;
                    if (categoryParentTypeMapperEntity != null && (data = categoryParentTypeMapperEntity.getData()) != null && (parentTypes = data.getParentTypes()) != null) {
                        it = parentTypes.iterator();
                        loop0: while (true) {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            parentType2 = (ParentType) next;
                            if (!Intrinsics.e(parentType2.getId(), str)) {
                                break;
                            }
                            categories = parentType2.getCategories();
                            if ((categories instanceof Collection) || !categories.isEmpty()) {
                                it2 = categories.iterator();
                                while (it2.hasNext()) {
                                    if (Intrinsics.e(((CategoryItem) it2.next()).getId(), str)) {
                                        break loop0;
                                    }
                                }
                            }
                        }
                        parentType = (ParentType) next;
                        if (parentType != null) {
                            id = parentType.getId();
                        }
                    }
                }
            }
            if (id != null) {
                in.swiggy.android.feature.logout.a.g(e0Var.T4(id, false));
            }
            e0Var.D4();
            return Unit.f87273a;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(objD);
        e0Var = this;
        in.swiggy.android.dodigitalmenu.mapper.d dVar2 = (in.swiggy.android.dodigitalmenu.mapper.d) objD;
        linkedHashMap.clear();
        linkedHashMap.putAll(dVar2.b);
        e0Var.T1 = dVar2.f45946a;
        e0Var.S2.postValue(Boolean.TRUE);
        str = e0Var.C0;
        if (str != null) {
            if (linkedHashMap.containsKey(str)) {
                id = str;
            } else {
                categoryParentTypeMapperEntity = e0Var.C1;
                if (categoryParentTypeMapperEntity != null) {
                    it = parentTypes.iterator();
                    loop0: while (true) {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        parentType2 = (ParentType) next;
                        if (!Intrinsics.e(parentType2.getId(), str)) {
                            break;
                            break;
                        }
                        categories = parentType2.getCategories();
                        if (categories instanceof Collection) {
                        }
                        it2 = categories.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.e(((CategoryItem) it2.next()).getId(), str)) {
                                break loop0;
                                break loop0;
                            }
                        }
                    }
                    parentType = (ParentType) next;
                    if (parentType != null) {
                        id = parentType.getId();
                    }
                }
            }
        }
        if (id != null) {
            in.swiggy.android.feature.logout.a.g(e0Var.T4(id, false));
        }
        e0Var.D4();
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0214  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void X3(HashMap map, boolean z) {
        String str;
        Set setI0;
        in.swiggy.android.viewmodels.a aVar;
        String str2;
        ObservableField observableField;
        ObservableArrayList observableArrayList;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Collection collectionValues = map.values();
            collectionValues.getClass();
            Iterator it = kotlin.collections.b0.r(collectionValues).iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                if (kotlin.text.x.q(((Facet) it.next()).getTitle(), "Veg", true)) {
                    z2 = true;
                }
            }
            if (z2) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("select_value", "true");
                jSONObject2.put("filter_name", "toggle-veg");
                jSONArray.put(jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("select_value", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                jSONObject3.put("filter_name", "toggle-non-veg");
                jSONArray.put(jSONObject3);
            } else {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("select_value", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                jSONObject4.put("filter_name", "toggle-veg");
                jSONArray.put(jSONObject4);
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("select_value", "true");
                jSONObject5.put("filter_name", "toggle-non-veg");
                jSONArray.put(jSONObject5);
            }
            jSONObject.put("filters", jSONArray);
            String str3 = this.o2;
            if (str3.length() == 0) {
                str3 = "";
            }
            jSONObject.put("table_no", str3);
            in.swiggy.android.dodigitalmenu.model.response.d dVar = (in.swiggy.android.dodigitalmenu.model.response.d) this.d3.getValue();
            jSONObject.put("pin", dVar != null ? dVar.b : null);
            String str4 = this.n2;
            if (str4.length() == 0) {
                str4 = "";
            }
            jSONObject.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str4);
            jSONObject.put("menu_version", DigitalMenuVersion.DIGITAL_MENU_VERSION_V2);
            String str5 = this.p2;
            if (str5.length() == 0) {
                str5 = "";
            }
            jSONObject.put("parent_order_id", str5);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str = string;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("e0", e2);
            str = "";
        }
        p4().d(p4().q("DO-QR-Menu-Page", "click-filter-apply", "toggle-veg-nonveg", "0", str));
        String str6 = this.A0;
        if (str6 == null) {
            return;
        }
        String str7 = this.C0;
        if (str7 != null && z4(str7)) {
            str7 = null;
        }
        in.swiggy.android.feature.search.facets.f fVar = (in.swiggy.android.feature.search.facets.f) this.r2.b;
        Collection collectionValues2 = map.values();
        collectionValues2.getClass();
        ArrayList arrayListR = kotlin.collections.b0.r(collectionValues2);
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(arrayListR, 10));
        Iterator it2 = arrayListR.iterator();
        while (it2.hasNext()) {
            arrayList.add(((Facet) it2.next()).getId());
        }
        Set setI1 = CollectionsKt.I0(arrayList);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!((Collection) entry.getValue()).isEmpty()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kotlin.collections.o0.a(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            List list = (List) entry2.getValue();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list, 10));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((Facet) it3.next()).getId());
            }
            linkedHashMap2.put(key, CollectionsKt.I0(arrayList2));
        }
        this.V1 = linkedHashMap2;
        if (fVar == null || (observableArrayList = fVar.U) == null) {
            setI0 = EmptySet.f87282a;
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : observableArrayList) {
                if (obj instanceof in.swiggy.android.viewmodels.e) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(arrayList3, 10));
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((in.swiggy.android.viewmodels.e) it4.next()).f68466a.j());
            }
            setI0 = CollectionsKt.I0(arrayList4);
            if (setI0 == null) {
                setI0 = EmptySet.f87282a;
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry3 : map.entrySet()) {
            if (setI0.contains(entry3.getKey())) {
                linkedHashMap3.put(entry3.getKey(), entry3.getValue());
            }
        }
        ArrayList arrayListR2 = kotlin.collections.b0.r(linkedHashMap3.values());
        ArrayList arrayList5 = new ArrayList(kotlin.collections.b0.q(arrayListR2, 10));
        Iterator it5 = arrayListR2.iterator();
        while (it5.hasNext()) {
            arrayList5.add(((Facet) it5.next()).getId());
        }
        String strB0 = CollectionsKt.b0(arrayList5, ",", null, null, null, 62);
        if (fVar != null && (observableField = fVar.J) != null) {
            observableField.f(strB0);
        }
        if (fVar != null) {
            ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList2 = fVar.U;
            for (in.swiggy.android.mvvm.base.a aVar2 : observableArrayList2) {
                if (aVar2 instanceof in.swiggy.android.viewmodels.e) {
                    in.swiggy.android.viewmodels.e eVar = (in.swiggy.android.viewmodels.e) aVar2;
                    eVar.f68467c = setI1.contains(eVar.b.a().getId());
                }
            }
            if (z) {
                ArrayList arrayList6 = new ArrayList(kotlin.collections.b0.q(observableArrayList2, 10));
                for (in.swiggy.android.mvvm.base.a aVar3 : observableArrayList2) {
                    if ((aVar3 instanceof in.swiggy.android.viewmodels.a) && (str2 = (aVar = (in.swiggy.android.viewmodels.a) aVar3).s) != null) {
                        List list2 = (List) map.get(str2);
                        if (list2 == null) {
                            list2 = EmptyList.f87280a;
                        }
                        boolean z3 = !list2.isEmpty();
                        int size = list2.size();
                        aVar3 = new in.swiggy.android.viewmodels.a(aVar.f68445d, z3, aVar.f68447f, size > 0 ? String.valueOf(size) : null, aVar.f68449h, aVar.f68450i, aVar.f68451j, aVar.f68452k, aVar.f68453l, aVar.f68454m, aVar.n, aVar.o, aVar.p, aVar.q, null, aVar.s, aVar.t, aVar.u);
                    }
                    arrayList6.add(aVar3);
                }
                observableArrayList2.clear();
                observableArrayList2.addAll(arrayList6);
            }
        }
        T4(str6, false);
        S4(str7);
    }

    public final boolean X4(String str, String str2) {
        if (this.V1.isEmpty() && !this.c1 && !v4(str)) {
            String strG4 = g4(str);
            if ((!this.S.isEmpty() || this.U) && this.g1.containsKey(strG4) && !Intrinsics.e(str2, strG4) && (str2 == null || str2.equals(l4(str)))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0 */
    public final in.swiggy.android.tejas.feature.menu.itemcategory.models.d Y3(String str, List list) {
        ?? arrayList;
        Object next;
        String str2;
        in.swiggy.android.tejas.feature.menu.header.model.c cVar;
        String str3;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVar;
        String widgetId;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        Object next2;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVarE;
        ScrollAnchorData scrollAnchorDataB;
        in.swiggy.android.dodigitalmenu.model.c cVar2;
        in.swiggy.android.dodigitalmenu.model.g gVar = this.T1;
        if (gVar == null || (cVar2 = (in.swiggy.android.dodigitalmenu.model.c) gVar.f45977a.get(str)) == null) {
            arrayList = 0;
        } else {
            ArrayList<in.swiggy.android.dodigitalmenu.model.f> arrayList2 = cVar2.b;
            arrayList = new ArrayList();
            for (in.swiggy.android.dodigitalmenu.model.f fVar : arrayList2) {
                in.swiggy.android.dodigitalmenu.model.d dVar = fVar instanceof in.swiggy.android.dodigitalmenu.model.d ? (in.swiggy.android.dodigitalmenu.model.d) fVar : null;
                in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar2 = dVar != null ? dVar.f45975a : null;
                if (dVar2 != null) {
                    arrayList.add(dVar2);
                }
            }
        }
        if (arrayList == 0) {
            arrayList = EmptyList.f87280a;
        }
        String strG4 = g4(str);
        Iterator it = ((Iterable) arrayList).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            aVarE = ((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) next).c().e();
        } while (!Intrinsics.e((aVarE == null || (scrollAnchorDataB = aVarE.b()) == null) ? null : scrollAnchorDataB.getScrollAnchorId(), strG4));
        in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar3 = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) next;
        if (dVar3 == null && (dVar3 = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) CollectionsKt.firstOrNull(arrayList)) == null) {
            Iterator it2 = this.c0.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (Intrinsics.e(((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) next2).c().d(), CategoryType.CATEGORY_TYPE_RECOMMENDED.INSTANCE));
            dVar3 = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) next2;
        }
        if (dVar3 == null) {
            return null;
        }
        String strG5 = g4(str);
        in.swiggy.android.tejas.feature.menu.header.model.d dVarG = dVar3.c().g();
        if (dVarG == null || (cVarA = dVarG.a()) == null) {
            str2 = strG5;
            cVar = new in.swiggy.android.tejas.feature.menu.header.model.c("Just for you", f4(), list.size(), false, null, str2, 504);
        } else {
            cVar = in.swiggy.android.tejas.feature.menu.header.model.c.a(cVarA, f4(), list.size(), strG5, 504);
            str2 = strG5;
        }
        IFeatureFlags iFeatureFlags = this.z;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        String value = iFeatureFlags.getValue("wp_dm_llm_curation_config");
        if (value == null) {
            value = "{\"enabled\":false,\"header_asset\":\"\",\"ai_disclaimer\":\"✨ Recommendations powered by Gemini\",\"ai_info_message\":\"On supported Android devices, Gemini Nano ranks these menu picks on your device. Your menu and taste profile are not sent to a cloud AI model. AI can occasionally miss the mark.\",\"max_suggestions\":8}";
        }
        in.swiggy.android.dodigitalmenu.curation.h.Companion.getClass();
        String str4 = in.swiggy.android.dodigitalmenu.curation.g.a(value).b;
        if (StringsKt.T(str4)) {
            str4 = null;
        }
        TitleFontItem titleFontItem = str4 != null ? new TitleFontItem(str4, null) : null;
        AnalyticsData analyticsDataA4 = a4(CurationAnalyticsSurface.SECTION);
        if (dVar3.c().e() != null) {
            String str5 = str2;
            str3 = str5;
            aVar = new in.swiggy.android.tejas.feature.menu.itemcategory.models.a(null, titleFontItem, "Just for you", null, new ScrollAnchorData(str5, null, false, null, null, 30, null), null, analyticsDataA4);
        } else {
            String str6 = str2;
            str3 = str6;
            aVar = new in.swiggy.android.tejas.feature.menu.itemcategory.models.a(null, titleFontItem, "Just for you", null, new ScrollAnchorData(str6, null, false, null, null, 30, null), null, analyticsDataA4);
        }
        in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVar2 = aVar;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVarC = dVar3.c();
        in.swiggy.android.tejas.feature.menu.header.model.d dVarG2 = dVar3.c().g();
        if (dVarG2 == null || (widgetId = dVarG2.getWidgetId()) == null) {
            widgetId = str3;
        }
        return in.swiggy.android.tejas.feature.menu.itemcategory.models.d.a(dVar3, in.swiggy.android.tejas.feature.menu.itemcategory.models.c.a(cVarC, new in.swiggy.android.tejas.feature.menu.header.model.d(cVar, widgetId), list, Integer.valueOf(list.size()), aVar2, 1264), str3, WidgetType.WIDGET_TYPE_DIGITAL_MENU, 34);
    }

    public final void Y4(String str, boolean z) {
        str.getClass();
        this.W2.postValue(new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(this.f46398h.f(z ? in.swiggy.dls.dodigitalmenu.b.ic_check_filled : in.swiggy.dls.dodigitalmenu.b.ic_error_info_filed), null), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, UIConstant.DOUBLE_CLICK_TIME_INTERVAL, false, (in.swiggy.android.dls.a) null, 84));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final in.swiggy.android.dodigitalmenu.model.b Z3(String str) {
        in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVarY3;
        Object next;
        MenuItemV2Entity menuItemV2Entity;
        String screenName;
        String value;
        String impressionObjectName;
        String clickObjectName;
        Map<String, String> extraData;
        List list = this.S;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (hashSet.add(((MenuItemV2Entity) obj2).getItemId())) {
                        arrayList2.add(obj2);
                    }
                }
                if (!arrayList2.isEmpty() && (dVarY3 = Y3(str, arrayList2)) != null) {
                    in.swiggy.android.dodigitalmenu.model.b bVarB = this.f46401k.b(dVarY3);
                    in.swiggy.android.dodigitalmenu.model.b bVar = !bVarB.b.isEmpty() ? bVarB : null;
                    if (bVar != null) {
                        List listK0 = bVar.b;
                        e4(bVar);
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : listK0) {
                            if (obj3 instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                                arrayList3.add(obj3);
                            }
                        }
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            ((in.swiggy.android.dish.dishviewmodels.c0) it2.next()).Z3("Just for you");
                        }
                        if (!this.V) {
                            listK0 = CollectionsKt.k0(new d(new DoDigitalMenuViewModel$buildCuratedCategoryItems$items$1(1, this, e0.class, "onCurationFeedback", "onCurationFeedback(Z)V", 0)), listK0);
                        }
                        return in.swiggy.android.dodigitalmenu.model.b.a(bVar, listK0);
                    }
                }
                return null;
            }
            Object next2 = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            String str2 = (String) next2;
            Iterator it3 = o4().a().iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!Intrinsics.e(((in.swiggy.android.dish.dishviewmodels.c0) next).getItemId(), str2));
            in.swiggy.android.dish.dishviewmodels.c0 c0Var = (in.swiggy.android.dish.dishviewmodels.c0) next;
            if (c0Var != null && (menuItemV2Entity = c0Var.L) != null) {
                String strC4 = c4();
                AnalyticsData analyticsData = menuItemV2Entity.getAnalyticsData();
                if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                    screenName = "DO-QR-Menu-Page";
                }
                String str3 = screenName;
                if (analyticsData == null || (value = analyticsData.getValue()) == null) {
                    value = menuItemV2Entity.getData().getMenuItem().mId;
                }
                String str4 = value;
                String strA = in.swiggy.android.dodigitalmenu.analytics.a.a(analyticsData != null ? analyticsData.getContext() : null, strC4, CurationAnalyticsSurface.ITEM, Integer.valueOf(i2), null, null, 112);
                if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
                    impressionObjectName = "impression-image-card-item";
                }
                String str5 = impressionObjectName;
                if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                    clickObjectName = "click-image-card-item";
                }
                AnalyticsData analyticsData2 = new AnalyticsData(str3, str4, strA, str5, clickObjectName, Integer.valueOf(i3), analyticsData != null ? analyticsData.getAttributionContext() : null, (analyticsData == null || (extraData = analyticsData.getExtraData()) == null) ? null : kotlin.collections.p0.o(extraData));
                ListingMenuItem listingMenuItemCopy$default = ListingMenuItem.copy$default(menuItemV2Entity.getData(), null, null, null, null, null, 31, null);
                listingMenuItemCopy$default.setParentHasTags(menuItemV2Entity.getData().getParentHasTags());
                AnalyticsData restaurantAnalyticsData = menuItemV2Entity.getRestaurantAnalyticsData();
                MenuItemV2Entity menuItemV2Entity2 = new MenuItemV2Entity(listingMenuItemCopy$default, restaurantAnalyticsData != null ? AnalyticsData.copy$default(restaurantAnalyticsData, null, null, null, null, null, null, null, null, 255, null) : null, menuItemV2Entity.getShowRestaurantInfo(), analyticsData2, menuItemV2Entity.getCta(), "dm_curated_for_you", menuItemV2Entity.getApplicableFacets());
                menuItemV2Entity2.setLastItem(menuItemV2Entity.getIsLastItem());
                menuItemV2Entity2.setDeeplink(menuItemV2Entity.getDeeplink());
                menuItemV2Entity2.setContextMetadata(menuItemV2Entity.getContextMetadata());
                menuItemV2Entity2.setMenuVisitable(menuItemV2Entity.getIsMenuVisitable());
                menuItemV2Entity2.setCurrentPageTab(menuItemV2Entity.getCurrentPageTab());
                menuItemV2Entity2.setShowInTabLayout(menuItemV2Entity.getShowInTabLayout());
                menuItemV2Entity2.setContainerStyleV2(menuItemV2Entity.getContainerStyleV2());
                menuItemV2Entity2.setWidgetType(menuItemV2Entity.getWidgetType());
                obj = menuItemV2Entity2;
            }
            if (obj != null) {
                arrayList.add(obj);
            }
            i2 = i3;
        }
    }

    public final void Z4(int i2, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        if (!((in.swiggy.android.repositories.saveablecontexts.f) u4()).T()) {
            K4();
            return;
        }
        u1 u1Var = this.b3;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.W2.postValue(null);
        this.b3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DoDigitalMenuViewModel$performQuickActionSubmission$1(this, i2, str3, str, str2, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final AnalyticsData a4(CurationAnalyticsSurface curationAnalyticsSurface) {
        in.swiggy.android.ondevicellm.food.g gVar;
        String strC4 = c4();
        in.swiggy.android.dodigitalmenu.curation.r rVarS4 = s4();
        String strD = rVarS4.d();
        if (strD != null) {
            in.swiggy.android.ondevicellm.food.i iVar = rVarS4.f45888c;
            gVar = iVar.f61147a;
            if (!Intrinsics.e(iVar.b, strD)) {
                gVar = null;
            }
        } else {
            gVar = null;
        }
        if (gVar == null || gVar.b <= 0) {
            gVar = null;
        }
        if (curationAnalyticsSurface != CurationAnalyticsSurface.SECTION) {
            gVar = null;
        }
        return new AnalyticsData("DO-QR-Menu-Page", "Just for you", in.swiggy.android.dodigitalmenu.analytics.a.a(strC4, null, curationAnalyticsSurface, null, gVar, null, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE), "impression-image-card", "click-image-card", null, null, kotlin.collections.p0.k(d4(), kotlin.collections.p0.g(new Pair("source_section", "dm_curated_for_you"), new Pair("analytics_surface", curationAnalyticsSurface.getValue()))), 96, null);
    }

    public final void a5(String str, String str2, String str3) {
        m mVarM4 = m4();
        str.getClass();
        str2.getClass();
        str3.getClass();
        mVarM4.f46445a = str;
        mVarM4.b = str2;
        mVarM4.f46446c = str3;
        in.swiggy.android.dodigitalmenu.usecase.f fVar = this.n;
        fVar.getClass();
        SharedPreferences sharedPreferences = fVar.f46246c.f45838a;
        String string = StringsKt.u0(str3).toString();
        if (string.length() == 0) {
            return;
        }
        String string2 = sharedPreferences.getString("dm_cross_sell_parent_order_id", null);
        if (string2 == null) {
            string2 = "";
        }
        if (string.equals(string2)) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("dm_cross_sell_parent_order_id", string);
        editorEdit.putInt("dm_cross_sell_exhausted_count", 0);
        editorEdit.remove("dm_cross_sell_menu_ids");
        editorEdit.apply();
    }

    public final in.swiggy.android.dodigitalmenu.model.b b4(String str) {
        in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVarY3 = Y3(str, EmptyList.f87280a);
        if (dVarY3 != null) {
            in.swiggy.android.dodigitalmenu.model.b bVarB = this.f46401k.b(dVarY3);
            if (bVarB.b.isEmpty()) {
                bVarB = null;
            }
            if (bVarB != null) {
                e4(bVarB);
                return in.swiggy.android.dodigitalmenu.model.b.a(bVarB, CollectionsKt.k0(new e(), bVarB.b));
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b5(in.swiggy.android.dodineoutwidgets.viewmodels.offers.d dVar) {
        if (dVar == null) {
            return;
        }
        String str = this.p2;
        if (StringsKt.T(str)) {
            str = m4().f46446c;
        }
        if (StringsKt.T(str)) {
            str = null;
        }
        dVar.r = str;
        MutableLiveData mutableLiveData = this.d3;
        in.swiggy.android.dodigitalmenu.model.response.d dVar2 = (in.swiggy.android.dodigitalmenu.model.response.d) mutableLiveData.getValue();
        dVar.t = dVar2 != null ? dVar2.b : null;
        in.swiggy.android.dodigitalmenu.model.response.d dVar3 = (in.swiggy.android.dodigitalmenu.model.response.d) mutableLiveData.getValue();
        dVar.u = dVar3 != null ? dVar3.f46022c : null;
        dVar.s = new DoDigitalMenuViewModel$syncOffersWidgetPayBillEnrichment$2(1, this, e0.class, "enrichPayBillDeeplink", "enrichPayBillDeeplink(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    public final String c4() {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = this.o2;
            if (str.length() == 0) {
                str = "";
            }
            jSONObject.put("table_no", str);
            String str2 = this.n2;
            if (str2.length() == 0) {
                str2 = "";
            }
            jSONObject.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str2);
            jSONObject.put("menu_version", DigitalMenuVersion.DIGITAL_MENU_VERSION_V2);
            String str3 = this.p2;
            if (str3.length() == 0) {
                str3 = "";
            }
            jSONObject.put("parent_order_id", str3);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            return string;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("e0", e2);
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c5(AnalyticsData analyticsData) {
        String context;
        String str;
        String str2;
        String str3;
        MutableLiveData mutableLiveData = this.d3;
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(context);
            jSONObject.put("parent_order_id", this.p2);
            jSONObject.put("table_id", this.o2);
            in.swiggy.android.dodigitalmenu.model.response.d dVar = (in.swiggy.android.dodigitalmenu.model.response.d) mutableLiveData.getValue();
            String str4 = "";
            if (dVar == null || (str = dVar.f46022c) == null) {
                str = "";
            }
            jSONObject.put("table_no", str);
            in.swiggy.android.dodigitalmenu.model.response.d dVar2 = (in.swiggy.android.dodigitalmenu.model.response.d) mutableLiveData.getValue();
            if (dVar2 == null || (str2 = dVar2.b) == null) {
                str2 = "";
            }
            jSONObject.put("pin", str2);
            in.swiggy.android.dodigitalmenu.model.response.d dVar3 = (in.swiggy.android.dodigitalmenu.model.response.d) mutableLiveData.getValue();
            if (dVar3 != null && (str3 = dVar3.f46026g) != null) {
                str4 = str3;
            }
            jSONObject.put("parentOrderId", str4);
            analyticsData.setContext(JSONObjectInstrumentation.toString(jSONObject));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("e0", e2);
        }
    }

    public final Map d4() {
        String str = this.o2;
        if (str.length() == 0) {
            str = "";
        }
        Pair pair = new Pair("table_no", str);
        String str2 = this.n2;
        if (str2.length() == 0) {
            str2 = "";
        }
        Pair pair2 = new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str2);
        Pair pair3 = new Pair("menu_version", DigitalMenuVersion.DIGITAL_MENU_VERSION_V2);
        String str3 = this.p2;
        return kotlin.collections.p0.g(pair, pair2, pair3, new Pair("parent_order_id", str3.length() != 0 ? str3 : ""));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d5(int i2) {
        int i3;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.c cVar;
        String str;
        c cVar2 = (c) this.z2.getValue();
        if (cVar2 != null) {
            MutableLiveData mutableLiveData = cVar2.n;
            in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar = (in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a) mutableLiveData.getValue();
            if (aVar != null) {
                List<in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f> list = aVar.f82441a;
                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                for (in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f fVarA : list) {
                    if (Intrinsics.e(fVarA.f82402a, "cart") || ((str = fVarA.f82411k) != null && StringsKt.K(str, "cart", true))) {
                        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.c cVar3 = fVarA.s;
                        if (cVar3 != null) {
                            cVar = new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.c(cVar3.f82387a, cVar3.b, cVar3.f82388c, i2);
                            i3 = i2;
                        } else {
                            i3 = i2;
                            cVar = new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.c(OverlayType.OVERLAY_TYPE_BADGE, null, null, i3, 6);
                        }
                        fVarA = in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f.a(fVarA, cVar, 7864319);
                    } else {
                        i3 = i2;
                    }
                    arrayList.add(fVarA);
                    i2 = i3;
                }
                mutableLiveData.setValue(in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a.a(aVar, arrayList, 0, 30));
            }
        }
    }

    public final void e4(in.swiggy.android.dodigitalmenu.model.b bVar) {
        List list = bVar.b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof in.swiggy.android.dish.dishviewmodels.f) {
                arrayList.add(obj);
            }
        }
        in.swiggy.android.dish.dishviewmodels.f fVar = (in.swiggy.android.dish.dishviewmodels.f) CollectionsKt.firstOrNull(arrayList);
        if (fVar != null) {
            String strF4 = f4();
            IFeatureFlags iFeatureFlags = this.z;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            String value = iFeatureFlags.getValue("wp_dm_llm_curation_config");
            if (value == null) {
                value = "{\"enabled\":false,\"header_asset\":\"\",\"ai_disclaimer\":\"✨ Recommendations powered by Gemini\",\"ai_info_message\":\"On supported Android devices, Gemini Nano ranks these menu picks on your device. Your menu and taste profile are not sent to a cloud AI model. AI can occasionally miss the mark.\",\"max_suggestions\":8}";
            }
            in.swiggy.android.dodigitalmenu.curation.h.Companion.getClass();
            String string = StringsKt.u0(in.swiggy.android.dodigitalmenu.curation.g.a(value).f45881d).toString();
            if (string.length() == 0) {
                string = this.f46398h.getString(in.swiggy.dls.dodigitalmenu.f.dm_curated_info_message);
            }
            in.swiggy.android.dochatbot.viewmodels.f fVar2 = new in.swiggy.android.dochatbot.viewmodels.f(14);
            strF4.getClass();
            string.getClass();
            fVar.b.f(strF4);
            fVar.f43548c.f(string);
            fVar.f43551f = fVar2;
            fVar.f43549d.f(!StringsKt.T(strF4));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0, types: [in.swiggy.android.dodigitalmenu.viewmodel.e0] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    public final void e5(List list, boolean z) {
        ?? r3;
        int i2;
        LinkedHashMap linkedHashMap = this.g1;
        List list2 = this.S;
        boolean z2 = this.U;
        int i3 = 0;
        boolean z3 = !list2.isEmpty() || z2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = (String) obj;
            in.swiggy.android.dodigitalmenu.mapper.c cVarO4 = o4();
            str.getClass();
            if (cVarO4.f45944c.contains(str)) {
                arrayList.add(obj);
            }
        }
        boolean z4 = !arrayList.isEmpty() || z;
        boolean z5 = (Intrinsics.e(list2, arrayList) && z2 == z) ? false : true;
        this.S = arrayList;
        this.U = z;
        if (z5) {
            f5();
            if ((!z3 && !z4) || this.Q || (r3 = this.A0) == 0) {
                return;
            }
            int i4 = this.R;
            ObservableArrayList observableArrayList = this.J;
            if (!r3.equals(r3) || observableArrayList.isEmpty() || (CollectionsKt.W(this.R, observableArrayList) instanceof f)) {
                T4(r3, true);
                return;
            }
            List list3 = null;
            if (this.U) {
                in.swiggy.android.dodigitalmenu.model.b bVarB4 = b4(r3);
                if (bVarB4 != null) {
                    list3 = bVarB4.b;
                }
            } else {
                in.swiggy.android.dodigitalmenu.model.b bVarZ3 = Z3(r3);
                if (bVarZ3 != null) {
                    list3 = bVarZ3.b;
                }
            }
            if (list3 == null) {
                list3 = EmptyList.f87280a;
            }
            int i5 = this.R;
            if (i5 == 0 && list3.isEmpty()) {
                i2 = 0;
            } else {
                for (int i6 = 0; i6 < i5; i6++) {
                    observableArrayList.remove(0);
                }
                List list4 = list3;
                if (!list4.isEmpty()) {
                    observableArrayList.addAll(0, list4);
                }
                this.R = list3.size();
                String strG4 = g4(r3);
                int size = list3.size() - i5;
                if (size != 0) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(kotlin.collections.o0.a(linkedHashMap.size()));
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        Object key = entry.getKey();
                        int i7 = i3;
                        String str2 = (String) entry.getKey();
                        int iIntValue = ((Number) entry.getValue()).intValue();
                        if (!Intrinsics.e(str2, strG4)) {
                            iIntValue += size;
                        }
                        linkedHashMap2.put(key, Integer.valueOf(iIntValue));
                        i3 = i7;
                    }
                    i2 = i3;
                    linkedHashMap.clear();
                    linkedHashMap.putAll(linkedHashMap2);
                    W4(this.y1, new in.swiggy.android.cappingsdk.data.dao.b(size, 4));
                } else {
                    i2 = 0;
                }
                if (list3.isEmpty()) {
                    linkedHashMap.remove(strG4);
                } else {
                    linkedHashMap.put(strG4, Integer.valueOf(i2));
                }
                in.swiggy.android.commonsui.analytics.d dVar = (in.swiggy.android.commonsui.analytics.d) this.l2.getF87262a();
                if (dVar != null) {
                    dVar.f32108h = observableArrayList.size();
                }
                D4();
            }
            String str3 = this.C0;
            if ((((str3 == null ? i2 : w4(str3)) != 0 && ((z2 && !z) || !(z || i4 == this.R))) ? 1 : i2) != 0) {
                String strG5 = g4(r3);
                if (linkedHashMap.containsKey(strG5)) {
                    this.C0 = strG5;
                    i5(strG5);
                    S4(strG5);
                    return;
                }
                return;
            }
            if (this.w2 <= 24 && X4(r3, this.C0)) {
                String strG6 = g4(r3);
                if (linkedHashMap.containsKey(strG6)) {
                    this.C0 = strG6;
                    i5(strG6);
                    S4(strG6);
                }
            }
        }
    }

    public final String f4() {
        IFeatureFlags iFeatureFlags = this.z;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        String value = iFeatureFlags.getValue("wp_dm_llm_curation_config");
        if (value == null) {
            value = "{\"enabled\":false,\"header_asset\":\"\",\"ai_disclaimer\":\"✨ Recommendations powered by Gemini\",\"ai_info_message\":\"On supported Android devices, Gemini Nano ranks these menu picks on your device. Your menu and taste profile are not sent to a cloud AI model. AI can occasionally miss the mark.\",\"max_suggestions\":8}";
        }
        in.swiggy.android.dodigitalmenu.curation.h.Companion.getClass();
        String string = StringsKt.u0(in.swiggy.android.dodigitalmenu.curation.g.a(value).f45880c).toString();
        return string.length() == 0 ? this.f46398h.getString(in.swiggy.dls.dodigitalmenu.f.dm_curated_ai_disclaimer) : string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f5() {
        p0 p0Var = (p0) this.D2.getValue();
        if (p0Var == null) {
            return;
        }
        boolean z = p0Var.f46475l != null;
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f fVarA = null;
        if (!this.S.isEmpty() || this.U) {
            Integer numValueOf = Integer.valueOf(in.swiggy.dls.dodigitalmenu.b.ic_sparkle_icon_ai);
            LinkedHashMap linkedHashMapI4 = i4();
            AnalyticsData analyticsDataA4 = a4(CurationAnalyticsSurface.SIDE_NAV);
            p0Var.f46475l = new in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b("dm_curated_for_you", "Just for you", null, numValueOf, null, 32);
            p0Var.n = linkedHashMapI4;
            p0Var.f46476m = analyticsDataA4;
            in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f fVar = p0Var.f46474k;
            p0Var.f46474k = fVar != null ? p0Var.V3(fVar) : null;
            in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b bVar = p0Var.f46475l;
            if (bVar != null) {
                p0Var.U3(kotlin.collections.z.c(bVar));
            }
        } else {
            in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b bVar2 = p0Var.f46475l;
            p0Var.f46475l = null;
            p0Var.f46476m = null;
            in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f fVar2 = p0Var.f46474k;
            if (bVar2 == null) {
                fVarA = fVar2;
            } else if (fVar2 != null) {
                List<in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d> list = fVar2.f83216a;
                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                for (in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d dVar : list) {
                    List list2 = dVar.f83214c;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list2) {
                        if (!Intrinsics.e(((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) obj).f83207a, bVar2.f83207a)) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList.add(in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d.a(dVar, arrayList2));
                }
                fVarA = in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f.a(fVar2, arrayList);
            }
            p0Var.f46474k = fVarA;
            if (!z) {
                return;
            }
        }
        String str = this.A0;
        if (str == null) {
            return;
        }
        in.swiggy.android.dodigitalmenu.manager.i iVar = in.swiggy.android.dodigitalmenu.manager.j.f45941a;
        in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.f(str));
    }

    public final String g4(String str) {
        CategoryParentTypeMapperData data;
        List<ParentType> parentTypes;
        Object obj;
        Object next;
        List<CategoryItem> categories;
        String id;
        CategoryParentTypeMapperEntity categoryParentTypeMapperEntity = this.C1;
        if (categoryParentTypeMapperEntity != null && (data = categoryParentTypeMapperEntity.getData()) != null && (parentTypes = data.getParentTypes()) != null) {
            Iterator<T> it = parentTypes.iterator();
            do {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((ParentType) next).getId(), str));
            ParentType parentType = (ParentType) next;
            if (parentType != null && (categories = parentType.getCategories()) != null) {
                for (Object obj2 : categories) {
                    CategoryItem categoryItem = (CategoryItem) obj2;
                    if (!Intrinsics.e(categoryItem.getId(), "dm_curated_for_you")) {
                        String info = categoryItem.getName().getInfo();
                        if (kotlin.text.x.q(info, "Just for you", true) || kotlin.text.x.q(info, "Curated menu", true)) {
                        }
                    }
                    obj = obj2;
                }
                CategoryItem categoryItem2 = (CategoryItem) obj;
                if (categoryItem2 != null && (id = categoryItem2.getId()) != null) {
                    return id;
                }
            }
        }
        return "dm_curated_for_you";
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void g5() {
        boolean z;
        if (!this.K.isEmpty() && !this.f2) {
            in.swiggy.android.dodigitalmenu.model.l lVar = (in.swiggy.android.dodigitalmenu.model.l) this.Q2.getValue();
            z = (lVar == null || !lVar.a()) && !this.m2.b;
        }
        this.q2.f(z);
    }

    public final String h4(String str) {
        Object failure;
        Object obj;
        RestaurantMenuConfig restaurantMenuConfig;
        str.getClass();
        if (StringsKt.T(this.n2) || StringsKt.T(this.o2)) {
            return str;
        }
        String str2 = this.p2;
        if (StringsKt.T(str2)) {
            str2 = m4().f46446c;
        }
        try {
            kotlin.k kVar = Result.b;
            String str3 = this.n2;
            String str4 = this.o2;
            l lVar = this.h3;
            boolean z = false;
            if (lVar != null && (restaurantMenuConfig = lVar.f46443k) != null) {
                z = restaurantMenuConfig.f65275f;
            }
            failure = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.h(str, str3, str4, z, str2);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA == null) {
            obj = failure;
        } else {
            q4().a("dm_pay_bill_deeplink_exception", kotlin.collections.p0.i(new Pair("dm_pay_bill_deeplink_exception", thA), new Pair("deeplink", str)));
            obj = str;
        }
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h5(String str) {
        String strA;
        MutableLiveData mutableLiveData;
        in.swiggy.android.dodigitalmenu.ui.state.a aVar;
        List list;
        h0 h0Var = (h0) this.B2.getValue();
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.d dVar = null;
        Object obj = null;
        dVar = null;
        dVar = null;
        dVar = null;
        if (h0Var != null && (mutableLiveData = h0Var.f46411h) != null && (aVar = (in.swiggy.android.dodigitalmenu.ui.state.a) mutableLiveData.getValue()) != null && (list = aVar.b) != null) {
            for (Object obj2 : list) {
                if (Intrinsics.e(((in.swiggy.android.tejas.feature.scenefloatingwidget.model.d) obj2).c(), str)) {
                    obj = obj2;
                    break;
                }
            }
            dVar = (in.swiggy.android.tejas.feature.scenefloatingwidget.model.d) obj;
        }
        if (dVar != null) {
            in.swiggy.android.dodigitalmenu.manager.i iVar = in.swiggy.android.dodigitalmenu.manager.j.f45941a;
            in.swiggy.android.tejas.feature.scenefloatingwidget.model.e eVarF = dVar.f();
            if (eVarF == null || (strA = eVarF.a()) == null) {
                strA = "";
            }
            in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.b(str, strA));
        }
    }

    public final LinkedHashMap i4() {
        in.swiggy.android.dodigitalmenu.model.c cVar;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVarC;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVarE;
        ScrollAnchorData scrollAnchorDataB;
        String scrollAnchorId;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : this.e1.entrySet()) {
            String str = (String) entry.getKey();
            List list = ((in.swiggy.android.dodigitalmenu.model.b) entry.getValue()).f45963a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!((in.swiggy.android.menu.category.b) it.next()).b().isEmpty()) {
                        in.swiggy.android.dodigitalmenu.model.g gVar = this.T1;
                        if (gVar != null && (cVar = (in.swiggy.android.dodigitalmenu.model.c) gVar.f45977a.get(str)) != null && (dVar = cVar.f45967a) != null && (cVarC = dVar.c()) != null && (aVarE = cVarC.e()) != null && (scrollAnchorDataB = aVarE.b()) != null && (scrollAnchorId = scrollAnchorDataB.getScrollAnchorId()) != null) {
                            linkedHashMap.put(str, scrollAnchorId);
                            break;
                        }
                        break;
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:94:0x0150 A[PHI: r2
  0x0150: PHI (r2v7 java.lang.String) = (r2v6 java.lang.String), (r2v12 java.lang.String) binds: [B:47:0x00af, B:71:0x0100] A[DONT_GENERATE, DONT_INLINE]] */
    public final void i5(String str) {
        String strF;
        Object next;
        Object next2;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVarB;
        in.swiggy.android.tejas.feature.menu.header.model.d dVarG;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        in.swiggy.android.tejas.feature.menu.header.model.d dVarG2;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA2;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVarC;
        in.swiggy.android.tejas.feature.menu.header.model.d dVarG3;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA3;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVarE;
        ScrollAnchorData scrollAnchorDataB;
        Object next3;
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.d dVarB;
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.c cVarE;
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.b bVarA;
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.c cVarE2;
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.b bVarA2;
        this.A1 = str;
        ObservableField observableField = this.s2;
        String strJ = null;
        if (str == null) {
            observableField.f(null);
            k5();
            return;
        }
        if (w4(str)) {
            observableField.f("Just for you");
            k5();
            return;
        }
        Iterator it = this.p0.iterator();
        do {
            if (!it.hasNext()) {
                strF = null;
                break;
            }
            List listH = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) it.next()).b().h();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listH) {
                if (obj instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            do {
                if (!it2.hasNext()) {
                    next3 = null;
                    break;
                } else {
                    next3 = it2.next();
                    cVarE2 = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) next3).b().e();
                }
            } while (!Intrinsics.e((cVarE2 == null || (bVarA2 = cVarE2.a()) == null) ? null : bVarA2.c(), str));
            in.swiggy.android.tejas.feature.menu.nestedCategory.model.e eVar = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) next3;
            strF = (eVar == null || (dVarB = eVar.b()) == null || (cVarE = dVarB.e()) == null || (bVarA = cVarE.a()) == null) ? null : bVarA.f();
        } while (strF == null);
        if (strF == null) {
            String strJ2 = (String) this.x1.get(str);
            if (strJ2 == null) {
                Iterator it3 = this.c0.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it3.next();
                        aVarE = ((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) next).c().e();
                    }
                } while (!Intrinsics.e((aVarE == null || (scrollAnchorDataB = aVarE.b()) == null) ? null : scrollAnchorDataB.getScrollAnchorId(), str));
                in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) next;
                strJ2 = (dVar == null || (cVarC = dVar.c()) == null || (dVarG3 = cVarC.g()) == null || (cVarA3 = dVarG3.a()) == null) ? null : cVarA3.j();
                if (strJ2 == null) {
                    Iterator it4 = this.p0.iterator();
                    do {
                        if (!it4.hasNext()) {
                            next2 = null;
                            break;
                        } else {
                            next2 = it4.next();
                            dVarG2 = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) next2).b().g();
                        }
                    } while (!Intrinsics.e((dVarG2 == null || (cVarA2 = dVarG2.a()) == null) ? null : cVarA2.d(), str));
                    in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) next2;
                    if (aVar != null && (cVarB = aVar.b()) != null && (dVarG = cVarB.g()) != null && (cVarA = dVarG.a()) != null) {
                        strJ = cVarA.j();
                    }
                } else {
                    strJ = strJ2;
                }
            } else {
                strJ = strJ2;
            }
        } else {
            strJ = strF;
        }
        observableField.f(strJ);
        k5();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        n4().f47371f = new u(this, 1);
        in.swiggy.android.dodigitalmenu.delegates.a aVar = this.G;
        if (aVar != null) {
            aVar.f45896a = new DoDigitalMenuViewModel$init$2(1, this, e0.class, "toggleSubcategorySection", "toggleSubcategorySection(Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;)V", 0);
        } else {
            Intrinsics.l("entityActionDelegate");
            throw null;
        }
    }

    public final void j4() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DoDigitalMenuViewModel$fetchTablePin$1(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    public final void j5(String str) {
        String info;
        CategoryParentTypeMapperData data;
        List<ParentType> parentTypes;
        Object next;
        NameInfo parentName;
        CategoryParentTypeMapperEntity categoryParentTypeMapperEntity = this.C1;
        if (categoryParentTypeMapperEntity == null || (data = categoryParentTypeMapperEntity.getData()) == null || (parentTypes = data.getParentTypes()) == null) {
            info = "";
        } else {
            Iterator<T> it = parentTypes.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((ParentType) next).getId(), str));
            ParentType parentType = (ParentType) next;
            if (parentType == null || (parentName = parentType.getParentName()) == null || (info = parentName.getInfo()) == null) {
                info = "";
            }
        }
        in.swiggy.android.dodigitalmenu.manager.i iVar = in.swiggy.android.dodigitalmenu.manager.j.f45941a;
        in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.b(str, info));
    }

    public final void k4(String str, String str2) {
        if (!((in.swiggy.android.repositories.saveablecontexts.f) u4()).T() || this.b2) {
            return;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new DoDigitalMenuViewModel$fireQrScanIfLoggedIn$$inlined$ioScope$1(this, str, str2, null), 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k5() {
        in.swiggy.android.widget_item_textbanner.d dVar;
        ObservableBoolean observableBoolean = this.v2;
        boolean z = observableBoolean.b;
        int i2 = this.w2;
        boolean z2 = false;
        int i3 = this.y2;
        int i4 = this.x2;
        if (!z ? i2 >= i4 + i3 : i2 >= i4 - i3) {
            z2 = true;
        }
        if (z != z2) {
            observableBoolean.f(z2);
            if (!z2 || (dVar = (in.swiggy.android.widget_item_textbanner.d) this.M2.getValue()) == null) {
                return;
            }
            dVar.n();
        }
    }

    public final String l4(String str) {
        Object next;
        Object next2;
        String str2;
        Object next3;
        String str3;
        String strG4 = g4(str);
        Map map = (Map) this.W1.get(str);
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            if (it.hasNext()) {
                next3 = it.next();
                if (it.hasNext()) {
                    int iIntValue = ((Number) ((Map.Entry) next3).getValue()).intValue();
                    do {
                        Object next4 = it.next();
                        int iIntValue2 = ((Number) ((Map.Entry) next4).getValue()).intValue();
                        if (iIntValue > iIntValue2) {
                            next3 = next4;
                            iIntValue = iIntValue2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next3 = null;
            }
            Map.Entry entry = (Map.Entry) next3;
            if (entry != null && (str3 = (String) entry.getKey()) != null) {
                return str3;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = this.g1;
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!Intrinsics.e((String) entry2.getKey(), strG4)) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                int iIntValue3 = ((Number) ((Map.Entry) next).getValue()).intValue();
                do {
                    Object next5 = it2.next();
                    int iIntValue4 = ((Number) ((Map.Entry) next5).getValue()).intValue();
                    if (iIntValue3 > iIntValue4) {
                        next = next5;
                        iIntValue3 = iIntValue4;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry3 = (Map.Entry) next;
        if (entry3 != null && (str2 = (String) entry3.getKey()) != null) {
            return str2;
        }
        Iterator it3 = linkedHashMap2.entrySet().iterator();
        if (it3.hasNext()) {
            next2 = it3.next();
            if (it3.hasNext()) {
                int iIntValue5 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                do {
                    Object next6 = it3.next();
                    int iIntValue6 = ((Number) ((Map.Entry) next6).getValue()).intValue();
                    if (iIntValue5 > iIntValue6) {
                        next2 = next6;
                        iIntValue5 = iIntValue6;
                    }
                } while (it3.hasNext());
            }
        } else {
            next2 = null;
        }
        Map.Entry entry4 = (Map.Entry) next2;
        if (entry4 != null) {
            return (String) entry4.getKey();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l5(String str) {
        v0 v0Var = (v0) this.J2.getValue();
        if (v0Var != null) {
            str.getClass();
            v0Var.f46504d = str;
            v0Var.R3();
        }
    }

    public final m m4() {
        m mVar = this.u;
        if (mVar != null) {
            return mVar;
        }
        Intrinsics.l("cartStateHolder");
        throw null;
    }

    public final in.swiggy.android.doutils.viewmodels.a n4() {
        in.swiggy.android.doutils.viewmodels.a aVar = this.x;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("dineoutErrorViewModel");
        throw null;
    }

    public final in.swiggy.android.dodigitalmenu.mapper.c o4() {
        in.swiggy.android.dodigitalmenu.mapper.c cVar = this.F;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("dishDataHolder");
        throw null;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        in.swiggy.android.docart.cart.d dVar = this.v;
        if (dVar == null) {
            Intrinsics.l("dineoutCartService");
            throw null;
        }
        dVar.removeOnDineoutCartChangedListener(this);
        in.swiggy.android.dodigitalmenu.delegates.a aVar = this.G;
        if (aVar == null) {
            Intrinsics.l("entityActionDelegate");
            throw null;
        }
        aVar.f45896a = null;
        super.onCleared();
        u1 u1Var = this.b3;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.Z.dispose();
        in.swiggy.android.dodigitalmenu.manager.j.f45941a = new in.swiggy.android.dodigitalmenu.manager.i();
    }

    public final in.swiggy.android.analytics.interfaces.a p4() {
        in.swiggy.android.analytics.interfaces.a aVar = this.y;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final in.swiggy.android.analytics.newrelic.b q4() {
        in.swiggy.android.analytics.newrelic.b bVar = this.C;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("newrelicUtils");
        throw null;
    }

    @Override // in.swiggy.android.facets.a
    public final void r(List list, View view, HashMap map, boolean z) {
        list.getClass();
        view.getClass();
        map.getClass();
    }

    public final HashMap r4() {
        HashMap map = new HashMap();
        map.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, this.n2);
        map.put("table_id", this.o2);
        map.put("parent_order_id", this.p2);
        return map;
    }

    public final in.swiggy.android.dodigitalmenu.curation.r s4() {
        in.swiggy.android.dodigitalmenu.curation.r rVar = this.E;
        if (rVar != null) {
            return rVar;
        }
        Intrinsics.l("tasteProfileUseCase");
        throw null;
    }

    public final String t4() {
        return this.i3;
    }

    public final in.swiggy.android.repositories.interfaces.a u4() {
        in.swiggy.android.repositories.interfaces.a aVar = this.r;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l(LogSubCategory.Action.USER);
        throw null;
    }

    public final boolean v4(String str) {
        in.swiggy.android.dodigitalmenu.model.b bVar = (in.swiggy.android.dodigitalmenu.model.b) this.e1.get(str);
        if (bVar == null) {
            return false;
        }
        List list = bVar.f45963a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((in.swiggy.android.menu.category.b) it.next()).b().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final boolean w4(String str) {
        CategoryParentTypeMapperData data;
        if (this.S.isEmpty() && !this.U) {
            return false;
        }
        if (!Intrinsics.e(str, "dm_curated_for_you")) {
            CategoryParentTypeMapperEntity categoryParentTypeMapperEntity = this.C1;
            List<ParentType> parentTypes = (categoryParentTypeMapperEntity == null || (data = categoryParentTypeMapperEntity.getData()) == null) ? null : data.getParentTypes();
            if (parentTypes == null) {
                parentTypes = EmptyList.f87280a;
            }
            ArrayList<CategoryItem> arrayList = new ArrayList();
            Iterator<T> it = parentTypes.iterator();
            while (it.hasNext()) {
                kotlin.collections.f0.u(((ParentType) it.next()).getCategories(), arrayList);
            }
            if (arrayList.isEmpty()) {
                return false;
            }
            for (CategoryItem categoryItem : arrayList) {
                if (Intrinsics.e(categoryItem.getId(), str)) {
                    String info = categoryItem.getName().getInfo();
                    if (kotlin.text.x.q(info, "Just for you", true) || kotlin.text.x.q(info, "Curated menu", true)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean x4() {
        RestaurantMenuConfig restaurantMenuConfig;
        l lVar = this.h3;
        if (lVar == null || (restaurantMenuConfig = lVar.f46443k) == null) {
            return false;
        }
        return restaurantMenuConfig.f65274e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean y4() {
        String str;
        String str2;
        RestaurantMenuConfig restaurantMenuConfig;
        l lVar = this.h3;
        if (!((lVar == null || (restaurantMenuConfig = lVar.f46443k) == null) ? false : restaurantMenuConfig.f65275f) || x4()) {
            return A4();
        }
        if (!((in.swiggy.android.repositories.saveablecontexts.f) u4()).T()) {
            K4();
            return false;
        }
        if (this.X) {
            return true;
        }
        in.swiggy.android.dodigitalmenu.model.response.d dVar = (in.swiggy.android.dodigitalmenu.model.response.d) this.d3.getValue();
        TablePinData$PinStatus tablePinData$PinStatus = dVar != null ? dVar.f46021a : null;
        int i2 = tablePinData$PinStatus == null ? -1 : a0.f46377a[tablePinData$PinStatus.ordinal()];
        String str3 = "";
        if (i2 == 4) {
            this.W = false;
            if (dVar == null || (str = dVar.b) == null) {
                str = "";
            }
            if (dVar != null && (str2 = dVar.f46023d) != null) {
                str3 = str2;
            }
            DigitalMenuAction$TablePinAction$PinState digitalMenuAction$TablePinAction$PinState = DigitalMenuAction$TablePinAction$PinState.ENTER_PIN;
            in.swiggy.android.dodigitalmenu.manager.i iVar = in.swiggy.android.dodigitalmenu.manager.j.f45941a;
            in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.h(str, str3, digitalMenuAction$TablePinAction$PinState));
            return false;
        }
        if (i2 == 5) {
            if (StringsKt.T(dVar.f46025f)) {
                j4();
                return false;
            }
            Y4(dVar.f46025f, false);
            return false;
        }
        String str4 = dVar != null ? dVar.b : null;
        if (str4 == null || StringsKt.T(str4)) {
            j4();
            return false;
        }
        String str5 = dVar != null ? dVar.b : null;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = dVar != null ? dVar.f46023d : null;
        str3 = str6 != null ? str6 : "";
        DigitalMenuAction$TablePinAction$PinState digitalMenuAction$TablePinAction$PinState2 = DigitalMenuAction$TablePinAction$PinState.ENTER_PIN;
        in.swiggy.android.dodigitalmenu.manager.i iVar2 = in.swiggy.android.dodigitalmenu.manager.j.f45941a;
        in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.h(str5, str3, digitalMenuAction$TablePinAction$PinState2));
        return false;
    }

    public final boolean z4(String str) {
        CategoryType categoryTypeD;
        Object next;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVarC;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVarE;
        ScrollAnchorData scrollAnchorDataB;
        str.getClass();
        if (w4(str)) {
            return false;
        }
        Iterator it = this.c0.iterator();
        do {
            categoryTypeD = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            aVarE = ((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) next).c().e();
        } while (!Intrinsics.e((aVarE == null || (scrollAnchorDataB = aVarE.b()) == null) ? null : scrollAnchorDataB.getScrollAnchorId(), str));
        in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) next;
        if (dVar != null && (cVarC = dVar.c()) != null) {
            categoryTypeD = cVarC.d();
        }
        return Intrinsics.e(categoryTypeD, CategoryType.CATEGORY_TYPE_RECOMMENDED.INSTANCE);
    }
}
