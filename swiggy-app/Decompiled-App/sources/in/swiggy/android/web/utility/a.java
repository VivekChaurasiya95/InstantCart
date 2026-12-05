package in.swiggy.android.web.utility;

import android.content.Context;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.v;
import in.swiggy.android.mvvm.services.k;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f68643a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f68644c;

    public a(Context context, k kVar, IFeatureFlags iFeatureFlags) {
        context.getClass();
        kVar.getClass();
        iFeatureFlags.getClass();
        this.f68643a = context;
        this.b = kVar;
        this.f68644c = iFeatureFlags;
    }

    public final void a() {
        IFeatureFlags iFeatureFlags = this.f68644c;
        if (Boolean.parseBoolean(iFeatureFlags.getValue("android_instamart_loader_config_enabled"))) {
            in.swiggy.android.mediabucketizer.video.a aVar = new in.swiggy.android.mediabucketizer.video.a(3);
            ConcurrentHashMap concurrentHashMap = v.f32681a;
            String value = iFeatureFlags.getValue("android_instamart_loader_url");
            if (value == null) {
                value = "";
            }
            v.b(value, this.f68643a, "InstamartLoaderViewModel", aVar);
        }
    }
}
