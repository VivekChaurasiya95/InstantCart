package in.swiggy.android.widget.commons.mediapolicy;

import androidx.work.impl.model.p;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f69600a;
    public final g b;

    public h(boolean z, g gVar) {
        this.f69600a = z;
        this.b = gVar;
    }

    public final boolean a(VideoAutoplayPolicyFeatureConfig$Surface videoAutoplayPolicyFeatureConfig$Surface) {
        boolean z;
        videoAutoplayPolicyFeatureConfig$Surface.getClass();
        if (this.f69600a) {
            int i2 = f.f69596a[videoAutoplayPolicyFeatureConfig$Surface.ordinal()];
            g gVar = this.b;
            if (i2 == 1) {
                z = gVar.f69597a;
            } else if (i2 == 2) {
                z = gVar.b;
            } else if (i2 == 3) {
                z = gVar.f69598c;
            } else {
                if (i2 != 4) {
                    p.j();
                    return false;
                }
                z = gVar.f69599d;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final Map b() {
        return p0.g(new Pair("xp_gd_mobile_app_enabled", Boolean.valueOf(this.f69600a)), new Pair("video_autoplay_im_home_inline_reels_enabled", Boolean.valueOf(a(VideoAutoplayPolicyFeatureConfig$Surface.IM_HOME_INLINE_REELS))), new Pair("video_autoplay_im_pdp_enabled", Boolean.valueOf(a(VideoAutoplayPolicyFeatureConfig$Surface.IM_PDP))), new Pair("video_autoplay_oic_listing_enabled", Boolean.valueOf(a(VideoAutoplayPolicyFeatureConfig$Surface.OIC_LISTING))), new Pair("video_autoplay_mxn_home_enabled", Boolean.valueOf(a(VideoAutoplayPolicyFeatureConfig$Surface.MXN_HOME))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f69600a == hVar.f69600a && this.b.equals(hVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f69600a) * 31);
    }

    public final String toString() {
        return "VideoAutoplayPolicyRollout(xpEnabled=" + this.f69600a + ", featureConfig=" + this.b + ")";
    }
}
