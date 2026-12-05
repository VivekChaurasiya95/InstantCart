package in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.dagger.n0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f80266a;
    public final DoTextInfoV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80267c;

    public b(ArrayList arrayList, DoTextInfoV2 doTextInfoV2, String str) {
        this.f80266a = arrayList;
        this.b = doTextInfoV2;
        this.f80267c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f80266a.equals(bVar.f80266a) && this.b.equals(bVar.b) && Intrinsics.e(this.f80267c, bVar.f80267c);
    }

    public final int hashCode() {
        int iA = n0.a(this.b, this.f80266a.hashCode() * 31, 31);
        String str = this.f80267c;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PayModalOfferDataModel(offerList=");
        sb.append(this.f80266a);
        sb.append(", extraInfo=");
        sb.append(this.b);
        sb.append(", lottieUrl=");
        return l.v(sb, this.f80267c, ")");
    }
}
