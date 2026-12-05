package in.swiggy.android.commonsui.view.illustration;

import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f32857a = "";
    public final LinkedHashMap b = new LinkedHashMap();

    public final n a(int i2, String str, String str2) {
        m mVar;
        Object next;
        LinkedHashMap linkedHashMap = this.b;
        str.getClass();
        try {
            if (!Intrinsics.e(this.f32857a, str)) {
                this.f32857a = str;
                kotlinx.serialization.json.r rVar = t.f32023a;
                rVar.getClass();
                j jVar = (j) rVar.b(str, com.facebook.appevents.j.x(j.Companion.serializer()));
                if (jVar != null) {
                    List list = jVar.f32849a;
                    List<f> list2 = jVar.b;
                    if (list2 != null) {
                        for (f fVar : list2) {
                            List list3 = fVar.f32845a;
                            if (list3 != null) {
                                Iterator it = list3.iterator();
                                while (it.hasNext()) {
                                    int iIntValue = ((Number) it.next()).intValue();
                                    List<r> list4 = fVar.b;
                                    if (list4 != null) {
                                        for (r rVar2 : list4) {
                                            String str3 = iIntValue + "_" + rVar2.f32859a;
                                            m mVar2 = null;
                                            Object obj = null;
                                            if (list != null) {
                                                Iterator it2 = list.iterator();
                                                do {
                                                    if (!it2.hasNext()) {
                                                        next = null;
                                                        break;
                                                    }
                                                    next = it2.next();
                                                } while (!Intrinsics.e(rVar2.b, ((m) next).f32852a));
                                                mVar = (m) next;
                                            } else {
                                                mVar = null;
                                            }
                                            if (list != null) {
                                                for (Object obj2 : list) {
                                                    if (Intrinsics.e(rVar2.f32860c, ((m) obj2).f32852a)) {
                                                        obj = obj2;
                                                        break;
                                                    }
                                                }
                                                mVar2 = (m) obj;
                                            }
                                            linkedHashMap.put(str3, new n(mVar, mVar2));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            w.h("InternalNetworkErrorMessageHelper", e2.getMessage());
        }
        return (n) linkedHashMap.get(i2 + "_" + str2);
    }
}
