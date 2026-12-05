package in.swiggy.android.imOverlay.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.q1;
import com.facebook.appevents.internal.e;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.deeplink.interfaces.f;
import in.swiggy.android.imOverlay.viewmodels.g;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.interfaces.h;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0001\bB\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lin/swiggy/android/imOverlay/ui/MiniOverlayFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/imOverlay/viewmodels/g;", "Lin/swiggy/android/imOverlay/databinding/b;", "Lin/swiggy/android/deeplink/interfaces/f;", "Lin/swiggy/android/listingkit/interfaces/h;", "<init>", "()V", "org/slf4j/helpers/g", "instamart-overlay"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MiniOverlayFragment extends BaseBottomSheetDialogFragment<g, in.swiggy.android.imOverlay.databinding.b> implements f, h {
    public static final /* synthetic */ int b2 = 0;
    public boolean Z1;
    public final Lazy a2;

    public MiniOverlayFragment() {
        super(in.swiggy.android.imOverlay.f.fragment_mini_overlay, q.a(g.class));
        this.a2 = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 10));
    }

    @Override // in.swiggy.android.deeplink.interfaces.f
    public final String h0() {
        return "instamart";
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Object obj;
        String string;
        String str;
        HashMap map;
        InstamartProduct item;
        context.getClass();
        super.onAttach(context);
        Bundle arguments = getArguments();
        this.Z1 = arguments != null ? arguments.getBoolean("dismissWithActivity", false) : false;
        g gVar = (g) E1();
        Bundle arguments2 = getArguments();
        gVar.getClass();
        if (arguments2 != null) {
            try {
                obj = arguments2.get("parentWidgetData");
            } catch (Throwable th) {
                w.k(th);
            }
        } else {
            obj = null;
        }
        HashMap map2 = obj instanceof HashMap ? (HashMap) obj : null;
        gVar.w = map2;
        gVar.w = gVar.T3(map2);
        Object obj2 = arguments2 != null ? arguments2.get("parentData") : null;
        gVar.x = obj2 instanceof ArrayList ? (ArrayList) obj2 : null;
        Object obj3 = arguments2 != null ? arguments2.get("KEY_PRODUCT") : null;
        IMProductWithAnalytics iMProductWithAnalytics = obj3 instanceof IMProductWithAnalytics ? (IMProductWithAnalytics) obj3 : null;
        gVar.z = iMProductWithAnalytics;
        if (iMProductWithAnalytics == null || (item = iMProductWithAnalytics.getItem()) == null || (string = item.getProductId()) == null) {
            string = arguments2 != null ? arguments2.getString("product_id") : null;
        }
        gVar.A = string;
        gVar.B = arguments2 != null ? arguments2.getString("spinId") : null;
        ArrayList arrayList = gVar.x;
        if (arrayList == null || (map = (HashMap) CollectionsKt.firstOrNull(arrayList)) == null || (str = (String) map.get("itemType")) == null) {
            str = "SLASHED_DEAL";
        }
        gVar.y = str;
        String string2 = arguments2 != null ? arguments2.getString("orignal_deeplink") : null;
        if (string2 != null && string2.length() != 0) {
            gVar.p0 = string2;
        }
        g gVar2 = (g) E1();
        IMProductWithAnalytics iMProductWithAnalytics2 = gVar2.z;
        if (iMProductWithAnalytics2 == null) {
            g.Z3(gVar2, 3);
            return;
        }
        gVar2.Y3(iMProductWithAnalytics2);
        gVar2.b4();
        gVar2.Z.a(new l(in.swiggy.android.imOverlay.action.a.f52517a));
    }

    @Override // in.swiggy.android.listingkit.interfaces.h
    public final boolean onBackPress() {
        q1 q1VarBeginTransaction = getParentFragmentManager().beginTransaction();
        q1VarBeginTransaction.i(this);
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        return true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        String itemId;
        String strC;
        FragmentActivity activity;
        ((g) E1()).releasePlayer();
        g gVar = (g) E1();
        Variation variation = gVar.E;
        if (variation == null || (itemId = variation.getItemId()) == null) {
            itemId = "";
        }
        try {
            Pair pair = new Pair("itemId", itemId);
            Object obj = gVar.X3().get();
            obj.getClass();
            StoreType storeType = StoreType.PRIMARY;
            String strF = ((k) obj).f(storeType);
            if (strF == null) {
                strF = gVar.W3(storeType);
            }
            Pair pair2 = new Pair("storeId", strF);
            k kVar = (k) gVar.X3().get();
            StoreType storeType2 = StoreType.SECONDARY;
            String strF2 = kVar.f(storeType2);
            if (strF2 == null) {
                strF2 = gVar.W3(storeType2);
            }
            strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.i(pair, pair2, new Pair("secondaryStoreId", strF2), new Pair("itemType", gVar.y)));
        } catch (Exception e2) {
            w.g(e2.getMessage());
            strC = null;
        }
        String str = strC;
        HashMap map = new HashMap();
        ArrayList arrayList = gVar.x;
        if (arrayList != null) {
            x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList, map, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
        }
        map.put("bl", "IM");
        in.swiggy.android.analytics.gtm.c cVarS = ((in.swiggy.android.analytics.interfaces.a) gVar.V3().get()).s("item-description-instamart", "click-go-back", "-", 9999, str, map);
        if (cVarS != null) {
            ((in.swiggy.android.analytics.interfaces.a) gVar.V3().get()).d(cVarS);
        }
        if (this.Z1 && (activity = getActivity()) != null) {
            activity.finish();
        }
        super.onDestroyView();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((g) E1()).k3().d();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        e.E(requireContext(), view);
        View viewFindViewById = view.findViewById(in.swiggy.android.dls.k.close_halfcard);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        Lazy lazy = this.a2;
        g gVar = ((in.swiggy.android.imOverlay.navigations.a) lazy.getF87262a()).b;
        gVar.H.f(true);
        gVar.I.f(false);
        ((in.swiggy.android.imOverlay.navigations.a) lazy.getF87262a()).a();
    }
}
