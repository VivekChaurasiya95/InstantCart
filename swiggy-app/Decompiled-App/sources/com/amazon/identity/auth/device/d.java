package com.amazon.identity.auth.device;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.amazon.identity.auth.device.authorization.AuthorizationActivity;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.amazon.identity.auth.device.workflow.WorkflowActivity;
import com.amazon.identity.auth.internal.BrowsingExperienceManager;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.widget.compact.item.v2.compose.factory.j;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static d f14791c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f14792a = Collections.synchronizedMap(new LinkedHashMap(10));
    public final BrowsingExperienceManager b;

    public d(BrowsingExperienceManager browsingExperienceManager) {
        this.b = browsingExperienceManager;
    }

    public static String a(Uri uri) {
        String queryParameter = uri.getQueryParameter("state");
        if (queryParameter == null) {
            throw new AuthError(w.k("Response does not have a state parameter: ", uri.toString()), AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        }
        HashMap map = new HashMap();
        for (String str : TextUtils.split(queryParameter, "&")) {
            String[] strArrSplit = TextUtils.split(str, "=");
            if (strArrSplit != null && strArrSplit.length == 2) {
                map.put(strArrSplit[0], strArrSplit[1]);
            }
        }
        String str2 = (String) map.get(AuthorizationResponseParser.CLIENT_REQUEST_ID_STATE);
        if (str2 != null) {
            return str2;
        }
        uri.toString();
        throw new AuthError("Response does not have a requestId", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
    }

    public static boolean c(Uri uri) throws AuthError {
        String queryParameter = uri.getQueryParameter("state");
        if (queryParameter == null) {
            throw new AuthError(w.k("Response does not have a state parameter: ", uri.toString()), AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        }
        HashMap map = new HashMap();
        for (String str : TextUtils.split(queryParameter, "&")) {
            String[] strArrSplit = TextUtils.split(str, "=");
            if (strArrSplit != null && strArrSplit.length == 2) {
                map.put(strArrSplit[0], strArrSplit[1]);
            }
        }
        return ((String) map.get("InteractiveRequestType")) != null;
    }

    public static synchronized d getInstance(Context context) {
        try {
            if (f14791c == null) {
                f14791c = new d(BrowsingExperienceManager.getInstance(context));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f14791c;
    }

    public final void b(c cVar, Context context) {
        Map map;
        cVar.getRequestId();
        if (!cVar.canAttempt()) {
            throw new AuthError(w.k("Reached maximum attempts for the request: ", cVar.getRequestId()), AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        }
        cVar.incrementAttemptCount();
        while (true) {
            int size = this.f14792a.size();
            map = this.f14792a;
            if (size < 10) {
                break;
            }
            synchronized (map) {
                String str = (String) this.f14792a.keySet().iterator().next();
                this.f14792a.remove(str);
                ResponseManager.getInstance().removePendingResponse(str);
            }
        }
        map.put(cVar.getRequestId(), cVar);
        j jVar = h0.f43564a;
        if (((Boolean) jVar.b) == null) {
            jVar.b = Boolean.valueOf(!context.getPackageManager().queryIntentActivities(new Intent(context, (Class<?>) AuthorizationActivity.class), Streams.DEFAULT_BUFFER_SIZE).isEmpty());
        }
        boolean zBooleanValue = ((Boolean) jVar.b).booleanValue();
        if (((Boolean) jVar.f69783c) == null) {
            jVar.f69783c = Boolean.valueOf(!context.getPackageManager().queryIntentActivities(new Intent(context, (Class<?>) WorkflowActivity.class), Streams.DEFAULT_BUFFER_SIZE).isEmpty());
        }
        boolean zBooleanValue2 = ((Boolean) jVar.f69783c).booleanValue();
        if (zBooleanValue && zBooleanValue2) {
            kotlinx.io.a.s("Both AuthorizationActivity and WorkflowActivity are declared in your AndroidManifest.xml. This will cause your users to have to pick from the Android activity chooser when they are redirected back from the browser, and the SDK may not behave as expected. Please remove the deprecated AuthorizationActivity from the manifest.");
        } else if (!zBooleanValue && !zBooleanValue2) {
            kotlinx.io.a.s("WorkflowActivity is not declared in your app's AndroidManifest.xml Enable manifest merging or refer to the integration guide to manually add WorkflowActivity to your manifest.");
        } else {
            cVar.onStart();
            this.b.openUrl(cVar.getOriginalRequest().getRequestContext(), cVar.getUrl(context));
        }
    }
}
