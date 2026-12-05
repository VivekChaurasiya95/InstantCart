package in.swiggy.android.swiggylynx.plugin.dash.instamart;

import com.swiggy.lynx.model.request.f;
import in.swiggy.android.tejas.im.feature.model.GetIMCartResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dash/instamart/InstamartUpdateLocalCartPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartUpdateLocalCartPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GetIMCartResponse f65209a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dash/instamart/InstamartUpdateLocalCartPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dash/instamart/InstamartUpdateLocalCartPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return InstamartUpdateLocalCartPayload$$serializer.INSTANCE;
        }
    }

    public InstamartUpdateLocalCartPayload(int i2, GetIMCartResponse getIMCartResponse) {
        if ((i2 & 1) == 0) {
            this.f65209a = null;
        } else {
            this.f65209a = getIMCartResponse;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InstamartUpdateLocalCartPayload) && Intrinsics.e(this.f65209a, ((InstamartUpdateLocalCartPayload) obj).f65209a);
    }

    public final int hashCode() {
        GetIMCartResponse getIMCartResponse = this.f65209a;
        if (getIMCartResponse == null) {
            return 0;
        }
        return getIMCartResponse.hashCode();
    }

    public final String toString() {
        return "InstamartUpdateLocalCartPayload(data=" + this.f65209a + ")";
    }
}
