package in.swiggy.android.dodigitalmenu.curation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.sequences.s;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    @NotNull
    private static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f45875a = a0.j("alcohol", "bar", "beer", "beverage", "cocktail", "drink", "liquor", "spirit", "whisky", "wine");

    public static void a(List list, int i2, LinkedHashMap linkedHashMap, ArrayList arrayList) {
        Object obj;
        kotlin.sequences.f fVar = new kotlin.sequences.f(s.f(CollectionsKt.L(list), DigitalMenuCandidateSelector$selectDishMatches$1.b));
        int i3 = 0;
        while (fVar.hasNext()) {
            String str = (String) fVar.next();
            if (i3 >= i2 || arrayList.size() >= 25) {
                return;
            }
            Collection collectionValues = linkedHashMap.values();
            collectionValues.getClass();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : collectionValues) {
                String string = StringsKt.u0(((a) obj2).f45874a.b).toString();
                Locale locale = Locale.ROOT;
                String lowerCase = string.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = StringsKt.u0(str).toString().toLowerCase(locale);
                lowerCase2.getClass();
                if (lowerCase.length() > 0 && lowerCase2.length() > 0 && (StringsKt.K(lowerCase, lowerCase2, false) || StringsKt.K(lowerCase2, lowerCase, false))) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    Integer num = ((a) next).f45874a.f61136h;
                    int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
                    do {
                        Object next2 = it.next();
                        Integer num2 = ((a) next2).f45874a.f61136h;
                        int iIntValue2 = num2 != null ? num2.intValue() : Integer.MAX_VALUE;
                        if (iIntValue > iIntValue2) {
                            next = next2;
                            iIntValue = iIntValue2;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            a aVar = (a) obj;
            if (aVar != null) {
                linkedHashMap.remove(aVar.f45874a.f61130a);
                arrayList.add(aVar);
                i3++;
            }
        }
    }
}
