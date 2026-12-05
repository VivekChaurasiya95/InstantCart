package com.moengage.richnotification.internal.models;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24842a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.common.base.k f24844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.moengage.pushbase.model.action.a[] f24845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.moengage.campaigns.core.model.c f24846f;

    public n(String str, int i2, String str2, com.google.common.base.k kVar, com.moengage.pushbase.model.action.a[] aVarArr, com.moengage.campaigns.core.model.c cVar) {
        str.getClass();
        str2.getClass();
        aVarArr.getClass();
        this.f24842a = str;
        this.b = i2;
        this.f24843c = str2;
        this.f24844d = kVar;
        this.f24845e = aVarArr;
        this.f24846f = cVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Widget(type='");
        sb.append(this.f24842a);
        sb.append("', id=");
        sb.append(this.b);
        sb.append(", content='");
        sb.append(this.f24843c);
        sb.append("', style=");
        sb.append(this.f24844d);
        sb.append(", actions=");
        String string = Arrays.toString(this.f24845e);
        string.getClass();
        sb.append(string);
        sb.append(", accessibilityData=");
        sb.append(this.f24846f);
        sb.append(')');
        return sb.toString();
    }

    public n(n nVar) {
        this(nVar.f24842a, nVar.b, nVar.f24843c, nVar.f24844d, nVar.f24845e, nVar.f24846f);
    }
}
