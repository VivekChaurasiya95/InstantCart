package in.swiggy.android.feature.rating.viewmodel;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50014a;
    public final /* synthetic */ f b;

    public /* synthetic */ e(f fVar, int i2) {
        this.f50014a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f50014a;
        f fVar = this.b;
        String str = (String) obj;
        switch (i2) {
            case 0:
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                int length = str2.length();
                LinkedHashMap linkedHashMap = fVar.I;
                if (length == 0) {
                    linkedHashMap.remove(str);
                } else {
                    linkedHashMap.put(str, str2);
                }
                fVar.a4();
                break;
            case 1:
                Float f2 = (Float) obj2;
                float fFloatValue = f2.floatValue();
                str.getClass();
                LinkedHashMap linkedHashMap2 = fVar.H;
                if (fFloatValue == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    linkedHashMap2.remove(str);
                } else {
                    linkedHashMap2.put(str, f2);
                }
                fVar.a4();
                break;
            case 2:
                Float f3 = (Float) obj2;
                float fFloatValue2 = f3.floatValue();
                str.getClass();
                LinkedHashMap linkedHashMap3 = fVar.G;
                if (fFloatValue2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    linkedHashMap3.remove(str);
                } else {
                    linkedHashMap3.put(str, f3);
                }
                fVar.a4();
                break;
            case 3:
                String str3 = (String) obj2;
                str.getClass();
                str3.getClass();
                LinkedHashMap linkedHashMap4 = fVar.N;
                if (!linkedHashMap4.containsKey(str)) {
                    linkedHashMap4.put(str, new ArrayList());
                }
                Object obj3 = linkedHashMap4.get(str);
                obj3.getClass();
                if (!((List) obj3).contains(str3)) {
                    Object obj4 = linkedHashMap4.get(str);
                    obj4.getClass();
                    ((List) obj4).add(str3);
                }
                fVar.a4();
                break;
            default:
                String str4 = (String) obj2;
                str.getClass();
                str4.getClass();
                LinkedHashMap linkedHashMap5 = fVar.N;
                List list = (List) linkedHashMap5.get(str);
                if (list != null) {
                    list.remove(str4);
                }
                List list2 = (List) linkedHashMap5.get(str);
                if (list2 != null && list2.isEmpty()) {
                    linkedHashMap5.remove(str);
                }
                fVar.a4();
                break;
        }
        return Unit.f87273a;
    }
}
