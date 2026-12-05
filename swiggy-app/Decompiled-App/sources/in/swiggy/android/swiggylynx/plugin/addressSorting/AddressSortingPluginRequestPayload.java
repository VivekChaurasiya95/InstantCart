package in.swiggy.android.swiggylynx.plugin.addressSorting;

import com.swiggy.lynx.model.request.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/addressSorting/AddressSortingPluginRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class AddressSortingPluginRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AddressSortingPluginSourceLocation f64936a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/addressSorting/AddressSortingPluginRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/addressSorting/AddressSortingPluginRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return AddressSortingPluginRequestPayload$$serializer.INSTANCE;
        }
    }

    public AddressSortingPluginRequestPayload(int i2, AddressSortingPluginSourceLocation addressSortingPluginSourceLocation) {
        if ((i2 & 1) == 0) {
            this.f64936a = null;
        } else {
            this.f64936a = addressSortingPluginSourceLocation;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AddressSortingPluginRequestPayload) && Intrinsics.e(this.f64936a, ((AddressSortingPluginRequestPayload) obj).f64936a);
    }

    public final int hashCode() {
        AddressSortingPluginSourceLocation addressSortingPluginSourceLocation = this.f64936a;
        if (addressSortingPluginSourceLocation == null) {
            return 0;
        }
        return addressSortingPluginSourceLocation.hashCode();
    }

    public final String toString() {
        return "AddressSortingPluginRequestPayload(sourceLocation=" + this.f64936a + ")";
    }
}
