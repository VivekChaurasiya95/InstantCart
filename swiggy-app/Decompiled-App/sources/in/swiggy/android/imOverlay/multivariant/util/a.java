package in.swiggy.android.imOverlay.multivariant.util;

import android.os.Build;
import android.os.Bundle;
import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.feature.listing.v;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f52542a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f52543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f52544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f52545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f52546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public IMProductWithAnalytics f52547g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f52548h;

    public a(Bundle bundle, IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f52542a = bundle;
        this.b = iFeatureFlags;
    }

    public final IMProductWithAnalytics a() {
        IMProductWithAnalytics iMProductWithAnalytics = this.f52547g;
        if (iMProductWithAnalytics != null) {
            return iMProductWithAnalytics;
        }
        int i2 = Build.VERSION.SDK_INT;
        IMProductWithAnalytics iMProductWithAnalytics2 = null;
        Bundle bundle = this.f52542a;
        if (i2 < 33) {
            IMProductWithAnalytics iMProductWithAnalytics3 = bundle != null ? (IMProductWithAnalytics) bundle.getParcelable("KEY_ITEM") : null;
            if (iMProductWithAnalytics3 != null) {
                iMProductWithAnalytics2 = iMProductWithAnalytics3;
            }
        } else if (bundle != null) {
            iMProductWithAnalytics2 = (IMProductWithAnalytics) bundle.getParcelable("KEY_ITEM", IMProductWithAnalytics.class);
        }
        this.f52547g = iMProductWithAnalytics2;
        return iMProductWithAnalytics2;
    }

    public final String b() {
        String string = this.f52544d;
        if (string == null) {
            Bundle bundle = this.f52542a;
            if (bundle == null || (string = bundle.getString("pageId")) == null) {
                string = "";
            }
            this.f52544d = string;
        }
        return string;
    }

    public final String c() {
        String string = this.f52545e;
        if (string == null) {
            Bundle bundle = this.f52542a;
            if (bundle == null || (string = bundle.getString("parentProductId")) == null) {
                string = "";
            }
            this.f52545e = string;
        }
        return string;
    }

    public final String d() {
        String string = this.f52543c;
        if (string == null) {
            if (b().equals("steal_deal")) {
                string = "store-menu-deals-hc";
            } else {
                Bundle bundle = this.f52542a;
                if (bundle == null || (string = bundle.getString("screen_name")) == null) {
                    string = "";
                }
            }
            this.f52543c = string;
        }
        return string;
    }

    public final String e() {
        String string = this.f52546f;
        if (string == null) {
            Bundle bundle = this.f52542a;
            if (bundle == null || (string = bundle.getString("spinId")) == null) {
                string = "";
            }
            this.f52546f = string;
        }
        return string;
    }

    public final boolean f() {
        if (b().equals("variants")) {
            IFeatureFlags iFeatureFlags = this.b;
            boolean zO = j.O(iFeatureFlags != null ? iFeatureFlags.getValue("multivariant_halfcard_enabled_v2") : null, j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
            boolean zO2 = j.O(iFeatureFlags != null ? iFeatureFlags.getValue("android_multivariant_halfcard_enabled_v2") : null, j.O("true", false));
            if (zO && zO2) {
                return true;
            }
        }
        return false;
    }
}
