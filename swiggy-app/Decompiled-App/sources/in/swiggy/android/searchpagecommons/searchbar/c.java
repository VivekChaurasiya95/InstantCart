package in.swiggy.android.searchpagecommons.searchbar;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63869a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f63870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f63871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f63872e;

    public /* synthetic */ c(String str, String str2, int i2, String str3, String str4, boolean z) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, a.f63868a.getDescriptor());
            throw null;
        }
        this.f63869a = str;
        this.b = str2;
        this.f63870c = str3;
        this.f63871d = str4;
        this.f63872e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f63869a, cVar.f63869a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f63870c, cVar.f63870c) && Intrinsics.e(this.f63871d, cVar.f63871d) && this.f63872e == cVar.f63872e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f63872e) + w.b(w.b(w.b(this.f63869a.hashCode() * 31, 31, this.b), 31, this.f63870c), 31, this.f63871d);
    }

    public final String toString() {
        StringBuilder sbW = w.w("BlConfig(hintText=", this.f63869a, ", tabId=", this.b, ", title=");
        androidx.compose.ui.unit.a.z(sbW, this.f63870c, ", subtitle=", this.f63871d, ", showFullTextOnCollapsed=");
        return w.q(sbW, this.f63872e, ")");
    }

    public c(String str, String str2, String str3, boolean z, String str4) {
        this.f63869a = str;
        this.b = str2;
        this.f63870c = str3;
        this.f63871d = str4;
        this.f63872e = z;
    }
}
