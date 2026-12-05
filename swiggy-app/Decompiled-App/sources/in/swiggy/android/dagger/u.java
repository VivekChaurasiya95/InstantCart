package in.swiggy.android.dagger;

import android.app.Application;
import android.content.SharedPreferences;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40350a;
    public final w1 b;

    public /* synthetic */ u(w1 w1Var, int i2) {
        this.f40350a = i2;
        this.b = w1Var;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f40350a;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                return new in.swiggy.android.track.addressUpdate.handlers.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 1:
                return new in.swiggy.android.track.addressUpdate.handlers.e((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 2:
                return new in.swiggy.android.track.addressUpdate.handlers.e((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 3:
                return new in.swiggy.android.feature.menuv2.viewmodel.g((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 4:
                return new in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.c((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 5:
                return new in.swiggy.android.feature.vegmode.u((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (IFeatureFlags) w1Var.f40463h.get(), w1Var.j0());
            case 6:
                return new in.swiggy.android.feature.menuv2.viewmodel.g((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 7:
                return new in.swiggy.android.feature.vegmode.u((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (IFeatureFlags) w1Var.f40463h.get(), w1Var.j0());
            case 8:
                Application application = (Application) w1Var.f40460e.f27364a;
                in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
                return new in.swiggy.android.dosplitbill.data.repository.a(application);
            case 9:
                return new in.swiggy.android.feature.address.dormantNudges.d((in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get());
            case 10:
                return new in.swiggy.android.feature.appUpdate.f((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 11:
                return new in.swiggy.android.feature.appUpdate.f((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 12:
                return new in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.c((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 13:
                return new in.swiggy.android.feature.menuv2.viewmodel.g((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 14:
                return new in.swiggy.android.feature.vegmode.u((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (IFeatureFlags) w1Var.f40463h.get(), w1Var.j0());
            case 15:
                return new in.swiggy.android.feature.vegmode.u((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (IFeatureFlags) w1Var.f40463h.get(), w1Var.j0());
            case 16:
                return new in.swiggy.android.feature.menuv2.viewmodel.g((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 17:
                return new in.swiggy.android.mvvm.viewmodels.s((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mndutils.b) w1Var.n7.get());
            case 18:
                return new in.swiggy.android.mvvm.viewmodels.u((in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.menupage.subpages.badgeinfo.viewmodel.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 20:
                return new in.swiggy.android.menupage.subpages.badgeinfo.viewmodel.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 21:
                return new in.swiggy.android.feature.menuv2.viewmodel.g((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 22:
                return new in.swiggy.android.imOverlay.multivariant.viewmodel.h((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get());
            case 23:
                return new in.swiggy.android.track.remindNudge.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 24:
                return new in.swiggy.android.feature.vegmode.u((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (IFeatureFlags) w1Var.f40463h.get(), w1Var.j0());
            case 25:
                return new in.swiggy.android.imshoppinglist.viewmodels.c((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 26:
                return new in.swiggy.android.feature.address.smartNudges.c((in.swiggy.android.nudgeFramework.d) w1Var.H3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new in.swiggy.android.commonapp.navigator.d(27), (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.track.addressUpdate.handlers.e((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            default:
                return new in.swiggy.android.track.relay.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        }
    }
}
