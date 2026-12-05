package in.swiggy.android.track.v4.service;

import android.content.Intent;
import android.content.SharedPreferences;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.addressUpdate.handlers.APIFailureCase;
import in.swiggy.android.track.addressUpdate.handlers.AddressChangeDeclineBottomFragment;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.payment.behaviour.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackOrderActivity f67141a;
    public final in.swiggy.android.navigation.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f67142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f67143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f67144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.track.v4.repository.e f67145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.l f67146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f67147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.track.services.a f67148i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f67149j;

    public d(TrackOrderActivity trackOrderActivity, in.swiggy.android.navigation.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.mvvm.services.k kVar, IFeatureFlags iFeatureFlags, in.swiggy.android.track.v4.repository.e eVar, in.swiggy.android.commoninterfaces.l lVar, in.swiggy.android.commons.utils.a aVar2) {
        trackOrderActivity.getClass();
        aVar.getClass();
        sharedPreferences.getClass();
        kVar.getClass();
        iFeatureFlags.getClass();
        eVar.getClass();
        lVar.getClass();
        aVar2.getClass();
        this.f67141a = trackOrderActivity;
        this.b = aVar;
        this.f67142c = sharedPreferences;
        this.f67143d = kVar;
        this.f67144e = iFeatureFlags;
        this.f67145f = eVar;
        this.f67146g = lVar;
        this.f67147h = aVar2;
        this.f67149j = "track_v4";
    }

    public final void a(EdmRatingType edmRatingType, int i2, String str) {
        String name;
        boolean zO = com.facebook.appevents.j.O(this.f67142c.getString("android_track_delivery_rating_rate_all_flag", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
        String str2 = this.f67145f.f66964a;
        in.swiggy.android.navigation.a aVar = this.b;
        aVar.getClass();
        TrackOrderActivity trackOrderActivity = this.f67141a;
        trackOrderActivity.getClass();
        str2.getClass();
        in.swiggy.android.feature.rating.b bVar = aVar.b;
        try {
            LynxData lynxData = new LynxData(in.swiggy.android.feature.rating.a.b(bVar.f49900a, str2, edmRatingType, i2, zO, edmRatingType.getSourceValue(), null, str, 32), false, 22, null, (Set) bVar.f49901c.getF87262a(), null, false, null, 234, null);
            int requestCode = lynxData.getRequestCode();
            Intent intent = new Intent(trackOrderActivity, (Class<?>) LynxActivity.class);
            intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
            if (requestCode == -9) {
                trackOrderActivity.startActivity(intent, null);
            } else {
                trackOrderActivity.startActivityForResult(intent, requestCode, null);
            }
        } catch (Exception e2) {
            if (in.swiggy.android.feature.rating.b.class.isAnonymousClass()) {
                name = in.swiggy.android.feature.rating.b.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = in.swiggy.android.feature.rating.b.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.h(name, e2.getStackTrace().toString());
        }
        trackOrderActivity.finishAfterTransition();
    }

    public final void b() {
        this.f67149j = "track_v4";
    }

    public final void c(String str, String str2, APIFailureCase aPIFailureCase) {
        str.getClass();
        str2.getClass();
        aPIFailureCase.getClass();
        TrackOrderActivity trackOrderActivity = this.f67141a;
        if (trackOrderActivity.getSupportFragmentManager().isStateSaved()) {
            return;
        }
        in.swiggy.android.mxn.feature.dineout.entityTile.ui.f fVar = AddressChangeDeclineBottomFragment.g2;
        FragmentManager supportFragmentManager = trackOrderActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        String str3 = this.f67145f.f66964a;
        a aVar = new a(this);
        fVar.getClass();
        in.swiggy.android.mxn.feature.dineout.entityTile.ui.f.O(supportFragmentManager, str3, str2, aPIFailureCase, aVar, str, "track_v4");
    }
}
