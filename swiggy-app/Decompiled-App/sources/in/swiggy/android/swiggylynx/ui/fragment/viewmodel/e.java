package in.swiggy.android.swiggylynx.ui.fragment.viewmodel;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.camera.camera2.internal.compat.workaround.f;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import com.facebook.appevents.j;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.swiggylynx.plugin.cart.h;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.WhitelistedDeeplinkDomainConfig;
import in.swiggy.android.swiggylynx.ui.fragment.LynxTransactionType;
import in.swiggy.android.swiggylynx.ui.fragment.eventhandler.g;
import in.swiggy.android.swiggylynx.ui.fragment.o;
import in.swiggy.android.swiggylynx.ui.z;
import in.swiggy.android.swiggylynx.utils.IllegalHostException;
import io.reactivex.internal.operators.flowable.f0;
import io.reactivex.internal.operators.flowable.m0;
import io.reactivex.s;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptySet;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.serialization.json.r;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends ViewModel {

    @NotNull
    public static final c Companion = new c();
    public final Lazy A;
    public final f B;
    public final Lazy C;
    public Integer D;
    public final io.reactivex.disposables.a E;
    public final io.reactivex.disposables.a F;
    public Set G;
    public final ObservableField H;
    public final ObservableField I;
    public final ObservableField J;
    public final ObservableInt K;
    public IFeatureFlags L;
    public final Lazy M;
    public final r N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.swiggylynx.headers.b f65993a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f65994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f65995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f65996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dineout.entityTile.ui.f f65997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f65998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.net.cronet.okhttptransport.b f65999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.base.a f66000i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f66001j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f66002k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f66003l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f66004m;
    public final Stack n;
    public final MutableLiveData o;
    public final MutableLiveData p;
    public final ObservableField q;
    public final ObservableInt r;
    public final io.reactivex.android.schedulers.e s;
    public final s t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public e(in.swiggy.android.swiggylynx.headers.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar2, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.koordinates.compass.core.b bVar3, in.swiggy.android.mxn.feature.dineout.entityTile.ui.f fVar, in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a aVar, k kVar, com.google.net.cronet.okhttptransport.b bVar4, in.swiggy.android.swiggylocation.base.a aVar2) {
        bVar.getClass();
        sharedPreferences.getClass();
        bVar2.getClass();
        cVar.getClass();
        bVar3.getClass();
        aVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        this.f65993a = bVar;
        this.b = sharedPreferences;
        this.f65994c = bVar2;
        this.f65995d = cVar;
        this.f65996e = bVar3;
        this.f65997f = fVar;
        this.f65998g = kVar;
        this.f65999h = bVar4;
        this.f66000i = aVar2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f66003l = mutableLiveData;
        this.f66004m = mutableLiveData;
        this.n = new Stack();
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.o = mutableLiveData2;
        this.p = mutableLiveData2;
        this.q = new ObservableField(8);
        final int i2 = 0;
        this.r = new ObservableInt(0);
        this.s = io.reactivex.android.schedulers.b.a();
        s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.t = sVar;
        final int i3 = 1;
        this.u = true;
        this.w = true;
        this.A = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.swiggylynx.ui.fragment.viewmodel.a
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                e eVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.koordinates.compass.core.b bVar5 = eVar.f65996e;
                        k kVar2 = eVar.f65998g;
                        in.swiggy.android.repositories.interfaces.a aVar3 = eVar.f66001j;
                        if (aVar3 != null) {
                            return new in.swiggy.android.swiggylynx.utils.k(bVar5, kVar2, aVar3, ViewModelKt.getViewModelScope(eVar), eVar.f66000i);
                        }
                        Intrinsics.l(LogSubCategory.Action.USER);
                        throw null;
                    case 1:
                        in.swiggy.android.repositories.interfaces.a aVar4 = eVar.f66001j;
                        if (aVar4 != null) {
                            return new in.swiggy.android.swiggylynx.utils.s(aVar4, eVar.E, eVar.f65997f);
                        }
                        Intrinsics.l(LogSubCategory.Action.USER);
                        throw null;
                    default:
                        try {
                            IFeatureFlags iFeatureFlags = eVar.L;
                            if (iFeatureFlags == null) {
                                Intrinsics.l("featureFlags");
                                throw null;
                            }
                            String value = iFeatureFlags.getValue("whitelisted_deeplink_domains_allowed_in_app");
                            if (value == null) {
                                value = "{ \"whitelistedDomains\": [\"swiggy.com\", \"swig.gy\", \"d1.swiggyops.de\", \"u4.swiggyops.de\", \"staging-stores.swiggyops.de\", \"sf.swiggyops.de\", \"gifting-ui-ui-cont.uat.singapore.swig.gy\", \"ofo-service.u4.singapore.swig.gy\", \"social-ofo-mweb.sf.singapore.swig.gy\", \"social-ofo-mweb.u4.singapore.swig.gy\", \"social-ofo-mweb.uat.singapore.swig.gy\", \"nyee-mweb.uat.singapore.swig.gy\", \"staging.swiggy.com\", \"reviews.swiggy.com\", \"swiggy.scenes.social\", \"portal.stg.swiggyops.de\", \"sw-moments-new-onboard-loader-mweb.u4.singapore.swig.gy\", \"swiggy.cloud\", \"sw-moments-gifter-flow-mweb.u4.singapore.swig.gy\", \"surveymonkey.com\", \"dineout.co.in\", \"instamart.in\", \"joinplayroom.com\"],\"isFeatureEnabledV2\":\"false\" }";
                            }
                            kotlinx.serialization.json.a aVar5 = kotlinx.serialization.json.b.f88604d;
                            aVar5.getClass();
                            return (WhitelistedDeeplinkDomainConfig) aVar5.b(value, WhitelistedDeeplinkDomainConfig.INSTANCE.serializer());
                        } catch (Exception unused) {
                            kotlinx.serialization.json.a aVar6 = kotlinx.serialization.json.b.f88604d;
                            aVar6.getClass();
                            return (WhitelistedDeeplinkDomainConfig) aVar6.b("{ \"whitelistedDomains\": [\"swiggy.com\", \"swig.gy\", \"d1.swiggyops.de\", \"u4.swiggyops.de\", \"staging-stores.swiggyops.de\", \"sf.swiggyops.de\", \"gifting-ui-ui-cont.uat.singapore.swig.gy\", \"ofo-service.u4.singapore.swig.gy\", \"social-ofo-mweb.sf.singapore.swig.gy\", \"social-ofo-mweb.u4.singapore.swig.gy\", \"social-ofo-mweb.uat.singapore.swig.gy\", \"nyee-mweb.uat.singapore.swig.gy\", \"staging.swiggy.com\", \"reviews.swiggy.com\", \"swiggy.scenes.social\", \"portal.stg.swiggyops.de\", \"sw-moments-new-onboard-loader-mweb.u4.singapore.swig.gy\", \"swiggy.cloud\", \"sw-moments-gifter-flow-mweb.u4.singapore.swig.gy\", \"surveymonkey.com\", \"dineout.co.in\", \"instamart.in\", \"joinplayroom.com\"],\"isFeatureEnabledV2\":\"false\" }", WhitelistedDeeplinkDomainConfig.INSTANCE.serializer());
                        }
                }
            }
        });
        this.B = new f();
        this.C = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.swiggylynx.ui.fragment.viewmodel.a
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                e eVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.koordinates.compass.core.b bVar5 = eVar.f65996e;
                        k kVar2 = eVar.f65998g;
                        in.swiggy.android.repositories.interfaces.a aVar3 = eVar.f66001j;
                        if (aVar3 != null) {
                            return new in.swiggy.android.swiggylynx.utils.k(bVar5, kVar2, aVar3, ViewModelKt.getViewModelScope(eVar), eVar.f66000i);
                        }
                        Intrinsics.l(LogSubCategory.Action.USER);
                        throw null;
                    case 1:
                        in.swiggy.android.repositories.interfaces.a aVar4 = eVar.f66001j;
                        if (aVar4 != null) {
                            return new in.swiggy.android.swiggylynx.utils.s(aVar4, eVar.E, eVar.f65997f);
                        }
                        Intrinsics.l(LogSubCategory.Action.USER);
                        throw null;
                    default:
                        try {
                            IFeatureFlags iFeatureFlags = eVar.L;
                            if (iFeatureFlags == null) {
                                Intrinsics.l("featureFlags");
                                throw null;
                            }
                            String value = iFeatureFlags.getValue("whitelisted_deeplink_domains_allowed_in_app");
                            if (value == null) {
                                value = "{ \"whitelistedDomains\": [\"swiggy.com\", \"swig.gy\", \"d1.swiggyops.de\", \"u4.swiggyops.de\", \"staging-stores.swiggyops.de\", \"sf.swiggyops.de\", \"gifting-ui-ui-cont.uat.singapore.swig.gy\", \"ofo-service.u4.singapore.swig.gy\", \"social-ofo-mweb.sf.singapore.swig.gy\", \"social-ofo-mweb.u4.singapore.swig.gy\", \"social-ofo-mweb.uat.singapore.swig.gy\", \"nyee-mweb.uat.singapore.swig.gy\", \"staging.swiggy.com\", \"reviews.swiggy.com\", \"swiggy.scenes.social\", \"portal.stg.swiggyops.de\", \"sw-moments-new-onboard-loader-mweb.u4.singapore.swig.gy\", \"swiggy.cloud\", \"sw-moments-gifter-flow-mweb.u4.singapore.swig.gy\", \"surveymonkey.com\", \"dineout.co.in\", \"instamart.in\", \"joinplayroom.com\"],\"isFeatureEnabledV2\":\"false\" }";
                            }
                            kotlinx.serialization.json.a aVar5 = kotlinx.serialization.json.b.f88604d;
                            aVar5.getClass();
                            return (WhitelistedDeeplinkDomainConfig) aVar5.b(value, WhitelistedDeeplinkDomainConfig.INSTANCE.serializer());
                        } catch (Exception unused) {
                            kotlinx.serialization.json.a aVar6 = kotlinx.serialization.json.b.f88604d;
                            aVar6.getClass();
                            return (WhitelistedDeeplinkDomainConfig) aVar6.b("{ \"whitelistedDomains\": [\"swiggy.com\", \"swig.gy\", \"d1.swiggyops.de\", \"u4.swiggyops.de\", \"staging-stores.swiggyops.de\", \"sf.swiggyops.de\", \"gifting-ui-ui-cont.uat.singapore.swig.gy\", \"ofo-service.u4.singapore.swig.gy\", \"social-ofo-mweb.sf.singapore.swig.gy\", \"social-ofo-mweb.u4.singapore.swig.gy\", \"social-ofo-mweb.uat.singapore.swig.gy\", \"nyee-mweb.uat.singapore.swig.gy\", \"staging.swiggy.com\", \"reviews.swiggy.com\", \"swiggy.scenes.social\", \"portal.stg.swiggyops.de\", \"sw-moments-new-onboard-loader-mweb.u4.singapore.swig.gy\", \"swiggy.cloud\", \"sw-moments-gifter-flow-mweb.u4.singapore.swig.gy\", \"surveymonkey.com\", \"dineout.co.in\", \"instamart.in\", \"joinplayroom.com\"],\"isFeatureEnabledV2\":\"false\" }", WhitelistedDeeplinkDomainConfig.INSTANCE.serializer());
                        }
                }
            }
        });
        this.E = new io.reactivex.disposables.a();
        this.F = new io.reactivex.disposables.a();
        this.G = EmptySet.f87282a;
        this.H = new ObservableField();
        this.I = new ObservableField();
        this.J = new ObservableField();
        Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().z();
        numZ.getClass();
        this.K = new ObservableInt(numZ.intValue());
        final int i4 = 2;
        this.M = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.swiggylynx.ui.fragment.viewmodel.a
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                e eVar = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.koordinates.compass.core.b bVar5 = eVar.f65996e;
                        k kVar2 = eVar.f65998g;
                        in.swiggy.android.repositories.interfaces.a aVar3 = eVar.f66001j;
                        if (aVar3 != null) {
                            return new in.swiggy.android.swiggylynx.utils.k(bVar5, kVar2, aVar3, ViewModelKt.getViewModelScope(eVar), eVar.f66000i);
                        }
                        Intrinsics.l(LogSubCategory.Action.USER);
                        throw null;
                    case 1:
                        in.swiggy.android.repositories.interfaces.a aVar4 = eVar.f66001j;
                        if (aVar4 != null) {
                            return new in.swiggy.android.swiggylynx.utils.s(aVar4, eVar.E, eVar.f65997f);
                        }
                        Intrinsics.l(LogSubCategory.Action.USER);
                        throw null;
                    default:
                        try {
                            IFeatureFlags iFeatureFlags = eVar.L;
                            if (iFeatureFlags == null) {
                                Intrinsics.l("featureFlags");
                                throw null;
                            }
                            String value = iFeatureFlags.getValue("whitelisted_deeplink_domains_allowed_in_app");
                            if (value == null) {
                                value = "{ \"whitelistedDomains\": [\"swiggy.com\", \"swig.gy\", \"d1.swiggyops.de\", \"u4.swiggyops.de\", \"staging-stores.swiggyops.de\", \"sf.swiggyops.de\", \"gifting-ui-ui-cont.uat.singapore.swig.gy\", \"ofo-service.u4.singapore.swig.gy\", \"social-ofo-mweb.sf.singapore.swig.gy\", \"social-ofo-mweb.u4.singapore.swig.gy\", \"social-ofo-mweb.uat.singapore.swig.gy\", \"nyee-mweb.uat.singapore.swig.gy\", \"staging.swiggy.com\", \"reviews.swiggy.com\", \"swiggy.scenes.social\", \"portal.stg.swiggyops.de\", \"sw-moments-new-onboard-loader-mweb.u4.singapore.swig.gy\", \"swiggy.cloud\", \"sw-moments-gifter-flow-mweb.u4.singapore.swig.gy\", \"surveymonkey.com\", \"dineout.co.in\", \"instamart.in\", \"joinplayroom.com\"],\"isFeatureEnabledV2\":\"false\" }";
                            }
                            kotlinx.serialization.json.a aVar5 = kotlinx.serialization.json.b.f88604d;
                            aVar5.getClass();
                            return (WhitelistedDeeplinkDomainConfig) aVar5.b(value, WhitelistedDeeplinkDomainConfig.INSTANCE.serializer());
                        } catch (Exception unused) {
                            kotlinx.serialization.json.a aVar6 = kotlinx.serialization.json.b.f88604d;
                            aVar6.getClass();
                            return (WhitelistedDeeplinkDomainConfig) aVar6.b("{ \"whitelistedDomains\": [\"swiggy.com\", \"swig.gy\", \"d1.swiggyops.de\", \"u4.swiggyops.de\", \"staging-stores.swiggyops.de\", \"sf.swiggyops.de\", \"gifting-ui-ui-cont.uat.singapore.swig.gy\", \"ofo-service.u4.singapore.swig.gy\", \"social-ofo-mweb.sf.singapore.swig.gy\", \"social-ofo-mweb.u4.singapore.swig.gy\", \"social-ofo-mweb.uat.singapore.swig.gy\", \"nyee-mweb.uat.singapore.swig.gy\", \"staging.swiggy.com\", \"reviews.swiggy.com\", \"swiggy.scenes.social\", \"portal.stg.swiggyops.de\", \"sw-moments-new-onboard-loader-mweb.u4.singapore.swig.gy\", \"swiggy.cloud\", \"sw-moments-gifter-flow-mweb.u4.singapore.swig.gy\", \"surveymonkey.com\", \"dineout.co.in\", \"instamart.in\", \"joinplayroom.com\"],\"isFeatureEnabledV2\":\"false\" }", WhitelistedDeeplinkDomainConfig.INSTANCE.serializer());
                        }
                }
            }
        });
        this.N = kotlinx.serialization.json.s.a(new h(14));
    }

    public final ObservableField J3() {
        return this.J;
    }

    public final void K1(boolean z) {
        this.q.f(Integer.valueOf((!z || (Y3() && this.y)) ? 8 : 0));
    }

    public final ObservableField K3() {
        return this.q;
    }

    public final in.swiggy.android.commons.utils.contextservice.c L3() {
        return this.f65995d;
    }

    public final io.reactivex.disposables.a M3() {
        return this.F;
    }

    public final String N3(String str, String str2) {
        com.google.net.cronet.okhttptransport.b bVar = this.f65999h;
        in.swiggy.android.crosspollination.a aVarB = bVar.B();
        Long lValueOf = aVarB != null ? Long.valueOf(aVarB.b) : null;
        in.swiggy.android.crosspollination.a aVarL = bVar.l();
        return this.N.d(in.swiggy.android.crosspollination.model.c.Companion.serializer(), new in.swiggy.android.crosspollination.model.c(str, str2, lValueOf, aVarL != null ? Long.valueOf(aVarL.b) : null));
    }

    public final MutableLiveData O3() {
        return this.f66004m;
    }

    public final Integer P3() {
        return this.D;
    }

    public final MutableLiveData Q3() {
        return this.p;
    }

    public final ObservableInt R3() {
        return this.r;
    }

    public final SharedPreferences S3() {
        return this.b;
    }

    public final ObservableField T3() {
        return this.H;
    }

    public final ObservableField U3() {
        return this.I;
    }

    public final WhitelistedDeeplinkDomainConfig V3() {
        return (WhitelistedDeeplinkDomainConfig) this.M.getF87262a();
    }

    public final in.swiggy.android.repositories.interfaces.b W3() {
        return this.f65994c;
    }

    public final boolean X3() {
        Stack stack = this.n;
        if (!j.D(1, Integer.valueOf(stack.size()))) {
            return false;
        }
        this.o.setValue(new o(((in.swiggy.android.swiggylynx.ui.fragment.r) stack.pop()).f65987e == LynxTransactionType.ADD));
        return true;
    }

    public final boolean Y3() {
        IFeatureFlags iFeatureFlags = this.L;
        if (iFeatureFlags != null) {
            return in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.o(iFeatureFlags, this.f65994c);
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final boolean Z3() {
        return this.y;
    }

    public final f a4() {
        return this.B;
    }

    public final boolean b4() {
        return this.f66002k;
    }

    public final void c4(LynxData lynxData, String str, String str2, String str3) {
        this.f66003l.setValue(new l(new in.swiggy.android.swiggylynx.ui.fragment.eventhandler.c(new androidx.activity.compose.c(this, lynxData, str, str2, str3, 11))));
    }

    public final void d4() {
        this.f66003l.setValue(new l(g.f65969a));
    }

    public final void e4(String str, boolean z, Map map, boolean z2, String str2) {
        Map mapC;
        String name;
        str.getClass();
        map.getClass();
        String strA = k.a.A(str);
        if (strA.equals("invalid")) {
            if (Companion.getClass().isAnonymousClass()) {
                name = c.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = c.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, new IllegalHostException(str));
        }
        List list = V3().f65939a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (x.p(strA, (String) obj, false)) {
                arrayList.add(obj);
            }
        }
        Stack stack = this.n;
        Map mapC2 = stack.isEmpty() ? p0.c() : ((in.swiggy.android.swiggylynx.ui.fragment.r) stack.peek()).f65985c;
        if (arrayList.isEmpty() || strA.equals("invalid")) {
            mapC = p0.c();
        } else {
            z zVar = SwiggyLynxWebView.Companion;
            LinkedHashMap linkedHashMapK = p0.k(mapC2, map);
            zVar.getClass();
            mapC = z.a(linkedHashMapK);
        }
        Map map2 = mapC;
        String strValueOf = map2.containsKey("x-web-checkout-flow") ? String.valueOf(map2.get("x-web-checkout-flow")) : "";
        LynxTransactionType lynxTransactionType = z2 ? LynxTransactionType.ADD : LynxTransactionType.REPLACE;
        in.swiggy.android.swiggylynx.ui.fragment.r rVar = new in.swiggy.android.swiggylynx.ui.fragment.r(str, strValueOf, map2, z, lynxTransactionType, str2);
        int i2 = d.f65992a[lynxTransactionType.ordinal()];
        if (i2 == 1) {
        } else if (i2 != 2) {
            p.j();
            return;
        } else {
            stack.pop();
        }
        this.o.setValue(new in.swiggy.android.swiggylynx.ui.fragment.p(rVar));
    }

    public final void f4(LynxData lynxData, boolean z, String str) {
        lynxData.getClass();
        this.f66003l.setValue(new l(new in.swiggy.android.swiggylynx.ui.fragment.eventhandler.b(new androidx.navigation.internal.f(this, p0.s(lynxData.getAddDefaultHeaders() ? p0.k(lynxData.getHeaders(), in.swiggy.android.swiggylynx.headers.b.a(this.f65993a, str, null, null, 6)) : lynxData.getHeaders()), lynxData, z, lynxData.getUrl(), 5))));
    }

    public final void g4(boolean z) {
        this.w = z;
    }

    public final void h4(Integer num) {
        if (this.D == null) {
            this.D = num;
        }
    }

    public final void i4(boolean z) {
        this.y = z;
    }

    public final void init() {
        Lazy lazy = this.A;
        io.reactivex.processors.a aVar = ((in.swiggy.android.swiggylynx.utils.k) lazy.getF87262a()).f66073h;
        s sVar = this.t;
        m0 m0VarP = aVar.p(sVar);
        io.reactivex.android.schedulers.e eVar = this.s;
        io.reactivex.disposables.b[] bVarArr = {new f0(m0VarP.i(eVar), 2).l(new in.swiggy.android.searchpagecommons.l(new b(this, 1), 16), new in.swiggy.android.perfkit.perfprofiling.network.a(14, new h(15)))};
        io.reactivex.disposables.a aVar2 = this.E;
        aVar2.d(bVarArr);
        ((in.swiggy.android.swiggylynx.utils.k) lazy.getF87262a()).a();
        aVar2.d(((in.swiggy.android.swiggylynx.utils.k) lazy.getF87262a()).f66075j.p(sVar).i(eVar).l(new in.swiggy.android.searchpagecommons.l(new b(this, 0), 15), new in.swiggy.android.perfkit.perfprofiling.network.a(13, new h(13))));
        Lazy lazy2 = this.C;
        aVar2.d(((in.swiggy.android.swiggylynx.utils.s) lazy2.getF87262a()).f66097e.p(sVar).i(eVar).l(new in.swiggy.android.searchpagecommons.l(new b(this, 2), 14), new in.swiggy.android.perfkit.perfprofiling.network.a(12, new h(12))));
        in.swiggy.android.swiggylynx.utils.s sVar2 = (in.swiggy.android.swiggylynx.utils.s) lazy2.getF87262a();
        io.reactivex.disposables.a aVar3 = sVar2.b;
        io.reactivex.processors.c cVar = ((in.swiggy.android.repositories.saveablecontexts.f) sVar2.f66094a).O;
        sVar2.f66095c.getClass();
        s sVar3 = io.reactivex.schedulers.f.f86927c;
        sVar3.getClass();
        aVar3.d(cVar.p(sVar3).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.searchpagecommons.l(new in.swiggy.android.nux.login.b(sVar2, 29), 18), new in.swiggy.android.perfkit.perfprofiling.network.a(15, new h(18))));
    }

    public final void j4(boolean z) {
        this.u = z;
        if (z) {
            return;
        }
        this.x = false;
    }

    public final void k4(boolean z) {
        this.z = z;
    }

    public final void l4(String str, String str2) {
        str.getClass();
        this.I.f(str);
        this.J.f(str2);
    }

    public final void m4(boolean z) {
        this.f66002k = z;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x0154  */
    /* JADX WARN: Code duplicated, block: B:93:0x0158  */
    public final boolean n4(LynxData lynxData, boolean z, String str, String str2) {
        boolean zE;
        String strT;
        List<String> listPathSegments;
        String host;
        String path = Uri.parse(str2).getPath();
        String path2 = Uri.parse(lynxData.getUrl()).getPath();
        String strSubstring = "";
        if (str == null) {
            str = "";
        }
        String path3 = Uri.parse(str).getPath();
        if (this.y && Y3() && !this.B.f1037a) {
            zE = Intrinsics.e(path, path2);
        } else {
            zE = Intrinsics.e(path, path2) && Intrinsics.e(path, path3);
        }
        if (!lynxData.getForceRefresh()) {
            if (zE) {
                if (!this.v && !this.x) {
                    return false;
                }
            } else if (!z) {
                if (str2.length() != 0) {
                    if (x.x(str2, "swiggy://", false)) {
                        strT = x.t(str2, "swiggy://", "https://www.swiggy.com/", false);
                    } else if (x.x(str2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                        strT = x.t(str2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                    } else if (x.x(str2, "toing://", false)) {
                        strT = x.t(str2, "toing://", "https://www.swiggy.com/", false);
                    } else {
                        strT = x.x(str2, "instamart://", false) ? x.t(str2, "instamart://", "https://www.swiggy.com/", false) : str2;
                    }
                    HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                    if (x.x(str2, "swiggy://", false) || x.x(str2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str2, "instamart://", false) || x.x(str2, "swiggydiners://", false) || x.x(str2, "toing://", false)) {
                        try {
                            int length = str2.length();
                            int iQ = StringsKt.Q(str2, ':', 0, 6);
                            int i2 = iQ + 2;
                            if (length > i2 && str2.charAt(iQ + 1) == '/' && str2.charAt(i2) == '/') {
                                int i3 = iQ + 3;
                                int i4 = i3;
                                while (i4 < length) {
                                    char cCharAt = str2.charAt(i4);
                                    if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                        break;
                                    }
                                    i4++;
                                }
                                strSubstring = str2.substring(i3, i4);
                            }
                        } catch (Exception unused) {
                        }
                    } else if (httpUrlV != null && (host = httpUrlV.getHost()) != null) {
                        strSubstring = host;
                    }
                    if (httpUrlV != null) {
                        httpUrlV.query();
                    }
                    ArrayList arrayListL = (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) ? a0.l(RemoteSettings.FORWARD_SLASH_STRING) : new ArrayList(listPathSegments);
                    if (httpUrlV != null) {
                        httpUrlV.encodedPath();
                    }
                    if ((com.bumptech.glide.d.a0(strSubstring) || !strSubstring.equals("stores")) && (arrayListL.size() < 1 || (!StringsKt.K((CharSequence) arrayListL.get(0), "stores", false) && !StringsKt.K((CharSequence) arrayListL.get(0), "genie", false)))) {
                        if (!this.v) {
                            return false;
                        }
                    }
                } else if (!this.v) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.E.dispose();
        this.F.dispose();
    }
}
