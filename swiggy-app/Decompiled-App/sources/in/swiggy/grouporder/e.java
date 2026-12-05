package in.swiggy.grouporder;

import androidx.lifecycle.ViewModelKt;
import com.google.android.exoplayer2.r;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.grouporder.data.config.u;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f84503a;
    public final /* synthetic */ k b;

    public /* synthetic */ e(k kVar, int i2) {
        this.f84503a = i2;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        in.swiggy.grouporder.data.config.f fVar;
        int i2 = this.f84503a;
        k kVar = this.b;
        switch (i2) {
            case 0:
                u1 u1Var = kVar.p;
                if (u1Var != null) {
                    p.c(u1Var);
                }
                kVar.p = n.w(ViewModelKt.getViewModelScope(kVar), null, null, new GroupOrderInteractionViewModel$initiateLeaveGroupRequest$1(kVar, null), 3);
                return Unit.f87273a;
            case 1:
                in.swiggy.grouporder.analytics.a aVar = kVar.f84520i;
                String str2 = kVar.f84518g.s;
                str = str2 != null ? str2 : "";
                aVar.getClass();
                in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f84381a;
                aVar2.d(aVar2.i("menu", "click-end-grp-cart-half-card-item", "end-grp-order", "-", in.swiggy.grouporder.analytics.a.b(aVar, str), aVar.c()));
                u1 u1Var2 = kVar.q;
                if (u1Var2 != null) {
                    p.c(u1Var2);
                }
                kVar.q = n.w(ViewModelKt.getViewModelScope(kVar), null, null, new GroupOrderInteractionViewModel$initiateDeleteGroupRequest$1(kVar, null), 3);
                return Unit.f87273a;
            case 2:
                in.swiggy.grouporder.analytics.a aVar3 = kVar.f84520i;
                String str3 = kVar.f84518g.t;
                str = str3 != null ? str3 : "";
                aVar3.getClass();
                in.swiggy.android.analytics.interfaces.a aVar4 = aVar3.f84381a;
                aVar4.d(aVar4.s("menu", "click-grp-order-half-card-item", "start-ordering-button", 2, in.swiggy.grouporder.analytics.a.b(aVar3, str), aVar3.c()));
                kVar.M3();
                return Unit.f87273a;
            case 3:
                in.swiggy.grouporder.analytics.a aVar5 = kVar.f84520i;
                m mVar = kVar.f84518g;
                String str4 = mVar.t;
                str = str4 != null ? str4 : "";
                aVar5.getClass();
                in.swiggy.android.analytics.interfaces.a aVar6 = aVar5.f84381a;
                aVar6.d(aVar6.s("menu", "click-grp-order-half-card-item", "share-link-button", 3, in.swiggy.grouporder.analytics.a.b(aVar5, str), aVar5.c()));
                kVar.W3(mVar.p);
                return Unit.f87273a;
            case 4:
                in.swiggy.grouporder.analytics.a aVar7 = kVar.f84520i;
                m mVar2 = kVar.f84518g;
                String str5 = mVar2.t;
                if (str5 == null) {
                    str5 = "";
                }
                aVar7.getClass();
                in.swiggy.android.analytics.interfaces.a aVar8 = aVar7.f84381a;
                aVar8.d(aVar8.s("menu", "click-grp-order-half-card-item", "qr-code", 1, in.swiggy.grouporder.analytics.a.b(aVar7, str5), aVar7.c()));
                String str6 = mVar2.s;
                str = str6 != null ? str6 : "";
                aVar7.getClass();
                in.swiggy.android.analytics.interfaces.a aVar9 = aVar7.f84381a;
                aVar9.p(aVar9.i("menu", "screen_view-grp-cart-qr", "qr-code", "-", in.swiggy.grouporder.analytics.a.b(aVar7, str), aVar7.c()));
                q0 q0Var = kVar.B;
                in.swiggy.grouporder.states.c cVar = new in.swiggy.grouporder.states.c(mVar2.o, new e(kVar, 11));
                q0Var.getClass();
                q0Var.l(null, cVar);
                return Unit.f87273a;
            case 5:
                in.swiggy.grouporder.analytics.a aVar10 = kVar.f84520i;
                String str7 = kVar.f84518g.t;
                str = str7 != null ? str7 : "";
                aVar10.getClass();
                in.swiggy.android.analytics.interfaces.a aVar11 = aVar10.f84381a;
                aVar11.d(aVar11.i("menu", "click-grp-order-half-card-item", "close-button-qr", "-", in.swiggy.grouporder.analytics.a.b(aVar10, str), aVar10.c()));
                kVar.L3();
                return Unit.f87273a;
            case 6:
                kVar.L3();
                return Unit.f87273a;
            case 7:
                kVar.L3();
                return Unit.f87273a;
            case 8:
                r rVar = kVar.y;
                if (rVar != null) {
                    return new in.swiggy.android.widget.commons.helpers.a(rVar);
                }
                Intrinsics.l("exoPlayer");
                throw null;
            case 9:
                ICartServiceProvider.clearAllFoodCarts$default(kVar.f84521j, null, 1, null);
                kVar.V3();
                return Unit.f87273a;
            case 10:
                kVar.L3();
                return Unit.f87273a;
            case 11:
                in.swiggy.grouporder.analytics.a aVar12 = kVar.f84520i;
                String str8 = kVar.f84518g.s;
                str = str8 != null ? str8 : "";
                aVar12.getClass();
                in.swiggy.android.analytics.interfaces.a aVar13 = aVar12.f84381a;
                aVar13.d(aVar13.i("menu", "click-grp-cart-qr", "qr-screen-back-button", "-", in.swiggy.grouporder.analytics.a.b(aVar12, str), aVar12.c()));
                kVar.b4();
                return Unit.f87273a;
            case 12:
                kVar.L3();
                return Unit.f87273a;
            case 13:
                kVar.L3();
                return Unit.f87273a;
            case 14:
                kVar.b4();
                in.swiggy.grouporder.analytics.a aVar14 = kVar.f84520i;
                String str9 = kVar.f84518g.s;
                str = str9 != null ? str9 : "";
                aVar14.getClass();
                in.swiggy.android.analytics.interfaces.a aVar15 = aVar14.f84381a;
                aVar15.d(aVar15.s("menu", "click-grp-order-half-card-item", "show-qr", 1, in.swiggy.grouporder.analytics.a.b(aVar14, str), aVar14.c()));
                return Unit.f87273a;
            case 15:
                kVar.W3(kVar.f84518g.p);
                return Unit.f87273a;
            case 16:
                u uVarE = kVar.f84518g.e();
                return Long.valueOf((uVarE == null || (fVar = uVarE.f84461a) == null) ? 2000 : fVar.f84421e);
            case 17:
                in.swiggy.grouporder.analytics.a aVar16 = kVar.f84520i;
                String str10 = kVar.f84518g.s;
                str = str10 != null ? str10 : "";
                aVar16.getClass();
                in.swiggy.android.analytics.interfaces.a aVar17 = aVar16.f84381a;
                aVar17.d(aVar17.i("menu", "click-grp-order-half-card-item", "close-button", "-", in.swiggy.grouporder.analytics.a.b(aVar16, str), aVar16.c()));
                kVar.L3();
                return Unit.f87273a;
            case 18:
                kVar.M3();
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                kVar.L3();
                return Unit.f87273a;
            case 20:
                in.swiggy.grouporder.analytics.a aVar18 = kVar.f84520i;
                String str11 = kVar.f84518g.s;
                str = str11 != null ? str11 : "";
                aVar18.getClass();
                in.swiggy.android.analytics.interfaces.a aVar19 = aVar18.f84381a;
                aVar19.d(aVar19.i("menu", "click-end-grp-cart-half-card-item", "go-back", "-", in.swiggy.grouporder.analytics.a.b(aVar18, str), aVar18.c()));
                kVar.L3();
                return Unit.f87273a;
            case 21:
                in.swiggy.grouporder.analytics.a aVar20 = kVar.f84520i;
                String str12 = kVar.f84518g.s;
                str = str12 != null ? str12 : "";
                aVar20.getClass();
                in.swiggy.android.analytics.interfaces.a aVar21 = aVar20.f84381a;
                aVar21.d(aVar21.i("menu", "click-end-grp-cart-half-card-item", "close-button", "-", in.swiggy.grouporder.analytics.a.b(aVar20, str), aVar20.c()));
                kVar.L3();
                return Unit.f87273a;
            case 22:
                in.swiggy.grouporder.analytics.a aVar22 = kVar.f84520i;
                String str13 = kVar.f84523l;
                if (str13 == null) {
                    str13 = "";
                }
                String str14 = kVar.f84524m;
                str = str14 != null ? str14 : "";
                aVar22.getClass();
                in.swiggy.android.analytics.interfaces.a aVar23 = aVar22.f84381a;
                aVar23.d(aVar23.s("menu", "click-grp-order-half-card-item", "join-grp-button", 1, in.swiggy.grouporder.analytics.a.b(aVar22, str13), in.swiggy.grouporder.analytics.a.d(str)));
                u1 u1Var3 = kVar.o;
                if (u1Var3 != null) {
                    p.c(u1Var3);
                }
                kVar.o = n.w(ViewModelKt.getViewModelScope(kVar), null, null, new GroupOrderInteractionViewModel$attemptJoinGroup$1(kVar, new in.swiggy.grouporder.data.models.c(kVar.f84523l, kVar.f84524m, ((in.swiggy.android.repositories.saveablecontexts.f) kVar.R3()).t()), null), 3);
                return Unit.f87273a;
            default:
                in.swiggy.grouporder.analytics.a aVar24 = kVar.f84520i;
                String str15 = kVar.f84523l;
                if (str15 == null) {
                    str15 = "";
                }
                String str16 = kVar.f84524m;
                str = str16 != null ? str16 : "";
                aVar24.getClass();
                in.swiggy.android.analytics.interfaces.a aVar25 = aVar24.f84381a;
                aVar25.d(aVar25.s("menu", "click-grp-order-half-card-item", "not-now-button", 2, in.swiggy.grouporder.analytics.a.b(aVar24, str15), in.swiggy.grouporder.analytics.a.d(str)));
                kVar.L3();
                return Unit.f87273a;
        }
    }
}
