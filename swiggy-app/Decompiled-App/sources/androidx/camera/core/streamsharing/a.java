package androidx.camera.core.streamsharing;

import android.util.Rational;
import androidx.collection.g0;
import androidx.compose.foundation.o1;
import androidx.compose.ui.node.b0;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.semantics.t;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import in.swiggy.android.instamart_tooltip_kit.n1;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.NavSection;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1889a;
    public final Object b;

    public a(Comparator comparator) {
        this.f1889a = 2;
        b0 b0Var = f0.S;
        this.b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i2 = this.f1889a;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                Rational rational = (Rational) obj2;
                Rational rational2 = (Rational) obj3;
                float fFloatValue = ((Rational) obj).floatValue();
                float fFloatValue2 = rational2.floatValue();
                float f2 = fFloatValue > fFloatValue2 ? fFloatValue2 / fFloatValue : fFloatValue / fFloatValue2;
                float fFloatValue3 = rational.floatValue();
                float fFloatValue4 = rational2.floatValue();
                return Float.compare(fFloatValue3 > fFloatValue4 ? fFloatValue4 / fFloatValue3 : fFloatValue3 / fFloatValue4, f2);
            case 1:
                o1 o1Var = (o1) obj3;
                return ((Comparable) o1Var.invoke(obj)).compareTo((Comparable) o1Var.invoke(obj2));
            case 2:
                int iCompare = ((Comparator) obj3).compare(obj, obj2);
                return iCompare != 0 ? iCompare : f0.V.compare(((t) obj).f8247c, ((t) obj2).f8247c);
            case 3:
                int iCompare2 = ((a) obj3).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : Integer.valueOf(((t) obj).f8250f).compareTo(Integer.valueOf(((t) obj2).f8250f));
            case 4:
                g0 g0Var = (g0) obj3;
                return Float.valueOf(g0Var.c(((Map.Entry) obj2).getKey())).compareTo(Float.valueOf(g0Var.c(((Map.Entry) obj).getKey())));
            case 5:
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj3;
                int iCompareTo = Boolean.valueOf(materialButton.n).compareTo(Boolean.valueOf(materialButton2.n));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton2)));
            case 6:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj3;
                Integer num = (Integer) linkedHashMap.get(((NavSection) obj).getTabEntity().getData().getId());
                Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE);
                Integer num2 = (Integer) linkedHashMap.get(((NavSection) obj2).getTabEntity().getData().getId());
                return numValueOf.compareTo(Integer.valueOf(num2 != null ? num2.intValue() : Integer.MAX_VALUE));
            case 7:
                int iCompare3 = ((in.swiggy.android.feature.address.a) obj3).compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : Long.valueOf(((in.swiggy.koordinates.core.a) obj2).f85043d).compareTo(Long.valueOf(((in.swiggy.koordinates.core.a) obj).f85043d));
            case 8:
                List list = (List) obj3;
                return Integer.valueOf(CollectionsKt.X(list, ((Address) obj).getId())).compareTo(Integer.valueOf(CollectionsKt.X(list, ((Address) obj2).getId())));
            case 9:
                LinkedHashMap linkedHashMap2 = ((in.swiggy.android.feature.crosspollination.a) obj3).b;
                return kotlin.comparisons.a.b((Comparable) linkedHashMap2.get((String) obj), (Comparable) linkedHashMap2.get((String) obj2));
            case 10:
                LinkedHashMap linkedHashMap3 = ((in.swiggy.android.feature.dbbpopup.datamanager.d) obj3).b;
                in.swiggy.android.feature.dbbpopup.datamanager.c cVar = (in.swiggy.android.feature.dbbpopup.datamanager.c) linkedHashMap3.get((String) obj);
                Long lValueOf = cVar != null ? Long.valueOf(cVar.f48284a) : null;
                in.swiggy.android.feature.dbbpopup.datamanager.c cVar2 = (in.swiggy.android.feature.dbbpopup.datamanager.c) linkedHashMap3.get((String) obj2);
                return kotlin.comparisons.a.b(lValueOf, cVar2 != null ? Long.valueOf(cVar2.f48284a) : null);
            case 11:
                int iCompare4 = ((n1) obj3).compare(obj, obj2);
                return iCompare4 != 0 ? iCompare4 : Integer.valueOf(((Number) ((Pair) obj).b).intValue()).compareTo(Integer.valueOf(((Number) ((Pair) obj2).b).intValue()));
            case 12:
                int iCompare5 = ((n1) obj3).compare(obj, obj2);
                return iCompare5 != 0 ? iCompare5 : Integer.valueOf(((Number) ((Pair) obj).b).intValue()).compareTo(Integer.valueOf(((Number) ((Pair) obj2).b).intValue()));
            case 13:
                int iCompare6 = ((in.swiggy.android.feature.address.a) obj3).compare(obj, obj2);
                return iCompare6 != 0 ? iCompare6 : ((in.swiggy.android.composer.feature.addressHalfCard.data.a) obj).b.compareTo(((in.swiggy.android.composer.feature.addressHalfCard.data.a) obj2).b);
            default:
                int iCompare7 = ((in.swiggy.koordinates.addressDefaulting.impl.c) obj3).compare(obj, obj2);
                return iCompare7 != 0 ? iCompare7 : Long.valueOf(((in.swiggy.koordinates.core.a) obj2).f85043d).compareTo(Long.valueOf(((in.swiggy.koordinates.core.a) obj).f85043d));
        }
    }

    public /* synthetic */ a(Object obj, int i2) {
        this.f1889a = i2;
        this.b = obj;
    }
}
