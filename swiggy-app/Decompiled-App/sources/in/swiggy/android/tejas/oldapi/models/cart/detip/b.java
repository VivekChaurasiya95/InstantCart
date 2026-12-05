package in.swiggy.android.tejas.oldapi.models.cart.detip;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0002\u0007\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR(\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/detip/b;", "", "<init>", "()V", "", "amount", "D", "a", "()D", "c", "(D)V", "getAmount$annotations", "", in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TYPE_OPTIN, "Z", "b", "()Z", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "(Z)V", "getOptIn$annotations", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("amount")
    private double amount;

    @SerializedName(in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TYPE_OPTIN)
    private boolean optIn;

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.oldapi.models.cart.detip.DETipDetailsRequest", aVar, 2);
            l1Var.k("amount", true);
            l1Var.k(in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TYPE_OPTIN, true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            return new KSerializer[]{x.f88583a, h.f88527a};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            double dC = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            boolean z = true;
            int i2 = 0;
            boolean z2 = false;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    dC = aVarB.C(serialDescriptor, 0);
                    i2 |= 1;
                } else {
                    if (iO != 1) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    z2 = aVarB.z(serialDescriptor, 1);
                    i2 |= 2;
                }
            }
            aVarB.c(serialDescriptor);
            return new b(dC, i2, z2);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            b bVar = (b) obj;
            bVar.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            b.e(bVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public /* synthetic */ b(double d2, int i2, boolean z) {
        this.amount = (i2 & 1) == 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d2;
        if ((i2 & 2) == 0) {
            this.optIn = false;
        } else {
            this.optIn = z;
        }
    }

    public static final /* synthetic */ void e(b bVar, kotlinx.serialization.encoding.b bVar2, SerialDescriptor serialDescriptor) {
        if (bVar2.o(serialDescriptor) || Double.compare(bVar.amount, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != 0) {
            bVar2.E(serialDescriptor, 0, bVar.amount);
        }
        if (bVar2.o(serialDescriptor) || bVar.optIn) {
            bVar2.y(serialDescriptor, 1, bVar.optIn);
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getOptIn() {
        return this.optIn;
    }

    public final void c(double d2) {
        this.amount = d2;
    }

    public final void d(boolean z) {
        this.optIn = z;
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.oldapi.models.cart.detip.b$b, reason: collision with other inner class name and from kotlin metadata */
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

    public b() {
    }
}
