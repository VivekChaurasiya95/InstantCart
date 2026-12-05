package in.swiggy.android.tejas.feature.chathead.models.v2;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.o0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class c {
    private final List<f> conversations;
    private final Integer pollingInterval;

    @NotNull
    public static final b Companion = new b(0);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.systemcheck.tools.c(17)), null};

    public /* synthetic */ c(int i2, List list, Integer num) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.conversations = list;
        this.pollingInterval = num;
    }

    public static final /* synthetic */ void d(c cVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.i(serialDescriptor, 0, $childSerializers[0].getF87262a(), cVar.conversations);
        bVar.i(serialDescriptor, 1, o0.f88561a, cVar.pollingInterval);
    }

    public final List b() {
        return this.conversations;
    }

    public final Integer c() {
        return this.pollingInterval;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.conversations, cVar.conversations) && Intrinsics.e(this.pollingInterval, cVar.pollingInterval);
    }

    public final int hashCode() {
        List<f> list = this.conversations;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.pollingInterval;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "ChatResponseV2(conversations=" + this.conversations + ", pollingInterval=" + this.pollingInterval + ")";
    }
}
