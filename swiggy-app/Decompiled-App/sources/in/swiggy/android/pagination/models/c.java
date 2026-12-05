package in.swiggy.android.pagination.models;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61618a;
    public final String b;

    public /* synthetic */ c(int i2, String str, String str2) {
        this.f61618a = (i2 & 1) == 0 ? "Live%20it%20up/dark%203.png" : str;
        if ((i2 & 2) == 0) {
            this.b = "dineout/new_home/do_live_it_up3.png";
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f61618a, cVar.f61618a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f61618a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("FooterUrls(gourmetDark=", this.f61618a, ", dineout=", this.b, ")");
    }

    public c() {
        this.f61618a = "Live%20it%20up/dark%203.png";
        this.b = "dineout/new_home/do_live_it_up3.png";
    }
}
