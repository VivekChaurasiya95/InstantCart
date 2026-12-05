package in.swiggy.android.accounts.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.CommonAppApplication;
import java.util.Optional;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29730a;
    public final /* synthetic */ m b;

    public /* synthetic */ j(m mVar, int i2) {
        this.f29730a = i2;
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.commonapp.navigator.f fVar;
        String string;
        String strD;
        int i2 = this.f29730a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                mVar.f5();
                return Unit.f87273a;
            case 1:
                in.swiggy.android.accounts.fragmentservices.impl.f fVar2 = (in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D;
                fVar2.H();
                AppCompatActivity appCompatActivityA0 = fVar2.f29601l.a0();
                appCompatActivityA0.getClass();
                Context applicationContext = appCompatActivityA0.getApplicationContext();
                CommonAppApplication commonAppApplication = applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null;
                if (commonAppApplication != null) {
                    Optional optionalA = ((in.swiggy.android.commonapp.navigator.b) commonAppApplication.l().get()).a();
                    Optional optional = optionalA.isPresent() ? optionalA : null;
                    if (optional != null && (fVar = (in.swiggy.android.commonapp.navigator.f) optional.get()) != null) {
                        in.swiggy.android.listingkit.e.J(fVar.f31360c, fVar.f31361d, fVar.b, appCompatActivityA0, CLConstants.LABEL_ACCOUNT);
                    }
                }
                return Unit.f87273a;
            case 2:
                mVar.g5();
                return Unit.f87273a;
            case 3:
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j2 = mVar.t3;
                if (j2 == 0 || jCurrentTimeMillis - j2 > UIConstant.DOUBLE_CLICK_TIME_INTERVAL) {
                    mVar.t3 = jCurrentTimeMillis;
                }
                String str = in.swiggy.android.apputils.x.f30426a;
                ((in.swiggy.android.dependencyconfig.d) mVar.J).f41467a.getClass();
                return Unit.f87273a;
            case 4:
                if (((in.swiggy.android.dependencyconfig.d) mVar.J).f()) {
                    in.swiggy.android.accounts.fragmentservices.impl.f fVar3 = (in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D;
                    fVar3.H();
                    fVar3.f29601l.getContext().getClass();
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.android.analytics.interfaces.a aVar = mVar.O;
                aVar.d(aVar.g(mVar.B, "click-order-food-on-train", "-", "-"));
                in.swiggy.android.accounts.fragmentservices.interfaces.a aVar2 = mVar.D;
                String value = mVar.N.getValue("irctc_pnr_deeplink");
                if (value == null) {
                    value = "swiggy://webviewV2?pushScreen=true&isIrctcPnrFlow=true&webview_url=https%3A%2F%2Fwebviews.swiggy.com%2Fportal-static-page%2Firctc_pnr_search%2F%3Fcustom_back%3Dtrue%26source%3Dorganic%26widgetId%3Daccount_section%26medium%3Dappaccount";
                }
                ((in.swiggy.android.accounts.fragmentservices.impl.f) aVar2).Y(value);
                return Unit.f87273a;
            case 6:
                mVar.f5();
                return Unit.f87273a;
            case 7:
                mVar.g5();
                return Unit.f87273a;
            default:
                in.swiggy.android.accounts.fragmentservices.impl.f fVar4 = (in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D;
                in.swiggy.android.mvvm.services.m mVar2 = fVar4.f29601l;
                if (((in.swiggy.android.repositories.saveablecontexts.f) fVar4.R()).T()) {
                    dagger.a aVar3 = fVar4.f55590j;
                    if (aVar3 == null) {
                        Intrinsics.l("userDetailsUseCase");
                        throw null;
                    }
                    string = ((in.swiggy.android.dataencryption.userdetails.g) aVar3.get()).e();
                    dagger.a aVar4 = fVar4.f55590j;
                    if (aVar4 == null) {
                        Intrinsics.l("userDetailsUseCase");
                        throw null;
                    }
                    strD = ((in.swiggy.android.dataencryption.userdetails.g) aVar4.get()).d();
                } else {
                    string = fVar4.S().getString(in.swiggy.android.accounts.h.anonymous);
                    strD = string;
                }
                in.swiggy.android.commoninterfaces.d dVar = fVar4.y;
                if (dVar == null) {
                    Intrinsics.l("buildConfigDataProvider");
                    throw null;
                }
                if (dVar == null) {
                    Intrinsics.l("buildConfigDataProvider");
                    throw null;
                }
                String string2 = mVar2.getContext().getString(in.swiggy.android.accounts.h.settings_version, 1895, "4.122.0");
                string2.getClass();
                String strO = androidx.camera.camera2.internal.l.o(fVar4.S().getString(in.swiggy.android.accounts.h.uritext_mail_sub), Uri.encode(fVar4.S().getString(in.swiggy.android.accounts.h.feedback_from) + string));
                if (Intrinsics.e(fVar4.G().getString("email_feedback_autofill", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true")) {
                    strO = defpackage.w.m(strO, fVar4.S().getString(in.swiggy.android.accounts.h.body), Uri.encode(fVar4.S().getString(in.swiggy.android.accounts.h.swiggy_android) + string2 + fVar4.S().getString(in.swiggy.android.accounts.h.device) + Build.MODEL + fVar4.S().getString(in.swiggy.android.accounts.h.android_version) + Build.VERSION.RELEASE + fVar4.S().getString(in.swiggy.android.accounts.h.user) + strD));
                }
                Uri uri = Uri.parse(strO);
                Intent intent = new Intent("android.intent.action.SENDTO");
                intent.setData(uri);
                mVar2.q0(Intent.createChooser(intent, "Send email"));
                return Unit.f87273a;
        }
    }
}
