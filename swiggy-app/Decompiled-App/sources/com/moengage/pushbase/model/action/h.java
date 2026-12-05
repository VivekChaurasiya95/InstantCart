package com.moengage.pushbase.model.action;

import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f24747d;

    public h(a aVar, int i2, int i3) {
        super(aVar.f24738a, aVar.b);
        this.f24746c = i2;
        this.f24747d = i3;
    }

    @Override // com.moengage.pushbase.model.action.a
    public final String toString() {
        StringBuilder sb = new StringBuilder("RemindLaterAction(actionType=");
        sb.append(this.f24738a);
        sb.append(", payload=");
        sb.append(this.b);
        sb.append(", remindAfterHours=");
        sb.append(this.f24746c);
        sb.append(", remindTomorrowAt=");
        return w.o(sb, this.f24747d, ')');
    }
}
