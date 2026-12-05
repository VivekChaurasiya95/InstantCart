package com.google.android.material.floatingactionbutton;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f22149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f22150f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(j jVar, int i2) {
        super(jVar);
        this.f22149e = i2;
        this.f22150f = jVar;
    }

    @Override // com.google.android.material.floatingactionbutton.g
    public final float a() {
        float f2;
        float f3;
        int i2 = this.f22149e;
        j jVar = this.f22150f;
        switch (i2) {
            case 0:
                f2 = jVar.f22160h;
                f3 = jVar.f22161i;
                break;
            case 1:
                f2 = jVar.f22160h;
                f3 = jVar.f22162j;
                break;
            default:
                return jVar.f22160h;
        }
        return f2 + f3;
    }
}
