package com.caverock.androidsvg;

import com.google.mlkit.common.MlKitException;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f15769a;

    static {
        HashMap map = new HashMap(13);
        f15769a = map;
        Integer numValueOf = Integer.valueOf(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST);
        map.put("normal", numValueOf);
        map.put("bold", 700);
        com.airbnb.lottie.compose.a.w(1, map, "bolder", -1, "lighter");
        com.airbnb.lottie.compose.a.w(100, map, "100", 200, "200");
        map.put(ComposeSessionReplayConstants.CSS.WEIGHT_LIGHT, Integer.valueOf(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE));
        map.put("400", numValueOf);
        com.airbnb.lottie.compose.a.w(500, map, ComposeSessionReplayConstants.CSS.WEIGHT_MEDIUM, 600, ComposeSessionReplayConstants.CSS.WEIGHT_SEMI_BOLD);
        androidx.appcompat.widget.a1.t(800, 700, "700", ComposeSessionReplayConstants.CSS.WEIGHT_EXTRA_BOLD, map);
        map.put(ComposeSessionReplayConstants.CSS.WEIGHT_BLACK, 900);
    }
}
