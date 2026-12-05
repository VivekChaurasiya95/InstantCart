package in.swiggy.android.accounts.viewmodel;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.accounts.activity.AccountContainerActivity;
import in.swiggy.android.accounts.partnerRewards.PartnerConfigType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import in.swiggy.android.tejas.feature.edm.model.RatingSource;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m extends in.swiggy.android.base.a {
    public static final HashMap C3 = kotlin.collections.p0.e(new Pair("cartSource", "Reorder_Accounts"), new Pair("cartEntry", "Reorder_Accounts"));
    public final MutableLiveData A0;
    public final ObservableInt A1;
    public boolean A2;
    public final Lazy A3;
    public final b B2;
    public final f B3;
    public final MutableLiveData C0;
    public final ObservableInt C1;
    public final c C2;
    public final in.swiggy.android.accounts.fragmentservices.interfaces.a D;
    public boolean D2;
    public final in.swiggy.android.tejas.apiServices.f E;
    public final Lazy E2;
    public final in.swiggy.android.repositories.nps.service.a F;
    public a0 F2;
    public final in.swiggy.android.commoninterfaces.l G;
    public in.swiggy.android.accounts.inappupdate.a G2;
    public final SharedPreferences H;
    public q0 H2;
    public final in.swiggy.android.listingkit.interfaces.k I;
    public e0 I2;
    public final in.swiggy.android.commons.utils.a J;
    public v0 J2;
    public final androidx.camera.core.imagecapture.k K;
    public c0 K2;
    public final in.swiggy.android.tejas.feature.referral.a L;
    public final Lazy L2;
    public final in.swiggy.android.analytics_sdk.a M;
    public final Lazy M2;
    public final IFeatureFlags N;
    public final String N2;
    public final in.swiggy.android.analytics.interfaces.a O;
    public int O2;
    public final in.swiggy.android.accounts.servicelines.responsehandler.a P;
    public int P2;
    public final in.swiggy.android.differentialapps.b Q;
    public final boolean Q2;
    public final dagger.a R;
    public final boolean R2;
    public final in.swiggy.android.commoninterfaces.d S;
    public final boolean S2;
    public dagger.b T;
    public final ObservableInt T1;
    public final boolean T2;
    public dagger.b U;
    public final ObservableInt U1;
    public final boolean U2;
    public ICartServiceProvider V;
    public final ThemeType V1;
    public final boolean V2;
    public IMroCartService W;
    public final Lazy W1;
    public final Lazy W2;
    public in.swiggy.android.tejas.feature.referral.model.i X;
    public final Lazy X1;
    public final Lazy X2;
    public final ArrayList Y;
    public final ObservableField Y1;
    public final Lazy Y2;
    public final ArrayList Z;
    public boolean Z1;
    public final Lazy Z2;
    public int a2;
    public final Lazy a3;
    public int b2;
    public final Lazy b3;
    public final ArrayList c0;
    public final ObservableInt c1;
    public final ObservableField c2;
    public final Lazy c3;
    public final Lazy d2;
    public final Lazy d3;
    public final ObservableField e1;
    public final Lazy e2;
    public final Lazy e3;
    public final f f2;
    public final Lazy f3;
    public final ObservableInt g1;
    public final f g2;
    public final Lazy g3;
    public final f h2;
    public final f h3;
    public final f i2;
    public final Lazy i3;
    public final f j2;
    public final f j3;
    public final j k2;
    public final com.google.android.material.snackbar.e k3;
    public final j l2;
    public final com.google.android.exoplayer2.text.cea.i l3;
    public final j m2;
    public final Lazy m3;
    public final boolean n2;
    public final f n3;
    public final boolean o2;
    public final ArrayList o3;
    public o p0;
    public final ObservableInt p1;
    public final IconColor p2;
    public int p3;
    public final ObservableField q2;
    public in.swiggy.android.accounts.servicelines.s q3;
    public int r2;
    public in.swiggy.android.accounts.servicelines.s r3;
    public boolean s2;
    public String s3;
    public boolean t2;
    public long t3;
    public boolean u2;
    public final Lazy u3;
    public boolean v2;
    public final ObservableField v3;
    public long w2;
    public final MutableLiveData w3;
    public final ObservableInt x1;
    public final ObservableField x2;
    public final MutableLiveData x3;
    public final ObservableInt y1;
    public final ObservableField y2;
    public final MutableLiveData y3;
    public final ObservableField z2;
    public final f z3;

    public m(in.swiggy.android.accounts.fragmentservices.interfaces.a aVar, in.swiggy.android.tejas.apiServices.f fVar, in.swiggy.android.repositories.nps.service.a aVar2, in.swiggy.android.commoninterfaces.l lVar, SharedPreferences sharedPreferences, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.commons.utils.a aVar3, androidx.camera.core.imagecapture.k kVar2, in.swiggy.android.tejas.feature.referral.a aVar4, in.swiggy.android.analytics_sdk.a aVar5, IFeatureFlags iFeatureFlags, in.swiggy.android.analytics.interfaces.a aVar6, in.swiggy.android.accounts.servicelines.responsehandler.a aVar7, in.swiggy.android.differentialapps.b bVar, dagger.a aVar8, in.swiggy.android.commoninterfaces.d dVar) {
        aVar.getClass();
        fVar.getClass();
        aVar2.getClass();
        lVar.getClass();
        sharedPreferences.getClass();
        kVar.getClass();
        aVar3.getClass();
        aVar5.getClass();
        iFeatureFlags.getClass();
        aVar6.getClass();
        aVar7.getClass();
        bVar.getClass();
        aVar8.getClass();
        dVar.getClass();
        this.D = aVar;
        this.E = fVar;
        this.F = aVar2;
        this.G = lVar;
        this.H = sharedPreferences;
        this.I = kVar;
        this.J = aVar3;
        this.K = kVar2;
        this.L = aVar4;
        this.M = aVar5;
        this.N = iFeatureFlags;
        this.O = aVar6;
        this.P = aVar7;
        this.Q = bVar;
        this.R = aVar8;
        this.S = dVar;
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.c0 = new ArrayList();
        int i2 = 0;
        this.p0 = new o(0);
        MutableLiveData mutableLiveData = new MutableLiveData(new o(0));
        this.A0 = mutableLiveData;
        this.C0 = mutableLiveData;
        this.c1 = new ObservableInt(in.swiggy.android.commonsui.ui.f.white);
        this.e1 = new ObservableField();
        this.g1 = new ObservableInt(in.swiggy.android.commonsui.ui.f.blackGrape100);
        int i3 = 4;
        this.p1 = new ObservableInt(4);
        this.x1 = new ObservableInt(0);
        this.y1 = new ObservableInt(8);
        this.A1 = new ObservableInt(0);
        this.C1 = new ObservableInt(0);
        ObservableInt observableInt = new ObservableInt(8);
        this.T1 = observableInt;
        this.U1 = new ObservableInt(0);
        ThemeType themeType = ThemeType.DEFAULT;
        this.V1 = themeType;
        int i4 = 25;
        this.W1 = LazyKt.lazy(new f(this, i4));
        this.X1 = LazyKt.lazy(new b(this, 22));
        com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar3).a());
        int i5 = 3;
        this.Y1 = new ObservableField(new in.swiggy.android.accounts.help.b(false, null, false, false, themeType, new in.swiggy.android.accounts.servicelines.o(i5), new in.swiggy.android.accounts.servicelines.o(i3), observableInt));
        Boolean bool = Boolean.FALSE;
        this.c2 = new ObservableField("");
        this.d2 = LazyKt.lazy(new f(this, 13));
        this.e2 = LazyKt.lazy(new f(this, 14));
        this.f2 = new f(this, 15);
        this.g2 = new f(this, 16);
        this.h2 = new f(this, 17);
        this.i2 = new f(this, 18);
        int i6 = 27;
        this.j2 = new f(this, i6);
        int i7 = 1;
        this.k2 = new j(this, i7);
        this.l2 = new j(this, i3);
        this.m2 = new j(this, 8);
        this.n2 = true;
        this.o2 = true;
        this.p2 = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
        this.q2 = new ObservableField();
        this.x2 = new ObservableField(8);
        this.y2 = new ObservableField("");
        this.z2 = new ObservableField("");
        this.B2 = new b(this, 9);
        int i8 = 2;
        this.C2 = new c(this, i8);
        this.E2 = LazyKt.lazy(new b(this, 19));
        this.L2 = LazyKt.lazy(new b(this, 20));
        this.M2 = LazyKt.lazy(new b(this, 21));
        String value = iFeatureFlags.getValue("and_my_vouchers_deeplink");
        this.N2 = value == null ? "swiggy://webviewV2?webview_url=https://webviews.swiggy.com/portal-static-page/voucher_management/" : value;
        this.O2 = 9999;
        this.P2 = 9999;
        int i9 = 11;
        in.swiggy.android.accounts.components.ui.header.e eVar = new in.swiggy.android.accounts.components.ui.header.e(11);
        String str = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        this.Q2 = ((Boolean) A4("and_my_vouchers_new_tag_visibility", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, eVar)).booleanValue();
        this.R2 = ((Boolean) A4("and_enable_my_vouchers", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, new in.swiggy.android.accounts.components.ui.header.e(12))).booleanValue();
        this.S2 = ((Boolean) A4("enable_user_consent", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, new in.swiggy.android.accounts.components.ui.header.e(13))).booleanValue();
        this.T2 = ((Boolean) A4("and_enable_account_statement", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, new in.swiggy.android.accounts.components.ui.header.e(14))).booleanValue();
        String value2 = iFeatureFlags.getValue("enable_account_statement");
        this.U2 = com.facebook.appevents.j.O(value2 == null ? in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT : value2, false);
        String value3 = iFeatureFlags.getValue("enable_my_vouchers");
        this.V2 = com.facebook.appevents.j.O(value3 != null ? value3 : str, false);
        this.W2 = LazyKt.lazy(new b(this, 23));
        this.X2 = LazyKt.lazy(new b(this, 24));
        this.Y2 = LazyKt.lazy(new b(this, i4));
        this.Z2 = LazyKt.lazy(new b(this, 26));
        this.a3 = LazyKt.lazy(new b(this, i6));
        this.b3 = LazyKt.lazy(new b(this, 28));
        this.c3 = LazyKt.lazy(new b(this, 29));
        this.d3 = LazyKt.lazy(new f(this, i2));
        this.e3 = LazyKt.lazy(new f(this, i7));
        this.f3 = LazyKt.lazy(new f(this, i8));
        this.g3 = LazyKt.lazy(new f(this, i5));
        this.h3 = new f(this, i3);
        this.i3 = LazyKt.lazy(new f(this, 5));
        this.j3 = new f(this, 6);
        this.k3 = new com.google.android.material.snackbar.e(this, i9);
        this.l3 = new com.google.android.exoplayer2.text.cea.i(this, 19);
        this.m3 = LazyKt.lazy(new f(this, 7));
        this.n3 = new f(this, 8);
        this.o3 = new ArrayList();
        this.u3 = LazyKt.lazy(new f(this, 9));
        this.v3 = new ObservableField(bool);
        new MutableLiveData(bool);
        this.w3 = new MutableLiveData(bool);
        this.x3 = new MutableLiveData(bool);
        this.y3 = new MutableLiveData(Boolean.TRUE);
        this.z3 = new f(this, 10);
        this.A3 = LazyKt.lazy(new f(this, i9));
        this.B3 = new f(this, 12);
    }

    public static int H4(f0 f0Var, ArrayList arrayList) {
        int i2 = 0;
        if (f0Var == null) {
            int size = arrayList.size();
            while (i2 < size) {
                if (arrayList.get(i2) == null) {
                    return i2;
                }
                i2++;
            }
            return -1;
        }
        int size2 = arrayList.size();
        while (i2 < size2) {
            String str = f0Var.v;
            f0 f0Var2 = (f0) arrayList.get(i2);
            if (Intrinsics.e(str, f0Var2 != null ? f0Var2.v : null)) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0053 A[EDGE_INSN: B:12:0x0053->B:31:0x008c BREAK  A[LOOP:5: B:19:0x0069->B:27:0x0082]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf  */
    public static final void p4(m mVar, in.swiggy.android.accounts.servicelines.s sVar) {
        int size;
        int iIntValue;
        Object next;
        ArrayList arrayList = mVar.o3;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = mVar.p0.x.iterator();
        while (it.hasNext()) {
            arrayList2.add(((f0) it.next()).h4());
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((in.swiggy.android.accounts.servicelines.s) it2.next()).g());
        }
        int iH4 = H4(sVar.g(), arrayList3);
        int i2 = -1;
        if (arrayList2.size() == 0) {
            size = 0;
            break;
        }
        if (H4(sVar.g(), arrayList2) >= 0) {
            size = -1;
        } else {
            if (iH4 == 0) {
                size = 0;
                break;
            }
            Iterator it3 = arrayList2.iterator();
            size = 0;
            while (true) {
                if (!it3.hasNext()) {
                    size = arrayList2.size();
                    break;
                }
                Object next2 = it3.next();
                int i3 = size + 1;
                if (size < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                if (iH4 < H4((f0) next2, arrayList3)) {
                    if (size != 0) {
                        break;
                    }
                    size = 0;
                    break;
                }
                size = i3;
            }
        }
        if (size >= 0) {
            arrayList2.add(size, sVar.g().h4());
        }
        if (mVar.r3 == null) {
            String str = mVar.s3;
            if (str != null) {
                Iterator it4 = arrayList2.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    if (kotlin.text.x.q(((f0) it4.next()).v, str, true)) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                }
                Integer numValueOf = Integer.valueOf(i2);
                if (i2 < 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
            } else {
                iIntValue = 0;
            }
            int i5 = 0;
            for (Object obj : arrayList2) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                f0 f0Var = (f0) obj;
                if (i5 == iIntValue) {
                    Iterator it5 = arrayList.iterator();
                    do {
                        if (!it5.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it5.next();
                    } while (!Intrinsics.e(((in.swiggy.android.accounts.servicelines.s) next).g().v, f0Var.v));
                    in.swiggy.android.accounts.servicelines.s sVar2 = (in.swiggy.android.accounts.servicelines.s) next;
                    if (sVar2 == null) {
                        Object obj2 = arrayList.get(0);
                        obj2.getClass();
                        sVar2 = (in.swiggy.android.accounts.servicelines.s) obj2;
                    }
                    mVar.y5(sVar2);
                    f0Var.w = true;
                } else {
                    f0Var.w = false;
                }
                i5 = i6;
            }
        }
        o oVar = mVar.p0;
        mVar.p0 = new o(oVar.v, oVar.w, arrayList2, oVar.y, oVar.z, oVar.A, mVar.C2);
    }

    public static final void q4(m mVar) {
        int i2 = mVar.p3 + 1;
        mVar.p3 = i2;
        if (i2 >= mVar.o3.size()) {
            mVar.s3 = null;
            in.swiggy.android.tejas.apiServices.f fVar = mVar.E;
            in.swiggy.android.tejas.oldapi.c cVar = new in.swiggy.android.tejas.oldapi.c(new d(mVar, 0), new com.squareup.wire.a(4));
            io.reactivex.d<in.swiggy.android.tejas.oldapi.network.responses.n<in.swiggy.android.tejas.oldapi.models.help.d>> dVarA = fVar.k() ? fVar.f().a(0, 0, in.swiggy.android.tejas.oldapi.models.help.b.OPEN) : null;
            if (!fVar.k()) {
                dVarA = fVar.f().a(0, 0, in.swiggy.android.tejas.oldapi.models.help.b.OPEN).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
            }
            io.reactivex.d dVarJ = fVar.j(dVarA);
            in.swiggy.android.networkutils.e eVarI = fVar.i(cVar, null, null);
            dVarJ.a(eVarI);
            fVar.b().b(eVarI);
            o oVar = mVar.p0;
            if (oVar.A != 3) {
                oVar.A = 3;
                mVar.p0 = new o(oVar.v, oVar.w, oVar.x, oVar.y, oVar.z, 3, mVar.C2);
                mVar.s4();
                mVar.p5();
            }
        }
    }

    public static final void r4(m mVar, in.swiggy.android.accounts.servicelines.s sVar) {
        c cVar = mVar.C2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = mVar.o3;
        Iterator it = arrayList2.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            arrayList.addAll(((in.swiggy.android.accounts.servicelines.s) next).f29675k);
        }
        boolean zE = Intrinsics.e(sVar, mVar.q3);
        o oVar = mVar.p0;
        if (zE) {
            List list = oVar.v;
            List list2 = oVar.x;
            ArrayList arrayList3 = new ArrayList(sVar.f29676l);
            o oVar2 = mVar.p0;
            mVar.p0 = new o(list, arrayList, list2, arrayList3, oVar2.z, oVar2.A, cVar);
        } else {
            mVar.p0 = new o(oVar.v, arrayList, oVar.x, oVar.y, oVar.z, oVar.A, cVar);
        }
        if (mVar.p3 >= arrayList2.size()) {
            mVar.p0.A = 3;
            mVar.s4();
            mVar.P4();
            mVar.p5();
        }
    }

    public final Object A4(String str, String str2, Function1 function1) {
        String value = this.N.getValue(str);
        if (value != null) {
            str2 = value;
        }
        return function1.invoke(str2);
    }

    public void A5() {
    }

    public final u B4() {
        return (u) this.c3.getF87262a();
    }

    public boolean B5() {
        return ((in.swiggy.android.repositories.saveablecontexts.f) d4()).T() && ((in.swiggy.android.repositories.saveablecontexts.f) d4()).Q().booleanValue();
    }

    public s C4() {
        return null;
    }

    public boolean C5() {
        return ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I() != null;
    }

    public kotlinx.coroutines.flow.c0 D4() {
        return null;
    }

    public boolean D5() {
        return (!((in.swiggy.android.repositories.saveablecontexts.f) d4()).T() || ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I() == null || ((in.swiggy.android.repositories.saveablecontexts.f) d4()).Q().booleanValue()) ? false : true;
    }

    public Function0 E4() {
        return this.n3;
    }

    public boolean E5() {
        return false;
    }

    public x F4() {
        return (x) this.m3.getF87262a();
    }

    public s0 F5(in.swiggy.android.tejas.feature.referral.model.i iVar, boolean z) {
        iVar.getClass();
        in.swiggy.android.tejas.feature.referral.model.m referralTab = iVar.getReferralTab();
        String title = referralTab.getTitle();
        String subTitle = referralTab.getSubTitle();
        in.swiggy.android.tejas.feature.referral.model.e didYouKnowModel = referralTab.getDidYouKnowModel();
        String title2 = didYouKnowModel != null ? didYouKnowModel.getTitle() : null;
        in.swiggy.android.tejas.feature.referral.model.e didYouKnowModel2 = referralTab.getDidYouKnowModel();
        String subTitle2 = didYouKnowModel2 != null ? didYouKnowModel2.getSubTitle() : null;
        in.swiggy.android.commons.utils.contextservice.c cVarV3 = V3();
        in.swiggy.android.tejas.feature.referral.model.e didYouKnowModel3 = referralTab.getDidYouKnowModel();
        String strA = ((in.swiggy.android.commons.utils.contextservice.b) cVarV3).A(((in.swiggy.android.commons.utils.contextservice.b) cVarV3).r(), didYouKnowModel3 != null ? didYouKnowModel3.getImageId() : null);
        this.Q.getClass();
        return new s0(title, subTitle, title2, subTitle2, strA, (int) f4().s(in.swiggy.android.accounts.c.font_size_20sp), Integer.valueOf(in.swiggy.android.composer.c.ic_refer), new b(this, 2), new b(this, 3), z, null, false, null, null, 30720);
    }

    public final String G4(PartnerConfigType partnerConfigType) {
        int i2 = k.b[((in.swiggy.android.dependencyconfig.d) this.J).a().ordinal()];
        if (i2 == 1) {
            int i3 = k.f29731a[partnerConfigType.ordinal()];
            if (i3 == 1) {
                return "android_partner_rewards_enabled";
            }
            if (i3 == 2) {
                return "android_student_program_enabled";
            }
            if (i3 == 3) {
                return "android_corporate_program_enabled";
            }
            androidx.work.impl.model.p.j();
            return null;
        }
        if (i2 == 2) {
            int i4 = k.f29731a[partnerConfigType.ordinal()];
            if (i4 == 1) {
                return "im_shell_android_partner_rewards_enabled";
            }
            if (i4 == 2) {
                return "im_shell_android_student_program_enabled";
            }
            if (i4 == 3) {
                return "im_shell_android_corporate_program_enabled";
            }
            androidx.work.impl.model.p.j();
            return null;
        }
        if (i2 == 3) {
            int i5 = k.f29731a[partnerConfigType.ordinal()];
            if (i5 == 1) {
                return "do_shell_android_partner_rewards_enabled";
            }
            if (i5 == 2) {
                return "do_shell_android_student_program_enabled";
            }
            if (i5 == 3) {
                return "do_shell_android_corporate_program_enabled";
            }
            androidx.work.impl.model.p.j();
            return null;
        }
        if (i2 != 4) {
            androidx.work.impl.model.p.j();
            return null;
        }
        int i6 = k.f29731a[partnerConfigType.ordinal()];
        if (i6 == 1) {
            return "toing_shell_android_partner_rewards_enabled";
        }
        if (i6 == 2) {
            return "toing_shell_android_student_program_enabled";
        }
        if (i6 == 3) {
            return "toing_shell_android_corporate_program_enabled";
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public final String G5(int i2) {
        if (i2 == 10) {
            return "REQUIRES_UI_INTENT";
        }
        if (i2 == 11) {
            com.google.android.material.internal.l lVarA = this.M.a();
            this.S.getClass();
            String strValueOf = String.valueOf(1895);
            strValueOf.getClass();
            ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new com.moengage.richnotification.internal.builder.a(strValueOf, 8));
            return "RESTART APP";
        }
        switch (i2) {
            case 1:
                return "Pending...";
            case 2:
                return "Downloading...";
            case 3:
                return "INSTALLING";
            case 4:
                return "INSTALLED";
            case 5:
                return "RETRY";
            case 6:
                return "CANCELED";
            default:
                return "UNKNOWN";
        }
    }

    public final boolean H5() {
        if (this.A2 || !Intrinsics.e(((in.swiggy.android.repositories.saveablecontexts.f) d4()).N(), in.swiggy.android.tejas.commons.oldapi.utils.a.SUPER_TAG)) {
            return this.A2 && !Intrinsics.e(((in.swiggy.android.repositories.saveablecontexts.f) d4()).N(), in.swiggy.android.tejas.commons.oldapi.utils.a.SUPER_TAG);
        }
        return true;
    }

    public final String I4() {
        return (String) this.Y2.getF87262a();
    }

    public boolean J4() {
        return this.o2;
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) {
        String stringExtra;
        String stringExtra2;
        if (i2 == 9 && i3 == -1) {
            String str = "";
            if (intent == null || (stringExtra = intent.getStringExtra("guest_tid")) == null) {
                stringExtra = "";
            }
            if (intent != null && (stringExtra2 = intent.getStringExtra("guest_sid")) != null) {
                str = stringExtra2;
            }
            ((in.swiggy.android.accounts.fragmentservices.impl.f) this.D).c0(ViewModelKt.getViewModelScope(this), new AccountFragmentViewModel$onActivityResult$1(0, this, m.class, "applyPostLogoutAction", "applyPostLogoutAction()V", 0), stringExtra, str);
        }
    }

    public final int K4() {
        if (((in.swiggy.android.repositories.saveablecontexts.f) d4()).O()) {
            return in.swiggy.android.commonsui.ui.f.unboxing_data_color;
        }
        if ((((in.swiggy.android.repositories.saveablecontexts.f) d4()).Z() && ((in.swiggy.android.repositories.saveablecontexts.f) d4()).X().booleanValue()) || ((in.swiggy.android.repositories.saveablecontexts.f) d4()).Q().booleanValue()) {
            return ((in.swiggy.android.repositories.saveablecontexts.f) d4()).Q().booleanValue() ? in.swiggy.android.commonsui.ui.f.color_one_black_status_bar : in.swiggy.android.commonsui.ui.f.super_v3_bg_color;
        }
        return in.swiggy.android.commonsui.ui.f.white;
    }

    public final String L4() {
        return (String) this.W2.getF87262a();
    }

    public final String M4() {
        return (String) this.X2.getF87262a();
    }

    public in.swiggy.android.commoninterfaces.l N4() {
        return this.G;
    }

    public void O4() {
        com.google.android.material.internal.l lVarA = this.M.a();
        ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new com.moengage.richnotification.internal.j(lVarA, this.b2, 5));
    }

    @Override // in.swiggy.android.base.a, in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        in.swiggy.android.analytics.gtm.b.d(CLConstants.LABEL_ACCOUNT);
        super.P3();
        if (!this.s2) {
            SharedPreferences sharedPreferences = this.H;
            if (!sharedPreferences.getBoolean("refresh_profile", false)) {
                n5(false);
                return;
            }
            androidx.compose.ui.unit.a.s(sharedPreferences, "refresh_profile");
        }
        this.s2 = false;
        x4();
    }

    public final void P4() {
        boolean zA = this.F.a();
        ObservableField observableField = this.x2;
        if (!zA) {
            observableField.f(8);
            return;
        }
        observableField.f(0);
        String string = a4().getString("android_nps_min_number_order", "5");
        if (string == null) {
            string = "";
        }
        Integer numValueOf = Integer.valueOf(string);
        in.swiggy.android.accounts.servicelines.s sVar = this.q3;
        if ((sVar != null ? sVar.e() : 0) < numValueOf.intValue()) {
            observableField.f(8);
            return;
        }
        String string2 = a4().getString("android_survey_text_header", "");
        if (string2 == null) {
            string2 = "";
        }
        boolean zE0 = com.bumptech.glide.d.e0(string2);
        ObservableField observableField2 = this.y2;
        if (zE0) {
            String string3 = a4().getString("android_survey_text_header", "");
            if (string3 == null) {
                string3 = "";
            }
            observableField2.f(string3);
        } else {
            observableField2.f(f4().getString(in.swiggy.android.accounts.h.nps_header_text));
        }
        String string4 = a4().getString("android_survey_text_description", "");
        if (string4 == null) {
            string4 = "";
        }
        boolean zE1 = com.bumptech.glide.d.e0(string4);
        ObservableField observableField3 = this.z2;
        if (zE1) {
            String string5 = a4().getString("android_survey_text_description", "");
            observableField3.f(string5 != null ? string5 : "");
        } else {
            observableField3.f(f4().getString(in.swiggy.android.accounts.h.nps_body_text));
        }
        ((in.swiggy.android.analytics_sdk.d) this.M.a().b).a(new in.swiggy.android.accounts.servicelines.o(18));
    }

    public void Q4(ArrayList arrayList, boolean z) {
        String string = this.H.getString("android_dynamic_referral_banner_enable", "true");
        boolean z2 = Boolean.parseBoolean(string != null ? string : "true");
        ArrayList arrayList2 = this.Y;
        if (!z2) {
            s0 s0Var = (s0) this.b3.getF87262a();
            if (s0Var != null) {
                arrayList2.add(s0Var);
                return;
            }
            return;
        }
        if (!this.u2) {
            arrayList2.add((t0) this.E2.getF87262a());
            this.u2 = true;
            kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(new kotlinx.coroutines.flow.n(this.L.b(""), new AccountFragmentViewModel$callReferralCheckApi$1(this, null), 1), new AccountFragmentViewModel$callReferralCheckApi$2(this, null), 3), ViewModelKt.getViewModelScope(this));
        } else {
            in.swiggy.android.tejas.feature.referral.model.i iVar = this.X;
            if (iVar == null || !iVar.getIsValid()) {
                return;
            }
            this.Q.getClass();
            arrayList2.add(F5(iVar, z));
        }
    }

    public final void R4(Order order, int i2, ICartService iCartService) {
        String str = order.d().mId;
        if (str == null) {
            str = order.mRestaurantId;
        }
        ICartServiceProvider iCartServiceProvider = this.V;
        if (iCartServiceProvider == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        str.getClass();
        iCartServiceProvider.clearSiblingRestaurantCartsForMro(new CartServiceProviderContext(str, null, 2, null), order.c());
        iCartService.switchCart(CartType.REGULAR);
        iCartService.reorderFromPreviousOrder(order);
        iCartService.save();
        IMroCartService iMroCartService = this.W;
        if (iMroCartService == null) {
            Intrinsics.l("mroCartService");
            throw null;
        }
        iMroCartService.copyToDefaultCartService(iCartService);
        com.facebook.appevents.internal.e.P(a4(), "CART_FROM_REORDER", Boolean.TRUE);
        HashMap map = C3;
        map.put("selected_restaurant_id", str);
        ICartServiceProvider iCartServiceProvider2 = this.V;
        if (iCartServiceProvider2 == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        ICartServiceProvider.retainSelectedRestaurantIds$default(iCartServiceProvider2, null, kotlin.collections.z.c(str), 1, null);
        in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) this.D;
        Activity activity = fVar.f29601l.getActivity();
        activity.getClass();
        if (activity instanceof AccountContainerActivity) {
            in.swiggy.android.listingkit.interfaces.k kVar = fVar.w;
            if (kVar == null) {
                Intrinsics.l("clickActionDelegate");
                throw null;
            }
            in.swiggy.android.listingkit.interfaces.k.v(kVar, "web_cart", null, map, 2);
        }
        b4().k(new in.swiggy.android.analytics.attribution.b(this.B, "restaurant", order.mOrderId, in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.REORDER_XP_KEY, new in.swiggy.android.analytics.attribution.a(null, null, Integer.valueOf(i2), null, null, null, null, null, null, null, null, null, null, null, 16379), 32));
    }

    public final void S4() {
        int iB;
        StringBuilder sb = new StringBuilder();
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) this.J;
        if (com.bumptech.glide.d.Z(dVar.a()) || com.bumptech.glide.d.h0(dVar.a())) {
            dVar.f41467a.getClass();
            iB = 1895;
        } else {
            iB = dVar.b();
        }
        this.S.getClass();
        sb.append("4.122.0 (" + iB + ")");
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = Boolean.TRUE;
        if (bool.equals(bool2)) {
            sb.append("  release");
            sb.append("- " + f4().getString(in.swiggy.android.accounts.h.app_source_non_play_store));
        }
        this.q2.f(f4().d(in.swiggy.android.accounts.h.version_name, sb.toString()));
        if (!((in.swiggy.android.repositories.saveablecontexts.f) d4()).T()) {
            w4();
            return;
        }
        this.v3.f(bool2);
        t4();
        this.p0.A = 1;
        s4();
        if (Y4()) {
            this.c2.f("");
            l lVar = new l(this);
            d dVar2 = new d(this, 4);
            i iVar = new i(0);
            in.swiggy.android.tejas.apiServices.f fVar = this.E;
            io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.oldapi.models.refund.a>> dVarA = fVar.k() ? fVar.a().a() : null;
            if (!fVar.k()) {
                dVarA = fVar.a().a().p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
            }
            io.reactivex.d dVarJ = fVar.j(dVarA);
            in.swiggy.android.networkutils.e eVarI = fVar.i(lVar, dVar2, iVar);
            dVarJ.a(eVarI);
            fVar.b().b(eVarI);
        }
        if (this.t2) {
            v4();
        }
        ((in.swiggy.android.accounts.fragmentservices.impl.f) this.D).M(false);
    }

    public boolean T4(String str) {
        return !(this instanceof in.swiggy.android.accounts.toing.i);
    }

    public boolean U4() {
        return com.facebook.appevents.j.O(this.N.getValue("android_enable_bpa_fab_help_pill"), false) && ((in.swiggy.android.repositories.saveablecontexts.f) d4()).T();
    }

    public boolean V4() {
        return true;
    }

    public boolean W4() {
        return this.n2;
    }

    public boolean X4() {
        return this.V2;
    }

    public boolean Y4() {
        return com.facebook.appevents.j.O(a4().getString("android_refund_history_enabled", "true"), true);
    }

    public boolean Z4() {
        SharedPreferences sharedPreferencesA4 = a4();
        in.swiggy.android.commons.utils.a aVar = this.J;
        aVar.getClass();
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar;
        if (com.bumptech.glide.d.c0(dVar.a())) {
            String string = sharedPreferencesA4.getString("im_shell_ofo_share_address_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            return com.facebook.appevents.j.O(string != null ? string : "", false);
        }
        if (com.bumptech.glide.d.h0(dVar.a())) {
            String string2 = sharedPreferencesA4.getString("toing_ofo_share_address_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            return com.facebook.appevents.j.O(string2 != null ? string2 : "", com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        }
        String string3 = sharedPreferencesA4.getString("ofo_share_address_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        return com.facebook.appevents.j.O(string3 != null ? string3 : "", com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
    }

    public boolean a5() {
        return ((in.swiggy.android.repositories.saveablecontexts.f) d4()).Y();
    }

    public void b5() {
        Boolean boolP = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).P();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.e(boolP, bool) || Intrinsics.e(((in.swiggy.android.repositories.saveablecontexts.f) d4()).R(), bool)) {
            return;
        }
        Intrinsics.e(((in.swiggy.android.repositories.saveablecontexts.f) d4()).U(), bool);
    }

    public final String c5(String str) {
        return defpackage.w.m(str.concat(Boolean.valueOf(StringsKt.K(str, "?", false)).equals(Boolean.TRUE) ? "&" : "?"), "source_page=", this.B);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:40:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x0131  */
    public final void d5() {
        String string;
        String str;
        ArrayList<CTA> arrayListA;
        String header;
        String superType;
        String text;
        String str2;
        CTA cta;
        CTA cta2;
        if (C5()) {
            ArrayList arrayList = new ArrayList();
            int i2 = in.swiggy.android.accounts.d.ic_one_accounts;
            in.swiggy.android.tejas.feature.user.a0 a0VarI = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I();
            ArrayList arrayList2 = null;
            String text2 = (a0VarI == null || (cta2 = a0VarI.getCta()) == null) ? null : cta2.getText();
            if (text2 != null && text2.length() != 0) {
                in.swiggy.android.tejas.feature.user.a0 a0VarI2 = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I();
                string = (a0VarI2 == null || (cta = a0VarI2.getCta()) == null) ? null : cta.getText();
                if (string == null) {
                    str = "";
                }
                in.swiggy.android.accounts.components.data.header.i iVar = new in.swiggy.android.accounts.components.data.header.i(i2, str, new b(this, 16), new c(this, 1), new c(this, 3));
                in.swiggy.android.accounts.components.data.header.i iVar2 = new in.swiggy.android.accounts.components.data.header.i(in.swiggy.android.accounts.d.ic_redeem_coupon, f4().getString(in.swiggy.android.accounts.h.account_controller_3p_lable), new b(this, 17), new c(this, 4), new c(this, 5));
                arrayListA = in.swiggy.android.tejas.utils.i.a(((in.swiggy.android.repositories.saveablecontexts.f) d4()).I());
                if (arrayListA != null) {
                    arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayListA, 10));
                    for (CTA cta3 : arrayListA) {
                        int i3 = in.swiggy.android.accounts.d.ic_one_accounts;
                        text = cta3.getText();
                        if (text == null) {
                            str2 = "";
                        } else {
                            str2 = text;
                        }
                        arrayList2.add(new in.swiggy.android.accounts.components.data.header.i(i3, str2, new e(this, cta3, 0), new c(this, 6), new c(this, 7)));
                    }
                }
                arrayList.add(iVar);
                arrayList.add(iVar2);
                if (arrayList2 != null) {
                    kotlin.collections.f0.u(arrayList2, arrayList);
                }
                header = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getHeader();
                if (header == null) {
                    header = "";
                }
                String subTitle = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getSubTitle();
                String tag = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getTag();
                superType = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getSuperType();
                if (superType == null) {
                    superType = "";
                }
                this.K2 = new c0(header, subTitle, tag, arrayList, superType, this.D2, this.x3, this.y3, new h(this, arrayList, 2));
            }
            string = f4().getString(in.swiggy.android.accounts.h.account_controller_swiggy_one_lable);
            str = string;
            in.swiggy.android.accounts.components.data.header.i iVar3 = new in.swiggy.android.accounts.components.data.header.i(i2, str, new b(this, 16), new c(this, 1), new c(this, 3));
            in.swiggy.android.accounts.components.data.header.i iVar4 = new in.swiggy.android.accounts.components.data.header.i(in.swiggy.android.accounts.d.ic_redeem_coupon, f4().getString(in.swiggy.android.accounts.h.account_controller_3p_lable), new b(this, 17), new c(this, 4), new c(this, 5));
            arrayListA = in.swiggy.android.tejas.utils.i.a(((in.swiggy.android.repositories.saveablecontexts.f) d4()).I());
            if (arrayListA != null) {
                arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayListA, 10));
                while (r0.hasNext()) {
                    int i4 = in.swiggy.android.accounts.d.ic_one_accounts;
                    text = cta3.getText();
                    if (text == null) {
                        str2 = "";
                    } else {
                        str2 = text;
                    }
                    arrayList2.add(new in.swiggy.android.accounts.components.data.header.i(i4, str2, new e(this, cta3, 0), new c(this, 6), new c(this, 7)));
                }
            }
            arrayList.add(iVar3);
            arrayList.add(iVar4);
            if (arrayList2 != null) {
                kotlin.collections.f0.u(arrayList2, arrayList);
            }
            header = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getHeader();
            if (header == null) {
                header = "";
            }
            String subTitle2 = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getSubTitle();
            String tag2 = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getTag();
            superType = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getSuperType();
            if (superType == null) {
                superType = "";
            }
            this.K2 = new c0(header, subTitle2, tag2, arrayList, superType, this.D2, this.x3, this.y3, new h(this, arrayList, 2));
        }
    }

    public void e5(int i2) {
    }

    public final void f5() {
        CTA cta;
        String link;
        String userStatus;
        String superType;
        in.swiggy.android.tejas.feature.user.a0 a0VarI = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I();
        String tag = a0VarI != null ? a0VarI.getTag() : null;
        in.swiggy.android.tejas.feature.user.a0 a0VarI2 = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I();
        if (a0VarI2 == null || (cta = a0VarI2.getCta()) == null || (link = cta.getLink()) == null) {
            return;
        }
        in.swiggy.android.listingkit.interfaces.k.v(this.I, "deeplink", c5(link), null, 4);
        in.swiggy.android.tejas.feature.user.a0 a0VarI3 = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I();
        if (a0VarI3 == null || (userStatus = a0VarI3.getUserStatus()) == null) {
            userStatus = "";
        }
        in.swiggy.android.tejas.feature.user.a0 a0VarI4 = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I();
        if (a0VarI4 == null || (superType = a0VarI4.getSuperType()) == null) {
            superType = "";
        }
        com.google.android.material.internal.l lVarA = this.M.a();
        if (tag == null) {
            tag = "";
        }
        ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new in.swiggy.android.analytics_sdk.event.senders.kmm.a(tag, userStatus, superType, 3));
    }

    public final void g5() {
        in.swiggy.android.tejas.feature.user.a0 a0VarI = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I();
        String tag = a0VarI != null ? a0VarI.getTag() : null;
        String strF = in.swiggy.android.commons.utils.p.f(a4().getString("android_third_party_coupons_deeplink", "swiggy://webviewV2?payment_plugin=true&pushScreen=true&webview_url=https://webviews.swiggy.com/swiggy-one-subscription/home/"));
        if (strF != null) {
            in.swiggy.android.listingkit.interfaces.k.v(this.I, "deeplink", c5(strF), null, 4);
            com.google.android.material.internal.l lVarA = this.M.a();
            if (tag == null) {
                tag = "";
            }
            ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new com.moengage.richnotification.internal.builder.a(tag, 13));
        }
    }

    public final void h5() {
        ((in.swiggy.android.accounts.fragmentservices.impl.f) this.D).c0(ViewModelKt.getViewModelScope(this), new AccountFragmentViewModel$performLogout$1(0, this, m.class, "applyPostLogoutAction", "applyPostLogoutAction()V", 0), "", "");
    }

    public void i5() {
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.e1.f(f4().f(in.swiggy.android.dls.i.dls_ic_back_arrow_20dp));
        A5();
        this.D2 = com.facebook.appevents.j.O(a4().getString("android_third_party_coupons_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
        this.v.b(((in.swiggy.android.repositories.saveablecontexts.f) d4()).R.i(io.reactivex.android.schedulers.b.a()).l(new com.google.firebase.crashlytics.internal.concurrency.b(new c(this, 8), 17), new com.google.firebase.crashlytics.internal.concurrency.b(new in.swiggy.android.accounts.components.ui.header.e(15), 18)));
        this.v.b(((in.swiggy.android.repositories.saveablecontexts.f) d4()).Q.i(io.reactivex.android.schedulers.b.a()).l(new com.google.firebase.crashlytics.internal.concurrency.b(new c(this, 9), 19), new com.google.firebase.crashlytics.internal.concurrency.b(new in.swiggy.android.accounts.components.ui.header.e(16), 20)));
    }

    public final void j5() {
        String strG4 = G4(PartnerConfigType.PARTNER);
        IFeatureFlags iFeatureFlags = this.N;
        if (com.facebook.appevents.j.O(iFeatureFlags.getValue(strG4), false)) {
            in.swiggy.android.feature.account.partnerRewards.c cVarA = in.swiggy.android.accounts.partnerRewards.a.a(iFeatureFlags, "partner_rewards_config", "\n            {\n            \"title\": \"Partner ka Rewards\",\n            \"subtitle\": \"Earn rewards with every Swiggy order\",\n            \"newTagValid\": true, \"deeplink\": \"swiggy://fusion-landing?id=PARTNER_REWARDS_LISTING_PAGE\"\n            }\n        ");
            if ((cVarA != null ? cVarA.f47619d : null) == null) {
                if (cVarA != null) {
                    String str = cVarA.f47617a;
                    String str2 = cVarA.b;
                    boolean z = cVarA.f47618c;
                    str.getClass();
                    str2.getClass();
                    cVarA = new in.swiggy.android.feature.account.partnerRewards.c(str, str2, "swiggy://fusion-landing?id=PARTNER_REWARDS_LISTING_PAGE", z);
                } else {
                    cVarA = null;
                }
            }
            if (cVarA != null) {
                u4(cVarA, "click-partner-rewards", "impression-partner-rewards");
            }
        }
    }

    public final void k5(Order order, EdmRatingType edmRatingType, Integer num) {
        boolean z;
        order.getClass();
        in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) this.D;
        fVar.getClass();
        EdmRatingType.Companion companion = EdmRatingType.INSTANCE;
        EdmRatingType edmRatingType2 = EdmRatingType.restaurant;
        RatingSource ratingSource = RatingSource.ACCOUNT;
        companion.getClass();
        EdmRatingType.Companion.a(edmRatingType2, ratingSource);
        if ((order.a() && order.i()) || order.i()) {
            EdmRatingType.Companion.a(edmRatingType2, ratingSource);
            z = true;
        } else {
            if (order.a()) {
                edmRatingType2 = EdmRatingType.delivery;
                EdmRatingType.Companion.a(edmRatingType2, ratingSource);
            }
            z = false;
        }
        EdmRatingType edmRatingType3 = edmRatingType != null ? edmRatingType : edmRatingType2;
        in.swiggy.android.ratingkit.interfaces.a aVar = fVar.s;
        if (aVar == null) {
            Intrinsics.l("ratingLauncherUtility");
            throw null;
        }
        in.swiggy.android.mvvm.services.m mVar = fVar.f29601l;
        String str = order.mOrderId;
        str.getClass();
        ((in.swiggy.android.feature.rating.b) aVar).c(mVar, str, edmRatingType3, num != null ? num.intValue() : 0, z);
        dagger.a aVar2 = fVar.D;
        if (aVar2 == null) {
            Intrinsics.l("analyticsSDK");
            throw null;
        }
        com.google.android.material.internal.l lVarA = ((in.swiggy.android.analytics_sdk.a) aVar2.get()).a();
        String str2 = order.mOrderId;
        String strName = z ? "order" : edmRatingType3.name();
        strName.getClass();
        ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new com.moengage.core.internal.i(str2, strName, 7));
    }

    @Override // in.swiggy.android.base.g
    public final void l4(Bundle bundle) {
        this.y1.f(Intrinsics.e(bundle != null ? Boolean.valueOf(bundle.getBoolean("showBack")) : null, Boolean.TRUE) ? 0 : 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0051, code lost:
    
        if (kotlin.text.x.q((r0 == null || (r4 = r0.o()) == null) ? null : r4.c(), r2, true) == false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l5(Order order, int i2) {
        in.swiggy.android.tejas.oldapi.models.cart.m0 m0VarO;
        order.getClass();
        ICartServiceProvider iCartServiceProvider = this.V;
        if (iCartServiceProvider == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        String str = order.d().mId;
        if (str == null) {
            str = order.mRestaurantId;
        }
        str.getClass();
        ICartService cartServiceForRestaurant = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str);
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = cartServiceForRestaurant.getCart();
        String str2 = order.d().mId;
        if (cartServiceForRestaurant.getCartType() == CartType.REGULAR) {
            if (cart == null || !cart.isEmpty()) {
                if ((cart != null ? cart.o() : null) != null) {
                }
            }
            R4(order, i2, cartServiceForRestaurant);
            return;
        }
        com.moengage.richnotification.internal.b bVar = new com.moengage.richnotification.internal.b(this, order, i2, cartServiceForRestaurant, 1);
        in.swiggy.android.accounts.servicelines.o oVar = new in.swiggy.android.accounts.servicelines.o(5);
        String strF = (cart == null || (m0VarO = cart.o()) == null) ? null : m0VarO.f();
        in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) this.D;
        fVar.getClass();
        try {
            String string = fVar.S().getString(in.swiggy.android.accounts.h.another_restaurant_has_cart_title);
            String strD = fVar.S().d(in.swiggy.android.accounts.h.another_restaurant_has_cart_description, strF, order.d().mName);
            in.swiggy.android.commons.utils.a aVar = fVar.r;
            if (aVar == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(string, strD, "Replace", "No", in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(((in.swiggy.android.dependencyconfig.d) aVar).a()), 768);
            in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4N, fVar.f29601l.getSupportFragmentManager(), "cartAlertDialog", false);
            customDialogV4N.Q = new com.google.android.material.internal.l(bVar, oVar);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("f", e2);
        }
    }

    @Override // in.swiggy.android.base.g
    public final void m4(Bundle bundle) {
        if (bundle != null) {
            l4(bundle);
        }
        this.B = CLConstants.LABEL_ACCOUNT;
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).T();
        ObservableField observableField = this.v3;
        if (zT) {
            observableField.f(Boolean.TRUE);
        } else {
            observableField.f(Boolean.FALSE);
        }
    }

    public final void m5() {
        in.swiggy.android.commonapp.navigator.i iVar;
        in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) this.D;
        fVar.H();
        Activity activity = fVar.f29601l.getActivity();
        activity.getClass();
        Context applicationContext = activity.getApplicationContext();
        CommonAppApplication commonAppApplication = applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null;
        if (commonAppApplication == null) {
            return;
        }
        Optional optionalB = ((in.swiggy.android.commonapp.navigator.b) commonAppApplication.l().get()).b();
        Optional optional = optionalB.isPresent() ? optionalB : null;
        if (optional == null || (iVar = (in.swiggy.android.commonapp.navigator.i) optional.get()) == null) {
            return;
        }
        iVar.a(activity);
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
        in.swiggy.android.analytics.gtm.b.d(CLConstants.LABEL_ACCOUNT);
        b4().h(CLConstants.LABEL_ACCOUNT);
    }

    public final void n5(boolean z) {
        boolean z2 = false;
        if (com.google.android.gms.ads.y.f20273c) {
            com.google.android.gms.ads.y.f20273c = false;
            x4();
            return;
        }
        this.r3 = null;
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.w2) / 60000;
        if (z || jCurrentTimeMillis > 5 || H5()) {
            if (this.F2 == null || H5()) {
                r5();
            }
            if (this.G2 == null) {
                o5();
            }
            if (this.J2 == null) {
                t5();
            }
            if (this.H2 == null) {
                s5();
            }
            if (this.K2 == null) {
                d5();
            }
            if (this.I2 == null) {
                q5();
            }
            in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) this.D;
            in.swiggy.android.commoninterfaces.e eVar = fVar.u;
            if (eVar == null) {
                Intrinsics.l("remoteConfig");
                throw null;
            }
            if (((in.swiggy.android.config.c) eVar).a("android_in_app_update", false)) {
                fVar.L = false;
                fVar.x.b();
            }
            o5();
            S4();
        }
        this.A2 = Intrinsics.e(((in.swiggy.android.repositories.saveablecontexts.f) d4()).N(), in.swiggy.android.tejas.commons.oldapi.utils.a.SUPER_TAG);
        this.A1.f(f4().p());
        this.C1.f((int) f4().s(in.swiggy.android.commonsui.ui.g.dimen_2dp));
        this.U1.f(f4().p() + ((int) f4().s(in.swiggy.android.commonsui.ui.g.dimen_35dp)));
        this.c1.f(in.swiggy.android.commonsui.ui.f.white100);
        this.g1.f(in.swiggy.android.commonsui.ui.f.blackGrape100);
        this.x1.f(4);
        this.e1.f(f4().f(in.swiggy.android.dls.i.dls_ic_back_arrow_20dp));
        boolean zU4 = U4();
        String strValueOf = String.valueOf(this.b2);
        if (Intrinsics.e(((in.swiggy.android.repositories.saveablecontexts.f) d4()).N(), in.swiggy.android.tejas.commons.oldapi.utils.a.SUPER_TAG) && ((in.swiggy.android.repositories.saveablecontexts.f) d4()).X().booleanValue()) {
            z2 = true;
        }
        this.Y1.f(new in.swiggy.android.accounts.help.b(zU4, strValueOf, z2, V4(), this.V1, B4().x, new f(this, 28), this.T1));
    }

    public final void o5() {
        boolean z = in.swiggy.android.constants.f.b;
        ObservableField observableField = this.q2;
        if (z) {
            String string = f4().getString(in.swiggy.android.accounts.h.app_settings_in_app_update_available_title);
            String string2 = f4().getString(in.swiggy.android.accounts.h.reload_now);
            String str = (String) observableField.b;
            this.G2 = new in.swiggy.android.accounts.inappupdate.a(string, string2, str == null ? "" : str, this.D, this.v2, this.M, this.J);
            return;
        }
        if (in.swiggy.android.constants.f.f39055c) {
            String string3 = f4().getString(in.swiggy.android.accounts.h.app_settings_in_app_update_available_title);
            String strG5 = G5(2);
            String str2 = (String) observableField.b;
            this.G2 = new in.swiggy.android.accounts.inappupdate.a(string3, strG5, str2 == null ? "" : str2, this.D, true, this.M, this.J);
            return;
        }
        if (in.swiggy.android.constants.f.f39054a) {
            String string4 = f4().getString(in.swiggy.android.accounts.h.app_settings_in_app_update_available_title);
            String string5 = f4().getString(in.swiggy.android.accounts.h.updateNewButton);
            String str3 = (String) observableField.b;
            this.G2 = new in.swiggy.android.accounts.inappupdate.a(string4, string5, str3 == null ? "" : str3, this.D, this.v2, this.M, this.J);
        }
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.base.h, in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        super.onDestroy();
        y4();
    }

    public final void p5() {
        this.A0.postValue(this.p0);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:40:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x010b  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ce A[SYNTHETIC] */
    public final void q5() {
        String string;
        String str;
        ArrayList<CTA> arrayListA;
        ArrayList arrayList;
        String text;
        CTA cta;
        CTA cta2;
        if (B5()) {
            ArrayList arrayList2 = new ArrayList();
            int i2 = in.swiggy.dls.componentkit.f.dls_ck_one_blck_star_off_grey;
            in.swiggy.android.tejas.feature.user.a0 a0VarI = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I();
            String text2 = (a0VarI == null || (cta2 = a0VarI.getCta()) == null) ? null : cta2.getText();
            if (text2 != null && text2.length() != 0) {
                in.swiggy.android.tejas.feature.user.a0 a0VarI2 = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I();
                string = (a0VarI2 == null || (cta = a0VarI2.getCta()) == null) ? null : cta.getText();
                if (string == null) {
                    str = "";
                }
                in.swiggy.android.accounts.components.data.header.k kVar = new in.swiggy.android.accounts.components.data.header.k(i2, str, new j(this, 6), new c(this, 16), new c(this, 17));
                in.swiggy.android.accounts.components.data.header.k kVar2 = new in.swiggy.android.accounts.components.data.header.k(in.swiggy.android.accounts.d.ic_redeem_coupon, f4().getString(in.swiggy.android.accounts.h.account_controller_3p_lable), new j(this, 7), new c(this, 18), new c(this, 19));
                arrayListA = in.swiggy.android.tejas.utils.i.a(((in.swiggy.android.repositories.saveablecontexts.f) d4()).I());
                if (arrayListA != null) {
                    arrayList = new ArrayList(kotlin.collections.b0.q(arrayListA, 10));
                    for (CTA cta3 : arrayListA) {
                        int i3 = in.swiggy.android.accounts.d.ic_one_accounts;
                        text = cta3.getText();
                        if (text == null) {
                            text = "";
                        }
                        arrayList.add(new in.swiggy.android.accounts.components.data.header.k(i3, text, new e(this, cta3, 3), new c(this, 20), new c(this, 21)));
                    }
                } else {
                    arrayList = null;
                }
                arrayList2.add(kVar);
                arrayList2.add(kVar2);
                if (arrayList != null) {
                    kotlin.collections.f0.u(arrayList, arrayList2);
                }
                in.swiggy.android.tejas.feature.user.a0 a0VarI3 = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I();
                String header = a0VarI3 != null ? a0VarI3.getHeader() : null;
                this.I2 = new e0(header != null ? header : "", ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getSubTitle(), ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getTag(), arrayList2, this.x3, new h(this, arrayList2, 0));
            }
            string = f4().getString(in.swiggy.android.accounts.h.buy_swiggy_one_blck);
            str = string;
            in.swiggy.android.accounts.components.data.header.k kVar3 = new in.swiggy.android.accounts.components.data.header.k(i2, str, new j(this, 6), new c(this, 16), new c(this, 17));
            in.swiggy.android.accounts.components.data.header.k kVar4 = new in.swiggy.android.accounts.components.data.header.k(in.swiggy.android.accounts.d.ic_redeem_coupon, f4().getString(in.swiggy.android.accounts.h.account_controller_3p_lable), new j(this, 7), new c(this, 18), new c(this, 19));
            arrayListA = in.swiggy.android.tejas.utils.i.a(((in.swiggy.android.repositories.saveablecontexts.f) d4()).I());
            if (arrayListA != null) {
                arrayList = new ArrayList(kotlin.collections.b0.q(arrayListA, 10));
                while (r0.hasNext()) {
                    int i4 = in.swiggy.android.accounts.d.ic_one_accounts;
                    text = cta3.getText();
                    if (text == null) {
                        text = "";
                    }
                    arrayList.add(new in.swiggy.android.accounts.components.data.header.k(i4, text, new e(this, cta3, 3), new c(this, 20), new c(this, 21)));
                }
            } else {
                arrayList = null;
            }
            arrayList2.add(kVar3);
            arrayList2.add(kVar4);
            if (arrayList != null) {
                kotlin.collections.f0.u(arrayList, arrayList2);
            }
            in.swiggy.android.tejas.feature.user.a0 a0VarI4 = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I();
            if (a0VarI4 != null) {
            }
            this.I2 = new e0(header != null ? header : "", ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getSubTitle(), ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getTag(), arrayList2, this.x3, new h(this, arrayList2, 0));
        }
    }

    public void r5() {
        if (((in.swiggy.android.repositories.saveablecontexts.f) d4()).T()) {
            dagger.a aVar = this.R;
            this.F2 = new a0(((in.swiggy.android.dataencryption.userdetails.g) aVar.get()).e(), ((in.swiggy.android.repositories.saveablecontexts.f) d4()).S() ? defpackage.w.m(((in.swiggy.android.repositories.saveablecontexts.f) d4()).s(), " - ", ((in.swiggy.android.repositories.saveablecontexts.f) d4()).z()) : "+91 - ".concat(((in.swiggy.android.dataencryption.userdetails.g) aVar.get()).f()), ((in.swiggy.android.dataencryption.userdetails.g) aVar.get()).d(), ((in.swiggy.android.repositories.saveablecontexts.f) d4()).N(), ((in.swiggy.android.repositories.saveablecontexts.f) d4()).X().booleanValue(), ((in.swiggy.android.repositories.saveablecontexts.f) d4()).Q().booleanValue(), ((in.swiggy.android.repositories.saveablecontexts.f) d4()).O(), new f(this, 20), this.B3, true, false, K4());
        }
    }

    public final void s4() {
        String strJ;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (this.p0.A == 1) {
            arrayList2.add(new p());
        }
        if (!this.p0.w.isEmpty() || !this.p0.y.isEmpty()) {
            in.swiggy.android.accounts.servicelines.s sVar = this.q3;
            if ((sVar != null ? Intrinsics.e(sVar.k(), Boolean.TRUE) : false) && this.p0.A != 1) {
                in.swiggy.android.accounts.servicelines.s sVar2 = this.q3;
                if ((sVar2 == null || sVar2.f29677m) ? false : true) {
                    int size = sVar2 != null ? sVar2.f29676l.size() + sVar2.f29675k.size() : 0;
                    com.google.android.material.internal.l lVarA = this.M.a();
                    in.swiggy.android.accounts.servicelines.s sVar3 = this.q3;
                    if (sVar3 == null || (strJ = sVar3.j()) == null) {
                        strJ = "";
                    }
                    ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new com.moengage.core.internal.data.reports.i(size, strJ, 2));
                    arrayList2.add((w) this.i3.getF87262a());
                }
            }
        }
        in.swiggy.android.accounts.servicelines.s sVar4 = this.q3;
        if ((sVar4 != null && sVar4.f29677m) && this.p0.A != 1) {
            boolean z = sVar4 != null && sVar4.n;
            f fVar = this.j3;
            if (z) {
                String string = f4().getString(in.swiggy.android.accounts.h.network_not_available_message_title);
                String string2 = f4().getString(in.swiggy.android.accounts.h.network_not_available_message);
                String string3 = f4().getString(in.swiggy.android.accounts.h.retry);
                in.swiggy.android.accounts.servicelines.s sVar5 = this.q3;
                arrayList = sVar5 != null ? sVar5.f29676l : null;
                arrayList2.add(new m0(string, string2, string3, !(arrayList == null || arrayList.isEmpty()), fVar));
            } else {
                String string4 = f4().getString(in.swiggy.android.accounts.h.fetch_order_retry_text_title);
                in.swiggy.android.accounts.servicelines.s sVar6 = this.q3;
                String strI = sVar6 != null ? sVar6.i() : null;
                String string5 = f4().getString(in.swiggy.android.accounts.h.reload_again);
                in.swiggy.android.accounts.servicelines.s sVar7 = this.q3;
                arrayList = sVar7 != null ? sVar7.f29676l : null;
                arrayList2.add(new m0(string4, strI, string5, !(arrayList == null || arrayList.isEmpty()), fVar));
            }
        }
        if (this.p0.w.isEmpty() && this.p0.x.isEmpty() && this.p0.A != 1) {
            in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) this.J;
            boolean zH0 = com.bumptech.glide.d.h0(dVar.a());
            Lazy lazy = this.e2;
            if (zH0) {
                arrayList2.add(new b0(f4().getString(in.swiggy.android.accounts.h.no_toing_yet), f4().getString(in.swiggy.android.accounts.h.no_toing_yet_description), f4().getString(in.swiggy.android.nux_kit.c.explore_toing), ((Number) lazy.getF87262a()).intValue(), new f(this, 21)));
            } else if (com.bumptech.glide.d.c0(dVar.a())) {
                arrayList2.add(new b0(f4().getString(in.swiggy.android.accounts.h.no_instamart_orders_yet), f4().getString(in.swiggy.android.accounts.h.no_instamart_orders_yet_description), f4().getString(in.swiggy.android.accounts.h.explore_instamart), ((Number) lazy.getF87262a()).intValue(), new f(this, 22)));
            } else if (com.bumptech.glide.d.Z(dVar.a())) {
                arrayList2.add(new b0(f4().getString(in.swiggy.android.accounts.h.no_dineout_bookings_yet), f4().getString(in.swiggy.android.accounts.h.no_dineout_bookings_yet_description), f4().getString(in.swiggy.android.accounts.h.explore_dineout), ((Number) lazy.getF87262a()).intValue(), new f(this, 23)));
            } else {
                arrayList2.add(new b0(f4().getString(in.swiggy.android.accounts.h.no_swiggy_yet), f4().getString(in.swiggy.android.accounts.h.no_swiggy_yet_description), f4().getString(in.swiggy.android.nux_kit.c.explore_swiggy), ((Number) lazy.getF87262a()).intValue(), new f(this, 24)));
            }
        }
        arrayList2.add((r) this.u3.getF87262a());
        o oVar = this.p0;
        this.p0 = new o(oVar.v, oVar.w, oVar.x, oVar.y, arrayList2, oVar.A, this.C2);
        p5();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:39:0x0103  */
    /* JADX WARN: Code duplicated, block: B:42:0x0130  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc A[SYNTHETIC] */
    public final void s5() {
        String string;
        String str;
        ArrayList<CTA> arrayListA;
        String header;
        String superType;
        String text;
        CTA cta;
        CTA cta2;
        if (D5()) {
            ArrayList arrayList = new ArrayList();
            int i2 = in.swiggy.android.accounts.d.ic_one_accounts;
            in.swiggy.android.tejas.feature.user.a0 a0VarI = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I();
            ArrayList arrayList2 = null;
            String text2 = (a0VarI == null || (cta2 = a0VarI.getCta()) == null) ? null : cta2.getText();
            if (text2 != null && text2.length() != 0) {
                in.swiggy.android.tejas.feature.user.a0 a0VarI2 = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I();
                string = (a0VarI2 == null || (cta = a0VarI2.getCta()) == null) ? null : cta.getText();
                if (string == null) {
                    str = "";
                }
                in.swiggy.android.accounts.components.data.header.p pVar = new in.swiggy.android.accounts.components.data.header.p(i2, str, new j(this, 0), new c(this, 10), new c(this, 11));
                in.swiggy.android.accounts.components.data.header.p pVar2 = new in.swiggy.android.accounts.components.data.header.p(in.swiggy.android.accounts.d.ic_redeem_coupon, f4().getString(in.swiggy.android.accounts.h.account_controller_3p_lable), new j(this, 2), new c(this, 12), new c(this, 13));
                arrayListA = in.swiggy.android.tejas.utils.i.a(((in.swiggy.android.repositories.saveablecontexts.f) d4()).I());
                if (arrayListA != null) {
                    arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayListA, 10));
                    for (CTA cta3 : arrayListA) {
                        int i3 = in.swiggy.android.accounts.d.ic_one_accounts;
                        text = cta3.getText();
                        if (text == null) {
                            text = "";
                        }
                        arrayList2.add(new in.swiggy.android.accounts.components.data.header.p(i3, text, new e(this, cta3, 2), new c(this, 14), new c(this, 15)));
                    }
                }
                arrayList.add(pVar);
                arrayList.add(pVar2);
                if (arrayList2 != null) {
                    kotlin.collections.f0.u(arrayList2, arrayList);
                }
                header = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getHeader();
                if (header == null) {
                    header = "";
                }
                String subTitle = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getSubTitle();
                String tag = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getTag();
                superType = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getSuperType();
                if (superType == null) {
                    superType = "";
                }
                this.H2 = new q0(header, subTitle, tag, arrayList, superType, ((in.swiggy.android.repositories.saveablecontexts.f) d4()).O(), this.D2, this.x3, this.y3, new h(this, arrayList, 1));
            }
            string = f4().getString(in.swiggy.android.accounts.h.account_controller_swiggy_one_lable);
            str = string;
            in.swiggy.android.accounts.components.data.header.p pVar3 = new in.swiggy.android.accounts.components.data.header.p(i2, str, new j(this, 0), new c(this, 10), new c(this, 11));
            in.swiggy.android.accounts.components.data.header.p pVar4 = new in.swiggy.android.accounts.components.data.header.p(in.swiggy.android.accounts.d.ic_redeem_coupon, f4().getString(in.swiggy.android.accounts.h.account_controller_3p_lable), new j(this, 2), new c(this, 12), new c(this, 13));
            arrayListA = in.swiggy.android.tejas.utils.i.a(((in.swiggy.android.repositories.saveablecontexts.f) d4()).I());
            if (arrayListA != null) {
                arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayListA, 10));
                while (r0.hasNext()) {
                    int i4 = in.swiggy.android.accounts.d.ic_one_accounts;
                    text = cta3.getText();
                    if (text == null) {
                        text = "";
                    }
                    arrayList2.add(new in.swiggy.android.accounts.components.data.header.p(i4, text, new e(this, cta3, 2), new c(this, 14), new c(this, 15)));
                }
            }
            arrayList.add(pVar3);
            arrayList.add(pVar4);
            if (arrayList2 != null) {
                kotlin.collections.f0.u(arrayList2, arrayList);
            }
            header = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getHeader();
            if (header == null) {
                header = "";
            }
            String subTitle2 = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getSubTitle();
            String tag2 = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getTag();
            superType = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I().getSuperType();
            if (superType == null) {
                superType = "";
            }
            this.H2 = new q0(header, subTitle2, tag2, arrayList, superType, ((in.swiggy.android.repositories.saveablecontexts.f) d4()).O(), this.D2, this.x3, this.y3, new h(this, arrayList, 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t4() {
        CTA cta;
        Object next;
        String link;
        q0 q0Var;
        v0 v0Var;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.Y;
        arrayList2.clear();
        ArrayList arrayList3 = this.Z;
        arrayList3.clear();
        ArrayList arrayList4 = this.c0;
        arrayList4.clear();
        boolean z = false;
        Object[] objArr = 0;
        this.Y1.f(new in.swiggy.android.accounts.help.b(U4(), String.valueOf(this.b2), Intrinsics.e(((in.swiggy.android.repositories.saveablecontexts.f) d4()).N(), in.swiggy.android.tejas.commons.oldapi.utils.a.SUPER_TAG) && ((in.swiggy.android.repositories.saveablecontexts.f) d4()).X().booleanValue(), V4(), this.V1, B4().x, new f(this, 26), this.T1));
        a0 a0Var = this.F2;
        if (a0Var != null) {
            arrayList4.add(a0Var);
        }
        arrayList4.add(F4());
        arrayList4.add((n0) this.g3.getF87262a());
        arrayList.add(new t(arrayList4));
        if (((in.swiggy.android.repositories.saveablecontexts.f) d4()).O() && (v0Var = this.J2) != null) {
            arrayList.add(v0Var);
        }
        Boolean bool = Boolean.TRUE;
        MutableLiveData mutableLiveData = this.y3;
        mutableLiveData.setValue(bool);
        boolean zBooleanValue = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).Q().booleanValue();
        int i2 = 5;
        in.swiggy.android.analytics_sdk.a aVar = this.M;
        if (zBooleanValue) {
            e0 e0Var = this.I2;
            if (e0Var != null) {
                arrayList.add(e0Var);
            }
        } else {
            if (Intrinsics.e(((in.swiggy.android.repositories.saveablecontexts.f) d4()).P(), bool) && ((in.swiggy.android.repositories.saveablecontexts.f) d4()).X().booleanValue() && (q0Var = this.H2) != null) {
                arrayList.add(q0Var);
            }
            c0 c0Var = (((in.swiggy.android.repositories.saveablecontexts.f) d4()).X().booleanValue() && (Intrinsics.e(((in.swiggy.android.repositories.saveablecontexts.f) d4()).R(), bool) || Intrinsics.e(((in.swiggy.android.repositories.saveablecontexts.f) d4()).U(), bool))) ? this.K2 : (((in.swiggy.android.repositories.saveablecontexts.f) d4()).X().booleanValue() || !(Intrinsics.e(((in.swiggy.android.repositories.saveablecontexts.f) d4()).P(), bool) || Intrinsics.e(((in.swiggy.android.repositories.saveablecontexts.f) d4()).R(), bool) || Intrinsics.e(((in.swiggy.android.repositories.saveablecontexts.f) d4()).U(), bool)) == true) ? null : this.K2;
            if (c0Var != null) {
                arrayList.add(c0Var);
            }
            in.swiggy.android.tejas.feature.user.a0 a0VarI = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I();
            if (a0VarI != null) {
                List ctas = a0VarI.getCtas();
                if (ctas != null) {
                    Iterator it = ctas.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        CTA cta2 = (CTA) next;
                        if (Intrinsics.e(cta2.getType(), "NUDGE") && (link = cta2.getLink()) != null && !StringsKt.T(link)) {
                            break;
                        }
                    }
                    cta = (CTA) next;
                } else {
                    cta = null;
                }
                if (cta != null && !(this instanceof in.swiggy.android.accounts.toing.i)) {
                    arrayList.add(new d0(cta, new e(this, cta, 1)));
                    mutableLiveData.setValue(Boolean.FALSE);
                    com.google.android.material.internal.l lVarA = aVar.a();
                    String text = cta.getText();
                    if (text == null) {
                        text = "";
                    }
                    String strM4 = M4();
                    String strI4 = I4();
                    strM4.getClass();
                    strI4.getClass();
                    lVarA.x(new in.swiggy.android.analytics_sdk.event.senders.kmm.b(strM4, strI4, text, i2));
                }
            }
        }
        List<in.swiggy.android.tejas.oldapi.network.responses.k0> listF = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).F();
        if (listF != null) {
            for (in.swiggy.android.tejas.oldapi.network.responses.k0 k0Var : listF) {
                if (T4(k0Var.getCta())) {
                    String title = k0Var.getTitle();
                    String str = title == null ? "" : title;
                    String subTitle = k0Var.getSubTitle();
                    arrayList2.add(new s(str, subTitle == null ? "" : subTitle, f4().getString(in.swiggy.android.accounts.h.test_tag_item_swiggy_cbcc), false, (int) f4().s(in.swiggy.android.accounts.c.font_size_20sp), Integer.valueOf(!Intrinsics.e(k0Var.getTitle(), f4().getString(in.swiggy.android.accounts.h.v2_profile__my_minis_header_title)) ? in.swiggy.android.composer.c.ic_credit_card : in.swiggy.android.composer.c.ic_minis), new com.moengage.pushbase.internal.action.b(this, k0Var, z, 26), !Intrinsics.e(k0Var.getTitle(), f4().getString(in.swiggy.android.accounts.h.v2_profile__my_minis_header_title)), 128));
                    String title2 = k0Var.getTitle();
                    if (title2 == null) {
                        title2 = "";
                    }
                    String subTitle2 = k0Var.getSubTitle();
                    if (subTitle2 == null) {
                        subTitle2 = "";
                    }
                    ((in.swiggy.android.analytics_sdk.d) aVar.a().b).a(new com.moengage.core.internal.i(title2, subTitle2, 8));
                }
            }
        }
        boolean zX4 = X4();
        in.swiggy.android.analytics.interfaces.a aVar2 = this.O;
        in.swiggy.android.commons.utils.a aVar3 = this.J;
        if (zX4 && this.R2 && com.bumptech.glide.d.g0(((in.swiggy.android.dependencyconfig.d) aVar3).a())) {
            arrayList2.add(new s(Y3().getString(in.swiggy.android.accounts.h.voucher_title), Y3().getString(in.swiggy.android.accounts.h.voucher_subtitle), f4().getString(in.swiggy.android.accounts.h.test_tag_item_swiggy_cbcc), this.Q2, (int) f4().s(in.swiggy.android.accounts.c.font_size_20sp), Integer.valueOf(in.swiggy.android.composer.c.ic_vouchers), new b(this, objArr == true ? 1 : 0), false, 128));
            int size = arrayList.size();
            this.O2 = size;
            aVar2.a(aVar2.t(this.B, "impression-voucher-widget", "-", size));
        }
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar3;
        AppType appTypeA = dVar.a();
        AppType appType = AppType.Swiggy;
        if (appTypeA == appType) {
            j5();
        }
        if (this.T2 && this.U2) {
            this.Q.getClass();
            arrayList2.add((s) this.M2.getF87262a());
        }
        if (dVar.a() == appType && in.swiggy.android.network.interceptors.v.t(this.H, "enable_order_on_train", "true")) {
            arrayList2.add(new s(Y3().getString(in.swiggy.android.accounts.h.order_food_on_train), "", f4().getString(in.swiggy.android.accounts.h.test_tag_item_swiggy_cbcc), true, (int) f4().s(in.swiggy.android.accounts.c.font_size_20sp), Integer.valueOf(in.swiggy.android.composer.c.order_food_on_train_icon), new j(this, i2), false, 128));
            aVar2.a(aVar2.g(this.B, "impression-order-food-on-train", "-", "-"));
        }
        String strG4 = G4(PartnerConfigType.CORPORATE);
        IFeatureFlags iFeatureFlags = this.N;
        if (com.facebook.appevents.j.O(iFeatureFlags.getValue(strG4), false)) {
            in.swiggy.android.feature.account.partnerRewards.c cVarA = in.swiggy.android.accounts.partnerRewards.a.a(iFeatureFlags, "corporate_rewards_config", "");
            if ((cVarA != null ? cVarA.f47619d : null) != null) {
                u4(cVarA, "click-corporate-rewards", "impression-corporate-rewards");
            }
        }
        if (com.facebook.appevents.j.O(iFeatureFlags.getValue(G4(PartnerConfigType.STUDENT)), false)) {
            in.swiggy.android.feature.account.partnerRewards.c cVarA2 = in.swiggy.android.accounts.partnerRewards.a.a(iFeatureFlags, "student_rewards_config", "");
            if ((cVarA2 != null ? cVarA2.f47619d : null) != null) {
                u4(cVarA2, "click-student-rewards", "impression-student-rewards");
            }
        }
        s sVarC4 = C4();
        if (sVarC4 != null && ((Boolean) this.W1.getF87262a()).booleanValue()) {
            arrayList2.add(sVarC4);
        }
        s sVarZ4 = z4();
        if (sVarZ4 != null && ((in.swiggy.android.repositories.saveablecontexts.f) d4()).T() && ((Boolean) this.X1.getF87262a()).booleanValue()) {
            arrayList2.add(sVarZ4);
        }
        if (com.bumptech.glide.d.g0(dVar.a())) {
            arrayList2.add((s) this.f3.getF87262a());
        }
        arrayList3.add((y) this.Z2.getF87262a());
        arrayList3.add((j0) this.d3.getF87262a());
        if (Y4()) {
            arrayList3.add((j0) this.e3.getF87262a());
        }
        i5();
        if (dVar.a() != appType) {
            j5();
        }
        if (this.S2) {
            arrayList2.add(new s(Y3().getString(in.swiggy.android.accounts.h.user_consent_title), Y3().getString(in.swiggy.android.accounts.h.user_consent_subtitle), f4().getString(in.swiggy.android.accounts.h.test_tag_item_swiggy_cbcc), false, (int) f4().s(in.swiggy.android.accounts.c.font_size_20sp), Integer.valueOf(in.swiggy.android.accounts.d.ic_msg_cloud_with_cap_optimised), new b(this, 6), false, 128));
            this.P2 = arrayList.size();
        }
        if (a5()) {
            arrayList3.add(new r0(f4().getString(in.swiggy.android.accounts.h.test_tag_item_swiggy_pay), (int) f4().s(in.swiggy.android.accounts.c.font_size_20sp), Integer.valueOf(in.swiggy.android.composer.c.ic_wallet), new b(this, 12)));
        }
        b5();
        if (((in.swiggy.android.repositories.saveablecontexts.f) d4()).T() && (!com.bumptech.glide.d.g0(dVar.a()) || com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_referral_check_on_account"), true))) {
            Q4(arrayList, U4());
        }
        w0 w0Var = new w0(arrayList2);
        arrayList.add(new v(arrayList3));
        in.swiggy.android.base.h hVar = (in.swiggy.android.base.h) CollectionsKt.d0(w0Var.v);
        if (hVar instanceof s) {
            ((s) hVar).z = false;
        }
        arrayList.add(w0Var);
        if (U4() || !V4()) {
            O4();
        } else if (this.Z1) {
            u uVar = new u(B4().v, B4().w, B4().x);
            uVar.y = B4().y;
            B4().getClass();
            uVar.z.f(B4().z.b);
            B4().getClass();
            arrayList.add(uVar);
            this.Z1 = false;
        } else {
            arrayList.add(B4());
        }
        in.swiggy.android.accounts.inappupdate.a aVar4 = this.G2;
        if (aVar4 != null) {
            dagger.b bVar = this.T;
            if (bVar == null) {
                Intrinsics.l("inAppUpdateViewModelMemberInjector");
                throw null;
            }
            bVar.injectMembers(aVar4);
            arrayList.add(aVar4);
        }
        o oVar = this.p0;
        this.p0 = new o(arrayList, oVar.w, oVar.x, oVar.y, oVar.z, oVar.A, this.C2);
        p5();
    }

    public final void t5() {
        if (((in.swiggy.android.repositories.saveablecontexts.f) d4()).T() && ((in.swiggy.android.repositories.saveablecontexts.f) d4()).O()) {
            this.J2 = new v0(((in.swiggy.android.repositories.saveablecontexts.f) d4()).M().getTitle(), ((in.swiggy.android.repositories.saveablecontexts.f) d4()).M().getDescription(), ((in.swiggy.android.repositories.saveablecontexts.f) d4()).M().getWalletMessage(), (String) this.A3.getF87262a(), new f(this, 19));
        }
    }

    public final void u4(in.swiggy.android.feature.account.partnerRewards.c cVar, String str, String str2) {
        int i2;
        String str3 = cVar.f47617a;
        String str4 = cVar.b;
        String string = f4().getString(in.swiggy.android.accounts.h.test_tag_partner_rewards_row);
        String str5 = cVar.f47617a;
        String strM = defpackage.w.m(string, "-", str5);
        boolean z = cVar.f47618c;
        int iS = (int) f4().s(in.swiggy.android.accounts.c.font_size_20sp);
        if (Intrinsics.e(str5, "Partner Rewards")) {
            i2 = in.swiggy.android.composer.c.ic_partner_rewards_new;
        } else {
            i2 = Intrinsics.e(str5, "Student Rewards") ? in.swiggy.android.composer.c.ic_student_rewards : in.swiggy.android.composer.c.ic_corporate_rewards;
        }
        s sVar = new s(str3, str4, strM, z, iS, Integer.valueOf(i2), new androidx.compose.animation.core.j0(this, cVar, str, str2, 5), false, 128);
        w5(cVar, str, str2, false);
        this.Y.add(sVar);
    }

    public final void u5() {
        com.google.android.material.internal.l lVarA = this.M.a();
        in.swiggy.android.tejas.feature.user.a0 a0VarI = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).I();
        String tag = a0VarI != null ? a0VarI.getTag() : null;
        if (tag == null) {
            tag = "";
        }
        ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new com.moengage.richnotification.internal.builder.a(tag, 6));
    }

    public void v4() {
        m mVar;
        f0 f0VarG;
        in.swiggy.android.accounts.servicelines.s sVar = this.q3;
        this.s3 = (sVar == null || (f0VarG = sVar.g()) == null) ? null : f0VarG.v;
        this.q3 = null;
        this.r3 = null;
        y4();
        ArrayList arrayList = this.o3;
        arrayList.clear();
        arrayList.add(new in.swiggy.android.accounts.servicelines.i(new AccountFragmentViewModel$addServiceLines$1(1, this, m.class, "setUserSelectedServiceLine", "setUserSelectedServiceLine(Lin/swiggy/android/accounts/servicelines/ServiceLineProvider;)V", 0), f4(), this.E, this.D, new AccountFragmentViewModel$addServiceLines$2(2, this, m.class, "reOrder", "reOrder(Lin/swiggy/android/tejas/oldapi/models/order/Order;I)V", 0), new AccountFragmentViewModel$addServiceLines$3(3, this, m.class, "rateOrder", "rateOrder(Lin/swiggy/android/tejas/oldapi/models/order/Order;Lin/swiggy/android/tejas/feature/edm/model/EdmRatingType;Ljava/lang/Integer;)V", 0), new AccountFragmentViewModel$addServiceLines$4(3, this, m.class, "rateBulkOrder", "rateBulkOrder(Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/Shipment$FoodShipment;Lin/swiggy/android/tejas/feature/edm/model/EdmRatingType;Ljava/lang/Integer;)V", 0), this.K, e4()));
        arrayList.add(new in.swiggy.android.accounts.servicelines.c(new AccountFragmentViewModel$addServiceLines$5(1, this, m.class, "setUserSelectedServiceLine", "setUserSelectedServiceLine(Lin/swiggy/android/accounts/servicelines/ServiceLineProvider;)V", 0), a4(), f4(), this.E, this.D, this.P));
        arrayList.add(new in.swiggy.android.accounts.servicelines.f(new AccountFragmentViewModel$addServiceLines$6(1, this, m.class, "setUserSelectedServiceLine", "setUserSelectedServiceLine(Lin/swiggy/android/accounts/servicelines/ServiceLineProvider;)V", 0), f4(), this.E, this.D, this.P));
        IFeatureFlags iFeatureFlags = this.N;
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("enable_android_gifting_order_history");
        if (value == null) {
            value = "true";
        }
        if (com.facebook.appevents.j.O(value, false)) {
            mVar = this;
            arrayList.add(new in.swiggy.android.accounts.servicelines.l(new AccountFragmentViewModel$addServiceLines$7(1, mVar, m.class, "setUserSelectedServiceLine", "setUserSelectedServiceLine(Lin/swiggy/android/accounts/servicelines/ServiceLineProvider;)V", 0), mVar.f4(), mVar.E, mVar.D, mVar.K, mVar.e4()));
        } else {
            mVar = this;
        }
        m mVar2 = mVar;
        arrayList.add(new in.swiggy.android.accounts.servicelines.p(new AccountFragmentViewModel$addServiceLines$8(1, mVar, m.class, "setUserSelectedServiceLine", "setUserSelectedServiceLine(Lin/swiggy/android/accounts/servicelines/ServiceLineProvider;)V", 0), mVar2.a4(), mVar2.f4(), mVar2.E, mVar2.D));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            dagger.b bVar = mVar2.U;
            if (bVar == null) {
                Intrinsics.l("serviceLineProviderMemberInjector");
                throw null;
            }
            bVar.injectMembers(arrayList.get(i2));
            ((in.swiggy.android.accounts.servicelines.s) arrayList.get(i2)).l(mVar2.k3);
            mVar2.p3 = 0;
        }
        o oVar = mVar2.p0;
        List list = oVar.v;
        EmptyList emptyList = EmptyList.f87280a;
        mVar2.p0 = new o(list, emptyList, emptyList, emptyList, oVar.z, oVar.A, mVar2.C2);
        mVar2.p5();
        mVar2.w2 = System.currentTimeMillis();
    }

    public final void v5() {
        in.swiggy.android.analytics.interfaces.a aVar = this.O;
        aVar.a(aVar.t(CLConstants.LABEL_ACCOUNT, "impression-login", "-", 9999));
    }

    public final void w4() {
        this.v3.f(Boolean.FALSE);
        v5();
        ((in.swiggy.android.accounts.fragmentservices.impl.f) this.D).M(true);
        this.p1.f(4);
    }

    public final void w5(in.swiggy.android.feature.account.partnerRewards.c cVar, String str, String str2, boolean z) {
        in.swiggy.android.analytics.gtm.c cVarF = b4().f(9999, this.B, z ? str : str2, "-", defpackage.w.q(defpackage.w.w("{\"title\":\"", cVar.f47617a, "\",\"sub_text\":\"", cVar.b, "\", \"new_tag\":"), cVar.f47618c, "}"));
        if (z) {
            b4().d(cVarF);
        } else {
            b4().a(cVarF);
        }
    }

    public final void x4() {
        io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.oldapi.network.responses.m0>> dVarRefreshProfile;
        in.swiggy.android.accounts.caching.c cVar;
        if (!((in.swiggy.android.repositories.saveablecontexts.f) d4()).T()) {
            in.swiggy.android.commons.utils.w.e("m", "Skipping because user is not logged in");
            return;
        }
        final int i2 = 1;
        this.t2 = true;
        final int i3 = 0;
        ((in.swiggy.android.accounts.fragmentservices.impl.f) this.D).M(false);
        String string = this.H.getString("android_enable_v4_profile_api", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (string != null) {
            String lowerCase = StringsKt.u0(string).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (lowerCase.equalsIgnoreCase("true")) {
                SharedPreferences sharedPreferences = this.H;
                IFeatureFlags iFeatureFlags = this.N;
                sharedPreferences.getClass();
                iFeatureFlags.getClass();
                in.swiggy.android.accounts.caching.c cVar2 = in.swiggy.android.widget.list.expandable.cta.di.a.f74593a;
                if (cVar2 == null) {
                    String value = iFeatureFlags.getValue("android_profile_api_cache_config_v2");
                    if (value == null || StringsKt.T(value)) {
                        value = null;
                    }
                    if (value == null) {
                        value = "\n    {\n        \"isEnabled\": false,\n        \"ttl\": 60000\n    }\n";
                    }
                    try {
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        rVar.getClass();
                        cVar = (in.swiggy.android.accounts.caching.c) rVar.b(value, in.swiggy.android.accounts.caching.c.Companion.serializer());
                        in.swiggy.android.widget.list.expandable.cta.di.a.f74593a = cVar;
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("ProfileAPICacheManager", e2);
                        cVar = new in.swiggy.android.accounts.caching.c();
                    }
                    cVar2 = cVar;
                }
                if (cVar2.f29263a) {
                    if (Boolean.valueOf(sharedPreferences.getBoolean("refresh_account_after_super_payment", false)).booleanValue()) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putBoolean("refresh_account_after_super_payment", false);
                        editorEdit.commit();
                    } else if (Boolean.valueOf(sharedPreferences.getBoolean("refresh_edit_profile", false)).booleanValue()) {
                        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                        editorEdit2.putBoolean("refresh_edit_profile", false);
                        editorEdit2.commit();
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Long l2 = in.swiggy.android.widget.list.expandable.cta.di.a.b;
                        if (jCurrentTimeMillis - (l2 != null ? l2.longValue() : 0L) < cVar2.b) {
                            n5(true);
                            return;
                        }
                    }
                }
                in.swiggy.android.tejas.apiServices.f fVar = this.E;
                ((in.swiggy.android.commons.utils.contextservice.b) V3()).u();
                String upperCase = Build.MANUFACTURER.toUpperCase();
                ((in.swiggy.android.commons.utils.contextservice.b) V3()).u();
                String strS = androidx.work.impl.model.z.s();
                in.swiggy.android.tejas.oldapi.c cVar3 = new in.swiggy.android.tejas.oldapi.c(new d(this, 5), new d(this, 6));
                d dVar = new d(this, 7);
                io.reactivex.functions.a aVar = new io.reactivex.functions.a(this) { // from class: in.swiggy.android.accounts.viewmodel.g
                    public final /* synthetic */ m b;

                    {
                        this.b = this;
                    }

                    @Override // io.reactivex.functions.a
                    public final void run() {
                        int i4 = i2;
                        m mVar = this.b;
                        switch (i4) {
                            case 0:
                                mVar.x5();
                                break;
                            default:
                                mVar.x5();
                                break;
                        }
                    }
                };
                dVarRefreshProfile = fVar.k() ? fVar.g().refreshProfileV4(upperCase, strS, true, "IS_SUPER,SUPER_DETAILS,SWIGGY_PAY") : null;
                if (!fVar.k()) {
                    dVarRefreshProfile = fVar.g().refreshProfileV4(upperCase, strS, true, "IS_SUPER,SUPER_DETAILS,SWIGGY_PAY").p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
                }
                io.reactivex.d dVarJ = fVar.j(dVarRefreshProfile);
                in.swiggy.android.networkutils.e eVarI = fVar.i(cVar3, dVar, aVar);
                dVarJ.a(eVarI);
                fVar.b().b(eVarI);
                return;
            }
        }
        in.swiggy.android.tejas.apiServices.f fVar2 = this.E;
        ((in.swiggy.android.commons.utils.contextservice.b) V3()).u();
        String upperCase2 = Build.MANUFACTURER.toUpperCase();
        ((in.swiggy.android.commons.utils.contextservice.b) V3()).u();
        String strS2 = androidx.work.impl.model.z.s();
        in.swiggy.android.tejas.oldapi.c cVar4 = new in.swiggy.android.tejas.oldapi.c(new d(this, i2), new d(this, 2));
        d dVar2 = new d(this, 3);
        io.reactivex.functions.a aVar2 = new io.reactivex.functions.a(this) { // from class: in.swiggy.android.accounts.viewmodel.g
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            @Override // io.reactivex.functions.a
            public final void run() {
                int i4 = i3;
                m mVar = this.b;
                switch (i4) {
                    case 0:
                        mVar.x5();
                        break;
                    default:
                        mVar.x5();
                        break;
                }
            }
        };
        dVarRefreshProfile = fVar2.k() ? fVar2.g().refreshProfile(upperCase2, strS2, true, "IS_SUPER,SUPER_DETAILS,SWIGGY_PAY") : null;
        if (!fVar2.k()) {
            dVarRefreshProfile = fVar2.g().refreshProfile(upperCase2, strS2, true, "IS_SUPER,SUPER_DETAILS,SWIGGY_PAY").p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
        }
        io.reactivex.d dVarJ2 = fVar2.j(dVarRefreshProfile);
        in.swiggy.android.networkutils.e eVarI2 = fVar2.i(cVar4, dVar2, aVar2);
        dVarJ2.a(eVarI2);
        fVar2.b().b(eVarI2);
    }

    public final void x5() {
        String title;
        String benefitType;
        String walletMessage;
        if (this.J2 != null && ((in.swiggy.android.repositories.saveablecontexts.f) d4()).T() && ((in.swiggy.android.repositories.saveablecontexts.f) d4()).O()) {
            com.google.android.material.internal.l lVarA = this.M.a();
            in.swiggy.android.tejas.feature.user.m mVarM = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).M();
            String str = "";
            if (mVarM == null || (title = mVarM.getTitle()) == null) {
                title = "";
            }
            in.swiggy.android.tejas.feature.user.m mVarM2 = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).M();
            if (mVarM2 == null || (benefitType = mVarM2.getBenefitType()) == null) {
                benefitType = "";
            }
            in.swiggy.android.tejas.feature.user.m mVarM3 = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).M();
            if (mVarM3 != null && (walletMessage = mVarM3.getWalletMessage()) != null) {
                str = walletMessage;
            }
            ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new in.swiggy.android.analytics_sdk.event.senders.kmm.a(title, benefitType, str, 1));
        }
    }

    public final void y4() {
        Iterator it = this.o3.iterator();
        while (it.hasNext()) {
            io.reactivex.disposables.b bVar = ((in.swiggy.android.accounts.servicelines.s) it.next()).f29674j;
            if (bVar == null || bVar.isDisposed()) {
                bVar = null;
            }
            if (bVar != null) {
                bVar.dispose();
            }
        }
    }

    public final void y5(in.swiggy.android.accounts.servicelines.s sVar) {
        f0 f0VarG;
        f0 f0VarG2;
        f0 f0VarG3;
        f0 f0VarG4;
        in.swiggy.android.accounts.servicelines.s sVar2 = this.q3;
        if (sVar2 != null) {
            sVar2.g().w = false;
        }
        in.swiggy.android.accounts.servicelines.s sVar3 = this.q3;
        this.q3 = sVar;
        if (sVar != null) {
            sVar.g().w = true;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.o3;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            Iterator it = this.p0.x.iterator();
            while (it.hasNext()) {
                String str = ((f0) it.next()).v;
                if (kotlin.text.x.q(str, ((in.swiggy.android.accounts.servicelines.s) arrayList2.get(i2)).g().v, true)) {
                    in.swiggy.android.accounts.servicelines.s sVar4 = this.q3;
                    String str2 = null;
                    if (kotlin.text.x.q(str, (sVar4 == null || (f0VarG4 = sVar4.g()) == null) ? null : f0VarG4.v, true)) {
                        in.swiggy.android.accounts.servicelines.s sVar5 = this.q3;
                        if (sVar5 != null && (f0VarG = sVar5.g()) != null) {
                            arrayList.add(f0VarG.h4());
                        }
                    } else {
                        if (sVar3 != null && (f0VarG3 = sVar3.g()) != null) {
                            str2 = f0VarG3.v;
                        }
                        if (!kotlin.text.x.q(str, str2, true)) {
                            arrayList.add(((in.swiggy.android.accounts.servicelines.s) arrayList2.get(i2)).g().h4());
                        } else if (sVar3 != null && (f0VarG2 = sVar3.g()) != null) {
                            arrayList.add(f0VarG2.h4());
                        }
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        it2.getClass();
        while (it2.hasNext()) {
            Object next = it2.next();
            next.getClass();
            arrayList3.addAll(((in.swiggy.android.accounts.servicelines.s) next).f29675k);
        }
        List list = this.p0.v;
        ArrayList arrayList4 = new ArrayList(arrayList);
        ArrayList arrayList5 = new ArrayList(sVar.f29676l);
        o oVar = this.p0;
        this.p0 = new o(list, arrayList3, arrayList4, arrayList5, oVar.z, oVar.A, this.C2);
        if (this.p3 >= arrayList2.size()) {
            p5();
            s4();
        }
    }

    public s z4() {
        return null;
    }

    public final void z5(in.swiggy.android.accounts.servicelines.s sVar) {
        sVar.getClass();
        this.r3 = sVar;
        y5(sVar);
    }
}
