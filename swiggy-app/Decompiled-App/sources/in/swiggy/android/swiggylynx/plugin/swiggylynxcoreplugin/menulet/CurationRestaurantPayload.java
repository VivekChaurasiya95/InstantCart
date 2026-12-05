package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet;

import com.google.gson.annotations.SerializedName;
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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \r2\u00020\u0001:\u0002\u000e\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\u000b¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/menulet/CurationRestaurantPayload;", "", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/menulet/CurationRestaurantItem;", "a", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/menulet/CurationRestaurantItem;", "b", "()Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/menulet/CurationRestaurantItem;", "restaurant", "", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/menulet/CurationDishItem;", "Ljava/util/List;", "()Ljava/util/List;", "dishes", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CurationRestaurantPayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f65782c = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(12))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("restaurant")
    private final CurationRestaurantItem restaurant;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("dishes")
    private final List<CurationDishItem> dishes;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/menulet/CurationRestaurantPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/menulet/CurationRestaurantPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return CurationRestaurantPayload$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CurationRestaurantPayload(int i2, CurationRestaurantItem curationRestaurantItem, List list) {
        if ((i2 & 1) == 0) {
            this.restaurant = null;
        } else {
            this.restaurant = curationRestaurantItem;
        }
        if ((i2 & 2) == 0) {
            this.dishes = null;
        } else {
            this.dishes = list;
        }
    }

    public static final /* synthetic */ void c(CurationRestaurantPayload curationRestaurantPayload, b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || curationRestaurantPayload.restaurant != null) {
            bVar.i(serialDescriptor, 0, CurationRestaurantItem$$serializer.INSTANCE, curationRestaurantPayload.restaurant);
        }
        if (!bVar.o(serialDescriptor) && curationRestaurantPayload.dishes == null) {
            return;
        }
        bVar.i(serialDescriptor, 1, (h) f65782c[1].getF87262a(), curationRestaurantPayload.dishes);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getDishes() {
        return this.dishes;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CurationRestaurantItem getRestaurant() {
        return this.restaurant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CurationRestaurantPayload)) {
            return false;
        }
        CurationRestaurantPayload curationRestaurantPayload = (CurationRestaurantPayload) obj;
        return Intrinsics.e(this.restaurant, curationRestaurantPayload.restaurant) && Intrinsics.e(this.dishes, curationRestaurantPayload.dishes);
    }

    public final int hashCode() {
        CurationRestaurantItem curationRestaurantItem = this.restaurant;
        int iHashCode = (curationRestaurantItem == null ? 0 : curationRestaurantItem.hashCode()) * 31;
        List<CurationDishItem> list = this.dishes;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "CurationRestaurantPayload(restaurant=" + this.restaurant + ", dishes=" + this.dishes + ")";
    }

    public CurationRestaurantPayload() {
        this.restaurant = null;
        this.dishes = null;
    }
}
