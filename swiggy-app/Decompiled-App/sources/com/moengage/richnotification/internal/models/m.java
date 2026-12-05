package com.moengage.richnotification.internal.models;

import androidx.camera.core.impl.utils.o;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends androidx.profileinstaller.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o f24841k;

    public m(androidx.profileinstaller.a aVar, o oVar) {
        super(aVar.b, (com.moengage.pushbase.model.e) aVar.f11311d, (com.moengage.pushbase.model.action.a[]) aVar.f11312e, (io.ktor.client.plugins.api.c) aVar.f11313f, (androidx.browser.customtabs.d) aVar.f11314g, (String) aVar.f11315h, aVar.f11310c, (g) aVar.f11316i, (androidx.camera.camera2.internal.compat.workaround.b) aVar.f11317j);
        this.f24841k = oVar;
    }

    @Override // androidx.profileinstaller.a
    public final String toString() {
        return "Template(template=" + super.toString() + "timerProperties=" + this.f24841k + ')';
    }
}
