package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class g4 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39654a;
    public final dagger.android.b b;

    public /* synthetic */ g4(dagger.android.b bVar, int i2) {
        this.f39654a = i2;
        this.b = bVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f39654a;
        dagger.android.b bVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.menupage.subpages.couponcard.fragment.b bVar2 = new in.swiggy.android.menupage.subpages.couponcard.fragment.b();
                w1 w1Var = (w1) ((o3) bVar).b;
                bVar2.f56560d = w1Var.v0();
                bVar2.f56561e = (dagger.b) w1Var.F7.f27364a;
                bVar2.f56562f = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                bVar2.f56563g = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                bVar2.f56564h = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                return bVar2;
            case 1:
                f0 f0Var = (f0) bVar;
                in.swiggy.android.dish.pdp.viewmodels.a aVar = new in.swiggy.android.dish.pdp.viewmodels.a();
                w1 w1Var2 = f0Var.b;
                aVar.f43738d = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                aVar.f43739e = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                aVar.f43740f = (SharedPreferences) w1Var2.f40459d.get();
                v2 v2Var = (v2) f0Var.f39572c;
                aVar.f43741g = (ICartServiceProvider) v2Var.f40423l.get();
                aVar.f43742h = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
                aVar.f43743i = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
                aVar.f43744j = (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get();
                aVar.f43745k = (in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get();
                aVar.f43746l = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
                aVar.f43747m = (IFeatureFlags) w1Var2.f40463h.get();
                aVar.n = (dagger.b) ((dagger.internal.c) f0Var.f39574e).f27364a;
                aVar.o = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                return aVar;
            case 2:
                in.swiggy.android.menupage.subpages.pockethero.c cVar = new in.swiggy.android.menupage.subpages.pockethero.c();
                w1 w1Var3 = (w1) ((o3) bVar).b;
                cVar.f56656d = (in.swiggy.android.cappingsdk.b) w1Var3.U7.get();
                cVar.f56657e = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                cVar.f56658f = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                cVar.f56659g = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                return cVar;
            case 3:
                in.swiggy.android.menupage.subpages.couponcard.fragment.b bVar3 = new in.swiggy.android.menupage.subpages.couponcard.fragment.b();
                w1 w1Var4 = (w1) ((o3) bVar).b;
                bVar3.f56560d = w1Var4.v0();
                bVar3.f56561e = (dagger.b) w1Var4.F7.f27364a;
                bVar3.f56562f = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                bVar3.f56563g = (in.swiggy.koordinates.compass.core.b) w1Var4.v.get();
                bVar3.f56564h = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                return bVar3;
            case 4:
                a0 a0Var = (a0) bVar;
                in.swiggy.android.dish.customisation.viewmodels.g gVar = new in.swiggy.android.dish.customisation.viewmodels.g();
                w1 w1Var5 = (w1) a0Var.b;
                gVar.f43432d = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                gVar.f43433e = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                gVar.f43434f = (dagger.b) ((dagger.internal.c) a0Var.f39300d).f27364a;
                gVar.f43435g = (in.swiggy.android.commons.utils.a) w1Var5.f40467l.get();
                gVar.f43436h = (IFeatureFlags) w1Var5.f40463h.get();
                return gVar;
            case 5:
                in.swiggy.android.dish.customisation.viewmodels.s sVar = new in.swiggy.android.dish.customisation.viewmodels.s();
                w1 w1Var6 = (w1) ((o3) bVar).b;
                sVar.Q = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                sVar.R = (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get();
                sVar.S = (in.swiggy.android.commons.utils.contextservice.c) w1Var6.t.get();
                sVar.T = (SharedPreferences) w1Var6.f40459d.get();
                sVar.U = (in.swiggy.android.apputils.f) w1Var6.H5.get();
                sVar.V = (IFeatureFlags) w1Var6.f40463h.get();
                sVar.X = (in.swiggy.android.differentialapps.b) w1Var6.s.get();
                sVar.Y = (in.swiggy.android.commons.utils.a) w1Var6.f40467l.get();
                return sVar;
            case 6:
                q qVar = (q) bVar;
                in.swiggy.android.dish.pdp.viewmodels.a aVar2 = new in.swiggy.android.dish.pdp.viewmodels.a();
                w1 w1Var7 = qVar.b;
                aVar2.f43738d = (in.swiggy.android.mvvm.services.k) w1Var7.r.get();
                aVar2.f43739e = (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get();
                aVar2.f43740f = (SharedPreferences) w1Var7.f40459d.get();
                aVar2.f43741g = (ICartServiceProvider) ((n4) qVar.f40162e).z.get();
                aVar2.f43742h = (in.swiggy.android.repositories.interfaces.b) w1Var7.f40466k.get();
                aVar2.f43743i = (in.swiggy.android.commons.utils.a) w1Var7.f40467l.get();
                aVar2.f43744j = (in.swiggy.android.commonsui.utils.dls.i) w1Var7.L7.get();
                aVar2.f43745k = (in.swiggy.android.commonsui.utils.dls.j) w1Var7.K7.get();
                aVar2.f43746l = (in.swiggy.android.repositories.interfaces.a) w1Var7.o.get();
                aVar2.f43747m = (IFeatureFlags) w1Var7.f40463h.get();
                aVar2.n = (dagger.b) ((dagger.internal.c) qVar.f40161d).f27364a;
                aVar2.o = (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get();
                return aVar2;
            case 7:
                in.swiggy.android.dish.customisation.viewmodels.y yVar = new in.swiggy.android.dish.customisation.viewmodels.y();
                w1 w1Var8 = (w1) ((o3) bVar).b;
                yVar.O = (in.swiggy.android.mvvm.services.k) w1Var8.r.get();
                yVar.P = (in.swiggy.android.commons.utils.contextservice.c) w1Var8.t.get();
                yVar.Q = (in.swiggy.android.analytics.interfaces.a) w1Var8.N.get();
                yVar.R = (IFeatureFlags) w1Var8.f40463h.get();
                yVar.S = (in.swiggy.android.differentialapps.b) w1Var8.s.get();
                yVar.W = (in.swiggy.android.commons.utils.a) w1Var8.f40467l.get();
                return yVar;
            case 8:
                in.swiggy.android.dish.customisation.viewmodels.f0 f0Var2 = new in.swiggy.android.dish.customisation.viewmodels.f0();
                w1 w1Var9 = (w1) ((o3) bVar).b;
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
            case 9:
                in.swiggy.android.imCart.halfcard.flashSale.d dVar = new in.swiggy.android.imCart.halfcard.flashSale.d();
                w1 w1Var10 = (w1) ((o3) bVar).b;
                dVar.f52350d = (in.swiggy.android.analytics.interfaces.a) w1Var10.N.get();
                dVar.f52351e = (in.swiggy.android.mvvm.services.k) w1Var10.r.get();
                dVar.f52352f = (in.swiggy.android.commonsui.utils.dls.j) w1Var10.K7.get();
                dVar.f52353g = (in.swiggy.android.commonsui.utils.dls.i) w1Var10.L7.get();
                dVar.f52354h = (IFeatureFlags) w1Var10.f40463h.get();
                return dVar;
            case 10:
                in.swiggy.android.menupage.subpages.pockethero.c cVar2 = new in.swiggy.android.menupage.subpages.pockethero.c();
                w1 w1Var11 = (w1) ((k4) bVar).f39835c;
                cVar2.f56656d = (in.swiggy.android.cappingsdk.b) w1Var11.U7.get();
                cVar2.f56657e = (in.swiggy.android.commons.utils.contextservice.c) w1Var11.t.get();
                cVar2.f56658f = (in.swiggy.android.mvvm.services.k) w1Var11.r.get();
                cVar2.f56659g = (in.swiggy.android.analytics.interfaces.a) w1Var11.N.get();
                return cVar2;
            case 11:
                in.swiggy.android.dish.customisation.viewmodels.s sVar2 = new in.swiggy.android.dish.customisation.viewmodels.s();
                w1 w1Var12 = (w1) ((k4) bVar).f39835c;
                sVar2.Q = (in.swiggy.android.mvvm.services.k) w1Var12.r.get();
                sVar2.R = (in.swiggy.android.analytics.interfaces.a) w1Var12.N.get();
                sVar2.S = (in.swiggy.android.commons.utils.contextservice.c) w1Var12.t.get();
                sVar2.T = (SharedPreferences) w1Var12.f40459d.get();
                sVar2.U = (in.swiggy.android.apputils.f) w1Var12.H5.get();
                sVar2.V = (IFeatureFlags) w1Var12.f40463h.get();
                sVar2.X = (in.swiggy.android.differentialapps.b) w1Var12.s.get();
                sVar2.Y = (in.swiggy.android.commons.utils.a) w1Var12.f40467l.get();
                return sVar2;
            case 12:
                in.swiggy.android.dish.customisation.viewmodels.y yVar2 = new in.swiggy.android.dish.customisation.viewmodels.y();
                w1 w1Var13 = (w1) ((k4) bVar).f39835c;
                yVar2.O = (in.swiggy.android.mvvm.services.k) w1Var13.r.get();
                yVar2.P = (in.swiggy.android.commons.utils.contextservice.c) w1Var13.t.get();
                yVar2.Q = (in.swiggy.android.analytics.interfaces.a) w1Var13.N.get();
                yVar2.R = (IFeatureFlags) w1Var13.f40463h.get();
                yVar2.S = (in.swiggy.android.differentialapps.b) w1Var13.s.get();
                yVar2.W = (in.swiggy.android.commons.utils.a) w1Var13.f40467l.get();
                return yVar2;
            case 13:
                k4 k4Var = (k4) bVar;
                in.swiggy.android.mxn.instamart.grid.viewModel.marker.b bVar4 = new in.swiggy.android.mxn.instamart.grid.viewModel.marker.b();
                w1 w1Var14 = (w1) k4Var.f39835c;
                bVar4.f59831d = (in.swiggy.android.mvvm.services.k) w1Var14.r.get();
                bVar4.f59838k = (in.swiggy.android.commons.utils.contextservice.c) w1Var14.t.get();
                bVar4.f59839l = (in.swiggy.android.analytics.interfaces.a) w1Var14.N.get();
                bVar4.p = (dagger.b) ((y4) k4Var.b).f2.f27364a;
                return bVar4;
            case 14:
                in.swiggy.android.imCart.halfcard.flashSale.d dVar2 = new in.swiggy.android.imCart.halfcard.flashSale.d();
                w1 w1Var15 = (w1) ((k4) bVar).f39835c;
                dVar2.f52350d = (in.swiggy.android.analytics.interfaces.a) w1Var15.N.get();
                dVar2.f52351e = (in.swiggy.android.mvvm.services.k) w1Var15.r.get();
                dVar2.f52352f = (in.swiggy.android.commonsui.utils.dls.j) w1Var15.K7.get();
                dVar2.f52353g = (in.swiggy.android.commonsui.utils.dls.i) w1Var15.L7.get();
                dVar2.f52354h = (IFeatureFlags) w1Var15.f40463h.get();
                return dVar2;
            case 15:
                in.swiggy.android.dish.customisation.viewmodels.f0 f0Var3 = new in.swiggy.android.dish.customisation.viewmodels.f0();
                w1 w1Var16 = (w1) ((k4) bVar).f39835c;
                f0Var3.P = (in.swiggy.android.mvvm.services.k) w1Var16.r.get();
                f0Var3.Q = (in.swiggy.android.commons.utils.contextservice.c) w1Var16.t.get();
                f0Var3.R = (in.swiggy.android.analytics.interfaces.a) w1Var16.N.get();
                f0Var3.S = (in.swiggy.android.commons.utils.a) w1Var16.f40467l.get();
                f0Var3.T = (SharedPreferences) w1Var16.f40459d.get();
                f0Var3.U = (in.swiggy.android.differentialapps.b) w1Var16.s.get();
                f0Var3.V = (in.swiggy.android.apputils.c0) w1Var16.s3.get();
                f0Var3.W = (in.swiggy.android.apputils.f) w1Var16.H5.get();
                f0Var3.X = (IFeatureFlags) w1Var16.f40463h.get();
                return f0Var3;
            case 16:
                a0 a0Var2 = (a0) bVar;
                in.swiggy.android.dish.customisation.viewmodels.g gVar2 = new in.swiggy.android.dish.customisation.viewmodels.g();
                w1 w1Var17 = (w1) a0Var2.b;
                gVar2.f43432d = (in.swiggy.android.commons.utils.contextservice.c) w1Var17.t.get();
                gVar2.f43433e = (in.swiggy.android.mvvm.services.k) w1Var17.r.get();
                gVar2.f43434f = (dagger.b) ((dagger.internal.c) a0Var2.f39300d).f27364a;
                gVar2.f43435g = (in.swiggy.android.commons.utils.a) w1Var17.f40467l.get();
                gVar2.f43436h = (IFeatureFlags) w1Var17.f40463h.get();
                return gVar2;
            case 17:
                in.swiggy.android.dish.customisation.viewmodels.s sVar3 = new in.swiggy.android.dish.customisation.viewmodels.s();
                w1 w1Var18 = (w1) ((k4) bVar).f39835c;
                sVar3.Q = (in.swiggy.android.mvvm.services.k) w1Var18.r.get();
                sVar3.R = (in.swiggy.android.analytics.interfaces.a) w1Var18.N.get();
                sVar3.S = (in.swiggy.android.commons.utils.contextservice.c) w1Var18.t.get();
                sVar3.T = (SharedPreferences) w1Var18.f40459d.get();
                sVar3.U = (in.swiggy.android.apputils.f) w1Var18.H5.get();
                sVar3.V = (IFeatureFlags) w1Var18.f40463h.get();
                sVar3.X = (in.swiggy.android.differentialapps.b) w1Var18.s.get();
                sVar3.Y = (in.swiggy.android.commons.utils.a) w1Var18.f40467l.get();
                return sVar3;
            case 18:
                in.swiggy.android.dish.customisation.viewmodels.y yVar3 = new in.swiggy.android.dish.customisation.viewmodels.y();
                w1 w1Var19 = (w1) ((k4) bVar).f39835c;
                yVar3.O = (in.swiggy.android.mvvm.services.k) w1Var19.r.get();
                yVar3.P = (in.swiggy.android.commons.utils.contextservice.c) w1Var19.t.get();
                yVar3.Q = (in.swiggy.android.analytics.interfaces.a) w1Var19.N.get();
                yVar3.R = (IFeatureFlags) w1Var19.f40463h.get();
                yVar3.S = (in.swiggy.android.differentialapps.b) w1Var19.s.get();
                yVar3.W = (in.swiggy.android.commons.utils.a) w1Var19.f40467l.get();
                return yVar3;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.dish.customisation.viewmodels.f0 f0Var4 = new in.swiggy.android.dish.customisation.viewmodels.f0();
                w1 w1Var20 = (w1) ((k4) bVar).f39835c;
                f0Var4.P = (in.swiggy.android.mvvm.services.k) w1Var20.r.get();
                f0Var4.Q = (in.swiggy.android.commons.utils.contextservice.c) w1Var20.t.get();
                f0Var4.R = (in.swiggy.android.analytics.interfaces.a) w1Var20.N.get();
                f0Var4.S = (in.swiggy.android.commons.utils.a) w1Var20.f40467l.get();
                f0Var4.T = (SharedPreferences) w1Var20.f40459d.get();
                f0Var4.U = (in.swiggy.android.differentialapps.b) w1Var20.s.get();
                f0Var4.V = (in.swiggy.android.apputils.c0) w1Var20.s3.get();
                f0Var4.W = (in.swiggy.android.apputils.f) w1Var20.H5.get();
                f0Var4.X = (IFeatureFlags) w1Var20.f40463h.get();
                return f0Var4;
            case 20:
                a0 a0Var3 = (a0) bVar;
                in.swiggy.android.dish.customisation.viewmodels.g gVar3 = new in.swiggy.android.dish.customisation.viewmodels.g();
                w1 w1Var21 = (w1) a0Var3.b;
                gVar3.f43432d = (in.swiggy.android.commons.utils.contextservice.c) w1Var21.t.get();
                gVar3.f43433e = (in.swiggy.android.mvvm.services.k) w1Var21.r.get();
                gVar3.f43434f = (dagger.b) ((dagger.internal.c) a0Var3.f39300d).f27364a;
                gVar3.f43435g = (in.swiggy.android.commons.utils.a) w1Var21.f40467l.get();
                gVar3.f43436h = (IFeatureFlags) w1Var21.f40463h.get();
                return gVar3;
            case 21:
                in.swiggy.android.dish.customisation.viewmodels.s sVar4 = new in.swiggy.android.dish.customisation.viewmodels.s();
                w1 w1Var22 = (w1) ((k4) bVar).f39835c;
                sVar4.Q = (in.swiggy.android.mvvm.services.k) w1Var22.r.get();
                sVar4.R = (in.swiggy.android.analytics.interfaces.a) w1Var22.N.get();
                sVar4.S = (in.swiggy.android.commons.utils.contextservice.c) w1Var22.t.get();
                sVar4.T = (SharedPreferences) w1Var22.f40459d.get();
                sVar4.U = (in.swiggy.android.apputils.f) w1Var22.H5.get();
                sVar4.V = (IFeatureFlags) w1Var22.f40463h.get();
                sVar4.X = (in.swiggy.android.differentialapps.b) w1Var22.s.get();
                sVar4.Y = (in.swiggy.android.commons.utils.a) w1Var22.f40467l.get();
                return sVar4;
            case 22:
                in.swiggy.android.imCart.halfcard.flashSale.d dVar3 = new in.swiggy.android.imCart.halfcard.flashSale.d();
                w1 w1Var23 = (w1) ((k4) bVar).f39835c;
                dVar3.f52350d = (in.swiggy.android.analytics.interfaces.a) w1Var23.N.get();
                dVar3.f52351e = (in.swiggy.android.mvvm.services.k) w1Var23.r.get();
                dVar3.f52352f = (in.swiggy.android.commonsui.utils.dls.j) w1Var23.K7.get();
                dVar3.f52353g = (in.swiggy.android.commonsui.utils.dls.i) w1Var23.L7.get();
                dVar3.f52354h = (IFeatureFlags) w1Var23.f40463h.get();
                return dVar3;
            case 23:
                in.swiggy.android.searchresults.instamartfeedback.d dVar4 = new in.swiggy.android.searchresults.instamartfeedback.d();
                w1 w1Var24 = (w1) ((k4) bVar).f39835c;
                dVar4.f64048e = (in.swiggy.android.commonsui.utils.dls.j) w1Var24.K7.get();
                dVar4.f64049f = (in.swiggy.android.mvvm.services.k) w1Var24.r.get();
                dVar4.f64050g = (in.swiggy.android.analytics.interfaces.a) w1Var24.N.get();
                return dVar4;
            case 24:
                in.swiggy.android.dish.customisation.viewmodels.y yVar4 = new in.swiggy.android.dish.customisation.viewmodels.y();
                w1 w1Var25 = (w1) ((k4) bVar).f39835c;
                yVar4.O = (in.swiggy.android.mvvm.services.k) w1Var25.r.get();
                yVar4.P = (in.swiggy.android.commons.utils.contextservice.c) w1Var25.t.get();
                yVar4.Q = (in.swiggy.android.analytics.interfaces.a) w1Var25.N.get();
                yVar4.R = (IFeatureFlags) w1Var25.f40463h.get();
                yVar4.S = (in.swiggy.android.differentialapps.b) w1Var25.s.get();
                yVar4.W = (in.swiggy.android.commons.utils.a) w1Var25.f40467l.get();
                return yVar4;
            case 25:
                in.swiggy.android.dish.customisation.viewmodels.f0 f0Var5 = new in.swiggy.android.dish.customisation.viewmodels.f0();
                w1 w1Var26 = (w1) ((k4) bVar).f39835c;
                f0Var5.P = (in.swiggy.android.mvvm.services.k) w1Var26.r.get();
                f0Var5.Q = (in.swiggy.android.commons.utils.contextservice.c) w1Var26.t.get();
                f0Var5.R = (in.swiggy.android.analytics.interfaces.a) w1Var26.N.get();
                f0Var5.S = (in.swiggy.android.commons.utils.a) w1Var26.f40467l.get();
                f0Var5.T = (SharedPreferences) w1Var26.f40459d.get();
                f0Var5.U = (in.swiggy.android.differentialapps.b) w1Var26.s.get();
                f0Var5.V = (in.swiggy.android.apputils.c0) w1Var26.s3.get();
                f0Var5.W = (in.swiggy.android.apputils.f) w1Var26.H5.get();
                f0Var5.X = (IFeatureFlags) w1Var26.f40463h.get();
                return f0Var5;
            case 26:
                c5 c5Var = (c5) bVar;
                in.swiggy.android.dish.pdp.viewmodels.a aVar3 = new in.swiggy.android.dish.pdp.viewmodels.a();
                w1 w1Var27 = c5Var.b;
                aVar3.f43738d = (in.swiggy.android.mvvm.services.k) w1Var27.r.get();
                aVar3.f43739e = (in.swiggy.android.commons.utils.contextservice.c) w1Var27.t.get();
                aVar3.f43740f = (SharedPreferences) w1Var27.f40459d.get();
                x2 x2Var = (x2) c5Var.f39410d;
                aVar3.f43741g = (ICartServiceProvider) x2Var.I.get();
                aVar3.f43742h = (in.swiggy.android.repositories.interfaces.b) w1Var27.f40466k.get();
                aVar3.f43743i = (in.swiggy.android.commons.utils.a) w1Var27.f40467l.get();
                aVar3.f43744j = (in.swiggy.android.commonsui.utils.dls.i) w1Var27.L7.get();
                aVar3.f43745k = (in.swiggy.android.commonsui.utils.dls.j) w1Var27.K7.get();
                aVar3.f43746l = (in.swiggy.android.repositories.interfaces.a) w1Var27.o.get();
                aVar3.f43747m = (IFeatureFlags) w1Var27.f40463h.get();
                aVar3.n = (dagger.b) ((dagger.internal.c) c5Var.f39412f).f27364a;
                aVar3.o = (in.swiggy.android.analytics.interfaces.a) w1Var27.N.get();
                return aVar3;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                q qVar2 = (q) bVar;
                in.swiggy.android.dish.pdp.viewmodels.a aVar4 = new in.swiggy.android.dish.pdp.viewmodels.a();
                w1 w1Var28 = qVar2.b;
                aVar4.f43738d = (in.swiggy.android.mvvm.services.k) w1Var28.r.get();
                aVar4.f43739e = (in.swiggy.android.commons.utils.contextservice.c) w1Var28.t.get();
                aVar4.f43740f = (SharedPreferences) w1Var28.f40459d.get();
                c6 c6Var = (c6) qVar2.f40162e;
                aVar4.f43741g = (ICartServiceProvider) c6Var.s.get();
                aVar4.f43742h = (in.swiggy.android.repositories.interfaces.b) w1Var28.f40466k.get();
                aVar4.f43743i = (in.swiggy.android.commons.utils.a) w1Var28.f40467l.get();
                aVar4.f43744j = (in.swiggy.android.commonsui.utils.dls.i) w1Var28.L7.get();
                aVar4.f43745k = (in.swiggy.android.commonsui.utils.dls.j) w1Var28.K7.get();
                aVar4.f43746l = (in.swiggy.android.repositories.interfaces.a) w1Var28.o.get();
                aVar4.f43747m = (IFeatureFlags) w1Var28.f40463h.get();
                aVar4.n = (dagger.b) ((dagger.internal.c) qVar2.f40161d).f27364a;
                aVar4.o = (in.swiggy.android.analytics.interfaces.a) w1Var28.N.get();
                return aVar4;
            case 28:
                in.swiggy.android.searchresults.instamartfeedback.d dVar5 = new in.swiggy.android.searchresults.instamartfeedback.d();
                w1 w1Var29 = (w1) ((k4) bVar).f39835c;
                dVar5.f64048e = (in.swiggy.android.commonsui.utils.dls.j) w1Var29.K7.get();
                dVar5.f64049f = (in.swiggy.android.mvvm.services.k) w1Var29.r.get();
                dVar5.f64050g = (in.swiggy.android.analytics.interfaces.a) w1Var29.N.get();
                return dVar5;
            default:
                in.swiggy.android.imCart.halfcard.flashSale.d dVar6 = new in.swiggy.android.imCart.halfcard.flashSale.d();
                w1 w1Var30 = (w1) ((k4) bVar).f39835c;
                dVar6.f52350d = (in.swiggy.android.analytics.interfaces.a) w1Var30.N.get();
                dVar6.f52351e = (in.swiggy.android.mvvm.services.k) w1Var30.r.get();
                dVar6.f52352f = (in.swiggy.android.commonsui.utils.dls.j) w1Var30.K7.get();
                dVar6.f52353g = (in.swiggy.android.commonsui.utils.dls.i) w1Var30.L7.get();
                dVar6.f52354h = (IFeatureFlags) w1Var30.f40463h.get();
                return dVar6;
        }
    }
}
