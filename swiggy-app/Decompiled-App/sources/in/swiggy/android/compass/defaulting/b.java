package in.swiggy.android.compass.defaulting;

import androidx.appcompat.widget.a1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u0000 -2\u00020\u0001:\u0002./B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B3\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J.\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010%\u0012\u0004\b'\u0010(\u001a\u0004\b&\u0010\u0017R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010%\u0012\u0004\b*\u0010(\u001a\u0004\b)\u0010\u0017R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010%\u0012\u0004\b,\u0010(\u001a\u0004\b+\u0010\u0017¨\u00060"}, d2 = {"Lin/swiggy/android/compass/defaulting/b;", "", "", "innerRadius1", "innerRadius2", "outerRadius", "<init>", "(DDD)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IDDDLkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$compass", "(Lin/swiggy/android/compass/defaulting/b;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()D", "component2", "component3", "copy", "(DDD)Lin/swiggy/android/compass/defaulting/b;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getInnerRadius1", "getInnerRadius1$annotations", "()V", "getInnerRadius2", "getInnerRadius2$annotations", "getOuterRadius", "getOuterRadius$annotations", "Companion", "a", "b", "compass"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final double innerRadius1;
    private final double innerRadius2;
    private final double outerRadius;

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.compass.defaulting.AndroidDefaultingConfigV2", aVar, 3);
            l1Var.k("innerRadius1", false);
            l1Var.k("innerRadius2", false);
            l1Var.k("outerRadius", false);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        @NotNull
        public final KSerializer[] childSerializers() {
            x xVar = x.f88583a;
            return new KSerializer[]{xVar, xVar, xVar};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public final b deserialize(@NotNull Decoder decoder) {
            decoder.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            int i2 = 0;
            double dC = 0.0d;
            double dC2 = 0.0d;
            double dC3 = 0.0d;
            boolean z = true;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    dC = aVarB.C(serialDescriptor, 0);
                    i2 |= 1;
                } else if (iO == 1) {
                    dC2 = aVarB.C(serialDescriptor, 1);
                    i2 |= 2;
                } else {
                    if (iO != 2) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    dC3 = aVarB.C(serialDescriptor, 2);
                    i2 |= 4;
                }
            }
            aVarB.c(serialDescriptor);
            return new b(i2, dC, dC2, dC3, null);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(@NotNull Encoder encoder, @NotNull b bVar) {
            encoder.getClass();
            bVar.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            b.write$Self$compass(bVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }

        @Override // kotlinx.serialization.internal.f0
        @NotNull
        public /* bridge */ KSerializer[] typeParametersSerializers() {
            return m1.f88555a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.compass.defaulting.b$b, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ b(int i2, double d2, double d3, double d4, u1 u1Var) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.innerRadius1 = d2;
        this.innerRadius2 = d3;
        this.outerRadius = d4;
    }

    public static /* synthetic */ b copy$default(b bVar, double d2, double d3, double d4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = bVar.innerRadius1;
        }
        double d5 = d2;
        if ((i2 & 2) != 0) {
            d3 = bVar.innerRadius2;
        }
        double d6 = d3;
        if ((i2 & 4) != 0) {
            d4 = bVar.outerRadius;
        }
        return bVar.copy(d5, d6, d4);
    }

    public static /* synthetic */ void getInnerRadius1$annotations() {
    }

    public static /* synthetic */ void getInnerRadius2$annotations() {
    }

    public static /* synthetic */ void getOuterRadius$annotations() {
    }

    public static final /* synthetic */ void write$Self$compass(b self, kotlinx.serialization.encoding.b output, SerialDescriptor serialDesc) {
        output.E(serialDesc, 0, self.innerRadius1);
        output.E(serialDesc, 1, self.innerRadius2);
        output.E(serialDesc, 2, self.outerRadius);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getInnerRadius1() {
        return this.innerRadius1;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getInnerRadius2() {
        return this.innerRadius2;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getOuterRadius() {
        return this.outerRadius;
    }

    @NotNull
    public final b copy(double innerRadius1, double innerRadius2, double outerRadius) {
        return new b(innerRadius1, innerRadius2, outerRadius);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof b)) {
            return false;
        }
        b bVar = (b) other;
        return Double.compare(this.innerRadius1, bVar.innerRadius1) == 0 && Double.compare(this.innerRadius2, bVar.innerRadius2) == 0 && Double.compare(this.outerRadius, bVar.outerRadius) == 0;
    }

    public final double getInnerRadius1() {
        return this.innerRadius1;
    }

    public final double getInnerRadius2() {
        return this.innerRadius2;
    }

    public final double getOuterRadius() {
        return this.outerRadius;
    }

    public int hashCode() {
        return Double.hashCode(this.outerRadius) + a1.b(this.innerRadius2, Double.hashCode(this.innerRadius1) * 31, 31);
    }

    @NotNull
    public String toString() {
        double d2 = this.innerRadius1;
        double d3 = this.innerRadius2;
        double d4 = this.outerRadius;
        StringBuilder sbP = a1.p("AndroidDefaultingConfigV2(innerRadius1=", ", innerRadius2=", d2);
        sbP.append(d3);
        sbP.append(", outerRadius=");
        sbP.append(d4);
        sbP.append(")");
        return sbP.toString();
    }

    public b(double d2, double d3, double d4) {
        this.innerRadius1 = d2;
        this.innerRadius2 = d3;
        this.outerRadius = d4;
    }
}
