package in.swiggy.android.widget.rig.compose;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77919a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f77920c;

    public /* synthetic */ x(int i2, List list, Function2 function2) {
        this.f77919a = i2;
        this.f77920c = function2;
        this.b = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77919a;
        List list = this.b;
        Function2 function2 = this.f77920c;
        switch (i2) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                return ((in.swiggy.android.widget.grid.open.item.v4.compose.a) function2).invoke(Integer.valueOf(iIntValue), list.get(iIntValue));
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                return ((in.swiggy.android.widget.grid.open.item.v4.compose.a) function2).invoke(Integer.valueOf(iIntValue2), list.get(iIntValue2));
            case 2:
                int iIntValue3 = ((Number) obj).intValue();
                return ((in.swiggy.android.widget.grid.open.item.v4.compose.a) function2).invoke(Integer.valueOf(iIntValue3), list.get(iIntValue3));
            case 3:
                int iIntValue4 = ((Number) obj).intValue();
                return ((in.swiggy.android.widget.restaurant.collection.header.compose.a) function2).invoke(Integer.valueOf(iIntValue4), list.get(iIntValue4));
            case 4:
                int iIntValue5 = ((Number) obj).intValue();
                return ((in.swiggy.android.widget.grid.open.item.v4.compose.a) function2).invoke(Integer.valueOf(iIntValue5), list.get(iIntValue5));
            default:
                int iIntValue6 = ((Number) obj).intValue();
                return ((in.swiggy.android.widget.grid.open.item.v4.compose.a) function2).invoke(Integer.valueOf(iIntValue6), ((ArrayList) list).get(iIntValue6));
        }
    }
}
