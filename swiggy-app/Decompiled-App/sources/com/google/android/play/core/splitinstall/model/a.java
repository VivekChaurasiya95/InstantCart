package com.google.android.play.core.splitinstall.model;

import java.util.HashMap;
import java.util.Map;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f22824a;
    public static final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f22825c;

    static {
        HashMap map = new HashMap();
        f22824a = map;
        HashMap map2 = new HashMap();
        b = map2;
        Integer numC = com.google.android.gms.internal.mlkit_genai_prompt.a.c(-2, -1, "Too many sessions are running for current app, existing sessions must be resolved first.", "A requested module is not available (to this user/device, for the installed apk).", map);
        Integer numC2 = com.google.android.gms.internal.mlkit_genai_prompt.a.c(-4, -3, "Request is otherwise invalid.", "Requested session is not found.", map);
        Integer numC3 = com.google.android.gms.internal.mlkit_genai_prompt.a.c(-6, -5, "Split Install API is not available.", "Network error: unable to obtain split details.", map);
        Integer numC4 = com.google.android.gms.internal.mlkit_genai_prompt.a.c(-8, -7, "Download not permitted under current device circumstances (e.g. in background).", "Requested session contains modules from an existing active session and also new modules.", map);
        Integer numC5 = com.google.android.gms.internal.mlkit_genai_prompt.a.c(-10, -9, "Service handling split install has died.", "Install failed due to insufficient storage.", map);
        Integer numC6 = com.google.android.gms.internal.mlkit_genai_prompt.a.c(-12, -11, "Signature verification error when invoking SplitCompat.", "Error in SplitCompat emulation.", map);
        Integer numC7 = com.google.android.gms.internal.mlkit_genai_prompt.a.c(-14, -13, "Error in copying files for SplitCompat.", "The Play Store app is either not installed or not the official version.", map);
        Integer numC8 = com.google.android.gms.internal.mlkit_genai_prompt.a.c(-16, -15, "The app is not owned by any user on this device. An app is \"owned\" if it has been acquired from Play.", "The download is too large to start over the current connection.", map);
        map.put(-100, "Unknown error processing split install.");
        map2.put(-1, "ACTIVE_SESSIONS_LIMIT_EXCEEDED");
        map2.put(numC, "MODULE_UNAVAILABLE");
        map2.put(-3, CLConstants.ERROR_INVALID_REQUEST);
        map2.put(numC2, "DOWNLOAD_NOT_FOUND");
        map2.put(-5, "API_NOT_AVAILABLE");
        map2.put(numC3, "NETWORK_ERROR");
        map2.put(-7, "ACCESS_DENIED");
        map2.put(numC4, "INCOMPATIBLE_WITH_EXISTING_SESSION");
        map2.put(-9, "SERVICE_DIED");
        map2.put(numC5, "INSUFFICIENT_STORAGE");
        map2.put(-11, "SPLITCOMPAT_VERIFICATION_ERROR");
        map2.put(numC6, "SPLITCOMPAT_EMULATION_ERROR");
        map2.put(-13, "SPLITCOMPAT_COPY_ERROR");
        map2.put(numC7, "PLAY_STORE_NOT_FOUND");
        map2.put(-15, "APP_NOT_OWNED");
        map2.put(numC8, "DOWNLOAD_TOO_LARGE");
        map2.put(-100, "INTERNAL_ERROR");
        f22825c = new HashMap();
        for (Map.Entry entry : map2.entrySet()) {
            f22825c.put((String) entry.getValue(), (Integer) entry.getKey());
        }
    }
}
