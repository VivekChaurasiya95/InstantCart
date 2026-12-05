package in.swiggy.android.imPdp.viewmodels;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import in.swiggy.android.widget.commons.mediapolicy.VideoAutoplayPolicyFeatureConfig$Surface;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52860a;
    public final /* synthetic */ h b;

    public /* synthetic */ f(h hVar, int i2) {
        this.f52860a = i2;
        this.b = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0048  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        char c2;
        boolean z;
        int i2 = this.f52860a;
        int i3 = 0;
        h hVar = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.imPdp.clicknavigation.b) hVar.Z3().get()).f52738a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.instamart.pdp.c.f54031a));
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(hVar), null, null, new IMPdpFragmentViewModel$subscribeForLocationChange$1(hVar, null), 3);
                return Unit.f87273a;
            case 1:
                return new e0(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(hVar.X3()).a(VideoAutoplayPolicyFeatureConfig$Surface.IM_PDP)), hVar.g4());
            case 2:
                return Integer.valueOf(((Number) hVar.c1.getF87262a()).intValue() > 0 ? 0 : 1);
            case 3:
                return kotlinx.coroutines.flow.i.r(hVar.a4().A());
            case 4:
                return kotlinx.coroutines.flow.i.r(hVar.a4().t());
            case 5:
                return kotlinx.coroutines.flow.i.r(hVar.a4().O());
            case 6:
                return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(hVar.X3()).f69592a);
            case 7:
                hVar.k4();
                return Unit.f87273a;
            case 8:
                dagger.a aVar = hVar.B;
                if (aVar == null) {
                    Intrinsics.l("clickActionNavigationService");
                    throw null;
                }
                Object obj = aVar.get();
                obj.getClass();
                ((in.swiggy.android.mndutils.interfaces.p) obj).q("store-item-view-instamart", false);
                return Unit.f87273a;
            case 9:
                ((h1) hVar.b4().get()).f(ViewModelKt.getViewModelScope(hVar));
                in.swiggy.android.imCart.crouton.f fVarA = ((h1) hVar.b4().get()).a();
                fVarA.t.n = false;
                return fVarA;
            case 10:
                in.swiggy.android.viewmodelfactoryutils.error.j jVar = new in.swiggy.android.viewmodelfactoryutils.error.j(in.swiggy.android.commonsui.ui.h.connection_error, "", new f(hVar, i3), new f(hVar, 7), new f(hVar, 8));
                dagger.a aVar2 = hVar.L;
                if (aVar2 != null) {
                    ((dagger.b) aVar2.get()).injectMembers(jVar);
                    return jVar;
                }
                Intrinsics.l("instamartErrorVmFactoryMembersInjector");
                throw null;
            case 11:
                return Integer.valueOf(com.facebook.appevents.j.S(com.facebook.appevents.j.S(-1, LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT), hVar.X3().getValue("im_pdp_prefetch_count")));
            case 12:
                IFeatureFlags iFeatureFlagsX3 = hVar.X3();
                String value = iFeatureFlagsX3.getValue("pdp_revamp_revamp_layout_id");
                return Boolean.valueOf(Intrinsics.e(value, iFeatureFlagsX3.getValue("pdp_revamp_enabled")) && value != null && value.length() > 0);
            case 13:
                return Boolean.valueOf(com.facebook.appevents.j.O(hVar.X3().getValue("android_im_pdp_single_recycler_view"), true));
            case 14:
                boolean zBooleanValue = ((Boolean) hVar.A0.getF87262a()).booleanValue();
                Lazy lazy = in.swiggy.android.imPdp.e.f52744a;
                return p0.e(new Pair(u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.imPdp.n.im_pdp_item_layout)), new Pair(w.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, zBooleanValue ? in.swiggy.android.imPdp.n.im_pdp_item_layout_v2_single_rv : in.swiggy.android.imPdp.n.im_pdp_item_layout_v2)), new Pair(c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.imPdp.n.im_pdp_footer_item)));
            default:
                if (!hVar.T) {
                    in.swiggy.android.commons.utils.contextservice.c cVarU3 = hVar.U3();
                    if (com.facebook.appevents.j.O(hVar.X3().getValue("android_im_large_screen_revamp"), true)) {
                        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVarU3;
                        float fT = bVar.t();
                        if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            z = false;
                        } else {
                            in.swiggy.android.commons.utils.j jVar2 = bVar.b;
                            z = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar2.d(), jVar2.c()) / fT));
                        }
                        c2 = z ? (char) 1 : (char) 0;
                    }
                    if (c2 != 0) {
                        float fD = ((in.swiggy.android.commons.utils.contextservice.b) hVar.U3()).b.d();
                        i3 = (int) ((fD - (fD / 1.6f)) / 2.0f);
                    }
                }
                return Integer.valueOf(i3);
        }
    }
}
