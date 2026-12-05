package com.mixpanel.android.sessionreplay.models;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.mixpanel.android.sessionreplay.sensitive_views.AutoMaskedView;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.v0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f23649a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        b bVar = new b();
        f23649a = bVar;
        l1 l1Var = new l1("com.mixpanel.android.sessionreplay.models.MPSessionReplayConfig", bVar, 6);
        l1Var.k("wifiOnly", true);
        l1Var.k("flushInterval", true);
        l1Var.k("autoStartRecording", true);
        l1Var.k("recordingSessionsPercent", true);
        l1Var.k("autoMaskedViews", true);
        l1Var.k("enableLogging", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer kSerializer = d.f23654g[4];
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{hVar, v0.f88578a, hVar, kotlinx.serialization.internal.x.f88583a, kSerializer, hVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = d.f23654g;
        long jG = 0;
        double dC = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        Object obj = null;
        boolean z = true;
        Set set = null;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    z2 = aVarB.z(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    jG = aVarB.g(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    z3 = aVarB.z(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    dC = aVarB.C(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    set = (Set) aVarB.x(serialDescriptor, 4, kSerializerArr[4], set);
                    i2 |= 16;
                    break;
                case 5:
                    z4 = aVarB.z(serialDescriptor, 5);
                    i2 |= 32;
                    continue;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        d dVar = new d();
        if ((i2 & 1) == 0) {
            dVar.f23655a = true;
        } else {
            dVar.f23655a = z2;
        }
        if ((i2 & 2) == 0) {
            dVar.b = 10L;
        } else {
            dVar.b = jG;
        }
        if ((i2 & 4) == 0) {
            dVar.f23656c = true;
        } else {
            dVar.f23656c = z3;
        }
        if ((i2 & 8) == 0) {
            dVar.f23657d = 100.0d;
        } else {
            dVar.f23657d = dC;
        }
        if ((i2 & 16) == 0) {
            AutoMaskedView.Companion.getClass();
            dVar.f23658e = kotlin.collections.x.U(new AutoMaskedView[]{AutoMaskedView.Text, AutoMaskedView.Image, AutoMaskedView.Web});
        } else {
            dVar.f23658e = set;
        }
        if ((i2 & 32) == 0) {
            dVar.f23659f = false;
            return dVar;
        }
        dVar.f23659f = z4;
        return dVar;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d dVar = (d) obj;
        dVar.getClass();
        boolean z = dVar.f23659f;
        Set set = dVar.f23658e;
        double d2 = dVar.f23657d;
        boolean z2 = dVar.f23656c;
        long j2 = dVar.b;
        boolean z3 = dVar.f23655a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = d.f23654g;
        if (bVarB.o(serialDescriptor) || !z3) {
            bVarB.y(serialDescriptor, 0, z3);
        }
        if (bVarB.o(serialDescriptor) || j2 != 10) {
            bVarB.F(serialDescriptor, 1, j2);
        }
        if (bVarB.o(serialDescriptor) || !z2) {
            bVarB.y(serialDescriptor, 2, z2);
        }
        if (bVarB.o(serialDescriptor) || Double.compare(d2, 100.0d) != 0) {
            bVarB.E(serialDescriptor, 3, d2);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 4, kSerializerArr[4], set);
        } else {
            AutoMaskedView.Companion.getClass();
            if (!Intrinsics.e(set, kotlin.collections.x.U(new AutoMaskedView[]{AutoMaskedView.Text, AutoMaskedView.Image, AutoMaskedView.Web}))) {
                bVarB.C(serialDescriptor, 4, kSerializerArr[4], set);
            }
        }
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 5, z);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
