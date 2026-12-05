package in.swiggy.android.menu.header;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.menucommons.datamodel.v0;
import in.swiggy.android.menucommons.datamodel.w0;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55833a;
    public final /* synthetic */ d0 b;

    public /* synthetic */ b0(d0 d0Var, int i2) {
        this.f55833a = i2;
        this.b = d0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.grouporder.data.config.o oVar;
        String str;
        int i2 = this.f55833a;
        String str2 = "";
        boolean z = false;
        int i3 = 1;
        d0 d0Var = this.b;
        switch (i2) {
            case 0:
                d0Var.f55854i.a(4);
                return Unit.f87273a;
            case 1:
                d0Var.f55854i.g();
                return Unit.f87273a;
            case 2:
                IMroCartService iMroCartService = d0Var.L;
                if (iMroCartService == null) {
                    Intrinsics.l("mroCartService");
                    throw null;
                }
                IMroCartService.clearAll$default(iMroCartService, null, 1, null);
                in.swiggy.android.menu.impl.a aVar = d0Var.f55854i;
                String str3 = d0Var.w.mId;
                str3.getClass();
                aVar.b(str3, new b0(d0Var, 5));
                return Unit.f87273a;
            case 3:
                d0Var.f55854i.g();
                return Unit.f87273a;
            case 4:
                if (!d0Var.p.b.b && d0Var.o.k() && ((in.swiggy.android.repositories.saveablecontexts.f) d0Var.f55856k).T()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                d0Var.f55854i.g();
                return Unit.f87273a;
            case 6:
                boolean z2 = d0Var.A0;
                boolean z3 = d0Var.r;
                boolean z4 = d0Var.K;
                boolean z5 = (z2 || z4 || !z3) ? false : true;
                boolean z6 = !z4 && z3;
                if (d0Var.o.k() && ((in.swiggy.android.repositories.saveablecontexts.f) d0Var.f55856k).T() && (z5 || z6)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 7:
                boolean z7 = d0Var.A0;
                boolean z8 = d0Var.r;
                boolean z9 = d0Var.K;
                boolean z10 = (z7 || z9 || !z8) ? false : true;
                boolean z11 = !z9 && z8;
                in.swiggy.android.menu.impl.a aVar2 = d0Var.f55854i;
                boolean zA4 = d0Var.a4();
                b0 b0Var = d0Var.W1;
                b0 b0Var2 = d0Var.V1;
                aVar2.getClass();
                b0Var.getClass();
                b0Var2.getClass();
                aVar2.f56022a.setValue(new in.swiggy.android.commons.utils.l(new v0(b0Var, b0Var2, zA4, z10, z11)));
                return Unit.f87273a;
            case 8:
                in.swiggy.android.repositories.interfaces.a aVar3 = d0Var.f55856k;
                in.swiggy.android.menu.impl.a aVar4 = d0Var.f55854i;
                Restaurant restaurant = d0Var.w;
                if (((in.swiggy.android.repositories.saveablecontexts.f) aVar3).T()) {
                    IMroCartService iMroCartService2 = d0Var.L;
                    if (iMroCartService2 != null) {
                        if (iMroCartService2 == null) {
                            Intrinsics.l("mroCartService");
                            throw null;
                        }
                        if (IMroCartService.isMultiCartEnabledForScope$default(iMroCartService2, null, 1, null)) {
                            IMroCartService iMroCartService3 = d0Var.L;
                            if (iMroCartService3 == null) {
                                Intrinsics.l("mroCartService");
                                throw null;
                            }
                            z = !IMroCartService.getActiveCartEntries$default(iMroCartService3, null, 1, null).isEmpty();
                        }
                    }
                    if (z) {
                        String str4 = restaurant.mId;
                        str4.getClass();
                        b0 b0Var3 = new b0(d0Var, i3);
                        b0 b0Var4 = new b0(d0Var, 2);
                        aVar4.getClass();
                        aVar4.f56022a.setValue(new in.swiggy.android.commons.utils.l(new w0(str4, b0Var3, b0Var4)));
                    } else {
                        String str5 = restaurant.mId;
                        str5.getClass();
                        aVar4.b(str5, new b0(d0Var, 3));
                    }
                    in.swiggy.grouporder.analytics.a aVar5 = d0Var.q;
                    String str6 = restaurant.mId;
                    str6.getClass();
                    aVar5.getClass();
                    in.swiggy.android.analytics.interfaces.a aVar6 = aVar5.f84381a;
                    aVar6.d(aVar6.q("menu", "click-grp-order", "grp-order-button", "-", in.swiggy.grouporder.analytics.a.b(aVar5, str6)));
                } else {
                    String strE = ((in.swiggy.android.dataencryption.userdetails.g) d0Var.u.get()).e();
                    in.swiggy.grouporder.data.config.u uVarE = d0Var.o.e();
                    if (uVarE != null && (oVar = uVarE.f84464e) != null && (str = oVar.f84444c) != null) {
                        str2 = str;
                    }
                    aVar4.l(strE, str2, false);
                }
                return Unit.f87273a;
            case 9:
                boolean z12 = d0Var.M;
                in.swiggy.android.analytics.interfaces.a aVar7 = d0Var.f55855j;
                Restaurant restaurant2 = d0Var.w;
                if (z12) {
                    String strY3 = d0Var.Y3();
                    String str7 = restaurant2.mName;
                    String strB = restaurant2.b();
                    String str8 = restaurant2.mCity;
                    if (str8 == null) {
                        str8 = "";
                    }
                    String strN = com.airbnb.lottie.compose.a.n(str7, " | ", strB, ", ", str8);
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    ref$ObjectRef.f87429a = "";
                    in.swiggy.android.menu.impl.a aVar8 = d0Var.f55854i;
                    String strD = d0Var.f55852g.d(in.swiggy.android.menu.h.menu_share_link_msg_s, strN, strY3);
                    String str9 = restaurant2.mId;
                    if (str9 == null) {
                        str9 = "";
                    }
                    y yVar = new y(ref$ObjectRef, 1);
                    aVar8.getClass();
                    strD.getClass();
                    aVar8.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.q0(strD, str9, yVar)));
                    String str10 = restaurant2.mId;
                    if (str10 == null) {
                        str10 = "";
                    }
                    aVar7.d(aVar7.g("menu", "click-share-button", str10, ""));
                    d0Var.M = false;
                    aVar7.a(d0Var.f55855j.q("menu", "impression-share-source", restaurant2.mId, "", (String) ref$ObjectRef.f87429a));
                    com.facebook.internal.x.L(new z(d0Var, i3), UIConstant.DOUBLE_CLICK_TIME_INTERVAL, TimeUnit.MILLISECONDS, io.reactivex.android.schedulers.b.a());
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.repositories.interfaces.a aVar9 = d0Var.f55856k;
                in.swiggy.android.listingkit.handlers.a aVar10 = d0Var.n;
                in.swiggy.android.analytics.interfaces.a aVar11 = d0Var.f55855j;
                ObservableBoolean observableBoolean = d0Var.S;
                ObservableInt observableInt = d0Var.N;
                ObservableFloat observableFloat = d0Var.R;
                if (((in.swiggy.android.repositories.saveablecontexts.f) aVar9).T()) {
                    if (d0Var.a4()) {
                        if (d0Var.p0) {
                            observableInt.f(in.swiggy.android.menu.d.ic_ntr_rtr_favourite);
                        } else {
                            observableInt.f(in.swiggy.android.menu.d.ic_heart_unselected);
                        }
                        observableFloat.f(1.0f);
                        observableBoolean.f(true);
                        observableFloat.b();
                    } else {
                        observableInt.f(in.swiggy.android.menu.d.ic_heart_selected);
                        observableFloat.f(1.5f);
                        observableBoolean.f(true);
                        observableFloat.b();
                    }
                    aVar11.d(aVar11.t("menu", "click-favourite", String.valueOf(d0Var.a4()), 9999));
                    d0Var.T = d0Var.a4() ? MenuHeaderViewModelV4$MenuHeaderActions.ADD_TO_FAVOURITE_ICON_CLICKED : MenuHeaderViewModelV4$MenuHeaderActions.REMOVE_FROM_FAVOURITE_ICON_CLICKED;
                    d0Var.U = d0Var.a4() ? MenuHeaderViewModelV5$MenuHeaderActions.ADD_TO_FAVOURITE_ICON_CLICKED : MenuHeaderViewModelV5$MenuHeaderActions.REMOVE_FROM_FAVOURITE_ICON_CLICKED;
                    if (aVar10 != null) {
                        aVar10.Q0(d0Var.f55849d);
                    }
                    in.swiggy.android.tejas.feature.menu.header.model.f fVar = d0Var.t;
                    if (fVar != null && aVar10 != null) {
                        aVar10.Q0(fVar);
                    }
                } else {
                    LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) ((in.swiggy.android.repositories.saveablecontexts.f) aVar9).O.i(d0Var.P).l(new i(6, new c0(d0Var, 1)), new i(7, new r1(17)));
                    d0Var.O = lambdaSubscriber;
                    in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, d0Var.f55857l);
                    d0Var.f55854i.m();
                    in.swiggy.android.widget.restaurant.commons.services.i iVar = d0Var.f55858m;
                    iVar.getClass();
                    iVar.f77252l = "0";
                    in.swiggy.android.commons.utils.p.b(d0Var.Q, new c0(d0Var, 0));
                }
                return Unit.f87273a;
        }
    }
}
