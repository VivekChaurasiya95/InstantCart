package com.moengage.core.internal.repository.local;

import androidx.compose.ui.node.c1;
import defpackage.w;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24518a;
    public final /* synthetic */ c1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24519c;

    public /* synthetic */ g(c1 c1Var, String str, int i2) {
        this.f24518a = i2;
        this.b = c1Var;
        this.f24519c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sb;
        String str;
        String str2;
        int i2 = this.f24518a;
        String str3 = this.f24519c;
        c1 c1Var = this.b;
        switch (i2) {
            case 0:
                sb = new StringBuilder();
                str = (String) c1Var.f7783g;
                str2 = " getAttributeByName() : Attribute name: ";
                break;
            default:
                sb = new StringBuilder();
                str = (String) c1Var.f7783g;
                str2 = " getDeviceAttributeByName() : Attribute Name: ";
                break;
        }
        return w.p(sb, str, str2, str3);
    }
}
