package in.swiggy.android.tejas.commons.oldapi.models.menu;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0005\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/menu/DishCustomisation;", "Ljava/io/Serializable;", "", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/AddonVariantCombination;", "variantCombination", "Ljava/util/List;", "c", "()Ljava/util/List;", "addonCombination", "a", "", "isAvailable", "Z", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Z", "", "vegClassifier", "Ljava/lang/String;", "getVegClassifier", "()Ljava/lang/String;", "", "price", "D", "b", "()D", "", "quantity", "Ljava/lang/Integer;", "getQuantity", "()Ljava/lang/Integer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DishCustomisation implements Serializable {

    @NotNull
    private final List<AddonVariantCombination> addonCombination;
    private final boolean isAvailable;
    private final double price;
    private final Integer quantity;

    @NotNull
    private final List<AddonVariantCombination> variantCombination;

    @NotNull
    private final String vegClassifier;

    public DishCustomisation(ArrayList arrayList, ArrayList arrayList2, boolean z, String str, double d2, Integer num) {
        str.getClass();
        this.variantCombination = arrayList;
        this.addonCombination = arrayList2;
        this.isAvailable = z;
        this.vegClassifier = str;
        this.price = d2;
        this.quantity = num;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getAddonCombination() {
        return this.addonCombination;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getVariantCombination() {
        return this.variantCombination;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DishCustomisation)) {
            return false;
        }
        DishCustomisation dishCustomisation = (DishCustomisation) obj;
        return Intrinsics.e(this.variantCombination, dishCustomisation.variantCombination) && Intrinsics.e(this.addonCombination, dishCustomisation.addonCombination) && this.isAvailable == dishCustomisation.isAvailable && Intrinsics.e(this.vegClassifier, dishCustomisation.vegClassifier) && Double.compare(this.price, dishCustomisation.price) == 0 && Intrinsics.e(this.quantity, dishCustomisation.quantity);
    }

    public final int hashCode() {
        int iB = a1.b(this.price, w.b(w.c(l.d(this.variantCombination.hashCode() * 31, 31, this.addonCombination), 31, this.isAvailable), 31, this.vegClassifier), 31);
        Integer num = this.quantity;
        return iB + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        List<AddonVariantCombination> list = this.variantCombination;
        List<AddonVariantCombination> list2 = this.addonCombination;
        boolean z = this.isAvailable;
        String str = this.vegClassifier;
        double d2 = this.price;
        Integer num = this.quantity;
        StringBuilder sbN = k.n(list, list2, "DishCustomisation(variantCombination=", ", addonCombination=", ", isAvailable=");
        androidx.compose.ui.unit.a.B(sbN, z, ", vegClassifier=", str, ", price=");
        sbN.append(d2);
        sbN.append(", quantity=");
        sbN.append(num);
        sbN.append(")");
        return sbN.toString();
    }
}
