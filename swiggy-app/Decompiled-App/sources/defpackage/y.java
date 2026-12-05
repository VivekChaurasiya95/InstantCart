package defpackage;

import android.app.Application;
import android.content.SharedPreferences;
import com.bureau.backendconfig.di.b;
import com.google.gson.Gson;
import com.google.mlkit.genai.common.GenAiException;
import dagger.internal.c;
import dagger.internal.e;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.f;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.a;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dagger.a0;
import in.swiggy.android.dagger.c1;
import in.swiggy.android.dagger.f0;
import in.swiggy.android.dagger.g1;
import in.swiggy.android.dagger.r;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.dish.customisation.viewmodels.g;
import in.swiggy.android.dish.customisation.viewmodels.s;
import in.swiggy.android.imCart.halfcard.flashSale.d;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.track.addressUpdate.l;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f91177a;
    public final Object b;

    public y(l lVar, c cVar) {
        this.f91177a = 0;
        this.b = cVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f91177a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Application application = (Application) ((c) obj).f27364a;
                application.getClass();
                return application;
            case 1:
                ((b) obj).getClass();
                return new Gson();
            case 2:
                a0 a0Var = (a0) obj;
                g gVar = new g();
                w1 w1Var = (w1) a0Var.b;
                gVar.f43432d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                gVar.f43433e = (k) w1Var.r.get();
                gVar.f43434f = (dagger.b) ((c) a0Var.f39300d).f27364a;
                gVar.f43435g = (a) w1Var.f40467l.get();
                gVar.f43436h = (IFeatureFlags) w1Var.f40463h.get();
                return gVar;
            case 3:
                s sVar = new s();
                w1 w1Var2 = ((r) obj).b;
                sVar.Q = (k) w1Var2.r.get();
                sVar.R = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                sVar.S = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                sVar.T = (SharedPreferences) w1Var2.f40459d.get();
                sVar.U = (f) w1Var2.H5.get();
                sVar.V = (IFeatureFlags) w1Var2.f40463h.get();
                sVar.X = (in.swiggy.android.differentialapps.b) w1Var2.s.get();
                sVar.Y = (a) w1Var2.f40467l.get();
                return sVar;
            case 4:
                d dVar = new d();
                w1 w1Var3 = ((r) obj).b;
                dVar.f52350d = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                dVar.f52351e = (k) w1Var3.r.get();
                dVar.f52352f = (j) w1Var3.K7.get();
                dVar.f52353g = (i) w1Var3.L7.get();
                dVar.f52354h = (IFeatureFlags) w1Var3.f40463h.get();
                return dVar;
            case 5:
                in.swiggy.android.searchresults.instamartfeedback.d dVar2 = new in.swiggy.android.searchresults.instamartfeedback.d();
                w1 w1Var4 = ((r) obj).b;
                dVar2.f64048e = (j) w1Var4.K7.get();
                dVar2.f64049f = (k) w1Var4.r.get();
                dVar2.f64050g = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                return dVar2;
            case 6:
                f0 f0Var = (f0) obj;
                in.swiggy.android.dish.pdp.viewmodels.a aVar = new in.swiggy.android.dish.pdp.viewmodels.a();
                w1 w1Var5 = f0Var.b;
                aVar.f43738d = (k) w1Var5.r.get();
                aVar.f43739e = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                aVar.f43740f = (SharedPreferences) w1Var5.f40459d.get();
                g1 g1Var = (g1) f0Var.f39572c;
                aVar.f43741g = (ICartServiceProvider) g1Var.T.get();
                aVar.f43742h = (in.swiggy.android.repositories.interfaces.b) w1Var5.f40466k.get();
                aVar.f43743i = (a) w1Var5.f40467l.get();
                aVar.f43744j = (i) w1Var5.L7.get();
                aVar.f43745k = (j) w1Var5.K7.get();
                aVar.f43746l = (in.swiggy.android.repositories.interfaces.a) w1Var5.o.get();
                aVar.f43747m = (IFeatureFlags) w1Var5.f40463h.get();
                aVar.n = (dagger.b) ((c) f0Var.f39574e).f27364a;
                aVar.o = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                return aVar;
            case 7:
                in.swiggy.android.dish.customisation.viewmodels.y yVar = new in.swiggy.android.dish.customisation.viewmodels.y();
                w1 w1Var6 = ((r) obj).b;
                yVar.O = (k) w1Var6.r.get();
                yVar.P = (in.swiggy.android.commons.utils.contextservice.c) w1Var6.t.get();
                yVar.Q = (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get();
                yVar.R = (IFeatureFlags) w1Var6.f40463h.get();
                yVar.S = (in.swiggy.android.differentialapps.b) w1Var6.s.get();
                yVar.W = (a) w1Var6.f40467l.get();
                return yVar;
            case 8:
                in.swiggy.android.dish.customisation.viewmodels.f0 f0Var2 = new in.swiggy.android.dish.customisation.viewmodels.f0();
                w1 w1Var7 = ((r) obj).b;
                f0Var2.P = (k) w1Var7.r.get();
                f0Var2.Q = (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get();
                f0Var2.R = (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get();
                f0Var2.S = (a) w1Var7.f40467l.get();
                f0Var2.T = (SharedPreferences) w1Var7.f40459d.get();
                f0Var2.U = (in.swiggy.android.differentialapps.b) w1Var7.s.get();
                f0Var2.V = (c0) w1Var7.s3.get();
                f0Var2.W = (f) w1Var7.H5.get();
                f0Var2.X = (IFeatureFlags) w1Var7.f40463h.get();
                return f0Var2;
            case 9:
                w1 w1Var8 = ((r) obj).b;
                l lVar = new l(new in.swiggy.android.tejas.deliveryInstructions.usecase.a(new in.swiggy.android.tejas.deliveryInstructions.repository.a(w1Var8.F(), w1Var8.L(), w1.m0())), new in.swiggy.android.track.addressUpdate.usecase.f(in.swiggy.android.tejas.dinersone.feature.dineout.a.r(in.swiggy.android.track.addressUpdate.a.a(w1Var8.F0(), (in.swiggy.android.tejas.api.a) w1Var8.F.get())), (in.swiggy.android.repositories.saveablecontexts.g) w1Var8.m3.get(), (IFeatureFlags) w1Var8.f40463h.get()));
                lVar.f66218k = (in.swiggy.koordinates.compass.core.b) w1Var8.v.get();
                lVar.f66219l = (in.swiggy.android.repositories.interfaces.a) w1Var8.o.get();
                lVar.f66220m = (in.swiggy.android.analytics.interfaces.a) w1Var8.N.get();
                lVar.n = (a) w1Var8.f40467l.get();
                lVar.o = (IFeatureFlags) w1Var8.f40463h.get();
                lVar.p = (in.swiggy.android.swiggylocation.base.a) w1Var8.f40468m.get();
                return lVar;
            case 10:
                w1 w1Var9 = ((r) obj).b;
                l lVar2 = new l(new in.swiggy.android.tejas.deliveryInstructions.usecase.a(new in.swiggy.android.tejas.deliveryInstructions.repository.a(w1Var9.F(), w1Var9.L(), w1.m0())), new in.swiggy.android.track.addressUpdate.usecase.f(in.swiggy.android.tejas.dinersone.feature.dineout.a.r(in.swiggy.android.track.addressUpdate.a.a(w1Var9.F0(), (in.swiggy.android.tejas.api.a) w1Var9.F.get())), (in.swiggy.android.repositories.saveablecontexts.g) w1Var9.m3.get(), (IFeatureFlags) w1Var9.f40463h.get()));
                lVar2.f66218k = (in.swiggy.koordinates.compass.core.b) w1Var9.v.get();
                lVar2.f66219l = (in.swiggy.android.repositories.interfaces.a) w1Var9.o.get();
                lVar2.f66220m = (in.swiggy.android.analytics.interfaces.a) w1Var9.N.get();
                lVar2.n = (a) w1Var9.f40467l.get();
                lVar2.o = (IFeatureFlags) w1Var9.f40463h.get();
                lVar2.p = (in.swiggy.android.swiggylocation.base.a) w1Var9.f40468m.get();
                return lVar2;
            case 11:
                r rVar = (r) obj;
                in.swiggy.android.feature.calendar.d dVar3 = new in.swiggy.android.feature.calendar.d();
                dVar3.f47813a = (in.swiggy.android.listingkit.interfaces.k) ((g1) rVar.f40209c).X.get();
                dVar3.b = (in.swiggy.android.analytics.interfaces.a) rVar.b.N.get();
                return dVar3;
            case 12:
                in.swiggy.android.menupage.subpages.couponcard.fragment.b bVar = new in.swiggy.android.menupage.subpages.couponcard.fragment.b();
                w1 w1Var10 = ((r) obj).b;
                bVar.f56560d = w1Var10.v0();
                bVar.f56561e = (dagger.b) w1Var10.F7.f27364a;
                bVar.f56562f = (in.swiggy.android.commons.utils.contextservice.c) w1Var10.t.get();
                bVar.f56563g = (in.swiggy.koordinates.compass.core.b) w1Var10.v.get();
                bVar.f56564h = (k) w1Var10.r.get();
                return bVar;
            case 13:
                a0 a0Var2 = (a0) obj;
                g gVar2 = new g();
                w1 w1Var11 = (w1) a0Var2.b;
                gVar2.f43432d = (in.swiggy.android.commons.utils.contextservice.c) w1Var11.t.get();
                gVar2.f43433e = (k) w1Var11.r.get();
                gVar2.f43434f = (dagger.b) ((c) a0Var2.f39300d).f27364a;
                gVar2.f43435g = (a) w1Var11.f40467l.get();
                gVar2.f43436h = (IFeatureFlags) w1Var11.f40463h.get();
                return gVar2;
            case 14:
                s sVar2 = new s();
                w1 w1Var12 = ((r) obj).b;
                sVar2.Q = (k) w1Var12.r.get();
                sVar2.R = (in.swiggy.android.analytics.interfaces.a) w1Var12.N.get();
                sVar2.S = (in.swiggy.android.commons.utils.contextservice.c) w1Var12.t.get();
                sVar2.T = (SharedPreferences) w1Var12.f40459d.get();
                sVar2.U = (f) w1Var12.H5.get();
                sVar2.V = (IFeatureFlags) w1Var12.f40463h.get();
                sVar2.X = (in.swiggy.android.differentialapps.b) w1Var12.s.get();
                sVar2.Y = (a) w1Var12.f40467l.get();
                return sVar2;
            case 15:
                in.swiggy.android.dish.customisation.viewmodels.y yVar2 = new in.swiggy.android.dish.customisation.viewmodels.y();
                w1 w1Var13 = ((r) obj).b;
                yVar2.O = (k) w1Var13.r.get();
                yVar2.P = (in.swiggy.android.commons.utils.contextservice.c) w1Var13.t.get();
                yVar2.Q = (in.swiggy.android.analytics.interfaces.a) w1Var13.N.get();
                yVar2.R = (IFeatureFlags) w1Var13.f40463h.get();
                yVar2.S = (in.swiggy.android.differentialapps.b) w1Var13.s.get();
                yVar2.W = (a) w1Var13.f40467l.get();
                return yVar2;
            case 16:
                in.swiggy.android.dish.customisation.viewmodels.f0 f0Var3 = new in.swiggy.android.dish.customisation.viewmodels.f0();
                w1 w1Var14 = ((r) obj).b;
                f0Var3.P = (k) w1Var14.r.get();
                f0Var3.Q = (in.swiggy.android.commons.utils.contextservice.c) w1Var14.t.get();
                f0Var3.R = (in.swiggy.android.analytics.interfaces.a) w1Var14.N.get();
                f0Var3.S = (a) w1Var14.f40467l.get();
                f0Var3.T = (SharedPreferences) w1Var14.f40459d.get();
                f0Var3.U = (in.swiggy.android.differentialapps.b) w1Var14.s.get();
                f0Var3.V = (c0) w1Var14.s3.get();
                f0Var3.W = (f) w1Var14.H5.get();
                f0Var3.X = (IFeatureFlags) w1Var14.f40463h.get();
                return f0Var3;
            case 17:
                a0 a0Var3 = (a0) obj;
                g gVar3 = new g();
                w1 w1Var15 = (w1) a0Var3.b;
                gVar3.f43432d = (in.swiggy.android.commons.utils.contextservice.c) w1Var15.t.get();
                gVar3.f43433e = (k) w1Var15.r.get();
                gVar3.f43434f = (dagger.b) ((c) a0Var3.f39300d).f27364a;
                gVar3.f43435g = (a) w1Var15.f40467l.get();
                gVar3.f43436h = (IFeatureFlags) w1Var15.f40463h.get();
                return gVar3;
            case 18:
                a0 a0Var4 = (a0) obj;
                g gVar4 = new g();
                w1 w1Var16 = (w1) a0Var4.b;
                gVar4.f43432d = (in.swiggy.android.commons.utils.contextservice.c) w1Var16.t.get();
                gVar4.f43433e = (k) w1Var16.r.get();
                gVar4.f43434f = (dagger.b) ((c) a0Var4.f39300d).f27364a;
                gVar4.f43435g = (a) w1Var16.f40467l.get();
                gVar4.f43436h = (IFeatureFlags) w1Var16.f40463h.get();
                return gVar4;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                s sVar3 = new s();
                w1 w1Var17 = ((r) obj).b;
                sVar3.Q = (k) w1Var17.r.get();
                sVar3.R = (in.swiggy.android.analytics.interfaces.a) w1Var17.N.get();
                sVar3.S = (in.swiggy.android.commons.utils.contextservice.c) w1Var17.t.get();
                sVar3.T = (SharedPreferences) w1Var17.f40459d.get();
                sVar3.U = (f) w1Var17.H5.get();
                sVar3.V = (IFeatureFlags) w1Var17.f40463h.get();
                sVar3.X = (in.swiggy.android.differentialapps.b) w1Var17.s.get();
                sVar3.Y = (a) w1Var17.f40467l.get();
                return sVar3;
            case 20:
                s sVar4 = new s();
                w1 w1Var18 = ((r) obj).b;
                sVar4.Q = (k) w1Var18.r.get();
                sVar4.R = (in.swiggy.android.analytics.interfaces.a) w1Var18.N.get();
                sVar4.S = (in.swiggy.android.commons.utils.contextservice.c) w1Var18.t.get();
                sVar4.T = (SharedPreferences) w1Var18.f40459d.get();
                sVar4.U = (f) w1Var18.H5.get();
                sVar4.V = (IFeatureFlags) w1Var18.f40463h.get();
                sVar4.X = (in.swiggy.android.differentialapps.b) w1Var18.s.get();
                sVar4.Y = (a) w1Var18.f40467l.get();
                return sVar4;
            case 21:
                in.swiggy.android.dish.customisation.viewmodels.y yVar3 = new in.swiggy.android.dish.customisation.viewmodels.y();
                w1 w1Var19 = ((r) obj).b;
                yVar3.O = (k) w1Var19.r.get();
                yVar3.P = (in.swiggy.android.commons.utils.contextservice.c) w1Var19.t.get();
                yVar3.Q = (in.swiggy.android.analytics.interfaces.a) w1Var19.N.get();
                yVar3.R = (IFeatureFlags) w1Var19.f40463h.get();
                yVar3.S = (in.swiggy.android.differentialapps.b) w1Var19.s.get();
                yVar3.W = (a) w1Var19.f40467l.get();
                return yVar3;
            case 22:
                in.swiggy.android.dish.customisation.viewmodels.y yVar4 = new in.swiggy.android.dish.customisation.viewmodels.y();
                w1 w1Var20 = ((c1) obj).b;
                yVar4.O = (k) w1Var20.r.get();
                yVar4.P = (in.swiggy.android.commons.utils.contextservice.c) w1Var20.t.get();
                yVar4.Q = (in.swiggy.android.analytics.interfaces.a) w1Var20.N.get();
                yVar4.R = (IFeatureFlags) w1Var20.f40463h.get();
                yVar4.S = (in.swiggy.android.differentialapps.b) w1Var20.s.get();
                yVar4.W = (a) w1Var20.f40467l.get();
                return yVar4;
            case 23:
                in.swiggy.android.dish.customisation.viewmodels.f0 f0Var4 = new in.swiggy.android.dish.customisation.viewmodels.f0();
                w1 w1Var21 = ((c1) obj).b;
                f0Var4.P = (k) w1Var21.r.get();
                f0Var4.Q = (in.swiggy.android.commons.utils.contextservice.c) w1Var21.t.get();
                f0Var4.R = (in.swiggy.android.analytics.interfaces.a) w1Var21.N.get();
                f0Var4.S = (a) w1Var21.f40467l.get();
                f0Var4.T = (SharedPreferences) w1Var21.f40459d.get();
                f0Var4.U = (in.swiggy.android.differentialapps.b) w1Var21.s.get();
                f0Var4.V = (c0) w1Var21.s3.get();
                f0Var4.W = (f) w1Var21.H5.get();
                f0Var4.X = (IFeatureFlags) w1Var21.f40463h.get();
                return f0Var4;
            case 24:
                in.swiggy.android.dish.customisation.viewmodels.f0 f0Var5 = new in.swiggy.android.dish.customisation.viewmodels.f0();
                w1 w1Var22 = ((c1) obj).b;
                f0Var5.P = (k) w1Var22.r.get();
                f0Var5.Q = (in.swiggy.android.commons.utils.contextservice.c) w1Var22.t.get();
                f0Var5.R = (in.swiggy.android.analytics.interfaces.a) w1Var22.N.get();
                f0Var5.S = (a) w1Var22.f40467l.get();
                f0Var5.T = (SharedPreferences) w1Var22.f40459d.get();
                f0Var5.U = (in.swiggy.android.differentialapps.b) w1Var22.s.get();
                f0Var5.V = (c0) w1Var22.s3.get();
                f0Var5.W = (f) w1Var22.H5.get();
                f0Var5.X = (IFeatureFlags) w1Var22.f40463h.get();
                return f0Var5;
            case 25:
                a0 a0Var5 = (a0) obj;
                g gVar5 = new g();
                w1 w1Var23 = (w1) a0Var5.b;
                gVar5.f43432d = (in.swiggy.android.commons.utils.contextservice.c) w1Var23.t.get();
                gVar5.f43433e = (k) w1Var23.r.get();
                gVar5.f43434f = (dagger.b) ((c) a0Var5.f39300d).f27364a;
                gVar5.f43435g = (a) w1Var23.f40467l.get();
                gVar5.f43436h = (IFeatureFlags) w1Var23.f40463h.get();
                return gVar5;
            case 26:
                s sVar5 = new s();
                w1 w1Var24 = ((c1) obj).b;
                sVar5.Q = (k) w1Var24.r.get();
                sVar5.R = (in.swiggy.android.analytics.interfaces.a) w1Var24.N.get();
                sVar5.S = (in.swiggy.android.commons.utils.contextservice.c) w1Var24.t.get();
                sVar5.T = (SharedPreferences) w1Var24.f40459d.get();
                sVar5.U = (f) w1Var24.H5.get();
                sVar5.V = (IFeatureFlags) w1Var24.f40463h.get();
                sVar5.X = (in.swiggy.android.differentialapps.b) w1Var24.s.get();
                sVar5.Y = (a) w1Var24.f40467l.get();
                return sVar5;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.dish.customisation.viewmodels.y yVar5 = new in.swiggy.android.dish.customisation.viewmodels.y();
                w1 w1Var25 = ((c1) obj).b;
                yVar5.O = (k) w1Var25.r.get();
                yVar5.P = (in.swiggy.android.commons.utils.contextservice.c) w1Var25.t.get();
                yVar5.Q = (in.swiggy.android.analytics.interfaces.a) w1Var25.N.get();
                yVar5.R = (IFeatureFlags) w1Var25.f40463h.get();
                yVar5.S = (in.swiggy.android.differentialapps.b) w1Var25.s.get();
                yVar5.W = (a) w1Var25.f40467l.get();
                return yVar5;
            case 28:
                in.swiggy.android.dish.customisation.viewmodels.f0 f0Var6 = new in.swiggy.android.dish.customisation.viewmodels.f0();
                w1 w1Var26 = ((c1) obj).b;
                f0Var6.P = (k) w1Var26.r.get();
                f0Var6.Q = (in.swiggy.android.commons.utils.contextservice.c) w1Var26.t.get();
                f0Var6.R = (in.swiggy.android.analytics.interfaces.a) w1Var26.N.get();
                f0Var6.S = (a) w1Var26.f40467l.get();
                f0Var6.T = (SharedPreferences) w1Var26.f40459d.get();
                f0Var6.U = (in.swiggy.android.differentialapps.b) w1Var26.s.get();
                f0Var6.V = (c0) w1Var26.s3.get();
                f0Var6.W = (f) w1Var26.H5.get();
                f0Var6.X = (IFeatureFlags) w1Var26.f40463h.get();
                return f0Var6;
            default:
                in.swiggy.android.dogallery.viewmodel.a aVar2 = new in.swiggy.android.dogallery.viewmodel.a();
                w1 w1Var27 = ((c1) obj).b;
                aVar2.f47142d = (j) w1Var27.K7.get();
                aVar2.f47143e = (k) w1Var27.r.get();
                return aVar2;
        }
    }

    public /* synthetic */ y(Object obj, int i2) {
        this.f91177a = i2;
        this.b = obj;
    }
}
