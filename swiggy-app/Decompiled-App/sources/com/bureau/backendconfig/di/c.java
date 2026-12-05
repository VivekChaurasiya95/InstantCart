package com.bureau.backendconfig.di;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.bureau.base.Environment;
import com.bureau.network.RetroFitInstance;
import dagger.internal.e;
import defpackage.z0;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.compass.reverseGeocode.d;
import in.swiggy.android.compass.reverseGeocode.q;
import in.swiggy.android.dagger.b5;
import in.swiggy.android.dagger.c1;
import in.swiggy.android.dagger.c5;
import in.swiggy.android.dagger.e2;
import in.swiggy.android.dagger.g1;
import in.swiggy.android.dagger.g6;
import in.swiggy.android.dagger.j5;
import in.swiggy.android.dagger.k4;
import in.swiggy.android.dagger.m3;
import in.swiggy.android.dagger.m5;
import in.swiggy.android.dagger.o3;
import in.swiggy.android.dagger.p4;
import in.swiggy.android.dagger.r;
import in.swiggy.android.dagger.s;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.dagger.y0;
import in.swiggy.android.dagger.y4;
import in.swiggy.android.dodigitalmenu.viewmodel.s0;
import in.swiggy.android.feature.rating.sampling.ui.RatingSampleHalfCardFragment;
import in.swiggy.android.instamart.repository.i;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.f;
import in.swiggy.android.tejas.feature.appBlocking.api.IClonedAppWhiteListApi;
import in.swiggy.android.tejas.feature.appBlocking.api.IClonedAppWhitelistJsonApi;
import org.bouncycastle.crypto.params.Argon2Parameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15661a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f15662c;

    public /* synthetic */ c(int i2, Object obj, Object obj2) {
        this.f15661a = i2;
        this.b = obj;
        this.f15662c = obj2;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f15661a;
        int i3 = 6;
        Object obj = this.f15662c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Environment environment = (Environment) ((dagger.internal.c) obj).f27364a;
                ((b) obj2).getClass();
                environment.getClass();
                Object objCreate = RetroFitInstance.INSTANCE.getRetrofitInstance(environment == Environment.ENV_PRODUCTION ? "https://dia.bureau.id" : "https://dia.stg.bureau.id").create(com.bureau.backendconfig.network.a.class);
                objCreate.getClass();
                return (com.bureau.backendconfig.network.a) objCreate;
            case 1:
                w1 w1Var = (w1) obj2;
                in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                w1 w1Var2 = (w1) ((s) obj).b;
                Retrofit retrofit = (Retrofit) w1Var2.o3.get();
                retrofit.getClass();
                d dVar = (d) retrofit.create(d.class);
                com.facebook.appevents.internal.e.i(dVar);
                in.swiggy.address.v5.e eVar = new in.swiggy.address.v5.e(bVar, new q(dVar), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), dagger.internal.b.a(w1Var.o), new in.swiggy.android.tejas.feature.address.v2.usecase.c(w1Var2.d()), (IFeatureFlags) w1Var.f40463h.get());
                eVar.z = dagger.internal.b.a(w1Var2.f40459d);
                return eVar;
            case 2:
                g1 g1Var = (g1) obj;
                w1 w1Var3 = (w1) obj2;
                return in.swiggy.android.dagger.gifting.a.h((in.swiggy.android.giftingCart.d) g1Var.C0.get(), (k) w1Var3.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get(), (j) w1Var3.K7.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (SharedPreferences) w1Var3.f40459d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get());
            case 3:
                w1 w1Var4 = (w1) obj2;
                in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e eVar2 = new in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e((in.swiggy.android.swiggylynx.headers.b) w1Var4.c0.get(), (SharedPreferences) w1Var4.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var4.f40466k.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get(), (in.swiggy.koordinates.compass.core.b) w1Var4.v.get(), new f(i3), (in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a) w1Var4.J7.get(), (k) w1Var4.r.get(), w1Var4.k(), (in.swiggy.android.swiggylocation.base.a) w1Var4.f40468m.get());
                w1 w1Var5 = ((r) obj).b;
                eVar2.f66001j = (in.swiggy.android.repositories.interfaces.a) w1Var5.o.get();
                eVar2.L = (IFeatureFlags) w1Var5.f40463h.get();
                return eVar2;
            case 4:
                w1 w1Var6 = (w1) ((s) obj).b;
                return new in.swiggy.android.couponlessoffers.viewmodel.a(new in.swiggy.android.accounts.fragmentservices.impl.e((i) w1Var6.y2.get(), (j) w1Var6.K7.get(), (k) w1Var6.r.get()), (in.swiggy.android.analytics.interfaces.a) ((w1) obj2).N.get());
            case 5:
                w1 w1Var7 = ((c1) obj).b;
                in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) w1Var7.f40467l.get();
                Retrofit retrofit3 = (Retrofit) w1Var7.vb.get();
                in.swiggy.android.tejas.feature.appBlocking.b.Apis.getClass();
                retrofit3.getClass();
                IClonedAppWhiteListApi iClonedAppWhiteListApi = (IClonedAppWhiteListApi) retrofit3.create(IClonedAppWhiteListApi.class);
                com.facebook.appevents.internal.e.i(iClonedAppWhiteListApi);
                Retrofit retrofit4 = (Retrofit) w1Var7.vb.get();
                retrofit4.getClass();
                IClonedAppWhitelistJsonApi iClonedAppWhitelistJsonApi = (IClonedAppWhitelistJsonApi) retrofit4.create(IClonedAppWhitelistJsonApi.class);
                com.facebook.appevents.internal.e.i(iClonedAppWhitelistJsonApi);
                w1 w1Var8 = (w1) obj2;
                return new in.swiggy.android.feature.fraudDetection.e(new in.swiggy.android.tejas.feature.appBlocking.d(new in.swiggy.android.tejas.feature.appBlocking.c(aVar, iClonedAppWhiteListApi, iClonedAppWhitelistJsonApi)), (in.swiggy.android.repositories.interfaces.a) w1Var8.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var8.N.get());
            case 6:
                w1 w1Var9 = ((c1) obj).b;
                w1 w1Var10 = (w1) obj2;
                return new in.swiggy.android.track.deliveryInstructions.c(new in.swiggy.android.tejas.feature.address.v2.usecase.c(w1Var9.d()), new in.swiggy.android.tejas.deliveryInstructions.usecase.a(new in.swiggy.android.tejas.deliveryInstructions.repository.a(w1Var9.F(), w1Var9.L(), w1.m0())), (in.swiggy.android.commons.utils.contextservice.c) w1Var10.t.get(), (k) w1Var10.r.get(), (SharedPreferences) w1Var10.f40459d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var10.N.get());
            case 7:
                w1 w1Var11 = (w1) ((s) obj).b;
                Retrofit retrofit5 = (Retrofit) w1Var11.W.get();
                retrofit5.getClass();
                in.swiggy.android.track.editreceiverdetails.repository.api.b bVar2 = (in.swiggy.android.track.editreceiverdetails.repository.api.b) retrofit5.create(in.swiggy.android.track.editreceiverdetails.repository.api.b.class);
                com.facebook.appevents.internal.e.i(bVar2);
                Retrofit retrofit6 = (Retrofit) w1Var11.U5.get();
                retrofit6.getClass();
                in.swiggy.android.track.editreceiverdetails.repository.api.a aVar2 = (in.swiggy.android.track.editreceiverdetails.repository.api.a) retrofit6.create(in.swiggy.android.track.editreceiverdetails.repository.api.a.class);
                com.facebook.appevents.internal.e.i(aVar2);
                in.swiggy.android.track.editreceiverdetails.viewmodel.b bVar3 = new in.swiggy.android.track.editreceiverdetails.viewmodel.b(new in.swiggy.android.track.editreceiverdetails.repository.a(bVar2, aVar2), (IFeatureFlags) ((w1) obj2).f40463h.get());
                bVar3.f66349f = new in.swiggy.android.doutils.e((in.swiggy.android.analytics.interfaces.a) w1Var11.N.get(), 1);
                return bVar3;
            case 8:
                m3 m3Var = (m3) obj;
                w1 w1Var12 = (w1) obj2;
                return in.swiggy.android.dagger.gifting.a.h((in.swiggy.android.giftingCart.d) m3Var.V3.get(), (k) w1Var12.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var12.t.get(), (j) w1Var12.K7.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (SharedPreferences) w1Var12.f40459d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var12.N.get());
            case 9:
                w1 w1Var13 = (w1) ((s) obj).b;
                return new in.swiggy.android.couponlessoffers.viewmodel.a(new in.swiggy.android.accounts.fragmentservices.impl.e((i) w1Var13.y2.get(), (j) w1Var13.K7.get(), (k) w1Var13.r.get()), (in.swiggy.android.analytics.interfaces.a) ((w1) obj2).N.get());
            case 10:
                w1 w1Var14 = (w1) ((s) obj).b;
                return new in.swiggy.android.couponlessoffers.viewmodel.a(new in.swiggy.android.accounts.fragmentservices.impl.e((i) w1Var14.y2.get(), (j) w1Var14.K7.get(), (k) w1Var14.r.get()), (in.swiggy.android.analytics.interfaces.a) ((w1) obj2).N.get());
            case 11:
                w1 w1Var15 = (w1) ((s) obj).b;
                return new in.swiggy.android.couponlessoffers.viewmodel.a(new in.swiggy.android.accounts.fragmentservices.impl.e((i) w1Var15.y2.get(), (j) w1Var15.K7.get(), (k) w1Var15.r.get()), (in.swiggy.android.analytics.interfaces.a) ((w1) obj2).N.get());
            case 12:
                w1 w1Var16 = (w1) ((s) obj).b;
                w1 w1Var17 = (w1) obj2;
                in.swiggy.android.customisationsheets.sheets.viewmodels.k kVar = new in.swiggy.android.customisationsheets.sheets.viewmodels.k(new in.swiggy.android.customisationsheets.analytics.interfaces.a((in.swiggy.android.analytics.interfaces.a) w1Var16.N.get(), 0), (k) w1Var17.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var17.t.get());
                kVar.f39256d = (IFeatureFlags) w1Var16.f40463h.get();
                kVar.f39257e = (in.swiggy.android.analytics.interfaces.a) w1Var16.N.get();
                kVar.f39258f = (in.swiggy.android.differentialapps.b) w1Var16.s.get();
                kVar.f39259g = (in.swiggy.android.commons.utils.a) w1Var16.f40467l.get();
                kVar.f39260h = (in.swiggy.android.apputils.f) w1Var16.H5.get();
                return kVar;
            case 13:
                w1 w1Var18 = (w1) obj2;
                in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e eVar3 = new in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e((in.swiggy.android.swiggylynx.headers.b) w1Var18.c0.get(), (SharedPreferences) w1Var18.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var18.f40466k.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var18.t.get(), (in.swiggy.koordinates.compass.core.b) w1Var18.v.get(), new f(i3), (in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a) w1Var18.J7.get(), (k) w1Var18.r.get(), w1Var18.k(), (in.swiggy.android.swiggylocation.base.a) w1Var18.f40468m.get());
                w1 w1Var19 = (w1) ((o3) obj).b;
                eVar3.f66001j = (in.swiggy.android.repositories.interfaces.a) w1Var19.o.get();
                eVar3.L = (IFeatureFlags) w1Var19.f40463h.get();
                return eVar3;
            case 14:
                w1 w1Var20 = (w1) obj2;
                in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e eVar4 = new in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e((in.swiggy.android.swiggylynx.headers.b) w1Var20.c0.get(), (SharedPreferences) w1Var20.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var20.f40466k.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var20.t.get(), (in.swiggy.koordinates.compass.core.b) w1Var20.v.get(), new f(i3), (in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a) w1Var20.J7.get(), (k) w1Var20.r.get(), w1Var20.k(), (in.swiggy.android.swiggylocation.base.a) w1Var20.f40468m.get());
                w1 w1Var21 = (w1) ((o3) obj).b;
                eVar4.f66001j = (in.swiggy.android.repositories.interfaces.a) w1Var21.o.get();
                eVar4.L = (IFeatureFlags) w1Var21.f40463h.get();
                return eVar4;
            case 15:
                w1 w1Var22 = (w1) obj2;
                in.swiggy.android.feature.web.a aVar3 = (in.swiggy.android.feature.web.a) w1Var22.e1.get();
                com.moengage.core.internal.repository.e eVar5 = new com.moengage.core.internal.repository.e();
                w1 w1Var23 = (w1) ((o3) obj).b;
                in.swiggy.android.feature.rating.b bVar4 = new in.swiggy.android.feature.rating.b((SharedPreferences) w1Var23.f40459d.get(), (in.swiggy.android.commoninterfaces.a) w1Var23.f40458c.get());
                bVar4.b = (in.swiggy.android.differentialapps.b) w1Var23.s.get();
                in.swiggy.android.navigation.a aVar4 = new in.swiggy.android.navigation.a(aVar3, eVar5, bVar4, (in.swiggy.android.apputils.e) w1Var22.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var22.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var22.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var22.d2.get(), (k) w1Var22.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var22.N.get(), (SharedPreferences) w1Var22.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var22.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var22.J6.get(), (IFeatureFlags) w1Var22.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var22.s.get(), (in.swiggy.android.apputils.e) w1Var22.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var22.f40466k.get(), (c0) w1Var22.s3.get(), (in.swiggy.android.commons.utils.a) w1Var22.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var22.f40458c.get());
                aVar4.o = dagger.internal.b.a(w1Var23.V2);
                aVar4.p = (io.reactivex.processors.a) w1Var23.M.get();
                return aVar4;
            case 16:
                y4 y4Var = (y4) obj;
                w1 w1Var24 = (w1) obj2;
                return in.swiggy.android.dagger.gifting.a.h((in.swiggy.android.giftingCart.d) y4Var.t.get(), (k) w1Var24.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var24.t.get(), (j) w1Var24.K7.get(), (in.swiggy.android.listingkit.interfaces.k) y4Var.p.get(), (SharedPreferences) w1Var24.f40459d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var24.N.get());
            case 17:
                w1 w1Var25 = (w1) ((s) obj).b;
                return new in.swiggy.android.couponlessoffers.viewmodel.a(new in.swiggy.android.accounts.fragmentservices.impl.e((i) w1Var25.y2.get(), (j) w1Var25.K7.get(), (k) w1Var25.r.get()), (in.swiggy.android.analytics.interfaces.a) ((w1) obj2).N.get());
            case 18:
                k4 k4Var = (k4) obj;
                in.swiggy.android.track.v4.viewmodels.b bVar5 = new in.swiggy.android.track.v4.viewmodels.b((in.swiggy.android.track.v4.repository.e) ((g6) obj2).B.get());
                bVar5.f67459e = (in.swiggy.android.analytics.interfaces.a) ((w1) k4Var.f39835c).N.get();
                bVar5.f67460f = (String) ((g6) k4Var.b).E.get();
                return bVar5;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                b5 b5Var = (b5) obj;
                w1 w1Var26 = b5Var.b;
                Retrofit.Builder builderF0 = w1Var26.F0();
                in.swiggy.android.tejas.api.a aVar5 = (in.swiggy.android.tejas.api.a) w1Var26.F.get();
                aVar5.getClass();
                ((in.swiggy.android.dependencyconfig.b) aVar5).a();
                Retrofit retrofitBuild = builderF0.baseUrl(in.swiggy.android.tejas.network.retrofit.utils.d.DISCOVERY_API_URL_DEFAULT).build();
                retrofitBuild.getClass();
                in.swiggy.android.feature.rating.sampling.repository.a aVar6 = (in.swiggy.android.feature.rating.sampling.repository.a) retrofitBuild.create(in.swiggy.android.feature.rating.sampling.repository.a.class);
                com.facebook.appevents.internal.e.i(aVar6);
                in.swiggy.android.feature.rating.sampling.repository.b bVar6 = new in.swiggy.android.feature.rating.sampling.repository.b(aVar6);
                in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar7 = new in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var26.N.get(), 1);
                w1 w1Var27 = (w1) obj2;
                j jVar = (j) w1Var27.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var27.L7.get();
                k kVar2 = (k) w1Var27.r.get();
                in.swiggy.android.analytics.interfaces.a aVar8 = (in.swiggy.android.analytics.interfaces.a) w1Var27.N.get();
                l lVar = (l) w1Var26.e1.get();
                RatingSampleHalfCardFragment ratingSampleHalfCardFragment = b5Var.f39365a;
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var26.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var26.f40459d.get();
                lVar.getClass();
                ratingSampleHalfCardFragment.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                FragmentActivity activity = ratingSampleHalfCardFragment.getActivity();
                return new in.swiggy.android.feature.rating.sampling.viewmodel.c(bVar6, aVar7, jVar, iVar, kVar2, aVar8, new in.swiggy.android.feature.home.viewmodel.delegates.a(new in.swiggy.android.fragmentservices.interfaces.a(lVar, activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null, cVar, sharedPreferences, "sampling_rating_half_card", null, null, 96)));
            case 20:
                y0 y0Var = (y0) obj;
                w1 w1Var28 = (w1) obj2;
                return in.swiggy.android.dagger.gifting.a.h((in.swiggy.android.giftingCart.d) y0Var.q.get(), (k) w1Var28.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var28.t.get(), (j) w1Var28.K7.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (SharedPreferences) w1Var28.f40459d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var28.N.get());
            case 21:
                w1 w1Var29 = (w1) obj2;
                in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e eVar6 = new in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e((in.swiggy.android.swiggylynx.headers.b) w1Var29.c0.get(), (SharedPreferences) w1Var29.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var29.f40466k.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var29.t.get(), (in.swiggy.koordinates.compass.core.b) w1Var29.v.get(), new f(i3), (in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a) w1Var29.J7.get(), (k) w1Var29.r.get(), w1Var29.k(), (in.swiggy.android.swiggylocation.base.a) w1Var29.f40468m.get());
                w1 w1Var30 = (w1) ((k4) obj).f39835c;
                eVar6.f66001j = (in.swiggy.android.repositories.interfaces.a) w1Var30.o.get();
                eVar6.L = (IFeatureFlags) w1Var30.f40463h.get();
                return eVar6;
            case 22:
                w1 w1Var31 = (w1) ((s) obj).b;
                return new in.swiggy.android.couponlessoffers.viewmodel.a(new in.swiggy.android.accounts.fragmentservices.impl.e((i) w1Var31.y2.get(), (j) w1Var31.K7.get(), (k) w1Var31.r.get()), (in.swiggy.android.analytics.interfaces.a) ((w1) obj2).N.get());
            case 23:
                w1 w1Var32 = (w1) obj2;
                in.swiggy.android.imshoppinglist.viewmodels.d dVar2 = new in.swiggy.android.imshoppinglist.viewmodels.d((in.swiggy.android.analytics.interfaces.a) w1Var32.N.get(), (in.swiggy.android.instamart.repository.k) w1Var32.Y.get());
                dVar2.f53372h = dagger.internal.b.a(((w1) ((m5) obj).b).ta);
                return dVar2;
            case 24:
                m5 m5Var = (m5) obj;
                w1 w1Var33 = (w1) obj2;
                in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.e eVar7 = new in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.e((k) w1Var33.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var33.t.get(), (j) w1Var33.K7.get(), (dagger.b) ((dagger.internal.c) m5Var.f39999c).f27364a);
                eVar7.f53276g = dagger.internal.b.a(((p4) m5Var.b).f40135j);
                return eVar7;
            case 25:
                w1 w1Var34 = (w1) obj2;
                in.swiggy.android.splashold.viewmodel.b bVar7 = new in.swiggy.android.splashold.viewmodel.b(dagger.internal.b.a(w1Var34.p3), (IFeatureFlags) w1Var34.f40463h.get());
                bVar7.p = in.swiggy.android.config.e.m();
                w1 w1Var35 = ((c5) obj).b;
                bVar7.r = (in.swiggy.koordinates.compass.core.b) w1Var35.v.get();
                bVar7.s = (k) w1Var35.r.get();
                bVar7.t = (SharedPreferences) w1Var35.f40459d.get();
                bVar7.u = (in.swiggy.android.analytics.newrelic.b) w1Var35.f40465j.get();
                bVar7.v = (in.swiggy.android.analytics.interfaces.a) w1Var35.N.get();
                bVar7.w = (in.swiggy.android.commons.utils.a) w1Var35.f40467l.get();
                bVar7.x = (in.swiggy.android.repositories.interfaces.a) w1Var35.o.get();
                bVar7.y = (in.swiggy.android.swiggylocation.base.a) w1Var35.f40468m.get();
                return bVar7;
            case 26:
                return new s0((k) ((w1) obj2).r.get(), new in.swiggy.android.dodigitalmenu.usecase.l(((e2) ((j5) obj).b).a()));
            default:
                return new z0((defpackage.k) ((e) obj2).get(), (i.c) ((defpackage.a) obj).get(), new in.swiggy.android.discovery.sheets.a(20));
        }
    }
}
