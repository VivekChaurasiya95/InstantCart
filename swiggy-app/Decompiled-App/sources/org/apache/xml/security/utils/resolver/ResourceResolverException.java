package org.apache.xml.security.utils.resolver;

import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Attr;

/* JADX INFO: loaded from: classes8.dex */
public class ResourceResolverException extends XMLSecurityException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Attr f89239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f89240d;

    public ResourceResolverException(String str, Exception exc, Attr attr, String str2) {
        super(str, exc);
        this.f89239c = attr;
        this.f89240d = str2;
    }

    public ResourceResolverException(String str, Object[] objArr, Attr attr, String str2) {
        super(str, objArr);
        this.f89239c = attr;
        this.f89240d = str2;
    }
}
