package in.swiggy.android.compose.instamart.giftcard.customization.data;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class q {

    @NotNull
    public static final p Companion = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33227a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f33228c;

    public /* synthetic */ q(int i2, int i3, boolean z, boolean z2) {
        if ((i2 & 1) == 0) {
            this.f33227a = 0;
        } else {
            this.f33227a = i3;
        }
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        if ((i2 & 4) == 0) {
            this.f33228c = false;
        } else {
            this.f33228c = z2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f33227a == qVar.f33227a && this.b == qVar.b && this.f33228c == qVar.f33228c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f33228c) + defpackage.w.c(Integer.hashCode(this.f33227a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GiftCardMessageDto(maxLength=");
        sb.append(this.f33227a);
        sb.append(", showShuffle=");
        sb.append(this.b);
        sb.append(", isOptional=");
        return defpackage.w.q(sb, this.f33228c, ")");
    }
}
