package in.swiggy.android.dish.dishviewmodels;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements in.swiggy.android.dls.imageloading.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f43566a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43567c;

    public i(j jVar, int i2, int i3) {
        this.f43566a = jVar;
        this.b = i2;
        this.f43567c = i3;
    }

    @Override // in.swiggy.android.dls.imageloading.h
    public final String a(String str, int i2, int i3, Map map) {
        str.getClass();
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f43566a.f43580a;
        return ((in.swiggy.android.commons.utils.contextservice.b) cVar).z(this.b, this.f43567c, str, false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar).r() : null, map, false, false);
    }

    @Override // in.swiggy.android.dls.imageloading.h
    public final String b(int i2, int i3, String str) {
        str.getClass();
        return in.swiggy.android.commons.utils.contextservice.c.b(this.b, this.f43567c, 224, this.f43566a.f43580a, null, str, false, true);
    }
}
