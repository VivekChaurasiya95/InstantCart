package com.google.android.exoplayer2.source.hls;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements j {
    public static final int[] b = {8, 13, 11, 2, 0, 1, 7};

    public static void a(int i2, ArrayList arrayList) {
        if (com.google.common.primitives.a.c(i2, 0, 7, b) == -1 || arrayList.contains(Integer.valueOf(i2))) {
            return;
        }
        arrayList.add(Integer.valueOf(i2));
    }
}
