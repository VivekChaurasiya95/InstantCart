package kotlinx.serialization;

import androidx.camera.camera2.internal.l;
import com.facebook.internal.x;
import java.util.Arrays;
import java.util.List;
import kotlin.Triple;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.j1;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88460a = 0;
    public final KSerializer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f88461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f88462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SerialDescriptor f88463e;

    public a(kotlin.jvm.internal.f fVar, KSerializer kSerializer, KSerializer[] kSerializerArr) {
        this.f88461c = fVar;
        this.b = kSerializer;
        List listAsList = Arrays.asList(kSerializerArr);
        listAsList.getClass();
        this.f88462d = listAsList;
        in.swiggy.dls.componentkit.orderitemcard.ui.c cVar = new in.swiggy.dls.componentkit.orderitemcard.ui.c(this, 23);
        this.f88463e = new kotlinx.serialization.descriptors.b(x.v("kotlinx.serialization.ContextualSerializer", kotlinx.serialization.descriptors.h.b, new SerialDescriptor[0], cVar), fVar);
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2 = this.f88460a;
        KSerializer kSerializer = this.b;
        Object obj = this.f88461c;
        Object obj2 = this.f88462d;
        switch (i2) {
            case 0:
                kotlin.jvm.internal.f fVar = (kotlin.jvm.internal.f) obj;
                KSerializer kSerializerB = decoder.a().b(fVar, (List) obj2);
                if (kSerializerB != null) {
                    kSerializer = kSerializerB;
                } else if (kSerializer == null) {
                    throw new SerializationException(j1.f(fVar));
                }
                return decoder.D(kSerializer);
            default:
                kotlinx.serialization.descriptors.g gVar = (kotlinx.serialization.descriptors.g) this.f88463e;
                kotlinx.serialization.encoding.a aVarB = decoder.b(gVar);
                Object obj3 = a2.f88506a;
                Object objX = obj3;
                Object objX2 = objX;
                Object objX3 = objX2;
                while (true) {
                    int iO = aVarB.o(gVar);
                    if (iO == -1) {
                        aVarB.c(gVar);
                        if (objX == obj3) {
                            throw new SerializationException("Element 'first' is missing");
                        }
                        if (objX2 == obj3) {
                            throw new SerializationException("Element 'second' is missing");
                        }
                        if (objX3 != obj3) {
                            return new Triple(objX, objX2, objX3);
                        }
                        throw new SerializationException("Element 'third' is missing");
                    }
                    if (iO == 0) {
                        objX = aVarB.x(gVar, 0, kSerializer, null);
                    } else if (iO == 1) {
                        objX2 = aVarB.x(gVar, 1, (KSerializer) obj, null);
                    } else {
                        if (iO != 2) {
                            throw new SerializationException(l.i(iO, "Unexpected index "));
                        }
                        objX3 = aVarB.x(gVar, 2, (KSerializer) obj2, null);
                    }
                }
                break;
        }
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        switch (this.f88460a) {
            case 0:
                return (kotlinx.serialization.descriptors.b) this.f88463e;
            default:
                return (kotlinx.serialization.descriptors.g) this.f88463e;
        }
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        int i2 = this.f88460a;
        Object obj2 = this.f88462d;
        Object obj3 = this.f88461c;
        KSerializer kSerializer = this.b;
        switch (i2) {
            case 0:
                obj.getClass();
                kotlin.jvm.internal.f fVar = (kotlin.jvm.internal.f) obj3;
                KSerializer kSerializerB = encoder.a().b(fVar, (List) obj2);
                if (kSerializerB != null) {
                    kSerializer = kSerializerB;
                } else if (kSerializer == null) {
                    throw new SerializationException(j1.f(fVar));
                }
                encoder.e(kSerializer, obj);
                return;
            default:
                Triple triple = (Triple) obj;
                triple.getClass();
                kotlinx.serialization.descriptors.g gVar = (kotlinx.serialization.descriptors.g) this.f88463e;
                kotlinx.serialization.encoding.b bVarB = encoder.b(gVar);
                bVarB.C(gVar, 0, kSerializer, triple.f87271a);
                bVarB.C(gVar, 1, (KSerializer) obj3, triple.b);
                bVarB.C(gVar, 2, (KSerializer) obj2, triple.f87272c);
                bVarB.c(gVar);
                return;
        }
    }

    public a(KSerializer kSerializer, KSerializer kSerializer2, KSerializer kSerializer3) {
        kSerializer.getClass();
        kSerializer2.getClass();
        kSerializer3.getClass();
        this.b = kSerializer;
        this.f88461c = kSerializer2;
        this.f88462d = kSerializer3;
        this.f88463e = x.t("kotlin.Triple", new SerialDescriptor[0], new in.swiggy.dls.componentkit.orderitemcard.ui.c(this, 26));
    }
}
