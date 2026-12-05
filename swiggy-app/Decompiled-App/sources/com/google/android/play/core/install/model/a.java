package com.google.android.play.core.install.model;

import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f22671a;
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        f22671a = map;
        HashMap map2 = new HashMap();
        b = map2;
        Integer numC = com.google.android.gms.internal.mlkit_genai_prompt.a.c(-3, -2, "An unknown error occurred.", "The API is not available on this device.", map);
        Integer numC2 = com.google.android.gms.internal.mlkit_genai_prompt.a.c(-5, -4, "The request that was sent by the app is malformed.", "The install is unavailable to this user or device.", map);
        Integer numC3 = com.google.android.gms.internal.mlkit_genai_prompt.a.c(-7, -6, "The download/install is not allowed, due to the current device state (e.g. low battery, low disk space, ...).", "The install/update has not been (fully) downloaded yet.", map);
        Integer numC4 = com.google.android.gms.internal.mlkit_genai_prompt.a.c(-9, -8, "The install is already in progress and there is no UI flow to resume.", "The Play Store app is either not installed or not the official version.", map);
        Integer numC5 = com.google.android.gms.internal.mlkit_genai_prompt.a.c(-100, -10, "The app is not owned by any user on this device. An app is \"owned\" if it has been acquired from Play.", "An internal error happened in the Play Store.", map);
        map2.put(-2, "ERROR_UNKNOWN");
        map2.put(numC, "ERROR_API_NOT_AVAILABLE");
        map2.put(-4, "ERROR_INVALID_REQUEST");
        map2.put(numC2, "ERROR_INSTALL_UNAVAILABLE");
        map2.put(-6, "ERROR_INSTALL_NOT_ALLOWED");
        map2.put(numC3, "ERROR_DOWNLOAD_NOT_PRESENT");
        map2.put(-8, "ERROR_INSTALL_IN_PROGRESS");
        map2.put(numC5, "ERROR_INTERNAL_ERROR");
        map2.put(numC4, "ERROR_PLAY_STORE_NOT_FOUND");
        map2.put(-10, "ERROR_APP_NOT_OWNED");
        map2.put(numC5, "ERROR_INTERNAL_ERROR");
    }
}
