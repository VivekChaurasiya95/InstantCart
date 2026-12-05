package androidx.compose.animation.core;

import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public abstract class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.geometry.c f2589a;
    public static final Map b;

    static {
        Float fValueOf = Float.valueOf(1.0f);
        f2589a = new androidx.compose.ui.geometry.c(1.0f, 1.0f, 1.0f, 1.0f);
        Pair pair = new Pair(c.f2489j, fValueOf);
        Pair pair2 = new Pair(c.p, fValueOf);
        Pair pair3 = new Pair(c.o, fValueOf);
        Pair pair4 = new Pair(c.f2488i, Float.valueOf(0.01f));
        Pair pair5 = new Pair(c.q, fValueOf);
        Pair pair6 = new Pair(c.f2492m, fValueOf);
        Pair pair7 = new Pair(c.n, fValueOf);
        x1 x1Var = c.f2490k;
        Float fValueOf2 = Float.valueOf(0.4f);
        b = kotlin.collections.p0.g(pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair(x1Var, fValueOf2), new Pair(c.f2491l, fValueOf2));
    }
}
