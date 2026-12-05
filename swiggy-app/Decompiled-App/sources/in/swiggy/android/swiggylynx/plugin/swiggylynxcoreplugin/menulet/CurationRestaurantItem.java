package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.n;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u00072\u00020\u0001:\u0002\b\u0007R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\t"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/menulet/CurationRestaurantItem;", "", "Lkotlinx/serialization/json/l;", "a", "Lkotlinx/serialization/json/l;", "()Lkotlinx/serialization/json/l;", "info", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CurationRestaurantItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("info")
    private final l info;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/menulet/CurationRestaurantItem$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/menulet/CurationRestaurantItem;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return CurationRestaurantItem$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CurationRestaurantItem(int i2, l lVar) {
        if ((i2 & 1) == 0) {
            this.info = null;
        } else {
            this.info = lVar;
        }
    }

    public static final /* synthetic */ void b(CurationRestaurantItem curationRestaurantItem, b bVar, SerialDescriptor serialDescriptor) {
        if (!bVar.o(serialDescriptor) && curationRestaurantItem.info == null) {
            return;
        }
        bVar.i(serialDescriptor, 0, n.f88699a, curationRestaurantItem.info);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final l getInfo() {
        return this.info;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CurationRestaurantItem) && Intrinsics.e(this.info, ((CurationRestaurantItem) obj).info);
    }

    public final int hashCode() {
        l lVar = this.info;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    public final String toString() {
        return "CurationRestaurantItem(info=" + this.info + ")";
    }

    public CurationRestaurantItem() {
        this.info = null;
    }
}
