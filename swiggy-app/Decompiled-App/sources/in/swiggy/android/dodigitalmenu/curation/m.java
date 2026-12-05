package in.swiggy.android.dodigitalmenu.curation;

import in.swiggy.android.tejas.feature.listing.v;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.x;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SimpleDateFormat f45884a;
    public static final SimpleDateFormat b;

    static {
        Locale locale = Locale.US;
        f45884a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", locale);
        b = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", locale);
    }

    /* JADX WARN: Code duplicated, block: B:91:0x013c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0149  */
    /* JADX WARN: Code duplicated, block: B:97:0x014c  */
    public static final List a(in.swiggy.android.dodigitalmenu.model.network.b bVar) {
        in.swiggy.android.ondevicellm.food.b bVar2;
        Boolean bool;
        int iIntValue;
        Boolean bool2;
        Object failure;
        Object failure2;
        String eventDateTime = bVar.getEventDateTime();
        long jLongValue = 0;
        if (eventDateTime != null && !StringsKt.T(eventDateTime)) {
            try {
                kotlin.k kVar = Result.b;
                Date date = f45884a.parse(eventDateTime);
                failure = date != null ? Long.valueOf(date.getTime()) : null;
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            Long l2 = (Long) failure;
            if (l2 == null) {
                try {
                    Date date2 = b.parse(new Regex("([+-]\\d{2}):(\\d{2})$").replace(eventDateTime, "$1$2"));
                    failure2 = date2 != null ? Long.valueOf(date2.getTime()) : null;
                } catch (Throwable th2) {
                    kotlin.k kVar3 = Result.b;
                    failure2 = new Result.Failure(th2);
                }
                if (failure2 instanceof Result.Failure) {
                    failure2 = null;
                }
                l2 = (Long) failure2;
            }
            if (l2 != null) {
                jLongValue = l2.longValue() / 1000;
            }
        }
        long j2 = jLongValue;
        String str = bVar.getIn.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID java.lang.String();
        if (str == null || StringsKt.T(str)) {
            str = null;
        }
        String eventDateTime2 = bVar.getEventDateTime();
        if (eventDateTime2 == null || StringsKt.T(eventDateTime2)) {
            eventDateTime2 = null;
        }
        String strB0 = CollectionsKt.b0(x.v(new String[]{str, eventDateTime2}), "_", null, null, null, 62);
        String str2 = !StringsKt.T(strB0) ? strB0 : null;
        List<in.swiggy.android.dodigitalmenu.model.network.a> itemsOrderedDetail = bVar.getItemsOrderedDetail();
        if (itemsOrderedDetail == null) {
            itemsOrderedDetail = EmptyList.f87280a;
        }
        if (itemsOrderedDetail.isEmpty()) {
            return EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList();
        for (in.swiggy.android.dodigitalmenu.model.network.a aVar : itemsOrderedDetail) {
            String name = aVar.getName();
            String string = name != null ? StringsKt.u0(name).toString() : null;
            if (string == null) {
                string = "";
            }
            String str3 = string;
            if (str3.length() == 0) {
                bVar2 = null;
            } else {
                String isVeg = aVar.getIsVeg();
                String string2 = isVeg != null ? StringsKt.u0(isVeg).toString() : null;
                if (string2 == null) {
                    bool = null;
                } else {
                    int iHashCode = string2.hashCode();
                    if (iHashCode != 48) {
                        if (iHashCode != 49) {
                            if (iHashCode != 3569038) {
                                if (iHashCode == 97196323 && string2.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                                    bool2 = Boolean.FALSE;
                                    bool = bool2;
                                }
                            } else if (string2.equals("true")) {
                                bool2 = Boolean.TRUE;
                                bool = bool2;
                            }
                            bool = null;
                        } else if (string2.equals("1")) {
                            bool2 = Boolean.TRUE;
                            bool = bool2;
                        } else {
                            bool = null;
                        }
                    } else if (string2.equals("0")) {
                        bool2 = Boolean.FALSE;
                        bool = bool2;
                    } else {
                        bool = null;
                    }
                }
                Integer quantity = aVar.getQuantity();
                int i2 = 1;
                if (quantity != null && (iIntValue = quantity.intValue()) >= 1) {
                    i2 = iIntValue;
                }
                bVar2 = new in.swiggy.android.ondevicellm.food.b(str3, bool, i2, j2, bVar.getIn.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID java.lang.String(), EmptyList.f87280a, str2);
            }
            if (bVar2 != null) {
                arrayList.add(bVar2);
            }
        }
        return arrayList;
    }
}
