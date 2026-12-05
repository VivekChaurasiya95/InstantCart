package in.swiggy.android.swiggylynx.plugin.addressSorting;

import java.util.List;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/addressSorting/AddressSortingPluginResponsePayload;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class AddressSortingPluginResponsePayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f64937c = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.searchresults.aisearchloader.b(22))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64938a;
    public final List b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/addressSorting/AddressSortingPluginResponsePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/addressSorting/AddressSortingPluginResponsePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return AddressSortingPluginResponsePayload$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ AddressSortingPluginResponsePayload(String str, int i2, List list) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, AddressSortingPluginResponsePayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f64938a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddressSortingPluginResponsePayload)) {
            return false;
        }
        AddressSortingPluginResponsePayload addressSortingPluginResponsePayload = (AddressSortingPluginResponsePayload) obj;
        return Intrinsics.e(this.f64938a, addressSortingPluginResponsePayload.f64938a) && Intrinsics.e(this.b, addressSortingPluginResponsePayload.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f64938a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("AddressSortingPluginResponsePayload(enableCxAppAddressSorting=", this.f64938a, ", addresses=", this.b, ")");
    }

    public AddressSortingPluginResponsePayload(String str, List list) {
        list.getClass();
        this.f64938a = str;
        this.b = list;
    }
}
