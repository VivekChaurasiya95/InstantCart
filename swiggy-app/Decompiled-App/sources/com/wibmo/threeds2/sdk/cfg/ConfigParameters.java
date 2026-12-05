package com.wibmo.threeds2.sdk.cfg;

import com.wibmo.threeds2.sdk.error.InvalidInputException;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class ConfigParameters implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f27186a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f27187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f27188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f27189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f27190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f27191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f27192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f27193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f27194j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f27195k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f27196l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f27197m;
    public boolean n;
    public String o;
    public String p;

    public final void a(String str, String str2) {
        if (str.isEmpty()) {
            throw new InvalidInputException("CertificatePath can not be null or empty ");
        }
        if (str2.isEmpty()) {
            throw new InvalidInputException("dsServerId can not be null or empty ");
        }
        this.f27186a.put(str2, str);
    }

    public final String b() {
        return this.f27187c;
    }

    public final boolean c() {
        return this.f27192h;
    }
}
