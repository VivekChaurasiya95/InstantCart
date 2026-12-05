package in.swiggy.android.menupage.usecase;

import android.content.SharedPreferences;
import com.facebook.appevents.f;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f56705a;
    public final ICartServiceProvider b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f56706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f56707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.material.snackbar.e f56708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.menupage.lpg.a f56709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f56710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f56711h;

    public d(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, ICartServiceProvider iCartServiceProvider, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commons.utils.a aVar) {
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        iCartServiceProvider.getClass();
        cVar.getClass();
        aVar.getClass();
        this.f56705a = iFeatureFlags;
        this.b = iCartServiceProvider;
        this.f56706c = cVar;
        this.f56707d = aVar;
        this.f56708e = new com.google.android.material.snackbar.e(sharedPreferences);
        this.f56709f = new in.swiggy.android.menupage.lpg.a();
    }

    public final void a(b bVar, e eVar) {
        eVar.getClass();
        u1 u1Var = eVar.f56713c;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f56711h = true;
        eVar.b.invoke(Boolean.TRUE, bVar.f56699a);
        eVar.f56713c = n.w(eVar.f56712a, null, null, new MenuLPGUseCase$applyPresentation$1(bVar, eVar, this, null), 3);
    }

    public final b b(in.swiggy.android.menupage.lpg.d dVar) {
        String str = this.f56710g;
        this.f56709f.getClass();
        if (in.swiggy.android.menupage.lpg.a.a(str)) {
            return null;
        }
        String str2 = this.f56710g;
        if (str2 != null) {
            in.swiggy.android.menupage.lpg.a.f56309a.add(str2);
        }
        if (!in.swiggy.android.menupage.lpg.a.b) {
            in.swiggy.android.menupage.lpg.a.b = true;
            SharedPreferences.Editor editorEdit = ((SharedPreferences) this.f56708e.b).edit();
            editorEdit.putBoolean("lpg_session_shown_flag", true);
            editorEdit.apply();
        }
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f56706c;
        return new b(((float) bVar.b.d()) / bVar.t() < 360.0f ? dVar.b : dVar.f56311a, dVar.f56314e);
    }

    public final in.swiggy.android.repositories.cart.interfaces.cart.a c(String str) {
        String string = str != null ? StringsKt.u0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        return this.b.getCartService(new CartServiceProviderContext(string, null, 2, null)).getCart();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX WARN: Code duplicated, block: B:14:0x003d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public final boolean d(in.swiggy.android.menupage.lpg.d dVar) {
        if (!f.b) {
            com.google.android.material.snackbar.e eVar = this.f56708e;
            eVar.getClass();
            SharedPreferences sharedPreferences = (SharedPreferences) eVar.b;
            long j2 = sharedPreferences.getLong("lpg_last_session_start_date", 0L);
            if (j2 != 0) {
                if (System.currentTimeMillis() - j2 <= ((long) dVar.f56312c) * 86400000) {
                    if (sharedPreferences.getBoolean("lpg_session_shown_flag", false)) {
                        return true;
                    }
                    this.f56709f.getClass();
                    if (in.swiggy.android.menupage.lpg.a.b) {
                        return true;
                    }
                }
            } else {
                if (sharedPreferences.getBoolean("lpg_session_shown_flag", false)) {
                    return true;
                }
                this.f56709f.getClass();
                if (in.swiggy.android.menupage.lpg.a.b) {
                    return true;
                }
            }
        }
        return false;
    }

    public final in.swiggy.android.menupage.lpg.d e() {
        Object objB;
        String value = this.f56705a.getValue("menu_lpg_wp_config");
        if (value == null || StringsKt.T(value)) {
            value = "{\"lottie_url\": \"https://toing-media-assets.swiggy.com/Toing%20Vs%20Other%20apps/aniamtion/for-s23%20(1).lottie\",\"lottie_url_for_small_dimension\": \"https://toing-media-assets.swiggy.com/Toing%20Vs%20Other%20apps/aniamtion/LPGLOTTIEF22.lottie\",\"duration\": 1,\"resetIdentifier\": \"default\",\"animation_duration_ms\": 5000,\"scroll_settle_delay_ms\": 300,\"crouton_delay_ms\": 700 }";
        }
        r rVar = t.f32023a;
        if (StringsKt.T(value)) {
            objB = null;
        } else {
            try {
                r rVar2 = t.f32023a;
                rVar2.getClass();
                objB = rVar2.b(value, in.swiggy.android.menupage.lpg.d.Companion.serializer());
            } catch (Throwable th) {
                w.l(t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                objB = null;
            }
        }
        in.swiggy.android.menupage.lpg.d dVar = (in.swiggy.android.menupage.lpg.d) objB;
        if (dVar == null) {
            return null;
        }
        if (StringsKt.T(dVar.f56311a) && StringsKt.T(dVar.b)) {
            return null;
        }
        return dVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, String str2, e eVar, ContinuationImpl continuationImpl) {
        MenuLPGUseCase$tryPreLanded$1 menuLPGUseCase$tryPreLanded$1;
        boolean zEquals;
        in.swiggy.android.menupage.lpg.d dVarE;
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar;
        if (continuationImpl instanceof MenuLPGUseCase$tryPreLanded$1) {
            menuLPGUseCase$tryPreLanded$1 = (MenuLPGUseCase$tryPreLanded$1) continuationImpl;
            int i2 = menuLPGUseCase$tryPreLanded$1.f56697g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuLPGUseCase$tryPreLanded$1.f56697g = i2 - Integer.MIN_VALUE;
            } else {
                menuLPGUseCase$tryPreLanded$1 = new MenuLPGUseCase$tryPreLanded$1(this, continuationImpl);
            }
        } else {
            menuLPGUseCase$tryPreLanded$1 = new MenuLPGUseCase$tryPreLanded$1(this, continuationImpl);
        }
        Object obj = menuLPGUseCase$tryPreLanded$1.f56695e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuLPGUseCase$tryPreLanded$1.f56697g;
        Object obj2 = null;
        if (i3 == 0) {
            l.b(obj);
            IFeatureFlags iFeatureFlags = this.f56705a;
            iFeatureFlags.getClass();
            in.swiggy.android.commons.utils.a aVar2 = this.f56707d;
            aVar2.getClass();
            if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar2).a())) {
                String value = iFeatureFlags.getValue("lpg_app");
                if (value == null) {
                    value = "old";
                }
                zEquals = value.equals("new");
            } else {
                zEquals = false;
            }
            if (!zEquals) {
                return Boolean.FALSE;
            }
            dVarE = e();
            if (dVarE == null) {
                return Boolean.FALSE;
            }
            this.f56708e.t(dVarE);
            if (!d(dVarE)) {
                return Boolean.FALSE;
            }
            this.f56709f.getClass();
            if (in.swiggy.android.menupage.lpg.a.a(str)) {
                return Boolean.FALSE;
            }
            if (str2 == null || StringsKt.T(str2)) {
                return Boolean.FALSE;
            }
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarC = c(str);
            if (aVarC == null) {
                return Boolean.FALSE;
            }
            if (!Intrinsics.e(aVarC.g0(), str) || aVarC.S() <= 0) {
                return Boolean.FALSE;
            }
            long j2 = dVarE.f56315f;
            menuLPGUseCase$tryPreLanded$1.f56692a = str2;
            menuLPGUseCase$tryPreLanded$1.b = eVar;
            menuLPGUseCase$tryPreLanded$1.f56693c = dVarE;
            menuLPGUseCase$tryPreLanded$1.f56694d = aVarC;
            menuLPGUseCase$tryPreLanded$1.f56697g = 1;
            if (n.l(j2, menuLPGUseCase$tryPreLanded$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = aVarC;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            aVar = menuLPGUseCase$tryPreLanded$1.f56694d;
            in.swiggy.android.menupage.lpg.d dVar = menuLPGUseCase$tryPreLanded$1.f56693c;
            eVar = menuLPGUseCase$tryPreLanded$1.b;
            String str3 = menuLPGUseCase$tryPreLanded$1.f56692a;
            l.b(obj);
            dVarE = dVar;
            str2 = str3;
        }
        for (Object obj3 : aVar.B()) {
            MenuItem menuItemM = ((MenuItemInCart) obj3).m();
            if (Intrinsics.e(menuItemM != null ? menuItemM.mId : null, str2)) {
                obj2 = obj3;
                break;
            }
        }
        if (((MenuItemInCart) obj2) == null) {
        }
        b bVarB = b(dVarE);
        if (bVarB == null) {
            return Boolean.FALSE;
        }
        a(bVarB, eVar);
        return Boolean.TRUE;
    }
}
