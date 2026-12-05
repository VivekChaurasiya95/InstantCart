package in.swiggy.android.menupage;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.activity.u;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n;
import androidx.fragment.app.q1;
import com.google.android.exoplayer2.r;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.menupage.viewmodel.s;
import in.swiggy.android.mvvm.o;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0001\nB\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/menupage/MenuV2Activity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/menupage/e;", "Lin/swiggy/android/menupage/databinding/a;", "", "Lin/swiggy/android/feature/egregiouscart/a;", "Lin/swiggy/android/commonsui/bindingadapters/interfaces/a;", "Lin/swiggy/android/deeplink/interfaces/e;", "<init>", "()V", "in/swiggy/android/feature/egregiouscart/d", "menupage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuV2Activity extends BaseMvvmActivity<e, in.swiggy.android.menupage.databinding.a> implements in.swiggy.android.feature.egregiouscart.a, in.swiggy.android.commonsui.bindingadapters.interfaces.a, in.swiggy.android.deeplink.interfaces.e {
    public static final /* synthetic */ int C = 0;
    public in.swiggy.android.repositories.cart.interfaces.c A;
    public boolean B;
    public in.swiggy.android.commonsui.rv.b v;
    public in.swiggy.android.commonsui.rv.c w;
    public in.swiggy.android.discovery.trackers.a x;
    public dagger.a y;
    public dagger.a z;

    public MenuV2Activity() {
        super(j.activity_menu_v2, q.a(e.class));
        this.B = true;
    }

    public static boolean U0(Intent intent) {
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (com.facebook.appevents.f.b) {
            return true;
        }
        if (Intrinsics.e(extras != null ? extras.getString("extra_mro_cart_scope") : null, MroCartScope.IRCTC.getScopeValue())) {
            return true;
        }
        if (Intrinsics.e(extras != null ? extras.getString("screen_source") : null, "irctc_food_screen")) {
            return true;
        }
        if (Intrinsics.e(extras != null ? extras.getString("source") : null, "irctc_food_screen")) {
            return true;
        }
        return Intrinsics.e(extras != null ? extras.getString("launchReferrer") : null, "irctc_food_screen");
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.commonsui.interfaces.a
    public final in.swiggy.android.commonsui.rv.c D() {
        in.swiggy.android.commonsui.rv.c cVar = this.w;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("customRecyclerViewPoolHandler");
        throw null;
    }

    public final void W0(String str) {
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(((in.swiggy.android.menupage.databinding.a) C0()).w.getId());
        if ("similar_restaurants".equals(str) || !(fragmentFindFragmentById instanceof MenuFragmentV4) || (supportFragmentManager = getSupportFragmentManager()) == null) {
            return;
        }
        supportFragmentManager.popBackStackImmediate();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View currentFocus;
        if (motionEvent != null) {
            try {
                if (this.B) {
                    super.dispatchTouchEvent(motionEvent);
                }
            } catch (Exception e2) {
                w.f("MenuFragmentViewModel", "onDispatchTouchEvent", e2);
            }
            if (motionEvent.getAction() == 1 && (currentFocus = getCurrentFocus()) != null && (currentFocus instanceof EditText)) {
                Rect rect = new Rect();
                EditText editText = (EditText) currentFocus;
                editText.getGlobalVisibleRect(rect);
                if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                    editText.clearFocus();
                    Object systemService = getSystemService("input_method");
                    systemService.getClass();
                    ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
                }
            }
        }
        return true;
    }

    @Override // in.swiggy.android.deeplink.interfaces.e
    public final String getScope() {
        if (U0(getIntent())) {
            return MroCartScope.IRCTC.getScopeValue();
        }
        String strN0 = n0();
        if (strN0 != null) {
            return strN0;
        }
        Intent intent = getIntent();
        return in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.v(intent != null ? intent.getStringExtra("extra_inherited_mro_cart_scope") : null);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        str.getClass();
        return "connectivity".equals(str) ? getApplicationContext().getSystemService(str) : super.getSystemService(str);
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.interfaces.a
    public final in.swiggy.android.commonsui.rv.b l0() {
        in.swiggy.android.commonsui.rv.b bVar = this.v;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("viewPool");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 998) {
            Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(((in.swiggy.android.menupage.databinding.a) C0()).w.getId());
            if (fragmentFindFragmentById instanceof MenuFragmentV4) {
                ((MenuFragmentV4) fragmentFindFragmentById).P1(false);
                return;
            }
            return;
        }
        if (i2 == 987 && i3 == -1) {
            Fragment fragmentFindFragmentById2 = getSupportFragmentManager().findFragmentById(((in.swiggy.android.menupage.databinding.a) C0()).w.getId());
            if (fragmentFindFragmentById2 instanceof MenuFragmentV4) {
                ((MenuFragmentV4) fragmentFindFragmentById2).P1(true);
            }
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        s sVar;
        Function0 function0H5;
        super.onAttachedToWindow();
        try {
            in.swiggy.android.accounts.utils.b.w(this, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) K0().get())).u());
            Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(((in.swiggy.android.menupage.databinding.a) C0()).w.getId());
            if (fragmentFindFragmentById != null) {
                MenuFragmentV4 menuFragmentV4 = fragmentFindFragmentById instanceof MenuFragmentV4 ? (MenuFragmentV4) fragmentFindFragmentById : null;
                if (menuFragmentV4 == null || (sVar = (s) menuFragmentV4.u1()) == null || (function0H5 = sVar.h5()) == null) {
                    return;
                }
                ((in.swiggy.android.menupage.viewmodel.i) function0H5).invoke();
            }
        } catch (Exception unused) {
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        if (U0(getIntent())) {
            com.facebook.appevents.f.b = true;
        }
        u.b(this);
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.d("event-first-load-menu"));
        super.onCreate(bundle);
        in.swiggy.android.repositories.cart.interfaces.c cVar = this.A;
        if (cVar == null) {
            Intrinsics.l("cartPrefetchService");
            throw null;
        }
        cVar.b();
        in.swiggy.android.commons.room.f.b(getApplicationContext());
        Intent intent = getIntent();
        W0((intent == null || (extras = intent.getExtras()) == null) ? null : extras.getString("source"));
        Intent intent2 = getIntent();
        intent2.getClass();
        onNewIntent(intent2);
        ((e) D0()).R3().observe(this, new n(this, 2));
        in.swiggy.android.menu.header.s.d(this, new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 28));
        if (bundle == null) {
            in.swiggy.android.discovery.trackers.a aVar = this.x;
            if (aVar == null) {
                Intrinsics.l("menuVisitTracker");
                throw null;
            }
            aVar.a();
        }
        in.swiggy.android.commonsui.rv.c cVar2 = this.w;
        if (cVar2 == null) {
            Intrinsics.l("customRecyclerViewPoolHandler");
            throw null;
        }
        dagger.a aVar2 = this.z;
        if (aVar2 != null) {
            cVar2.e((HashMap) ((o) ((in.swiggy.android.mvvm.g) aVar2.get())).E.getF87262a());
        } else {
            Intrinsics.l("swiggyPreFetchViewProvidersV2");
            throw null;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        dagger.a aVar = this.y;
        if (aVar != null) {
            if (aVar == null) {
                Intrinsics.l("simpleExoPlayer");
                throw null;
            }
            ((r) aVar.get()).S();
            dagger.a aVar2 = this.y;
            if (aVar2 == null) {
                Intrinsics.l("simpleExoPlayer");
                throw null;
            }
            ((r) aVar2.get()).g0(null);
            dagger.a aVar3 = this.y;
            if (aVar3 == null) {
                Intrinsics.l("simpleExoPlayer");
                throw null;
            }
            ((r) aVar3.get()).g();
        }
        super.onDestroy();
        in.swiggy.android.commonsui.rv.c cVar = this.w;
        if (cVar != null) {
            cVar.a();
        } else {
            Intrinsics.l("customRecyclerViewPoolHandler");
            throw null;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        String string;
        Bundle extras;
        Bundle extras2;
        intent.getClass();
        super.onNewIntent(intent);
        if (U0(intent)) {
            com.facebook.appevents.f.b = true;
        }
        Bundle extras3 = intent.getExtras();
        String string2 = null;
        String string3 = extras3 != null ? extras3.getString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) : null;
        String[] stringArray = extras3 != null ? extras3.getStringArray("category_tab") : null;
        PostableMenuRequest postableMenuRequest = extras3 != null ? (PostableMenuRequest) extras3.getParcelable("postable_data") : null;
        String string4 = extras3 != null ? extras3.getString("source") : null;
        if (extras3 == null || (string = extras3.getString("launchReferrer")) == null) {
            string = "-";
        }
        q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        q1VarBeginTransaction.getClass();
        String str = string3 == null ? "" : string3;
        Intent intent2 = getIntent();
        if (!str.equals((intent2 == null || (extras2 = intent2.getExtras()) == null) ? null : extras2.getString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID)) || !(getSupportFragmentManager().findFragmentById(((in.swiggy.android.menupage.databinding.a) C0()).w.getId()) instanceof MenuFragmentV4) || extras3 == null || extras3.getBoolean("shouldRefreshMenu", false)) {
            W0(string4);
            int id = ((in.swiggy.android.menupage.databinding.a) C0()).w.getId();
            int i2 = MenuFragmentV4.p2;
            q1VarBeginTransaction.g(id, in.swiggy.android.menupage.fragment.g.s(string3, stringArray, postableMenuRequest, string, string4, extras3), "MenuFragmentViewModel", 1);
            q1VarBeginTransaction.d("MenuFragmentViewModel");
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
            return;
        }
        String query = postableMenuRequest != null ? postableMenuRequest.getQuery() : null;
        if (query == null || query.length() == 0) {
            return;
        }
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(((in.swiggy.android.menupage.databinding.a) C0()).w.getId());
        fragmentFindFragmentById.getClass();
        MenuFragmentV4 menuFragmentV4 = (MenuFragmentV4) fragmentFindFragmentById;
        Intent intent3 = getIntent();
        if (intent3 != null && (extras = intent3.getExtras()) != null) {
            string2 = extras.getString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID);
        }
        postableMenuRequest.getClass();
        menuFragmentV4.N1(string2, postableMenuRequest.getQuery(), string);
    }
}
