package in.swiggy.android.feature.homevideopopup.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.r;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commonapp.databinding.w1;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.homevideopopup.model.VideoEndReason;
import in.swiggy.android.tejas.feature.home.model.pageconfig.VideoPopupType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49169a;
    public final /* synthetic */ FloatingVideoFragment b;

    public /* synthetic */ c(FloatingVideoFragment floatingVideoFragment, int i2) {
        this.f49169a = i2;
        this.b = floatingVideoFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f49169a;
        FloatingVideoFragment floatingVideoFragment = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.instamart.utils.g gVar = floatingVideoFragment.c0;
                if (gVar == null) {
                    Intrinsics.l("videoPopupUtils");
                    throw null;
                }
                boolean z = gVar.f54196c;
                if (floatingVideoFragment.isVisible() && z) {
                    floatingVideoFragment.N1();
                    r rVar = floatingVideoFragment.P;
                    if (rVar == null) {
                        Intrinsics.l("player");
                        throw null;
                    }
                    rVar.v(true);
                    ConstraintLayout constraintLayout = ((w1) floatingVideoFragment.t1()).G;
                    constraintLayout.getClass();
                    androidx.work.impl.utils.a.q(constraintLayout, false);
                    ((w1) floatingVideoFragment.t1()).G.bringToFront();
                }
                return Unit.f87273a;
            case 1:
                dagger.a aVar = floatingVideoFragment.C0;
                if (aVar != null) {
                    return com.airbnb.lottie.compose.a.i("true", ((IFeatureFlags) aVar.get()).getValue("enable_floating_video_dynamic_height_calculation"), false);
                }
                Intrinsics.l("featureFlags");
                throw null;
            case 2:
                in.swiggy.android.repositories.interfaces.b bVar = floatingVideoFragment.A0;
                if (bVar != null) {
                    return Long.valueOf(com.facebook.appevents.j.U(4000L, ((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("popup_video_loading_timeout", "4000")));
                }
                Intrinsics.l("xpExperimentContext");
                throw null;
            case 3:
                in.swiggy.android.repositories.interfaces.b bVar2 = floatingVideoFragment.A0;
                if (bVar2 != null) {
                    return Integer.valueOf(com.facebook.appevents.j.S(2, ((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("video_auto_dismiss_threshold", APIConstants.AUTH_OUTSIDE_PAYU)));
                }
                Intrinsics.l("xpExperimentContext");
                throw null;
            case 4:
                in.swiggy.android.tejas.feature.home.model.pageconfig.h hVar = floatingVideoFragment.Y1;
                return Boolean.valueOf((hVar != null ? hVar.d() : null) == VideoPopupType.VIDEO_POPUP_TYPE_AD);
            case 5:
                dagger.a aVar2 = floatingVideoFragment.R;
                if (aVar2 == null) {
                    Intrinsics.l("webConstants");
                    throw null;
                }
                Object obj = aVar2.get();
                obj.getClass();
                in.swiggy.android.commoninterfaces.l lVar = (in.swiggy.android.commoninterfaces.l) obj;
                AppCompatActivity appCompatActivityO = in.swiggy.android.widget.list.expandable.cta.di.a.O(floatingVideoFragment);
                dagger.a aVar3 = floatingVideoFragment.S;
                if (aVar3 != null) {
                    return new in.swiggy.android.fragmentservices.interfaces.a(lVar, appCompatActivityO, (in.swiggy.android.deeplink.c) aVar3.get(), floatingVideoFragment.F1(), "Floating", null, null, 96);
                }
                Intrinsics.l("deepLinkHandler");
                throw null;
            case 6:
                in.swiggy.android.fragmentservices.interfaces.a aVar4 = (in.swiggy.android.fragmentservices.interfaces.a) floatingVideoFragment.n2.getF87262a();
                if (aVar4 != null) {
                    return new in.swiggy.android.feature.home.viewmodel.delegates.a(aVar4);
                }
                return null;
            default:
                floatingVideoFragment.z1(false, VideoEndReason.CTA_CLICK);
                return Unit.f87273a;
        }
    }
}
