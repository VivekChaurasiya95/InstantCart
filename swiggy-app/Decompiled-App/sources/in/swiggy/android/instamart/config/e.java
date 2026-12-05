package in.swiggy.android.instamart.config;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class e {

    @NotNull
    public static final d Companion = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53413a;

    public /* synthetic */ e(int i2, String str) {
        if ((i2 & 1) == 0) {
            this.f53413a = null;
        } else {
            this.f53413a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f53413a, ((e) obj).f53413a);
    }

    public final int hashCode() {
        String str = this.f53413a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("FeaturedProductCardLoaderConfig(loaderText=", this.f53413a, ")");
    }
}
