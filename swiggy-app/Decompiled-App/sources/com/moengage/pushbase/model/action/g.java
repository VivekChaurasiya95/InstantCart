package com.moengage.pushbase.model.action;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f24745e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(a aVar, String str, String str2, Bundle bundle) {
        super(aVar.f24738a, aVar.b);
        str.getClass();
        str2.getClass();
        this.f24743c = str;
        this.f24744d = str2;
        this.f24745e = bundle;
    }

    @Override // com.moengage.pushbase.model.action.a
    public final String toString() {
        return "NavigateAction(actionType=" + this.f24738a + ", payload=" + this.b + ", navigationType='" + this.f24743c + "', navigationUrl='" + this.f24744d + "', keyValue=" + this.f24745e + ')';
    }
}
