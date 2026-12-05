package in.swiggy.android.tejas.print.data;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class m {

    @NotNull
    private final List<s> files;

    @NotNull
    public static final l Companion = new l(0);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.tejas.im.feature.model.localinstamartitem.a(6))};

    public /* synthetic */ m(int i2, List list) {
        if (1 == (i2 & 1)) {
            this.files = list;
        } else {
            a2.b(i2, 1, k.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final List b() {
        return this.files;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && Intrinsics.e(this.files, ((m) obj).files);
    }

    public final int hashCode() {
        return this.files.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("GeneratePreSignedURLResponse(files=", ")", this.files);
    }
}
