package in.swiggy.android.tejas.oldapi.models.order;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u0000 \u00102\u00020\u0001:\u0002\u0011\rR(\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u0012\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u0012\u0004\b\u000f\u0010\t\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/order/c;", "", "", "", "restaurantCategory", "Ljava/util/List;", "getRestaurantCategory", "()Ljava/util/List;", "getRestaurantCategory$annotations", "()V", "Lin/swiggy/android/tejas/oldapi/models/order/b;", "categoryAttributes", "Lin/swiggy/android/tejas/oldapi/models/order/b;", "b", "()Lin/swiggy/android/tejas/oldapi/models/order/b;", "getCategoryAttributes$annotations", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class c {
    private final b categoryAttributes;
    private final List<String> restaurantCategory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.tejas.im.feature.model.localinstamartitem.a(3)), null};

    public /* synthetic */ c(int i2, List list, b bVar) {
        if ((i2 & 1) == 0) {
            this.restaurantCategory = null;
        } else {
            this.restaurantCategory = list;
        }
        if ((i2 & 2) == 0) {
            this.categoryAttributes = null;
        } else {
            this.categoryAttributes = bVar;
        }
    }

    public static final /* synthetic */ void c(c cVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (bVar.o(serialDescriptor) || cVar.restaurantCategory != null) {
            bVar.i(serialDescriptor, 0, lazyArr[0].getF87262a(), cVar.restaurantCategory);
        }
        if (!bVar.o(serialDescriptor) && cVar.categoryAttributes == null) {
            return;
        }
        bVar.i(serialDescriptor, 1, b.a.INSTANCE, cVar.categoryAttributes);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getCategoryAttributes() {
        return this.categoryAttributes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.restaurantCategory, cVar.restaurantCategory) && Intrinsics.e(this.categoryAttributes, cVar.categoryAttributes);
    }

    public final int hashCode() {
        List<String> list = this.restaurantCategory;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        b bVar = this.categoryAttributes;
        return iHashCode + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        return "CategoryInfo(restaurantCategory=" + this.restaurantCategory + ", categoryAttributes=" + this.categoryAttributes + ")";
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.oldapi.models.order.c$b, reason: from kotlin metadata */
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

    public c() {
        this.restaurantCategory = null;
        this.categoryAttributes = null;
    }
}
