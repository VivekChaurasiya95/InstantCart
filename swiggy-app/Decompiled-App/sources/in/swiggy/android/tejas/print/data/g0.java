package in.swiggy.android.tejas.print.data;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class g0 {

    @NotNull
    private final List<String> docIds;

    @NotNull
    private final String pollingDuration;

    @NotNull
    public static final f0 Companion = new f0(0);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.tejas.im.feature.model.localinstamartitem.a(8)), null};

    public /* synthetic */ g0(String str, int i2, List list) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, e0.INSTANCE.getDescriptor());
            throw null;
        }
        this.docIds = list;
        this.pollingDuration = str;
    }

    public static final /* synthetic */ void c(g0 g0Var, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.C(serialDescriptor, 0, $childSerializers[0].getF87262a(), g0Var.docIds);
        bVar.z(serialDescriptor, 1, g0Var.pollingDuration);
    }

    public final String b() {
        return this.pollingDuration;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.e(this.docIds, g0Var.docIds) && Intrinsics.e(this.pollingDuration, g0Var.pollingDuration);
    }

    public final int hashCode() {
        return this.pollingDuration.hashCode() + (this.docIds.hashCode() * 31);
    }

    public final String toString() {
        return "ValidateDocumentRequest(docIds=" + this.docIds + ", pollingDuration=" + this.pollingDuration + ")";
    }

    public g0(List list, String str) {
        list.getClass();
        str.getClass();
        this.docIds = list;
        this.pollingDuration = str;
    }
}
