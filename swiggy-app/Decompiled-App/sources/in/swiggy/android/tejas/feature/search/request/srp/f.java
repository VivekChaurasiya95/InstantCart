package in.swiggy.android.tejas.feature.search.request.srp;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.v0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0087\b\u0018\u0000 \t2\u00020\u0001:\u0002\b\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/feature/search/request/srp/f;", "", "", "minValue", "J", "b", "()J", "maxValue", "a", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("max_value")
    private final long maxValue;

    @SerializedName("min_value")
    private final long minValue;

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.search.request.srp.RangeRequestValue", aVar, 2);
            l1Var.k("minValue", false);
            l1Var.k("maxValue", false);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            v0 v0Var = v0.f88578a;
            return new KSerializer[]{v0Var, v0Var};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            int i2 = 0;
            long jG = 0;
            long jG2 = 0;
            boolean z = true;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    jG = aVarB.g(serialDescriptor, 0);
                    i2 |= 1;
                } else {
                    if (iO != 1) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    jG2 = aVarB.g(serialDescriptor, 1);
                    i2 |= 2;
                }
            }
            aVarB.c(serialDescriptor);
            return new f(i2, jG, jG2);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            f fVar = (f) obj;
            fVar.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            f.c(fVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public /* synthetic */ f(int i2, long j2, long j3) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.minValue = j2;
        this.maxValue = j3;
    }

    public static final /* synthetic */ void c(f fVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.F(serialDescriptor, 0, fVar.minValue);
        bVar.F(serialDescriptor, 1, fVar.maxValue);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getMaxValue() {
        return this.maxValue;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getMinValue() {
        return this.minValue;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.minValue == fVar.minValue && this.maxValue == fVar.maxValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.maxValue) + (Long.hashCode(this.minValue) * 31);
    }

    public final String toString() {
        return w.i(this.maxValue, ")", w.s(this.minValue, "RangeRequestValue(minValue=", ", maxValue="));
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.search.request.srp.f$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }

    public f(long j2, long j3) {
        this.minValue = j2;
        this.maxValue = j3;
    }
}
