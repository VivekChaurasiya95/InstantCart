package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.instamart;

import com.swiggy.lynx.model.request.f;
import in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/instamart/IMInitPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class IMInitPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f65767c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f65768a;
    public final Map b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/instamart/IMInitPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/instamart/IMInitPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return IMInitPayload$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f65767c = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(6)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(7))};
    }

    public IMInitPayload(int i2, ArrayList arrayList, Map map) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, IMInitPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65768a = arrayList;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMInitPayload)) {
            return false;
        }
        IMInitPayload iMInitPayload = (IMInitPayload) obj;
        return Intrinsics.e(this.f65768a, iMInitPayload.f65768a) && Intrinsics.e(this.b, iMInitPayload.b);
    }

    public final int hashCode() {
        ArrayList arrayList = this.f65768a;
        return this.b.hashCode() + ((arrayList == null ? 0 : arrayList.hashCode()) * 31);
    }

    public final String toString() {
        return "IMInitPayload(analyticsFunnel=" + this.f65768a + ", sessionData=" + this.b + ")";
    }

    public IMInitPayload(ArrayList arrayList, LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        this.f65768a = arrayList;
        this.b = linkedHashMap;
    }
}
