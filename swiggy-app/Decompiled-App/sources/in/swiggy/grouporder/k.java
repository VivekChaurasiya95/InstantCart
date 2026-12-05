package in.swiggy.grouporder;

import android.content.SharedPreferences;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.google.android.exoplayer2.r;
import defpackage.w;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.grouporder.data.config.a0;
import in.swiggy.grouporder.data.config.d0;
import in.swiggy.grouporder.data.config.g0;
import in.swiggy.grouporder.data.config.o;
import in.swiggy.grouporder.data.config.p0;
import in.swiggy.grouporder.data.config.s0;
import in.swiggy.grouporder.data.config.u;
import in.swiggy.grouporder.data.models.CreateGroupCartRequest;
import in.swiggy.grouporder.states.AssetType;
import in.swiggy.grouporder.states.InteractionType;
import in.swiggy.grouporder.states.p;
import in.swiggy.grouporder.states.q;
import in.swiggy.grouporder.states.t;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends ViewModel {
    public j A;
    public final q0 B;
    public final e0 C;
    public final q0 D;
    public final e0 E;
    public final Lazy F;
    public final q0 G;
    public final e0 H;
    public final Lazy I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.grouporder.data.usecase.a f84513a;
    public final in.swiggy.grouporder.data.usecase.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.grouporder.data.usecase.a f84514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.grouporder.data.usecase.a f84515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.grouporder.data.usecase.a f84516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SharedPreferences f84517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f84518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f84519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.grouporder.analytics.a f84520i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ICartServiceProvider f84521j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f84522k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f84523l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f84524m;
    public u1 n;
    public u1 o;
    public u1 p;
    public u1 q;
    public u1 r;
    public InteractionType s;
    public boolean t;
    public boolean u;
    public in.swiggy.android.repositories.interfaces.a v;
    public IMroCartService w;
    public dagger.a x;
    public r y;
    public in.swiggy.android.mvvm.services.k z;

    public k(in.swiggy.grouporder.data.usecase.a aVar, in.swiggy.grouporder.data.usecase.a aVar2, in.swiggy.grouporder.data.usecase.a aVar3, in.swiggy.grouporder.data.usecase.a aVar4, in.swiggy.grouporder.data.usecase.a aVar5, SharedPreferences sharedPreferences, m mVar, a aVar6, in.swiggy.grouporder.analytics.a aVar7, ICartServiceProvider iCartServiceProvider) {
        sharedPreferences.getClass();
        mVar.getClass();
        aVar6.getClass();
        aVar7.getClass();
        iCartServiceProvider.getClass();
        this.f84513a = aVar;
        this.b = aVar2;
        this.f84514c = aVar3;
        this.f84515d = aVar4;
        this.f84516e = aVar5;
        this.f84517f = sharedPreferences;
        this.f84518g = mVar;
        this.f84519h = aVar6;
        this.f84520i = aVar7;
        this.f84521j = iCartServiceProvider;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(in.swiggy.grouporder.states.l.f84567a);
        this.B = q0VarA;
        this.C = kotlinx.coroutines.flow.i.d(q0VarA);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(in.swiggy.grouporder.states.h.f84566a);
        this.D = q0VarA2;
        this.E = kotlinx.coroutines.flow.i.d(q0VarA2);
        this.F = LazyKt.lazy(new e(this, 8));
        q0 q0VarA3 = kotlinx.coroutines.flow.i.a(Boolean.TRUE);
        this.G = q0VarA3;
        this.H = kotlinx.coroutines.flow.i.d(q0VarA3);
        this.I = LazyKt.lazy(new e(this, 16));
    }

    public static final void J3(k kVar, in.swiggy.grouporder.data.models.b bVar) {
        String str;
        String str2;
        String str3;
        t tVar;
        in.swiggy.grouporder.data.config.i iVar;
        in.swiggy.grouporder.data.config.r rVar;
        String str4;
        in.swiggy.grouporder.data.config.i iVar2;
        in.swiggy.grouporder.data.config.r rVar2;
        in.swiggy.grouporder.data.config.i iVar3;
        in.swiggy.grouporder.data.config.r rVar3;
        in.swiggy.grouporder.data.config.i iVar4;
        in.swiggy.grouporder.data.config.r rVar4;
        String str5;
        in.swiggy.grouporder.data.config.i iVar5;
        in.swiggy.grouporder.data.config.r rVar5;
        String str6;
        in.swiggy.grouporder.data.config.i iVar6;
        in.swiggy.grouporder.data.config.r rVar6;
        in.swiggy.grouporder.data.config.i iVar7;
        in.swiggy.grouporder.data.config.r rVar7;
        in.swiggy.grouporder.data.config.i iVar8;
        SharedPreferences sharedPreferences = kVar.f84517f;
        in.swiggy.grouporder.analytics.a aVar = kVar.f84520i;
        m mVar = kVar.f84518g;
        mVar.r.k(InteractionType.CREATE);
        mVar.f84535k.f(true);
        kVar.X3(bVar);
        u uVarE = mVar.e();
        int i2 = (uVarE == null || (iVar8 = uVarE.f84462c) == null) ? 0 : iVar8.f84427a;
        if (com.facebook.appevents.j.S(0, sharedPreferences.getString("group_cart_half_card_ftue", "-1")) >= i2 && i2 != -1) {
            kVar.b4();
            return;
        }
        com.facebook.appevents.internal.e.P(sharedPreferences, "group_cart_half_card_ftue", String.valueOf(com.facebook.appevents.j.S(0, sharedPreferences.getString("group_cart_half_card_ftue", "-1")) + 1));
        u uVarE2 = mVar.e();
        AssetType assetTypeN3 = N3((uVarE2 == null || (iVar7 = uVarE2.f84462c) == null || (rVar7 = iVar7.b) == null) ? null : rVar7.f84456f);
        u uVarE3 = mVar.e();
        if (uVarE3 == null || (iVar6 = uVarE3.f84462c) == null || (rVar6 = iVar6.b) == null || (str = rVar6.f84455e) == null) {
            str = "";
        }
        String strT = x.t(str, "<first_name>", kVar.P3(), false);
        q0 q0Var = kVar.B;
        u uVarE4 = mVar.e();
        String str7 = (uVarE4 == null || (iVar5 = uVarE4.f84462c) == null || (rVar5 = iVar5.b) == null || (str6 = rVar5.f84452a) == null) ? "" : str6;
        u uVarE5 = mVar.e();
        String str8 = (uVarE5 == null || (iVar4 = uVarE5.f84462c) == null || (rVar4 = iVar4.b) == null || (str5 = rVar4.f84454d) == null) ? "" : str5;
        u uVarE6 = mVar.e();
        if (uVarE6 == null || (iVar3 = uVarE6.f84462c) == null || (rVar3 = iVar3.b) == null || (str2 = rVar3.b) == null) {
            str2 = "";
        }
        in.swiggy.grouporder.states.a aVar2 = new in.swiggy.grouporder.states.a(str2, new e(kVar, 14));
        u uVarE7 = mVar.e();
        if (uVarE7 == null || (iVar2 = uVarE7.f84462c) == null || (rVar2 = iVar2.b) == null || (str3 = rVar2.f84453c) == null) {
            str3 = "";
        }
        in.swiggy.grouporder.states.a aVar3 = new in.swiggy.grouporder.states.a(str3, new e(kVar, 15));
        e eVar = new e(kVar, 17);
        if (assetTypeN3 == AssetType.VIDEO) {
            kVar.S3().a(true);
            kVar.S3().f69579a.f0(2);
            kVar.Y3();
            u uVarE8 = mVar.e();
            tVar = new t((uVarE8 == null || (iVar = uVarE8.f84462c) == null || (rVar = iVar.b) == null || (str4 = rVar.f84457g) == null) ? "" : str4, kVar.Q3().n(in.swiggy.android.commonsui.ui.g.dimen_180dp), kVar.Q3().q(), kVar.H, kVar.f84517f, kVar.S3());
        } else {
            tVar = null;
        }
        in.swiggy.grouporder.states.b bVar2 = new in.swiggy.grouporder.states.b(str7, strT, str8, aVar2, aVar3, eVar, assetTypeN3, tVar);
        q0Var.getClass();
        q0Var.l(null, bVar2);
        String str9 = kVar.f84523l;
        if (str9 == null) {
            str9 = "";
        }
        aVar.getClass();
        in.swiggy.android.analytics.interfaces.a aVar4 = aVar.f84381a;
        aVar4.a(aVar4.i("menu", "impression-grp-order-half-card", "-", "-", in.swiggy.grouporder.analytics.a.b(aVar, str9), aVar.c()));
        String str10 = kVar.f84523l;
        if (str10 == null) {
            str10 = "";
        }
        in.swiggy.android.analytics.interfaces.a aVar5 = aVar.f84381a;
        aVar5.a(aVar5.s("menu", "impression-grp-order-half-card-item", "share-link", 2, in.swiggy.grouporder.analytics.a.b(aVar, str10), aVar.c()));
        String str11 = kVar.f84523l;
        if (str11 == null) {
            str11 = "";
        }
        in.swiggy.android.analytics.interfaces.a aVar6 = aVar.f84381a;
        aVar6.a(aVar6.s("menu", "impression-grp-order-half-card-item", "show-qr", 1, in.swiggy.grouporder.analytics.a.b(aVar, str11), aVar.c()));
    }

    public static final void K3(k kVar, in.swiggy.android.tejas.f fVar, InteractionType interactionType) {
        o oVar;
        String str;
        Integer statusCode;
        String str2;
        a0 a0Var;
        d0 d0Var;
        String str3;
        in.swiggy.grouporder.data.config.l lVar;
        String str4;
        String strB;
        o oVar2;
        String str5;
        String strB2;
        s0 s0Var;
        String str6;
        m mVar = kVar.f84518g;
        String str7 = "";
        if (fVar instanceof in.swiggy.android.tejas.g) {
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
            if (!(gVar.a() instanceof in.swiggy.android.tejas.commons.error.f)) {
                kVar.T3(interactionType, null);
                return;
            }
            s sVarA = gVar.a();
            in.swiggy.android.tejas.commons.error.f fVar2 = sVarA instanceof in.swiggy.android.tejas.commons.error.f ? (in.swiggy.android.tejas.commons.error.f) sVarA : null;
            s sVarA2 = gVar.a();
            sVarA2.getClass();
            int iA = ((in.swiggy.android.tejas.commons.error.f) sVarA2).a();
            if (iA != 94) {
                switch (iA) {
                    case 86:
                    case 87:
                        if (fVar2 != null && (strB2 = fVar2.b()) != null) {
                            str7 = strB2;
                        }
                        kVar.T3(interactionType, str7);
                        return;
                    case 88:
                        break;
                    case 89:
                        mVar.f84536l.f(true);
                        u uVarE = mVar.e();
                        if (uVarE != null && (s0Var = uVarE.f84471l) != null && (str6 = s0Var.f84459a) != null) {
                            str7 = str6;
                        }
                        kVar.T3(interactionType, str7);
                        return;
                    default:
                        kVar.T3(interactionType, null);
                        return;
                }
            }
            if (fVar2 == null || (strB = fVar2.b()) == null) {
                strB = "";
            }
            String strP3 = kVar.P3();
            u uVarE2 = mVar.e();
            if (uVarE2 != null && (oVar2 = uVarE2.f84464e) != null && (str5 = oVar2.f84443a) != null) {
                str7 = str5;
            }
            Z3(kVar, strB, interactionType, new in.swiggy.grouporder.states.a(str7, new h(interactionType, kVar, strB, 0)), strP3, true, 8);
            if (Intrinsics.e(mVar.t, kVar.f84524m)) {
                mVar.n();
                mVar.m();
                kVar.u = true;
                mVar.r.k(InteractionType.DELETE);
                return;
            }
            return;
        }
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c();
            a aVar2 = kVar.f84519h;
            if (!aVar.h() || aVar.getData() == null || (statusCode = aVar.getStatusCode()) == null || statusCode.intValue() != 0) {
                String statusMessage = aVar.getStatusMessage();
                if (statusMessage != null) {
                    InteractionType interactionType2 = kVar.s;
                    u uVarE3 = mVar.e();
                    if (uVarE3 != null && (oVar = uVarE3.f84464e) != null && (str = oVar.f84443a) != null) {
                        str7 = str;
                    }
                    Z3(kVar, statusMessage, interactionType2, new in.swiggy.grouporder.states.a(str7, new g(kVar, statusMessage, 0)), null, false, 56);
                    return;
                }
                return;
            }
            in.swiggy.grouporder.data.models.b bVar = (in.swiggy.grouporder.data.models.b) aVar.getData();
            mVar.t = bVar != null ? bVar.getGroupCartId() : null;
            q0 q0Var = mVar.r;
            mVar.s = kVar.f84523l;
            int i2 = i.f84511a[interactionType.ordinal()];
            if (i2 == 1) {
                in.swiggy.grouporder.data.models.b bVar2 = (in.swiggy.grouporder.data.models.b) aVar.getData();
                if (bVar2 != null) {
                    n.w(ViewModelKt.getViewModelScope(kVar), null, null, new GroupOrderInteractionViewModel$handleCreateGroupCartSuccess$1(kVar, bVar2, null), 3);
                    return;
                }
                return;
            }
            if (i2 == 2) {
                in.swiggy.grouporder.data.models.b bVar3 = (in.swiggy.grouporder.data.models.b) aVar.getData();
                if (bVar3 != null) {
                    q0Var.k(InteractionType.JOIN);
                    mVar.f84535k.f(false);
                    kVar.X3(bVar3);
                    u uVarE4 = mVar.e();
                    if (uVarE4 == null || (a0Var = uVarE4.f84467h) == null || (str2 = a0Var.f84399e) == null) {
                        str2 = "";
                    }
                    String str8 = kVar.f84522k;
                    kVar.c4(x.t(str2, "<first_name>", str8 != null ? str8 : "", false), new e(kVar, 18));
                    return;
                }
                return;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    return;
                }
                q0Var.k(InteractionType.DELETE);
                kVar.u = true;
                mVar.n();
                mVar.m();
                aVar2.a();
                u uVarE5 = mVar.e();
                if (uVarE5 != null && (lVar = uVarE5.f84463d) != null && (str4 = lVar.f84438e) != null) {
                    str7 = str4;
                }
                kVar.c4(str7, new e(kVar, 13));
                return;
            }
            q0Var.k(InteractionType.LEAVE);
            kVar.u = true;
            mVar.n();
            u uVarE6 = mVar.e();
            if (uVarE6 != null && (d0Var = uVarE6.f84468i) != null && (str3 = d0Var.f84415e) != null) {
                str7 = str3;
            }
            String strE = mVar.n;
            if (strE == null) {
                dagger.a aVar3 = kVar.x;
                if (aVar3 == null) {
                    Intrinsics.l("userDetailsUseCase");
                    throw null;
                }
                strE = ((in.swiggy.android.dataencryption.userdetails.g) aVar3.get()).e();
            }
            kVar.c4(x.t(str7, "<first_name>", strE, false), new e(kVar, 13));
            mVar.m();
            aVar2.a();
        }
    }

    public static AssetType N3(String str) {
        if (Intrinsics.e(str, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)) {
            return AssetType.IMAGE;
        }
        return Intrinsics.e(str, CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO) ? AssetType.VIDEO : AssetType.IMAGE;
    }

    public static void Z3(k kVar, String str, InteractionType interactionType, in.swiggy.grouporder.states.a aVar, String str2, boolean z, int i2) {
        String str3;
        o oVar;
        String str4 = (i2 & 16) != 0 ? null : str2;
        boolean z2 = (i2 & 32) != 0 ? false : z;
        m mVar = kVar.f84518g;
        in.swiggy.grouporder.analytics.a aVar2 = kVar.f84520i;
        if (z2) {
            String str5 = mVar.s;
            if (str5 == null) {
                str5 = "";
            }
            aVar2.getClass();
            in.swiggy.android.analytics.interfaces.a aVar3 = aVar2.f84381a;
            aVar3.a(aVar3.i("menu", "impression-host-end-grp-cart-half-card", "end-grp-order", "-", in.swiggy.grouporder.analytics.a.b(aVar2, str5), aVar2.c()));
        }
        String str6 = kVar.f84523l;
        if (str6 == null) {
            str6 = "";
        }
        aVar2.getClass();
        in.swiggy.android.analytics.interfaces.a aVar4 = aVar2.f84381a;
        aVar4.d(aVar4.q("menu", "impression-grp-order-error-half-card", str, "-", in.swiggy.grouporder.analytics.a.b(aVar2, str6)));
        if (interactionType == InteractionType.DELETE) {
            String str7 = mVar.s;
            if (str7 == null) {
                str7 = "";
            }
            in.swiggy.android.analytics.interfaces.a aVar5 = aVar2.f84381a;
            aVar5.a(aVar5.i("menu", "impression-end-grp-cart-error-half-card", str, "-", in.swiggy.grouporder.analytics.a.b(aVar2, str7), aVar2.c()));
        }
        u uVarE = mVar.e();
        if (uVarE == null || (oVar = uVarE.f84464e) == null || (str3 = oVar.f84446e) == null) {
            str3 = "";
        }
        if (str4 == null) {
            str4 = "";
        }
        String strT = x.t(str3, "<first_name>", str4, false);
        q0 q0Var = kVar.B;
        in.swiggy.grouporder.states.f fVar = new in.swiggy.grouporder.states.f(strT, str, in.swiggy.android.grouporder.c.group_order_loading_bg, aVar, new in.swiggy.address.v5.ui.map.j(z2, kVar, interactionType, 12));
        q0Var.getClass();
        q0Var.l(null, fVar);
    }

    public final void L3() {
        IMroCartService iMroCartService = this.w;
        p pVar = p.f84577a;
        in.swiggy.grouporder.states.e eVar = in.swiggy.grouporder.states.e.f84557a;
        q0 q0Var = this.D;
        if (iMroCartService != null && IMroCartService.isMultiCartEnabledForScope$default(iMroCartService, null, 1, null)) {
            m mVar = this.f84518g;
            if (com.facebook.appevents.j.O(((IFeatureFlags) mVar.f84526a.get()).getValue("group_order_delete_on_dismiss_enabled"), true)) {
                boolean z = this.t;
                if (!z || this.u) {
                    if (z || this.u) {
                        q0Var.getClass();
                        q0Var.l(null, pVar);
                        return;
                    } else {
                        q0Var.getClass();
                        q0Var.l(null, eVar);
                        return;
                    }
                }
                u1 u1Var = this.r;
                if (u1Var == null || !u1Var.a()) {
                    String str = this.f84524m;
                    if (str == null && (str = mVar.t) == null) {
                        str = "";
                    }
                    if (!StringsKt.T(str)) {
                        this.r = n.w(ViewModelKt.getViewModelScope(this), null, null, new GroupOrderInteractionViewModel$deleteGroupCartBeforeDismiss$1(this, str, null), 3);
                        return;
                    } else {
                        q0Var.getClass();
                        q0Var.l(null, eVar);
                        return;
                    }
                }
                return;
            }
        }
        if (this.t || this.u) {
            q0Var.getClass();
            q0Var.l(null, pVar);
        } else {
            q0Var.getClass();
            q0Var.l(null, eVar);
        }
    }

    public final void M3() {
        IMroCartService iMroCartService = this.w;
        if (iMroCartService == null || !IMroCartService.isMultiCartEnabledForScope$default(iMroCartService, null, 1, null) || !com.facebook.appevents.j.O(((IFeatureFlags) this.f84518g.f84526a.get()).getValue("group_order_delete_on_dismiss_enabled"), true)) {
            L3();
            return;
        }
        q0 q0Var = this.D;
        q0Var.getClass();
        q0Var.l(null, p.f84577a);
    }

    public final List O3(String str) {
        List<in.swiggy.android.tejas.commons.oldapi.models.cart.a> list;
        if (str == null) {
            str = "";
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(this.f84521j, str).getCart();
        in.swiggy.android.repositories.cart.impl.c cVar = cart instanceof in.swiggy.android.repositories.cart.impl.c ? (in.swiggy.android.repositories.cart.impl.c) cart : null;
        return (cVar == null || (list = cVar.I0().mCartItems) == null) ? EmptyList.f87280a : list;
    }

    public final String P3() {
        try {
            dagger.a aVar = this.x;
            if (aVar != null) {
                return (String) StringsKt__StringsKt.split$default(((in.swiggy.android.dataencryption.userdetails.g) aVar.get()).e(), new String[]{" "}, false, 0, 6, null).get(0);
            }
            Intrinsics.l("userDetailsUseCase");
            throw null;
        } catch (Exception unused) {
            return "";
        }
    }

    public final in.swiggy.android.mvvm.services.k Q3() {
        in.swiggy.android.mvvm.services.k kVar = this.z;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final in.swiggy.android.repositories.interfaces.a R3() {
        in.swiggy.android.repositories.interfaces.a aVar = this.v;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l(LogSubCategory.Action.USER);
        throw null;
    }

    public final in.swiggy.android.widget.commons.helpers.a S3() {
        return (in.swiggy.android.widget.commons.helpers.a) this.F.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0018 A[PHI: r11
  0x0018: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v11 java.lang.String) binds: [B:3:0x0004, B:10:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    public final void T3(InteractionType interactionType, String str) {
        String str2;
        o oVar;
        String str3;
        o oVar2;
        String str4 = "";
        m mVar = this.f84518g;
        if (str != null) {
            str2 = str;
        } else {
            u uVarE = mVar.e();
            str = (uVarE == null || (oVar2 = uVarE.f84464e) == null) ? null : oVar2.b;
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        }
        String strP3 = mVar.n;
        if (strP3 == null) {
            strP3 = P3();
        }
        String str5 = strP3;
        u uVarE2 = mVar.e();
        if (uVarE2 != null && (oVar = uVarE2.f84464e) != null && (str3 = oVar.f84443a) != null) {
            str4 = str3;
        }
        Z3(this, str2, interactionType, new in.swiggy.grouporder.states.a(str4, new h(interactionType, this, str2, 1)), str5, false, 40);
    }

    public final void U3(String str) {
        u1 u1Var = this.n;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        String strT = ((in.swiggy.android.repositories.saveablecontexts.f) R3()).t();
        strT.getClass();
        this.n = n.w(ViewModelKt.getViewModelScope(this), null, null, new GroupOrderInteractionViewModel$initiateCreateGroupRequest$1(this, new CreateGroupCartRequest(str, strT), str, null), 3);
    }

    public final void V3() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        t tVar;
        in.swiggy.grouporder.data.config.i iVar;
        in.swiggy.grouporder.data.config.r rVar;
        String str6;
        a0 a0Var;
        a0 a0Var2;
        a0 a0Var3;
        a0 a0Var4;
        a0 a0Var5;
        in.swiggy.grouporder.data.config.i iVar2;
        in.swiggy.grouporder.data.config.r rVar2;
        m mVar = this.f84518g;
        u uVarE = mVar.e();
        AssetType assetTypeN3 = N3((uVarE == null || (iVar2 = uVarE.f84462c) == null || (rVar2 = iVar2.b) == null) ? null : rVar2.f84456f);
        u uVarE2 = mVar.e();
        if (uVarE2 == null || (a0Var5 = uVarE2.f84467h) == null || (str = a0Var5.f84400f) == null) {
            str = "";
        }
        String str7 = this.f84522k;
        if (str7 == null) {
            str7 = "";
        }
        String strT = x.t(str, "<first_name>", str7, false);
        u uVarE3 = mVar.e();
        if (uVarE3 == null || (a0Var4 = uVarE3.f84467h) == null || (str2 = a0Var4.f84401g) == null) {
            str2 = "";
        }
        u uVarE4 = mVar.e();
        if (uVarE4 == null || (a0Var3 = uVarE4.f84467h) == null || (str3 = a0Var3.f84398d) == null) {
            str3 = "";
        }
        u uVarE5 = mVar.e();
        if (uVarE5 == null || (a0Var2 = uVarE5.f84467h) == null || (str4 = a0Var2.b) == null) {
            str4 = "";
        }
        in.swiggy.grouporder.states.a aVar = new in.swiggy.grouporder.states.a(str4, new e(this, 22));
        u uVarE6 = mVar.e();
        if (uVarE6 == null || (a0Var = uVarE6.f84467h) == null || (str5 = a0Var.f84397c) == null) {
            str5 = "";
        }
        in.swiggy.grouporder.states.a aVar2 = new in.swiggy.grouporder.states.a(str5, new e(this, 23));
        if (assetTypeN3 == AssetType.VIDEO) {
            S3().a(true);
            S3().f69579a.f0(2);
            Y3();
            u uVarE7 = mVar.e();
            tVar = new t((uVarE7 == null || (iVar = uVarE7.f84462c) == null || (rVar = iVar.b) == null || (str6 = rVar.f84457g) == null) ? "" : str6, Q3().n(in.swiggy.android.commonsui.ui.g.dimen_180dp), Q3().q(), this.H, this.f84517f, S3());
        } else {
            tVar = null;
        }
        in.swiggy.grouporder.states.n nVar = new in.swiggy.grouporder.states.n(str2, strT, str3, aVar, aVar2, assetTypeN3, tVar);
        q0 q0Var = this.B;
        q0Var.getClass();
        q0Var.l(null, nVar);
    }

    public final void W3(String str) {
        String str2;
        in.swiggy.grouporder.data.config.f fVar;
        m mVar = this.f84518g;
        u uVarE = mVar.e();
        if (uVarE == null || (fVar = uVarE.f84461a) == null || (str2 = fVar.f84423g) == null) {
            str2 = "";
        }
        String strM = w.m(str2, "\n", str);
        String str3 = mVar.s;
        String str4 = str3 != null ? str3 : "";
        in.swiggy.grouporder.analytics.a aVar = this.f84520i;
        aVar.getClass();
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f84381a;
        aVar2.d(aVar2.s("menu", "click-grp-order-half-card-item", "share-link", 2, in.swiggy.grouporder.analytics.a.b(aVar, str4), aVar.c()));
        q0 q0Var = this.D;
        q0Var.getClass();
        q0Var.l(null, in.swiggy.grouporder.states.h.f84566a);
        q qVar = new q(strM);
        q0Var.getClass();
        q0Var.l(null, qVar);
    }

    public final void X3(in.swiggy.grouporder.data.models.b bVar) {
        String strP3;
        in.swiggy.grouporder.data.models.h userDetails;
        this.t = true;
        m mVar = this.f84518g;
        mVar.f84534j.f(true);
        in.swiggy.grouporder.data.models.g gVar = (in.swiggy.grouporder.data.models.g) bVar.getUserCartMap().get(bVar.getHostUserId());
        if (gVar == null || (userDetails = gVar.getUserDetails()) == null || (strP3 = userDetails.getUserFirstName()) == null) {
            strP3 = P3();
        }
        mVar.n = strP3;
        String sharedCartQr = bVar.getSharedCartQr();
        sharedCartQr.getClass();
        mVar.o = sharedCartQr;
        String sharedCartDeeplink = bVar.getSharedCartDeeplink();
        sharedCartDeeplink.getClass();
        mVar.p = sharedCartDeeplink;
        mVar.t = bVar.getGroupCartId();
        String groupCartId = bVar.getGroupCartId();
        a aVar = this.f84519h;
        aVar.f84377f = groupCartId;
        mVar.s = bVar.getRestaurantDetails().getIn.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID java.lang.String();
        aVar.f84376e = bVar.getRestaurantDetails().getIn.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID java.lang.String();
        SharedPreferences.Editor editorEdit = mVar.f84530f.edit();
        editorEdit.putString("active_group_cart_id", mVar.t);
        editorEdit.putString("active_group_cart_restaurant_id", mVar.s);
        editorEdit.apply();
    }

    public final void Y3() {
        if (this.A != null) {
            return;
        }
        j jVar = new j(this);
        this.A = jVar;
        r rVar = this.y;
        if (rVar != null) {
            rVar.W(jVar);
        } else {
            Intrinsics.l("exoPlayer");
            throw null;
        }
    }

    public final void a4(String str, String str2, Function0 function0) {
        String str3;
        g0 g0Var;
        u uVarE = this.f84518g.e();
        if (uVarE == null || (g0Var = uVarE.f84465f) == null || (str3 = g0Var.f84425a) == null) {
            str3 = "";
        }
        in.swiggy.grouporder.states.o oVar = new in.swiggy.grouporder.states.o(in.swiggy.android.grouporder.c.group_order_loading_bg, x.t(str3, "<first_name>", str, false), str2, function0);
        q0 q0Var = this.B;
        q0Var.getClass();
        q0Var.l(null, oVar);
    }

    public final void b4() {
        String str;
        String str2;
        String str3;
        in.swiggy.grouporder.data.config.i iVar;
        p0 p0Var;
        in.swiggy.grouporder.data.config.i iVar2;
        p0 p0Var2;
        in.swiggy.grouporder.data.config.i iVar3;
        p0 p0Var3;
        String str4;
        in.swiggy.grouporder.data.config.i iVar4;
        p0 p0Var4;
        m mVar = this.f84518g;
        u uVarE = mVar.e();
        if (uVarE == null || (iVar4 = uVarE.f84462c) == null || (p0Var4 = iVar4.f84429d) == null || (str = p0Var4.f84450d) == null) {
            str = "";
        }
        String str5 = mVar.n;
        if (str5 == null) {
            str5 = "";
        }
        String strT = x.t(str, "<first_name>", str5, false);
        String str6 = mVar.o;
        u uVarE2 = mVar.e();
        String str7 = (uVarE2 == null || (iVar3 = uVarE2.f84462c) == null || (p0Var3 = iVar3.f84429d) == null || (str4 = p0Var3.f84449c) == null) ? "" : str4;
        u uVarE3 = mVar.e();
        if (uVarE3 == null || (iVar2 = uVarE3.f84462c) == null || (p0Var2 = iVar2.f84429d) == null || (str2 = p0Var2.f84448a) == null) {
            str2 = "";
        }
        in.swiggy.grouporder.states.a aVar = new in.swiggy.grouporder.states.a(str2, new e(this, 2));
        u uVarE4 = mVar.e();
        if (uVarE4 == null || (iVar = uVarE4.f84462c) == null || (p0Var = iVar.f84429d) == null || (str3 = p0Var.b) == null) {
            str3 = "";
        }
        in.swiggy.grouporder.states.d dVar = new in.swiggy.grouporder.states.d(str6, strT, str7, aVar, new in.swiggy.grouporder.states.a(str3, new e(this, 3)), new e(this, 4), new e(this, 5));
        q0 q0Var = this.B;
        q0Var.getClass();
        q0Var.l(null, dVar);
        String str8 = mVar.t;
        if (str8 == null) {
            str8 = "";
        }
        in.swiggy.grouporder.analytics.a aVar2 = this.f84520i;
        aVar2.getClass();
        in.swiggy.android.analytics.interfaces.a aVar3 = aVar2.f84381a;
        aVar3.a(aVar3.i("menu", "impression-grp-order-half-card", "qr-code", "-", in.swiggy.grouporder.analytics.a.b(aVar2, str8), aVar2.c()));
        String str9 = mVar.t;
        if (str9 == null) {
            str9 = "";
        }
        in.swiggy.android.analytics.interfaces.a aVar4 = aVar2.f84381a;
        aVar4.a(aVar4.s("menu", "impression-grp-order-half-card-item", "qr-code", 1, in.swiggy.grouporder.analytics.a.b(aVar2, str9), aVar2.c()));
        String str10 = mVar.t;
        if (str10 == null) {
            str10 = "";
        }
        in.swiggy.android.analytics.interfaces.a aVar5 = aVar2.f84381a;
        aVar5.a(aVar5.s("menu", "impression-grp-order-half-card-item", "start-ordering-button", 2, in.swiggy.grouporder.analytics.a.b(aVar2, str10), aVar2.c()));
        String str11 = mVar.t;
        String str12 = str11 != null ? str11 : "";
        in.swiggy.android.analytics.interfaces.a aVar6 = aVar2.f84381a;
        aVar6.a(aVar6.s("menu", "impression-grp-order-half-card-item", "share-link-button", 3, in.swiggy.grouporder.analytics.a.b(aVar2, str12), aVar2.c()));
    }

    public final void c4(String str, Function0 function0) {
        String str2;
        o oVar;
        u uVarE = this.f84518g.e();
        if (uVarE == null || (oVar = uVarE.f84464e) == null || (str2 = oVar.f84443a) == null) {
            str2 = "";
        }
        in.swiggy.grouporder.states.s sVar = new in.swiggy.grouporder.states.s(str, new in.swiggy.grouporder.states.a(str2, new b(function0, 1)));
        q0 q0Var = this.B;
        q0Var.getClass();
        q0Var.l(null, sVar);
        n.w(ViewModelKt.getViewModelScope(this), null, null, new GroupOrderInteractionViewModel$showSuccessDialog$3(this, function0, null), 3);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        u1 u1Var = this.r;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        j jVar = this.A;
        if (jVar != null) {
            r rVar = this.y;
            if (rVar == null) {
                Intrinsics.l("exoPlayer");
                throw null;
            }
            rVar.l(jVar);
        }
        this.A = null;
        in.swiggy.android.widget.commons.helpers.a aVarS3 = S3();
        in.swiggy.android.commonsui.exoplayer.f fVar = aVarS3.f69580c;
        if (fVar != null) {
            fVar.a();
        }
        aVarS3.f69580c = null;
        aVarS3.f69579a.release();
        super.onCleared();
    }
}
