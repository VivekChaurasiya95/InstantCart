package in.swiggy.android.commonsui.utils;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f32653a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    public p(IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.contextservice.c cVar) {
        iFeatureFlags.getClass();
        cVar.getClass();
        this.f32653a = iFeatureFlags;
        this.b = cVar;
    }

    public static /* synthetic */ String b(p pVar, String str, int i2, int i3, boolean z, int i4) {
        if ((i4 & 8) != 0) {
            z = false;
        }
        return pVar.a(str, i2, i3, z, BusinessLine.Food, false, false);
    }

    public final String a(String str, int i2, int i3, boolean z, BusinessLine businessLine, boolean z2, boolean z3) {
        businessLine.getClass();
        return ((!com.facebook.appevents.j.O(this.f32653a.getValue("android_enable_lottie_thumbnail"), false) && !z) || str == null || str.length() == 0) ? "" : ((in.swiggy.android.commons.utils.contextservice.b) this.b).x(i2, i3, str, businessLine, z2, z3);
    }
}
