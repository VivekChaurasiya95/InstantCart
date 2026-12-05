package in.swiggy.android.swiggylynx.plugin.cart.address.add;

import com.swiggy.lynx.model.request.f;
import in.swiggy.android.searchresults.aisearchloader.b;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/address/add/AddNewAddressRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class AddNewAddressRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f65001e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65002a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UserContext f65003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f65004d;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/address/add/AddNewAddressRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/cart/address/add/AddNewAddressRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return AddNewAddressRequestPayload$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f65001e = new Lazy[]{null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new b(24)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new b(25))};
    }

    public AddNewAddressRequestPayload(int i2, String str, String str2, UserContext userContext, List list) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, AddNewAddressRequestPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65002a = str;
        this.b = str2;
        if ((i2 & 4) == 0) {
            this.f65003c = null;
        } else {
            this.f65003c = userContext;
        }
        if ((i2 & 8) == 0) {
            this.f65004d = EmptyList.f87280a;
        } else {
            this.f65004d = list;
        }
    }
}
