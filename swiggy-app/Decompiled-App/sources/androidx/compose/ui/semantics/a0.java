package androidx.compose.ui.semantics;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8215a;
    public final Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8216c;

    public a0(String str, Function2 function2) {
        this.f8215a = str;
        this.b = function2;
    }

    public final String toString() {
        return "AccessibilityKey: " + this.f8215a;
    }

    public /* synthetic */ a0(String str) {
        this(str, SemanticsPropertyKey$1.b);
    }

    public a0(String str, int i2) {
        this(str);
        this.f8216c = true;
    }

    public a0(String str, boolean z, Function2 function2) {
        this(str, function2);
        this.f8216c = z;
    }
}
