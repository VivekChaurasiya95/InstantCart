package in.swiggy.android.track.v4.fragment;

import android.view.View;
import android.view.ViewStub;
import in.swiggy.android.mndutils.navigation.f2;
import in.swiggy.android.mndutils.navigation.k3;
import in.swiggy.android.mndutils.navigation.r0;
import in.swiggy.android.mndutils.navigation.u4;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.track.v4.viewmodels.p;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66838a;
    public final /* synthetic */ TrackOrderFragmentV4 b;

    public /* synthetic */ i(TrackOrderFragmentV4 trackOrderFragmentV4, int i2) {
        this.f66838a = i2;
        this.b = trackOrderFragmentV4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewStub viewStub;
        ViewStub viewStub2;
        OrderTrackingStatusCardView orderTrackingStatusCardView;
        ViewStub viewStub3;
        String screenName;
        int i2 = this.f66838a;
        TrackOrderFragmentV4 trackOrderFragmentV4 = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                int i3 = TrackOrderFragmentV4.i2;
                androidx.compose.runtime.internal.b bVar = ((in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1()).x;
                bVar.getClass();
                if (!bVar.m() && bool.booleanValue() && (viewStub = (ViewStub) bVar.f6552a) != null) {
                    viewStub.inflate();
                }
                return Unit.f87273a;
            case 1:
                Boolean bool2 = (Boolean) obj;
                int i4 = TrackOrderFragmentV4.i2;
                androidx.compose.runtime.internal.b bVar2 = ((in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1()).z;
                bVar2.getClass();
                if (bVar2.m()) {
                    ((View) bVar2.f6553c).setVisibility(bool2.booleanValue() ? 0 : 8);
                } else if (bool2.booleanValue() && (viewStub2 = (ViewStub) bVar2.f6552a) != null) {
                    viewStub2.inflate();
                }
                return Unit.f87273a;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i5 = TrackOrderFragmentV4.i2;
                if (zBooleanValue) {
                    ((p) trackOrderFragmentV4.u1()).K4();
                }
                return Unit.f87273a;
            case 3:
                int i6 = TrackOrderFragmentV4.i2;
                p pVar = (p) trackOrderFragmentV4.u1();
                u1 u1Var = pVar.z2;
                if (u1Var != null && u1Var.a()) {
                    pVar.S4(false);
                }
                return Unit.f87273a;
            case 4:
                WeakReference weakReference = (WeakReference) obj;
                int i7 = TrackOrderFragmentV4.i2;
                weakReference.getClass();
                if (((p) trackOrderFragmentV4.u1()).K2.f66480g) {
                    if (((p) trackOrderFragmentV4.u1()).K2.c() && (orderTrackingStatusCardView = (OrderTrackingStatusCardView) weakReference.get()) != null) {
                        trackOrderFragmentV4.D1().j(orderTrackingStatusCardView);
                    }
                    dagger.a aVar = trackOrderFragmentV4.x1;
                    if (aVar == null) {
                        Intrinsics.l("trackImmersiveAdsService");
                        throw null;
                    }
                    ((in.swiggy.android.track.v4.service.l) ((in.swiggy.android.track.v4.service.interfaces.a) aVar.get())).r(weakReference);
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                int i8 = TrackOrderFragmentV4.i2;
                jVar.getClass();
                ((p) trackOrderFragmentV4.u1()).x4(jVar);
                return Unit.f87273a;
            case 6:
                Boolean bool3 = (Boolean) obj;
                int i9 = TrackOrderFragmentV4.i2;
                androidx.compose.runtime.internal.b bVar3 = ((in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1()).A;
                bVar3.getClass();
                if (bVar3.m()) {
                    ((View) bVar3.f6553c).setVisibility(bool3.booleanValue() ? 0 : 8);
                } else if (bool3.booleanValue() && (viewStub3 = (ViewStub) bVar3.f6552a) != null) {
                    viewStub3.inflate();
                }
                return Unit.f87273a;
            case 7:
                u4 u4Var = (u4) obj;
                int i10 = TrackOrderFragmentV4.i2;
                u4Var.getClass();
                if (u4Var instanceof r0) {
                    trackOrderFragmentV4.C1().a(((r0) u4Var).f57366a, null, null);
                } else if (u4Var instanceof k3) {
                    IMProductWithAnalytics iMProductWithAnalytics = ((k3) u4Var).f57314a;
                    trackOrderFragmentV4.C1().a(in.swiggy.android.instamart.deeplink.b.d(null, iMProductWithAnalytics.getItem().getProductId(), iMProductWithAnalytics.getFrontSpinId(), iMProductWithAnalytics.getItem().getParentProductId(), false), null, null);
                } else if (u4Var instanceof f2) {
                    f2 f2Var = (f2) u4Var;
                    IMProductWithAnalytics iMProductWithAnalytics2 = f2Var.f57267a;
                    String productId = iMProductWithAnalytics2.getItem().getProductId();
                    String str = f2Var.b;
                    String parentProductId = iMProductWithAnalytics2.getItem().getParentProductId();
                    AnalyticsData analyticsData = iMProductWithAnalytics2.getAnalyticsData();
                    if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                        screenName = "im_track_v4";
                    }
                    productId.getClass();
                    StringBuilder sb = new StringBuilder();
                    sb.append("swiggy://miniOverlay?screen_type=mini-overlay");
                    com.facebook.appevents.j.i(sb, "variants", "pageId");
                    com.facebook.appevents.j.i(sb, productId, "product_id");
                    com.facebook.appevents.j.i(sb, str, "spinId");
                    com.facebook.appevents.j.i(sb, parentProductId, "parentProductId");
                    com.facebook.appevents.j.i(sb, screenName, "screen_name");
                    trackOrderFragmentV4.C1().a(sb.toString(), null, null);
                }
                return Unit.f87273a;
            default:
                WeakReference weakReference2 = (WeakReference) obj;
                int i11 = TrackOrderFragmentV4.i2;
                weakReference2.getClass();
                trackOrderFragmentV4.A1(weakReference2);
                trackOrderFragmentV4.H1();
                return Unit.f87273a;
        }
    }
}
