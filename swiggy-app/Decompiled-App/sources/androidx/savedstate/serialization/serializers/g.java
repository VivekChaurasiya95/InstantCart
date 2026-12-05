package androidx.savedstate.serialization.serializers;

import android.util.SparseArray;
import com.facebook.internal.x;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.q0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11976a;
    public final KSerializer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SerialDescriptor f11977c;

    public g(KSerializer kSerializer, int i2) {
        this.f11976a = i2;
        switch (i2) {
            case 1:
                kSerializer.getClass();
                KSerializer kSerializerSerializer = o.Companion.serializer(kSerializer);
                this.b = kSerializerSerializer;
                this.f11977c = kSerializerSerializer.getDescriptor();
                break;
            default:
                kSerializer.getClass();
                this.b = kSerializer;
                com.facebook.appevents.internal.e eVarD = kSerializer.getDescriptor().d();
                this.f11977c = eVarD instanceof kotlinx.serialization.descriptors.f ? x.h("kotlinx.coroutines.flow.MutableStateFlow", (kotlinx.serialization.descriptors.f) eVarD) : x.j("kotlinx.coroutines.flow.MutableStateFlow", kSerializer.getDescriptor());
                break;
        }
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2 = this.f11976a;
        KSerializer kSerializer = this.b;
        switch (i2) {
            case 0:
                return kotlinx.coroutines.flow.i.a(decoder.D(kSerializer));
            default:
                o oVar = (o) decoder.D(kSerializer);
                List list = oVar.f11986a;
                int size = list.size();
                List list2 = oVar.b;
                if (size != list2.size()) {
                    com.google.gson.internal.c.t("Failed requirement.");
                    return null;
                }
                SparseArray sparseArray = new SparseArray(list.size());
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    sparseArray.append(((Number) list.get(i3)).intValue(), list2.get(i3));
                }
                return sparseArray;
        }
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        switch (this.f11976a) {
            case 0:
                break;
        }
        return this.f11977c;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        int i2 = this.f11976a;
        KSerializer kSerializer = this.b;
        switch (i2) {
            case 0:
                c0 c0Var = (c0) obj;
                c0Var.getClass();
                encoder.e(kSerializer, ((q0) c0Var).getValue());
                break;
            default:
                SparseArray sparseArray = (SparseArray) obj;
                sparseArray.getClass();
                int size = sparseArray.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList.add(Integer.valueOf(sparseArray.keyAt(i3)));
                }
                int size2 = sparseArray.size();
                ArrayList arrayList2 = new ArrayList(size2);
                for (int i4 = 0; i4 < size2; i4++) {
                    arrayList2.add(sparseArray.valueAt(i4));
                }
                encoder.e(kSerializer, new o(arrayList, arrayList2));
                break;
        }
    }
}
