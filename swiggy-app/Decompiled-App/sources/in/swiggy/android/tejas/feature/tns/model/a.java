package in.swiggy.android.tejas.feature.tns.model;

import com.facebook.appevents.j;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\n\b\u0087\b\u0018\u0000 \t2\u00020\u0001:\u0002\n\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/tns/model/a;", "", "", "lat", "Ljava/lang/Double;", "getLat", "()Ljava/lang/Double;", "long", "getLong", "Companion", "a", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("lat")
    private final Double lat;

    @SerializedName("long")
    private final Double long;

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.tns.model.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes7.dex */
    public static final /* synthetic */ class C0125a implements f0 {

        @NotNull
        public static final C0125a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            C0125a c0125a = new C0125a();
            INSTANCE = c0125a;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.tns.model.Location", c0125a, 2);
            l1Var.k("lat", false);
            l1Var.k("long", false);
            descriptor = l1Var;
        }

        private C0125a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            x xVar = x.f88583a;
            return new KSerializer[]{j.x(xVar), j.x(xVar)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            boolean z = true;
            int i2 = 0;
            Double d2 = null;
            Double d3 = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    d2 = (Double) aVarB.n(serialDescriptor, 0, x.f88583a, d2);
                    i2 |= 1;
                } else {
                    if (iO != 1) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    d3 = (Double) aVarB.n(serialDescriptor, 1, x.f88583a, d3);
                    i2 |= 2;
                }
            }
            aVarB.c(serialDescriptor);
            return new a(i2, d2, d3);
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
            a.a(aVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public /* synthetic */ a(int i2, Double d2, Double d3) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, C0125a.INSTANCE.getDescriptor());
            throw null;
        }
        this.lat = d2;
        this.long = d3;
    }

    public static final /* synthetic */ void a(a aVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        x xVar = x.f88583a;
        bVar.i(serialDescriptor, 0, xVar, aVar.lat);
        bVar.i(serialDescriptor, 1, xVar, aVar.long);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.lat, aVar.lat) && Intrinsics.e(this.long, aVar.long);
    }

    public final int hashCode() {
        Double d2 = this.lat;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Double d3 = this.long;
        return iHashCode + (d3 != null ? d3.hashCode() : 0);
    }

    public final String toString() {
        return "Location(lat=" + this.lat + ", long=" + this.long + ")";
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.tns.model.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return C0125a.INSTANCE;
        }

        private Companion() {
        }
    }

    public a(Double d2, Double d3) {
        this.lat = d2;
        this.long = d3;
    }
}
