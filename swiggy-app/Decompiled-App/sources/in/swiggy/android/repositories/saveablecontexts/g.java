package in.swiggy.android.repositories.saveablecontexts;

import android.location.Location;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.address.model.AddressSortingWeight;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.collections.e0;
import kotlin.jvm.internal.Ref$DoubleRef;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f62852a;

    public g(in.swiggy.android.repositories.interfaces.a aVar) {
        aVar.getClass();
        this.f62852a = aVar;
    }

    public static double a(Address address, in.swiggy.koordinates.core.e eVar, AddressSortingWeight addressSortingWeight) {
        address.getClass();
        eVar.getClass();
        Location location = new Location("");
        location.setLatitude(eVar.f85061a);
        location.setLongitude(eVar.b);
        double dDistanceTo = ((double) location.distanceTo(address.Y())) / 1000.0d;
        Ref$DoubleRef ref$DoubleRef = new Ref$DoubleRef();
        ref$DoubleRef.f87425a = Double.MAX_VALUE;
        Double dB = addressSortingWeight != null ? addressSortingWeight.getLocationWeight() : null;
        Integer sortScore = address.getSortScore();
        Double dA = addressSortingWeight != null ? addressSortingWeight.getAddressWeight() : null;
        if (dB != null && sortScore != null && dA != null) {
            double dDoubleValue = dB.doubleValue();
            ref$DoubleRef.f87425a = (((double) sortScore.intValue()) * dA.doubleValue()) + (dDistanceTo * dDoubleValue);
        }
        return ref$DoubleRef.f87425a;
    }

    public final ArrayList b(in.swiggy.koordinates.core.e eVar, ArrayList arrayList, AddressSortingWeight addressSortingWeight) {
        f fVar;
        eVar.getClass();
        in.swiggy.android.repositories.interfaces.a aVar = this.f62852a;
        ArrayList arrayList2 = arrayList == null ? new ArrayList(((f) aVar).p()) : new ArrayList(arrayList);
        if (addressSortingWeight != null || (addressSortingWeight = (fVar = (f) aVar).o()) != null) {
            e0.t(arrayList2, new androidx.camera.core.internal.compat.workaround.a(new in.swiggy.android.instamartcommons.fragments.b(this, eVar, addressSortingWeight), 4));
            return arrayList2;
        }
        fVar.getClass();
        Collections.sort(arrayList2, new androidx.camera.core.internal.compat.workaround.a(fVar, 3));
        return arrayList2;
    }
}
