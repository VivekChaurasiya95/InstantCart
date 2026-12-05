package com.moengage.pushbase.model.action;

import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24749c;

    public j(a aVar, int i2) {
        super(aVar.f24738a, aVar.b);
        this.f24749c = i2;
    }

    @Override // com.moengage.pushbase.model.action.a
    public final String toString() {
        StringBuilder sb = new StringBuilder("SnoozeAction(actionType=");
        sb.append(this.f24738a);
        sb.append(", payload=");
        sb.append(this.b);
        sb.append(", hoursAfterClick=");
        return w.o(sb, this.f24749c, ')');
    }
}
