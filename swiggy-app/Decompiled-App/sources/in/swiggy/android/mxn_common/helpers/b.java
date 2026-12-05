package in.swiggy.android.mxn_common.helpers;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.n0;
import com.google.android.gms.maps.model.LatLng;
import defpackage.e;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.dls.imageloading.f;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.swiggylynx.plugin.decx_chat.OrderType;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.track.addressUpdate.TrackAddressHalfCardFragment;
import in.swiggy.android.web.tejas.resources.m;
import in.swiggy.android.web.tejas.resources.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.k;
import kotlin.text.StringsKt;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements com.google.android.gms.maps.a, in.swiggy.android.dls.imageloading.b, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60166a;

    public static LinkedHashMap J(g0 g0Var) {
        String str = g0Var.f31972c;
        ArrayList arrayList = g0Var.f31973d;
        if (!Intrinsics.e(str, "track-internal") || arrayList.size() != 2 || !Intrinsics.e(arrayList.get(0), "track-internal")) {
            return null;
        }
        List listD0 = StringsKt.d0((CharSequence) arrayList.get(1), new char[]{'&'});
        List<String> list = listD0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!StringsKt.L((String) it.next(), '=')) {
                    return null;
                }
            }
        }
        int iA = o0.a(b0.q(list, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (String str2 : list) {
            linkedHashMap.put(StringsKt.n0(str2, '='), StringsKt.i0('=', str2, str2));
        }
        if (linkedHashMap.size() == listD0.size() && Intrinsics.e(linkedHashMap.get("action"), "dlm_update") && linkedHashMap.containsKey("order_id") && linkedHashMap.containsKey("issue_type") && linkedHashMap.containsKey("cta_selected")) {
            return linkedHashMap;
        }
        return null;
    }

    public static boolean K(FragmentManager fragmentManager, String str, Address address, float f2, Function0 function0, Function1 function1, String str2, in.swiggy.android.dls.compose.filterchip.dropdown.a aVar, OrderType orderType) {
        fragmentManager.getClass();
        str2.getClass();
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("TrackAddressHalfCardFragment");
        TrackAddressHalfCardFragment trackAddressHalfCardFragment = fragmentFindFragmentByTag instanceof TrackAddressHalfCardFragment ? (TrackAddressHalfCardFragment) fragmentFindFragmentByTag : null;
        if (trackAddressHalfCardFragment == null) {
            trackAddressHalfCardFragment = new TrackAddressHalfCardFragment();
            k[] kVarArr = TrackAddressHalfCardFragment.C0;
            trackAddressHalfCardFragment.O.C(trackAddressHalfCardFragment, kVarArr[0], str);
            k kVar = kVarArr[1];
            in.swiggy.android.commonapp.navigator.a aVar2 = trackAddressHalfCardFragment.P;
            if (aVar2.getValue(trackAddressHalfCardFragment, kVar) != null) {
                e.c();
                return false;
            }
            aVar2.C(trackAddressHalfCardFragment, kVarArr[1], null);
            trackAddressHalfCardFragment.Q.C(trackAddressHalfCardFragment, kVarArr[2], address);
            trackAddressHalfCardFragment.R.C(trackAddressHalfCardFragment, kVarArr[3], Float.valueOf(f2));
            trackAddressHalfCardFragment.U = function0;
            trackAddressHalfCardFragment.V = function1;
            trackAddressHalfCardFragment.Y = str2;
            trackAddressHalfCardFragment.W = aVar;
            trackAddressHalfCardFragment.X.C(trackAddressHalfCardFragment, kVarArr[4], orderType);
        }
        if (trackAddressHalfCardFragment.isAdded() || fragmentManager.isStateSaved()) {
            return false;
        }
        in.swiggy.android.dodineoutwidgets.di.a.M(trackAddressHalfCardFragment, fragmentManager, "TrackAddressHalfCardFragment", false);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    public static p L(Response response) throws Exception {
        String strC;
        m mVar;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (response == null) {
            strC = null;
        } else {
            Response response2 = response.isSuccessful() ? response : null;
            if (response2 == null || (mVar = (m) response2.body()) == null) {
                strC = null;
            } else {
                Map mapA = mVar.getAssets();
                if (mapA != null) {
                    Iterator it = mapA.entrySet().iterator();
                    while (it.hasNext()) {
                        arrayList.addAll((List) ((Map.Entry) it.next()).getValue());
                    }
                }
                Map mapB = mVar.getMappedLinks();
                if (mapB != null) {
                    Iterator it2 = mapB.entrySet().iterator();
                    while (it2.hasNext()) {
                        arrayList2.addAll((List) ((Map.Entry) it2.next()).getValue());
                    }
                }
                strC = mVar.getCom.payu.threeDS2.constants.LoggingConstants.VERSION_KEY java.lang.String();
            }
        }
        if (Intrinsics.e(response != null ? Boolean.valueOf(response.isSuccessful()) : null, Boolean.TRUE)) {
            return new p(strC, arrayList, arrayList2);
        }
        throw new Exception();
    }

    public static ArrayList N(in.swiggy.dls.componentkit.restaurantcollection.a aVar, in.swiggy.dls.componentkit.restaurantcollection.uistate.a aVar2) {
        aVar2.getClass();
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        arrayList.add(new Pair("overlayOffers", Boolean.valueOf((aVar.b == null || aVar2.f81826a) ? false : true)));
        arrayList.add(new Pair("oneLabel", Boolean.valueOf((aVar.f81806a == null || aVar2.b) ? false : true)));
        Boolean bool = aVar.f81807c;
        Boolean bool2 = Boolean.TRUE;
        arrayList.add(new Pair("promoted", Boolean.valueOf(bool.equals(bool2) && !aVar2.f81827c)));
        if (Boolean.FALSE.equals(bool2) && !aVar2.f81828d) {
            z = true;
        }
        arrayList.add(new Pair("special", Boolean.valueOf(z)));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Boolean) ((Pair) obj).b).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add((String) ((Pair) it.next()).f87263a);
        }
        return arrayList3;
    }

    public static final View a(d1 d1Var, n0 n0Var) {
        int iH = d1Var.H();
        View view = null;
        if (iH == 0) {
            return null;
        }
        int iM = n0Var.m();
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < iH; i3++) {
            View viewG = d1Var.G(i3);
            int iAbs = Math.abs(n0Var.g(viewG) - iM);
            if (iAbs < i2) {
                view = viewG;
                i2 = iAbs;
            }
        }
        return view;
    }

    public static LatLng b(float f2, LatLng latLng, LatLng latLng2) {
        latLng.getClass();
        latLng2.getClass();
        double d2 = latLng2.f21233a;
        double d3 = latLng.f21233a;
        double d4 = f2;
        double d5 = ((d2 - d3) * d4) + d3;
        double d6 = latLng2.b;
        double d7 = latLng.b;
        return new LatLng(d5, ((d6 - d7) * d4) + d7);
    }

    public static void c(in.swiggy.android.mvvm.services.m mVar, String str) {
        mVar.getClass();
        Intent intent = new Intent(mVar.getActivity(), (Class<?>) LoginActivity.class);
        intent.putExtra("LoginControllerViewModellaunchScenario", "LoginControllerViewModelLogin");
        intent.putExtra("comingFrom", str);
        mVar.q0(intent);
    }

    public static void d(Activity activity, String str, boolean z) {
        str.getClass();
        if (activity != null) {
            Intent intent = new Intent(activity, (Class<?>) LoginActivity.class);
            intent.putExtra("LoginControllerViewModellaunchScenario", "LoginControllerViewModelLogin");
            intent.putExtra("comingFrom", str);
            intent.putExtra("enforce_login", z);
            activity.startActivity(intent);
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        int i2 = this.f60166a;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        int i2 = this.f60166a;
    }

    public /* synthetic */ b(int i2) {
        this.f60166a = i2;
    }

    private final void A() {
    }

    private final void B() {
    }

    private final void C() {
    }

    private final void D() {
    }

    private final void E() {
    }

    private final void F() {
    }

    private final void G() {
    }

    private final void H() {
    }

    private final void I() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void i() {
    }

    private final void k() {
    }

    private final void l() {
    }

    private final void m() {
    }

    private final void n() {
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }

    private final void r() {
    }

    private final void t() {
    }

    private final void v() {
    }

    private final void w() {
    }

    private final void x() {
    }

    private final void y() {
    }

    private final void z() {
    }

    @Override // com.google.android.gms.maps.a
    public void h() {
    }

    @Override // com.google.android.gms.maps.a
    public void onCancel() {
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) {
    }
}
