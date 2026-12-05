package in.swiggy.android.activities;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.fragments.SearchFragment;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0001\u000bB\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lin/swiggy/android/activities/SearchActivity;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "Ldagger/android/d;", "Lin/swiggy/android/commonsui/bindingadapters/interfaces/a;", "Lin/swiggy/dls/componentkit/b;", "Lin/swiggy/android/deeplink/interfaces/f;", "Lin/swiggy/android/deeplink/interfaces/e;", "Lin/swiggy/android/utils/g0;", "Lin/swiggy/android/commoninterfaces/c;", "<init>", "()V", "androidx/camera/core/impl/utils/executor/i", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SearchActivity extends MvvmSwiggyBaseActivity implements in.swiggy.android.commonsui.bindingadapters.interfaces.a, in.swiggy.dls.componentkit.b, in.swiggy.android.deeplink.interfaces.f, in.swiggy.android.deeplink.interfaces.e, in.swiggy.android.utils.g0, in.swiggy.android.commoninterfaces.c {
    public static final /* synthetic */ int L = 0;
    public in.swiggy.android.commonsui.rv.b A;
    public in.swiggy.android.commonsui.rv.c B;
    public dagger.a C;
    public dagger.a D;
    public final Lazy E;
    public final Lazy F;
    public dagger.a G;
    public dagger.a H;
    public final Lazy I;
    public boolean J;
    public final androidx.activity.compose.internal.b K = new androidx.activity.compose.internal.b(this, 3);

    public SearchActivity() {
        final int i2 = 0;
        this.E = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.activities.o0
            public final /* synthetic */ SearchActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Bundle extras;
                int i3 = i2;
                SearchActivity searchActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = SearchActivity.L;
                        searchActivity.K0();
                        return new in.swiggy.android.listingkit.rv.a(searchActivity);
                    case 1:
                        int i5 = SearchActivity.L;
                        Intent intent = searchActivity.getIntent();
                        return Boolean.valueOf((intent == null || (extras = intent.getExtras()) == null) ? false : extras.getBoolean("is_pre_search_xp_enabled"));
                    default:
                        int i6 = SearchActivity.L;
                        if (searchActivity.w == null) {
                            searchActivity.w = new in.swiggy.android.activityservices.impl.e(searchActivity);
                        }
                        androidx.work.impl.model.j jVar = searchActivity.w;
                        jVar.getClass();
                        return new in.swiggy.android.feature.search.h();
                }
            }
        });
        final int i3 = 1;
        this.F = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.activities.o0
            public final /* synthetic */ SearchActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Bundle extras;
                int i4 = i3;
                SearchActivity searchActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = SearchActivity.L;
                        searchActivity.K0();
                        return new in.swiggy.android.listingkit.rv.a(searchActivity);
                    case 1:
                        int i6 = SearchActivity.L;
                        Intent intent = searchActivity.getIntent();
                        return Boolean.valueOf((intent == null || (extras = intent.getExtras()) == null) ? false : extras.getBoolean("is_pre_search_xp_enabled"));
                    default:
                        int i7 = SearchActivity.L;
                        if (searchActivity.w == null) {
                            searchActivity.w = new in.swiggy.android.activityservices.impl.e(searchActivity);
                        }
                        androidx.work.impl.model.j jVar = searchActivity.w;
                        jVar.getClass();
                        return new in.swiggy.android.feature.search.h();
                }
            }
        });
        final int i4 = 2;
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.activities.o0
            public final /* synthetic */ SearchActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Bundle extras;
                int i5 = i4;
                SearchActivity searchActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = SearchActivity.L;
                        searchActivity.K0();
                        return new in.swiggy.android.listingkit.rv.a(searchActivity);
                    case 1:
                        int i7 = SearchActivity.L;
                        Intent intent = searchActivity.getIntent();
                        return Boolean.valueOf((intent == null || (extras = intent.getExtras()) == null) ? false : extras.getBoolean("is_pre_search_xp_enabled"));
                    default:
                        int i8 = SearchActivity.L;
                        if (searchActivity.w == null) {
                            searchActivity.w = new in.swiggy.android.activityservices.impl.e(searchActivity);
                        }
                        androidx.work.impl.model.j jVar = searchActivity.w;
                        jVar.getClass();
                        return new in.swiggy.android.feature.search.h();
                }
            }
        });
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        return (in.swiggy.android.feature.search.h) this.I.getF87262a();
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.commonsui.interfaces.a
    public final in.swiggy.android.commonsui.rv.c D() {
        return K0();
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return in.swiggy.android.commonapp.i.activity_search;
    }

    @Override // in.swiggy.dls.componentkit.b
    public final in.swiggy.android.listingkit.rv.a J(int i2) {
        in.swiggy.android.listingkit.rv.a aVar = (in.swiggy.android.listingkit.rv.a) this.E.getF87262a();
        if (aVar != null) {
            return aVar.a(K0().d(i2));
        }
        return null;
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity
    public final Transition J0() {
        Bundle extras;
        if (((Boolean) this.F.getF87262a()).booleanValue()) {
            return Transition.NO_ANIMATION;
        }
        if (in.swiggy.android.restaurantlistingpage.repeatitems.e.w()) {
            return Transition.RIGHT_IN_RIGHT_OUT;
        }
        Bundle extras2 = getIntent().getExtras();
        if (Intrinsics.e(extras2 != null ? extras2.getString("screenSource") : null, "instamart") && ((extras = getIntent().getExtras()) == null || extras.getInt("yPosition", -1) != -1)) {
            return Transition.NO_ANIMATION_BOTTOM_OUT;
        }
        Bundle extras3 = getIntent().getExtras();
        return Intrinsics.e(extras3 != null ? extras3.getString("screenSource") : null, "instamart") ? Transition.BOTTOM_IN_BOTTOM_OUT : Transition.RIGHT_IN_RIGHT_OUT;
    }

    public final in.swiggy.android.commonsui.rv.c K0() {
        in.swiggy.android.commonsui.rv.c cVar = this.B;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("customRecyclerViewPoolHandler");
        throw null;
    }

    @Override // in.swiggy.android.utils.g0
    public final void a(int i2, boolean z) {
        in.swiggy.android.utils.f0.b(this, z);
        View view = this.f57526l.f10142e;
        view.getClass();
        androidx.databinding.z zVar = this.f57526l;
        zVar.getClass();
        View view2 = ((in.swiggy.android.commonapp.databinding.i) zVar).w;
        view2.getClass();
        in.swiggy.android.utils.f0.a(view, view2, i2);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        if (keyEvent.getAction() == 0 || (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1)) {
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
            in.swiggy.android.instamart_tooltip_kit.u.p();
        }
        try {
            return super.dispatchKeyEvent(keyEvent);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.f("SearchActivity", "onDispatchKeyEvent", e2);
            return false;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getAction() == 1) {
            View currentFocus = getCurrentFocus();
            if (currentFocus instanceof EditText) {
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
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.f("SearchActivity", "onDispatchTouchEvent", e2);
            return false;
        }
    }

    @Override // in.swiggy.android.deeplink.interfaces.f
    public final String h0() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("SearchFragment");
        return ((fragmentFindFragmentByTag instanceof SearchFragment) && in.swiggy.android.feature.search.v.r5((in.swiggy.android.feature.search.v) ((SearchFragment) fragmentFindFragmentByTag).u1())) ? "instamart" : "collection";
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        in.swiggy.android.feature.search.v vVar;
        in.swiggy.android.searchcommons.f fVar;
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(in.swiggy.android.commonapp.h.search_frame);
        String strJ = null;
        SearchFragment searchFragment = fragmentFindFragmentById instanceof SearchFragment ? (SearchFragment) fragmentFindFragmentById : null;
        if (searchFragment != null && (vVar = (in.swiggy.android.feature.search.v) searchFragment.u1()) != null && (fVar = (in.swiggy.android.searchcommons.f) vVar.X4().get()) != null) {
            strJ = fVar.j();
        }
        return strJ != null ? ((in.swiggy.android.searchcommons.f) ((in.swiggy.android.feature.search.v) searchFragment.u1()).X4().get()).j() : "presearch";
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.interfaces.a
    public final in.swiggy.android.commonsui.rv.b l0() {
        in.swiggy.android.commonsui.rv.b bVar = this.A;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("viewPool");
        throw null;
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 145) {
            Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(in.swiggy.android.commonapp.h.search_frame);
            if (fragmentFindFragmentById == null) {
                fragmentFindFragmentById = null;
            }
            if (fragmentFindFragmentById != null) {
                fragmentFindFragmentById.onActivityResult(i2, i3, intent);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:62:0x0132  */
    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Context applicationContext;
        CommonAppApplication commonAppApplication;
        Integer numValueOf;
        String lowerCase;
        String string;
        Bundle extras;
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        super.onCreate(bundle);
        Lazy lazy = this.F;
        if (((Boolean) lazy.getF87262a()).booleanValue()) {
            applicationContext = getApplicationContext();
            if (applicationContext instanceof CommonAppApplication) {
                commonAppApplication = (CommonAppApplication) applicationContext;
            } else {
                commonAppApplication = null;
            }
            if (commonAppApplication != null) {
                numValueOf = Integer.valueOf(in.swiggy.android.commonapp.n.TransparentTheme);
            } else {
                numValueOf = null;
            }
        } else {
            Bundle extras2 = getIntent().getExtras();
            if (!Intrinsics.e(extras2 != null ? extras2.getString("screenSource") : null, "instamart") || ((extras = getIntent().getExtras()) != null && extras.getInt("yPosition", -1) == -1)) {
                Context applicationContext2 = getApplicationContext();
                if ((applicationContext2 instanceof CommonAppApplication ? (CommonAppApplication) applicationContext2 : null) != null) {
                    numValueOf = Integer.valueOf(in.swiggy.android.commonapp.n.NavDrawerAppTheme);
                } else {
                    numValueOf = null;
                }
            } else {
                applicationContext = getApplicationContext();
                if (applicationContext instanceof CommonAppApplication) {
                    commonAppApplication = (CommonAppApplication) applicationContext;
                } else {
                    commonAppApplication = null;
                }
                if (commonAppApplication != null) {
                    numValueOf = Integer.valueOf(in.swiggy.android.commonapp.n.TransparentTheme);
                } else {
                    numValueOf = null;
                }
            }
        }
        setTheme(numValueOf != null ? numValueOf.intValue() : 0);
        if (((Boolean) lazy.getF87262a()).booleanValue()) {
            getWindow().setBackgroundDrawable(new ColorDrawable(getColor(in.swiggy.android.commonapp.e.presearch_overlay)));
        }
        androidx.databinding.z zVar = this.f57526l;
        zVar.getClass();
        Bundle extras3 = getIntent().getExtras();
        int i2 = SearchFragment.y2;
        SearchFragment searchFragmentV = in.swiggy.android.notificationkit.processors.b.v(extras3);
        q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        q1VarBeginTransaction.j(in.swiggy.android.commonapp.h.search_frame, searchFragmentV, "SearchFragment");
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        dagger.a aVar = this.D;
        if (aVar == null) {
            Intrinsics.l("swiggyPreFetchViewProvidersV2");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.mvvm.g gVar = (in.swiggy.android.mvvm.g) obj;
        Bundle extras4 = getIntent().getExtras();
        if (extras4 == null || (string = extras4.getString("screenSource")) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (lowerCase == null) {
            K0().e((HashMap) ((in.swiggy.android.mvvm.o) gVar).H.getF87262a());
        } else {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != 3148894) {
                if (iHashCode != 3208415) {
                    if (iHashCode == 29066289 && lowerCase.equals("instamart")) {
                        K0().e((HashMap) gVar.f57542f.getF87262a());
                    }
                } else if (lowerCase.equals("home")) {
                    K0().e((HashMap) ((in.swiggy.android.mvvm.o) gVar).H.getF87262a());
                }
            } else if (lowerCase.equals("food")) {
                K0().e((HashMap) ((in.swiggy.android.mvvm.o) gVar).H.getF87262a());
            }
        }
        in.swiggy.android.commonsui.rv.c cVarK0 = K0();
        dagger.a aVar2 = this.D;
        if (aVar2 == null) {
            Intrinsics.l("swiggyPreFetchViewProvidersV2");
            throw null;
        }
        HashMap map = (HashMap) ((in.swiggy.android.mvvm.o) ((in.swiggy.android.mvvm.g) aVar2.get())).J.getF87262a();
        map.getClass();
        in.swiggy.android.commonsui.rv.g gVar2 = cVarK0.f32344a;
        gVar2.getClass();
        ConcurrentHashMap concurrentHashMap = gVar2.f32351c;
        concurrentHashMap.clear();
        concurrentHashMap.putAll(map);
        getOnBackPressedDispatcher().b(this.K, this);
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        K0().a();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        Bundle extras = intent.getExtras();
        if (extras != null) {
            extras.putBoolean("is_launched_from_new_intent", true);
        } else {
            extras = null;
        }
        if (!Intrinsics.e(extras != null ? extras.getString("type") : null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE)) {
            ((in.swiggy.android.feature.search.h) this.I.getF87262a()).p4(extras);
            return;
        }
        dagger.a aVar = this.C;
        if (aVar != null) {
            ((in.swiggy.android.listingkit.interfaces.k) aVar.get()).c(kotlin.collections.p0.e(new Pair("bundle_type", extras), new Pair("screen_name", l())), "fragment_action", null);
        } else {
            Intrinsics.l("actionDelegate");
            throw null;
        }
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.J = true;
        dagger.a aVar = this.H;
        if (aVar != null) {
            ((in.swiggy.android.discovery.timetracker.a) aVar.get()).b("search-pl");
        } else {
            Intrinsics.l("pageTimeTracker");
            throw null;
        }
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.J = false;
        dagger.a aVar = this.H;
        if (aVar != null) {
            ((in.swiggy.android.discovery.timetracker.a) aVar.get()).a("search-pl");
        } else {
            Intrinsics.l("pageTimeTracker");
            throw null;
        }
    }

    @Override // in.swiggy.android.commoninterfaces.c
    public final String s() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        fragments.getClass();
        LifecycleOwner lifecycleOwner = (Fragment) CollectionsKt.firstOrNull(fragments);
        return lifecycleOwner instanceof in.swiggy.android.apputils.interfaces.b ? ((in.swiggy.android.apputils.interfaces.b) lifecycleOwner).a1() : "-";
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, dagger.android.d
    public final dagger.android.b t() {
        dagger.a aVar = this.G;
        if (aVar == null) {
            Intrinsics.l("androidInjector");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        return (dagger.android.b) obj;
    }
}
