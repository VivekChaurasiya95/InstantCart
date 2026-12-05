package in.swiggy.android.accounts.dataModel;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f29575a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f29575a = aVar;
        l1 l1Var = new l1("in.swiggy.android.accounts.dataModel.AccountReferAndEarnData", aVar, 3);
        l1Var.k("enable_referral_flow", false);
        l1Var.k("account_entry_point_title", false);
        l1Var.k("account_entry_point_subtitle", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        e eVar = e.f29578a;
        return new KSerializer[]{h.f88527a, eVar, eVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        g gVar = null;
        g gVar2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                z2 = aVarB.z(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                gVar = (g) aVarB.x(serialDescriptor, 1, e.f29578a, gVar);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                gVar2 = (g) aVarB.x(serialDescriptor, 2, e.f29578a, gVar2);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, z2, gVar, gVar2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.y(serialDescriptor, 0, cVar.f29576a);
        e eVar = e.f29578a;
        bVarB.C(serialDescriptor, 1, eVar, cVar.b);
        bVarB.C(serialDescriptor, 2, eVar, cVar.f29577c);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
