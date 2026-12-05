package org.apache.xml.security.utils;

import org.apache.xpath.CachedXPathAPI;
import org.w3c.dom.Document;

/* JADX INFO: loaded from: classes8.dex */
public class CachedXPathAPIHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static ThreadLocal f89188a = new ThreadLocal();
    static ThreadLocal b = new ThreadLocal();

    public static void a(Document document) {
        if (b.get() != document) {
            CachedXPathAPI cachedXPathAPI = (CachedXPathAPI) f89188a.get();
            if (cachedXPathAPI == null) {
                f89188a.set(new CachedXPathAPI());
            } else {
                cachedXPathAPI.getXPathContext().reset();
            }
            b.set(document);
        }
    }

    public static CachedXPathAPI a() {
        CachedXPathAPI cachedXPathAPI = (CachedXPathAPI) f89188a.get();
        if (cachedXPathAPI != null) {
            return cachedXPathAPI;
        }
        CachedXPathAPI cachedXPathAPI2 = new CachedXPathAPI();
        f89188a.set(cachedXPathAPI2);
        b.set(null);
        return cachedXPathAPI2;
    }
}
