package in.swiggy.android.instamart_widgets.userpasswidget;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f54933a;
    public final String b;

    public /* synthetic */ c(int i2, String str, String str2) {
        this.f54933a = (i2 & 1) == 0 ? "Price dropped!" : str;
        if ((i2 & 2) == 0) {
            this.b = "This item is now cheaper than your pass price.\n\nYou will pay the lower price, and your Saver Pass won't be used.";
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
        return Intrinsics.e(this.f54933a, cVar.f54933a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f54933a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("ItemPassInvalidHalfCardConfig(title=", this.f54933a, ", description=", this.b, ")");
    }

    public c() {
        this.f54933a = "Price dropped!";
        this.b = "This item is now cheaper than your pass price.\n\nYou will pay the lower price, and your Saver Pass won't be used.";
    }
}
