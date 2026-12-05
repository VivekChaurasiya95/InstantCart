package in.swiggy.android.tejas.print.data;

import java.util.ArrayList;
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
public final class e {

    @NotNull
    private final List<BatchValidateDocument> validationResults;

    @NotNull
    public static final d Companion = new d(0);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.tejas.im.feature.model.localinstamartitem.a(5))};

    public /* synthetic */ e(int i2, List list) {
        if (1 == (i2 & 1)) {
            this.validationResults = list;
        } else {
            a2.b(i2, 1, c.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final List b() {
        return this.validationResults;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.validationResults, ((e) obj).validationResults);
    }

    public final int hashCode() {
        return this.validationResults.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("BatchValidateDocumentResponse(validationResults=", ")", this.validationResults);
    }

    public e(ArrayList arrayList) {
        this.validationResults = arrayList;
    }
}
