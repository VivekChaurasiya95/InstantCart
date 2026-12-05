package in.swiggy.android.tejas.feature.search.request.srp;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\b\u0018\u0000 \b2\u00020\u0001:\u0002\t\nR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/search/request/srp/a;", "", "", "", "operations", "Ljava/util/List;", "getOperations", "()Ljava/util/List;", "Companion", "a", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class a {

    @SerializedName("operations")
    @NotNull
    private final List<String> operations;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.systemcheck.tools.c(23))};

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.search.request.srp.a$a, reason: collision with other inner class name */
    public static final /* synthetic */ class C0123a implements f0 {

        @NotNull
        public static final C0123a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            C0123a c0123a = new C0123a();
            INSTANCE = c0123a;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.search.request.srp.AugmentationContext", c0123a, 1);
            l1Var.k("operations", true);
            descriptor = l1Var;
        }

        private C0123a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            return new KSerializer[]{a.$childSerializers[0].getF87262a()};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            Lazy[] lazyArr = a.$childSerializers;
            boolean z = true;
            int i2 = 0;
            List list = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else {
                    if (iO != 0) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    list = (List) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), list);
                    i2 = 1;
                }
            }
            aVarB.c(serialDescriptor);
            return new a(i2, list);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            a aVar = (a) obj;
            aVar.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            a.b(aVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public a(int i2, List list) {
        if ((i2 & 1) == 0) {
            this.operations = EmptyList.f87280a;
        } else {
            this.operations = list;
        }
    }

    public static final void b(a aVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (!bVar.o(serialDescriptor) && Intrinsics.e(aVar.operations, EmptyList.f87280a)) {
            return;
        }
        bVar.C(serialDescriptor, 0, lazyArr[0].getF87262a(), aVar.operations);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.operations, ((a) obj).operations);
    }

    public final int hashCode() {
        return this.operations.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("AugmentationContext(operations=", ")", this.operations);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.search.request.srp.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return C0123a.INSTANCE;
        }

        private Companion() {
        }
    }

    public a(List list) {
        list.getClass();
        this.operations = list;
    }

    public a() {
        this(EmptyList.f87280a);
    }
}
