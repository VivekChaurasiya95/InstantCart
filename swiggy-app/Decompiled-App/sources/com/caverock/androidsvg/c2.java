package com.caverock.androidsvg;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f15760a;

    static {
        HashMap map = new HashMap(10);
        f15760a = map;
        map.put("none", PreserveAspectRatio$Alignment.none);
        map.put("xMinYMin", PreserveAspectRatio$Alignment.xMinYMin);
        map.put("xMidYMin", PreserveAspectRatio$Alignment.xMidYMin);
        map.put("xMaxYMin", PreserveAspectRatio$Alignment.xMaxYMin);
        map.put("xMinYMid", PreserveAspectRatio$Alignment.xMinYMid);
        map.put("xMidYMid", PreserveAspectRatio$Alignment.xMidYMid);
        map.put("xMaxYMid", PreserveAspectRatio$Alignment.xMaxYMid);
        map.put("xMinYMax", PreserveAspectRatio$Alignment.xMinYMax);
        map.put("xMidYMax", PreserveAspectRatio$Alignment.xMidYMax);
        map.put("xMaxYMax", PreserveAspectRatio$Alignment.xMaxYMax);
    }
}
