package in.swiggy.grouporder;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.android.widget.restaurant.card.compose.r1;
import in.swiggy.grouporder.data.config.d0;
import in.swiggy.grouporder.data.config.o;
import in.swiggy.grouporder.data.config.r;
import in.swiggy.grouporder.data.config.u;
import in.swiggy.grouporder.states.AssetType;
import in.swiggy.grouporder.states.InteractionType;
import in.swiggy.grouporder.states.t;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.text.x;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/grouporder/GroupOrderInteractionFragment;", "Lin/swiggy/grouporder/GroupOrderNavEntryDialogFragment;", "<init>", "()V", "grouporder"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GroupOrderInteractionFragment extends GroupOrderNavEntryDialogFragment {
    public static final /* synthetic */ kotlin.reflect.k[] X = {new MutablePropertyReference1Impl(GroupOrderInteractionFragment.class, DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "getRestaurantId()Ljava/lang/String;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, GroupOrderInteractionFragment.class, "interactionType", "getInteractionType()Lin/swiggy/grouporder/states/InteractionType;", 0), new MutablePropertyReference1Impl(GroupOrderInteractionFragment.class, "groupCartId", "getGroupCartId()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(GroupOrderInteractionFragment.class, "hostName", "getHostName()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(GroupOrderInteractionFragment.class, "deeplink", "getDeeplink()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(GroupOrderInteractionFragment.class, "errorMessage", "getErrorMessage()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(GroupOrderInteractionFragment.class, "hasHostDeletedGroupCart", "getHasHostDeletedGroupCart()Ljava/lang/Boolean;", 0)};
    public final in.swiggy.android.commonapp.navigator.a O;
    public final in.swiggy.android.commonapp.navigator.a P;
    public final in.swiggy.android.commonapp.navigator.a Q;
    public final in.swiggy.android.commonapp.navigator.a R;
    public final in.swiggy.android.commonapp.navigator.a S;
    public final in.swiggy.android.commonapp.navigator.a T;
    public final in.swiggy.android.commonapp.navigator.a U;
    public javax.inject.a V;
    public final Lazy W;

    public GroupOrderInteractionFragment() {
        int i2 = 28;
        this.O = new in.swiggy.android.commonapp.navigator.a(i2);
        this.P = new in.swiggy.android.commonapp.navigator.a(i2);
        this.Q = new in.swiggy.android.commonapp.navigator.a(i2);
        this.R = new in.swiggy.android.commonapp.navigator.a(i2);
        this.S = new in.swiggy.android.commonapp.navigator.a(i2);
        this.T = new in.swiggy.android.commonapp.navigator.a(i2);
        this.U = new in.swiggy.android.commonapp.navigator.a(i2);
        d dVar = new d(this, q.a(k.class), this);
        Lazy lazy = p.f32020a;
        this.W = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) dVar);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, in.swiggy.android.grouporder.f.BottomSheetDialogStyle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(new androidx.compose.runtime.internal.f(new c(this, 0), true, 1857881268));
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        u1().S3().a(false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        u1().S3().a(true);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        try {
            super.onStart();
        } catch (WindowManager.BadTokenException unused) {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        } catch (IllegalStateException unused2) {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        m0 m0VarO;
        String str;
        String str2;
        String str3;
        d0 d0Var;
        d0 d0Var2;
        d0 d0Var3;
        String str4;
        d0 d0Var4;
        String str5;
        String str6;
        in.swiggy.grouporder.data.config.l lVar;
        in.swiggy.grouporder.data.config.l lVar2;
        in.swiggy.grouporder.data.config.l lVar3;
        String str7;
        in.swiggy.grouporder.data.config.l lVar4;
        String str8;
        String str9;
        o oVar;
        String str10;
        String str11;
        t tVar;
        in.swiggy.grouporder.data.config.i iVar;
        r rVar;
        String str12;
        in.swiggy.grouporder.data.config.c cVar;
        in.swiggy.grouporder.data.config.c cVar2;
        String str13;
        in.swiggy.grouporder.data.config.c cVar3;
        String str14;
        in.swiggy.grouporder.data.config.c cVar4;
        in.swiggy.grouporder.data.config.c cVar5;
        String str15;
        String str16;
        o oVar2;
        o oVar3;
        view.getClass();
        super.onViewCreated(view, bundle);
        final k kVarU1 = u1();
        kotlin.reflect.k[] kVarArr = X;
        final int i2 = 1;
        InteractionType interactionType = (InteractionType) this.P.getValue(this, kVarArr[1]);
        String str17 = (String) this.Q.getValue(this, kVarArr[2]);
        final int i3 = 0;
        String str18 = (String) this.O.getValue(this, kVarArr[0]);
        String str19 = (String) this.R.getValue(this, kVarArr[3]);
        String str20 = (String) this.T.getValue(this, kVarArr[5]);
        Boolean bool = (Boolean) this.U.getValue(this, kVarArr[6]);
        ICartServiceProvider iCartServiceProvider = kVarU1.f84521j;
        q0 q0Var = kVarU1.B;
        in.swiggy.grouporder.analytics.a aVar = kVarU1.f84520i;
        m mVar = kVarU1.f84518g;
        kVarU1.s = interactionType;
        if (((in.swiggy.android.repositories.saveablecontexts.f) kVarU1.R3()).T()) {
            if (str19 != null) {
                kVarU1.f84522k = str19;
            }
            if (str17 != null) {
                kVarU1.f84524m = str17;
            }
            if (str18 != null) {
                kVarU1.f84523l = str18;
            }
            switch (interactionType == null ? -1 : i.f84511a[interactionType.ordinal()]) {
                case -1:
                case 8:
                    break;
                case 0:
                default:
                    androidx.work.impl.model.p.j();
                    return;
                case 1:
                    if (str18 != null) {
                        kVarU1.U3(str18);
                    }
                    break;
                case 2:
                    if (str17 != null) {
                        if ((ICartServiceProvider.isMultiCartEnabledForScope$default(iCartServiceProvider, null, 1, null) ? !iCartServiceProvider.getActiveCartEntries().isEmpty() ? 1 : 0 : 0) == 0) {
                            kVarU1.V3();
                            String str21 = str18 == null ? "" : str18;
                            aVar.getClass();
                            in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f84381a;
                            aVar2.a(aVar2.i("menu", "impression-grp-order-half-card", "grp-order-entry-point", "-", in.swiggy.grouporder.analytics.a.b(aVar, str21), in.swiggy.grouporder.analytics.a.d(str17)));
                            String str22 = str18 == null ? "" : str18;
                            in.swiggy.android.analytics.interfaces.a aVar3 = aVar.f84381a;
                            aVar3.a(aVar3.s("menu", "impression-grp-order-half-card-item", "join-grp-button", 1, in.swiggy.grouporder.analytics.a.b(aVar, str22), in.swiggy.grouporder.analytics.a.d(str17)));
                            if (str18 == null) {
                                str18 = "";
                            }
                            in.swiggy.android.analytics.interfaces.a aVar4 = aVar.f84381a;
                            aVar4.a(aVar4.s("menu", "impression-grp-order-half-card-item", "not-now-button", 2, in.swiggy.grouporder.analytics.a.b(aVar, str18), in.swiggy.grouporder.analytics.a.d(str17)));
                        } else {
                            q0 q0Var2 = kVarU1.D;
                            MroCartEntry mroCartEntry = (MroCartEntry) CollectionsKt.firstOrNull(iCartServiceProvider.getActiveCartEntries());
                            String strF = (mroCartEntry == null || (cart = mroCartEntry.getCart()) == null || (m0VarO = cart.o()) == null) ? null : m0VarO.f();
                            if (strF == null) {
                                strF = "";
                            }
                            String strG = mVar.g();
                            if (strG == null) {
                                strG = "";
                            }
                            q0Var2.getClass();
                            q0Var2.l(null, in.swiggy.grouporder.states.h.f84566a);
                            q0Var2.l(null, new in.swiggy.grouporder.states.r(strF, strG, new e(kVarU1, 9), new e(kVarU1, 10)));
                        }
                    }
                    break;
                case 3:
                    u uVarE = mVar.e();
                    if (uVarE == null || (d0Var4 = uVarE.f84468i) == null || (str = d0Var4.f84414d) == null) {
                        str = "";
                    }
                    String str23 = mVar.n;
                    if (str23 == null) {
                        str23 = "";
                    }
                    String strT = x.t(str, "<first_name>", str23, false);
                    u uVarE2 = mVar.e();
                    String str24 = (uVarE2 == null || (d0Var3 = uVarE2.f84468i) == null || (str4 = d0Var3.f84416f) == null) ? "" : str4;
                    u uVarE3 = mVar.e();
                    if (uVarE3 == null || (d0Var2 = uVarE3.f84468i) == null || (str2 = d0Var2.b) == null) {
                        str2 = "";
                    }
                    in.swiggy.grouporder.states.a aVar5 = new in.swiggy.grouporder.states.a(str2, new e(kVarU1, 0));
                    u uVarE4 = mVar.e();
                    if (uVarE4 == null || (d0Var = uVarE4.f84468i) == null || (str3 = d0Var.f84413c) == null) {
                        str3 = "";
                    }
                    in.swiggy.grouporder.states.g gVar = new in.swiggy.grouporder.states.g(str24, strT, aVar5, new in.swiggy.grouporder.states.a(str3, new e(kVarU1, 6)), new e(kVarU1, 7));
                    q0Var.getClass();
                    q0Var.l(null, gVar);
                    break;
                case 4:
                    String str25 = mVar.s;
                    if (str25 == null) {
                        str25 = "";
                    }
                    aVar.getClass();
                    in.swiggy.android.analytics.interfaces.a aVar6 = aVar.f84381a;
                    aVar6.a(aVar6.i("menu", "impression-end-grp-cart-half-card", "end-grp-order", "-", in.swiggy.grouporder.analytics.a.b(aVar, str25), aVar.c()));
                    u uVarE5 = mVar.e();
                    String str26 = (uVarE5 == null || (lVar4 = uVarE5.f84463d) == null || (str8 = lVar4.f84439f) == null) ? "" : str8;
                    u uVarE6 = mVar.e();
                    String str27 = (uVarE6 == null || (lVar3 = uVarE6.f84463d) == null || (str7 = lVar3.f84437d) == null) ? "" : str7;
                    u uVarE7 = mVar.e();
                    if (uVarE7 == null || (lVar2 = uVarE7.f84463d) == null || (str5 = lVar2.b) == null) {
                        str5 = "";
                    }
                    in.swiggy.grouporder.states.a aVar7 = new in.swiggy.grouporder.states.a(str5, new e(kVarU1, 1));
                    u uVarE8 = mVar.e();
                    if (uVarE8 == null || (lVar = uVarE8.f84463d) == null || (str6 = lVar.f84436c) == null) {
                        str6 = "";
                    }
                    in.swiggy.grouporder.states.g gVar2 = new in.swiggy.grouporder.states.g(str26, str27, aVar7, new in.swiggy.grouporder.states.a(str6, new e(kVarU1, 20)), new e(kVarU1, 21));
                    q0Var.getClass();
                    q0Var.l(null, gVar2);
                    break;
                case 5:
                    kVarU1.b4();
                    break;
                case 6:
                    boolean zE = Intrinsics.e(bool, Boolean.TRUE);
                    String str28 = str20 == null ? "" : str20;
                    u uVarE9 = mVar.e();
                    if (uVarE9 == null || (oVar = uVarE9.f84464e) == null || (str9 = oVar.f84443a) == null) {
                        str9 = "";
                    }
                    k.Z3(kVarU1, str28, interactionType, new in.swiggy.grouporder.states.a(str9, new r1(10, kVarU1, str20, bool)), str19, zE, 8);
                    break;
                case 7:
                    u uVarE10 = mVar.e();
                    AssetType assetTypeN3 = k.N3((uVarE10 == null || (cVar5 = uVarE10.b) == null) ? null : cVar5.f84408e);
                    u uVarE11 = mVar.e();
                    if (uVarE11 == null || (cVar4 = uVarE11.b) == null || (str10 = cVar4.f84407d) == null) {
                        str10 = "";
                    }
                    String strT2 = x.t(str10, "<first_name>", kVarU1.P3(), false);
                    final int size = kVarU1.O3(kVarU1.f84523l).size();
                    String str29 = kVarU1.f84523l;
                    if (str29 == null) {
                        str29 = "";
                    }
                    aVar.getClass();
                    in.swiggy.android.analytics.interfaces.a aVar8 = aVar.f84381a;
                    String strB = in.swiggy.grouporder.analytics.a.b(aVar, str29);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("no_of_items_added", String.valueOf(size));
                    aVar8.a(aVar8.i("menu", "impression-grp-order-nudge-half-card", "grp-order-nudge", "-", strB, linkedHashMap));
                    u uVarE12 = mVar.e();
                    String str30 = (uVarE12 == null || (cVar3 = uVarE12.b) == null || (str14 = cVar3.f84405a) == null) ? "" : str14;
                    u uVarE13 = mVar.e();
                    String str31 = (uVarE13 == null || (cVar2 = uVarE13.b) == null || (str13 = cVar2.f84406c) == null) ? "" : str13;
                    u uVarE14 = mVar.e();
                    if (uVarE14 == null || (cVar = uVarE14.b) == null || (str11 = cVar.b) == null) {
                        str11 = "";
                    }
                    in.swiggy.grouporder.states.a aVar9 = new in.swiggy.grouporder.states.a(str11, new Function0() { // from class: in.swiggy.grouporder.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            String str32;
                            int i4 = i3;
                            int i5 = size;
                            k kVar = kVarU1;
                            switch (i4) {
                                case 0:
                                    String str33 = kVar.f84523l;
                                    if (str33 == null) {
                                        str33 = "";
                                    }
                                    kVar.U3(str33);
                                    in.swiggy.grouporder.analytics.a aVar10 = kVar.f84520i;
                                    String str34 = kVar.f84523l;
                                    str32 = str34 != null ? str34 : "";
                                    aVar10.getClass();
                                    in.swiggy.android.analytics.interfaces.a aVar11 = aVar10.f84381a;
                                    String strB2 = in.swiggy.grouporder.analytics.a.b(aVar10, str32);
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("no_of_items_added", String.valueOf(i5));
                                    aVar11.d(aVar11.i("menu", "click-grp-order-nudge-half-card-item", "start-ordering-button", "-", strB2, linkedHashMap2));
                                    break;
                                default:
                                    in.swiggy.grouporder.analytics.a aVar12 = kVar.f84520i;
                                    String str35 = kVar.f84523l;
                                    str32 = str35 != null ? str35 : "";
                                    aVar12.getClass();
                                    in.swiggy.android.analytics.interfaces.a aVar13 = aVar12.f84381a;
                                    String strB3 = in.swiggy.grouporder.analytics.a.b(aVar12, str32);
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("no_of_items_added", String.valueOf(i5));
                                    aVar13.d(aVar13.i("menu", "click-grp-order-nudge-half-card-item", "close-button", "-", strB3, linkedHashMap3));
                                    kVar.L3();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    });
                    Function0 function0 = new Function0() { // from class: in.swiggy.grouporder.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            String str32;
                            int i4 = i2;
                            int i5 = size;
                            k kVar = kVarU1;
                            switch (i4) {
                                case 0:
                                    String str33 = kVar.f84523l;
                                    if (str33 == null) {
                                        str33 = "";
                                    }
                                    kVar.U3(str33);
                                    in.swiggy.grouporder.analytics.a aVar10 = kVar.f84520i;
                                    String str34 = kVar.f84523l;
                                    str32 = str34 != null ? str34 : "";
                                    aVar10.getClass();
                                    in.swiggy.android.analytics.interfaces.a aVar11 = aVar10.f84381a;
                                    String strB2 = in.swiggy.grouporder.analytics.a.b(aVar10, str32);
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("no_of_items_added", String.valueOf(i5));
                                    aVar11.d(aVar11.i("menu", "click-grp-order-nudge-half-card-item", "start-ordering-button", "-", strB2, linkedHashMap2));
                                    break;
                                default:
                                    in.swiggy.grouporder.analytics.a aVar12 = kVar.f84520i;
                                    String str35 = kVar.f84523l;
                                    str32 = str35 != null ? str35 : "";
                                    aVar12.getClass();
                                    in.swiggy.android.analytics.interfaces.a aVar13 = aVar12.f84381a;
                                    String strB3 = in.swiggy.grouporder.analytics.a.b(aVar12, str32);
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("no_of_items_added", String.valueOf(i5));
                                    aVar13.d(aVar13.i("menu", "click-grp-order-nudge-half-card-item", "close-button", "-", strB3, linkedHashMap3));
                                    kVar.L3();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    if (assetTypeN3 == AssetType.VIDEO) {
                        kVarU1.S3().a(true);
                        kVarU1.S3().f69579a.f0(2);
                        kVarU1.Y3();
                        u uVarE15 = mVar.e();
                        tVar = new t((uVarE15 == null || (iVar = uVarE15.f84462c) == null || (rVar = iVar.b) == null || (str12 = rVar.f84457g) == null) ? "" : str12, kVarU1.Q3().n(in.swiggy.android.commonsui.ui.g.dimen_180dp), kVarU1.Q3().q(), kVarU1.H, kVarU1.f84517f, kVarU1.S3());
                    } else {
                        tVar = null;
                    }
                    in.swiggy.grouporder.states.b bVar = new in.swiggy.grouporder.states.b(str30, strT2, str31, aVar9, null, function0, assetTypeN3, tVar);
                    q0Var.getClass();
                    q0Var.l(null, bVar);
                    break;
            }
        } else {
            InteractionType interactionType2 = InteractionType.ERROR;
            u uVarE16 = mVar.e();
            if (uVarE16 == null || (oVar3 = uVarE16.f84464e) == null || (str15 = oVar3.f84444c) == null) {
                str15 = "";
            }
            u uVarE17 = mVar.e();
            if (uVarE17 == null || (oVar2 = uVarE17.f84464e) == null || (str16 = oVar2.f84443a) == null) {
                str16 = "";
            }
            k.Z3(kVarU1, str15, interactionType2, new in.swiggy.grouporder.states.a(str16, new e(kVarU1, 19)), str19, false, 40);
        }
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new GroupOrderInteractionFragment$observeExternalTrigger$1(this, null), 3);
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new GroupOrderInteractionFragment$observeFullScreenQRForStatusBar$1(this, null), 3);
    }

    public final k u1() {
        return (k) this.W.getF87262a();
    }

    public final void v1(String str) {
        this.Q.C(this, X[2], str);
    }

    public final void w1(String str) {
        this.R.C(this, X[3], str);
    }

    public final void x1(InteractionType interactionType) {
        this.P.C(this, X[1], interactionType);
    }

    public final void y1(String str) {
        this.O.C(this, X[0], str);
    }
}
