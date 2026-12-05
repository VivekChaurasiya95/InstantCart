package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet;

import com.google.gson.annotations.SerializedName;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.h;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \b2\u00020\u0001:\u0002\t\bR$\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\n"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/menulet/CurationCollectionPayload;", "Lcom/swiggy/lynx/model/request/f;", "", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/menulet/CurationRestaurantPayload;", "a", "Ljava/util/List;", "()Ljava/util/List;", "data", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CurationCollectionPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] b = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(11))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("data")
    private final List<CurationRestaurantPayload> data;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/menulet/CurationCollectionPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/menulet/CurationCollectionPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return CurationCollectionPayload$$serializer.INSTANCE;
        }
    }

    public CurationCollectionPayload(int i2, List list) {
        if ((i2 & 1) == 0) {
            this.data = null;
        } else {
            this.data = list;
        }
    }

    public static final /* synthetic */ void b(CurationCollectionPayload curationCollectionPayload, b bVar, SerialDescriptor serialDescriptor) {
        f.write$Self(curationCollectionPayload, bVar, serialDescriptor);
        if (!bVar.o(serialDescriptor) && curationCollectionPayload.data == null) {
            return;
        }
        bVar.i(serialDescriptor, 0, (h) b[0].getF87262a(), curationCollectionPayload.data);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getData() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CurationCollectionPayload) && Intrinsics.e(this.data, ((CurationCollectionPayload) obj).data);
    }

    public final int hashCode() {
        List<CurationRestaurantPayload> list = this.data;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("CurationCollectionPayload(data=", ")", this.data);
    }

    public CurationCollectionPayload() {
        this.data = null;
    }
}
