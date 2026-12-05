package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\r\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0002\t\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\f\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/e;", "", "<init>", "()V", "", "lat", "Ljava/lang/Double;", "getLat", "()Ljava/lang/Double;", "a", "(Ljava/lang/Double;)V", "getLat$annotations", "lng", "getLng", "b", "getLng$annotations", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final class e {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("lat")
    private Double lat;

    @SerializedName("lng")
    private Double lng;

    public static final /* synthetic */ class a implements kotlinx.serialization.internal.f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.oldapi.models.cart.CartLatLng", aVar, 2);
            l1Var.k("lat", true);
            l1Var.k("lng", true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            kotlinx.serialization.internal.x xVar = kotlinx.serialization.internal.x.f88583a;
            return new KSerializer[]{com.facebook.appevents.j.x(xVar), com.facebook.appevents.j.x(xVar)};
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
                    d2 = (Double) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.x.f88583a, d2);
                    i2 |= 1;
                } else {
                    if (iO != 1) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    d3 = (Double) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.x.f88583a, d3);
                    i2 |= 2;
                }
            }
            aVarB.c(serialDescriptor);
            return new e(i2, d2, d3);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            e eVar = (e) obj;
            eVar.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            e.c(eVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public /* synthetic */ e(int i2, Double d2, Double d3) {
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if ((i2 & 1) == 0) {
            this.lat = dValueOf;
        } else {
            this.lat = d2;
        }
        if ((i2 & 2) == 0) {
            this.lng = dValueOf;
        } else {
            this.lng = d3;
        }
    }

    public static final /* synthetic */ void c(e eVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (bVar.o(serialDescriptor) || !Intrinsics.e(eVar.lat, dValueOf)) {
            bVar.i(serialDescriptor, 0, kotlinx.serialization.internal.x.f88583a, eVar.lat);
        }
        if (!bVar.o(serialDescriptor) && Intrinsics.e(eVar.lng, dValueOf)) {
            return;
        }
        bVar.i(serialDescriptor, 1, kotlinx.serialization.internal.x.f88583a, eVar.lng);
    }

    public final void a(Double d2) {
        this.lat = d2;
    }

    public final void b(Double d2) {
        this.lng = d2;
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.oldapi.models.cart.e$b, reason: from kotlin metadata */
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

    public e() {
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this.lat = dValueOf;
        this.lng = dValueOf;
    }
}
