package in.swiggy.android.accounts.components.data.footer;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29287a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f29290e;

    public f(String str, String str2, String str3, int i2, Function0 function0) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        function0.getClass();
        this.f29287a = str;
        this.b = str2;
        this.f29288c = str3;
        this.f29289d = i2;
        this.f29290e = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f29287a, fVar.f29287a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f29288c, fVar.f29288c) && this.f29289d == fVar.f29289d && Intrinsics.e(this.f29290e, fVar.f29290e);
    }

    public final int hashCode() {
        return this.f29290e.hashCode() + l.b(this.f29289d, w.b(w.b(this.f29287a.hashCode() * 31, 31, this.b), 31, this.f29288c), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("NoOrderStateUIState(title=", this.f29287a, ", description=", this.b, ", buttonText=");
        androidx.compose.ui.unit.a.y(sbW, this.f29288c, ", imageId=", this.f29289d, ", onClickAction=");
        return x0.o(sbW, this.f29290e, ")");
    }
}
