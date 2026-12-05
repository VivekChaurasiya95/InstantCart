package androidx.compose.ui.platform;

import java.text.BreakIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static c f8005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static c f8006f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BreakIterator f8008d;

    @Override // androidx.compose.ui.platform.b
    public final int[] a(int i2) {
        switch (this.f8007c) {
            case 0:
                int length = c().length();
                if (length <= 0 || i2 >= length) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                do {
                    BreakIterator breakIterator = this.f8008d;
                    if (breakIterator == null) {
                        Intrinsics.l("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = this.f8008d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            Intrinsics.l("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i2);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return b(i2, iFollowing);
                    }
                    if (breakIterator2 == null) {
                        Intrinsics.l("impl");
                        throw null;
                    }
                    i2 = breakIterator2.following(i2);
                } while (i2 != -1);
                return null;
            default:
                if (c().length() <= 0 || i2 >= c().length()) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                while (!g(i2) && (!g(i2) || (i2 != 0 && g(i2 - 1)))) {
                    BreakIterator breakIterator3 = this.f8008d;
                    if (breakIterator3 == null) {
                        Intrinsics.l("impl");
                        throw null;
                    }
                    i2 = breakIterator3.following(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = this.f8008d;
                if (breakIterator4 == null) {
                    Intrinsics.l("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator4.following(i2);
                if (iFollowing2 == -1 || !f(iFollowing2)) {
                    return null;
                }
                return b(i2, iFollowing2);
        }
    }

    @Override // androidx.compose.ui.platform.b
    public final void d(String str) {
        switch (this.f8007c) {
            case 0:
                this.f8001a = str;
                BreakIterator breakIterator = this.f8008d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    Intrinsics.l("impl");
                    throw null;
                }
            default:
                this.f8001a = str;
                BreakIterator breakIterator2 = this.f8008d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    Intrinsics.l("impl");
                    throw null;
                }
        }
    }

    @Override // androidx.compose.ui.platform.b
    public final int[] e(int i2) {
        switch (this.f8007c) {
            case 0:
                int length = c().length();
                if (length <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length) {
                    i2 = length;
                }
                do {
                    BreakIterator breakIterator = this.f8008d;
                    if (breakIterator == null) {
                        Intrinsics.l("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = this.f8008d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            Intrinsics.l("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i2);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return b(iPreceding, i2);
                    }
                    if (breakIterator2 == null) {
                        Intrinsics.l("impl");
                        throw null;
                    }
                    i2 = breakIterator2.preceding(i2);
                } while (i2 != -1);
                return null;
            default:
                int length2 = c().length();
                if (length2 <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length2) {
                    i2 = length2;
                }
                while (i2 > 0 && !g(i2 - 1) && !f(i2)) {
                    BreakIterator breakIterator3 = this.f8008d;
                    if (breakIterator3 == null) {
                        Intrinsics.l("impl");
                        throw null;
                    }
                    i2 = breakIterator3.preceding(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = this.f8008d;
                if (breakIterator4 == null) {
                    Intrinsics.l("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator4.preceding(i2);
                if (iPreceding2 == -1 || !g(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !g(iPreceding2 - 1)) {
                    return b(iPreceding2, i2);
                }
                return null;
        }
    }

    public boolean f(int i2) {
        if (i2 <= 0 || !g(i2 - 1)) {
            return false;
        }
        return i2 == c().length() || !g(i2);
    }

    public boolean g(int i2) {
        if (i2 < 0 || i2 >= c().length()) {
            return false;
        }
        return Character.isLetterOrDigit(c().codePointAt(i2));
    }
}
