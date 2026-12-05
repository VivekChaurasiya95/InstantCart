package in.swiggy.android.compose.screen.host;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.repositories.cart.services.MroCartContext;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.CartOrderabilityNudgeBanner;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n8 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35305a;
    public final /* synthetic */ q8 b;

    public /* synthetic */ n8(q8 q8Var, int i2) {
        this.f35305a = i2;
        this.b = q8Var;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:105:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:110:0x01db  */
    /* JADX WARN: Code duplicated, block: B:112:0x01de  */
    /* JADX WARN: Code duplicated, block: B:76:0x0165  */
    /* JADX WARN: Code duplicated, block: B:77:0x016a  */
    /* JADX WARN: Code duplicated, block: B:85:0x017d  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        o8 o8Var;
        String croutonMessage;
        r9 o9Var;
        String strF;
        String str;
        in.swiggy.android.tejas.oldapi.models.cart.m0 m0VarO;
        CartOrderabilityNudgeBanner cartOrderabilityNudgeBanner;
        MroCartContext context;
        String scope;
        int i2 = this.f35305a;
        q8 q8Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar = (in.swiggy.android.repositories.cart.interfaces.cart.a) obj;
                aVar.getClass();
                z7 z7Var = q8Var.f35457g;
                kotlinx.coroutines.flow.q0 q0Var = q8Var.f35458h;
                in.swiggy.android.commons.utils.a aVar2 = q8Var.f35453c;
                if (aVar.isEmpty() || aVar.d() <= 0 || aVar.u() != q8Var.f35452a.Q) {
                    q8Var.s = null;
                    q8Var.t = null;
                    q0Var.getClass();
                    q0Var.l(null, i9.f35055a);
                } else {
                    in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar2;
                    boolean zH0 = com.bumptech.glide.d.h0(dVar.a());
                    boolean z = false;
                    boolean zO = com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) q8Var.f35454d).b("menu_crouton_discounted_price_visiblity", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
                    double dI0 = aVar.i0();
                    double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                    if (dI0 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || (!zH0 && (aVar.X() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || !zO))) {
                        o8Var = new o8((String) null, 3);
                    } else if (aVar.X() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        o8Var = new o8(in.swiggy.android.dish.dishviewmodels.s.q(dI0), 2);
                    } else if (kotlin.text.x.q(aVar.n(), "FinalPrice", true)) {
                        o8Var = new o8(in.swiggy.android.dish.dishviewmodels.s.q(dI0), in.swiggy.android.dish.dishviewmodels.s.q(aVar.X() + dI0));
                    } else {
                        double dX = dI0 - aVar.X();
                        if (dX >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                            d2 = dX;
                        }
                        o8Var = new o8(in.swiggy.android.dish.dishviewmodels.s.q(d2), in.swiggy.android.dish.dishviewmodels.s.q(dI0));
                    }
                    Restaurant restaurant = q8Var.f35460j;
                    if (restaurant != null) {
                        String str2 = restaurant.mId;
                        in.swiggy.android.tejas.oldapi.models.cart.m0 m0VarO2 = aVar.o();
                        if (!kotlin.text.x.q(str2, m0VarO2 != null ? m0VarO2.c() : null, true)) {
                            z = true;
                        }
                    }
                    if (restaurant == null || (cartOrderabilityNudgeBanner = restaurant.cartOrderabilityNudge) == null) {
                        croutonMessage = null;
                    } else {
                        if (!q8Var.d(aVar)) {
                            cartOrderabilityNudgeBanner = null;
                        }
                        if (cartOrderabilityNudgeBanner != null) {
                            croutonMessage = cartOrderabilityNudgeBanner.getCroutonMessage();
                            if (croutonMessage == null) {
                                croutonMessage = cartOrderabilityNudgeBanner.getMessage();
                            } else {
                                if (StringsKt.T(croutonMessage)) {
                                    croutonMessage = null;
                                }
                                if (croutonMessage == null) {
                                    croutonMessage = cartOrderabilityNudgeBanner.getMessage();
                                }
                            }
                        } else {
                            croutonMessage = null;
                        }
                    }
                    if (croutonMessage == null) {
                        o9Var = (r9) z7Var.f35979l.f87960a.getValue();
                    } else {
                        if (StringsKt.T(croutonMessage)) {
                            croutonMessage = null;
                        }
                        if (croutonMessage != null) {
                            o9Var = new o9(croutonMessage);
                        } else {
                            o9Var = (r9) z7Var.f35979l.f87960a.getValue();
                        }
                    }
                    if (q8Var.r && (o9Var instanceof q9)) {
                        o9Var = null;
                    }
                    if (o9Var == null) {
                        o9Var = p9.f35365a;
                    }
                    r9 r9Var = o9Var;
                    boolean zBooleanValue = ((Boolean) z7Var.n.f87960a.getValue()).booleanValue();
                    ArrayList arrayListA = q8Var.a();
                    if (arrayListA.size() > 1) {
                        q8Var.s = null;
                        int iD = aVar.d();
                        String strF0 = aVar.f0();
                        if (strF0 == null) {
                            m0VarO = aVar.o();
                            if (m0VarO != null) {
                                strF0 = m0VarO.f();
                            } else {
                                strF0 = null;
                            }
                            if (strF0 == null) {
                                if (restaurant != null) {
                                    strF0 = restaurant.mName;
                                } else {
                                    strF0 = null;
                                }
                                if (strF0 == null) {
                                    strF0 = "";
                                }
                            }
                        } else {
                            if (StringsKt.T(strF0)) {
                                strF0 = null;
                            }
                            if (strF0 == null) {
                                m0VarO = aVar.o();
                                if (m0VarO != null) {
                                    strF0 = m0VarO.f();
                                } else {
                                    strF0 = null;
                                }
                                if (strF0 == null) {
                                    if (restaurant != null) {
                                        strF0 = restaurant.mName;
                                    } else {
                                        strF0 = null;
                                    }
                                    if (strF0 == null) {
                                        strF0 = "";
                                    }
                                }
                            }
                        }
                        j9 j9Var = new j9(iD, strF0, arrayListA.size(), r9Var, com.bumptech.glide.d.h0(dVar.a()), zBooleanValue, q8Var.f35462l, CollectionsKt.b0(arrayListA, CLConstants.SALT_DELIMETER, null, null, new a8(4), 30));
                        q0Var.getClass();
                        q0Var.l(null, j9Var);
                    } else {
                        q8Var.t = null;
                        int iD2 = aVar.d();
                        in.swiggy.android.tejas.oldapi.models.cart.m0 m0VarO3 = aVar.o();
                        if (m0VarO3 == null || (strF = m0VarO3.f()) == null || !z || (str = o8Var.f35329a) == null || StringsKt.T(str)) {
                            strF = null;
                        }
                        f9 f9Var = new f9(iD2, o8Var.f35329a, o8Var.b, strF, r9Var, com.bumptech.glide.d.h0(dVar.a()), zBooleanValue, q8Var.f35462l);
                        q0Var.getClass();
                        q0Var.l(null, f9Var);
                    }
                }
                break;
            default:
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar3 = (in.swiggy.android.repositories.cart.interfaces.cart.a) obj;
                aVar3.getClass();
                if (!q8Var.d(aVar3)) {
                    ArrayList arrayListA2 = q8Var.a();
                    if (q8Var.f35458h.getValue() instanceof j9) {
                        q8.g(q8Var, "click-view-cart", arrayListA2, 4);
                    }
                    String strG0 = aVar3.g0();
                    if (strG0 != null) {
                        String str3 = StringsKt.T(strG0) ? null : strG0;
                        if (str3 != null) {
                            List<String> listC = kotlin.collections.z.c(str3);
                            MroCartEntry mroCartEntry = (MroCartEntry) CollectionsKt.firstOrNull(arrayListA2);
                            if (mroCartEntry != null && (context = mroCartEntry.getContext()) != null && (scope = context.getScope()) != null) {
                                q8Var.b.retainSelectedRestaurantIds(scope, listC);
                            }
                        }
                    }
                    in.swiggy.android.analytics.interfaces.a aVar4 = q8Var.f35455e;
                    aVar4.d(aVar4.f(9999, "menu", "click-cart-button", aVar3.g0(), "bottom_bar"));
                    q8Var.q = true;
                    q8Var.f35456f.a();
                } else {
                    q8Var.f35462l++;
                    q8Var.f();
                }
                break;
        }
        return Unit.f87273a;
    }
}
