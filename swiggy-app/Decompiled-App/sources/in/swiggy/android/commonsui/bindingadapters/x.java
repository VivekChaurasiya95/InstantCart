package in.swiggy.android.commonsui.bindingadapters;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes4.dex */
public abstract class x extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BusinessLine f32218a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.lifecycle.a f32219c;

    public x(BusinessLine businessLine, boolean z, in.swiggy.android.commonsui.lifecycle.a aVar) {
        businessLine.getClass();
        this.f32218a = businessLine;
        this.b = z;
        this.f32219c = aVar;
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.h
    public final void b(int i2) {
        if (this.f32218a != BusinessLine.Instamart || !this.b) {
            c(i2);
            return;
        }
        in.swiggy.android.commonsui.lifecycle.a aVar = this.f32219c;
        if (aVar != null ? aVar.f32296a : true) {
            c(i2);
        }
    }

    public abstract void c(int i2);
}
