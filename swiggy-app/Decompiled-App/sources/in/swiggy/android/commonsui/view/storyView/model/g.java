package in.swiggy.android.commonsui.view.storyView.model;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g {

    @NotNull
    public static final f Companion = new f();
    public static final Lazy[] b = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.commonsui.view.illustration.g(5))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f32965a;

    public /* synthetic */ g(int i2, List list) {
        if ((i2 & 1) == 0) {
            this.f32965a = null;
        } else {
            this.f32965a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f32965a, ((g) obj).f32965a);
    }

    public final int hashCode() {
        List list = this.f32965a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("BrandPagesDataList(list=", ")", this.f32965a);
    }

    public g(List list) {
        this.f32965a = list;
    }
}
