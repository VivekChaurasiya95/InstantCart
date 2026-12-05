package in.swiggy.android.bottombar;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements in.swiggy.android.dls.imageloading.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BusinessLine f30802a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f30803c;

    public h(BusinessLine businessLine, boolean z, boolean z2) {
        this.f30802a = businessLine;
        this.b = z;
        this.f30803c = z2;
    }

    @Override // in.swiggy.android.dls.imageloading.h
    public final String a(String str, int i2, int i3, Map map) {
        str.getClass();
        return in.swiggy.android.commons.utils.imageutil.g.m(0, 0, 32, this.f30802a, str, false, true, this.b, this.f30803c);
    }

    @Override // in.swiggy.android.dls.imageloading.h
    public final String b(int i2, int i3, String str) {
        str.getClass();
        return in.swiggy.android.commons.utils.imageutil.g.m(0, 0, 32, this.f30802a, str, false, true, this.b, this.f30803c);
    }
}
