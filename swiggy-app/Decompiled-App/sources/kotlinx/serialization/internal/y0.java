package kotlinx.serialization.internal;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes8.dex */
public final class y0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KSerializer f88587a;
    public final KSerializer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f88588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.serialization.descriptors.g f88589d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y0(final KSerializer kSerializer, final KSerializer kSerializer2, int i2) {
        this(kSerializer, kSerializer2, (byte) 0);
        this.f88588c = i2;
        final int i3 = 0;
        switch (i2) {
            case 1:
                kSerializer.getClass();
                kSerializer2.getClass();
                this(kSerializer, kSerializer2, (byte) 0);
                final int i4 = 1;
                this.f88589d = com.facebook.internal.x.t("kotlin.Pair", new SerialDescriptor[0], new Function1() { // from class: kotlinx.serialization.internal.w0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i5 = i4;
                        KSerializer kSerializer3 = kSerializer2;
                        KSerializer kSerializer4 = kSerializer;
                        kotlinx.serialization.descriptors.a aVar = (kotlinx.serialization.descriptors.a) obj;
                        switch (i5) {
                            case 0:
                                aVar.getClass();
                                SerialDescriptor descriptor = kSerializer4.getDescriptor();
                                EmptyList emptyList = EmptyList.f87280a;
                                aVar.a(PayU3DS2Constants.KEY, descriptor, emptyList);
                                aVar.a("value", kSerializer3.getDescriptor(), emptyList);
                                break;
                            default:
                                aVar.getClass();
                                SerialDescriptor descriptor2 = kSerializer4.getDescriptor();
                                EmptyList emptyList2 = EmptyList.f87280a;
                                aVar.a("first", descriptor2, emptyList2);
                                aVar.a("second", kSerializer3.getDescriptor(), emptyList2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                });
                break;
            default:
                kSerializer.getClass();
                kSerializer2.getClass();
                this.f88589d = com.facebook.internal.x.v("kotlin.collections.Map.Entry", kotlinx.serialization.descriptors.j.f88494d, new SerialDescriptor[0], new Function1() { // from class: kotlinx.serialization.internal.w0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i5 = i3;
                        KSerializer kSerializer3 = kSerializer2;
                        KSerializer kSerializer4 = kSerializer;
                        kotlinx.serialization.descriptors.a aVar = (kotlinx.serialization.descriptors.a) obj;
                        switch (i5) {
                            case 0:
                                aVar.getClass();
                                SerialDescriptor descriptor = kSerializer4.getDescriptor();
                                EmptyList emptyList = EmptyList.f87280a;
                                aVar.a(PayU3DS2Constants.KEY, descriptor, emptyList);
                                aVar.a("value", kSerializer3.getDescriptor(), emptyList);
                                break;
                            default:
                                aVar.getClass();
                                SerialDescriptor descriptor2 = kSerializer4.getDescriptor();
                                EmptyList emptyList2 = EmptyList.f87280a;
                                aVar.a("first", descriptor2, emptyList2);
                                aVar.a("second", kSerializer3.getDescriptor(), emptyList2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                });
                break;
        }
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        Object x0Var;
        SerialDescriptor descriptor = getDescriptor();
        kotlinx.serialization.encoding.a aVarB = decoder.b(descriptor);
        Object obj = a2.f88506a;
        Object objX = obj;
        Object objX2 = objX;
        while (true) {
            int iO = aVarB.o(getDescriptor());
            if (iO == -1) {
                if (objX == obj) {
                    throw new SerializationException("Element 'key' is missing");
                }
                if (objX2 == obj) {
                    throw new SerializationException("Element 'value' is missing");
                }
                switch (this.f88588c) {
                    case 0:
                        x0Var = new x0(objX, objX2);
                        break;
                    default:
                        x0Var = new Pair(objX, objX2);
                        break;
                }
                aVarB.c(descriptor);
                return x0Var;
            }
            if (iO == 0) {
                objX = aVarB.x(getDescriptor(), 0, this.f88587a, null);
            } else {
                if (iO != 1) {
                    throw new SerializationException(androidx.camera.camera2.internal.l.i(iO, "Invalid index: "));
                }
                objX2 = aVarB.x(getDescriptor(), 1, this.b, null);
            }
        }
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        switch (this.f88588c) {
            case 0:
                break;
        }
        return this.f88589d;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        Object key;
        Object value;
        kotlinx.serialization.encoding.b bVarB = encoder.b(getDescriptor());
        SerialDescriptor descriptor = getDescriptor();
        KSerializer kSerializer = this.f88587a;
        int i2 = this.f88588c;
        switch (i2) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                key = entry.getKey();
                break;
            default:
                Pair pair = (Pair) obj;
                pair.getClass();
                key = pair.f87263a;
                break;
        }
        bVarB.C(descriptor, 0, kSerializer, key);
        SerialDescriptor descriptor2 = getDescriptor();
        KSerializer kSerializer2 = this.b;
        switch (i2) {
            case 0:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                value = entry2.getValue();
                break;
            default:
                Pair pair2 = (Pair) obj;
                pair2.getClass();
                value = pair2.b;
                break;
        }
        bVarB.C(descriptor2, 1, kSerializer2, value);
        bVarB.c(getDescriptor());
    }

    public y0(KSerializer kSerializer, KSerializer kSerializer2, byte b) {
        this.f88587a = kSerializer;
        this.b = kSerializer2;
    }
}
