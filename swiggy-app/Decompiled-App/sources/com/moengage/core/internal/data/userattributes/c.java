package com.moengage.core.internal.data.userattributes;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24055a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24056c;

    public /* synthetic */ c(h hVar, Ref$ObjectRef ref$ObjectRef, int i2) {
        this.f24056c = ref$ObjectRef;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24055a;
        int i3 = this.b;
        Object obj = this.f24056c;
        switch (i2) {
            case 0:
                return "Core_UserAttributeHandler trackUserAttributeIfRequired() : Can't track attribute " + ((com.moengage.core.internal.model.d) ((Ref$ObjectRef) obj).f87429a).f24217a + " size of " + i3;
            default:
                ((in.swiggy.android.application.h) obj).c(i3);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ c(in.swiggy.android.application.h hVar, int i2) {
        this.f24056c = hVar;
        this.b = i2;
    }
}
