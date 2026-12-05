package in.swiggy.android.accounts.fragmentservices.impl;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.swiggylynx.ui.LynxData;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29591a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29592c;

    public /* synthetic */ b(f fVar, String str, int i2) {
        this.f29591a = i2;
        this.b = fVar;
        this.f29592c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29591a;
        String str = this.f29592c;
        f fVar = this.b;
        switch (i2) {
            case 0:
                return new LynxData(l.o(((in.swiggy.android.feature.web.a) fVar.T()).I, str), false, 0, null, null, null, false, null, 254, null);
            case 1:
                return new LynxData(l.o(((in.swiggy.android.feature.web.a) fVar.T()).G, str), false, 0, null, null, null, false, null, 254, null);
            case 2:
                return new LynxData(l.o(((in.swiggy.android.feature.web.a) fVar.T()).H, str), false, 0, null, null, null, false, null, 254, null);
            case 3:
                fVar.getClass();
                return f.O(str);
            case 4:
                return new LynxData(l.o(((in.swiggy.android.feature.web.a) fVar.T()).A, str), false, 0, null, null, null, false, null, 254, null);
            case 5:
                return new LynxData(l.o(((in.swiggy.android.feature.web.a) fVar.T()).B, str), false, 0, null, null, null, false, null, 254, null);
            case 6:
                fVar.getClass();
                return f.O(str);
            case 7:
                return new LynxData(w.m(((in.swiggy.android.feature.web.a) fVar.T()).C, str, "&expandRefund=true"), false, 0, null, null, null, false, null, 254, null);
            case 8:
                return new LynxData(w.m(((in.swiggy.android.feature.web.a) fVar.T()).D, str, "&expandRefund=true"), false, 0, null, null, null, false, null, 254, null);
            case 9:
                return new LynxData(w.m(((in.swiggy.android.feature.web.a) fVar.T()).E, str, "&expandRefund=true"), false, 0, null, null, null, false, null, 254, null);
            case 10:
                return new LynxData(l.o(((in.swiggy.android.feature.web.a) fVar.T()).C, str), false, 0, null, null, null, false, null, 254, null);
            case 11:
                return new LynxData(l.o(((in.swiggy.android.feature.web.a) fVar.T()).D, str), false, 0, null, null, null, false, null, 254, null);
            case 12:
                return new LynxData(l.o(((in.swiggy.android.feature.web.a) fVar.T()).E, str), false, 0, null, null, null, false, null, 254, null);
            default:
                return new LynxData(l.o(((in.swiggy.android.feature.web.a) fVar.T()).F, str), false, 0, null, null, null, false, null, 254, null);
        }
    }
}
