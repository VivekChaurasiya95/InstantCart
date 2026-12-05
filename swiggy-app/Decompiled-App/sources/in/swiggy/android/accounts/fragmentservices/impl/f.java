package in.swiggy.android.accounts.fragmentservices.impl;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.appevents.j;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.accounts.h;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.n;
import in.swiggy.android.track.activities.TrackOrderActivity;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends in.swiggy.android.logincommon.service.a implements in.swiggy.android.accounts.fragmentservices.interfaces.a {
    public static final /* synthetic */ int M = 0;
    public in.swiggy.android.feature.navigator.a A;
    public SharedPreferences B;
    public in.swiggy.android.apputils.swiggymoneywallet.d C;
    public dagger.a D;
    public dagger.a E;
    public IFeatureFlags F;
    public in.swiggy.android.differentialapps.b G;
    public dagger.a H;
    public u1 I;
    public in.swiggy.dls.componentkit.snackbar.helpers.e J;
    public u1 K;
    public boolean L;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m f29601l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Application f29602m;
    public in.swiggy.android.repositories.interfaces.a n;
    public k o;
    public in.swiggy.android.worker.a p;
    public in.swiggy.android.feature.payment.services.interfaces.a q;
    public in.swiggy.android.commons.utils.a r;
    public in.swiggy.android.ratingkit.interfaces.a s;
    public l t;
    public in.swiggy.android.commoninterfaces.e u;
    public in.swiggy.android.apputils.e v;
    public in.swiggy.android.listingkit.interfaces.k w;
    public final in.swiggy.android.apputils.appUpdate.e x;
    public in.swiggy.android.commoninterfaces.d y;
    public in.swiggy.android.feature.logout.b z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(m mVar, in.swiggy.android.apputils.appUpdate.e eVar) {
        super(mVar);
        mVar.getClass();
        this.f29601l = mVar;
        Context applicationContext = mVar.getActivity().getApplicationContext();
        applicationContext.getClass();
        this.f29602m = (Application) applicationContext;
        this.x = eVar;
    }

    public static LynxData O(String str) {
        return new LynxData(str, true, -9, new HashMap(), new HashSet(), null, false, null, 192, null);
    }

    public final void M(boolean z) {
        m mVar = this.f29601l;
        Context context = mVar.getContext();
        if (context != null) {
            if (z) {
                mVar.g1(context.getColor(in.swiggy.android.commonsui.ui.f.white));
                mVar.g0(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
                mVar.f(102);
                return;
            }
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                com.facebook.appevents.c.b0(activity.getWindow(), false);
            }
            if (((in.swiggy.android.repositories.saveablecontexts.f) R()).O()) {
                mVar.g1(context.getColor(in.swiggy.android.commonsui.ui.f.unboxing_data_color));
                mVar.g0(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
            } else if (!(((in.swiggy.android.repositories.saveablecontexts.f) R()).Z() && ((in.swiggy.android.repositories.saveablecontexts.f) R()).X().booleanValue()) && ((in.swiggy.android.repositories.saveablecontexts.f) R()).Q().booleanValue()) {
                mVar.g0(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
            } else {
                mVar.g0(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
            }
            mVar.f(102);
        }
    }

    public final void N(d0 d0Var) {
        d0Var.getClass();
        dagger.a aVar = this.D;
        if (aVar == null) {
            Intrinsics.l("analyticsSDK");
            throw null;
        }
        com.google.android.material.internal.l lVarA = ((in.swiggy.android.analytics_sdk.a) aVar.get()).a();
        if (this.y == null) {
            Intrinsics.l("buildConfigDataProvider");
            throw null;
        }
        String strValueOf = String.valueOf(1895);
        strValueOf.getClass();
        ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new com.moengage.richnotification.internal.builder.a(strValueOf, 7));
        this.L = true;
        u1 u1Var = this.K;
        if (u1Var != null) {
            u1Var.e(null);
        }
        in.swiggy.android.apputils.appUpdate.e eVar = this.x;
        eVar.b();
        this.K = i.o(new q(eVar.f30286d, new AccountFragmentService$checkForUpdate$1(this, null), 3), d0Var);
    }

    public final in.swiggy.android.feature.navigator.a P() {
        in.swiggy.android.feature.navigator.a aVar = this.A;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("lynxNavigator");
        throw null;
    }

    public final in.swiggy.android.repositories.interfaces.a R() {
        in.swiggy.android.repositories.interfaces.a aVar = this.n;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mUser");
        throw null;
    }

    public final k S() {
        k kVar = this.o;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final l T() {
        l lVar = this.t;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.l("webConstants");
        throw null;
    }

    public final void U(d0 d0Var, Function0 function0) {
        d0Var.getClass();
        String string = S().getString(h.logout_confirmation_positive);
        String string2 = S().getString(h.logout_confirmation_message);
        String string3 = S().getString(h.logout_confirmation_positive);
        String string4 = S().getString(h.logout_confirmation_negative);
        in.swiggy.android.commons.utils.a aVar = this.r;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(string, string2, string3, string4, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(((in.swiggy.android.dependencyconfig.d) aVar).a()), 832);
        customDialogV4N.Q = new e(this, d0Var, function0, customDialogV4N, 0);
        in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4N, this.f29601l.getSupportFragmentManager(), "f", false);
    }

    public final void V(String str, boolean z) {
        if (str != null) {
            H();
            Context context = this.f29601l.getContext();
            context.getClass();
            int i2 = DashActivity.n;
            Intent intent = new Intent(context, (Class<?>) DashActivity.class);
            intent.putExtra("LAUNCH_TYPE", 4);
            intent.putExtra("ORDER_ID", str);
            intent.putExtra("FROM_IM_ACCOUNT", z);
            context.startActivity(intent);
        }
    }

    public final void W(int i2, String str) {
        str.getClass();
        m mVar = this.f29601l;
        if (i2 == 4) {
            P();
            in.swiggy.android.feature.navigator.a.a(mVar, new b(this, str, 10));
            return;
        }
        if (in.swiggy.android.utils.toolargetool.d.r(G()) && i2 == 6) {
            P();
            in.swiggy.android.feature.navigator.a.a(mVar, new b(this, str, 11));
        } else {
            if (in.swiggy.android.utils.toolargetool.d.q(G()) && i2 == 7) {
                P();
                in.swiggy.android.feature.navigator.a.a(mVar, new b(this, str, 12));
                return;
            }
            H();
            Context context = mVar.getContext();
            context.getClass();
            int i3 = DashActivity.n;
            in.swiggy.android.widget.instamart.item.kit.marker.c.v(context, 3, str);
        }
    }

    public final void X(int i2, String str) {
        str.getClass();
        int i3 = 7;
        m mVar = this.f29601l;
        if (i2 == 4) {
            P();
            in.swiggy.android.feature.navigator.a.a(mVar, new b(this, str, i3));
            return;
        }
        if (in.swiggy.android.utils.toolargetool.d.r(G()) && i2 == 6) {
            P();
            in.swiggy.android.feature.navigator.a.a(mVar, new b(this, str, 8));
        } else {
            if (in.swiggy.android.utils.toolargetool.d.q(G()) && i2 == 7) {
                P();
                in.swiggy.android.feature.navigator.a.a(mVar, new b(this, str, 9));
                return;
            }
            H();
            Context context = mVar.getContext();
            context.getClass();
            int i4 = DashActivity.n;
            in.swiggy.android.widget.instamart.item.kit.marker.c.v(context, 10, str);
        }
    }

    public final void Y(String str) {
        if (str != null) {
            in.swiggy.android.apputils.e eVar = this.v;
            if (eVar == null) {
                Intrinsics.l("deepLinkUrlUtils");
                throw null;
            }
            AppCompatActivity appCompatActivityA0 = this.f29601l.a0();
            appCompatActivityA0.getClass();
            eVar.a(appCompatActivityA0, str);
        }
    }

    public final void Z(String str) {
        str.getClass();
        String strT = x.t(((in.swiggy.android.feature.web.a) T()).r, "{gifting_order_id}", str, false);
        P();
        m mVar = this.f29601l;
        mVar.getClass();
        LynxData lynxDataO = O(strT);
        int requestCode = lynxDataO.getRequestCode();
        Context context = mVar.getContext();
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) LynxActivity.class);
        intent.putExtras(new n(lynxDataO, false, null, null, null, null, null, 126).b());
        if (requestCode == -9) {
            mVar.q0(intent);
        } else {
            mVar.C(intent, requestCode);
        }
    }

    public final void a0(String str) {
        str.getClass();
        P();
        in.swiggy.android.feature.navigator.a.a(this.f29601l, new com.moengage.richnotification.internal.builder.a(str, 5));
    }

    public final void c0(final d0 d0Var, Function0 function0, final String str, final String str2) {
        d0Var.getClass();
        ComponentCallbacks2 componentCallbacks2 = this.f29602m;
        if ((componentCallbacks2 instanceof in.swiggy.android.nux_kit.interfaces.a ? (in.swiggy.android.nux_kit.interfaces.a) componentCallbacks2 : null) != null) {
            R();
        }
        u1 u1Var = this.I;
        if (u1Var != null) {
            p.c(u1Var);
        }
        in.swiggy.android.feature.logout.b bVar = this.z;
        if (bVar == null) {
            Intrinsics.l("logoutUseCase");
            throw null;
        }
        Context applicationContext = this.f29601l.getContext().getApplicationContext();
        applicationContext.getClass();
        f0 f0VarA = bVar.a(applicationContext);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        u1 u1VarO = i.o(new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.n(i.n(f0VarA, kotlinx.coroutines.scheduling.d.f88225a), new AccountFragmentService$performLogout$1(function0, null), 0), new AccountFragmentService$performLogout$2(3, null), 1), d0Var);
        this.I = u1VarO;
        u1VarO.E(new Function1() { // from class: in.swiggy.android.accounts.fragmentservices.impl.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                if (((Throwable) obj) == null) {
                    f fVar = this.f29593a;
                    if (((in.swiggy.android.feature.ozone.c) fVar.I()).f49683a.e()) {
                        String str3 = str;
                        String string = StringsKt.u0(str3).toString();
                        if (string != null && string.length() != 0 && !Intrinsics.e(((in.swiggy.android.repositories.saveablecontexts.f) fVar.R()).K(), str3)) {
                            ((in.swiggy.android.repositories.saveablecontexts.f) fVar.R()).n0(str3);
                        }
                        String str4 = str2;
                        if (j.C(Boolean.valueOf(StringsKt.T(str4)))) {
                            ((in.swiggy.android.repositories.saveablecontexts.f) fVar.R()).j0(str4);
                        }
                        ((in.swiggy.android.feature.ozone.c) fVar.I()).f49683a.a();
                        d0 d0Var2 = d0Var;
                        d0Var2.getClass();
                        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                        kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
                        fVar.I();
                        kotlinx.coroutines.n.w(d0Var2, dVar.plus(new androidx.compose.ui.text.font.n(a0.f87708a, 4)), null, new AccountFragmentService$fetchAndRefreshTokensOnLogout$1(fVar, null), 2);
                    }
                }
                return Unit.f87273a;
            }
        });
    }

    public final void e0(int i2, String str) {
        if (str != null) {
            int i3 = 4;
            m mVar = this.f29601l;
            if (i2 == 6) {
                P();
                in.swiggy.android.feature.navigator.a.a(mVar, new b(this, str, i3));
                return;
            }
            if (i2 == 7) {
                P();
                in.swiggy.android.feature.navigator.a.a(mVar, new b(this, str, 5));
                return;
            }
            int i4 = 3;
            if (i2 == 4) {
                IFeatureFlags iFeatureFlags = this.F;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                if (!j.O(iFeatureFlags.getValue("enable_track_convergence"), false)) {
                    HashMap map = new HashMap();
                    map.put("showInAppRating", "true");
                    P();
                    in.swiggy.android.feature.navigator.a.a(mVar, new in.swiggy.android.accounts.components.ui.header.m(i4, this, str, map));
                    return;
                }
                H();
                mVar.getClass();
                int i5 = TrackOrderActivity.N;
                Activity activity = mVar.getActivity();
                activity.getClass();
                in.swiggy.android.mxn.feature.floatingwidget.view.a.f(activity, str, null);
                return;
            }
            if (i2 != 3) {
                H();
                Context context = mVar.getContext();
                context.getClass();
                int i6 = DashActivity.n;
                in.swiggy.android.widget.instamart.item.kit.marker.c.v(context, 2, str);
                return;
            }
            LynxData lynxData = new LynxData(androidx.camera.camera2.internal.l.o(((in.swiggy.android.feature.web.a) T()).z, str), false, 0, null, null, null, false, null, 254, null);
            P();
            mVar.getClass();
            int requestCode = lynxData.getRequestCode();
            Context context2 = mVar.getContext();
            context2.getClass();
            Intent intent = new Intent(context2, (Class<?>) LynxActivity.class);
            intent.putExtras(new n(lynxData, false, null, null, null, null, null, 126).b());
            if (requestCode == -9) {
                mVar.q0(intent);
            } else {
                mVar.C(intent, requestCode);
            }
        }
    }
}
