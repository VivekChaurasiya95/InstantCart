package com.moengage.pushbase.model.action;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24752e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(a aVar, String str, String str2, String str3) {
        super(aVar.f24738a, aVar.b);
        str.getClass();
        str3.getClass();
        this.f24750c = str;
        this.f24751d = str2;
        this.f24752e = str3;
    }

    @Override // com.moengage.pushbase.model.action.a
    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackAction(actionType=");
        sb.append(this.f24738a);
        sb.append(", payload=");
        sb.append(this.b);
        sb.append(", trackType='");
        sb.append(this.f24750c);
        sb.append("', value=");
        sb.append(this.f24751d);
        sb.append(", name='");
        return l.v(sb, this.f24752e, "')");
    }
}
