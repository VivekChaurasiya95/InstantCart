package com.google.android.play.core.review.model;

import java.util.HashMap;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f22749a;
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        f22749a = map;
        HashMap map2 = new HashMap();
        b = map2;
        Integer numC = com.google.android.gms.internal.mlkit_genai_prompt.a.c(-2, -1, "The Play Store app is either not installed or not the official version.", "Call first requestReviewFlow to get the ReviewInfo.", map);
        map.put(-100, "Retry with an exponential backoff. Consider filing a bug if fails consistently.");
        map2.put(-1, "PLAY_STORE_NOT_FOUND");
        map2.put(numC, CLConstants.ERROR_INVALID_REQUEST);
        map2.put(-100, "INTERNAL_ERROR");
    }
}
