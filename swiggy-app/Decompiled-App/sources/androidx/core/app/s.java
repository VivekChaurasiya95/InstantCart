package androidx.core.app;

import android.content.res.Configuration;

/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9664a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(boolean z, Configuration configuration) {
        this(z);
        configuration.getClass();
    }

    public final boolean a() {
        return this.f9664a;
    }

    public s(boolean z) {
        this.f9664a = z;
    }
}
