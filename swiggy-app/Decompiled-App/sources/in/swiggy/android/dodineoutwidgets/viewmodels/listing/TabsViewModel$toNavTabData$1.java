package in.swiggy.android.dodineoutwidgets.viewmodels.listing;

import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.c;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class TabsViewModel$toNavTabData$1 extends FunctionReferenceImpl implements c {
    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[PHI: r0
  0x0074: PHI (r0v3 in.swiggy.android.tejas.commons.listing.navigation.model.Tab) = 
  (r0v2 in.swiggy.android.tejas.commons.listing.navigation.model.Tab)
  (r0v8 in.swiggy.android.tejas.commons.listing.navigation.model.Tab)
 binds: [B:15:0x004e, B:24:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0080 A[LOOP:2: B:27:0x007a->B:29:0x0080, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:66:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0109  */
    /* JADX WARN: Code duplicated, block: B:68:0x010e  */
    /* JADX WARN: Code duplicated, block: B:71:0x011b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0121  */
    /* JADX WARN: Code duplicated, block: B:76:0x0125  */
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object next;
        Function2 function2;
        AnalyticsData analyticsData;
        AnalyticsData analyticsData2;
        String strK0;
        int iIntValue;
        String context;
        String strI0;
        in.swiggy.android.analytics.interfaces.a aVar;
        String str;
        String str2;
        in.swiggy.android.analytics.gtm.c cVarQ;
        in.swiggy.android.analytics.interfaces.a aVar2;
        Integer position;
        Object next2;
        String str3 = (String) obj;
        int iIntValue2 = ((Number) obj3).intValue();
        str3.getClass();
        a aVar3 = (a) this.receiver;
        ObservableInt observableInt = aVar3.f46809h;
        List list = aVar3.f46803a;
        if (!Intrinsics.e(aVar3.f46806e, str3) || observableInt.b != iIntValue2) {
            List<Tab> list2 = list;
            Iterator it = list2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((Tab) next).getId(), aVar3.f46806e));
            Tab tab = (Tab) next;
            Tab tab2 = (Tab) CollectionsKt.W(iIntValue2, list);
            if (tab2 == null) {
                Iterator it2 = list2.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!Intrinsics.e(((Tab) next2).getId(), str3));
                tab2 = (Tab) next2;
                if (tab2 != null) {
                    aVar3.f46806e = str3;
                    for (Tab tab3 : list2) {
                        tab3.setSelected(Intrinsics.e(tab3.getId(), str3));
                    }
                    observableInt.f(iIntValue2);
                    observableInt.b();
                    function2 = aVar3.f46811j;
                    if (function2 != null) {
                        function2.invoke(tab2, Integer.valueOf(iIntValue2));
                    }
                    analyticsData = aVar3.b;
                    analyticsData2 = tab2.getAnalyticsData();
                    strK0 = a.K0(tab2);
                    int i2 = 1;
                    if (analyticsData2 != null || (position = analyticsData2.getPosition()) == null) {
                        iIntValue = iIntValue2 + 1;
                    } else {
                        if (position.intValue() <= 0) {
                            position = null;
                        }
                        if (position != null) {
                            iIntValue = position.intValue();
                        } else {
                            iIntValue = iIntValue2 + 1;
                        }
                    }
                    String strK1 = a.K0(tab);
                    if (analyticsData2 != null || (context = analyticsData2.getContext()) == null) {
                        if (analyticsData != null) {
                            context = analyticsData.getContext();
                        } else {
                            context = null;
                        }
                    }
                    strI0 = a.I0(context, new in.swiggy.android.cappingsdk.data.dao.a(strK1, strK0, i2));
                    aVar = aVar3.f46804c;
                    if (aVar != null) {
                        Intrinsics.l("analyticsHandler");
                        throw null;
                    }
                    if (analyticsData2 == null && (screenName = analyticsData2.getScreenName()) != null) {
                        str = screenName;
                    } else if (analyticsData != null) {
                        String screenName = analyticsData.getScreenName();
                        str = screenName;
                    } else {
                        str = null;
                    }
                    if (analyticsData2 == null && (clickObjectName = analyticsData2.getClickObjectName()) != null) {
                        str2 = clickObjectName;
                    } else if (analyticsData != null) {
                        String clickObjectName = analyticsData.getClickObjectName();
                        str2 = clickObjectName;
                    } else {
                        str2 = null;
                    }
                    cVarQ = aVar.q(str, str2, strK0, String.valueOf(iIntValue), strI0);
                    aVar2 = aVar3.f46804c;
                    if (aVar2 != null) {
                        Intrinsics.l("analyticsHandler");
                        throw null;
                    }
                    aVar2.d(cVarQ);
                }
            } else {
                aVar3.f46806e = str3;
                while (r1.hasNext()) {
                    tab3.setSelected(Intrinsics.e(tab3.getId(), str3));
                }
                observableInt.f(iIntValue2);
                observableInt.b();
                function2 = aVar3.f46811j;
                if (function2 != null) {
                    function2.invoke(tab2, Integer.valueOf(iIntValue2));
                }
                analyticsData = aVar3.b;
                analyticsData2 = tab2.getAnalyticsData();
                strK0 = a.K0(tab2);
                int i3 = 1;
                if (analyticsData2 != null) {
                    iIntValue = iIntValue2 + 1;
                } else {
                    iIntValue = iIntValue2 + 1;
                }
                String strK2 = a.K0(tab);
                if (analyticsData2 != null) {
                    if (analyticsData != null) {
                        context = analyticsData.getContext();
                    } else {
                        context = null;
                    }
                } else if (analyticsData != null) {
                    context = analyticsData.getContext();
                } else {
                    context = null;
                }
                strI0 = a.I0(context, new in.swiggy.android.cappingsdk.data.dao.a(strK2, strK0, i3));
                aVar = aVar3.f46804c;
                if (aVar != null) {
                    Intrinsics.l("analyticsHandler");
                    throw null;
                }
                if (analyticsData2 == null) {
                    if (analyticsData != null) {
                        String screenName2 = analyticsData.getScreenName();
                        str = screenName2;
                    } else {
                        str = null;
                    }
                } else if (analyticsData != null) {
                    String screenName3 = analyticsData.getScreenName();
                    str = screenName3;
                } else {
                    str = null;
                }
                if (analyticsData2 == null) {
                    if (analyticsData != null) {
                        String clickObjectName2 = analyticsData.getClickObjectName();
                        str2 = clickObjectName2;
                    } else {
                        str2 = null;
                    }
                } else if (analyticsData != null) {
                    String clickObjectName3 = analyticsData.getClickObjectName();
                    str2 = clickObjectName3;
                } else {
                    str2 = null;
                }
                cVarQ = aVar.q(str, str2, strK0, String.valueOf(iIntValue), strI0);
                aVar2 = aVar3.f46804c;
                if (aVar2 != null) {
                    Intrinsics.l("analyticsHandler");
                    throw null;
                }
                aVar2.d(cVarQ);
            }
        }
        return Unit.f87273a;
    }
}
