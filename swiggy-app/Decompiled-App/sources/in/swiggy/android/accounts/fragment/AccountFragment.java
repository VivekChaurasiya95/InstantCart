package in.swiggy.android.accounts.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.y;
import androidx.compose.material.k0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.databinding.ObservableField;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.work.impl.model.p;
import coil3.network.g;
import in.swiggy.android.accounts.components.data.header.h;
import in.swiggy.android.accounts.components.data.header.n;
import in.swiggy.android.accounts.components.data.header.r;
import in.swiggy.android.accounts.components.data.header.u;
import in.swiggy.android.accounts.components.data.header.w;
import in.swiggy.android.accounts.components.ui.screen.v;
import in.swiggy.android.accounts.f;
import in.swiggy.android.accounts.viewmodel.a0;
import in.swiggy.android.accounts.viewmodel.e0;
import in.swiggy.android.accounts.viewmodel.f0;
import in.swiggy.android.accounts.viewmodel.j0;
import in.swiggy.android.accounts.viewmodel.l0;
import in.swiggy.android.accounts.viewmodel.m;
import in.swiggy.android.accounts.viewmodel.m0;
import in.swiggy.android.accounts.viewmodel.n0;
import in.swiggy.android.accounts.viewmodel.o;
import in.swiggy.android.accounts.viewmodel.q0;
import in.swiggy.android.accounts.viewmodel.r0;
import in.swiggy.android.accounts.viewmodel.s;
import in.swiggy.android.accounts.viewmodel.s0;
import in.swiggy.android.accounts.viewmodel.t0;
import in.swiggy.android.accounts.viewmodel.u0;
import in.swiggy.android.accounts.viewmodel.v0;
import in.swiggy.android.accounts.viewmodel.x;
import in.swiggy.android.accounts.viewmodel.z;
import in.swiggy.android.analytics_sdk.data.RefundsState;
import in.swiggy.android.apputils.IMRatingManager$IMRatingAction;
import in.swiggy.android.base.fragments.arch.NetworkComponentBaseFragment;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.overlays.dialog.AppRatingDialog;
import in.swiggy.android.perfkit.jankstats.e;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.tejas.oldapi.network.responses.orderhistory.i;
import in.swiggy.dls.componentkit.orderitemcard.models.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\u000e\u0010\t\u001a\u0004\u0018\u00010\b8\nX\u008a\u0084\u0002"}, d2 = {"Lin/swiggy/android/accounts/fragment/AccountFragment;", "Lin/swiggy/android/base/fragments/arch/NetworkComponentBaseFragment;", "Lin/swiggy/android/accounts/viewmodel/m;", "Lin/swiggy/android/accounts/databinding/d;", "Lin/swiggy/android/payment/behaviour/a;", "Lin/swiggy/android/perfkit/jankstats/e;", "<init>", "()V", "", "versionName", "accounts"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AccountFragment extends NetworkComponentBaseFragment<m, in.swiggy.android.accounts.databinding.d> implements in.swiggy.android.payment.behaviour.a, e {
    public static final /* synthetic */ int U1 = 0;
    public u1 A1;
    public in.swiggy.android.apputils.appUpdate.e C0;
    public final Lazy C1;
    public final d T1;
    public in.swiggy.android.ratingkit.a c1;
    public in.swiggy.android.ratingkit.interfaces.a e1;
    public in.swiggy.android.differentialapps.b g1;
    public dagger.b p1;
    public IFeatureFlags x1;
    public boolean y1;

    /* JADX INFO: renamed from: in.swiggy.android.accounts.fragment.AccountFragment$onViewCreated$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.accounts.fragment.AccountFragment$onViewCreated$1", f = "AccountFragment.kt", l = {269}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f29581a;

        public AnonymousClass1(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return AccountFragment.this.new AnonymousClass1(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f29581a;
            if (i2 == 0) {
                l.b(obj);
                AccountFragment accountFragment = AccountFragment.this;
                in.swiggy.android.apputils.appUpdate.e eVar = accountFragment.C0;
                if (eVar == null) {
                    Intrinsics.l("appUpdateManager");
                    throw null;
                }
                kotlinx.coroutines.flow.d0 d0Var = eVar.f30286d;
                k0 k0Var = new k0(accountFragment, 5);
                this.f29581a = 1;
                if (d0Var.f87958a.collect(k0Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            p.e();
            return null;
        }
    }

    public AccountFragment() {
        super(f.fragment_account_litho, q.a(m.class));
        this.y1 = true;
        this.C1 = LazyKt.lazy(new c(this, 0));
        this.T1 = new d(this, 0);
    }

    public final void C1(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        h1 h1VarD;
        in.swiggy.android.dlsutils.state.a aVar;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(258278689);
        int i3 = (i0Var2.i(this) ? 4 : 2) | i2;
        if (i0Var2.Z(i3 & 1, (i3 & 3) != 2)) {
            c0 c0VarD4 = ((m) u1()).D4();
            if (c0VarD4 == null) {
                i0Var2.j0(2094115408);
                i0Var2.s(false);
                h1VarD = null;
            } else {
                i0Var2.j0(-902279215);
                h1VarD = t.d(c0VarD4, i0Var2, 0);
                i0Var2.s(false);
            }
            ObservableField observableField = ((m) u1()).q2;
            observableField.getClass();
            Object obj = observableField.b;
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = t.p(obj);
                i0Var2.t0(objU);
            }
            h1 h1Var = (h1) objU;
            boolean zI = i0Var2.i(observableField);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                objU2 = new y(7, observableField, h1Var);
                i0Var2.t0(objU2);
            }
            j.e(h1Var, (Function1) objU2, i0Var2);
            int iIntValue = ((Number) ((m) u1()).d2.getF87262a()).intValue();
            int iE = ((m) u1()).f4().e();
            in.swiggy.android.accounts.viewmodel.f fVar = ((m) u1()).B3;
            in.swiggy.android.accounts.viewmodel.f fVar2 = ((m) u1()).g2;
            in.swiggy.android.accounts.viewmodel.f fVar3 = ((m) u1()).h2;
            ((m) u1()).Q.getClass();
            in.swiggy.android.accounts.viewmodel.f fVar4 = ((m) u1()).i2;
            in.swiggy.android.accounts.viewmodel.f fVar5 = ((m) u1()).j2;
            boolean zW4 = ((m) u1()).W4();
            in.swiggy.android.accounts.viewmodel.j jVar = ((m) u1()).k2;
            in.swiggy.android.accounts.viewmodel.j jVar2 = ((m) u1()).m2;
            String str = (String) h1Var.getValue();
            if (str == null) {
                str = "";
            }
            i0Var = i0Var2;
            v.a(iIntValue, iE, fVar, fVar2, fVar3, fVar4, fVar5, zW4, jVar, jVar2, ((m) u1()).l2, str, ((m) u1()).E5(), (h1VarD == null || (aVar = (in.swiggy.android.dlsutils.state.a) h1VarD.getValue()) == null) ? null : in.swiggy.android.notificationkit.processors.b.O(aVar), ((m) u1()).g2, ((m) u1()).p2, com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) v1()).a()), i0Var, 0);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(this, i2, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:144:0x0565  */
    /* JADX WARN: Code duplicated, block: B:278:0x0983  */
    /* JADX WARN: Code duplicated, block: B:329:0x0b6b  */
    /* JADX WARN: Code duplicated, block: B:331:0x0b76  */
    /* JADX WARN: Code duplicated, block: B:333:0x0b7c  */
    /* JADX WARN: Code duplicated, block: B:334:0x0b85  */
    /* JADX WARN: Code duplicated, block: B:336:0x0b8b  */
    /* JADX WARN: Code duplicated, block: B:337:0x0b94 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:338:0x0b96  */
    /* JADX WARN: Code duplicated, block: B:339:0x0b9c  */
    /* JADX WARN: Code duplicated, block: B:342:0x0bb1  */
    /* JADX WARN: Code duplicated, block: B:343:0x0bb4  */
    /* JADX WARN: Code duplicated, block: B:346:0x0bd5  */
    /* JADX WARN: Code duplicated, block: B:393:0x0cb4  */
    /* JADX WARN: Code duplicated, block: B:395:0x0cba  */
    /* JADX WARN: Code duplicated, block: B:396:0x0cc5  */
    /* JADX WARN: Code duplicated, block: B:400:0x0cdf  */
    /* JADX WARN: Code duplicated, block: B:403:0x0ceb  */
    /* JADX WARN: Code duplicated, block: B:442:0x0e52  */
    /* JADX WARN: Code duplicated, block: B:444:0x0e5f  */
    /* JADX WARN: Code duplicated, block: B:446:0x0e62  */
    /* JADX WARN: Code duplicated, block: B:448:0x0e65  */
    /* JADX WARN: Code duplicated, block: B:451:0x0e6c  */
    /* JADX WARN: Code duplicated, block: B:452:0x0e77  */
    /* JADX WARN: Code duplicated, block: B:455:0x0e84  */
    /* JADX WARN: Code duplicated, block: B:456:0x0e87  */
    /* JADX WARN: Code duplicated, block: B:461:0x0e93  */
    /* JADX WARN: Code duplicated, block: B:464:0x0e99  */
    /* JADX WARN: Code duplicated, block: B:465:0x0e9c  */
    /* JADX WARN: Code duplicated, block: B:467:0x0ea0  */
    /* JADX WARN: Code duplicated, block: B:468:0x0ea5  */
    /* JADX WARN: Code duplicated, block: B:472:0x0eb3  */
    /* JADX WARN: Code duplicated, block: B:475:0x0ec2  */
    /* JADX WARN: Code duplicated, block: B:476:0x0ec5  */
    /* JADX WARN: Code duplicated, block: B:480:0x0ed5  */
    /* JADX WARN: Code duplicated, block: B:483:0x0ef2  */
    /* JADX WARN: Code duplicated, block: B:485:0x0ef7  */
    /* JADX WARN: Code duplicated, block: B:487:0x0f03  */
    /* JADX WARN: Code duplicated, block: B:488:0x0f06  */
    /* JADX WARN: Code duplicated, block: B:544:0x0e68 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:552:0x0568 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v92, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r10v93, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v94, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v95, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v96 */
    /* JADX WARN: Type inference failed for: r10v98 */
    /* JADX WARN: Type inference failed for: r10v99, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r69v0, types: [java.util.List] */
    public final void D1(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        boolean z;
        boolean z2;
        boolean z3;
        Iterator it;
        in.swiggy.android.accounts.dataModel.d tVar;
        in.swiggy.android.accounts.dataModel.d gVar;
        Iterator it2;
        in.swiggy.android.accounts.dataModel.d wVar;
        in.swiggy.android.accounts.dataModel.d jVar;
        in.swiggy.android.accounts.dataModel.d lVar;
        h1 h1Var;
        ArrayList arrayList;
        String str;
        Lazy lazy;
        ArrayList arrayList2;
        boolean z4;
        List list;
        int i3;
        int i4;
        boolean z5;
        boolean z6;
        int i5;
        int i6;
        int i7;
        boolean z7;
        String str2;
        RefundsState refundsState;
        boolean z8;
        Function0 function0;
        boolean zI;
        Object objU;
        boolean z9;
        boolean zI2;
        Object objU2;
        String str3;
        BusinessLine businessLine;
        int i8;
        String string;
        String string2;
        w0 w0Var;
        o oVar;
        o oVar2;
        o oVar3;
        ArrayList arrayList3;
        String str4;
        Lazy lazy2;
        ArrayList arrayList4;
        int i9;
        h1 h1Var2;
        boolean z10;
        ArrayList arrayList5;
        List list2;
        ?? C;
        List listJ4;
        boolean z11;
        Object objU3;
        o oVar4;
        o oVar5;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1890138105);
        int i10 = i2 | (i0Var2.i(this) ? 4 : 2);
        boolean z12 = false;
        boolean z13 = true;
        if (i0Var2.Z(i10 & 1, (i10 & 3) != 2)) {
            h1 h1VarN = g.N(((m) u1()).C0, i0Var2);
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            List list3 = (h1VarN == null || (oVar5 = (o) h1VarN.getValue()) == null) ? null : oVar5.v;
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (list3 == null) {
                i0Var2.j0(-1127731208);
                i0Var2.s(false);
                z = true;
            } else {
                i0Var2.j0(-1127731207);
                i0Var2.j0(-1006209203);
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it3.next();
                    if (aVar instanceof a0) {
                        i0Var2.j0(-1422435416);
                        a0 a0Var = (a0) aVar;
                        z2 = z13;
                        arrayList7.add(new h(a0Var.v, a0Var.w, a0Var.x, a0Var.y, a0Var.z, a0Var.B, a0Var.F ? ((in.swiggy.android.differentialapps.c) F1()).a().f41494h : a0Var.A ? in.swiggy.android.composer.c.bg_one_black_header : in.swiggy.android.composer.c.bg_one_active_new, H1(), a0Var.C, a0Var.D, a0Var.E, a0Var.F, a0Var.G));
                        z12 = false;
                        i0Var2.s(false);
                    } else {
                        z2 = z13;
                        if (aVar instanceof v0) {
                            i0Var2.j0(-1422404047);
                            i0Var2.s(z12);
                            v0 v0Var = (v0) aVar;
                            arrayList7.add(new w(v0Var.v, v0Var.w, v0Var.x, v0Var.y, v0Var.z));
                        } else if (aVar instanceof q0) {
                            i0Var2.j0(-1422388748);
                            q0 q0Var = (q0) aVar;
                            String str5 = q0Var.v;
                            String str6 = q0Var.w;
                            u uVarI1 = I1(q0Var.x);
                            in.swiggy.android.accounts.viewmodel.h hVar = q0Var.E;
                            String str7 = q0Var.z;
                            int i11 = Intrinsics.e(str7, "LITE") ? in.swiggy.dls.componentkit.f.icon_one_lite_horizontal_logo : in.swiggy.android.commonsui.ui.h.ic_one_on_both_b_and_w;
                            boolean z14 = q0Var.B;
                            arrayList7.add(new in.swiggy.android.accounts.components.data.header.q(str5, str6, str7, uVarI1, hVar, i11, z14 ? z2 : q0Var.A, z14, g.N(q0Var.C, i0Var2), g.N(q0Var.D, i0Var2), q0Var.y));
                            z12 = false;
                            i0Var2.s(false);
                        } else if (aVar instanceof e0) {
                            i0Var2.j0(-1422351089);
                            e0 e0Var = (e0) aVar;
                            arrayList7.add(new in.swiggy.android.accounts.components.data.header.m(e0Var.v, e0Var.w, J1(e0Var.x), in.swiggy.dls.componentkit.f.dls_ck_ic_one_blck_accounts, e0Var.y, e0Var.A, g.N(e0Var.z, i0Var2)));
                            z12 = false;
                            i0Var2.s(false);
                        } else if (aVar instanceof in.swiggy.android.accounts.viewmodel.d0) {
                            i0Var2.j0(-1422331831);
                            i0Var2.s(false);
                            in.swiggy.android.accounts.viewmodel.d0 d0Var = (in.swiggy.android.accounts.viewmodel.d0) aVar;
                            arrayList7.add(new in.swiggy.android.accounts.components.data.header.l(d0Var.v, d0Var.w));
                        } else if (aVar instanceof in.swiggy.android.accounts.viewmodel.c0) {
                            i0Var2.j0(-1422325805);
                            in.swiggy.android.accounts.viewmodel.c0 c0Var = (in.swiggy.android.accounts.viewmodel.c0) aVar;
                            arrayList7.add(new in.swiggy.android.accounts.components.data.header.j(c0Var.v, c0Var.w, c0Var.D, I1(c0Var.x), in.swiggy.android.composer.c.ic_rectangle_new_expired, Intrinsics.e(c0Var.z, "LITE") ? in.swiggy.dls.componentkit.f.icon_one_lite_horizontal_logo : in.swiggy.android.commonsui.ui.h.ic_one_on_both_b_and_w, c0Var.A, g.N(c0Var.B, i0Var2), g.N(c0Var.C, i0Var2), c0Var.y));
                            z12 = false;
                            i0Var2.s(false);
                        } else if (aVar instanceof j0) {
                            i0Var2.j0(-1422294027);
                            j0 j0Var = (j0) aVar;
                            arrayList7.add(new n(j0Var.v, j0Var.w, j0Var.x, g.N(j0Var.y, i0Var2), g.N(j0Var.B, i0Var2), j0Var.z, j0Var.A));
                            z12 = false;
                            i0Var2.s(false);
                        } else if (aVar instanceof in.swiggy.android.accounts.viewmodel.y) {
                            i0Var2.j0(-1422274062);
                            i0Var2.s(false);
                            in.swiggy.android.accounts.viewmodel.y yVar = (in.swiggy.android.accounts.viewmodel.y) aVar;
                            arrayList7.add(new in.swiggy.android.accounts.components.data.header.f(yVar.v, yVar.w, yVar.A, yVar.x, yVar.y, yVar.z));
                        } else if (aVar instanceof r0) {
                            i0Var2.j0(-1422257435);
                            i0Var2.s(false);
                            r0 r0Var = (r0) aVar;
                            arrayList7.add(new r(r0Var.v, r0Var.w, r0Var.x, r0Var.y, r0Var.z));
                        } else if (aVar instanceof s) {
                            i0Var2.j0(-1422242842);
                            i0Var2.s(false);
                            s sVar = (s) aVar;
                            arrayList7.add(new in.swiggy.android.accounts.components.data.header.a(sVar.v, sVar.x, sVar.y, sVar.z, sVar.w, sVar.A, sVar.B, sVar.C, sVar.D));
                        } else if (aVar instanceof t0) {
                            i0Var2.j0(-1422218912);
                            z12 = false;
                            i0Var2.s(false);
                            arrayList7.add(new in.swiggy.android.accounts.components.data.header.s(((t0) aVar).v));
                        } else if (aVar instanceof s0) {
                            i0Var2.j0(-1422213762);
                            i0Var2.s(false);
                            F1();
                            s0 s0Var = (s0) aVar;
                            arrayList7.add(new in.swiggy.android.accounts.components.data.header.t(s0Var.v, s0Var.w, s0Var.x, s0Var.y, s0Var.z, s0Var.D, s0Var.E, s0Var.F, s0Var.C, null, s0Var.A, s0Var.B, s0Var.G, s0Var.H, null, s0Var.I, s0Var.J, 512));
                        } else if (aVar instanceof in.swiggy.android.accounts.viewmodel.t) {
                            i0Var2.j0(-1422175047);
                            i0Var2.j0(49117635);
                            ArrayList arrayList8 = ((in.swiggy.android.accounts.viewmodel.t) aVar).v;
                            ArrayList arrayList9 = new ArrayList();
                            Iterator it4 = arrayList8.iterator();
                            while (it4.hasNext()) {
                                in.swiggy.android.base.h hVar2 = (in.swiggy.android.base.h) it4.next();
                                if (hVar2 instanceof a0) {
                                    i0Var2.j0(1473667016);
                                    a0 a0Var2 = (a0) hVar2;
                                    it2 = it4;
                                    jVar = new h(a0Var2.v, a0Var2.w, a0Var2.x, a0Var2.y, a0Var2.z, a0Var2.B, a0Var2.F ? ((in.swiggy.android.differentialapps.c) F1()).a().f41494h : a0Var2.A ? in.swiggy.android.composer.c.bg_one_black_header : in.swiggy.android.composer.c.bg_one_active_new, H1(), a0Var2.C, a0Var2.D, a0Var2.E, a0Var2.F, a0Var2.G);
                                    i0Var2.s(false);
                                } else {
                                    it2 = it4;
                                    if (hVar2 instanceof x) {
                                        i0Var2.j0(1473693438);
                                        i0Var2.s(false);
                                        wVar = new in.swiggy.android.accounts.components.data.footer.e(((x) hVar2).v);
                                    } else {
                                        if (hVar2 instanceof n0) {
                                            i0Var2.j0(1473696796);
                                            i0Var2.s(false);
                                            lVar = new in.swiggy.android.accounts.components.data.header.o(((n0) hVar2).v);
                                        } else if (hVar2 instanceof e0) {
                                            i0Var2.j0(-1559929900);
                                            e0 e0Var2 = (e0) hVar2;
                                            jVar = new in.swiggy.android.accounts.components.data.header.m(e0Var2.v, e0Var2.w, J1(e0Var2.x), in.swiggy.dls.componentkit.f.dls_ck_ic_one_blck_accounts, e0Var2.y, e0Var2.A, g.N(e0Var2.z, i0Var2));
                                            i0Var2.s(false);
                                        } else if (hVar2 instanceof v0) {
                                            i0Var2.j0(1473716413);
                                            i0Var2.s(false);
                                            v0 v0Var2 = (v0) hVar2;
                                            wVar = new w(v0Var2.v, v0Var2.w, v0Var2.x, v0Var2.y, v0Var2.z);
                                        } else if (hVar2 instanceof q0) {
                                            i0Var2.j0(-1559061187);
                                            q0 q0Var2 = (q0) hVar2;
                                            String str8 = q0Var2.v;
                                            String str9 = q0Var2.w;
                                            u uVarI2 = I1(q0Var2.x);
                                            in.swiggy.android.accounts.viewmodel.h hVar3 = q0Var2.E;
                                            String str10 = q0Var2.z;
                                            int i12 = Intrinsics.e(str10, "LITE") ? in.swiggy.dls.componentkit.f.icon_one_lite_horizontal_logo : in.swiggy.android.commonsui.ui.h.ic_one_on_both_b_and_w;
                                            boolean z15 = q0Var2.B;
                                            jVar = new in.swiggy.android.accounts.components.data.header.q(str8, str9, str10, uVarI2, hVar3, i12, (z15 || q0Var2.A) ? z2 : false, z15, g.N(q0Var2.C, i0Var2), g.N(q0Var2.D, i0Var2), q0Var2.y);
                                            i0Var2.s(false);
                                        } else if (hVar2 instanceof in.swiggy.android.accounts.viewmodel.d0) {
                                            i0Var2.j0(1473757660);
                                            i0Var2.s(false);
                                            in.swiggy.android.accounts.viewmodel.d0 d0Var2 = (in.swiggy.android.accounts.viewmodel.d0) hVar2;
                                            lVar = new in.swiggy.android.accounts.components.data.header.l(d0Var2.v, d0Var2.w);
                                        } else if (hVar2 instanceof in.swiggy.android.accounts.viewmodel.c0) {
                                            i0Var2.j0(1473761619);
                                            in.swiggy.android.accounts.viewmodel.c0 c0Var2 = (in.swiggy.android.accounts.viewmodel.c0) hVar2;
                                            jVar = new in.swiggy.android.accounts.components.data.header.j(c0Var2.v, c0Var2.w, c0Var2.D, I1(c0Var2.x), in.swiggy.android.composer.c.ic_rectangle_new_expired, Intrinsics.e(c0Var2.z, "LITE") ? in.swiggy.dls.componentkit.f.icon_one_lite_horizontal_logo : in.swiggy.android.commonsui.ui.h.ic_one_on_both_b_and_w, c0Var2.A, g.N(c0Var2.B, i0Var2), g.N(c0Var2.C, i0Var2), c0Var2.y);
                                            i0Var2.s(false);
                                        } else {
                                            i0Var2.j0(-1557222857);
                                            i0Var2.s(false);
                                            wVar = null;
                                        }
                                        wVar = lVar;
                                    }
                                    if (wVar != null) {
                                        arrayList9.add(wVar);
                                    }
                                    it4 = it2;
                                }
                                wVar = jVar;
                                if (wVar != null) {
                                    arrayList9.add(wVar);
                                }
                                it4 = it2;
                            }
                            z12 = false;
                            i0Var2.s(false);
                            arrayList7.add(new in.swiggy.android.accounts.components.data.header.b(arrayList9));
                            i0Var2.s(false);
                        } else if (aVar instanceof in.swiggy.android.accounts.viewmodel.v) {
                            i0Var2.j0(-1422170294);
                            i0Var2.j0(-313036243);
                            ArrayList<in.swiggy.android.base.h> arrayList10 = ((in.swiggy.android.accounts.viewmodel.v) aVar).v;
                            ArrayList arrayList11 = new ArrayList();
                            for (in.swiggy.android.base.h hVar4 : arrayList10) {
                                if (hVar4 instanceof j0) {
                                    i0Var2.j0(1567263142);
                                    j0 j0Var2 = (j0) hVar4;
                                    in.swiggy.android.accounts.dataModel.d nVar = new n(j0Var2.v, j0Var2.w, j0Var2.x, g.N(j0Var2.y, i0Var2), g.N(j0Var2.B, i0Var2), j0Var2.z, j0Var2.A);
                                    i0Var2.s(false);
                                    gVar = nVar;
                                } else if (hVar4 instanceof in.swiggy.android.accounts.viewmodel.y) {
                                    i0Var2.j0(1567279592);
                                    i0Var2.s(false);
                                    in.swiggy.android.accounts.viewmodel.y yVar2 = (in.swiggy.android.accounts.viewmodel.y) hVar4;
                                    gVar = new in.swiggy.android.accounts.components.data.header.f(yVar2.v, yVar2.w, yVar2.A, yVar2.x, yVar2.y, yVar2.z);
                                } else if (hVar4 instanceof r0) {
                                    i0Var2.j0(1341438530);
                                    i0Var2.s(false);
                                    r0 r0Var2 = (r0) hVar4;
                                    gVar = new r(r0Var2.v, r0Var2.w, r0Var2.x, r0Var2.y, r0Var2.z);
                                } else if (hVar4 instanceof z) {
                                    i0Var2.j0(1341996902);
                                    i0Var2.s(false);
                                    z zVar = (z) hVar4;
                                    gVar = new in.swiggy.android.accounts.components.data.header.g(zVar.v, zVar.w, zVar.x, zVar.y);
                                } else {
                                    i0Var2.j0(1342337064);
                                    i0Var2.s(false);
                                    gVar = null;
                                }
                                if (gVar != null) {
                                    arrayList11.add(gVar);
                                }
                            }
                            i0Var2.s(false);
                            arrayList7.add(new in.swiggy.android.accounts.components.data.header.d(arrayList11));
                            i0Var2.s(false);
                            z12 = false;
                        } else if (aVar instanceof in.swiggy.android.accounts.viewmodel.w0) {
                            i0Var2.j0(-1422167096);
                            ArrayList arrayList12 = ((in.swiggy.android.accounts.viewmodel.w0) aVar).v;
                            ArrayList arrayList13 = new ArrayList();
                            Iterator it5 = arrayList12.iterator();
                            while (it5.hasNext()) {
                                in.swiggy.android.base.h hVar5 = (in.swiggy.android.base.h) it5.next();
                                if (hVar5 instanceof s) {
                                    s sVar2 = (s) hVar5;
                                    it = it5;
                                    tVar = new in.swiggy.android.accounts.components.data.header.a(sVar2.v, sVar2.x, sVar2.y, sVar2.z, sVar2.w, sVar2.A, sVar2.B, sVar2.C, sVar2.D);
                                } else {
                                    it = it5;
                                    if (hVar5 instanceof t0) {
                                        tVar = new in.swiggy.android.accounts.components.data.header.s(((t0) hVar5).v);
                                    } else if (hVar5 instanceof s0) {
                                        F1();
                                        s0 s0Var2 = (s0) hVar5;
                                        tVar = new in.swiggy.android.accounts.components.data.header.t(s0Var2.v, s0Var2.w, s0Var2.x, s0Var2.y, s0Var2.z, s0Var2.D, s0Var2.E, s0Var2.F, s0Var2.C, null, s0Var2.A, s0Var2.B, null, false, null, s0Var2.I, null, 78336);
                                    } else {
                                        tVar = null;
                                    }
                                }
                                if (tVar != null) {
                                    arrayList13.add(tVar);
                                }
                                it5 = it;
                            }
                            arrayList7.add(new in.swiggy.android.accounts.components.data.header.x(arrayList13));
                            z12 = false;
                            i0Var2.s(false);
                        } else if (aVar instanceof u0) {
                            i0Var2.j0(-1422163458);
                            i0Var2.s(false);
                            u0 u0Var = (u0) aVar;
                            arrayList7.add(new in.swiggy.android.accounts.components.data.header.v(u0Var.v, u0Var.w, u0Var.x, u0Var.y));
                        } else {
                            if (aVar instanceof in.swiggy.android.accounts.inappupdate.a) {
                                i0Var2.j0(-1422150002);
                                in.swiggy.android.accounts.inappupdate.a aVar2 = (in.swiggy.android.accounts.inappupdate.a) aVar;
                                String str11 = aVar2.v;
                                String str12 = aVar2.w;
                                in.swiggy.android.accounts.components.ui.header.c cVar = aVar2.D;
                                boolean z16 = aVar2.z;
                                String str13 = aVar2.x;
                                boolean zI3 = i0Var2.i(aVar) | i0Var2.i(this);
                                Object objU4 = i0Var2.U();
                                if (zI3 || objU4 == w0Var2) {
                                    z3 = false;
                                    objU4 = new com.moengage.pushbase.internal.action.b(aVar2, this, false, 23);
                                    i0Var2.t0(objU4);
                                } else {
                                    z3 = false;
                                }
                                arrayList7.add(new in.swiggy.android.accounts.components.data.header.e(str11, str12, str13, (Function0) objU4, cVar, z16, null));
                            } else {
                                it3 = it3;
                                z3 = false;
                                i0Var2.j0(-1166072708);
                            }
                            i0Var2.s(z3);
                            z12 = z3;
                            it3 = it3;
                        }
                        z13 = z2;
                        z12 = false;
                    }
                    z13 = z2;
                }
                boolean z17 = z12;
                z = z13;
                i0Var2.s(z17);
                i0Var2.s(z17);
            }
            ArrayList arrayList14 = new ArrayList();
            List list4 = (h1VarN == null || (oVar4 = (o) h1VarN.getValue()) == null) ? null : oVar4.w;
            Lazy lazy3 = this.C1;
            String str14 = "";
            if (list4 == null || (!list4.isEmpty()) != z) {
                h1Var = h1VarN;
                arrayList = arrayList7;
                str = "";
                lazy = lazy3;
                arrayList2 = arrayList6;
                z4 = false;
                i0Var2.j0(-225256226);
            } else {
                i0Var2.j0(-186114603);
                String string3 = list4.size() < 2 ? getResources().getString(in.swiggy.android.accounts.h.account_controller__active_order_singular) : getResources().getString(in.swiggy.android.accounts.h.account_controller__active_order_plural);
                string3.getClass();
                arrayList14.add(new in.swiggy.android.accounts.components.data.activeOrder.b(string3));
                Iterator it6 = list4.iterator();
                int i13 = 0;
                while (it6.hasNext()) {
                    int i14 = i13 + 1;
                    in.swiggy.android.base.h hVar6 = (in.swiggy.android.base.h) it6.next();
                    if (hVar6 instanceof in.swiggy.android.accounts.viewmodel.q) {
                        i0Var2.j0(2072224347);
                        in.swiggy.android.accounts.viewmodel.q qVar = (in.swiggy.android.accounts.viewmodel.q) hVar6;
                        boolean z18 = qVar.V;
                        boolean z19 = qVar.v;
                        String str15 = qVar.w;
                        String str16 = qVar.x;
                        String str17 = qVar.y;
                        String str18 = qVar.z;
                        lazy2 = lazy3;
                        double d2 = qVar.A;
                        String strK4 = qVar.k4();
                        Spanned spanned = qVar.C;
                        boolean z20 = z18 ? true : qVar.D;
                        boolean z21 = qVar.E;
                        boolean z22 = qVar.F;
                        Function0 function1 = qVar.G;
                        Function0 function2 = qVar.O;
                        Function0 function3 = qVar.H;
                        Function0 function4 = qVar.I;
                        String str19 = qVar.J;
                        String str20 = qVar.K;
                        String strH4 = qVar.h4();
                        int i15 = qVar.L;
                        String str21 = qVar.S;
                        boolean z23 = qVar.T;
                        boolean z24 = z18 ? false : qVar.v;
                        Integer num = qVar.U;
                        int i16 = in.swiggy.android.composer.c.bg_angled_rectangle;
                        boolean z25 = i13 != 0;
                        List list5 = qVar.N;
                        i iVar = z18 ? qVar.P : null;
                        BusinessLine businessLineI4 = qVar.i4();
                        boolean z26 = !z18;
                        F1();
                        Spanned spanned2 = qVar.C;
                        List list6 = qVar.N;
                        ArrayList arrayList15 = new ArrayList();
                        for (Object obj : list6) {
                            String str22 = str14;
                            double d3 = d2;
                            if (obj instanceof in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.a) {
                                arrayList15.add(obj);
                            }
                            str14 = str22;
                            d2 = d3;
                        }
                        str4 = str14;
                        double d4 = d2;
                        ArrayList<in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b> arrayList16 = new ArrayList();
                        Iterator it7 = list6.iterator();
                        while (it7.hasNext()) {
                            Object next = it7.next();
                            Iterator it8 = it7;
                            if (next instanceof in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b) {
                                arrayList16.add(next);
                            }
                            it7 = it8;
                        }
                        ArrayList arrayList17 = new ArrayList();
                        Iterator it9 = list6.iterator();
                        while (it9.hasNext()) {
                            Object next2 = it9.next();
                            Iterator it10 = it9;
                            if (next2 instanceof in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.c) {
                                arrayList17.add(next2);
                            }
                            it9 = it10;
                        }
                        String strB = qVar.x != null ? in.swiggy.android.commons.utils.contextservice.c.b(200, 200, 224, qVar.V3(), null, qVar.x, false, false) : null;
                        String str23 = qVar.y;
                        String str24 = str23 == null ? str4 : str23;
                        String str25 = qVar.z;
                        String str26 = str25 == null ? str4 : str25;
                        if (arrayList15.isEmpty()) {
                            if (arrayList16.size() > 1 || !qVar.T) {
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                        } else if (arrayList15.size() > 1 || !qVar.T) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        in.swiggy.dls.componentkit.orderitemcard.models.j jVar2 = new in.swiggy.dls.componentkit.orderitemcard.models.j(strB, str24, str26, true, z10);
                        boolean z27 = qVar.i4() == BusinessLine.Dineout;
                        if (arrayList15.isEmpty()) {
                            arrayList3 = arrayList7;
                            arrayList5 = arrayList15;
                            arrayList4 = arrayList6;
                            list2 = list5;
                            i9 = i14;
                            if (arrayList17.isEmpty()) {
                                h1Var2 = h1VarN;
                                if (arrayList16.isEmpty()) {
                                    C = spanned2 != null ? kotlin.collections.z.c(new in.swiggy.dls.componentkit.orderitemcard.models.h("", null, spanned2.toString(), qVar.S, qVar.U, null, 34)) : EmptyList.f87280a;
                                } else {
                                    C = new ArrayList(b0.q(arrayList16, 10));
                                    for (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b bVar : arrayList16) {
                                        C.add(new in.swiggy.dls.componentkit.orderitemcard.models.h(bVar.i(), null, bVar.h(), bVar.g(), bVar.f(), null, 34));
                                    }
                                }
                            } else {
                                C = new ArrayList(b0.q(arrayList17, 10));
                                Iterator it11 = arrayList17.iterator();
                                while (it11.hasNext()) {
                                    in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.c cVar2 = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.c) it11.next();
                                    String strE = cVar2.e();
                                    String strD = cVar2.d();
                                    Integer numC = cVar2.c();
                                    EmptyList emptyList = EmptyList.f87280a;
                                    TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                                    strE.getClass();
                                    emptyList.getClass();
                                    textColor.getClass();
                                    List<in.swiggy.android.tejas.oldapi.models.order.e> listA = cVar2.a();
                                    ArrayList arrayList18 = new ArrayList(b0.q(listA, 10));
                                    for (in.swiggy.android.tejas.oldapi.models.order.e eVar : listA) {
                                        arrayList18.add(new in.swiggy.dls.componentkit.orderitemcard.models.l(eVar.b(), eVar.a(), null));
                                        h1VarN = h1VarN;
                                        it11 = it11;
                                    }
                                    C.add(new in.swiggy.dls.componentkit.orderitemcard.models.h(strE, arrayList18, null, strD, numC, textColor));
                                    h1VarN = h1VarN;
                                }
                            }
                            ?? r69 = C;
                            if (!arrayList5.isEmpty()) {
                                listJ4 = qVar.j4(arrayList5.size());
                            } else if (!arrayList16.isEmpty()) {
                                listJ4 = qVar.j4(arrayList16.size());
                            } else if (!arrayList17.isEmpty()) {
                                listJ4 = qVar.j4(arrayList17.size());
                            } else if (spanned2 != null) {
                                listJ4 = qVar.j4(1);
                            } else {
                                listJ4 = EmptyList.f87280a;
                            }
                            List list7 = listJ4;
                            String strH5 = qVar.h4();
                            String strK5 = qVar.k4();
                            Function0 function5 = qVar.G;
                            if (qVar.i4() != BusinessLine.Dineout) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            k kVar = new k(jVar2, r69, list7, true, strH5, z27, strK5, z11, null, "", false, false, function5);
                            ThemeType themeType = (ThemeType) lazy2.getF87262a();
                            objU3 = i0Var2.U();
                            if (objU3 == w0Var2) {
                                objU3 = new in.swiggy.android.accounts.components.ui.header.e(9);
                                i0Var2.t0(objU3);
                            }
                            arrayList14.add(new in.swiggy.android.accounts.components.data.activeOrder.a(z19, str15, str16, str17, str18, d4, strK4, spanned, z20, z21, z22, function1, function2, function3, function4, str19, str20, strH4, i15, str21, z23, z24, num, i16, z25, list2, (Function1) objU3, iVar, businessLineI4, z26, kVar, themeType));
                            i0Var2.s(false);
                        } else {
                            list2 = list5;
                            C = new ArrayList(b0.q(arrayList15, 10));
                            Iterator it12 = arrayList15.iterator();
                            while (it12.hasNext()) {
                                in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.a aVar3 = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.a) it12.next();
                                ArrayList arrayList19 = arrayList15;
                                Iterator it13 = it12;
                                Pair pairA = in.swiggy.android.accounts.utils.e.a(aVar3, null);
                                String title = aVar3.getTitle();
                                List items = aVar3.getItems();
                                int i17 = i14;
                                ArrayList arrayList20 = new ArrayList(b0.q(items, 10));
                                Iterator it14 = items.iterator();
                                while (it14.hasNext()) {
                                    in.swiggy.android.tejas.oldapi.network.responses.orderhistory.g gVar2 = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.g) it14.next();
                                    arrayList20.add(new in.swiggy.dls.componentkit.orderitemcard.models.l(gVar2.getName(), gVar2.getQuantity(), null));
                                    it14 = it14;
                                    arrayList6 = arrayList6;
                                    arrayList7 = arrayList7;
                                }
                                ArrayList arrayList21 = arrayList7;
                                ArrayList arrayList22 = arrayList6;
                                C.add(new in.swiggy.dls.componentkit.orderitemcard.models.h(title, arrayList20, null, pairA != null ? qVar.f4().getString(((Number) pairA.f87263a).intValue()) : null, pairA != null ? (Integer) pairA.b : null, null, 36));
                                it12 = it13;
                                arrayList15 = arrayList19;
                                i14 = i17;
                                arrayList6 = arrayList22;
                                arrayList7 = arrayList21;
                            }
                            arrayList3 = arrayList7;
                            arrayList5 = arrayList15;
                            arrayList4 = arrayList6;
                            i9 = i14;
                        }
                        h1Var2 = h1VarN;
                        ?? r610 = C;
                        if (!arrayList5.isEmpty()) {
                            listJ4 = qVar.j4(arrayList5.size());
                        } else if (!arrayList16.isEmpty()) {
                            listJ4 = qVar.j4(arrayList16.size());
                        } else if (!arrayList17.isEmpty()) {
                            listJ4 = qVar.j4(arrayList17.size());
                        } else if (spanned2 != null) {
                            listJ4 = qVar.j4(1);
                        } else {
                            listJ4 = EmptyList.f87280a;
                        }
                        List list8 = listJ4;
                        String strH6 = qVar.h4();
                        String strK6 = qVar.k4();
                        Function0 function6 = qVar.G;
                        if (qVar.i4() != BusinessLine.Dineout) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        k kVar2 = new k(jVar2, r610, list8, true, strH6, z27, strK6, z11, null, "", false, false, function6);
                        ThemeType themeType2 = (ThemeType) lazy2.getF87262a();
                        objU3 = i0Var2.U();
                        if (objU3 == w0Var2) {
                            objU3 = new in.swiggy.android.accounts.components.ui.header.e(9);
                            i0Var2.t0(objU3);
                        }
                        arrayList14.add(new in.swiggy.android.accounts.components.data.activeOrder.a(z19, str15, str16, str17, str18, d4, strK4, spanned, z20, z21, z22, function1, function2, function3, function4, str19, str20, strH4, i15, str21, z23, z24, num, i16, z25, list2, (Function1) objU3, iVar, businessLineI4, z26, kVar2, themeType2));
                        i0Var2.s(false);
                    } else {
                        arrayList3 = arrayList7;
                        str4 = str14;
                        lazy2 = lazy3;
                        arrayList4 = arrayList6;
                        i9 = i14;
                        h1Var2 = h1VarN;
                        i0Var2.j0(-225256226);
                        i0Var2.s(false);
                    }
                    h1VarN = h1Var2;
                    it6 = it6;
                    lazy3 = lazy2;
                    str14 = str4;
                    i13 = i9;
                    arrayList6 = arrayList4;
                    arrayList7 = arrayList3;
                }
                h1Var = h1VarN;
                arrayList = arrayList7;
                str = str14;
                lazy = lazy3;
                arrayList2 = arrayList6;
                z4 = false;
            }
            i0Var2.s(z4);
            ArrayList arrayList23 = new ArrayList();
            List<f0> list9 = (h1Var == null || (oVar3 = (o) h1Var.getValue()) == null) ? null : oVar3.x;
            List list10 = (h1Var == null || (oVar2 = (o) h1Var.getValue()) == null) ? null : oVar2.y;
            List list11 = (h1Var == null || (oVar = (o) h1Var.getValue()) == null) ? null : oVar.w;
            if (list10 == null) {
                i0Var2.j0(-881762233);
                z5 = false;
            } else {
                i0Var2.j0(-881762232);
                List list12 = list9;
                if ((list12 == null || list12.isEmpty()) && (((list = list11) == null || list.isEmpty()) && !this.y1)) {
                    i3 = 1;
                } else {
                    if (list9 != null) {
                        i3 = 1;
                        if (!list9.isEmpty()) {
                        }
                        this.y1 = false;
                        if (i4 != 0) {
                            if (list10.size() == i3) {
                                string2 = getResources().getString(in.swiggy.android.accounts.h.account_controller__past_order_singular);
                            } else {
                                string2 = getResources().getString(in.swiggy.android.accounts.h.account_controller__past_order_plural);
                            }
                            string2.getClass();
                            arrayList23.add(new in.swiggy.android.accounts.components.data.pastOrder.b(string2));
                        }
                        int i18 = -427707933;
                        if (!(list9 == null && (!list9.isEmpty())) && (list10.isEmpty() || com.bumptech.glide.d.g0(((in.swiggy.android.dependencyconfig.d) v1()).a()))) {
                            z5 = false;
                            i0Var2.j0(-427707933);
                        } else {
                            i0Var2.j0(-383824240);
                            if (list9 == null) {
                                list9 = EmptyList.f87280a;
                            }
                            if (list9.size() > 1) {
                                i0Var2.j0(-383827309);
                                ArrayList arrayList24 = new ArrayList();
                                for (f0 f0Var : list9) {
                                    arrayList24.add(new in.swiggy.android.accounts.components.data.pastOrdersServiceLines.a(f0Var.v, f0Var.w, f0Var.x));
                                }
                                arrayList23.add(new in.swiggy.android.accounts.components.data.pastOrdersServiceLines.b(arrayList24));
                                z6 = false;
                            } else {
                                z6 = false;
                                i0Var2.j0(-427707933);
                            }
                            i0Var2.s(z6);
                            int i19 = 0;
                            for (Iterator it15 = list10.iterator(); it15.hasNext(); it15 = it15) {
                                int i20 = i19 + 1;
                                in.swiggy.android.base.h hVar7 = (in.swiggy.android.base.h) it15.next();
                                if (hVar7 instanceof in.swiggy.android.accounts.viewmodel.i0) {
                                    i0Var2.j0(1234565619);
                                    in.swiggy.android.accounts.viewmodel.i0 i0Var3 = (in.swiggy.android.accounts.viewmodel.i0) hVar7;
                                    l0 l0Var = i0Var3.X;
                                    String str27 = i0Var3.v;
                                    String str28 = i0Var3.w;
                                    String str29 = i0Var3.x;
                                    String str30 = i0Var3.y;
                                    double d5 = i0Var3.A;
                                    Spanned spanned3 = i0Var3.B;
                                    String strO4 = i0Var3.o4();
                                    boolean z28 = i0Var3.D;
                                    boolean z29 = i0Var3.E;
                                    boolean z30 = i0Var3.F;
                                    in.swiggy.android.tejas.oldapi.models.order.p pVar = i0Var3.G;
                                    int i21 = i0Var3.H;
                                    double d6 = i0Var3.I;
                                    boolean z31 = i0Var3.K;
                                    String str31 = i0Var3.L;
                                    boolean z32 = i0Var3.M;
                                    Boolean bool = i0Var3.N;
                                    Double d7 = i0Var3.O;
                                    String strU4 = i0Var3.u4();
                                    Function0 function7 = i0Var3.P;
                                    Function0 function8 = i0Var3.p0;
                                    Function0 function9 = i0Var3.Q;
                                    Function2 function10 = i0Var3.R;
                                    kotlin.jvm.functions.c cVar3 = i0Var3.S;
                                    Function0 function11 = i0Var3.T;
                                    String str32 = i0Var3.U;
                                    String strK7 = i0Var3.k4();
                                    int i22 = i0Var3.V;
                                    String str33 = i0Var3.A1;
                                    boolean z33 = i0Var3.T1;
                                    Integer num2 = i0Var3.C1;
                                    int i23 = in.swiggy.android.composer.c.bg_angled_rectangle;
                                    int iD = ((in.swiggy.android.commons.utils.contextservice.b) i0Var3.V3()).b.d();
                                    int iD2 = (int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) i0Var3.V3()).b.d()) / 2.26d);
                                    in.swiggy.android.tejas.oldapi.models.order.p pVar2 = i0Var3.G;
                                    if (pVar2 != null && i19 == 0 && i0Var3.F && i0Var3.i4() && i0Var3.r4()) {
                                        i6 = iD2;
                                        i7 = i19;
                                        if (kotlin.text.x.q(i0Var3.L, Order.ORDER_STATUS_DELIVERED, true) && !TextUtils.isEmpty(pVar2.getAssetId())) {
                                            z7 = true;
                                        }
                                        in.swiggy.android.tejas.feature.order.history.model.f fVar = i0Var3.W;
                                        if (l0Var != null) {
                                            i8 = in.swiggy.android.accounts.viewmodel.k0.f29732a[l0Var.v.ordinal()];
                                            if (i8 != 1) {
                                                string = l0Var.Y3().getString(in.swiggy.android.accounts.h.refund_process_status);
                                            } else if (i8 != 2) {
                                                string = l0Var.Y3().getString(in.swiggy.android.accounts.h.refund_completed_status);
                                            } else {
                                                if (i8 == 3) {
                                                    p.j();
                                                    return;
                                                }
                                                string = str;
                                            }
                                            if (string == null) {
                                                str2 = str;
                                            } else {
                                                str2 = string;
                                            }
                                        } else {
                                            str2 = str;
                                        }
                                        boolean zQ4 = i0Var3.q4();
                                        if (l0Var != null || (refundsState = l0Var.v) == null) {
                                            refundsState = RefundsState.DEFAULT;
                                        }
                                        if (refundsState == RefundsState.PROCESSING) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (l0Var != null) {
                                            function0 = l0Var.A;
                                        } else {
                                            function0 = null;
                                        }
                                        zI = i0Var2.i(hVar7);
                                        objU = i0Var2.U();
                                        if (zI || objU == w0Var2) {
                                            objU = new b(i0Var3, 0);
                                            i0Var2.t0(objU);
                                        }
                                        Function1 function12 = (Function1) objU;
                                        if (i7 != 0) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        List list13 = i0Var3.c0;
                                        zI2 = i0Var2.i(hVar7);
                                        objU2 = i0Var2.U();
                                        if (zI2 || objU2 == w0Var2) {
                                            objU2 = new b(i0Var3, 1);
                                            i0Var2.t0(objU2);
                                        }
                                        Function1 function13 = (Function1) objU2;
                                        in.swiggy.android.tejas.feature.order.history.model.b.C0118b c0118b = i0Var3.U1;
                                        str3 = i0Var3.C0;
                                        if (Intrinsics.e(str3, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_INSTAMART.INSTANCE))) {
                                            businessLine = BusinessLine.Instamart;
                                        } else if (Intrinsics.e(str3, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_DINEOUT.INSTANCE))) {
                                            businessLine = BusinessLine.Dineout;
                                        } else {
                                            businessLine = BusinessLine.Food;
                                        }
                                        arrayList23.add(new in.swiggy.android.accounts.components.data.pastOrder.a(str27, str28, str29, str30, d5, spanned3, strO4, z28, z29, z30, pVar, i21, d6, z31, str31, z32, bool, d7, strU4, function7, function8, function9, function10, cVar3, function11, str32, strK7, i22, str33, z33, num2, i23, iD, i6, z7, fVar, str2, zQ4, z8, function0, function12, z9, list13, function13, c0118b, businessLine, ((in.swiggy.android.dependencyconfig.d) v1()).a(), i0Var3.m4(), F1()));
                                        i0Var2.s(false);
                                        i5 = -427707933;
                                    } else {
                                        i6 = iD2;
                                        i7 = i19;
                                    }
                                    z7 = false;
                                    in.swiggy.android.tejas.feature.order.history.model.f fVar2 = i0Var3.W;
                                    if (l0Var != null) {
                                        i8 = in.swiggy.android.accounts.viewmodel.k0.f29732a[l0Var.v.ordinal()];
                                        if (i8 != 1) {
                                            string = l0Var.Y3().getString(in.swiggy.android.accounts.h.refund_process_status);
                                        } else if (i8 != 2) {
                                            string = l0Var.Y3().getString(in.swiggy.android.accounts.h.refund_completed_status);
                                        } else {
                                            if (i8 == 3) {
                                                p.j();
                                                return;
                                            }
                                            string = str;
                                        }
                                        if (string == null) {
                                            str2 = str;
                                        } else {
                                            str2 = string;
                                        }
                                    } else {
                                        str2 = str;
                                    }
                                    boolean zQ5 = i0Var3.q4();
                                    if (l0Var != null) {
                                        refundsState = RefundsState.DEFAULT;
                                    } else {
                                        refundsState = RefundsState.DEFAULT;
                                    }
                                    if (refundsState == RefundsState.PROCESSING) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (l0Var != null) {
                                        function0 = l0Var.A;
                                    } else {
                                        function0 = null;
                                    }
                                    zI = i0Var2.i(hVar7);
                                    objU = i0Var2.U();
                                    if (zI) {
                                        objU = new b(i0Var3, 0);
                                        i0Var2.t0(objU);
                                    } else {
                                        objU = new b(i0Var3, 0);
                                        i0Var2.t0(objU);
                                    }
                                    Function1 function14 = (Function1) objU;
                                    if (i7 != 0) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    List list14 = i0Var3.c0;
                                    zI2 = i0Var2.i(hVar7);
                                    objU2 = i0Var2.U();
                                    if (zI2) {
                                        objU2 = new b(i0Var3, 1);
                                        i0Var2.t0(objU2);
                                    } else {
                                        objU2 = new b(i0Var3, 1);
                                        i0Var2.t0(objU2);
                                    }
                                    Function1 function15 = (Function1) objU2;
                                    in.swiggy.android.tejas.feature.order.history.model.b.C0118b c0118b2 = i0Var3.U1;
                                    str3 = i0Var3.C0;
                                    if (Intrinsics.e(str3, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_INSTAMART.INSTANCE))) {
                                        businessLine = BusinessLine.Instamart;
                                    } else if (Intrinsics.e(str3, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_DINEOUT.INSTANCE))) {
                                        businessLine = BusinessLine.Dineout;
                                    } else {
                                        businessLine = BusinessLine.Food;
                                    }
                                    arrayList23.add(new in.swiggy.android.accounts.components.data.pastOrder.a(str27, str28, str29, str30, d5, spanned3, strO4, z28, z29, z30, pVar, i21, d6, z31, str31, z32, bool, d7, strU4, function7, function8, function9, function10, cVar3, function11, str32, strK7, i22, str33, z33, num2, i23, iD, i6, z7, fVar2, str2, zQ5, z8, function0, function14, z9, list14, function15, c0118b2, businessLine, ((in.swiggy.android.dependencyconfig.d) v1()).a(), i0Var3.m4(), F1()));
                                    i0Var2.s(false);
                                    i5 = -427707933;
                                } else {
                                    i5 = i18;
                                    i0Var2.j0(i5);
                                    i0Var2.s(false);
                                }
                                i18 = i5;
                                i19 = i20;
                            }
                            z5 = false;
                        }
                        i0Var2.s(z5);
                    } else {
                        i3 = 1;
                    }
                    i4 = 0;
                    this.y1 = false;
                    if (i4 != 0) {
                        if (list10.size() == i3) {
                            string2 = getResources().getString(in.swiggy.android.accounts.h.account_controller__past_order_singular);
                        } else {
                            string2 = getResources().getString(in.swiggy.android.accounts.h.account_controller__past_order_plural);
                        }
                        string2.getClass();
                        arrayList23.add(new in.swiggy.android.accounts.components.data.pastOrder.b(string2));
                    }
                    int i110 = -427707933;
                    if (list9 == null) {
                        z5 = false;
                        i0Var2.j0(-427707933);
                    } else {
                        z5 = false;
                        i0Var2.j0(-427707933);
                    }
                    i0Var2.s(z5);
                }
                i4 = i3;
                this.y1 = false;
                if (i4 != 0) {
                    if (list10.size() == i3) {
                        string2 = getResources().getString(in.swiggy.android.accounts.h.account_controller__past_order_singular);
                    } else {
                        string2 = getResources().getString(in.swiggy.android.accounts.h.account_controller__past_order_plural);
                    }
                    string2.getClass();
                    arrayList23.add(new in.swiggy.android.accounts.components.data.pastOrder.b(string2));
                }
                int i111 = -427707933;
                if (list9 == null) {
                    z5 = false;
                    i0Var2.j0(-427707933);
                } else {
                    z5 = false;
                    i0Var2.j0(-427707933);
                }
                i0Var2.s(z5);
            }
            i0Var2.s(z5);
            ArrayList arrayListE1 = E1(h1Var);
            ArrayList arrayList25 = arrayList2;
            arrayList25.addAll(arrayList);
            arrayList25.addAll(arrayList14);
            arrayList25.addAll(arrayList23);
            arrayList25.addAll(arrayListE1);
            boolean zI4 = i0Var2.i(this);
            Object objU5 = i0Var2.U();
            if (zI4 || objU5 == w0Var2) {
                w0Var = w0Var2;
                AccountFragment$ComposeAccountScreen$1$1 accountFragment$ComposeAccountScreen$1$1 = new AccountFragment$ComposeAccountScreen$1$1(1, this, AccountFragment.class, "nameHeaderVisible", "nameHeaderVisible(Z)V", 0);
                i0Var2.t0(accountFragment$ComposeAccountScreen$1$1);
                objU5 = accountFragment$ComposeAccountScreen$1$1;
            } else {
                w0Var = w0Var2;
            }
            Function1 function16 = (Function1) ((kotlin.reflect.f) objU5);
            IFeatureFlags iFeatureFlags = this.x1;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_bpa_fab_help_pill"), false);
            IFeatureFlags iFeatureFlags2 = this.x1;
            if (iFeatureFlags2 == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            boolean zO2 = com.facebook.appevents.j.O(iFeatureFlags2.getValue("accounts_fab_cta_xp"), false);
            boolean zI5 = i0Var2.i(this);
            Object objU6 = i0Var2.U();
            if (zI5 || objU6 == w0Var) {
                objU6 = new c(this, 1);
                i0Var2.t0(objU6);
            }
            Function0 function17 = (Function0) objU6;
            boolean zI6 = i0Var2.i(this);
            Object objU7 = i0Var2.U();
            if (zI6 || objU7 == w0Var) {
                objU7 = new c(this, 2);
                i0Var2.t0(objU7);
            }
            F1();
            i0Var = i0Var2;
            in.swiggy.android.accounts.components.ui.screen.u.a(arrayList25, function16, zO, zO2, function17, (Function0) objU7, ((m) u1()).T1, (ThemeType) lazy.getF87262a(), i0Var, 0);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(this, i2, 6);
        }
    }

    public final ArrayList E1(y2 y2Var) {
        o oVar;
        List<in.swiggy.android.base.h> list;
        List list2;
        List list3;
        List list4;
        ArrayList arrayList = new ArrayList();
        if (y2Var != null && (oVar = (o) y2Var.getValue()) != null && (list = oVar.z) != null) {
            for (in.swiggy.android.base.h hVar : list) {
                if (hVar instanceof in.swiggy.android.accounts.viewmodel.p) {
                    o oVar2 = (o) y2Var.getValue();
                    int size = 0;
                    int size2 = (oVar2 == null || (list4 = oVar2.y) == null) ? 0 : list4.size();
                    o oVar3 = (o) y2Var.getValue();
                    int size3 = (oVar3 == null || (list3 = oVar3.w) == null) ? 0 : list3.size();
                    o oVar4 = (o) y2Var.getValue();
                    if (oVar4 != null && (list2 = oVar4.x) != null) {
                        size = list2.size();
                    }
                    arrayList.add(new in.swiggy.android.accounts.components.data.footer.a(size2, size3, size, (ThemeType) this.C1.getF87262a()));
                } else if (hVar instanceof in.swiggy.android.accounts.viewmodel.w) {
                    arrayList.add(new in.swiggy.android.accounts.components.data.footer.d(((in.swiggy.android.accounts.viewmodel.w) hVar).v));
                } else if (hVar instanceof in.swiggy.android.accounts.viewmodel.r) {
                    in.swiggy.android.accounts.viewmodel.r rVar = (in.swiggy.android.accounts.viewmodel.r) hVar;
                    arrayList.add(new in.swiggy.android.accounts.components.data.footer.b(rVar.v, rVar.w));
                } else if (hVar instanceof m0) {
                    m0 m0Var = (m0) hVar;
                    arrayList.add(new in.swiggy.android.accounts.components.data.footer.g(m0Var.y, m0Var.v, String.valueOf(m0Var.w), m0Var.x, m0Var.z));
                } else if (hVar instanceof in.swiggy.android.accounts.viewmodel.b0) {
                    in.swiggy.android.accounts.viewmodel.b0 b0Var = (in.swiggy.android.accounts.viewmodel.b0) hVar;
                    arrayList.add(new in.swiggy.android.accounts.components.data.footer.f(b0Var.v, b0Var.w, b0Var.x, b0Var.y, b0Var.z));
                }
            }
        }
        return arrayList;
    }

    public final in.swiggy.android.differentialapps.b F1() {
        in.swiggy.android.differentialapps.b bVar = this.g1;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("differentialAppExperienceProvider");
        throw null;
    }

    public final in.swiggy.android.accounts.components.data.header.c H1() {
        in.swiggy.android.accounts.help.b bVar = (in.swiggy.android.accounts.help.b) ((m) u1()).Y1.b;
        if (bVar == null) {
            return null;
        }
        return new in.swiggy.android.accounts.components.data.header.c(bVar.f29616a, bVar.f29624j, bVar.b, bVar.f29617c, F1(), bVar.f29618d, bVar.f29619e);
    }

    public final u I1(String str) {
        CardThemeColor cardThemeColor;
        if (((in.swiggy.android.repositories.saveablecontexts.f) A1()).P().booleanValue()) {
            cardThemeColor = CardThemeColor.COLOR_POSITIVE;
        } else if (((in.swiggy.android.repositories.saveablecontexts.f) A1()).R().booleanValue()) {
            cardThemeColor = CardThemeColor.COLOR_HIGHLIGHT;
        } else {
            cardThemeColor = ((in.swiggy.android.repositories.saveablecontexts.f) A1()).U().booleanValue() ? CardThemeColor.COLOR_SWIGGY_ONE : CardThemeColor.COLOR_POSITIVE;
        }
        return new u(cardThemeColor, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, str);
    }

    public final u J1(String str) {
        TextColor textColor;
        CardThemeColor cardThemeColor;
        if (((in.swiggy.android.repositories.saveablecontexts.f) A1()).P().booleanValue()) {
            List listH = ((in.swiggy.android.repositories.saveablecontexts.f) A1()).H();
            textColor = (listH == null || !listH.contains("ABOUT_TO_EXPIRE")) ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.COLOR_PRIMARY_ONE_BLCK;
        } else if (((in.swiggy.android.repositories.saveablecontexts.f) A1()).R().booleanValue()) {
            textColor = TextColor.COLOR_HIGHLIGHT_SUB;
        } else {
            textColor = ((in.swiggy.android.repositories.saveablecontexts.f) A1()).U().booleanValue() ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
        }
        if (((in.swiggy.android.repositories.saveablecontexts.f) A1()).P().booleanValue()) {
            List listH2 = ((in.swiggy.android.repositories.saveablecontexts.f) A1()).H();
            cardThemeColor = (listH2 == null || !listH2.contains("ABOUT_TO_EXPIRE")) ? CardThemeColor.COLOR_POSITIVE : CardThemeColor.COLOR_PRIMARY_ONE_BLCK_SUB;
        } else if (((in.swiggy.android.repositories.saveablecontexts.f) A1()).R().booleanValue()) {
            cardThemeColor = CardThemeColor.COLOR_HIGHLIGHT;
        } else {
            cardThemeColor = ((in.swiggy.android.repositories.saveablecontexts.f) A1()).U().booleanValue() ? CardThemeColor.COLOR_PRIMARY_ONE_BLCK : CardThemeColor.COLOR_POSITIVE;
        }
        return new u(cardThemeColor, textColor, str);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "AccountFragment";
    }

    @Override // in.swiggy.android.base.fragments.arch.NetworkComponentBaseFragment, in.swiggy.android.commonsFeature.b
    public final in.swiggy.android.tejas.network.c j0() {
        return this.T1;
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        Object failure;
        Object objB;
        String stringExtra;
        Integer intOrNull;
        String stringExtra2;
        String stringExtra3;
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1 && i2 == 22) {
            if (intent == null || "true".equals(intent.getStringExtra("shouldRefresh"))) {
                ((m) u1()).n5(true);
            }
            if (intent != null && (stringExtra3 = intent.getStringExtra("rating")) != null) {
                in.swiggy.android.ratingkit.interfaces.a aVar = this.e1;
                if (aVar == null) {
                    Intrinsics.l("ratingLauncherUtility");
                    throw null;
                }
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                fragmentActivityRequireActivity.getClass();
                ((in.swiggy.android.feature.rating.b) aVar).a((AppCompatActivity) fragmentActivityRequireActivity, stringExtra3);
                in.swiggy.android.ratingkit.interfaces.a aVar2 = this.e1;
                if (aVar2 == null) {
                    Intrinsics.l("ratingLauncherUtility");
                    throw null;
                }
                ((in.swiggy.android.feature.rating.b) aVar2).e(stringExtra3);
            }
            if (intent != null && (stringExtra2 = intent.getStringExtra("ratingDE")) != null) {
                in.swiggy.android.ratingkit.interfaces.a aVar3 = this.e1;
                if (aVar3 == null) {
                    Intrinsics.l("ratingLauncherUtility");
                    throw null;
                }
                ((in.swiggy.android.feature.rating.b) aVar3).d(stringExtra2);
            }
            if (intent != null && (stringExtra = intent.getStringExtra("restaurantRating")) != null && (intOrNull = StringsKt.toIntOrNull(stringExtra)) != null) {
                ((m) u1()).e5(intOrNull.intValue());
            }
            if (intent != null) {
                in.swiggy.android.ratingkit.a aVar4 = this.c1;
                if (aVar4 == null) {
                    Intrinsics.l("ratingLessThanFourUtility");
                    throw null;
                }
                aVar4.a(intent);
            }
        }
        if (i2 == 1 && i3 != -1) {
            in.swiggy.android.commons.utils.w.e("AccountFragment", "Update flow failed! Result code: " + i3);
        }
        if (i2 == 11 && i3 == -1) {
            ((m) u1()).n5(true);
        }
        if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) v1()).a())) {
            in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) ((m) u1()).D;
            in.swiggy.android.mvvm.services.m mVar = fVar.f29601l;
            IFeatureFlags iFeatureFlags = fVar.F;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            if (com.facebook.appevents.j.O(iFeatureFlags.getValue("android_im_rating_config_kill_switch"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                return;
            }
            SharedPreferences sharedPreferences = fVar.B;
            if (sharedPreferences == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            String string = sharedPreferences.getString("im_pending_rating_action", null);
            if (string != null) {
                try {
                    kotlin.k kVar = Result.b;
                    failure = IMRatingManager$IMRatingAction.valueOf(string);
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                IMRatingManager$IMRatingAction iMRatingManager$IMRatingAction = (IMRatingManager$IMRatingAction) failure;
                if (iMRatingManager$IMRatingAction != null) {
                    SharedPreferences sharedPreferences2 = fVar.B;
                    if (sharedPreferences2 == null) {
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                    editorEdit.remove("im_pending_rating_action");
                    editorEdit.apply();
                    int i4 = in.swiggy.android.accounts.fragmentservices.impl.d.f29596a[iMRatingManager$IMRatingAction.ordinal()];
                    if (i4 == 1) {
                        AppCompatActivity appCompatActivityA0 = mVar.a0();
                        if (appCompatActivityA0 != null) {
                            fVar.H().b(appCompatActivityA0, false);
                            return;
                        }
                        return;
                    }
                    if (i4 != 2) {
                        if (i4 == 3) {
                            return;
                        }
                        p.j();
                        return;
                    }
                    AppCompatActivity appCompatActivityA1 = mVar.a0();
                    if (appCompatActivityA1 == null) {
                        return;
                    }
                    kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                    IFeatureFlags iFeatureFlags2 = fVar.F;
                    if (iFeatureFlags2 == null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    if (fVar.G == null) {
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                    }
                    String value = iFeatureFlags2.getValue("im_rating_config");
                    if (value == null) {
                        if (fVar.G == null) {
                            Intrinsics.l("differentialAppExperienceProvider");
                            throw null;
                        }
                        value = "{\"track_delay\":5,\"eligible_orders_interval\":5,\"title\":\"Like Instamart?\",\"subtitle\":\"Mind giving us some feedback!\"}";
                    }
                    if (StringsKt.T(value)) {
                        objB = null;
                    } else {
                        try {
                            kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                            rVar2.getClass();
                            objB = rVar2.b(value, in.swiggy.android.apputils.k.Companion.serializer());
                        } catch (Throwable th2) {
                            in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th2.getMessage())));
                            objB = null;
                        }
                    }
                    in.swiggy.android.apputils.k kVar3 = (in.swiggy.android.apputils.k) objB;
                    if (kVar3 == null) {
                        kVar3 = new in.swiggy.android.apputils.k();
                    }
                    dagger.a aVar5 = fVar.E;
                    if (aVar5 == null) {
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    }
                    Object obj = aVar5.get();
                    obj.getClass();
                    in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) obj;
                    bVar.a("im_custom_rating_popup_shown", p0.e(new Pair("im_custom_rating_popup_shown", Boolean.TRUE)));
                    String str = kVar3.f30340c;
                    String str2 = kVar3.f30341d;
                    String string2 = appCompatActivityA1.getString(in.swiggy.android.overlays.h.im_rating_popup_cta_yes);
                    string2.getClass();
                    String string3 = appCompatActivityA1.getString(in.swiggy.android.overlays.h.im_rating_popup_cta_no);
                    string3.getClass();
                    in.swiggy.android.accounts.components.ui.header.m mVar2 = new in.swiggy.android.accounts.components.ui.header.m(4, fVar, bVar, appCompatActivityA1);
                    com.moengage.pushbase.internal.action.b bVar2 = new com.moengage.pushbase.internal.action.b(fVar, bVar, false, 25);
                    str.getClass();
                    str2.getClass();
                    AppRatingDialog appRatingDialog = new AppRatingDialog();
                    appRatingDialog.N = mVar2;
                    appRatingDialog.O = bVar2;
                    Bundle bundleG = a1.g("arg_title", str, "arg_subtitle", str2);
                    bundleG.putString("arg_yes_text", string2);
                    bundleG.putString("arg_no_text", string3);
                    appRatingDialog.setArguments(bundleG);
                    in.swiggy.android.dodineoutwidgets.di.a.M(appRatingDialog, mVar.getSupportFragmentManager(), "im_account_app_rating_dialog", false);
                }
            }
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((m) u1()).m4(getArguments());
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        Context applicationContext;
        n2 n2Var = n2.f8101a;
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        if (activity != null && (applicationContext = activity.getApplicationContext()) != null) {
            init(applicationContext);
        }
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) v1()).a();
        appTypeA.getClass();
        if (BusinessLine.Instamart == null || com.bumptech.glide.d.c0(appTypeA)) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        } else {
            i2 = com.bumptech.glide.d.h0(appTypeA) ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), i2));
        layoutInflaterCloneInContext.getClass();
        View viewOnCreateView = super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
        ComposeView composeView = (ComposeView) viewOnCreateView.findViewById(in.swiggy.android.accounts.e.composeAccount);
        int i3 = 1;
        if (composeView != null) {
            composeView.setViewCompositionStrategy(n2Var);
            composeView.setContent(new androidx.compose.runtime.internal.f(new a(this, 0), true, 1692784696));
        }
        ComposeView composeView2 = (ComposeView) viewOnCreateView.findViewById(in.swiggy.android.accounts.e.composeAccountLoggedOut);
        if (composeView2 != null) {
            composeView2.setViewCompositionStrategy(n2Var);
            composeView2.setContent(new androidx.compose.runtime.internal.f(new a(this, i3), true, 1614794425));
        }
        return viewOnCreateView;
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        u1 u1Var = this.A1;
        if (u1Var != null) {
            u1Var.e(null);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((m) u1()).T1.f(8);
    }

    @Override // in.swiggy.android.base.fragments.arch.ComponentBaseFragment, in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        m mVar = (m) u1();
        in.swiggy.android.analytics_sdk.a aVar = mVar.M;
        if (mVar.F2 == null) {
            mVar.n5(true);
            mVar.s2 = true;
        } else {
            mVar.x4();
        }
        if (mVar.K2 != null || mVar.H2 != null || mVar.I2 != null) {
            com.google.android.material.internal.l lVarA = aVar.a();
            String strL4 = mVar.L4();
            String strM4 = mVar.M4();
            String strI4 = mVar.I4();
            strL4.getClass();
            strM4.getClass();
            strI4.getClass();
            ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new in.swiggy.android.analytics_sdk.event.senders.kmm.a(strL4, strM4, strI4, 0));
        }
        if (mVar.J4()) {
            com.google.android.material.internal.l lVarA2 = aVar.a();
            String strL5 = mVar.L4();
            String strM5 = mVar.M4();
            String strI5 = mVar.I4();
            strL5.getClass();
            strM5.getClass();
            strI5.getClass();
            ((in.swiggy.android.analytics_sdk.d) lVarA2.b).a(new in.swiggy.android.analytics_sdk.event.senders.kmm.a(strL5, strM5, strI5, 0));
        }
        in.swiggy.android.commoninterfaces.e eVar = ((in.swiggy.android.accounts.fragmentservices.impl.f) ((m) u1()).D).u;
        if (eVar == null) {
            Intrinsics.l("remoteConfig");
            throw null;
        }
        if (Boolean.valueOf(((in.swiggy.android.config.c) eVar).a("android_in_app_update", false)).equals(Boolean.TRUE)) {
            u1 u1Var = this.A1;
            if (u1Var != null) {
                u1Var.e(null);
            }
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            this.A1 = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new AnonymousClass1(null), 3);
        }
    }
}
