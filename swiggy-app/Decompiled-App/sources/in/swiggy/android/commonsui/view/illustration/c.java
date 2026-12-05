package in.swiggy.android.commonsui.view.illustration;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f32840d = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.clusterwidget.themedrop.a(24))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32841a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function0 f32842c;

    public /* synthetic */ c(int i2, String str, String str2, Function0 function0) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.f32839a.getDescriptor());
            throw null;
        }
        this.f32841a = str;
        this.b = str2;
        if ((i2 & 4) == 0) {
            this.f32842c = new in.swiggy.android.clusterwidget.themedrop.a(27);
        } else {
            this.f32842c = function0;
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
        return Intrinsics.e(this.f32841a, cVar.f32841a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        String str = this.f32841a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("ActionCtaData(title=", this.f32841a, ", actionKey=", this.b, ")");
    }

    public c(String str, String str2) {
        this.f32841a = str;
        this.b = str2;
        this.f32842c = new in.swiggy.android.clusterwidget.themedrop.a(25);
    }
}
