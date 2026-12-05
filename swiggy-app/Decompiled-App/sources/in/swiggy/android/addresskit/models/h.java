package in.swiggy.android.addresskit.models;

import com.facebook.appevents.j;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f29946a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        h hVar = new h();
        f29946a = hVar;
        l1 l1Var = new l1("in.swiggy.android.addresskit.models.NudgeActions", hVar, 3);
        l1Var.k("type", false);
        l1Var.k("target_field", false);
        l1Var.k("suggested_value", false);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = NudgeActions.$childSerializers;
        return new KSerializer[]{lazyArr[0].getF87262a(), lazyArr[1].getF87262a(), j.x(z1.f88597a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = NudgeActions.$childSerializers;
        boolean z = true;
        int i2 = 0;
        NudgeActionType nudgeActionType = null;
        NudgeActionTarget nudgeActionTarget = null;
        String str = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                nudgeActionType = (NudgeActionType) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), nudgeActionType);
                i2 |= 1;
            } else if (iO == 1) {
                nudgeActionTarget = (NudgeActionTarget) aVarB.x(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), nudgeActionTarget);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                str = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new NudgeActions(i2, nudgeActionType, nudgeActionTarget, str, null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        NudgeActions nudgeActions = (NudgeActions) obj;
        nudgeActions.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        NudgeActions.write$Self$address_kit(nudgeActions, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
