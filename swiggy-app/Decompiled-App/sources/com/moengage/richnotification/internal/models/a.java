package com.moengage.richnotification.internal.models;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24817a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moengage.pushbase.model.action.a[] f24819d;

    public a(int i2, ArrayList arrayList, String str, com.moengage.pushbase.model.action.a[] aVarArr) {
        str.getClass();
        aVarArr.getClass();
        this.f24817a = i2;
        this.b = arrayList;
        this.f24818c = str;
        this.f24819d = aVarArr;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Card(id=");
        sb.append(this.f24817a);
        sb.append(", widgets=");
        sb.append(this.b);
        sb.append(", type='");
        sb.append(this.f24818c);
        sb.append("', actions=");
        String string = Arrays.toString(this.f24819d);
        string.getClass();
        sb.append(string);
        sb.append(')');
        return sb.toString();
    }
}
