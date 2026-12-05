package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0002\u0007\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\f\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/d1;", "", "<init>", "()V", "", "planID", "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "b", "(Ljava/lang/Integer;)V", "getPlanID$annotations", "quantity", "getQuantity", "c", "getQuantity$annotations", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final class d1 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("plan_id")
    private Integer planID;

    @SerializedName("quantity")
    private Integer quantity;

    public static final /* synthetic */ class a implements kotlinx.serialization.internal.f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.oldapi.models.cart.SubscriptionCartItem", aVar, 2);
            l1Var.k("plan_id", true);
            l1Var.k("quantity", true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            kotlinx.serialization.internal.o0 o0Var = kotlinx.serialization.internal.o0.f88561a;
            return new KSerializer[]{com.facebook.appevents.j.x(o0Var), com.facebook.appevents.j.x(o0Var)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            boolean z = true;
            int i2 = 0;
            Integer num = null;
            Integer num2 = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    num = (Integer) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.o0.f88561a, num);
                    i2 |= 1;
                } else {
                    if (iO != 1) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    num2 = (Integer) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.o0.f88561a, num2);
                    i2 |= 2;
                }
            }
            aVarB.c(serialDescriptor);
            return new d1(i2, num, num2);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            d1 d1Var = (d1) obj;
            d1Var.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            d1.d(d1Var, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public /* synthetic */ d1(int i2, Integer num, Integer num2) {
        if ((i2 & 1) == 0) {
            this.planID = null;
        } else {
            this.planID = num;
        }
        if ((i2 & 2) == 0) {
            this.quantity = null;
        } else {
            this.quantity = num2;
        }
    }

    public static final /* synthetic */ void d(d1 d1Var, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || d1Var.planID != null) {
            bVar.i(serialDescriptor, 0, kotlinx.serialization.internal.o0.f88561a, d1Var.planID);
        }
        if (!bVar.o(serialDescriptor) && d1Var.quantity == null) {
            return;
        }
        bVar.i(serialDescriptor, 1, kotlinx.serialization.internal.o0.f88561a, d1Var.quantity);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getPlanID() {
        return this.planID;
    }

    public final void b(Integer num) {
        this.planID = num;
    }

    public final void c() {
        this.quantity = 1;
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.oldapi.models.cart.d1$b, reason: from kotlin metadata */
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

    public d1() {
    }
}
