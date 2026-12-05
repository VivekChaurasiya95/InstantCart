package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88507a = 1;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f88508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f88509d;

    public b0(Object obj, String str) {
        obj.getClass();
        this.f88508c = obj;
        this.f88509d = EmptyList.f87280a;
        this.b = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new androidx.compose.animation.core.d(21, str, this));
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2 = this.f88507a;
        Object obj = this.f88508c;
        switch (i2) {
            case 0:
                Enum[] enumArr = (Enum[]) obj;
                int iF = decoder.f(getDescriptor());
                if (iF >= 0 && iF < enumArr.length) {
                    return enumArr[iF];
                }
                throw new SerializationException(iF + " is not among valid " + getDescriptor().i() + " enum values, values size is " + enumArr.length);
            default:
                SerialDescriptor descriptor = getDescriptor();
                kotlinx.serialization.encoding.a aVarB = decoder.b(descriptor);
                int iO = aVarB.o(getDescriptor());
                if (iO != -1) {
                    throw new SerializationException(androidx.camera.camera2.internal.l.i(iO, "Unexpected index "));
                }
                aVarB.c(descriptor);
                return obj;
        }
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        switch (this.f88507a) {
            case 0:
                break;
        }
        return (SerialDescriptor) this.b.getF87262a();
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        switch (this.f88507a) {
            case 0:
                Enum r5 = (Enum) obj;
                r5.getClass();
                Enum[] enumArr = (Enum[]) this.f88508c;
                int iD = kotlin.collections.x.D(enumArr, r5);
                if (iD != -1) {
                    encoder.l(getDescriptor(), iD);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(r5);
                String strI = getDescriptor().i();
                String string = Arrays.toString(enumArr);
                string.getClass();
                sb.append(" is not a valid enum ");
                sb.append(strI);
                sb.append(", must be one of ");
                sb.append(string);
                throw new SerializationException(sb.toString());
            default:
                obj.getClass();
                encoder.b(getDescriptor()).c(getDescriptor());
                return;
        }
    }

    public String toString() {
        switch (this.f88507a) {
            case 0:
                return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().i() + '>';
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b0(String str, Object obj, Annotation[] annotationArr) {
        this(obj, str);
        obj.getClass();
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.f88509d = listAsList;
    }

    public b0(String str, Enum[] enumArr) {
        str.getClass();
        enumArr.getClass();
        this.f88508c = enumArr;
        this.b = LazyKt.lazy(new androidx.compose.animation.core.d(20, this, str));
    }
}
