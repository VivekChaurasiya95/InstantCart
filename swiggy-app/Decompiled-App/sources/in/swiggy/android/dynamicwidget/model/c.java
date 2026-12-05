package in.swiggy.android.dynamicwidget.model;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f47585a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f47586c;

    public /* synthetic */ c(int i2, boolean z, boolean z2, boolean z3) {
        if ((i2 & 1) == 0) {
            this.f47585a = false;
        } else {
            this.f47585a = z;
        }
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z2;
        }
        if ((i2 & 4) == 0) {
            this.f47586c = false;
        } else {
            this.f47586c = z3;
        }
    }

    public final boolean a() {
        return this.f47586c;
    }

    public final boolean b() {
        return this.f47585a;
    }

    public final boolean c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f47585a == cVar.f47585a && this.b == cVar.b && this.f47586c == cVar.f47586c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f47586c) + w.c(Boolean.hashCode(this.f47585a) * 31, 31, this.b);
    }

    public final String toString() {
        return w.q(x0.q("DynamicWidgetVideoWpArgs(showProgressBar=", ", isVideoMuted=", ", showMuteButton=", this.f47585a, this.b), this.f47586c, ")");
    }
}
