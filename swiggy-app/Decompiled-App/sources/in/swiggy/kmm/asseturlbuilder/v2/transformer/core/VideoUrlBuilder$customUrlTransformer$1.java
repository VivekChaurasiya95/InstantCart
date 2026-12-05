package in.swiggy.kmm.asseturlbuilder.v2.transformer.core;

import in.swiggy.android.notificationkit.utils.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class VideoUrlBuilder$customUrlTransformer$1 extends FunctionReferenceImpl implements Function1<in.swiggy.kmm.asseturlbuilder.util.a, in.swiggy.kmm.asseturlbuilder.util.a> {
    /* JADX WARN: Code duplicated, block: B:102:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x016b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ?? arrayList;
        Object objPrevious;
        Regex regex;
        boolean z;
        String strT;
        in.swiggy.kmm.asseturlbuilder.util.a aVar = (in.swiggy.kmm.asseturlbuilder.util.a) obj;
        ((c) this.receiver).getClass();
        String str = null;
        if (aVar == null) {
            return null;
        }
        List listD = aVar.d();
        if (listD != null) {
            List<String> list = listD;
            arrayList = new ArrayList(b0.q(list, 10));
            for (String str2 : list) {
                if (str2 == null) {
                    str2 = "";
                }
                arrayList.add(str2);
            }
        } else {
            arrayList = EmptyList.f87280a;
        }
        j jVar = new j();
        jVar.b = aVar.e();
        jVar.f(aVar.a());
        Regex regex2 = c.f84744d;
        Regex regex3 = c.f84743c;
        Regex regex4 = c.b;
        Regex regex5 = c.f84742a;
        Regex regex6 = c.f84745e;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!regex6.a((String) objPrevious));
        String str3 = (String) objPrevious;
        ArrayList arrayList2 = new ArrayList();
        for (String strB0 : (Iterable) arrayList) {
            if (regex6.a(strB0)) {
                regex = regex2;
                strB0 = str;
            } else {
                boolean z2 = false;
                if (StringsKt.K(strB0, "q_auto", false) || regex5.f(strB0) || regex4.f(strB0) || regex3.f(strB0) || regex2.f(strB0) || StringsKt.K(strB0, "f-mp4", false) || StringsKt.K(strB0, "f_webm", false)) {
                    ArrayList arrayListK0 = CollectionsKt.k0(str3, StringsKt__StringsKt.split$default(strB0, new String[]{","}, false, 0, 6, null));
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayListK0.iterator();
                    while (it.hasNext()) {
                        String str4 = (String) it.next();
                        if (str4 == null) {
                            z = z2;
                        } else {
                            if (str4.equals("f-mp4")) {
                                regex2 = regex2;
                                it = it;
                                z = z2;
                                strT = "f-mp4";
                            } else {
                                if (str4.equals("q_auto:eco")) {
                                    strT = "n-vq_eco";
                                } else if (str4.equals("q_auto")) {
                                    strT = "n-vq_auto";
                                } else if (str4.equals("f_webm")) {
                                    strT = "n-vf_webm";
                                } else if (regex6.a(str4)) {
                                    strT = "n-v".concat(str4);
                                } else if (regex5.f(str4) || regex4.f(str4) || regex3.f(str4) || regex2.f(str4)) {
                                    regex2 = regex2;
                                    it = it;
                                    z = false;
                                    strT = x.t(str4, "_", "-", false);
                                } else {
                                    z = false;
                                }
                                regex2 = regex2;
                                it = it;
                                z = false;
                            }
                            if (strT != null) {
                                arrayList3.add(strT);
                            }
                            z2 = z;
                            it = it;
                            regex2 = regex2;
                        }
                        strT = null;
                        if (strT != null) {
                            arrayList3.add(strT);
                        }
                        z2 = z;
                        it = it;
                        regex2 = regex2;
                    }
                    regex = regex2;
                    strB0 = CollectionsKt.b0(arrayList3, ",", "tr:", null, null, 60);
                } else {
                    regex = regex2;
                }
            }
            if (strB0 != null) {
                arrayList2.add(strB0);
            }
            regex2 = regex;
            str = null;
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            jVar.b((String) it2.next());
        }
        return jVar.h();
    }
}
