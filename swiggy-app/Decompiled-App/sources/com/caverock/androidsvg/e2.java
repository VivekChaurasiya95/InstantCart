package com.caverock.androidsvg;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f15767a;

    static {
        HashMap map = new HashMap(9);
        f15767a = map;
        SVG$Unit sVG$Unit = SVG$Unit.pt;
        map.put("xx-small", new d0(0.694f, sVG$Unit));
        map.put("x-small", new d0(0.833f, sVG$Unit));
        map.put("small", new d0(10.0f, sVG$Unit));
        map.put("medium", new d0(12.0f, sVG$Unit));
        map.put("large", new d0(14.4f, sVG$Unit));
        map.put("x-large", new d0(17.3f, sVG$Unit));
        map.put("xx-large", new d0(20.7f, sVG$Unit));
        SVG$Unit sVG$Unit2 = SVG$Unit.percent;
        map.put("smaller", new d0(83.33f, sVG$Unit2));
        map.put("larger", new d0(120.0f, sVG$Unit2));
    }
}
