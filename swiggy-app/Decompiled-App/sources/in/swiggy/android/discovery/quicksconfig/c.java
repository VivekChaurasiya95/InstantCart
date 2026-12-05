package in.swiggy.android.discovery.quicksconfig;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42312a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f42313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f42315e;

    public /* synthetic */ c(int i2, String str, String str2, String str3, String str4, String str5) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, a.f42311a.getDescriptor());
            throw null;
        }
        this.f42312a = str;
        this.b = str2;
        this.f42313c = str3;
        this.f42314d = str4;
        this.f42315e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f42312a, cVar.f42312a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f42313c, cVar.f42313c) && Intrinsics.e(this.f42314d, cVar.f42314d) && Intrinsics.e(this.f42315e, cVar.f42315e);
    }

    public final int hashCode() {
        return this.f42315e.hashCode() + w.b(w.b(w.b(this.f42312a.hashCode() * 31, 31, this.b), 31, this.f42313c), 31, this.f42314d);
    }

    public final String toString() {
        StringBuilder sbW = w.w("QuicksEmptyStateConfig(title=", this.f42312a, ", subtitle=", this.b, ", ctaText=");
        androidx.compose.ui.unit.a.z(sbW, this.f42313c, ", ctaDeeplink=", this.f42314d, ", imageId=");
        return l.v(sbW, this.f42315e, ")");
    }
}
