package in.swiggy.android.commonapp.navigator;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.fullscreenvideo.FullScreenPortraitVideoActivity;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f31358e = "f".concat(".fragNPS");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f31359a;
    public final in.swiggy.android.apputils.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f31360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f31361d;

    public f(IFeatureFlags iFeatureFlags, in.swiggy.android.apputils.e eVar, in.swiggy.android.repositories.interfaces.b bVar, SharedPreferences sharedPreferences) {
        iFeatureFlags.getClass();
        eVar.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        this.f31359a = iFeatureFlags;
        this.b = eVar;
        this.f31360c = bVar;
        this.f31361d = sharedPreferences;
    }

    public static void a(Activity activity, String str, String str2) {
        activity.getClass();
        int i2 = FullScreenPortraitVideoActivity.B;
        Intent intent = new Intent(activity, (Class<?>) FullScreenPortraitVideoActivity.class);
        intent.putExtra("videoId", str);
        intent.putExtra("thumbnailId", str2);
        intent.putExtra("cardId", (String) null);
        intent.putExtra("orderId", (String) null);
        intent.putExtra("video_start_time", 0L);
        intent.putExtra("video_volume", 50.0f);
        intent.putExtra("isLandScape", false);
        intent.putExtra("showFullScreenIcon", false);
        intent.putExtra("isFromDoGallery", true);
        activity.startActivity(intent);
    }
}
