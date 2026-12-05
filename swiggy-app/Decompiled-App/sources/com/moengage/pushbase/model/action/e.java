package com.moengage.pushbase.model.action;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24742c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(a aVar, String str) {
        super(aVar.f24738a, aVar.b);
        str.getClass();
        this.f24742c = str;
    }

    @Override // com.moengage.pushbase.model.action.a
    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomAction(actionType=");
        sb.append(this.f24738a);
        sb.append(", payload=");
        sb.append(this.b);
        sb.append(", customPayload='");
        return l.v(sb, this.f24742c, "')");
    }
}
