package org.xbill.DNS;

import com.google.gson.internal.c;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class Cache {
    private int dclass;
    private int maxncache = -1;
    private int maxcache = -1;
    private CacheMap data = new CacheMap(50000);

    public static class CacheMap extends LinkedHashMap {
        private int maxsize;

        public CacheMap(int i2) {
            super(16, 0.75f, true);
            this.maxsize = i2;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry entry) {
            return this.maxsize >= 0 && size() > this.maxsize;
        }
    }

    public static class CacheRRset extends RRset implements Element {
        private static final long serialVersionUID = 5971755205903597024L;
        int credibility;
        int expire;

        public CacheRRset(RRset rRset, int i2, long j2) {
            super(rRset);
            this.credibility = i2;
            this.expire = Cache.limitExpire(rRset.getTTL(), j2);
        }

        @Override // org.xbill.DNS.Cache.Element
        public final int compareCredibility(int i2) {
            return this.credibility - i2;
        }

        @Override // org.xbill.DNS.Cache.Element
        public final boolean expired() {
            return ((int) (System.currentTimeMillis() / 1000)) >= this.expire;
        }

        @Override // org.xbill.DNS.RRset
        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(super.toString());
            stringBuffer.append(" cl = ");
            stringBuffer.append(this.credibility);
            return stringBuffer.toString();
        }
    }

    public interface Element {
        int compareCredibility(int i2);

        boolean expired();

        int getType();
    }

    public static class NegativeElement implements Element {
        int credibility;
        int expire;
        Name name;
        int type;

        public NegativeElement(Name name, int i2, SOARecord sOARecord, int i3, long j2) {
            this.name = name;
            this.type = i2;
            long minimum = sOARecord != null ? sOARecord.getMinimum() : 0L;
            this.credibility = i3;
            this.expire = Cache.limitExpire(minimum, j2);
        }

        @Override // org.xbill.DNS.Cache.Element
        public final int compareCredibility(int i2) {
            return this.credibility - i2;
        }

        @Override // org.xbill.DNS.Cache.Element
        public final boolean expired() {
            return ((int) (System.currentTimeMillis() / 1000)) >= this.expire;
        }

        @Override // org.xbill.DNS.Cache.Element
        public int getType() {
            return this.type;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            int i2 = this.type;
            Name name = this.name;
            if (i2 == 0) {
                StringBuffer stringBuffer2 = new StringBuffer("NXDOMAIN ");
                stringBuffer2.append(name);
                stringBuffer.append(stringBuffer2.toString());
            } else {
                StringBuffer stringBuffer3 = new StringBuffer("NXRRSET ");
                stringBuffer3.append(name);
                stringBuffer3.append(" ");
                stringBuffer3.append(Type.string(this.type));
                stringBuffer.append(stringBuffer3.toString());
            }
            stringBuffer.append(" cl = ");
            stringBuffer.append(this.credibility);
            return stringBuffer.toString();
        }
    }

    public Cache(int i2) {
        this.dclass = i2;
    }

    private synchronized void addElement(Name name, Element element) {
        V v = this.data.get(name);
        if (v == 0) {
            this.data.put(name, element);
            return;
        }
        int type = element.getType();
        if (v instanceof List) {
            List list = (List) v;
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (((Element) list.get(i2)).getType() == type) {
                    list.set(i2, element);
                    return;
                }
            }
            list.add(element);
        } else {
            Element element2 = (Element) v;
            if (element2.getType() == type) {
                this.data.put(name, element);
            } else {
                LinkedList linkedList = new LinkedList();
                linkedList.add(element2);
                linkedList.add(element);
                this.data.put(name, linkedList);
            }
        }
    }

    private synchronized Element[] allElements(Object obj) {
        if (!(obj instanceof List)) {
            return new Element[]{(Element) obj};
        }
        List list = (List) obj;
        return (Element[]) list.toArray(new Element[list.size()]);
    }

    private synchronized Object exactName(Name name) {
        return this.data.get(name);
    }

    private synchronized Element findElement(Name name, int i2, int i3) {
        Object objExactName = exactName(name);
        if (objExactName == null) {
            return null;
        }
        return oneElement(name, objExactName, i2, i3);
    }

    private final int getCred(int i2, boolean z) {
        if (i2 == 1) {
            return z ? 4 : 3;
        }
        if (i2 == 2) {
            return z ? 4 : 3;
        }
        if (i2 == 3) {
            return 1;
        }
        c.t("getCred: invalid section");
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int limitExpire(long j2, long j3) {
        if (j3 >= 0 && j3 < j2) {
            j2 = j3;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) + j2;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jCurrentTimeMillis;
    }

    private static void markAdditional(RRset rRset, Set set) {
        if (rRset.first().getAdditionalName() == null) {
            return;
        }
        Iterator itRrs = rRset.rrs();
        while (itRrs.hasNext()) {
            Name additionalName = ((Record) itRrs.next()).getAdditionalName();
            if (additionalName != null) {
                set.add(additionalName);
            }
        }
    }

    private synchronized Element oneElement(Name name, Object obj, int i2, int i3) {
        Element element;
        try {
            if (i2 == 255) {
                throw new IllegalArgumentException("oneElement(ANY)");
            }
            if (!(obj instanceof List)) {
                element = (Element) obj;
                if (element.getType() != i2) {
                    element = null;
                    break;
                }
            } else {
                List list = (List) obj;
                int i4 = 0;
                while (true) {
                    if (i4 >= list.size()) {
                        element = null;
                        break;
                    }
                    element = (Element) list.get(i4);
                    if (element.getType() == i2) {
                        break;
                    }
                    i4++;
                }
            }
            if (element == null) {
                return null;
            }
            if (element.expired()) {
                removeElement(name, i2);
                return null;
            }
            if (element.compareCredibility(i3) < 0) {
                return null;
            }
            return element;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void removeElement(Name name, int i2) {
        V v = this.data.get(name);
        if (v == 0) {
            return;
        }
        if (v instanceof List) {
            List list = (List) v;
            for (int i3 = 0; i3 < list.size(); i3++) {
                if (((Element) list.get(i3)).getType() == i2) {
                    list.remove(i3);
                    if (list.size() == 0) {
                        this.data.remove(name);
                    }
                    return;
                }
            }
        } else if (((Element) v).getType() == i2) {
            this.data.remove(name);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 4481. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public org.xbill.DNS.SetResponse addMessage(org.xbill.DNS.Message r20) {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xbill.DNS.Cache.addMessage(org.xbill.DNS.Message):org.xbill.DNS.SetResponse");
    }

    public synchronized void addNegative(Name name, int i2, SOARecord sOARecord, int i3) {
        long ttl;
        if (sOARecord != null) {
            try {
                ttl = sOARecord.getTTL();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            ttl = 0;
        }
        Element elementFindElement = findElement(name, i2, 0);
        if (ttl != 0) {
            if (elementFindElement != null && elementFindElement.compareCredibility(i3) <= 0) {
                elementFindElement = null;
            }
            if (elementFindElement == null) {
                addElement(name, new NegativeElement(name, i2, sOARecord, i3, this.maxncache));
            }
        } else if (elementFindElement != null && elementFindElement.compareCredibility(i3) <= 0) {
            removeElement(name, i2);
        }
    }

    public synchronized void addRRset(RRset rRset, int i2) {
        try {
            long ttl = rRset.getTTL();
            Name name = rRset.getName();
            int type = rRset.getType();
            Element elementFindElement = findElement(name, type, 0);
            if (ttl != 0) {
                if (elementFindElement != null && elementFindElement.compareCredibility(i2) <= 0) {
                    elementFindElement = null;
                }
                if (elementFindElement == null) {
                    addElement(name, rRset instanceof CacheRRset ? (CacheRRset) rRset : new CacheRRset(rRset, i2, this.maxcache));
                }
            } else if (elementFindElement != null && elementFindElement.compareCredibility(i2) <= 0) {
                removeElement(name, type);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void clearCache() {
        this.data.clear();
    }

    public synchronized SetResponse lookup(Name name, int i2, int i3) {
        int i4;
        try {
            int iLabels = name.labels();
            int i5 = iLabels;
            while (i5 >= 1) {
                boolean z = i5 == 1;
                boolean z2 = i5 == iLabels;
                Name name2 = z ? Name.root : z2 ? name : new Name(name, iLabels - i5);
                Object obj = this.data.get(name2);
                if (obj != null) {
                    if (z2 && i2 == 255) {
                        SetResponse setResponse = new SetResponse(6);
                        i4 = 1;
                        int i6 = 0;
                        for (Element element : allElements(obj)) {
                            if (element.expired()) {
                                removeElement(name2, element.getType());
                            } else if ((element instanceof CacheRRset) && element.compareCredibility(i3) >= 0) {
                                setResponse.addRRset((CacheRRset) element);
                                i6++;
                            }
                        }
                        if (i6 > 0) {
                            return setResponse;
                        }
                    } else {
                        i4 = 1;
                        if (z2) {
                            Element elementOneElement = oneElement(name2, obj, i2, i3);
                            if (elementOneElement != null && (elementOneElement instanceof CacheRRset)) {
                                SetResponse setResponse2 = new SetResponse(6);
                                setResponse2.addRRset((CacheRRset) elementOneElement);
                                return setResponse2;
                            }
                            if (elementOneElement != null) {
                                return new SetResponse(2);
                            }
                            Element elementOneElement2 = oneElement(name2, obj, 5, i3);
                            if (elementOneElement2 != null && (elementOneElement2 instanceof CacheRRset)) {
                                return new SetResponse(4, (CacheRRset) elementOneElement2);
                            }
                        } else {
                            Element elementOneElement3 = oneElement(name2, obj, 39, i3);
                            if (elementOneElement3 != null && (elementOneElement3 instanceof CacheRRset)) {
                                return new SetResponse(5, (CacheRRset) elementOneElement3);
                            }
                        }
                    }
                    Element elementOneElement4 = oneElement(name2, obj, 2, i3);
                    if (elementOneElement4 != null && (elementOneElement4 instanceof CacheRRset)) {
                        return new SetResponse(3, (CacheRRset) elementOneElement4);
                    }
                    if (z2 && oneElement(name2, obj, 0, i3) != null) {
                        return SetResponse.ofType(i4);
                    }
                }
                i5--;
            }
            return SetResponse.ofType(0);
        } catch (Throwable th) {
            throw th;
        }
    }

    public SetResponse lookupRecords(Name name, int i2, int i3) {
        return lookup(name, i2, i3);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        synchronized (this) {
            try {
                Iterator it = this.data.values().iterator();
                while (it.hasNext()) {
                    for (Element element : allElements(it.next())) {
                        stringBuffer.append(element);
                        stringBuffer.append("\n");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return stringBuffer.toString();
    }
}
