package androidx.savedstate.serialization.serializers;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class n {
    @NotNull
    public final <T> KSerializer serializer(@NotNull final KSerializer kSerializer) {
        kSerializer.getClass();
        return new f0(kSerializer) { // from class: androidx.savedstate.serialization.serializers.m

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ KSerializer f11983a;

            @NotNull
            private final SerialDescriptor descriptor;

            {
                kSerializer.getClass();
                l1 l1Var = new l1("androidx.savedstate.serialization.serializers.SparseArraySerializer.SparseArraySurrogate", this, 2);
                l1Var.k(UserMetadata.KEYDATA_FILENAME, false);
                l1Var.k("values", false);
                this.descriptor = l1Var;
                this.f11983a = kSerializer;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlinx.serialization.internal.f0
            public final KSerializer[] childSerializers() {
                return new KSerializer[]{o.f11984c[0].getF87262a(), new kotlinx.serialization.internal.e(this.f11983a, 0)};
            }

            @Override // kotlinx.serialization.b
            public final Object deserialize(Decoder decoder) {
                SerialDescriptor serialDescriptor = this.descriptor;
                kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
                Lazy[] lazyArr = o.f11984c;
                boolean z = true;
                int i2 = 0;
                List list = null;
                List list2 = null;
                while (z) {
                    int iO = aVarB.o(serialDescriptor);
                    if (iO == -1) {
                        z = false;
                    } else if (iO == 0) {
                        list = (List) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), list);
                        i2 |= 1;
                    } else {
                        if (iO != 1) {
                            com.google.gson.internal.c.f(iO);
                            return null;
                        }
                        list2 = (List) aVarB.x(serialDescriptor, 1, new kotlinx.serialization.internal.e(this.f11983a, 0), list2);
                        i2 |= 2;
                    }
                }
                aVarB.c(serialDescriptor);
                return new o(i2, list, list2);
            }

            @Override // kotlinx.serialization.h, kotlinx.serialization.b
            public final SerialDescriptor getDescriptor() {
                return this.descriptor;
            }

            @Override // kotlinx.serialization.h
            public final void serialize(Encoder encoder, Object obj) {
                o oVar = (o) obj;
                oVar.getClass();
                SerialDescriptor serialDescriptor = this.descriptor;
                kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
                bVarB.C(serialDescriptor, 0, (kotlinx.serialization.h) o.f11984c[0].getF87262a(), oVar.f11986a);
                bVarB.C(serialDescriptor, 1, new kotlinx.serialization.internal.e(this.f11983a, 0), oVar.b);
                bVarB.c(serialDescriptor);
            }

            @Override // kotlinx.serialization.internal.f0
            public final KSerializer[] typeParametersSerializers() {
                return new KSerializer[]{this.f11983a};
            }
        };
    }
}
