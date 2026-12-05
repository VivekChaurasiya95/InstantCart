package in.swiggy.android.overlays.groupOrderCrouton.ui;

import com.appsflyer.internal.k;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@g
public final class e {

    @NotNull
    public static final d Companion = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61381a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f61382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f61383d;

    public /* synthetic */ e(int i2, boolean z, String str, boolean z2, boolean z3) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, c.f61380a.getDescriptor());
            throw null;
        }
        this.f61381a = z;
        this.b = str;
        this.f61382c = z2;
        this.f61383d = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f61381a == eVar.f61381a && Intrinsics.e(this.b, eVar.b) && this.f61382c == eVar.f61382c && this.f61383d == eVar.f61383d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f61383d) + w.c(w.b(Boolean.hashCode(this.f61381a) * 31, 31, this.b), 31, this.f61382c);
    }

    public final String toString() {
        return k.k(com.google.android.gms.internal.mlkit_genai_prompt.a.h("GroupCartVisibilityConditions(shouldBeVisible=", ", bottomBarTab=", this.b, this.f61381a, ", loggedIn="), this.f61382c, ", splashEnded=", this.f61383d, ")");
    }

    public e(String str, boolean z, boolean z2, boolean z3) {
        this.f61381a = z;
        this.b = str;
        this.f61382c = z2;
        this.f61383d = z3;
    }
}
