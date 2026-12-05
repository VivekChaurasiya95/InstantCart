package in.swiggy.android.imPdp.views;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.u;
import androidx.appcompat.app.v;
import androidx.camera.camera2.internal.t1;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q1;
import androidx.work.impl.model.p;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.compose.instamart.giftcard.customization.GiftCardCustomizationLaunchParams;
import in.swiggy.android.imPdp.PdpState;
import in.swiggy.android.imPdp.data.SharedViewData;
import in.swiggy.android.imPdp.giftcard.GiftCardCustomizationHybridFragment;
import in.swiggy.android.imPdp.n;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006:\u0001\tB\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lin/swiggy/android/imPdp/views/IMPdpActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/imPdp/viewmodels/a;", "Lin/swiggy/android/imPdp/databinding/b;", "Lin/swiggy/android/widget/instamart/item/kit/pdp/c;", "Lin/swiggy/android/deeplink/interfaces/f;", "Lin/swiggy/android/commonsui/bindingadapters/interfaces/a;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/e", "instamart-pdp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class IMPdpActivity extends BaseMvvmActivity<in.swiggy.android.imPdp.viewmodels.a, in.swiggy.android.imPdp.databinding.b> implements in.swiggy.android.widget.instamart.item.kit.pdp.c, in.swiggy.android.deeplink.interfaces.f, in.swiggy.android.commonsui.bindingadapters.interfaces.a {
    public static final /* synthetic */ int C = 0;
    public boolean A;
    public androidx.activity.compose.internal.b B;
    public in.swiggy.android.commonsui.rv.b v;
    public dagger.a w;
    public dagger.a x;
    public dagger.a y;
    public final Lazy z;

    static {
        new in.swiggy.android.commonapp.navigator.e(22);
    }

    public IMPdpActivity() {
        super(n.im_pdp_activity, q.a(in.swiggy.android.imPdp.viewmodels.a.class));
        this.z = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 12));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.commonsui.interfaces.a
    public final in.swiggy.android.commonsui.rv.c D() {
        dagger.a aVar = this.w;
        if (aVar == null) {
            Intrinsics.l("customRecyclerViewPoolHandler");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        return (in.swiggy.android.commonsui.rv.c) obj;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity
    public final Transition O0() {
        Bundle extras = getIntent().getExtras();
        boolean zE = Intrinsics.e(extras != null ? Boolean.valueOf(extras.getBoolean("KEY_OPEN_FULL_SCREEN", false)) : null, Boolean.TRUE);
        Bundle extras2 = getIntent().getExtras();
        return ((extras2 != null ? (IMProductWithAnalytics) extras2.getParcelable("KEY_ITEM") : null) == null || zE) ? Transition.BOTTOM_IN_BOTTOM_OUT : Transition.NO_ANIMATION;
    }

    public final void U0() {
        List<Fragment> listE0;
        try {
            getSupportFragmentManager().popBackStackImmediate((String) null, 1);
            List<Fragment> fragments = getSupportFragmentManager().getFragments();
            if (fragments != null && (listE0 = CollectionsKt.E0(fragments)) != null) {
                for (Fragment fragment : listE0) {
                    if (fragment != null && !fragment.isRemoving() && !fragment.isDetached()) {
                        q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
                        q1VarBeginTransaction.i(fragment);
                        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                    }
                }
            }
            getSupportFragmentManager().executePendingTransactions();
        } catch (Exception e2) {
            w.f("IMPdpActivity", "Error clearing fragment stack", e2);
        }
    }

    public final void W0(Intent intent) {
        Set<String> setKeySet;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle extras = intent.getExtras();
            if (extras != null && (setKeySet = extras.keySet()) != null) {
                for (String str : setKeySet) {
                    Object obj = extras.get(str);
                    if (obj == null) {
                        obj = "";
                    }
                    linkedHashMap.put(str, obj);
                }
            }
            Uri data = intent.getData();
            if (data != null) {
                linkedHashMap.put("_data", data.toString());
            }
            dagger.a aVar = this.y;
            if (aVar == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            ((in.swiggy.android.analytics.newrelic.b) aVar.get()).a("im_pdp_error_in_open", linkedHashMap);
            finish();
        } catch (Exception unused) {
            finish();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0067  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:23:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ba  */
    public final void Y0(PdpState pdpState) {
        int color;
        int color2;
        boolean z;
        boolean z2;
        Window window;
        v vVar;
        int i2;
        com.facebook.appevents.cloudbridge.c l2Var;
        pdpState.getClass();
        int i3 = a.f53022a[pdpState.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                color = getColor(in.swiggy.android.commonsui.ui.f.white);
                z2 = true;
                color2 = getColor(in.swiggy.android.commonsui.ui.f.white);
                z = true;
            } else if (i3 != 3) {
                p.j();
                return;
            } else {
                color = getColor(in.swiggy.android.commonsui.ui.f.transparent);
                color2 = getColor(in.swiggy.android.commonsui.ui.f.transparent);
                z = this.A;
            }
            if (Build.VERSION.SDK_INT >= 35) {
                getWindow().setStatusBarColor(getColor(in.swiggy.android.commonsui.ui.f.transparent));
                getWindow().setNavigationBarColor(getColor(in.swiggy.android.commonsui.ui.f.transparent));
            } else {
                getWindow().setStatusBarColor(color);
                getWindow().setNavigationBarColor(color2);
            }
            ((in.swiggy.android.imPdp.databinding.b) C0()).y.setBackgroundColor(color);
            ((in.swiggy.android.imPdp.databinding.b) C0()).x.setBackgroundColor(color2);
            window = getWindow();
            vVar = new v(getWindow().getDecorView());
            i2 = Build.VERSION.SDK_INT;
            if (i2 >= 35) {
                l2Var = new o2(window, vVar);
            } else if (i2 >= 30) {
                l2Var = new n2(window, vVar);
            } else if (i2 >= 26) {
                l2Var = new m2(window, vVar);
            } else {
                l2Var = new l2(window, vVar);
            }
            l2Var.Z(z);
            l2Var.Y(z2);
        }
        color = getColor(in.swiggy.android.imPdp.k.im_pdp_nav_color);
        color2 = getColor(in.swiggy.android.imPdp.k.im_pdp_nav_color);
        z = false;
        z2 = z;
        if (Build.VERSION.SDK_INT >= 35) {
            getWindow().setStatusBarColor(getColor(in.swiggy.android.commonsui.ui.f.transparent));
            getWindow().setNavigationBarColor(getColor(in.swiggy.android.commonsui.ui.f.transparent));
        } else {
            getWindow().setStatusBarColor(color);
            getWindow().setNavigationBarColor(color2);
        }
        ((in.swiggy.android.imPdp.databinding.b) C0()).y.setBackgroundColor(color);
        ((in.swiggy.android.imPdp.databinding.b) C0()).x.setBackgroundColor(color2);
        window = getWindow();
        vVar = new v(getWindow().getDecorView());
        i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            l2Var = new o2(window, vVar);
        } else if (i2 >= 30) {
            l2Var = new n2(window, vVar);
        } else if (i2 >= 26) {
            l2Var = new m2(window, vVar);
        } else {
            l2Var = new l2(window, vVar);
        }
        l2Var.Z(z);
        l2Var.Y(z2);
    }

    @Override // in.swiggy.android.deeplink.interfaces.f
    public final String h0() {
        return "instamart";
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

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        com.facebook.appevents.cloudbridge.c m2Var;
        Bundle extras;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null && extras.getBoolean("extra_gift_card_launch", false)) {
            setTheme(in.swiggy.android.imPdp.p.Theme_IMPDP_Opaque);
        }
        super.onCreate(bundle);
        u.b(this);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            getWindow().setStatusBarContrastEnforced(false);
            getWindow().setNavigationBarContrastEnforced(false);
        }
        Window window = getWindow();
        v vVar = new v(getWindow().getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            m2Var = new o2(window, vVar);
        } else if (i3 >= 30) {
            m2Var = new n2(window, vVar);
        } else {
            m2Var = i3 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
        }
        m2Var.Z(true);
        m2Var.Y(true);
        if (i2 != 26) {
            setRequestedOrientation(1);
        }
        if (bundle != null) {
            U0();
            finish();
        }
        this.A = in.swiggy.android.widget.grid.rxcards.view.di.b.F(this);
        dagger.a aVar = this.w;
        if (aVar == null) {
            Intrinsics.l("customRecyclerViewPoolHandler");
            throw null;
        }
        in.swiggy.android.commonsui.rv.c cVar = (in.swiggy.android.commonsui.rv.c) aVar.get();
        Lazy lazy = this.z;
        cVar.e((HashMap) lazy.getF87262a());
        dagger.a aVar2 = this.w;
        if (aVar2 == null) {
            Intrinsics.l("customRecyclerViewPoolHandler");
            throw null;
        }
        in.swiggy.android.commonsui.rv.c cVar2 = (in.swiggy.android.commonsui.rv.c) aVar2.get();
        View view = ((in.swiggy.android.imPdp.databinding.b) C0()).f10142e;
        view.getClass();
        HashMap map = (HashMap) lazy.getF87262a();
        BusinessLine businessLine = BusinessLine.Instamart;
        cVar2.getClass();
        map.getClass();
        in.swiggy.android.commonsui.rv.g.e(cVar2.f32344a, map, (ViewGroup) view, businessLine);
        Intent intent2 = getIntent();
        intent2.getClass();
        onNewIntent(intent2);
        androidx.activity.compose.internal.b bVar = new androidx.activity.compose.internal.b(this, 11);
        this.B = bVar;
        getOnBackPressedDispatcher().b(bVar, this);
        getSupportFragmentManager().addOnBackStackChangedListener(new in.swiggy.android.doeventdetail.ui.b(this, 2));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        try {
            androidx.activity.compose.internal.b bVar = this.B;
            if (bVar != null) {
                bVar.remove();
                this.B = null;
            }
            U0();
        } catch (Exception e2) {
            w.f("IMPdpActivity", "Error during cleanup", e2);
        }
        super.onDestroy();
        in.swiggy.android.widget.grid.rxcards.view.di.b.g0(this, this.A);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        InstamartProduct item;
        intent.getClass();
        super.onNewIntent(intent);
        Bundle extras = intent.getExtras();
        if (extras != null && extras.getBoolean("extra_gift_card_launch", false)) {
            GiftCardCustomizationLaunchParams giftCardCustomizationLaunchParamsF = t1.f(intent.getExtras());
            if (giftCardCustomizationLaunchParamsF == null) {
                W0(intent);
                return;
            }
            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            int id = ((in.swiggy.android.imPdp.databinding.b) C0()).w.getId();
            int i2 = GiftCardCustomizationHybridFragment.c1;
            q1VarBeginTransaction.g(id, androidx.camera.core.impl.utils.executor.i.J(giftCardCustomizationLaunchParamsF), "GiftCardCustomizationHybridFragment", 1);
            q1VarBeginTransaction.d("GiftCardCustomizationHybridFragment");
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
            Y0(PdpState.FULL_SCREEN);
            return;
        }
        Bundle extras2 = intent.getExtras();
        String productId = null;
        IMProductWithAnalytics iMProductWithAnalytics = extras2 != null ? (IMProductWithAnalytics) extras2.getParcelable("KEY_ITEM") : null;
        Bundle extras3 = intent.getExtras();
        int i3 = extras3 != null ? extras3.getInt("KEY_SELECTED_POSITION", 0) : 0;
        Bundle extras4 = intent.getExtras();
        String string = extras4 != null ? extras4.getString("product_id") : null;
        Bundle extras5 = intent.getExtras();
        Serializable serializable = extras5 != null ? extras5.getSerializable("parentData") : null;
        ArrayList arrayList = serializable instanceof ArrayList ? (ArrayList) serializable : null;
        Bundle extras6 = intent.getExtras();
        Serializable serializable2 = extras6 != null ? extras6.getSerializable("parentWidgetData") : null;
        HashMap map = serializable2 instanceof HashMap ? (HashMap) serializable2 : null;
        Bundle extras7 = intent.getExtras();
        SharedViewData sharedViewData = extras7 != null ? (SharedViewData) extras7.getParcelable("shared_view") : null;
        if (sharedViewData == null) {
            sharedViewData = null;
        }
        if (sharedViewData == null) {
            sharedViewData = new SharedViewData(0);
        }
        SharedViewData sharedViewData2 = sharedViewData;
        Bundle extras8 = intent.getExtras();
        String string2 = extras8 != null ? extras8.getString("spinId") : null;
        Bundle extras9 = intent.getExtras();
        String string3 = extras9 != null ? extras9.getString("parentProductId") : null;
        Bundle extras10 = intent.getExtras();
        String string4 = extras10 != null ? extras10.getString("inStock") : null;
        Bundle extras11 = intent.getExtras();
        boolean zE = Intrinsics.e(extras11 != null ? Boolean.valueOf(extras11.getBoolean("KEY_OPEN_FULL_SCREEN", false)) : null, Boolean.TRUE);
        if (iMProductWithAnalytics != null && (item = iMProductWithAnalytics.getItem()) != null) {
            productId = item.getProductId();
        }
        StringBuilder sbR = androidx.activity.a.r(i3, "setup product=", productId, " selected=", " shared=");
        sbR.append(sharedViewData2);
        sbR.append(" fullScreen=");
        sbR.append(zE);
        LogInstrumentation.d("IMPdpActivity", sbR.toString());
        boolean z = ((string != null && string.length() != 0) || string2 == null || string2.length() == 0) ? false : true;
        if (iMProductWithAnalytics == null && string == null && !z) {
            W0(intent);
            return;
        }
        if (!((in.swiggy.android.imPdp.viewmodels.a) D0()).R3(string) || z) {
            ((in.swiggy.android.imPdp.viewmodels.a) D0()).S3(string);
            IMPdpFragment iMPdpFragmentP = in.swiggy.android.commonapp.navigator.a.p(IMPdpFragment.g2, iMProductWithAnalytics, string, arrayList, map, sharedViewData2, string3, string2, string4, zE, i3);
            q1 q1VarBeginTransaction2 = getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction2.g(((in.swiggy.android.imPdp.databinding.b) C0()).w.getId(), iMPdpFragmentP, "IMPdpFragment", 1);
            q1VarBeginTransaction2.d("IMPdpFragment");
            ((androidx.fragment.app.a) q1VarBeginTransaction2).p(true);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        androidx.activity.compose.internal.b bVar = this.B;
        if (bVar != null) {
            bVar.setEnabled(false);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        androidx.activity.compose.internal.b bVar = this.B;
        if (bVar != null) {
            bVar.setEnabled(true);
        }
    }
}
