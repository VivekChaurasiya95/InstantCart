package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dash.feedback.FeedbackFragment;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class k2 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39821a;
    public final dagger.android.b b;

    public /* synthetic */ k2(dagger.android.b bVar, int i2) {
        this.f39821a = i2;
        this.b = bVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f39821a;
        dagger.android.b bVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.feature.egregiouscart.viewmodel.a aVar = new in.swiggy.android.feature.egregiouscart.viewmodel.a();
                w1 w1Var = ((c1) bVar).b;
                aVar.f48651a = (SharedPreferences) w1Var.f40459d.get();
                aVar.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                return aVar;
            case 1:
                return new in.swiggy.android.dash.feedback.a((FeedbackFragment) ((a0) bVar).b);
            case 2:
                in.swiggy.android.menupage.subpages.couponcard.fragment.b bVar2 = new in.swiggy.android.menupage.subpages.couponcard.fragment.b();
                w1 w1Var2 = ((c1) bVar).b;
                bVar2.f56560d = w1Var2.v0();
                bVar2.f56561e = (dagger.b) w1Var2.F7.f27364a;
                bVar2.f56562f = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                bVar2.f56563g = (in.swiggy.koordinates.compass.core.b) w1Var2.v.get();
                bVar2.f56564h = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                return bVar2;
            case 3:
                a0 a0Var = (a0) bVar;
                in.swiggy.android.dish.customisation.viewmodels.g gVar = new in.swiggy.android.dish.customisation.viewmodels.g();
                w1 w1Var3 = (w1) a0Var.b;
                gVar.f43432d = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                gVar.f43433e = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                gVar.f43434f = (dagger.b) ((dagger.internal.c) a0Var.f39300d).f27364a;
                gVar.f43435g = (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get();
                gVar.f43436h = (IFeatureFlags) w1Var3.f40463h.get();
                return gVar;
            case 4:
                in.swiggy.android.dish.customisation.viewmodels.s sVar = new in.swiggy.android.dish.customisation.viewmodels.s();
                w1 w1Var4 = ((c1) bVar).b;
                sVar.Q = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                sVar.R = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                sVar.S = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                sVar.T = (SharedPreferences) w1Var4.f40459d.get();
                sVar.U = (in.swiggy.android.apputils.f) w1Var4.H5.get();
                sVar.V = (IFeatureFlags) w1Var4.f40463h.get();
                sVar.X = (in.swiggy.android.differentialapps.b) w1Var4.s.get();
                sVar.Y = (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get();
                return sVar;
            case 5:
                in.swiggy.android.searchresults.instamartfeedback.d dVar = new in.swiggy.android.searchresults.instamartfeedback.d();
                w1 w1Var5 = ((c1) bVar).b;
                dVar.f64048e = (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get();
                dVar.f64049f = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                dVar.f64050g = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                return dVar;
            case 6:
                f0 f0Var = (f0) bVar;
                in.swiggy.android.dish.pdp.viewmodels.a aVar2 = new in.swiggy.android.dish.pdp.viewmodels.a();
                w1 w1Var6 = f0Var.b;
                aVar2.f43738d = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                aVar2.f43739e = (in.swiggy.android.commons.utils.contextservice.c) w1Var6.t.get();
                aVar2.f43740f = (SharedPreferences) w1Var6.f40459d.get();
                m3 m3Var = (m3) f0Var.f39572c;
                aVar2.f43741g = (ICartServiceProvider) m3Var.w2.get();
                aVar2.f43742h = (in.swiggy.android.repositories.interfaces.b) w1Var6.f40466k.get();
                aVar2.f43743i = (in.swiggy.android.commons.utils.a) w1Var6.f40467l.get();
                aVar2.f43744j = (in.swiggy.android.commonsui.utils.dls.i) w1Var6.L7.get();
                aVar2.f43745k = (in.swiggy.android.commonsui.utils.dls.j) w1Var6.K7.get();
                aVar2.f43746l = (in.swiggy.android.repositories.interfaces.a) w1Var6.o.get();
                aVar2.f43747m = (IFeatureFlags) w1Var6.f40463h.get();
                aVar2.n = (dagger.b) ((dagger.internal.c) f0Var.f39574e).f27364a;
                aVar2.o = (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get();
                return aVar2;
            case 7:
                in.swiggy.android.dish.customisation.viewmodels.y yVar = new in.swiggy.android.dish.customisation.viewmodels.y();
                w1 w1Var7 = ((c1) bVar).b;
                yVar.O = (in.swiggy.android.mvvm.services.k) w1Var7.r.get();
                yVar.P = (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get();
                yVar.Q = (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get();
                yVar.R = (IFeatureFlags) w1Var7.f40463h.get();
                yVar.S = (in.swiggy.android.differentialapps.b) w1Var7.s.get();
                yVar.W = (in.swiggy.android.commons.utils.a) w1Var7.f40467l.get();
                return yVar;
            case 8:
                in.swiggy.android.imCart.halfcard.flashSale.d dVar2 = new in.swiggy.android.imCart.halfcard.flashSale.d();
                w1 w1Var8 = ((c1) bVar).b;
                dVar2.f52350d = (in.swiggy.android.analytics.interfaces.a) w1Var8.N.get();
                dVar2.f52351e = (in.swiggy.android.mvvm.services.k) w1Var8.r.get();
                dVar2.f52352f = (in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get();
                dVar2.f52353g = (in.swiggy.android.commonsui.utils.dls.i) w1Var8.L7.get();
                dVar2.f52354h = (IFeatureFlags) w1Var8.f40463h.get();
                return dVar2;
            case 9:
                in.swiggy.android.dish.customisation.viewmodels.f0 f0Var2 = new in.swiggy.android.dish.customisation.viewmodels.f0();
                w1 w1Var9 = ((c1) bVar).b;
                f0Var2.P = (in.swiggy.android.mvvm.services.k) w1Var9.r.get();
                f0Var2.Q = (in.swiggy.android.commons.utils.contextservice.c) w1Var9.t.get();
                f0Var2.R = (in.swiggy.android.analytics.interfaces.a) w1Var9.N.get();
                f0Var2.S = (in.swiggy.android.commons.utils.a) w1Var9.f40467l.get();
                f0Var2.T = (SharedPreferences) w1Var9.f40459d.get();
                f0Var2.U = (in.swiggy.android.differentialapps.b) w1Var9.s.get();
                f0Var2.V = (in.swiggy.android.apputils.c0) w1Var9.s3.get();
                f0Var2.W = (in.swiggy.android.apputils.f) w1Var9.H5.get();
                f0Var2.X = (IFeatureFlags) w1Var9.f40463h.get();
                return f0Var2;
            case 10:
                c1 c1Var = (c1) bVar;
                in.swiggy.android.feature.calendar.d dVar3 = new in.swiggy.android.feature.calendar.d();
                dVar3.f47813a = (in.swiggy.android.listingkit.interfaces.k) ((z3) c1Var.f39380c).f40692h.get();
                dVar3.b = (in.swiggy.android.analytics.interfaces.a) c1Var.b.N.get();
                return dVar3;
            case 11:
                a0 a0Var2 = (a0) bVar;
                in.swiggy.android.dish.customisation.viewmodels.g gVar2 = new in.swiggy.android.dish.customisation.viewmodels.g();
                w1 w1Var10 = (w1) a0Var2.b;
                gVar2.f43432d = (in.swiggy.android.commons.utils.contextservice.c) w1Var10.t.get();
                gVar2.f43433e = (in.swiggy.android.mvvm.services.k) w1Var10.r.get();
                gVar2.f43434f = (dagger.b) ((dagger.internal.c) a0Var2.f39300d).f27364a;
                gVar2.f43435g = (in.swiggy.android.commons.utils.a) w1Var10.f40467l.get();
                gVar2.f43436h = (IFeatureFlags) w1Var10.f40463h.get();
                return gVar2;
            case 12:
                in.swiggy.android.dish.customisation.viewmodels.s sVar2 = new in.swiggy.android.dish.customisation.viewmodels.s();
                w1 w1Var11 = ((c1) bVar).b;
                sVar2.Q = (in.swiggy.android.mvvm.services.k) w1Var11.r.get();
                sVar2.R = (in.swiggy.android.analytics.interfaces.a) w1Var11.N.get();
                sVar2.S = (in.swiggy.android.commons.utils.contextservice.c) w1Var11.t.get();
                sVar2.T = (SharedPreferences) w1Var11.f40459d.get();
                sVar2.U = (in.swiggy.android.apputils.f) w1Var11.H5.get();
                sVar2.V = (IFeatureFlags) w1Var11.f40463h.get();
                sVar2.X = (in.swiggy.android.differentialapps.b) w1Var11.s.get();
                sVar2.Y = (in.swiggy.android.commons.utils.a) w1Var11.f40467l.get();
                return sVar2;
            case 13:
                in.swiggy.android.dish.customisation.viewmodels.y yVar2 = new in.swiggy.android.dish.customisation.viewmodels.y();
                w1 w1Var12 = (w1) ((o3) bVar).b;
                yVar2.O = (in.swiggy.android.mvvm.services.k) w1Var12.r.get();
                yVar2.P = (in.swiggy.android.commons.utils.contextservice.c) w1Var12.t.get();
                yVar2.Q = (in.swiggy.android.analytics.interfaces.a) w1Var12.N.get();
                yVar2.R = (IFeatureFlags) w1Var12.f40463h.get();
                yVar2.S = (in.swiggy.android.differentialapps.b) w1Var12.s.get();
                yVar2.W = (in.swiggy.android.commons.utils.a) w1Var12.f40467l.get();
                return yVar2;
            case 14:
                in.swiggy.android.dish.customisation.viewmodels.f0 f0Var3 = new in.swiggy.android.dish.customisation.viewmodels.f0();
                w1 w1Var13 = (w1) ((o3) bVar).b;
                f0Var3.P = (in.swiggy.android.mvvm.services.k) w1Var13.r.get();
                f0Var3.Q = (in.swiggy.android.commons.utils.contextservice.c) w1Var13.t.get();
                f0Var3.R = (in.swiggy.android.analytics.interfaces.a) w1Var13.N.get();
                f0Var3.S = (in.swiggy.android.commons.utils.a) w1Var13.f40467l.get();
                f0Var3.T = (SharedPreferences) w1Var13.f40459d.get();
                f0Var3.U = (in.swiggy.android.differentialapps.b) w1Var13.s.get();
                f0Var3.V = (in.swiggy.android.apputils.c0) w1Var13.s3.get();
                f0Var3.W = (in.swiggy.android.apputils.f) w1Var13.H5.get();
                f0Var3.X = (IFeatureFlags) w1Var13.f40463h.get();
                return f0Var3;
            case 15:
                f0 f0Var4 = (f0) bVar;
                in.swiggy.android.dish.pdp.viewmodels.a aVar3 = new in.swiggy.android.dish.pdp.viewmodels.a();
                w1 w1Var14 = f0Var4.b;
                aVar3.f43738d = (in.swiggy.android.mvvm.services.k) w1Var14.r.get();
                aVar3.f43739e = (in.swiggy.android.commons.utils.contextservice.c) w1Var14.t.get();
                aVar3.f43740f = (SharedPreferences) w1Var14.f40459d.get();
                l6 l6Var = (l6) f0Var4.f39572c;
                aVar3.f43741g = (ICartServiceProvider) l6Var.N.get();
                aVar3.f43742h = (in.swiggy.android.repositories.interfaces.b) w1Var14.f40466k.get();
                aVar3.f43743i = (in.swiggy.android.commons.utils.a) w1Var14.f40467l.get();
                aVar3.f43744j = (in.swiggy.android.commonsui.utils.dls.i) w1Var14.L7.get();
                aVar3.f43745k = (in.swiggy.android.commonsui.utils.dls.j) w1Var14.K7.get();
                aVar3.f43746l = (in.swiggy.android.repositories.interfaces.a) w1Var14.o.get();
                aVar3.f43747m = (IFeatureFlags) w1Var14.f40463h.get();
                aVar3.n = (dagger.b) ((dagger.internal.c) f0Var4.f39574e).f27364a;
                aVar3.o = (in.swiggy.android.analytics.interfaces.a) w1Var14.N.get();
                return aVar3;
            case 16:
                f0 f0Var5 = (f0) bVar;
                in.swiggy.android.dish.pdp.viewmodels.a aVar4 = new in.swiggy.android.dish.pdp.viewmodels.a();
                w1 w1Var15 = f0Var5.b;
                aVar4.f43738d = (in.swiggy.android.mvvm.services.k) w1Var15.r.get();
                aVar4.f43739e = (in.swiggy.android.commons.utils.contextservice.c) w1Var15.t.get();
                aVar4.f43740f = (SharedPreferences) w1Var15.f40459d.get();
                x5 x5Var = (x5) f0Var5.f39572c;
                aVar4.f43741g = (ICartServiceProvider) x5Var.u2.get();
                aVar4.f43742h = (in.swiggy.android.repositories.interfaces.b) w1Var15.f40466k.get();
                aVar4.f43743i = (in.swiggy.android.commons.utils.a) w1Var15.f40467l.get();
                aVar4.f43744j = (in.swiggy.android.commonsui.utils.dls.i) w1Var15.L7.get();
                aVar4.f43745k = (in.swiggy.android.commonsui.utils.dls.j) w1Var15.K7.get();
                aVar4.f43746l = (in.swiggy.android.repositories.interfaces.a) w1Var15.o.get();
                aVar4.f43747m = (IFeatureFlags) w1Var15.f40463h.get();
                aVar4.n = (dagger.b) ((dagger.internal.c) f0Var5.f39574e).f27364a;
                aVar4.o = (in.swiggy.android.analytics.interfaces.a) w1Var15.N.get();
                return aVar4;
            case 17:
                a0 a0Var3 = (a0) bVar;
                in.swiggy.android.mxn.instamart.grid.viewModel.marker.b bVar3 = new in.swiggy.android.mxn.instamart.grid.viewModel.marker.b();
                w1 w1Var16 = (w1) a0Var3.b;
                bVar3.f59831d = (in.swiggy.android.mvvm.services.k) w1Var16.r.get();
                bVar3.f59838k = (in.swiggy.android.commons.utils.contextservice.c) w1Var16.t.get();
                bVar3.f59839l = (in.swiggy.android.analytics.interfaces.a) w1Var16.N.get();
                bVar3.p = (dagger.b) ((dagger.internal.c) a0Var3.f39300d).f27364a;
                return bVar3;
            case 18:
                in.swiggy.android.imCart.halfcard.flashSale.d dVar4 = new in.swiggy.android.imCart.halfcard.flashSale.d();
                w1 w1Var17 = (w1) ((o3) bVar).b;
                dVar4.f52350d = (in.swiggy.android.analytics.interfaces.a) w1Var17.N.get();
                dVar4.f52351e = (in.swiggy.android.mvvm.services.k) w1Var17.r.get();
                dVar4.f52352f = (in.swiggy.android.commonsui.utils.dls.j) w1Var17.K7.get();
                dVar4.f52353g = (in.swiggy.android.commonsui.utils.dls.i) w1Var17.L7.get();
                dVar4.f52354h = (IFeatureFlags) w1Var17.f40463h.get();
                return dVar4;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.imCart.halfcard.flashSale.d dVar5 = new in.swiggy.android.imCart.halfcard.flashSale.d();
                w1 w1Var18 = (w1) ((o3) bVar).b;
                dVar5.f52350d = (in.swiggy.android.analytics.interfaces.a) w1Var18.N.get();
                dVar5.f52351e = (in.swiggy.android.mvvm.services.k) w1Var18.r.get();
                dVar5.f52352f = (in.swiggy.android.commonsui.utils.dls.j) w1Var18.K7.get();
                dVar5.f52353g = (in.swiggy.android.commonsui.utils.dls.i) w1Var18.L7.get();
                dVar5.f52354h = (IFeatureFlags) w1Var18.f40463h.get();
                return dVar5;
            case 20:
                in.swiggy.android.feature.kycDownloader.l lVar = new in.swiggy.android.feature.kycDownloader.l();
                w1 w1Var19 = (w1) ((o3) bVar).b;
                lVar.f49230a = (in.swiggy.android.mvvm.services.k) w1Var19.r.get();
                lVar.b = (in.swiggy.android.analytics.newrelic.b) w1Var19.f40465j.get();
                return lVar;
            case 21:
                in.swiggy.android.feature.kycDownloader.l lVar2 = new in.swiggy.android.feature.kycDownloader.l();
                w1 w1Var20 = (w1) ((o3) bVar).b;
                lVar2.f49230a = (in.swiggy.android.mvvm.services.k) w1Var20.r.get();
                lVar2.b = (in.swiggy.android.analytics.newrelic.b) w1Var20.f40465j.get();
                return lVar2;
            case 22:
                in.swiggy.android.feature.kycDownloader.l lVar3 = new in.swiggy.android.feature.kycDownloader.l();
                w1 w1Var21 = (w1) ((o3) bVar).b;
                lVar3.f49230a = (in.swiggy.android.mvvm.services.k) w1Var21.r.get();
                lVar3.b = (in.swiggy.android.analytics.newrelic.b) w1Var21.f40465j.get();
                return lVar3;
            case 23:
                in.swiggy.android.feature.kycDownloader.l lVar4 = new in.swiggy.android.feature.kycDownloader.l();
                w1 w1Var22 = (w1) ((o3) bVar).b;
                lVar4.f49230a = (in.swiggy.android.mvvm.services.k) w1Var22.r.get();
                lVar4.b = (in.swiggy.android.analytics.newrelic.b) w1Var22.f40465j.get();
                return lVar4;
            case 24:
                f0 f0Var6 = (f0) bVar;
                in.swiggy.android.dish.pdp.viewmodels.a aVar5 = new in.swiggy.android.dish.pdp.viewmodels.a();
                w1 w1Var23 = f0Var6.b;
                aVar5.f43738d = (in.swiggy.android.mvvm.services.k) w1Var23.r.get();
                aVar5.f43739e = (in.swiggy.android.commons.utils.contextservice.c) w1Var23.t.get();
                aVar5.f43740f = (SharedPreferences) w1Var23.f40459d.get();
                u2 u2Var = (u2) f0Var6.f39572c;
                aVar5.f43741g = (ICartServiceProvider) u2Var.f40374m.get();
                aVar5.f43742h = (in.swiggy.android.repositories.interfaces.b) w1Var23.f40466k.get();
                aVar5.f43743i = (in.swiggy.android.commons.utils.a) w1Var23.f40467l.get();
                aVar5.f43744j = (in.swiggy.android.commonsui.utils.dls.i) w1Var23.L7.get();
                aVar5.f43745k = (in.swiggy.android.commonsui.utils.dls.j) w1Var23.K7.get();
                aVar5.f43746l = (in.swiggy.android.repositories.interfaces.a) w1Var23.o.get();
                aVar5.f43747m = (IFeatureFlags) w1Var23.f40463h.get();
                aVar5.n = (dagger.b) ((dagger.internal.c) f0Var6.f39574e).f27364a;
                aVar5.o = (in.swiggy.android.analytics.interfaces.a) w1Var23.N.get();
                return aVar5;
            case 25:
                o3 o3Var = (o3) bVar;
                in.swiggy.android.feature.calendar.d dVar6 = new in.swiggy.android.feature.calendar.d();
                dVar6.f47813a = (in.swiggy.android.listingkit.interfaces.k) ((z3) o3Var.f40054c).f40692h.get();
                dVar6.b = (in.swiggy.android.analytics.interfaces.a) ((w1) o3Var.b).N.get();
                return dVar6;
            case 26:
                a0 a0Var4 = (a0) bVar;
                in.swiggy.android.dish.customisation.viewmodels.g gVar3 = new in.swiggy.android.dish.customisation.viewmodels.g();
                w1 w1Var24 = (w1) a0Var4.b;
                gVar3.f43432d = (in.swiggy.android.commons.utils.contextservice.c) w1Var24.t.get();
                gVar3.f43433e = (in.swiggy.android.mvvm.services.k) w1Var24.r.get();
                gVar3.f43434f = (dagger.b) ((dagger.internal.c) a0Var4.f39300d).f27364a;
                gVar3.f43435g = (in.swiggy.android.commons.utils.a) w1Var24.f40467l.get();
                gVar3.f43436h = (IFeatureFlags) w1Var24.f40463h.get();
                return gVar3;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.dish.customisation.viewmodels.s sVar3 = new in.swiggy.android.dish.customisation.viewmodels.s();
                w1 w1Var25 = (w1) ((o3) bVar).b;
                sVar3.Q = (in.swiggy.android.mvvm.services.k) w1Var25.r.get();
                sVar3.R = (in.swiggy.android.analytics.interfaces.a) w1Var25.N.get();
                sVar3.S = (in.swiggy.android.commons.utils.contextservice.c) w1Var25.t.get();
                sVar3.T = (SharedPreferences) w1Var25.f40459d.get();
                sVar3.U = (in.swiggy.android.apputils.f) w1Var25.H5.get();
                sVar3.V = (IFeatureFlags) w1Var25.f40463h.get();
                sVar3.X = (in.swiggy.android.differentialapps.b) w1Var25.s.get();
                sVar3.Y = (in.swiggy.android.commons.utils.a) w1Var25.f40467l.get();
                return sVar3;
            case 28:
                in.swiggy.android.dish.customisation.viewmodels.y yVar3 = new in.swiggy.android.dish.customisation.viewmodels.y();
                w1 w1Var26 = (w1) ((o3) bVar).b;
                yVar3.O = (in.swiggy.android.mvvm.services.k) w1Var26.r.get();
                yVar3.P = (in.swiggy.android.commons.utils.contextservice.c) w1Var26.t.get();
                yVar3.Q = (in.swiggy.android.analytics.interfaces.a) w1Var26.N.get();
                yVar3.R = (IFeatureFlags) w1Var26.f40463h.get();
                yVar3.S = (in.swiggy.android.differentialapps.b) w1Var26.s.get();
                yVar3.W = (in.swiggy.android.commons.utils.a) w1Var26.f40467l.get();
                return yVar3;
            default:
                in.swiggy.android.dish.customisation.viewmodels.f0 f0Var7 = new in.swiggy.android.dish.customisation.viewmodels.f0();
                w1 w1Var27 = (w1) ((o3) bVar).b;
                f0Var7.P = (in.swiggy.android.mvvm.services.k) w1Var27.r.get();
                f0Var7.Q = (in.swiggy.android.commons.utils.contextservice.c) w1Var27.t.get();
                f0Var7.R = (in.swiggy.android.analytics.interfaces.a) w1Var27.N.get();
                f0Var7.S = (in.swiggy.android.commons.utils.a) w1Var27.f40467l.get();
                f0Var7.T = (SharedPreferences) w1Var27.f40459d.get();
                f0Var7.U = (in.swiggy.android.differentialapps.b) w1Var27.s.get();
                f0Var7.V = (in.swiggy.android.apputils.c0) w1Var27.s3.get();
                f0Var7.W = (in.swiggy.android.apputils.f) w1Var27.H5.get();
                f0Var7.X = (IFeatureFlags) w1Var27.f40463h.get();
                return f0Var7;
        }
    }
}
