package in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels;

import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.q;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f80268a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f80269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f80270d;

    public c(DoTextInfoV2 doTextInfoV2, ArrayList arrayList, q qVar, ArrayList arrayList2) {
        this.f80268a = doTextInfoV2;
        this.b = arrayList;
        this.f80269c = qVar;
        this.f80270d = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f80268a.equals(cVar.f80268a) && this.b.equals(cVar.b) && this.f80269c.equals(cVar.f80269c) && this.f80270d.equals(cVar.f80270d);
    }

    public final int hashCode() {
        return this.f80270d.hashCode() + ((this.f80269c.hashCode() + androidx.activity.a.c(this.b, this.f80268a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "PayModalOfferItemDataModel(header=" + this.f80268a + ", offerInfoList=" + this.b + ", scrollConfig=" + this.f80269c + ", nextBestOfferInfoList=" + this.f80270d + ")";
    }
}
