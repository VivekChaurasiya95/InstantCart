package in.swiggy.android.swiggylynx.plugin.tns;

import android.content.SharedPreferences;
import com.facebook.appevents.j;
import com.swiggy.lynx.model.request.f;
import com.swiggy.lynx.plugin.d;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a f65896a = new a();
    public static final d b = new d("GET_TNS_SIGNAL", f.Companion.serializer());

    public static c a(IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar) {
        if (j.O(iFeatureFlags.getValue("android_enable_tns_plugin"), false)) {
            return new c(sharedPreferences, cVar, bVar);
        }
        return null;
    }
}
