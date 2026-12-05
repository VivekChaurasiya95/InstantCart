package in.swiggy.android.compass.defaulting;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0081\b\u0018\u0000 92\u00020\u0001:\u0002:;B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\n\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 JB\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b&\u0010\u001dJ\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010+\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u001aR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010+\u0012\u0004\b0\u0010.\u001a\u0004\b/\u0010\u001aR \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u00101\u0012\u0004\b3\u0010.\u001a\u0004\b2\u0010\u001dR \u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00101\u0012\u0004\b5\u0010.\u001a\u0004\b4\u0010\u001dR \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00106\u0012\u0004\b8\u0010.\u001a\u0004\b7\u0010 ¨\u0006<"}, d2 = {"Lin/swiggy/android/compass/defaulting/a;", "", "", "outerRadius", "innerRadius", "", "activeAddressUpperBound", "recentActiveRadiusUpperBound", "", "cartAddressRadius", "<init>", "(DDIIF)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IDDIIFLkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$compass", "(Lin/swiggy/android/compass/defaulting/a;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()D", "component2", "component3", "()I", "component4", "component5", "()F", "copy", "(DDIIF)Lin/swiggy/android/compass/defaulting/a;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getOuterRadius", "getOuterRadius$annotations", "()V", "getInnerRadius", "getInnerRadius$annotations", "I", "getActiveAddressUpperBound", "getActiveAddressUpperBound$annotations", "getRecentActiveRadiusUpperBound", "getRecentActiveRadiusUpperBound$annotations", "F", "getCartAddressRadius", "getCartAddressRadius$annotations", "Companion", "a", "b", "compass"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final int activeAddressUpperBound;
    private final float cartAddressRadius;
    private final double innerRadius;
    private final double outerRadius;
    private final int recentActiveRadiusUpperBound;

    /* JADX INFO: renamed from: in.swiggy.android.compass.defaulting.a$a, reason: collision with other inner class name */
    public static final /* synthetic */ class C0059a implements f0 {

        @NotNull
        public static final C0059a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            C0059a c0059a = new C0059a();
            INSTANCE = c0059a;
            l1 l1Var = new l1("in.swiggy.android.compass.defaulting.AndroidDefaultingConfig", c0059a, 5);
            l1Var.k("outerRadius", false);
            l1Var.k("innerRadius", false);
            l1Var.k("activeAddress", false);
            l1Var.k("recentAddress", false);
            l1Var.k("cartAddressRadius", false);
            descriptor = l1Var;
        }

        private C0059a() {
        }

        @Override // kotlinx.serialization.internal.f0
        @NotNull
        public final KSerializer[] childSerializers() {
            x xVar = x.f88583a;
            o0 o0Var = o0.f88561a;
            return new KSerializer[]{xVar, xVar, o0Var, o0Var, e0.f88518a};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public final a deserialize(@NotNull Decoder decoder) {
            decoder.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            int i2 = 0;
            int iK = 0;
            int iK2 = 0;
            double dC = 0.0d;
            double dC2 = 0.0d;
            float fS = 0.0f;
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
                } else if (iO == 2) {
                    iK = aVarB.k(serialDescriptor, 2);
                    i2 |= 4;
                } else if (iO == 3) {
                    iK2 = aVarB.k(serialDescriptor, 3);
                    i2 |= 8;
                } else {
                    if (iO != 4) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    fS = aVarB.s(serialDescriptor, 4);
                    i2 |= 16;
                }
            }
            aVarB.c(serialDescriptor);
            return new a(i2, dC, dC2, iK, iK2, fS, null);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(@NotNull Encoder encoder, @NotNull a aVar) {
            encoder.getClass();
            aVar.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            a.write$Self$compass(aVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }

        @Override // kotlinx.serialization.internal.f0
        @NotNull
        public /* bridge */ KSerializer[] typeParametersSerializers() {
            return m1.f88555a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.compass.defaulting.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return C0059a.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ a(int i2, double d2, double d3, int i3, int i4, float f2, u1 u1Var) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, C0059a.INSTANCE.getDescriptor());
            throw null;
        }
        this.outerRadius = d2;
        this.innerRadius = d3;
        this.activeAddressUpperBound = i3;
        this.recentActiveRadiusUpperBound = i4;
        this.cartAddressRadius = f2;
    }

    public static /* synthetic */ a copy$default(a aVar, double d2, double d3, int i2, int i3, float f2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            d2 = aVar.outerRadius;
        }
        double d4 = d2;
        if ((i4 & 2) != 0) {
            d3 = aVar.innerRadius;
        }
        double d5 = d3;
        if ((i4 & 4) != 0) {
            i2 = aVar.activeAddressUpperBound;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = aVar.recentActiveRadiusUpperBound;
        }
        int i6 = i3;
        if ((i4 & 16) != 0) {
            f2 = aVar.cartAddressRadius;
        }
        return aVar.copy(d4, d5, i5, i6, f2);
    }

    public static /* synthetic */ void getActiveAddressUpperBound$annotations() {
    }

    public static /* synthetic */ void getCartAddressRadius$annotations() {
    }

    public static /* synthetic */ void getInnerRadius$annotations() {
    }

    public static /* synthetic */ void getOuterRadius$annotations() {
    }

    public static /* synthetic */ void getRecentActiveRadiusUpperBound$annotations() {
    }

    public static final /* synthetic */ void write$Self$compass(a self, kotlinx.serialization.encoding.b output, SerialDescriptor serialDesc) {
        output.E(serialDesc, 0, self.outerRadius);
        output.E(serialDesc, 1, self.innerRadius);
        output.u(2, self.activeAddressUpperBound, serialDesc);
        output.u(3, self.recentActiveRadiusUpperBound, serialDesc);
        output.t(serialDesc, 4, self.cartAddressRadius);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getOuterRadius() {
        return this.outerRadius;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getInnerRadius() {
        return this.innerRadius;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getActiveAddressUpperBound() {
        return this.activeAddressUpperBound;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getRecentActiveRadiusUpperBound() {
        return this.recentActiveRadiusUpperBound;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getCartAddressRadius() {
        return this.cartAddressRadius;
    }

    @NotNull
    public final a copy(double outerRadius, double innerRadius, int activeAddressUpperBound, int recentActiveRadiusUpperBound, float cartAddressRadius) {
        return new a(outerRadius, innerRadius, activeAddressUpperBound, recentActiveRadiusUpperBound, cartAddressRadius);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof a)) {
            return false;
        }
        a aVar = (a) other;
        return Double.compare(this.outerRadius, aVar.outerRadius) == 0 && Double.compare(this.innerRadius, aVar.innerRadius) == 0 && this.activeAddressUpperBound == aVar.activeAddressUpperBound && this.recentActiveRadiusUpperBound == aVar.recentActiveRadiusUpperBound && Float.compare(this.cartAddressRadius, aVar.cartAddressRadius) == 0;
    }

    public final int getActiveAddressUpperBound() {
        return this.activeAddressUpperBound;
    }

    public final float getCartAddressRadius() {
        return this.cartAddressRadius;
    }

    public final double getInnerRadius() {
        return this.innerRadius;
    }

    public final double getOuterRadius() {
        return this.outerRadius;
    }

    public final int getRecentActiveRadiusUpperBound() {
        return this.recentActiveRadiusUpperBound;
    }

    public int hashCode() {
        return Float.hashCode(this.cartAddressRadius) + l.b(this.recentActiveRadiusUpperBound, l.b(this.activeAddressUpperBound, a1.b(this.innerRadius, Double.hashCode(this.outerRadius) * 31, 31), 31), 31);
    }

    @NotNull
    public String toString() {
        double d2 = this.outerRadius;
        double d3 = this.innerRadius;
        int i2 = this.activeAddressUpperBound;
        int i3 = this.recentActiveRadiusUpperBound;
        float f2 = this.cartAddressRadius;
        StringBuilder sbP = a1.p("AndroidDefaultingConfig(outerRadius=", ", innerRadius=", d2);
        sbP.append(d3);
        sbP.append(", activeAddressUpperBound=");
        sbP.append(i2);
        sbP.append(", recentActiveRadiusUpperBound=");
        sbP.append(i3);
        sbP.append(", cartAddressRadius=");
        sbP.append(f2);
        sbP.append(")");
        return sbP.toString();
    }

    public a(double d2, double d3, int i2, int i3, float f2) {
        this.outerRadius = d2;
        this.innerRadius = d3;
        this.activeAddressUpperBound = i2;
        this.recentActiveRadiusUpperBound = i3;
        this.cartAddressRadius = f2;
    }
}
