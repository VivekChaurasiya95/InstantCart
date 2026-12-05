package in.swiggy.android.tejas.feature.search.request.srp;

import androidx.appcompat.widget.a1;
import com.facebook.appevents.j;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u0000 \u00122\u00020\u0001:\u0002\u0013\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/feature/search/request/srp/b;", "", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "", "Lin/swiggy/android/tejas/feature/search/request/srp/c;", "facet_info", "Ljava/util/List;", "getFacet_info", "()Ljava/util/List;", "Lin/swiggy/android/tejas/feature/search/request/srp/f;", "range", "Lin/swiggy/android/tejas/feature/search/request/srp/f;", "getRange", "()Lin/swiggy/android/tejas/feature/search/request/srp/f;", "Companion", "a", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class b {

    @SerializedName("facet_info")
    private final List<c> facet_info;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("range")
    private final f range;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.systemcheck.tools.c(24)), null};

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.search.request.srp.FacetRequestGroup", aVar, 3);
            l1Var.k("id", false);
            l1Var.k("facet_info", false);
            l1Var.k("range", true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            return new KSerializer[]{z1.f88597a, j.x((KSerializer) b.$childSerializers[1].getF87262a()), j.x(f.a.INSTANCE)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            Lazy[] lazyArr = b.$childSerializers;
            boolean z = true;
            int i2 = 0;
            String strM = null;
            List list = null;
            f fVar = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                } else if (iO == 1) {
                    list = (List) aVarB.n(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), list);
                    i2 |= 2;
                } else {
                    if (iO != 2) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    fVar = (f) aVarB.n(serialDescriptor, 2, f.a.INSTANCE, fVar);
                    i2 |= 4;
                }
            }
            aVarB.c(serialDescriptor);
            return new b(i2, strM, list, fVar);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            b bVar = (b) obj;
            bVar.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            b.b(bVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public /* synthetic */ b(int i2, String str, List list, f fVar) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        this.facet_info = list;
        if ((i2 & 4) == 0) {
            this.range = null;
        } else {
            this.range = fVar;
        }
    }

    public static final /* synthetic */ void b(b bVar, kotlinx.serialization.encoding.b bVar2, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        bVar2.z(serialDescriptor, 0, bVar.id);
        bVar2.i(serialDescriptor, 1, lazyArr[1].getF87262a(), bVar.facet_info);
        if (!bVar2.o(serialDescriptor) && bVar.range == null) {
            return;
        }
        bVar2.i(serialDescriptor, 2, f.a.INSTANCE, bVar.range);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.id, bVar.id) && Intrinsics.e(this.facet_info, bVar.facet_info) && Intrinsics.e(this.range, bVar.range);
    }

    public final int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        List<c> list = this.facet_info;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        f fVar = this.range;
        return iHashCode2 + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        List<c> list = this.facet_info;
        f fVar = this.range;
        StringBuilder sbQ = a1.q("FacetRequestGroup(id=", str, ", facet_info=", list, ", range=");
        sbQ.append(fVar);
        sbQ.append(")");
        return sbQ.toString();
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.search.request.srp.b$b, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }

    public b(String str, ArrayList arrayList, f fVar) {
        str.getClass();
        this.id = str;
        this.facet_info = arrayList;
        this.range = fVar;
    }
}
