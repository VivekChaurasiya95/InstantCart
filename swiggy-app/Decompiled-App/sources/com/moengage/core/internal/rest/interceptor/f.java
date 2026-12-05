package com.moengage.core.internal.rest.interceptor;

import com.google.android.gms.cloudmessaging.l;
import com.moengage.core.internal.rest.h;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24551a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f24552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f24553d;

    public /* synthetic */ f(String str, l lVar, String str2, int i2) {
        this.f24551a = i2;
        this.b = str;
        this.f24552c = lVar;
        this.f24553d = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24551a;
        String str = this.f24553d;
        l lVar = this.f24552c;
        String str2 = this.b;
        switch (i2) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                sb.append(SafeJsonPrimitive.NULL_CHAR);
                androidx.work.impl.model.e eVar = (androidx.work.impl.model.e) lVar.f20559d;
                sb.append(((h) eVar.b).f24531e.getEncodedPath());
                sb.append(SafeJsonPrimitive.NULL_CHAR);
                sb.append(((h) eVar.b).f24528a);
                sb.append(SafeJsonPrimitive.NULL_CHAR);
                sb.append(str);
                return sb.toString();
            default:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str2);
                sb2.append(SafeJsonPrimitive.NULL_CHAR);
                androidx.work.impl.model.e eVar2 = (androidx.work.impl.model.e) lVar.f20559d;
                sb2.append(((h) eVar2.b).f24531e.getEncodedPath());
                sb2.append(SafeJsonPrimitive.NULL_CHAR);
                sb2.append(((h) eVar2.b).f24528a);
                sb2.append(SafeJsonPrimitive.NULL_CHAR);
                sb2.append(str);
                return sb2.toString();
        }
    }
}
