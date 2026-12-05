package org.jose4j.mac;

import defpackage.w;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import javax.crypto.Mac;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.z;
import kotlinx.datetime.internal.format.parser.f;
import kotlinx.datetime.internal.format.parser.l;
import kotlinx.datetime.internal.format.parser.m;
import kotlinx.datetime.internal.format.parser.r;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static final m a(List list) {
        list.getClass();
        EmptyList emptyList = EmptyList.f87280a;
        m mVar = new m(emptyList, emptyList);
        if (!list.isEmpty()) {
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                mVar = b((m) listIterator.previous(), mVar);
            }
        }
        return c(mVar, EmptyList.f87280a);
    }

    public static final m b(m mVar, m mVar2) {
        boolean zIsEmpty = mVar.b.isEmpty();
        List list = mVar.f88385a;
        if (zIsEmpty) {
            return new m(CollectionsKt.j0(mVar2.f88385a, list), mVar2.b);
        }
        List list2 = mVar.b;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(b((m) it.next(), mVar2));
        }
        return new m(list, arrayList);
    }

    public static final m c(m mVar, List list) {
        m mVar2;
        List listC;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListG0 = CollectionsKt.G0(list);
        ArrayList arrayListG1 = null;
        for (l lVar : mVar.f88385a) {
            if (lVar instanceof f) {
                if (arrayListG1 != null) {
                    arrayListG1.addAll(((f) lVar).f88378a);
                } else {
                    arrayListG1 = CollectionsKt.G0(((f) lVar).f88378a);
                }
            } else if (lVar instanceof r) {
                arrayListG0.add(lVar);
            } else {
                if (arrayListG1 != null) {
                    arrayList.add(new f(arrayListG1));
                    arrayListG1 = null;
                }
                arrayList.add(lVar);
            }
        }
        List list2 = mVar.b;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            m mVarC = c((m) it.next(), arrayListG0);
            if (mVarC.f88385a.isEmpty()) {
                List listC2 = mVarC.b;
                if (listC2.isEmpty()) {
                    listC2 = z.c(mVarC);
                }
                listC = listC2;
            } else {
                listC = z.c(mVarC);
            }
            f0.u(listC, arrayList2);
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        List listC3 = arrayList2;
        if (zIsEmpty) {
            listC3 = z.c(new m(arrayListG0, EmptyList.f87280a));
        }
        List list3 = listC3;
        if (arrayListG1 == null) {
            return new m(arrayList, list3);
        }
        List<m> list4 = list3;
        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                l lVar2 = (l) CollectionsKt.firstOrNull(((m) it2.next()).f88385a);
                if (lVar2 != null && (lVar2 instanceof f)) {
                    ArrayList arrayList3 = new ArrayList(b0.q(list4, 10));
                    for (m mVar3 : list4) {
                        List list5 = mVar3.f88385a;
                        List list6 = mVar3.b;
                        l lVar3 = (l) CollectionsKt.firstOrNull(list5);
                        if (lVar3 instanceof f) {
                            mVar2 = new m(CollectionsKt.j0(CollectionsKt.P(list5, 1), z.c(new f(CollectionsKt.j0(((f) lVar3).f88378a, arrayListG1)))), list6);
                        } else if (lVar3 == null) {
                            mVar2 = new m(z.c(new f(arrayListG1)), list6);
                        } else {
                            mVar2 = new m(CollectionsKt.j0(list5, z.c(new f(arrayListG1))), list6);
                        }
                        arrayList3.add(mVar2);
                    }
                    return new m(arrayList, arrayList3);
                }
            }
        }
        arrayList.add(new f(arrayListG1));
        return new m(arrayList, list3);
    }

    public static Mac d(String str, Key key) throws JoseException {
        try {
            Mac mac = Mac.getInstance(str);
            try {
                mac.init(key);
                return mac;
            } catch (InvalidKeyException e2) {
                throw new org.jose4j.lang.InvalidKeyException("Key is not valid for " + mac.getAlgorithm() + " - " + e2, e2);
            }
        } catch (NoSuchAlgorithmException e3) {
            throw new JoseException(w.k("Unable to get a MAC implementation of algorithm name: ", str), e3);
        } catch (NoSuchProviderException e4) {
            throw new JoseException(w.D("Unable to get a MAC implementation of algorithm name: ", str, " using provider null"), e4);
        }
    }
}
