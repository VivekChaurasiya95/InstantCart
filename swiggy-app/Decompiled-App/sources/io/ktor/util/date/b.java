package io.ktor.util.date;

import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.h;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f86260a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        b bVar = new b();
        f86260a = bVar;
        l1 l1Var = new l1("io.ktor.util.date.GMTDate", bVar, 9);
        l1Var.k("seconds", false);
        l1Var.k("minutes", false);
        l1Var.k("hours", false);
        l1Var.k("dayOfWeek", false);
        l1Var.k("dayOfMonth", false);
        l1Var.k("dayOfYear", false);
        l1Var.k(EntityTileTextContainer.MONTH, false);
        l1Var.k("year", false);
        l1Var.k("timestamp", false);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = d.f86261j;
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{o0Var, o0Var, o0Var, lazyArr[3].getF87262a(), o0Var, o0Var, lazyArr[6].getF87262a(), o0Var, v0.f88578a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = d.f86261j;
        Object obj = null;
        int i2 = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        int iK4 = 0;
        int iK5 = 0;
        int iK6 = 0;
        WeekDay weekDay = null;
        long jG = 0;
        boolean z = true;
        Month month = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iK = aVarB.k(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    iK2 = aVarB.k(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    iK3 = aVarB.k(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    weekDay = (WeekDay) aVarB.x(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), weekDay);
                    i2 |= 8;
                    break;
                case 4:
                    iK4 = aVarB.k(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    iK5 = aVarB.k(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    month = (Month) aVarB.x(serialDescriptor, 6, (kotlinx.serialization.b) lazyArr[6].getF87262a(), month);
                    i2 |= 64;
                    break;
                case 7:
                    iK6 = aVarB.k(serialDescriptor, 7);
                    i2 |= 128;
                    continue;
                case 8:
                    jG = aVarB.g(serialDescriptor, 8);
                    i2 |= 256;
                    continue;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new d(i2, iK, iK2, iK3, weekDay, iK4, iK5, month, iK6, jG);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d dVar = (d) obj;
        dVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = d.f86261j;
        bVarB.u(0, dVar.f86262a, serialDescriptor);
        bVarB.u(1, dVar.b, serialDescriptor);
        bVarB.u(2, dVar.f86263c, serialDescriptor);
        bVarB.C(serialDescriptor, 3, (h) lazyArr[3].getF87262a(), dVar.f86264d);
        bVarB.u(4, dVar.f86265e, serialDescriptor);
        bVarB.u(5, dVar.f86266f, serialDescriptor);
        bVarB.C(serialDescriptor, 6, (h) lazyArr[6].getF87262a(), dVar.f86267g);
        bVarB.u(7, dVar.f86268h, serialDescriptor);
        bVarB.F(serialDescriptor, 8, dVar.f86269i);
        bVarB.c(serialDescriptor);
    }
}
