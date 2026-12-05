package in.swiggy.android.fragments;

import android.net.Uri;
import androidx.activity.d0;
import androidx.appcompat.app.v;
import androidx.compose.ui.node.h0;
import androidx.compose.ui.semantics.b0;
import androidx.work.impl.model.z;
import com.google.mlkit.genai.common.GenAiException;
import defpackage.w;
import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingRoute;
import in.swiggy.android.compose.screen.host.h2;
import in.swiggy.android.fragments.combinedinventory.OfferAlertDialogFragment;
import in.swiggy.android.fragments.scenesOnboarding.ScenesOnboardingDialogFragment;
import in.swiggy.android.imCart.data.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51430a;

    public /* synthetic */ j(int i2) {
        this.f51430a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f51430a) {
            case 0:
                ((Boolean) obj).getClass();
                int i2 = SearchFragment.y2;
                return Unit.f87273a;
            case 1:
                in.swiggy.android.commonapp.navigator.a aVar = OfferAlertDialogFragment.c2;
                in.swiggy.android.commons.rxjava.d.f31917a.onNext(new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.dialog.a());
                return Unit.f87273a;
            case 2:
                return Boolean.valueOf(((in.swiggy.android.mvvm.base.a) obj) instanceof in.swiggy.android.instamart_widgets.pdp.offerpanel.j);
            case 3:
                return Boolean.valueOf(!(((in.swiggy.android.mvvm.base.a) obj) instanceof in.swiggy.android.instamart_widgets.pdp.productdetailscta.a));
            case 4:
                return Boolean.valueOf(((in.swiggy.android.mvvm.base.a) obj) instanceof in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.a);
            case 5:
                in.swiggy.android.commonapp.navigator.d dVar = ScenesOnboardingDialogFragment.A0;
                ((d0) obj).getClass();
                return Unit.f87273a;
            case 6:
                return Unit.f87273a;
            case 7:
                String str = (String) obj;
                str.getClass();
                return str;
            case 8:
                kotlinx.serialization.json.g gVar = (kotlinx.serialization.json.g) obj;
                gVar.getClass();
                gVar.f88615c = true;
                return Unit.f87273a;
            case 9:
                ((Float) obj).floatValue();
                return Unit.f87273a;
            case 10:
                return Unit.f87273a;
            case 11:
                ((Float) obj).floatValue();
                return Unit.f87273a;
            case 12:
                ((Integer) obj).intValue();
                return Unit.f87273a;
            case 13:
                h0 h0Var = (h0) obj;
                h0Var.getClass();
                androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
                float fV0 = h0Var.v0(13.0f) + Float.intBitsToFloat((int) (bVar.h() & 4294967295L));
                float fIntBitsToFloat = Float.intBitsToFloat((int) (bVar.h() >> 32));
                z zVar = bVar.b;
                long jY = zVar.y();
                zVar.k().save();
                try {
                    ((v) zVar.b).g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat, fV0, 1);
                    h0Var.a();
                    return Unit.f87273a;
                } finally {
                    w.C(zVar, jY);
                }
            case 14:
                l lVar = (l) obj;
                lVar.getClass();
                return Boolean.valueOf(lVar.f52275d && !Intrinsics.e(lVar.o, "BxGy"));
            case 15:
                in.swiggy.android.instamart_base.store.l lVar2 = (in.swiggy.android.instamart_base.store.l) obj;
                lVar2.getClass();
                return lVar2.f54244a;
            case 16:
                return Boolean.valueOf(((in.swiggy.android.mvvm.base.a) obj) instanceof in.swiggy.android.instamart_widgets.pdp.offerpanel.j);
            case 17:
                return Boolean.valueOf(!(((in.swiggy.android.mvvm.base.a) obj) instanceof in.swiggy.android.instamart_widgets.pdp.productdetailscta.a));
            case 18:
                return Boolean.valueOf(((in.swiggy.android.mvvm.base.a) obj) instanceof in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.a);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                String str2 = (String) obj;
                str2.getClass();
                String strEncode = Uri.encode(str2);
                strEncode.getClass();
                return strEncode;
            case 20:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 21:
                return Boolean.valueOf(((in.swiggy.android.mvvm.base.a) obj) instanceof in.swiggy.android.pagination.viewmodels.g);
            case 22:
                return Boolean.valueOf(((in.swiggy.android.mvvm.base.a) obj) instanceof in.swiggy.android.pagination.viewmodels.f);
            case 23:
                return Boolean.valueOf(((in.swiggy.android.mvvm.base.a) obj) instanceof in.swiggy.android.pagination.viewmodels.g);
            case 24:
                in.swiggy.android.commons.utils.w.l("SearchQueryViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 25:
                return Unit.f87273a;
            case 26:
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 28:
                InstamartDiscoveryLandingRoute instamartDiscoveryLandingRoute = (InstamartDiscoveryLandingRoute) obj;
                instamartDiscoveryLandingRoute.getClass();
                return instamartDiscoveryLandingRoute.f33952c;
            default:
                InstamartDiscoveryLandingRoute instamartDiscoveryLandingRoute2 = (InstamartDiscoveryLandingRoute) obj;
                instamartDiscoveryLandingRoute2.getClass();
                return h2.a(instamartDiscoveryLandingRoute2);
        }
    }
}
