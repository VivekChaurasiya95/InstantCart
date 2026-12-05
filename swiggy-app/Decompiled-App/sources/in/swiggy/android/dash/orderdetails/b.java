package in.swiggy.android.dash.orderdetails;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.g;
import androidx.work.t;
import androidx.work.u;
import com.bumptech.glide.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dash.backgroundjobs.RefundFeedbackWorker;
import in.swiggy.android.dash.l;
import in.swiggy.android.dash.orderdetails.refund.RefundCustomDialogFragment;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentActivity f40839a;
    public final IFeatureFlags b;

    public b(FragmentActivity fragmentActivity, IFeatureFlags iFeatureFlags) {
        fragmentActivity.getClass();
        iFeatureFlags.getClass();
        this.f40839a = fragmentActivity;
        this.b = iFeatureFlags;
    }

    public final void a(String str) {
        FragmentActivity fragmentActivity = this.f40839a;
        Object systemService = fragmentActivity.getSystemService("clipboard");
        systemService.getClass();
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(null, str));
        in.swiggy.android.orderdetails.utils.b.a0(fragmentActivity, fragmentActivity.getString(l.rrn_copied_clipboard), 0);
    }

    public final void b(String str) {
        RefundCustomDialogFragment refundCustomDialogFragment = new RefundCustomDialogFragment();
        Bundle bundle = new Bundle();
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "mode", 2);
        bundle.putString("rrn", str);
        refundCustomDialogFragment.setArguments(bundle);
        in.swiggy.android.dodineoutwidgets.di.a.M(refundCustomDialogFragment, this.f40839a.getSupportFragmentManager(), "RefundClickDelegate", false);
    }

    public final void c(in.swiggy.android.tejas.feature.order.refund.api.a aVar) {
        FragmentActivity fragmentActivity = this.f40839a;
        fragmentActivity.getClass();
        IFeatureFlags iFeatureFlags = this.b;
        iFeatureFlags.getClass();
        Context applicationContext = fragmentActivity.getApplicationContext();
        applicationContext.getClass();
        Object objY = m.y(applicationContext, m.o0(iFeatureFlags));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request", m.t().c(aVar));
        g gVar = new g(linkedHashMap);
        e.V(gVar);
        NetworkType networkType = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        NetworkType networkType2 = NetworkType.CONNECTED;
        androidx.work.e eVar = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
        t tVar = new t(RefundFeedbackWorker.class);
        tVar.f12388c.f12662j = eVar;
        tVar.f12388c.f12657e = gVar;
        m.m(objY, "RefundFeedbackWorker", ExistingWorkPolicy.APPEND, (u) tVar.b());
    }

    public final void d() {
        RefundCustomDialogFragment refundCustomDialogFragment = new RefundCustomDialogFragment();
        Bundle bundle = new Bundle();
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "mode", 1);
        bundle.putString("rrn", null);
        refundCustomDialogFragment.setArguments(bundle);
        in.swiggy.android.dodineoutwidgets.di.a.M(refundCustomDialogFragment, this.f40839a.getSupportFragmentManager(), "RefundClickDelegate", false);
    }
}
