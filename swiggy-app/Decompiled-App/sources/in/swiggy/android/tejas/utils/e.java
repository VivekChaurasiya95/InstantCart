package in.swiggy.android.tejas.utils;

import android.net.Uri;
import in.swiggy.android.tejas.commons.error.r;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public static final Uri a(Uri uri, String str, String str2) {
        uri.getClass();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        boolean z = false;
        for (String str3 : queryParameterNames) {
            builderClearQuery.appendQueryParameter(str3, Intrinsics.e(str3, str) ? str2 : uri.getQueryParameter(str3));
            if (Intrinsics.e(str3, str)) {
                z = true;
            }
        }
        if (!z) {
            builderClearQuery.appendQueryParameter(str, str2);
        }
        Uri uriBuild = builderClearQuery.build();
        uriBuild.getClass();
        return uriBuild;
    }

    public static final Uri b(Uri uri, HashMap map) {
        Set<String> queryParameterNames;
        Object obj;
        uri.getClass();
        if (map == null || map.isEmpty()) {
            return uri;
        }
        try {
            queryParameterNames = uri.getQueryParameterNames();
        } catch (Exception unused) {
            queryParameterNames = EmptySet.f87282a;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Object objClone = map.clone();
        HashMap map2 = objClone instanceof HashMap ? (HashMap) objClone : null;
        for (String str : queryParameterNames) {
            boolean zE = Intrinsics.e(map2 != null ? Boolean.valueOf(map2.containsKey(str)) : null, Boolean.TRUE);
            builderClearQuery.appendQueryParameter(str, zE ? (map2 == null || (obj = map2.get(str)) == null) ? null : obj.toString() : uri.getQueryParameter(str));
            if (zE && map2 != null) {
                map2.remove(str);
            }
        }
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                builderClearQuery.appendQueryParameter(str2, value != null ? value.toString() : null);
            }
        }
        Uri uriBuild = builderClearQuery.build();
        uriBuild.getClass();
        return uriBuild;
    }

    public static final r c(IOException iOException) {
        iOException.getClass();
        return new r(((iOException instanceof ConnectException) || (iOException instanceof UnknownHostException) || (iOException instanceof SocketTimeoutException) || (iOException instanceof SocketException)) ? "NetworkFailure" : "UnknownError", iOException);
    }
}
