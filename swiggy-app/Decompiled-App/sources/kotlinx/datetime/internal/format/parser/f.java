package kotlinx.datetime.internal.format.parser;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f88378a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f88379c;

    public f(List list) {
        boolean z;
        boolean z2;
        int i2;
        list.getClass();
        this.f88378a = list;
        Iterator it = list.iterator();
        int i3 = 0;
        while (true) {
            int iIntValue = 1;
            if (!it.hasNext()) {
                break;
            }
            Integer num = ((c) it.next()).f88376a;
            if (num != null) {
                iIntValue = num.intValue();
            }
            i3 += iIntValue;
        }
        this.b = i3;
        List list2 = this.f88378a;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((c) it2.next()).f88376a == null) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        this.f88379c = z;
        List list3 = this.f88378a;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it3 = list3.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z2 = true;
                    break;
                }
                Integer num2 = ((c) it3.next()).f88376a;
                if (!((num2 != null ? num2.intValue() : Integer.MAX_VALUE) > 0)) {
                    z2 = false;
                    break;
                }
            }
        } else {
            z2 = true;
            break;
        }
        if (!z2) {
            com.google.gson.internal.c.t("Failed requirement.");
            throw null;
        }
        List list4 = this.f88378a;
        if ((list4 instanceof Collection) && list4.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it4 = list4.iterator();
            i2 = 0;
            while (it4.hasNext()) {
                if ((((c) it4.next()).f88376a == null) && (i2 = i2 + 1) < 0) {
                    a0.o();
                    throw null;
                }
            }
        }
        if (i2 <= 1) {
            return;
        }
        List list5 = this.f88378a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list5) {
            if (((c) obj).f88376a == null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((c) it5.next()).b);
        }
        kotlinx.io.a.q(com.appsflyer.internal.k.i("At most one variable-length numeric field in a row is allowed, but got several: ", ". Parsing is undefined: for example, with variable-length month number and variable-length day of month, '111' can be parsed as Jan 11th or Nov 1st.", arrayList2));
        throw null;
    }

    @Override // kotlinx.datetime.internal.format.parser.l
    public final Object a(b bVar, String str, int i2) {
        int i3 = this.b;
        if (i2 + i3 > str.length()) {
            return new g(i2, new in.swiggy.android.widget_item_textbanner.c(this, 26));
        }
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        while (ref$IntRef.f87427a + i2 < str.length() && org.jose4j.keys.a.a(str.charAt(ref$IntRef.f87427a + i2))) {
            ref$IntRef.f87427a++;
        }
        if (ref$IntRef.f87427a < i3) {
            return new g(i2, new in.swiggy.dls.componentkit.searchbar.hint.c(16, ref$IntRef, this));
        }
        List list = this.f88378a;
        int size = list.size();
        int i4 = 0;
        while (i4 < size) {
            Integer num = ((c) list.get(i4)).f88376a;
            int iIntValue = (num != null ? num.intValue() : (ref$IntRef.f87427a - i3) + 1) + i2;
            e eVarA = ((c) list.get(i4)).a(str, i2, iIntValue, bVar);
            if (eVarA != null) {
                return new g(i2, new com.moengage.richnotification.internal.b(str.subSequence(i2, iIntValue).toString(), this, i4, eVarA));
            }
            i4++;
            i2 = iIntValue;
        }
        return Integer.valueOf(i2);
    }

    public final String b() {
        List<c> list = this.f88378a;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        for (c cVar : list) {
            StringBuilder sb = new StringBuilder();
            Integer num = cVar.f88376a;
            sb.append(num == null ? "at least one digit" : num + " digits");
            sb.append(" for ");
            sb.append(cVar.b);
            arrayList.add(sb.toString());
        }
        boolean z = this.f88379c;
        int i2 = this.b;
        if (z) {
            return "a number with at least " + i2 + " digits: " + arrayList;
        }
        return "a number with exactly " + i2 + " digits: " + arrayList;
    }

    public final String toString() {
        return b();
    }
}
