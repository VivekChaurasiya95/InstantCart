package androidx.compose.ui.node;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f7777a = z1.c(0, 0, 0, 0);
    public static final /* synthetic */ int b = 0;

    public static final int a(long j2, LayoutDirection layoutDirection) {
        return ((Long.MIN_VALUE & j2) == 0 || layoutDirection == LayoutDirection.Ltr) ? z1.a(0, j2) : z1.a(2, j2);
    }

    public static final int b(long j2, LayoutDirection layoutDirection) {
        return ((Long.MIN_VALUE & j2) == 0 || layoutDirection == LayoutDirection.Ltr) ? z1.a(2, j2) : z1.a(0, j2);
    }

    public static final int c(long j2) {
        return z1.a(3, j2);
    }

    public static final int d(long j2) {
        return z1.a(1, j2);
    }
}
