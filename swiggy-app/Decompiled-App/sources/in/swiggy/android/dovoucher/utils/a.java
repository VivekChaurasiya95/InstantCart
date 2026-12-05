package in.swiggy.android.dovoucher.utils;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.x;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f47483a = x.U(new String[]{"webview_url", "payment_plugin", "cart_plugin", "is_fullscreen", "isQuiz", "is_external", "is_in_app_browser", "isFromBottomBar", "pushScreen"});

    public static Uri a(Uri uri) {
        String queryParameter = uri.getQueryParameter("webview_url");
        if (queryParameter == null) {
            return null;
        }
        Uri uri2 = Uri.parse(queryParameter);
        Set<String> queryParameterNames = uri2.getQueryParameterNames();
        Uri.Builder builderBuildUpon = uri2.buildUpon();
        Set<String> queryParameterNames2 = uri.getQueryParameterNames();
        queryParameterNames2.getClass();
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : queryParameterNames2) {
            String str = (String) obj;
            if (!f47483a.contains(str) && !queryParameterNames.contains(str)) {
                arrayList.add(obj);
            }
        }
        for (String str2 : arrayList) {
            String queryParameter2 = uri.getQueryParameter(str2);
            if (queryParameter2 != null) {
                builderBuildUpon.appendQueryParameter(str2, queryParameter2);
            }
        }
        return builderBuildUpon.build();
    }
}
