package in.swiggy.android.compose.instamart.giftcard.customization.data;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class t0 {

    @NotNull
    public static final s0 Companion = new s0();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy[] f33233g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f33234a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f33236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f33237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f33238f;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f33233g = new Lazy[]{null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.commonsui.view.illustration.g(20)), null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.commonsui.view.illustration.g(21))};
    }

    public t0(int i2, v vVar, List list, String str, y yVar, c cVar, List list2) {
        if ((i2 & 1) == 0) {
            this.f33234a = null;
        } else {
            this.f33234a = vVar;
        }
        if ((i2 & 2) == 0) {
            this.b = EmptyList.f87280a;
        } else {
            this.b = list;
        }
        if ((i2 & 4) == 0) {
            this.f33235c = null;
        } else {
            this.f33235c = str;
        }
        if ((i2 & 8) == 0) {
            this.f33236d = null;
        } else {
            this.f33236d = yVar;
        }
        if ((i2 & 16) == 0) {
            this.f33237e = null;
        } else {
            this.f33237e = cVar;
        }
        if ((i2 & 32) == 0) {
            this.f33238f = EmptyList.f87280a;
        } else {
            this.f33238f = list2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return Intrinsics.e(this.f33234a, t0Var.f33234a) && Intrinsics.e(this.b, t0Var.b) && Intrinsics.e(this.f33235c, t0Var.f33235c) && Intrinsics.e(this.f33236d, t0Var.f33236d) && Intrinsics.e(this.f33237e, t0Var.f33237e) && Intrinsics.e(this.f33238f, t0Var.f33238f);
    }

    public final int hashCode() {
        v vVar = this.f33234a;
        int iD = androidx.camera.camera2.internal.l.d((vVar == null ? 0 : vVar.hashCode()) * 31, 31, this.b);
        String str = this.f33235c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        y yVar = this.f33236d;
        int iHashCode2 = (iHashCode + (yVar == null ? 0 : yVar.hashCode())) * 31;
        c cVar = this.f33237e;
        return this.f33238f.hashCode() + ((iHashCode2 + (cVar != null ? cVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ThemeSelectorDto(header=" + this.f33234a + ", themeIds=" + this.b + ", defaultSelectedThemeId=" + this.f33235c + ", itemStyle=" + this.f33236d + ", cornerRadius=" + this.f33237e + ", themes=" + this.f33238f + ")";
    }
}
