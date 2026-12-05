package in.swiggy.android.swiggylynx.model.address.edit;

import com.swiggy.lynx.model.request.f;
import in.swiggy.android.searchresults.aisearchloader.b;
import java.util.List;
import java.util.Map;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/model/address/edit/EditAddressRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class EditAddressRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy[] f64882g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LynxAddressData f64883a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FormField f64884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OperationType f64885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AddressFormLynxConfig f64886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f64887f;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/model/address/edit/EditAddressRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/model/address/edit/EditAddressRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return EditAddressRequestPayload$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f64882g = new Lazy[]{null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new b(13)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new b(14)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new b(15)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new b(16))};
    }

    public EditAddressRequestPayload(int i2, LynxAddressData lynxAddressData, List list, FormField formField, OperationType operationType, AddressFormLynxConfig addressFormLynxConfig, Map map) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, EditAddressRequestPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f64883a = lynxAddressData;
        if ((i2 & 2) == 0) {
            this.b = EmptyList.f87280a;
        } else {
            this.b = list;
        }
        if ((i2 & 4) == 0) {
            this.f64884c = null;
        } else {
            this.f64884c = formField;
        }
        if ((i2 & 8) == 0) {
            this.f64885d = null;
        } else {
            this.f64885d = operationType;
        }
        if ((i2 & 16) == 0) {
            this.f64886e = null;
        } else {
            this.f64886e = addressFormLynxConfig;
        }
        if ((i2 & 32) == 0) {
            this.f64887f = null;
        } else {
            this.f64887f = map;
        }
    }
}
