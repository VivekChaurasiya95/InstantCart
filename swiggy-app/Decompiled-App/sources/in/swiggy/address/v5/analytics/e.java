package in.swiggy.address.v5.analytics;

import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f28946a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        e eVar = new e();
        f28946a = eVar;
        l1 l1Var = new l1("in.swiggy.address.v5.analytics.AddressPinPageEventRequest", eVar, 14);
        l1Var.k("selectedAddress", false);
        l1Var.k("editingAddress", false);
        l1Var.k("cxGpsLat", false);
        l1Var.k("cxGpsLng", false);
        l1Var.k("gpsAccuracy", false);
        l1Var.k("cxPinDistance", false);
        l1Var.k("pinLat", false);
        l1Var.k("pinLng", false);
        l1Var.k("gpsState", false);
        l1Var.k("originalPin", false);
        l1Var.k("pinMovementCounter", false);
        l1Var.k("poiContext", false);
        l1Var.k("zoomFactor", false);
        l1Var.k("addressFlowType", false);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = g.o;
        a aVar = a.f28943a;
        x xVar = x.f88583a;
        e0 e0Var = e0.f88518a;
        return new KSerializer[]{com.facebook.appevents.j.x(aVar), com.facebook.appevents.j.x(aVar), com.facebook.appevents.j.x(xVar), com.facebook.appevents.j.x(xVar), com.facebook.appevents.j.x(xVar), com.facebook.appevents.j.x(e0Var), com.facebook.appevents.j.x(xVar), com.facebook.appevents.j.x(xVar), com.facebook.appevents.j.x((KSerializer) lazyArr[8].getF87262a()), com.facebook.appevents.j.x(kotlinx.serialization.internal.h.f88527a), o0.f88561a, i.f28959a, com.facebook.appevents.j.x(e0Var), lazyArr[13].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = g.o;
        Float f2 = null;
        k kVar = null;
        Boolean bool = null;
        GpsState gpsState = null;
        AddressFlowType addressFlowType = null;
        Double d2 = null;
        int i2 = 0;
        c cVar = null;
        c cVar2 = null;
        Double d3 = null;
        Double d4 = null;
        Double d5 = null;
        Float f3 = null;
        Double d6 = null;
        boolean z = true;
        int iK = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    kVar = kVar;
                    f2 = f2;
                    break;
                case 0:
                    cVar = (c) aVarB.n(serialDescriptor, 0, a.f28943a, cVar);
                    i2 |= 1;
                    kVar = kVar;
                    f2 = f2;
                    break;
                case 1:
                    f2 = f2;
                    cVar2 = (c) aVarB.n(serialDescriptor, 1, a.f28943a, cVar2);
                    i2 |= 2;
                    cVar = cVar;
                    f2 = f2;
                    break;
                case 2:
                    d3 = (Double) aVarB.n(serialDescriptor, 2, x.f88583a, d3);
                    i2 |= 4;
                    cVar = cVar;
                    cVar2 = cVar2;
                    break;
                case 3:
                    d4 = (Double) aVarB.n(serialDescriptor, 3, x.f88583a, d4);
                    i2 |= 8;
                    cVar = cVar;
                    cVar2 = cVar2;
                    break;
                case 4:
                    d5 = (Double) aVarB.n(serialDescriptor, 4, x.f88583a, d5);
                    i2 |= 16;
                    cVar = cVar;
                    cVar2 = cVar2;
                    break;
                case 5:
                    f3 = (Float) aVarB.n(serialDescriptor, 5, e0.f88518a, f3);
                    i2 |= 32;
                    cVar = cVar;
                    cVar2 = cVar2;
                    break;
                case 6:
                    d6 = (Double) aVarB.n(serialDescriptor, 6, x.f88583a, d6);
                    i2 |= 64;
                    cVar = cVar;
                    cVar2 = cVar2;
                    break;
                case 7:
                    d2 = (Double) aVarB.n(serialDescriptor, 7, x.f88583a, d2);
                    i2 |= 128;
                    cVar = cVar;
                    cVar2 = cVar2;
                    break;
                case 8:
                    gpsState = (GpsState) aVarB.n(serialDescriptor, 8, (kotlinx.serialization.b) lazyArr[8].getF87262a(), gpsState);
                    i2 |= 256;
                    cVar = cVar;
                    cVar2 = cVar2;
                    break;
                case 9:
                    bool = (Boolean) aVarB.n(serialDescriptor, 9, kotlinx.serialization.internal.h.f88527a, bool);
                    i2 |= 512;
                    cVar = cVar;
                    cVar2 = cVar2;
                    break;
                case 10:
                    iK = aVarB.k(serialDescriptor, 10);
                    i2 |= 1024;
                    cVar = cVar;
                    break;
                case 11:
                    kVar = (k) aVarB.x(serialDescriptor, 11, i.f28959a, kVar);
                    i2 |= Barcode.FORMAT_PDF417;
                    cVar = cVar;
                    cVar2 = cVar2;
                    break;
                case 12:
                    f2 = (Float) aVarB.n(serialDescriptor, 12, e0.f88518a, f2);
                    i2 |= 4096;
                    cVar = cVar;
                    cVar2 = cVar2;
                    break;
                case 13:
                    addressFlowType = (AddressFlowType) aVarB.x(serialDescriptor, 13, (kotlinx.serialization.b) lazyArr[13].getF87262a(), addressFlowType);
                    i2 |= 8192;
                    cVar = cVar;
                    cVar2 = cVar2;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        k kVar2 = kVar;
        aVarB.c(serialDescriptor);
        return new g(i2, cVar, cVar2, d3, d4, d5, f3, d6, d2, gpsState, bool, iK, kVar2, f2, addressFlowType);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        g gVar = (g) obj;
        gVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = g.o;
        a aVar = a.f28943a;
        bVarB.i(serialDescriptor, 0, aVar, gVar.f28947a);
        bVarB.i(serialDescriptor, 1, aVar, gVar.b);
        x xVar = x.f88583a;
        bVarB.i(serialDescriptor, 2, xVar, gVar.f28948c);
        bVarB.i(serialDescriptor, 3, xVar, gVar.f28949d);
        bVarB.i(serialDescriptor, 4, xVar, gVar.f28950e);
        e0 e0Var = e0.f88518a;
        bVarB.i(serialDescriptor, 5, e0Var, gVar.f28951f);
        bVarB.i(serialDescriptor, 6, xVar, gVar.f28952g);
        bVarB.i(serialDescriptor, 7, xVar, gVar.f28953h);
        bVarB.i(serialDescriptor, 8, (kotlinx.serialization.h) lazyArr[8].getF87262a(), gVar.f28954i);
        bVarB.i(serialDescriptor, 9, kotlinx.serialization.internal.h.f88527a, gVar.f28955j);
        bVarB.u(10, gVar.f28956k, serialDescriptor);
        bVarB.C(serialDescriptor, 11, i.f28959a, gVar.f28957l);
        bVarB.i(serialDescriptor, 12, e0Var, gVar.f28958m);
        bVarB.C(serialDescriptor, 13, (kotlinx.serialization.h) lazyArr[13].getF87262a(), gVar.n);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
