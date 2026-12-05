package in.swiggy.android.food.pageviewmodels;

import androidx.collection.d1;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import in.swiggy.android.mndutils.navigation.r0;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50929a;
    public final /* synthetic */ y b;

    public /* synthetic */ e(y yVar, int i2) {
        this.f50929a = i2;
        this.b = yVar;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00fa  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA2;
        int i2 = this.f50929a;
        boolean z = true;
        UIType uITypeO = null;
        y yVar = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                yVar.q4().i(str, str2, true);
                return Unit.f87273a;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                yVar.v3.f(iIntValue);
                yVar.w3.f(iIntValue2);
                return Unit.f87273a;
            case 2:
                ObservableArrayList observableArrayList = yVar.t3;
                int iIntValue3 = ((Integer) obj).intValue();
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj2;
                aVar.getClass();
                if (aVar instanceof in.swiggy.android.discovery.viewmodels.e) {
                    in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = ((in.swiggy.android.discovery.viewmodels.e) aVar).l2;
                    UIType uITypeO2 = (bVar2 == null || (aVarA2 = bVar2.a()) == null) ? null : aVarA2.o();
                    UIType uIType = UIType.SWIGGY_AI;
                    if (uITypeO2 == uIType) {
                        Object objW = CollectionsKt.W(iIntValue3, observableArrayList);
                        in.swiggy.android.discovery.viewmodels.e eVar = objW instanceof in.swiggy.android.discovery.viewmodels.e ? (in.swiggy.android.discovery.viewmodels.e) objW : null;
                        if (eVar != null && (bVar = eVar.l2) != null && (aVarA = bVar.a()) != null) {
                            uITypeO = aVarA.o();
                        }
                        if (uITypeO == uIType) {
                            Iterable iterableL0 = CollectionsKt.L0(observableArrayList);
                            if ((iterableL0 instanceof Collection) && ((Collection) iterableL0).isEmpty()) {
                                z = false;
                            } else {
                                Iterator it = iterableL0.iterator();
                                while (true) {
                                    d1 d1Var = (d1) it;
                                    if (((Iterator) d1Var.f2116c).hasNext()) {
                                        IndexedValue indexedValue = (IndexedValue) d1Var.next();
                                        int i3 = indexedValue.f87283a;
                                        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) indexedValue.b;
                                        if (i3 == iIntValue3 || !(aVar2 instanceof in.swiggy.android.discovery.viewmodels.e)) {
                                        }
                                    }
                                }
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                int iIntValue4 = ((Integer) obj).intValue();
                int iIntValue5 = ((Integer) obj2).intValue();
                ObservableInt observableInt = yVar.o4;
                observableInt.f(iIntValue4);
                yVar.p4.f(iIntValue5);
                observableInt.b();
                return Unit.f87273a;
            case 4:
                String str3 = (String) obj;
                HashMap map = (HashMap) obj2;
                str3.getClass();
                map.getClass();
                yVar.S.setValue(new in.swiggy.android.commons.utils.l(new r0(str3, null, map)));
                return Unit.f87273a;
            case 5:
                String str4 = (String) obj;
                String str5 = (String) obj2;
                str4.getClass();
                str5.getClass();
                yVar.q4().i(str4, str5, false);
                Integer num = yVar.u;
                yVar.Y6(num != null ? num.intValue() : 0);
                return Unit.f87273a;
            default:
                yVar.U.setValue(new in.swiggy.android.commons.utils.l(new v(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue())));
                return Unit.f87273a;
        }
    }
}
