package in.swiggy.android.imshoppinglist.shoppingListV2.listing.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.android.material.internal.e;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.imOverlay.multivariant.viewmodel.j;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00032\u00020\u00012\u00020\u0002:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/imshoppinglist/shoppingListV2/listing/data/UpdateShoppingListModel;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "Companion", "in/swiggy/android/imshoppinglist/shoppingListV2/listing/data/b", "in/swiggy/android/imshoppinglist/shoppingListV2/listing/data/c", "im-shopping-list"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class UpdateShoppingListModel implements Serializable, Parcelable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f53088d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53089a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f53090c;

    @NotNull
    public static final c Companion = new c();

    @NotNull
    public static final Parcelable.Creator<UpdateShoppingListModel> CREATOR = new e(17);

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f53088d = new Lazy[]{null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new j(22)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new j(23))};
    }

    public /* synthetic */ UpdateShoppingListModel(int i2, String str, List list, List list2) {
        if (2 != (i2 & 2)) {
            a2.b(i2, 2, b.f53093a.getDescriptor());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.f53089a = null;
        } else {
            this.f53089a = str;
        }
        this.b = list;
        if ((i2 & 4) == 0) {
            this.f53090c = null;
        } else {
            this.f53090c = list2;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateShoppingListModel)) {
            return false;
        }
        UpdateShoppingListModel updateShoppingListModel = (UpdateShoppingListModel) obj;
        return Intrinsics.e(this.f53089a, updateShoppingListModel.f53089a) && Intrinsics.e(this.b, updateShoppingListModel.b) && Intrinsics.e(this.f53090c, updateShoppingListModel.f53090c);
    }

    public final int hashCode() {
        String str = this.f53089a;
        int iD = l.d((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        List list = this.f53090c;
        return iD + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return a1.m(a1.q("UpdateShoppingListModel(listId=", this.f53089a, ", items=", this.b, ", listNameSuggestions="), this.f53090c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f53089a);
        Iterator itR = x0.r(this.b, parcel);
        while (itR.hasNext()) {
            parcel.writeParcelable((Parcelable) itR.next(), i2);
        }
        parcel.writeStringList(this.f53090c);
    }

    public UpdateShoppingListModel(String str, ArrayList arrayList, List list) {
        this.f53089a = str;
        this.b = arrayList;
        this.f53090c = list;
    }

    public /* synthetic */ UpdateShoppingListModel(ArrayList arrayList, List list, int i2) {
        this((String) null, arrayList, (i2 & 4) != 0 ? null : list);
    }
}
