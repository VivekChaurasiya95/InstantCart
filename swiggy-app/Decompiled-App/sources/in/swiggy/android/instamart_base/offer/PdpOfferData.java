package in.swiggy.android.instamart_base.offer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.android.material.internal.f;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.instamart.config.s;
import in.swiggy.android.instamart_base.product.EmiInfo;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.instamart_base.product.OfferPanel;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00032\u00020\u00012\u00020\u0002:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/instamart_base/offer/PdpOfferData;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "Companion", "in/swiggy/android/instamart_base/offer/a", "in/swiggy/android/instamart_base/offer/b", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class PdpOfferData implements Serializable, Parcelable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f54201d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EmiInfo f54202a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f54203c;

    @NotNull
    public static final b Companion = new b();

    @NotNull
    public static final Parcelable.Creator<PdpOfferData> CREATOR = new f(17);

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f54201d = new Lazy[]{null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(7)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(8))};
    }

    public /* synthetic */ PdpOfferData(int i2, EmiInfo emiInfo, List list, List list2) {
        if (2 != (i2 & 2)) {
            a2.b(i2, 2, a.f54204a.getDescriptor());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.f54202a = null;
        } else {
            this.f54202a = emiInfo;
        }
        this.b = list;
        if ((i2 & 4) == 0) {
            this.f54203c = null;
        } else {
            this.f54203c = list2;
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
        if (!(obj instanceof PdpOfferData)) {
            return false;
        }
        PdpOfferData pdpOfferData = (PdpOfferData) obj;
        return Intrinsics.e(this.f54202a, pdpOfferData.f54202a) && Intrinsics.e(this.b, pdpOfferData.b) && Intrinsics.e(this.f54203c, pdpOfferData.f54203c);
    }

    public final int hashCode() {
        EmiInfo emiInfo = this.f54202a;
        int iD = l.d((emiInfo == null ? 0 : emiInfo.hashCode()) * 31, 31, this.b);
        List list = this.f54203c;
        return iD + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PdpOfferData(emiInfo=");
        sb.append(this.f54202a);
        sb.append(", offerPanels=");
        sb.append(this.b);
        sb.append(", offerCallout=");
        return a1.m(sb, this.f54203c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        EmiInfo emiInfo = this.f54202a;
        if (emiInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            emiInfo.writeToParcel(parcel, i2);
        }
        Iterator itR = x0.r(this.b, parcel);
        while (itR.hasNext()) {
            ((OfferPanel) itR.next()).writeToParcel(parcel, i2);
        }
        List list = this.f54203c;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        Iterator itN = j4.n(parcel, 1, list);
        while (itN.hasNext()) {
            ((OfferCallout) itN.next()).writeToParcel(parcel, i2);
        }
    }

    public PdpOfferData(EmiInfo emiInfo, ArrayList arrayList, ArrayList arrayList2) {
        this.f54202a = emiInfo;
        this.b = arrayList;
        this.f54203c = arrayList2;
    }
}
