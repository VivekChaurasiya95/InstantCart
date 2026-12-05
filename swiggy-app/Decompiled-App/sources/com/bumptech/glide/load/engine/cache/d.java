package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.util.n;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f15184a;

    public d(int i2) {
        switch (i2) {
            case 1:
                char[] cArr = n.f15618a;
                this.f15184a = new ArrayDeque(0);
                break;
            default:
                this.f15184a = new ArrayDeque();
                break;
        }
    }
}
